"""CPMA-1277: idempotent REQ/AC/TC and actual execution sync to explicit TCM endpoints."""
import argparse
import json
import re
import sys
from pathlib import Path
import xml.etree.ElementTree as ET
import sync_tcm_disassemble_excel as transport
from sync_tcm_mshp_excel import import_run
from sync_tcm_relocation_batch_accounting import TcmClient
import tomllib

ROOT = Path(__file__).resolve().parent.parent
FEATURE = 'REQ-MFG-DIS'
AC = 'AC-04'
TEXT = ('Після виконання розбору кожна отримана номенклатура має окрему партію, пов’язану з цією номенклатурою. '
        'Партії різних складових мають різні UUID; кількість у кожній відповідає фактично отриманій кількості. '
        'Повторне читання підтверджує збереження партій, без зміни сторонніх ресурсів і локацій. Джерело: CPMA-1277, вимога користувача 17.12.2026.')
CASES = [
 ('001', 'eachComponentHasSeparatePersistedBatchAndExactStock', 'Окремі партії двох складових розбору',
  'Створити розбір 2.5 одиниць із двома outputs: коефіцієнти 0.5/1.5, різні batchNumber на рядках.',
  'GET запису і партій: дві номенклатури, різні UUID, кількості 1.25/3.75; input -2.5; сторонній ресурс і контрольна локація незмінні.'),
 ('002', 'updateAndDeleteKeepComponentBatchIdentityAndReverseStock', 'Редагування і видалення зберігають ізоляцію партій складових',
  'Створити розбір 2, змінити на 3 зі збереженими номерами outputs, повторити GET, видалити.',
  'UUID стабільні, партії 1.5/4.5; після DELETE точний відкат усіх залишків і нульова кількість у партіях; контроль незмінний.'),
 ('003', 'missingAndCrossResourceBatchNamesAreRejectedAtomically', 'Невалідні номери партій складових відхиляються атомарно',
  'Надіслати реальні payload із null, пробільним номером другого outputs; потім одна назва для двох різних номенклатур.',
  'HTTP 400; для відсутнього номера поле outputs[1].batchNumber; журнал, партії, залишки обох локацій незмінні.'),
 ('004', 'readerCannotCreateComponentBatches', 'Читач розбору не створює партій складових',
  'Створити scoped читача disassembly.read на власній локації, підтвердити відсутність create; POST валідного розбору.',
  'HTTP 403, журнал, партії та всі контрольовані залишки незмінні.'),
 ('005', 'concurrentCompatibleRecordsShareOnlyTheirOwnComponentBatches', 'Сумісні конкурентні розбори не дублюють партій складових',
  'Прогріти auth, підготувати зі спільного snapshot payload 2 і 3 од. однієї техкарти з тими ж номерами outputs; старт через barrier.',
  'Клієнтські інтервали перекриваються; обидва HTTP 200; по одній партії на компонент, різні UUID, 2.5/7.5; input -5, контроль незмінний.'),
 ('006', 'concurrentDifferentMapsCannotMixRecipesInComponentBatch', 'Конкурентні різні техкарти не змішують походження партії',
  'З одного snapshot через barrier POST двох різних техкарт (2 од.) з тими ж номерами outputs; прогрітий auth.',
  'Клієнтське перекриття; один 200, інший 400; повторний GET збереженого запису і партій: 1/3, input -2; без часткового запису й зміни контролю.')]

def sync(base, audit, results=None):
    transport.BASE = base
    request = transport.client()
    api = transport.API
    feature_path = api + '/features/' + FEATURE
    old = request('GET', feature_path)
    # Check all existing cases before mutation; preserve unrelated feature documentation and ACs.
    existing = {c['testId']: c for c in request('GET', api + '/test-cases?featureId=' + FEATURE + '&limit=200')}
    block = '<!-- cpma-1277:start -->\n' + (ROOT / 'docs/REQ-MFG-DIS-COMP.md').read_text(encoding='utf-8') + '\n<!-- cpma-1277:end -->'
    docs = old.get('documentation') or ''
    if '<!-- cpma-1277:start -->' in docs:
        docs = re.sub(r'<!-- cpma-1277:start -->.*?<!-- cpma-1277:end -->', lambda _: block, docs, flags=re.S)
    else:
        docs = docs.rstrip() + '\n\n' + block
    request('PUT', feature_path, {'documentation': docs})
    criterion = next((a for a in old['acceptanceCriteria'] if a['acId'] == AC), None)
    if criterion:
        assert 'CPMA-1277' in criterion['text'], 'AC-04 already occupied'
        request('PUT', api + '/acceptance-criteria/' + str(criterion['id']), {'text': TEXT})
    else:
        criterion = request('POST', api + '/acceptance-criteria', {'featureId': FEATURE, 'acKey': AC, 'text': TEXT})
    for suffix, method, title, action, expected in CASES:
        test_id = 'TC-DIS-COMP-' + suffix
        payload = dict(testId=test_id, featureId=FEATURE, acKey=AC, acceptanceCriterionId=criterion['id'],
            title=title, description='CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#' + method,
            preconditions='ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='FUNCTIONAL',
            jiraIssueKey='CPMA-1277', tags='disassemble,component-batches,automated', apiAutomationIds=[test_id], uiAutomationIds=[],
            steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                   dict(stepOrder=2, actionText='Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.',
                        expectedText='Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні.')])
        path = api + '/test-cases/' + test_id
        request('PUT' if test_id in existing else 'POST', path if test_id in existing else api + '/test-cases', payload)
        saved = request('GET', path)
        for key in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'jiraIssueKey'):
            assert saved[key] == payload[key], (test_id, key)
        assert saved['featureId'] == FEATURE and saved['acId'] == AC and saved['automation'] is True
        assert [(s['actionText'], s['expectedText']) for s in saved['steps']] == [(s['actionText'], s['expectedText']) for s in payload['steps']]
    feature = request('GET', feature_path)
    assert feature['documentation'] == docs
    assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == AC)['text'] == TEXT
    record = dict(endpoint=base, featureId=FEATURE, featureDbId=feature['id'], acDbId=criterion['id'], verified=True,
                  cases=[request('GET', api + '/test-cases/TC-DIS-COMP-' + c[0]) for c in CASES])
    if results:
        payload = json.loads(results.read_text(encoding='utf-8'))
        payload['featureId'] = feature['id']
        assert payload['environment'] == 'dev'
        if base == 'http://localhost:18100':
            config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
            imported = import_run(TcmClient(base, config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']), payload)
            record['run'] = imported['readback']
        else:
            imported = request('POST', api + '/test-runs/import', payload)
            assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported['outOfScope']
            record['run'] = request('GET', api + '/test-runs/' + str(imported['runId']))
        assert record['run']['environment'] == 'dev'
        assert {x['testId']: x['status'] for x in record['run']['items']} == {x['testCaseId']: x['status'] for x in payload['results']}
        for result in payload['results']:
            if result.get('errorMessage'):
                assert next(x for x in record['run']['items'] if x['testId'] == result['testCaseId'])['actualResult'] == result['errorMessage']
        record['cases'] = [request('GET', api + '/test-cases/TC-DIS-COMP-' + c[0]) for c in CASES]
        for case in record['cases']:
            assert case['executionStatus'] == next(x['status'] for x in payload['results'] if x['testCaseId'] == case['testId'])
    label = 'production' if base == 'http://tcm.local' else 'stage'
    (audit / ('tcm-' + label + '.md')).write_text('# TCM readback — ' + base + '\n\n```json\n' + json.dumps(record, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=base, verified=True, feature=feature['id'], ac=criterion['id'], cases=len(CASES), runId=record.get('run', {}).get('id'))))

def publish(base, audit, results):
    """Publish a new execution without rewriting already verified REQ/AC/TC."""
    transport.BASE = base
    request = transport.client()
    api = transport.API
    feature = request('GET', api + '/features/' + FEATURE)
    assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == AC)['text'] == TEXT
    payload = json.loads(results.read_text(encoding='utf-8'))
    payload['featureId'] = feature['id']
    assert payload['environment'] == 'dev'
    if base == 'http://localhost:18100':
        config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        saved = import_run(TcmClient(base, config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']), payload)['readback']
    else:
        imported = request('POST', api + '/test-runs/import', payload)
        assert imported['matched'] == len(payload['results']) and not imported['unmatched'] and not imported['outOfScope']
        saved = request('GET', api + '/test-runs/' + str(imported['runId']))
    assert saved['environment'] == 'dev'
    assert {x['testId']: x['status'] for x in saved['items']} == {x['testCaseId']: x['status'] for x in payload['results']}
    assert {x['testId']: x['executedAt'] for x in saved['items']} == {x['testCaseId']: x['executedAt'] for x in payload['results']}
    # Definitions/automation links were already read back after their mutations. Publishing changes
    # executionStatus only; the search readback exposes that field for all affected cases in one call.
    wanted = {result['testCaseId'] for result in payload['results']}
    cases = [case for case in request('GET', api + '/test-cases?featureId=' + FEATURE + '&limit=200') if case['testId'] in wanted]
    assert {case['testId'] for case in cases} == wanted
    for case in cases:
        assert case['featureId'] == FEATURE and case['acId'] == (AC if case['testId'].startswith('TC-DIS-COMP-') else 'AC-01')
        assert case['executionStatus'] == next(x['status'] for x in payload['results'] if x['testCaseId'] == case['testId'])
    label = 'production' if base == 'http://tcm.local' else 'stage'
    record = dict(endpoint=base, verified=True, run=saved, cases=cases)
    (audit / ('tcm-' + label + '-run.md')).write_text('# TCM run readback — ' + base + '\n\n```json\n' + json.dumps(record, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=base, verified=True, runId=saved['id'], statuses=[x['status'] for x in saved['items']])), flush=True)

def ensure_legacy_cases(audit):
    """Preserve production's existing CRUD contract; fill missing stage counterparts."""
    transport.BASE = 'http://tcm.local'
    prod = transport.client()
    canonical = [prod('GET', transport.API + '/test-cases/TC-DIS-' + f'{i:03}') for i in range(1, 8)]
    transport.BASE = 'http://localhost:18100'
    stage = transport.client()
    feature = stage('GET', transport.API + '/features/' + FEATURE)
    ac = next(x for x in feature['acceptanceCriteria'] if x['acId'] == 'AC-01')
    current = {x['testId']: x for x in stage('GET', transport.API + '/test-cases?featureId=' + FEATURE + '&limit=200')}
    created = []
    for case in canonical:
        if case['testId'] in current:
            continue
        payload = {key: case[key] for key in ('title', 'description', 'preconditions', 'expectedResult', 'priority', 'severity', 'testType', 'tags') if case.get(key) is not None}
        payload.update(testId=case['testId'], featureId=FEATURE, acKey='AC-01', acceptanceCriterionId=ac['id'],
                       status='ACTIVE', apiAutomationIds=[case['testId']], uiAutomationIds=[],
                       steps=[{k: s[k] for k in ('stepOrder', 'actionText', 'expectedText') if s.get(k) is not None} for s in case.get('steps', [])])
        stage('POST', transport.API + '/test-cases', payload)
        saved = stage('GET', transport.API + '/test-cases/' + case['testId'])
        assert saved['featureId'] == FEATURE and saved['acId'] == 'AC-01' and saved['automation'] is True
        assert saved['title'] == case['title'] and saved['expectedResult'] == case['expectedResult']
        created.append(case['testId'])
    (audit / 'tcm-stage-crud-alignment.md').write_text('# Stage CRUD alignment\n\nExisting production CRUD contract preserved; missing stage cases copied and read back: ' + ', '.join(created) + '.\n', encoding='utf-8')
    print(json.dumps(dict(stageCasesCreated=created, verified=True)), flush=True)

if __name__ == '__main__':
    sys.stdout.reconfigure(encoding='utf-8')
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--audit', type=Path, required=True)
    parser.add_argument('--results', type=Path)
    parser.add_argument('--results-only', action='store_true')
    parser.add_argument('--align-legacy', action='store_true')
    args = parser.parse_args()
    if args.align_legacy:
        ensure_legacy_cases(args.audit)
        sys.exit(0)
    for base in ['http://tcm.local', 'http://localhost:18100']:
        if args.results_only:
            assert args.results
            publish(base, args.audit, args.results)
        else:
            sync(base, args.audit, args.results)

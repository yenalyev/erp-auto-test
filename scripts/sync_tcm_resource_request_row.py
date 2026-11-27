"""Resource request row contract and actual results; explicit TCM endpoints only."""
import argparse
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_location_region_archive import publish

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-25/resource-request-row-r1'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-ENTITY-CHANGE'
AC = 'AC-11'
TEXT = ('Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває '
        'перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; '
        'посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.')
SCENARIOS = [
    ('TC-ECR-RES-UI-002', 'resourceOpenRequestWholeRowOpensDetails', 'Відкриті запити: кожна комірка та вільне місце рядка'),
    ('TC-ECR-RES-UI-003', 'resourceClosedRequestWholeRowOpensDetails', 'Закриті запити: кожна комірка та вільне місце рядка'),
    ('TC-ECR-RES-UI-004', 'resourceRowSelectsCorrectRequestAndLinkStillWorks', 'Два сусідні запити: правильний запис та посилання ресурсу'),
]


def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# ' + name + '\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')


def clients():
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    for label, server, url in [('production', 'tcm-ai-prod', 'http://tcm.local'),
                               ('stage', 'tcm-ai', 'http://localhost:18100')]:
        yield label, TcmClient(url, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])


def sync(client):
    path = PREFIX + '/features/' + FEATURE
    feature = client.request('GET', path)
    found = client.request('GET', PREFIX + '/test-cases?featureId=' + FEATURE + '&limit=200')
    save(('production' if client.base_url == 'http://tcm.local' else 'stage') + '-before',
         dict(feature=feature, cases=found))
    # Preserve all previously agreed criteria and documentation; append only the new contract.
    doc = feature.get('documentation') or ''
    marker = '## AC-11 — Клікабельний рядок запиту на ресурси'
    section = marker + '\n\n' + TEXT + '\n'
    old = next((a for a in feature['acceptanceCriteria'] if a['acId'] == AC), None)
    assert old is None or 'ряд' in old['text'], 'AC-11 already has a different contract'
    if marker not in doc:
        doc = doc.rstrip() + '\n\n' + section
    else:
        assert section.strip() in doc, 'Existing section differs; inspect before replacing'
    client.request('PUT', path, dict(documentation=doc))
    ac = client.request('PUT' if old else 'POST', PREFIX +
        (f"/acceptance-criteria/{old['id']}" if old else '/acceptance-criteria'),
        dict(featureId=FEATURE, acKey=AC, text=TEXT))
    saved = []
    for test_id, method, title in SCENARIOS:
        case_path = PREFIX + '/test-cases/' + test_id
        current = client.get_optional(case_path)
        assert current is None or method in (current.get('description') or ''), 'Conflicting test ID: ' + test_id
        payload = dict(testId=test_id, featureId=FEATURE, acKey=AC, acceptanceCriterionId=ac['id'],
            title=title, description=f'ResourceRequestRowUiTest#{method}; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md',
            preconditions='ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.',
            expectedResult=TEXT, status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI',
            automation=True, apiAutomationIds=[], uiAutomationIds=[test_id], tags='resource-requests,row-click,ui,automated',
            steps=[dict(stepOrder=1, actionText=title + ': справжній клік Playwright, без прямого відкриття detail URL.',
                        expectedText='URL містить ID вибраного запиту; завантажені причина та дані саме цього запису.'),
                   dict(stepOrder=2, actionText='Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.',
                        expectedText='Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET.')])
        client.request('PUT' if current else 'POST', case_path if current else PREFIX+'/test-cases', payload)
        actual = client.request('GET', case_path)
        for key in ['title', 'description', 'expectedResult', 'uiAutomationIds', 'steps', 'automation']:
            assert actual[key] == payload[key], (test_id, key)
        assert actual['acId'] == AC and actual['featureId'] == FEATURE
        saved.append(actual)
    checked = client.request('GET', path)
    assert checked['documentation'] == doc
    assert next(a['text'] for a in checked['acceptanceCriteria'] if a['acId'] == AC) == TEXT
    assert {a['acId']: a['text'] for a in feature['acceptanceCriteria'] if a['acId'] != AC} == {
        a['acId']: a['text'] for a in checked['acceptanceCriteria'] if a['acId'] != AC}
    return dict(endpoint=client.base_url, featureId=checked['id'], criterion=AC, cases=saved, verified=True)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--inspect', action='store_true')
    parser.add_argument('--sync', action='store_true')
    parser.add_argument('--run-dir', type=Path)
    args = parser.parse_args()
    for label, client in clients():
        try:
            if args.inspect:
                feature = client.request('GET', PREFIX+'/features/'+FEATURE)
                cases = client.request('GET', PREFIX+'/test-cases?featureId='+FEATURE+'&limit=200')
                save(label+'-existing', dict(feature=feature, cases=cases))
                print(label, 'feature', feature['id'], 'AC', [(a['acId'], a['text'][:85]) for a in feature['acceptanceCriteria']])
                print(label, 'cases', str(cases)[:200])
            if args.sync:
                result = sync(client)
                save(label+'-contract-readback', result)
                print(label, 'contract verified', result['featureId'])
            if args.run_dir:
                import xml.etree.ElementTree as ET
                root = ET.parse(args.run_dir/'surefire-reports/testng-results.xml').getroot()
                mapping = {method:test_id for test_id, method, _ in SCENARIOS}
                mapping['resourceComparisonAndRejection'] = 'TC-ECR-RES-UI-001'
                configs = [dict(method=n.get('name'), status=n.get('status'), message=n.findtext('exception/message'))
                           for n in root.findall('.//test-method') if n.get('is-config') == 'true' and n.get('status') != 'PASS']
                grouped = {}
                instances = []
                for n in root.findall('.//test-method'):
                    if n.get('is-config') == 'true' or n.get('name') not in mapping: continue
                    status = {'PASS':'PASS', 'FAIL':'FAIL', 'SKIP':'SKIPPED'}[n.get('status')]
                    result = dict(testCaseId=mapping[n.get('name')], status=status,
                        durationMs=int(n.get('duration-ms', '0')), executedAt=n.get('started-at')[:19],
                        errorMessage=(n.findtext('exception/message') or '')[:5000] or None)
                    instances.append(dict(result, method=n.get('name'),
                        params=[p.findtext('value') for p in n.findall('./params/param')]))
                    previous = grouped.get(result['testCaseId'])
                    if previous:
                        previous['durationMs'] += result['durationMs']
                        if {'PASS':0, 'SKIPPED':1, 'FAIL':2}[status] > {'PASS':0, 'SKIPPED':1, 'FAIL':2}[previous['status']]:
                            previous.update(status=status, errorMessage=result['errorMessage'])
                    else:
                        grouped[result['testCaseId']] = dict(result)
                results = list(grouped.values())
                assert results, 'No actual execution'
                payload = dict(remoteRunId=args.run_dir.name, environment='dev', suite='entity-change-requests',
                    runName='Клікабельний рядок запиту на ресурси — '+args.run_dir.name, results=results)
                save(args.run_dir.name+'-actual-results', dict(payload=payload, instances=instances, configurationFailures=configs))
                result = publish(client, payload, FEATURE)
                save(args.run_dir.name+'-'+label+'-run-readback', result)
                print(label, 'run verified', result['run']['id'])
        except Exception as error:
            save(label+'-blocked', dict(endpoint=client.base_url, error=str(error)))
            print(label, type(error).__name__, str(error)[:300])


if __name__ == '__main__': main()

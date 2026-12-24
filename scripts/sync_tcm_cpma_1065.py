"""Scoped CPMA-1065 definition/result sync; credentials remain in memory."""
import argparse
import concurrent.futures
import json
from pathlib import Path
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_mshp_excel import import_run

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-19/cpma-1065-r1'
FEATURE = 'REQ-RVW-BOM'
AC = ('Для інвентаризаційної службової партії «Без №» без production record та без підтвердженого '
      'зовнішнього походження застосовується остання техкарта, що вже існувала до переміщення. '
      'Карта, створена першою в той самий календарний день Europe/Kyiv, також застосовується: '
      'B×2 → A×1, інвентаризація A=10, FIFO-видача 4 A дає суму B=8, точне переміщення у журналі '
      'за фільтром B та isProduct=true. Контроль із картою на три дні раніше дає той самий результат. '
      'За відсутності карти на дату переміщення ресурс залишається атомарним. Читання не змінює залишків.')
SPECS = [
    ('TC-RVW-BOM-031', 'Інвентаризаційна партія: техкарта раніше того самого дня',
     'ResourceViewerBomApiTest#testInventoryCreatedProductFallsBackToHistoricalTechMap', False),
    ('TC-RVW-BOM-038', 'Інвентаризаційна партія: контроль техкарти на три дні раніше',
     'ResourceViewerBomApiTest#testInventoryFallbackWithThreeDayOldMap', False),
    ('TC-UI-RVW-BOM-001', 'UI: пошук B у видачі інвентаризаційної A з картою того самого дня',
     'ResourceViewerUiTest#inventorySameDayMapIsVisibleByComponent', True),
]

def save(name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / (name + '.md')).write_text('# TCM readback\n\n```json\n' +
        json.dumps(value, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')

def sync(item, payload):
    name, base = item
    cfg = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient(base, cfg['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    prefix = '/api/ai/projects/1'
    path = prefix + '/features/' + FEATURE
    feature = client.request('GET', path)
    ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-11')
    if payload:
        body = json.loads(Path(payload).read_text(encoding='utf-8'))
        body['featureId'] = feature['id']
        if name == 'tcm-ai':
            saved = import_run(client, body)['readback']
        else:
            run = client.request('POST', prefix + '/test-runs/import', body)
            assert run['matched'] == len(body['results']) and not run['unmatched'] and not run['outOfScope']
            saved = client.request('GET', prefix + '/test-runs/' + str(run['runId']))
        assert saved['environment'] == 'dev'
        assert {r['testId']: r['status'] for r in saved['items']} == {r['testCaseId']: r['status'] for r in body['results']}
        save(name + '-' + body['remoteRunId'], saved)
        print(json.dumps(dict(base=base, runId=saved['id'], remoteRunId=body['remoteRunId'])), flush=True)
        return
    save(name + '-feature-before', feature)
    client.request('PUT', prefix + '/acceptance-criteria/' + str(ac['id']), dict(text=AC))
    doc = feature.get('documentation') or ''
    marker = '\n\n## CPMA-1065: інвентаризаційна партія й карта того самого дня\n'
    doc = doc.split(marker)[0] + marker + AC + '\n'
    client.request('PUT', path, dict(documentation=doc))
    cases = []
    for tid, title, method, ui in SPECS:
        case_path = prefix + '/test-cases/' + tid
        old = client.get_optional(case_path)
        if old:
            assert old['featureId'] == FEATURE, (tid, old['featureId'])
        age = '−3 дні (потрібна БД)' if tid.endswith('038') else 'той самий календарний день, карта першою'
        data = dict(testId=tid, title=title, featureId=FEATURE, acceptanceCriterionId=ac['id'],
            description='CPMA-1065; ' + method, jiraIssueKey='CPMA-1065', status='ACTIVE',
            priority='HIGH', severity='MAJOR', testType='UI' if ui else 'REGRESSION',
            preconditions='ERP dev; власні динамічні локації та ресурси; ADMIN arrange; системний Resource Viewer read; немає production record.',
            testData='B×2 → A×1; карта: ' + age + '; A=10; видача A=4.',
            expectedResult='Точне переміщення знайдено за B; B=8; isProduct=true. Сторонній target порожній; залишок A=6, фізичний B=0, контроль порожній; cleanup підтверджено GET.',
            tags='resource-viewer,bom,CPMA-1065,automated',
            apiAutomationIds=[] if ui else [tid], uiAutomationIds=[tid] if ui else [],
            steps=[dict(stepOrder=1, actionText='Створити карту B×2 → A×1; дата: ' + age,
                        expectedText='Карта існує до інвентаризації та видачі.'),
                   dict(stepOrder=2, actionText='Інвентаризацією встановити A=10, закрити сесію; FIFO-видача 4 A сьогодні.', expectedText='A=6; production record відсутній.'),
                   dict(stepOrder=3, actionText=('Через UI встановити власного отримувача, вибрати B та натиснути Шукати.' if ui else 'GET Resource Viewer за B і власним отримувачем; звірити точний relocationId; повторити зі стороннім ресурсом.'),
                        expectedText='Точне переміщення A, сума B=8; API isProduct=true; залишки незмінні.')])
        client.request('PUT' if old else 'POST', case_path if old else prefix + '/test-cases', data)
        saved = client.request('GET', case_path)
        for key in ('title', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'jiraIssueKey'):
            assert saved[key] == data[key], (base, tid, key)
        assert saved['automation'] is True
        cases.append(saved)
    saved_feature = client.request('GET', path)
    assert next(a for a in saved_feature['acceptanceCriteria'] if a['acId'] == 'AC-11')['text'] == AC
    assert saved_feature['documentation'] == doc
    save(name + '-definitions-readback', dict(base=base, feature=saved_feature, cases=cases))
    print(json.dumps(dict(base=base, featureId=feature['id'], casesVerified=len(cases))), flush=True)

if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--payload')
    args = parser.parse_args()
    with concurrent.futures.ThreadPoolExecutor() as pool:
        jobs = [pool.submit(sync, item, args.payload) for item in
                [('tcm-ai-prod', 'http://tcm.local'), ('tcm-ai', 'http://localhost:18100')]]
        for job in jobs:
            job.result()

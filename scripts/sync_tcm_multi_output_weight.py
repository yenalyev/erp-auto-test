"""Synchronize only the extra multi-output weight AC/cases; preserve existing records."""
import argparse
import json
import re
import tomllib
import os
import urllib.request
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-MFG-MULTI-OUTPUT'
CASES = [
    ('TC-TM-MO-API-012', 'AC-13', 'Десять незалежних ваг після перестановки й редагування', 'tenOutputWeightsSurviveReorderAndEdit'),
    ('TC-TM-MO-API-013', 'AC-14', 'Сума ваг і помилка десятого виходу перевіряються атомарно', 'tenthOutputAndSummedWeightValidationAreAtomic'),
    ('TC-TM-MO-API-014', 'AC-15', 'Виготовлення десяти виходів із різними вагами', 'manufactureTenWeightedOutputsAndReverseStock'),
    ('TC-TM-MO-API-015', 'AC-16', 'Сума ваг десяти виходів враховує норму кожного', 'tenOutputWeightBalanceUsesEachQuantity'),
    ('TC-TM-MO-API-016', 'AC-16', 'Вага одиниці не ділиться на норму виходу', 'tenOutputUnitWeightsAreNotDividedByQuantities'),
    ('TC-TM-MO-UI-008', 'AC-13', 'Форма зберігає десять різних ваг і валідує останній вихід', 'createAndReopenTenDifferentOutputWeights'),
    ('TC-TM-MO-UI-009', 'AC-16', 'Форма враховує кількість кожного з десяти виходів у сумі ваг', 'tenOutputFormBalanceUsesPerItemWeightsAndAmounts'),
]


def synchronize(client):
    path = PREFIX + '/features/' + FEATURE
    before = client.request('GET', path)
    doc = (ROOT / 'docs/TECH-MAP-MULTI-OUTPUT-WEIGHT.md').read_text(encoding='utf-8')
    marker = '\n\n<!-- multi-output-weight-20261126 -->\n'
    documentation = (before.get('documentation') or '').split(marker)[0] + marker + doc
    client.request('PUT', path, {'documentation': documentation})
    acs = {a['acId']: a for a in before['acceptanceCriteria']}
    expected = dict(re.findall(r'^- (AC-\d+): (.+)$', doc, re.M))
    for key, text in expected.items():
        existing = acs.get(key)
        body = dict(featureId=FEATURE, acKey=key, text=text)
        client.request('PUT' if existing else 'POST', PREFIX + '/acceptance-criteria' +
                       ('/' + str(existing['id']) if existing else ''), body)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for test_id, ac, title, method in CASES:
        case_path = PREFIX + '/test-cases/' + test_id
        existing = client.get_optional(case_path)
        ui = '-UI-' in test_id
        cls = 'TechMapMultiOutputUiTest' if ui else 'TechMapMultiOutputApiTest'
        code = ('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/tech_map/') + cls + '.java'
        body = dict(testId=test_id, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'], title=title,
                    description=code + '#' + method, expectedResult=expected[ac], status='ACTIVE', priority='HIGH',
                    testType='UI' if ui else 'FUNCTIONAL', tags='multi-output,weight,10-outputs',
                    preconditions='ERP dev; ADMIN; власні динамічні локації та 10 різних ресурсів. Незалежні межі ваги на одну штуку.',
                    apiAutomationIds=[] if ui else [test_id], uiAutomationIds=[test_id] if ui else [],
                    steps=[dict(stepOrder=1, actionText='Підготувати власні work/control локації та 10 вихідних ресурсів.', expectedText='ID відстежуються для cleanup.'),
                           dict(stepOrder=2, actionText='Виконати ' + cls + '.' + method, expectedText=expected[ac]),
                           dict(stepOrder=3, actionText='Повторний GET та cleanup лише своїх ID.', expectedText='Збережений стан та архівація підтверджені.')])
        client.request('PUT' if existing else 'POST', case_path if existing else PREFIX + '/test-cases', body)
        saved = client.request('GET', case_path)
        assert saved['featureId'] == FEATURE and saved['acId'] == ac
        for key in ['title', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'status']:
            assert saved[key] == body[key], key
    saved = client.request('GET', path)
    assert saved['documentation'] == documentation
    assert all(next(a['text'] for a in saved['acceptanceCriteria'] if a['acId'] == key) == text for key, text in expected.items())
    weight_path = PREFIX + '/features/REQ-RES-WEIGHT'
    weight_before = client.request('GET', weight_path)
    weight_doc = (ROOT / 'docs/REQ-RES-WEIGHT.md').read_text(encoding='utf-8')
    clarification = re.search(r'^- AC-06: (.+)$', weight_doc, re.M).group(1)
    existing_ac = next((a for a in weight_before['acceptanceCriteria'] if a['acId'] == 'AC-06'), None)
    client.request('PUT' if existing_ac else 'POST', PREFIX + '/acceptance-criteria' +
                   ('/' + str(existing_ac['id']) if existing_ac else ''),
                   dict(featureId='REQ-RES-WEIGHT', acKey='AC-06', text=clarification))
    weight_marker = '\n\n<!-- per-item-weight-20261126 -->\n'
    weight_documentation = (weight_before.get('documentation') or '').split(weight_marker)[0] + weight_marker + clarification
    client.request('PUT', weight_path, dict(documentation=weight_documentation))
    weight_saved = client.request('GET', weight_path)
    assert weight_saved['documentation'] == weight_documentation
    assert next(a['text'] for a in weight_saved['acceptanceCriteria'] if a['acId'] == 'AC-06') == clarification
    return dict(featureDbId=saved['id'], weightFeatureDbId=weight_saved['id'], cases=[c[0] for c in CASES], verified=True)


def publish(client, xml_path, run_id, case_id=None):
    import sync_tcm_tech_map_multi_output as base
    methods = {method: test_id for test_id, _, _, method in base.CASES + CASES}
    if case_id:
        methods = {method: test_id for method, test_id in methods.items() if test_id == case_id}
        assert methods, 'Unknown selected case'
    tree = ET.parse(xml_path)
    results = []
    for method in tree.findall('.//test-method'):
        if method.get('is-config') == 'true' or method.get('name') not in methods:
            continue
        results.append(dict(testCaseId=methods[method.get('name')],
                            status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
                            durationMs=int(method.get('duration-ms', '0')),
                            errorMessage=(method.findtext('exception/message') or '').strip()[:6000] or None))
    assert len(results) == len(methods) and {r['testCaseId'] for r in results} == set(methods.values())
    feature = client.request('GET', PREFIX + '/features/' + FEATURE)
    body = dict(remoteRunId=run_id, runName='Різна вага: 10 виходів та суміжна регресія' + (' — ретест ' + case_id if case_id else ''), featureId=feature['id'],
                environment='dev', suite='tech-map-multi-output', results=results)
    try:
        imported = client.request('POST', PREFIX + '/test-runs/import', body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error) or client.base_url != 'http://localhost:18100':
            raise
        token = os.getenv('TCM_AUTOTEST_TOKEN')
        if not token:
            values = dict(line.partition('=')[::2] for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines()
                          if '=' in line and not line.lstrip().startswith('#'))
            token = values['TCM_AUTOTEST_TOKEN'].strip().strip('"\'')
        request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                    headers={'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'},
                    data=json.dumps(body, ensure_ascii=False).encode('utf-8'))
        with urllib.request.urlopen(request, timeout=30) as response:
            imported = json.load(response)
    run = client.request('GET', PREFIX + '/test-runs/' + str(imported['runId']))
    assert {i['testId']: i['status'] for i in run['items']} == {i['testCaseId']: i['status'] for i in results}
    assert run['environment'] == 'dev'
    return dict(imported=imported, results=results, verified=True)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', type=Path)
    parser.add_argument('--run-id', default='multi-output-weight-dev-20261126-r1')
    parser.add_argument('--case-id', help='Publish only this actual rerun, preserving the original run')
    parser.add_argument('--out', type=Path, required=True)
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    lines = ['# TCM: різна вага багатьох виходів', '']
    for name, endpoint, server in [('production', 'http://tcm.local', 'tcm-ai-prod'), ('stage', 'http://localhost:18100', 'tcm-ai')]:
        client = TcmClient(endpoint, config['mcp_servers'][server]['env']['TCM_AI_TOKEN'])
        try:
            result = synchronize(client)
            if args.results:
                result['run'] = publish(client, args.results, args.run_id, args.case_id)
            print(name, 'verified', result['featureDbId'])
        except Exception as error:
            result = dict(error=str(error))
            print(name, type(error).__name__, str(error)[:200])
        lines += ['## ' + name, '', endpoint, '', '```json', json.dumps(result, ensure_ascii=False, indent=2), '```', '']
    args.out.write_text('\n'.join(lines), encoding='utf-8')


if __name__ == '__main__':
    main()

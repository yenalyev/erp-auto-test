"""Maintain AC-13 and its four automated cases. Production writes use tcm-ai-prod MCP."""
from __future__ import annotations
import argparse
import json
import os
from pathlib import Path
import re
import tomllib
import urllib.request
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'
FEATURE = 'REQ-WMS-007'
PREFIX = '/api/ai/projects/1'


def payload():
    doc = (ROOT / 'docs/REQ-WMS-007-leaf-stock.md').read_text(encoding='utf-8')
    ac = re.search(r'^- \*\*AC-13:\*\* (.+)$', doc, re.M).group(1)
    cases = []
    source = (ROOT / 'src/test/java/com/erp/tests/ui/InventoryLeafStockUiTest.java').read_text(encoding='utf-8')
    for test_id, title, body in re.findall(r'^### (TC-INV-LEAF-UI-\d+) — (.+?) \[AC-13\]\n(.*?)(?=^### |^## |\Z)', doc, re.M | re.S):
        class_name, method = re.search(r'Автотест: `(\w+)#(\w+)`', body).groups()
        assert f'@TestCaseId("{test_id}")' in source and f'void {method}(' in source
        expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
        cases.append(dict(projectId=1, featureId=FEATURE, acKey='AC-13', testId=test_id,
            title=title, description=f'{class_name}#{method}; src/test/java/com/erp/tests/ui/{class_name}.java; suite inventory-leaf-stock. '+body.strip(),
            preconditions='ERP dev, ADMIN; динамічні root, target, control, supplier; Chrome; без JDBC/SSH.',
            testData='InventoryLeafStockFixture; target=7.25, control=99, child=3.5 або 0; унікальні ресурс та партії. Cleanup власних даних із повторним GET.',
            expectedResult=expected, priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI',
            tags='inventory,leaf,location,hierarchy,automated,dev', apiAutomationIds=[], uiAutomationIds=[test_id],
            steps=[dict(stepOrder=i, actionText=action, expectedText=expected)
                   for i, action in enumerate(re.findall(r'^\d+\. (.+)$', body, re.M), 1)]))
    assert len(cases) == 4
    return dict(featureId=FEATURE, acKey='AC-13', text=ac, documentation=doc, cases=cases)


def local_client():
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    return TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])


def sync_local(data):
    client = local_client()
    path = f'{PREFIX}/features/{FEATURE}'
    before = client.request('GET', path)
    documentation = before.get('documentation') or ''
    marker = '\n## Локація без дочірніх структур — AC-13\n'
    documentation = documentation.split(marker)[0] + marker + '\n' + data['documentation']
    client.request('PUT', path, dict(documentation=documentation))
    criteria = {a['acId']: a for a in before['acceptanceCriteria']}
    current = criteria.get('AC-13')
    client.request('PUT' if current else 'POST',
        f"{PREFIX}/acceptance-criteria/{current['id']}" if current else f'{PREFIX}/acceptance-criteria',
        dict(featureId=FEATURE, acKey='AC-13', text=data['text']))
    for case in data['cases']:
        case_path = f"{PREFIX}/test-cases/{case['testId']}"
        existing = client.get_optional(case_path)
        if existing:
            assert existing['featureId'] == FEATURE and existing['acId'] == 'AC-13', 'Refuse unrelated case ID collision'
        client.request('PUT' if existing else 'POST', case_path if existing else f'{PREFIX}/test-cases', case)
        saved = client.request('GET', case_path)
        for field in ['title', 'description', 'expectedResult', 'status', 'testType', 'preconditions', 'testData', 'steps']:
            if field == 'steps':
                assert [(x['actionText'], x.get('expectedText')) for x in saved[field]] == [(x['actionText'], x.get('expectedText')) for x in case[field]]
            else:
                assert saved[field] == case[field], (case['testId'], field)
        assert saved['uiAutomationIds'] == case['uiAutomationIds'] and saved['automation']
    feature = client.request('GET', path)
    assert feature['documentation'] == documentation
    saved_ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == 'AC-13')
    assert saved_ac['text'] == data['text']
    assert set(saved_ac['testIds']) == {c['testId'] for c in data['cases']}
    return dict(baseUrl=client.base_url, featureDbId=feature['id'], ac=saved_ac, casesVerified=4)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync-local', action='store_true')
    parser.add_argument('--import-results', type=Path)
    args = parser.parse_args()
    AUDIT.mkdir(parents=True, exist_ok=True)
    data = payload()
    (AUDIT/'leaf-stock-tcm-payload.json').write_text(json.dumps(data, ensure_ascii=False, indent=2), encoding='utf-8')
    if args.sync_local:
        result = sync_local(data)
        (AUDIT/'leaf-stock-tcm-local-sync.json').write_text(json.dumps(result, ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(result, ensure_ascii=False))
    if args.import_results:
        client = local_client()
        feature = client.request('GET', f'{PREFIX}/features/{FEATURE}')
        body = json.loads(args.import_results.read_text(encoding='utf-8'))
        body['featureId'] = feature['id']
        try:
            result = client.request('POST', f'{PREFIX}/test-runs/import', body)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error):
                raise
            # Older local TCM exposes imports through its autotest API.
            values = {}
            for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
                key, separator, value = line.partition('=')
                if separator and not key.lstrip().startswith('#'):
                    values[key.strip()] = value.strip().strip('"\'')
            token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
            headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
            request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}", headers=headers)
            with urllib.request.urlopen(request, timeout=90) as response:
                suite = json.load(response)
            assert {r['testCaseId'] for r in body['results']} <= set(suite['automationTestIds'])
            request = urllib.request.Request(f'{client.base_url}/api/autotest/runs', method='POST',
                data=json.dumps(body, ensure_ascii=False).encode('utf-8'), headers=headers)
            with urllib.request.urlopen(request, timeout=90) as response:
                result = json.load(response)
        run = client.request('GET', f"{PREFIX}/test-runs/{result['runId']}")
        assert {r['testId']: r['status'] for r in run['items']} == {r['testCaseId']: r['status'] for r in body['results']}
        assert result['matched'] == len(body['results']) and not result['unmatched'] and not result['outOfScope']
        assert run['environment'] == 'dev'
        (AUDIT/f"{body['remoteRunId']}-tcm-local-run.json").write_text(json.dumps(dict(result=result, run=run), ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(result))

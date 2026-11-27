"""Idempotent REQ-INV-REVERT synchronization to the explicitly configured TCM endpoints."""
import argparse
import json
import re
import tomllib
import os
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-INV-REVERT'
PREFIX = '/api/ai/projects/1'


def import_run(client, results):
    feature = client.request('GET', f'{PREFIX}/features/{FEATURE}')
    body = json.loads(results.read_text(encoding='utf-8'))
    body['featureId'] = feature['id']
    try:
        imported = client.request('POST', f'{PREFIX}/test-runs/import', body)
    except RuntimeError as error:
        if client.base_url != 'http://localhost:18100' or 'HTTP 405' not in str(error):
            raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, separator, value = line.partition('=')
            if separator and not key.lstrip().startswith('#'):
                values[key.strip()] = value.strip().strip('"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            suite = json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(suite['automationTestIds'])
        request = urllib.request.Request(f'{client.base_url}/api/autotest/runs', method='POST',
                                        data=json.dumps(body, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=60) as response:
            imported = json.load(response)
    run = client.request('GET', f"{PREFIX}/test-runs/{imported['runId']}")
    assert not imported['unmatched'] and not imported['outOfScope']
    assert run['environment'] == 'dev'
    assert {x['testId']: x['status'] for x in run['items']} == {x['testCaseId']: x['status'] for x in body['results']}
    return dict(endpoint=client.base_url, featureId=FEATURE, featureDbId=feature['id'], importResponse=imported, run=run)


def sync(client, results=None):
    document = (ROOT / 'docs/REQ-INV-REVERT.md').read_text(encoding='utf-8')
    path = f'{PREFIX}/features/{FEATURE}'
    current = client.get_optional(path)
    feature = dict(projectId=1, featureId=FEATURE, parentFeatureId='REQ-WMS-003', module='WMS',
                   title='Інвентаризація — можливість відмінити запис про інвентаризацію',
                   description='Скасування останньої проведеної за сьогодні інвентаризації: точний rollback і повернення запису в запити.',
                   priority='HIGH', documentation=document)
    client.request('PUT' if current else 'POST', path if current else f'{PREFIX}/features', feature)
    saved = client.request('GET', path)
    assert saved['documentation'] == document and saved['parentFeatureId'] == 'REQ-WMS-003'
    acs = {ac['acId']: ac for ac in saved['acceptanceCriteria']}
    criteria = dict(re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', document, re.M))
    for key, text in criteria.items():
        old = acs.get(key)
        client.request('PUT' if old else 'POST', f"{PREFIX}/acceptance-criteria/{old['id']}" if old else f'{PREFIX}/acceptance-criteria',
                       dict(featureId=FEATURE, acKey=key, text=text))
    saved = client.request('GET', path)
    acs = {ac['acId']: ac for ac in saved['acceptanceCriteria']}
    for key, text in criteria.items():
        assert acs[key]['text'] == text
    rows = re.findall(r'^\| (TC-INV-REVERT-(API|UI)-\d+) \| (AC-\d+) \| (\w+)#(\w+) \| (.+) \|$', document, re.M)
    for test_id, layer, ac, clazz, method, title in rows:
        case_path = f'{PREFIX}/test-cases/{test_id}'
        old = client.get_optional(case_path)
        java = ROOT / f"src/test/java/com/erp/tests/{'ui' if layer == 'UI' else 'functional/inventory'}/{clazz}.java"
        automated = java.exists() and f'void {method}(' in java.read_text(encoding='utf-8')
        body = dict(projectId=1, featureId=FEATURE, acceptanceCriterionId=acs[ac]['id'], testId=test_id,
                    title=title, description=f'{clazz}#{method}; docs/REQ-INV-REVERT.md; suite inventory-revert. '+criteria[ac],
                    preconditions='ERP dev; ізольовані динамічні root/source/control, ADMIN. Scoped actor для RBAC.',
                    testData='A=10, B=5, C=7 → A=15, B видалено, C=7, D=3. Власні ID; cleanup і GET active=false.',
                    expectedResult=criteria[ac], status='ACTIVE', priority='HIGH', severity='MAJOR',
                    testType='UI' if layer == 'UI' else 'FUNCTIONAL', tags='inventory,revert,automated,dev',
                    apiAutomationIds=[test_id] if automated and layer == 'API' else [],
                    uiAutomationIds=[test_id] if automated and layer == 'UI' else [],
                    steps=[dict(stepOrder=1, actionText=title, expectedText=criteria[ac]),
                           dict(stepOrder=2, actionText='Повторно прочитати процес, залишки, партії та control; виконати cleanup.',
                                expectedText='Збережений стан відповідає очікуванню; control незмінний; власні локації архівовані.')])
        client.request('PUT' if old else 'POST', case_path if old else f'{PREFIX}/test-cases', body)
        checked = client.request('GET', case_path)
        assert checked['testId'] == test_id and checked['title'] == title
        assert checked['automation'] is automated
        for key in ['description', 'preconditions', 'testData', 'expectedResult', 'status', 'priority', 'severity', 'testType', 'tags']:
            assert checked[key] == body[key], (test_id, key)
        assert checked['acId'] == ac
        assert checked['acceptanceCriterionId'] == acs[ac]['id']
        assert checked.get('apiAutomationIds', []) == body['apiAutomationIds']
        assert checked.get('uiAutomationIds', []) == body['uiAutomationIds']
    report = dict(endpoint=client.base_url, featureId=FEATURE, featureDbId=saved['id'], criteriaVerified=len(criteria), casesVerified=len(rows))
    if results:
        report.update(import_run(client, results))
    return report


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--environment', choices=['prod', 'stage'], required=True)
    parser.add_argument('--report', type=Path, required=True)
    parser.add_argument('--results', type=Path)
    parser.add_argument('--only-results', action='store_true')
    args = parser.parse_args()
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    name, endpoint = ('tcm-ai-prod', 'http://tcm.local') if args.environment == 'prod' else ('tcm-ai', 'http://localhost:18100')
    client = TcmClient(endpoint, config['mcp_servers'][name]['env']['TCM_AI_TOKEN'])
    report = import_run(client, args.results) if args.only_results else sync(client, args.results)
    args.report.parent.mkdir(parents=True, exist_ok=True)
    args.report.write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    print(json.dumps({k:v for k,v in report.items() if k != 'run'}, ensure_ascii=True))

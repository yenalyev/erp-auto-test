"""Prepare automated cases and synchronize stage TCM; production writes use tcm-ai-prod MCP."""
from __future__ import annotations
import argparse
import json
import os
import re
import tomllib
import urllib.request
from pathlib import Path

from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_commercial_document_required_fields import verify_case

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-PROD-EMPTY'
AUDIT = ROOT / 'docs/audits/2026-10-21'


def payload():
    documentation = (ROOT / 'docs/REQ-PROD-EMPTY.md').read_text(encoding='utf-8')
    criteria = [dict(featureId=FEATURE, acKey=key, text=text) for key, text in
                re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', documentation, re.M)]
    cases = []
    for test_id, layer, title, ac_key, body in re.findall(
            r'^### (TC-PROD-EMPTY-(API|UI)-\d+) — (.+?) \[(AC-\d+)\]\n(.*?)(?=^### |^## |\Z)',
            documentation, re.M | re.S):
        class_name, method = re.search(r'Автотест: `(\w+)#(\w+)`', body).groups()
        package = 'functional/production' if layer == 'API' else 'ui'
        source = (ROOT / f'src/test/java/com/erp/tests/{package}/{class_name}.java').read_text(encoding='utf-8')
        assert f'@TestCaseId("{test_id}")' in source and f'void {method}(' in source
        actions = re.findall(r'^\d+\. (.+)$', body, re.M)
        expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
        cases.append(dict(projectId=1, featureId=FEATURE, acKey=ac_key, testId=test_id, title=title,
            description=f'{class_name}#{method}; suite production-empty-inputs. '+body.strip(),
            preconditions='ERP dev. Окремо: Керівник локації; Керівник локації + Екіпажі: облік. Права лише на власну виробничу локацію. Chrome; без БД/SSH.',
            testData='ProductionEmptyInputsFixture: власні локація, 3 ресурси, техкарта з 2 inputs, зміна, 2 користувачі. Точні знімки журналу/запасів/партій. Cleanup після кожного виконання та класу.',
            expectedResult=expected, status='ACTIVE', priority='HIGH', severity='MAJOR',
            testType='FUNCTIONAL' if layer == 'API' else 'UI', tags='production,empty-inputs,validation,rbac,automated,dev',
            apiAutomationIds=[test_id] if layer == 'API' else [], uiAutomationIds=[test_id] if layer == 'UI' else [],
            steps=[dict(stepOrder=i, actionText=action, **({'expectedText': expected} if i == len(actions) else {}))
                   for i, action in enumerate(actions, 1)]))
    assert len(criteria) == 4 and len(cases) == 9
    return dict(feature=dict(projectId=1, featureId=FEATURE, parentFeatureId='REQ-MFG-002', module='MFG',
            title='Виробництво — валідація порожніх inputs', priority='HIGH',
            description='Порожня/неповна сировина, порожні поля, атомарність, точне списання, регресія редагування; Керівник локації та Екіпажі: облік.',
            documentation=documentation), criteria=criteria, cases=cases)


def sync_stage(client):
    assert client.base_url == 'http://localhost:18100'
    data = payload()
    prefix = '/api/ai/projects/1'
    client.request('GET', f'{prefix}/features/REQ-MFG-002')
    path = f'{prefix}/features/{FEATURE}'
    before = client.get_optional(path)
    client.request('PUT' if before else 'POST', path if before else f'{prefix}/features', data['feature'])
    feature = client.request('GET', path)
    for key in ('featureId', 'title', 'documentation', 'parentFeatureId'):
        assert feature[key] == data['feature'][key], key
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for ac in data['criteria']:
        current = acs.get(ac['acKey'])
        client.request('PUT' if current else 'POST', f"{prefix}/acceptance-criteria/{current['id']}" if current
                       else f'{prefix}/acceptance-criteria', ac)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for ac in data['criteria']:
        assert acs[ac['acKey']]['text'] == ac['text']
    for case in data['cases']:
        case_path = f"{prefix}/test-cases/{case['testId']}"
        current = client.get_optional(case_path)
        client.request('PUT' if current else 'POST', case_path if current else f'{prefix}/test-cases',
                       dict(case, acceptanceCriterionId=acs[case['acKey']]['id']))
        verify_case(client.request('GET', case_path), case)
    return dict(result='SUCCESS', baseUrl=client.base_url, featureDbId=feature['id'], featureId=FEATURE,
                criteriaVerified=4, casesVerified=9, automationLinksVerified=9)


def import_stage(client, results_path):
    assert client.base_url == 'http://localhost:18100'
    prefix = '/api/ai/projects/1'
    feature = client.request('GET', f'{prefix}/features/{FEATURE}')
    body = json.loads(results_path.read_text(encoding='utf-8'))['tcmImport']
    assert body['environment'] == 'dev'
    expected = {c['testId'] for c in payload()['cases']}
    assert {r['testCaseId'] for r in body['results']} == expected
    body = dict(body, featureId=feature['id'])
    try:
        imported = client.request('POST', f'{prefix}/test-runs/import', body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error): raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, separator, value = line.partition('=')
            if separator and not key.lstrip().startswith('#'): values[key.strip()] = value.strip().strip('"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}",headers=headers)
        with urllib.request.urlopen(request,timeout=90) as response: suite = json.load(response)
        assert set(suite['automationTestIds']) == expected
        request = urllib.request.Request(f'{client.base_url}/api/autotest/runs',method='POST',
                    data=json.dumps(body,ensure_ascii=False).encode('utf-8'),headers=headers)
        with urllib.request.urlopen(request,timeout=90) as response: imported = json.load(response)
    assert imported['matched'] == 9 and not imported['unmatched'] and not imported['outOfScope']
    run = client.request('GET',f"{prefix}/test-runs/{imported['runId']}")
    assert run['environment'] == 'dev' and run['status'] == 'COMPLETED'
    assert {r['testId']:r['status'] for r in run['items']} == {r['testCaseId']:r['status'] for r in body['results']}
    return dict(result='SUCCESS',baseUrl=client.base_url,featureDbId=feature['id'],importResponse=imported,run=run)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--sync-stage', action='store_true')
    parser.add_argument('--import-results', type=Path)
    args = parser.parse_args()
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT/'production-empty-inputs-tcm-payload.json').write_text(json.dumps(payload(), ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    print('Prepared 4 AC / 9 automated cases')
    if args.sync_stage or args.import_results:
        config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
        report = import_stage(client,args.import_results) if args.import_results else sync_stage(client)
        suffix = 'run' if args.import_results else 'sync'
        (AUDIT/f'production-empty-inputs-tcm-stage-{suffix}.json').write_text(json.dumps(report, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
        print(json.dumps({k:v for k,v in report.items() if k!='run'}))

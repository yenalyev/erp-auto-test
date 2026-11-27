"""Read-before-write/read-back local TCM synchronization; production uses tcm-ai-prod MCP."""
import argparse
import json
import re
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'
PREFIX = '/api/ai/projects/1'


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', type=Path)
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    assert client.base_url == 'http://localhost:18100'
    payload = json.loads(re.search(r'```json\n(.*?)\n```',
        (AUDIT / 'alternative-batches-tcm-payload.md').read_text(encoding='utf-8'), re.S)[1])
    path = PREFIX + '/features/' + payload['feature']['featureId']
    before = client.request('GET', path)
    client.request('PUT', path, payload['feature'])
    after = client.request('GET', path)
    for key, value in payload['feature'].items():
        assert after[key] == value, key
    for criterion in payload['criteria']:
        current = next((a for a in after['acceptanceCriteria'] if a['acId'] == criterion['acKey']), None)
        body = dict(criterion, featureId=payload['feature']['featureId'])
        client.request('PUT' if current else 'POST', PREFIX + (f"/acceptance-criteria/{current['id']}"
                       if current else '/acceptance-criteria'), body)
    after = client.request('GET', path)
    for criterion in payload['criteria']:
        assert next(a for a in after['acceptanceCriteria'] if a['acId'] == criterion['acKey'])['text'] == criterion['text']
    verified = []
    for case in payload['cases']:
        case_path = PREFIX + '/test-cases/' + case['testId']
        current = client.get_optional(case_path)
        client.request('PUT' if current else 'POST', case_path if current else PREFIX + '/test-cases', case)
        saved = client.request('GET', case_path)
        for key in ('testId', 'title', 'status', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds'):
            assert saved[key] == case[key], (case['testId'], key)
        assert saved['featureId'] == payload['feature']['featureId'] and saved['acId'] == case['acKey']
        verified.append(case['testId'])
    run = None
    if args.results:
        results_text = args.results.read_text(encoding='utf-8')
        results = json.loads(re.search(r'```json\n(.*?)\n```', results_text, re.S)[1])
        results['featureId'] = after['id']
        try:
            run = client.request('POST', PREFIX + '/test-runs/import', results)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error):
                raise
            # Older local TCM versions expose imports only through the autotest API.
            values = {}
            for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
                key, separator, value = line.partition('=')
                if separator and not key.lstrip().startswith('#'):
                    values[key.strip()] = value.strip().strip('\"\'')
            headers = {'X-TCM-Api-Token': values['TCM_AUTOTEST_TOKEN'], 'Content-Type': 'application/json; charset=utf-8'}
            suite_request = urllib.request.Request(client.base_url + f"/api/autotest/suites/features/{after['id']}", headers=headers)
            with urllib.request.urlopen(suite_request, timeout=60) as response:
                suite = json.load(response)
            assert {r['testCaseId'] for r in results['results']}.issubset(set(suite['automationTestIds']))
            fallback = dict(results, testPlanId=suite['testPlanId'])
            fallback.pop('featureId', None)
            request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                data=json.dumps(fallback, ensure_ascii=False).encode('utf-8'), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                run = json.load(response)
        run_id = run.get('runId', run.get('id'))
        saved_run = client.request('GET', PREFIX + f'/test-runs/{run_id}')
        assert saved_run['environment'] == 'dev' and saved_run['status'] == 'COMPLETED'
        actual = {item['testId']: item['status'] for item in saved_run['items']}
        for result in results['results']:
            assert actual[result['testCaseId']] == result['status']
    report = {'endpoint': client.base_url, 'featureDbId': after['id'], 'verifiedCases': verified,
              'criteria': [c['acKey'] for c in payload['criteria']], 'run': run}
    report_name = args.results.stem + '-local-sync.md' if args.results else 'alternative-batches-local-sync.md'
    (AUDIT / report_name).write_text(
        '# Local TCM synchronization\n\n```json\n' + json.dumps(report, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(report, ensure_ascii=False))


if __name__ == '__main__':
    main()

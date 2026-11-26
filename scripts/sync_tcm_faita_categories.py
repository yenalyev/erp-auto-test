"""Narrow, idempotent category-filter sync to local TCM 18100; production uses MCP."""
import argparse
import json
import os
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parent.parent
AUDIT = ROOT / 'docs/audits/2026-10-30'

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', type=Path)
    args = parser.parse_args()
    token = os.getenv('TCM_AI_TOKEN')
    if not token:
        config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        token = config.get('mcp_servers', {}).get('tcm-ai', {}).get('env', {}).get('TCM_AI_TOKEN')
    if not token:
        for line in (ROOT / '.env').read_text(encoding='utf-8').splitlines():
            if line.startswith('TCM_AI_TOKEN='):
                token = line.split('=', 1)[1].strip().strip('\"\'')
    if not token:
        raise SystemExit('Local TCM token is not configured')
    client = TcmClient('http://localhost:18100', token)
    payload = json.loads((AUDIT / 'faita-category-tcm-contract.json').read_text(encoding='utf-8'))
    documentation = (ROOT / 'docs/REQ-FAITA-MAP.md').read_text(encoding='utf-8')
    saved = {'baseUrl': client.base_url, 'features': [], 'cases': [], 'runs': []}
    feature_ids = {}
    for source in payload['features']:
        path = '/api/ai/projects/1/features/' + source['featureId']
        feature = client.request('GET', path)
        feature_ids[source['featureId']] = feature['id']
        client.request('PUT', path, {'documentation': documentation})
        ac = next((a for a in feature['acceptanceCriteria'] if a['acId'] == source['acKey']), None)
        if ac:
            client.request('PUT', '/api/ai/projects/1/acceptance-criteria/' + str(ac['id']), {'text': source['text']})
        else:
            client.request('POST', '/api/ai/projects/1/acceptance-criteria', source)
        feature = client.request('GET', path)
        assert feature['documentation'] == documentation
        assert next(a for a in feature['acceptanceCriteria'] if a['acId'] == source['acKey'])['text'] == source['text']
        saved['features'].append(feature)
    for source in payload['cases']:
        path = '/api/ai/projects/1/test-cases/' + source['testId']
        existing = client.get_optional(path)
        client.request('PUT' if existing else 'POST', path if existing else '/api/ai/projects/1/test-cases', source)
        case = client.request('GET', path)
        for key in ['title', 'description', 'expectedResult', 'preconditions', 'testData', 'uiAutomationIds', 'steps', 'featureId']:
            assert case[key] == source[key], (source['testId'], key)
        assert case['automation'] is True and case['acId'] == source['acKey']
        saved['cases'].append(case)
    if args.results:
        groups = json.loads(args.results.read_text(encoding='utf-8'))
        for group in groups:
            business_id = group.pop('businessFeatureId')
            if business_id not in feature_ids:
                feature_ids[business_id] = client.request('GET', '/api/ai/projects/1/features/' + business_id)['id']
            group['featureId'] = feature_ids[business_id]
            try:
                run = client.request('POST', '/api/ai/projects/1/test-runs/import', group)
            except RuntimeError as error:
                if 'HTTP 405' not in str(error):
                    raise
                values = {}
                for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8-sig').splitlines():
                    key, sep, value = line.partition('=')
                    if sep and not key.lstrip().startswith('#'):
                        values[key.strip()] = value.strip().strip('\"\'')
                headers = {'X-TCM-Api-Token': values['TCM_AUTOTEST_TOKEN'], 'Content-Type': 'application/json; charset=utf-8'}
                scope = urllib.request.Request(client.base_url + '/api/autotest/suites/features/' + str(group['featureId']), headers=headers)
                with urllib.request.urlopen(scope, timeout=60) as response:
                    prepared = json.load(response)
                assert {r['testCaseId'] for r in group['results']}.issubset(set(prepared['automationTestIds']))
                request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                    data=json.dumps(group, ensure_ascii=False).encode('utf-8'), headers=headers)
                with urllib.request.urlopen(request, timeout=60) as response:
                    run = json.load(response)
            assert run['matched'] == len(group['results']) and not run.get('unmatched') and not run.get('outOfScope')
            run_id = run.get('runId', run.get('id'))
            checked = client.request('GET', '/api/ai/projects/1/test-runs/' + str(run_id))
            assert checked['environment'] == 'dev'
            assert {r['testId']: r['status'] for r in checked['items']} == {r['testCaseId']: r['status'] for r in group['results']}
            saved['runs'].append(checked)
        # Run imports update executionStatus; capture final case state after all historical runs.
        saved['cases'] = [client.request('GET', '/api/ai/projects/1/test-cases/' + c['testId']) for c in payload['cases']]
    output = AUDIT / ('faita-category-local-final-readback.json' if args.results else 'faita-category-local-contract-readback.json')
    output.write_text(json.dumps(saved, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps({'baseUrl': client.base_url, 'features': len(saved['features']), 'cases': len(saved['cases']), 'runs': len(saved['runs'])}))

if __name__ == '__main__':
    main()

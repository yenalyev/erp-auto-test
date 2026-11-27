"""Idempotent local TCM sync; production is handled by tcm-ai-prod MCP."""
import argparse
import json
from pathlib import Path
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'
PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-INV-HELP'

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results', type=Path, nargs='+')
    args = parser.parse_args()
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    # The configured tcm-ai points at 8100, so explicitly select the agreed local endpoint.
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    payload = json.loads((AUDIT/'inventory-request-help-tcm-payload.json').read_text(encoding='utf-8'))
    client.request('GET', f'{PREFIX}/features/REQ-WMS-003')
    path = f'{PREFIX}/features/{FEATURE}'
    existing = client.get_optional(path)
    client.request('PUT' if existing else 'POST', path if existing else f'{PREFIX}/features', payload['feature'])
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    for ac in payload['criteria']:
        current = acs.get(ac['acKey'])
        client.request('PUT' if current else 'POST', f"{PREFIX}/acceptance-criteria/{current['id']}" if current else f'{PREFIX}/acceptance-criteria', ac)
    feature = client.request('GET', path)
    acs = {a['acId']: a for a in feature['acceptanceCriteria']}
    cases = []
    for case in payload['cases']:
        cp = f"{PREFIX}/test-cases/{case['testId']}"
        current = client.get_optional(cp)
        client.request('PUT' if current else 'POST', cp if current else f'{PREFIX}/test-cases', dict(case, acceptanceCriterionId=acs[case['acKey']]['id']))
        saved = client.request('GET', cp)
        for key in ('title', 'description', 'expectedResult', 'status', 'uiAutomationIds'):
            assert saved[key] == case[key], (case['testId'], key)
        normalize = lambda steps: [dict(stepOrder=s['stepOrder'], actionText=s['actionText'], expectedText=s.get('expectedText')) for s in steps]
        assert normalize(saved['steps']) == normalize(case['steps'])
        assert saved['automation'] and saved['featureId'] == FEATURE
        cases.append(saved)
    feature = client.request('GET', path)
    assert feature['documentation'] == payload['feature']['documentation']
    assert feature['parentFeatureId'] == 'REQ-WMS-003'
    for ac in payload['criteria']: assert acs[ac['acKey']]['text'] == ac['text']
    output = dict(baseUrl=client.base_url, feature=feature, cases=cases, result='VERIFIED')
    (AUDIT/'inventory-request-help-local-sync.json').write_text(json.dumps(output, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    for results_path in args.results or []:
        output = import_results(client, feature, payload, results_path)
        encoded = json.dumps(output, ensure_ascii=False, indent=2)+'\n'
        (AUDIT/(results_path.stem+'-local-run.json')).write_text(encoded, encoding='utf-8')
        (AUDIT/'inventory-request-help-local-run.json').write_text(encoded, encoding='utf-8')
    if args.results:
        latest = json.loads(args.results[-1].read_text(encoding='utf-8'))['tcmImport']['results']
        statuses = []
        for result in latest:
            saved = client.request('GET', f"{PREFIX}/test-cases/{result['testCaseId']}")
            assert saved['executionStatus'] == result['status'], result['testCaseId']
            statuses.append(dict(testId=saved['testId'], status=saved['executionStatus'], automation=saved['automation']))
        (AUDIT/'inventory-request-help-local-final-statuses.json').write_text(json.dumps(statuses, ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    print(json.dumps(dict(baseUrl=client.base_url, featureDbId=feature['id'], casesVerified=len(cases), result='VERIFIED')))

def import_results(client, feature, payload, path):
    import os
    import urllib.request
    report = json.loads(path.read_text(encoding='utf-8'))
    body = dict(report['tcmImport'], featureId=feature['id'])
    assert body['environment'] == 'dev'
    assert not report['configurationFailures'], 'Do not publish unclassified configuration failures'
    assert {r['testCaseId'] for r in body['results']} == {c['testId'] for c in payload['cases']}
    try:
        imported = client.request('POST', f'{PREFIX}/test-runs/import', body)
    except RuntimeError as error:
        if 'HTTP 405' not in str(error): raise
        values = {}
        for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
            key, separator, value = line.partition('=')
            if separator and not key.lstrip().startswith('#'): values[key.strip()] = value.strip().strip('\"\'')
        token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
        headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
        # Commit the feature's AUTO plan before the importer opens its REQUIRES_NEW run transaction.
        request = urllib.request.Request(f"{client.base_url}/api/autotest/suites/features/{feature['id']}", headers=headers)
        with urllib.request.urlopen(request, timeout=90) as response: suite = json.load(response)
        assert set(suite['automationTestIds']) == {r['testCaseId'] for r in body['results']}
        request = urllib.request.Request(f'{client.base_url}/api/autotest/runs', method='POST',
            data=json.dumps(body, ensure_ascii=False).encode('utf-8'), headers=headers)
        with urllib.request.urlopen(request, timeout=90) as response: imported = json.load(response)
    assert imported['matched'] == len(body['results']) and not imported['unmatched'] and not imported['outOfScope']
    run = client.request('GET', f"{PREFIX}/test-runs/{imported['runId']}")
    assert run['environment'] == 'dev' and run['status'] == 'COMPLETED'
    assert {r['testId']: r['status'] for r in run['items']} == {r['testCaseId']: r['status'] for r in body['results']}
    return dict(baseUrl=client.base_url, importResponse=imported, run=run, result='VERIFIED')

if __name__ == '__main__': main()

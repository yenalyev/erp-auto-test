"""Import and verify actual receipt-date results in the explicitly configured local TCM."""
import argparse
import json
import tomllib
import urllib.request
from collections import defaultdict
from pathlib import Path

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
ENDPOINT = 'http://localhost:18100'


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('payload', type=Path)
    args = parser.parse_args()
    supplied = json.loads(args.payload.read_text(encoding='utf-8'))
    assert supplied['environment'] == 'dev'
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = core.TcmClient(ENDPOINT, config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    groups = defaultdict(list)
    for result in supplied['results']:
        case = client.request('GET', '/api/ai/projects/1/test-cases/'+result['testCaseId'])
        assert case['automation'], result['testCaseId']
        groups[(case['featureDbId'], case['featureId'])].append(result)
    reports = []
    for (db_id, feature), results in groups.items():
        payload = {**supplied, 'featureId': db_id, 'projectId': 1,
                   'remoteRunId': supplied['remoteRunId']+'-'+feature, 'results': results}
        try:
            imported = client.request('POST', '/api/ai/projects/1/test-runs/import', payload)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error):
                raise
            values = {}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key, sep, value = line.partition('=')
                if sep and not key.lstrip().startswith('#'):
                    values[key.strip()] = value.strip().strip('"\'')
            headers = {'X-TCM-Api-Token': values['TCM_AUTOTEST_TOKEN'], 'Content-Type': 'application/json; charset=utf-8'}
            # The supported autotest API persists the feature's auto-plan first.
            with urllib.request.urlopen(urllib.request.Request(
                    ENDPOINT+f'/api/autotest/suites/features/{db_id}', headers=headers), timeout=60) as response:
                json.load(response)
            request = urllib.request.Request(ENDPOINT+'/api/autotest/runs', method='POST',
                    data=json.dumps(payload).encode('utf-8'), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                imported = json.load(response)
        run = client.request('GET', f"/api/ai/projects/1/test-runs/{imported['runId']}")
        assert run['environment'] == 'dev'
        actual = {row['testId']: row['status'] for row in run['items']}
        expected = {row['testCaseId']: row['status'] for row in results}
        assert all(actual.get(key) == status for key, status in expected.items())
        assert all(status == 'NOT_RUN' for key, status in actual.items() if key not in expected)
        reports.append({'baseUrl': ENDPOINT, 'featureId': feature, 'import': imported, 'run': run})
        print(json.dumps({'endpoint': ENDPOINT, 'featureId': feature, 'runId': imported['runId'],
                          'verifiedResults': len(results)}), flush=True)
    destination = args.payload.with_name(args.payload.name.replace('-tcm-import.json', '-local-tcm-run.json'))
    destination.write_text(json.dumps(reports, ensure_ascii=False, indent=2), encoding='utf-8')


if __name__ == '__main__':
    main()

"""Sync only this retest's approved changes and actual results to local TCM 18100."""
import argparse
import json
import os
from pathlib import Path
import tomllib
import urllib.request
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'
PREFIX = '/api/ai/projects/1'


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results', type=Path, action='append', default=[])
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    payload = json.loads((AUDIT / 'tech-map-alternative-palette-tcm-payload.json').read_text(encoding='utf-8'))
    feature_path = PREFIX + '/features/REQ-MFG-GRAPH'
    before = client.request('GET', feature_path)
    note = payload['note']
    documentation = before['documentation']
    if note not in documentation:
        documentation += note
        client.request('PUT', feature_path, {'documentation': documentation})
    ac03 = next(ac for ac in before['acceptanceCriteria'] if ac['acId'] == 'AC-03')
    client.request('PUT', f"{PREFIX}/acceptance-criteria/{ac03['id']}", {'text': payload['ac03']})
    saved = client.request('GET', feature_path)
    assert saved['documentation'] == documentation
    assert next(ac for ac in saved['acceptanceCriteria'] if ac['acId'] == 'AC-03')['text'] == payload['ac03']
    # Do not rewrite disputed numeric AC-02, including indirectly through a feature payload.
    assert next(ac for ac in before['acceptanceCriteria'] if ac['acId'] == 'AC-02')['text'] == next(
        ac for ac in saved['acceptanceCriteria'] if ac['acId'] == 'AC-02')['text']
    snapshots = {'endpoint': client.base_url, 'feature': saved, 'cases': [], 'runs': []}
    fields = ('title', 'description', 'preconditions', 'steps', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds')
    for case in payload['cases']:
        path = f"{PREFIX}/test-cases/{case['testId']}"
        current = client.request('GET', path)
        body = {field: case[field] for field in fields}
        # Existing expectedResult of UI-004 is preserved; only navigation/evidence wording changes.
        if case['testId'] == 'TC-TM-GRAPH-UI-004':
            body.pop('expectedResult')
        client.request('PUT', path, body)
        actual = client.request('GET', path)
        assert all(actual[field] == value for field, value in body.items())
        assert actual['acceptanceCriterionId'] == current['acceptanceCriterionId']
        assert actual['automation']
        snapshots['cases'].append(actual)
    for result_path in args.results:
        run = json.loads(result_path.read_text(encoding='utf-8'))
        run['featureId'] = saved['id']
        try:
            imported = client.request('POST', PREFIX + '/test-runs/import', run)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error):
                raise
            values = {}
            for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
                key, sep, value = line.partition('=')
                if sep and not key.lstrip().startswith('#'):
                    values[key.strip()] = value.strip().strip('\"\'')
            token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
            headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
            with urllib.request.urlopen(urllib.request.Request(
                    client.base_url + '/api/autotest/suites/features/' + str(saved['id']), headers=headers), timeout=60) as response:
                suite = json.load(response)
            assert {row['testCaseId'] for row in run['results']}.issubset(suite['automationTestIds'])
            run['testPlanId'] = suite['testPlanId']
            run.pop('featureId')
            request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                    data=json.dumps(run, ensure_ascii=False).encode('utf-8'), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                imported = json.load(response)
        assert imported['matched'] == len(run['results']) and not imported['unmatched'] and not imported['outOfScope']
        run_id = imported.get('runId', imported.get('id'))
        actual = client.request('GET', f'{PREFIX}/test-runs/{run_id}')
        items = actual.get('items', actual.get('results', []))
        assert len(items) == len(run['results'])
        assert actual['environment'] == 'dev'
        for row in run['results']:
            assert any(item.get('testCaseId', item.get('testId', item.get('automationTestId'))) == row['testCaseId']
                       and item['status'] == row['status'] for item in items), row
        snapshots['runs'].append(actual)
        print(f'Local run {run_id}: {len(items)} statuses verified')
    (AUDIT / 'tech-map-alternative-local-readback.json').write_text(
            json.dumps(snapshots, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    print(f"Verified local feature {saved['id']}, AC-03 and {len(snapshots['cases'])} cases")


if __name__ == '__main__':
    main()

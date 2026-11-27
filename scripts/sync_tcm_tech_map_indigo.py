"""Sync only the indigo addition, preserving existing graph cases and execution history."""
import argparse
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'
PREFIX = '/api/ai/projects/1'


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--results', type=Path)
    args = parser.parse_args()
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    # tcm-ai points at 8100, so local 18100 must be accessed explicitly.
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    source = json.loads((AUDIT / 'tech-map-indigo-tcm-definitions.json').read_text(encoding='utf-8'))
    feature = source['feature']
    feature_path = f"{PREFIX}/features/{feature['featureId']}"
    before = client.request('GET', feature_path)
    assert before['featureId'] == feature['featureId']
    if not args.results:
        if '#4f39f6' not in (before.get('description') or ''):
            client.request('PUT', feature_path, {'description': (before.get('description') or '')
                           + ' Елементи альтернативних груп мають рамку indigo-600 (#4f39f6).'})
        ac = next(ac for ac in feature['acceptanceCriteria'] if ac['acId'] == 'AC-03')
        old_ac = next((ac for ac in before['acceptanceCriteria'] if ac['acId'] == 'AC-03'), None)
        client.request('PUT' if old_ac else 'POST',
                       f"{PREFIX}/acceptance-criteria/{old_ac['id']}" if old_ac else f'{PREFIX}/acceptance-criteria',
                       dict(featureId=feature['featureId'], acKey='AC-03', text=ac['text']))
    saved = client.request('GET', feature_path)
    # Another graph task may update shared documentation. Preserve its additions and merge ours.
    if 'AC-03' not in (saved.get('documentation') or ''):
        addition = '\n\n## Рамка альтернативних груп (28.10.2026)\n\nAC-03: елемент альтернативної групи має видиму рамку indigo-600 (#4f39f6). Default та non-default; звичайні вузли зберігають оформлення. TC-TM-GRAPH-UI-005 → TechMapGraphUiTest.alternativeGroupElementsHaveIndigoBorder. Звіт: docs/audits/2026-10-28/tech-map-indigo-dev-report.md.\n'
        client.request('PUT', feature_path, {'documentation': (saved.get('documentation') or '') + addition})
        saved = client.request('GET', feature_path)
    assert 'AC-03' in saved['documentation'] and '#4f39f6' in saved['documentation']
    ac = next(ac for ac in saved['acceptanceCriteria'] if ac['acId'] == 'AC-03')
    assert ac['text'] == next(ac['text'] for ac in feature['acceptanceCriteria'] if ac['acId'] == 'AC-03')
    source_case = source['testCase']
    case_path = f"{PREFIX}/test-cases/{source_case['testId']}"
    current = client.get_optional(case_path)
    keys = ('testId', 'title', 'description', 'priority', 'severity', 'status', 'testType',
            'preconditions', 'expectedResult', 'tags', 'apiAutomationIds', 'uiAutomationIds', 'steps')
    body = {key: source_case[key] for key in keys}
    body.update(featureId=feature['featureId'], acceptanceCriterionId=ac['id'])
    if not args.results:
        client.request('PUT' if current else 'POST', case_path if current else f'{PREFIX}/test-cases', body)
    actual = client.request('GET', case_path)
    for key in keys:
        assert actual[key] == body[key], key
    assert actual['automation'] and actual['acceptanceCriterionId'] == ac['id']
    verified = dict(endpoint=client.base_url, featureId=saved['id'], acId=ac['id'], caseId=actual['id'],
                    automation=actual['automation'])
    if args.results:
        run = json.loads(args.results.read_text(encoding='utf-8'))
        run['featureId'] = saved['id']
        try:
            imported = client.request('POST', f'{PREFIX}/test-runs/import', run)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error):
                raise
            # Reuse the older local autotest writer already supported by the graph workflow.
            import os
            import urllib.request
            values = {}
            for line in (ROOT.parent / 'tcm/.env').read_text(encoding='utf-8').splitlines():
                key, separator, value = line.partition('=')
                if separator and not key.lstrip().startswith('#'):
                    values[key.strip()] = value.strip().strip('\"\'')
            token = os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
            headers = {'X-TCM-Api-Token': token, 'Content-Type': 'application/json; charset=utf-8'}
            request = urllib.request.Request(client.base_url + '/api/autotest/suites/features/' + str(saved['id']), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                suite = json.load(response)
            assert {r['testCaseId'] for r in run['results']}.issubset(suite['automationTestIds'])
            run['testPlanId'] = suite['testPlanId']
            run.pop('featureId', None)
            request = urllib.request.Request(client.base_url + '/api/autotest/runs', method='POST',
                                             data=json.dumps(run, ensure_ascii=False).encode('utf-8'), headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                imported = json.load(response)
        assert imported['matched'] == len(run['results']) and not imported['unmatched'] and not imported['outOfScope']
        run_id = imported.get('runId', imported.get('id'))
        readback = client.request('GET', f'{PREFIX}/test-runs/{run_id}')
        items = readback.get('items', readback.get('results', []))
        assert len(items) == len(run['results'])
        for row in run['results']:
            assert any(item.get('testCaseId', item.get('testId', item.get('automationTestId'))) == row['testCaseId']
                       and item['status'] == row['status'] for item in items), row
        verified.update(runId=run_id, resultsVerified=len(items))
        (AUDIT / (run['remoteRunId'] + '-local-readback.json')).write_text(json.dumps(readback, ensure_ascii=False, indent=2), encoding='utf-8')
    (AUDIT / 'tech-map-indigo-local-tcm.json').write_text(json.dumps(verified, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(verified))


if __name__ == '__main__':
    main()

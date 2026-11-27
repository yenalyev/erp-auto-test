"""Idempotent local documentation/case sync; production uses tcm-ai-prod."""
import json
import sys
import tomllib
import urllib.request
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parent.parent
PREFIX = '/api/ai/projects/1'

def client():
    # Explicitly authorized in the 2026-10-29 test-feature chat; never print the value.
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    token = config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN']
    return TcmClient('http://localhost:18100', token)

def main():
    payload = json.loads(Path(sys.argv[1]).read_text(encoding='utf-8-sig'))
    out = Path(sys.argv[2])
    api = client()
    report = {'endpoint': api.base_url}
    try:
        feature = payload['feature'].copy()
        feature.pop('projectId', None)
        feature['documentation'] = (ROOT / 'docs/REQ-CATEGORY-FLAT.md').read_text(encoding='utf-8')
        path = f"{PREFIX}/features/{feature['featureId']}"
        before = api.get_optional(path)
        api.request('PUT' if before else 'POST', path if before else f'{PREFIX}/features', feature)
        saved = api.request('GET', path)
        criteria = {ac['acId']: ac for ac in saved.get('acceptanceCriteria', [])}
        for criterion in payload['criteria']:
            current = criteria.get(criterion['acKey'])
            api.request('PUT' if current else 'POST',
                        f"{PREFIX}/acceptance-criteria/{current['id']}" if current else f'{PREFIX}/acceptance-criteria', criterion)
        for case in payload['cases']:
            case = case.copy()
            case.pop('projectId', None)
            path_case = f"{PREFIX}/test-cases/{case['testId']}"
            current = api.get_optional(path_case)
            api.request('PUT' if current else 'POST', path_case if current else f'{PREFIX}/test-cases', case)
        report['feature'] = api.request('GET', path)
        report['cases'] = [api.request('GET', f"{PREFIX}/test-cases/{c['testId']}") for c in payload['cases']]
        assert report['feature']['documentation'] == feature['documentation']
        for expected, actual in zip(payload['cases'], report['cases']):
            for key in ('title', 'expectedResult', 'uiAutomationIds', 'featureId'):
                assert actual[key] == expected[key], (actual['testId'], key)
            assert actual['acId'] == expected['acKey'] and actual['automation']
        if len(sys.argv) > 3:
            results = json.loads(Path(sys.argv[3]).read_text(encoding='utf-8-sig'))
            results['featureId'] = report['feature']['id']
            try:
                imported = api.request('POST', f'{PREFIX}/test-runs/import', results)
            except RuntimeError as error:
                if 'HTTP 405' not in str(error): raise
                # Explicit user authorization in this chat covers this local autotest token.
                values = {}
                for line in (ROOT.parent / 'tcm' / '.env').read_text(encoding='utf-8-sig').splitlines():
                    key, sep, value = line.partition('=')
                    if sep and not key.lstrip().startswith('#'):
                        values[key.strip()] = value.strip().strip('"\'')
                headers = {'X-TCM-Api-Token': values['TCM_AUTOTEST_TOKEN'], 'Content-Type': 'application/json; charset=utf-8'}
                scope = urllib.request.Request(api.base_url + f"/api/autotest/suites/features/{results['featureId']}", headers=headers)
                with urllib.request.urlopen(scope, timeout=60) as response: prepared = json.load(response)
                assert prepared.get('testPlanId')
                assert {r['testCaseId'] for r in results['results']}.issubset(set(prepared['automationTestIds']))
                request = urllib.request.Request(api.base_url + '/api/autotest/runs', method='POST',
                          data=json.dumps(results, ensure_ascii=False).encode('utf-8'), headers=headers)
                with urllib.request.urlopen(request, timeout=60) as response: imported = json.load(response)
            report['runImport'] = imported
            run_id = imported.get('id') or imported.get('runId')
            report['runReadback'] = api.request('GET', f'{PREFIX}/test-runs/{run_id}')
            assert not imported.get('unmatched') and not imported.get('outOfScope')
            assert {r['testId']: r['status'] for r in report['runReadback']['items']} == {r['testCaseId']: r['status'] for r in results['results']}
            assert report['runReadback']['environment'] == 'dev'
        print(json.dumps({'endpoint': api.base_url, 'featureDbId': report['feature']['id'], 'verifiedCases': len(report['cases'])}))
    except Exception as error:
        report['error'] = str(error)
        raise
    finally:
        out.parent.mkdir(parents=True, exist_ok=True)
        out.write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding='utf-8')

if __name__ == '__main__':
    main()

"""Read-before-write, read-back sync of equipment comment definitions to local TCM."""
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'

def main():
    payload = json.loads((AUDIT / 'equipment-comments-tcm-payload.json').read_text(encoding='utf-8'))
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    prefix = '/api/ai/projects/1'
    feature_path = prefix + '/features/REQ-EQU-COMMENT'
    old = client.get_optional(feature_path)
    client.request('PUT' if old else 'POST', feature_path if old else prefix + '/features', payload['feature'])
    feature = client.request('GET', feature_path)
    assert feature['documentation'] == payload['feature']['documentation']
    for ac in payload['acs']:
        old = next((a for a in feature['acceptanceCriteria'] if a['acId'] == ac['acKey']), None)
        client.request('PUT' if old else 'POST', prefix + '/acceptance-criteria' + (f"/{old['id']}" if old else ''), ac)
    feature = client.request('GET', feature_path)
    verified = []
    for case in payload['cases']:
        path = prefix + '/test-cases/' + case['testId']
        old = client.get_optional(path)
        ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == case['acKey'])
        assert ac['text'] == next(a['text'] for a in payload['acs'] if a['acKey'] == case['acKey'])
        client.request('PUT' if old else 'POST', path if old else prefix + '/test-cases', dict(case, acceptanceCriterionId=ac['id']))
        saved = client.request('GET', path)
        for field in ('title', 'description', 'expectedResult', 'status', 'apiAutomationIds', 'uiAutomationIds'):
            if field in case: assert saved[field] == case[field], (case['testId'], field)
        assert saved['automation'] and saved['featureId'] == 'REQ-EQU-COMMENT' and saved['acId'] == case['acKey']
        verified.append(dict(testId=saved['testId'], id=saved['id'], automation=saved['automation']))
    out = dict(baseUrl=client.base_url, featureDbId=feature['id'], verified=verified)
    (AUDIT / 'equipment-comments-tcm-local-sync.json').write_text(json.dumps(out, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(out))

if __name__ == '__main__':
    main()

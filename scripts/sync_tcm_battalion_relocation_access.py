"""Synchronize this feature through local AI API; production uses its dedicated MCP."""
import json
import pathlib
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = pathlib.Path(__file__).resolve().parent.parent

def main():
    manifest = json.loads((ROOT / 'scripts/battalion_relocation_access_manifest.json').read_text(encoding='utf-8'))
    config = tomllib.loads((pathlib.Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    base = '/api/ai/projects/1'
    feature_path = base + '/features/' + manifest['featureId']
    feature = client.request('GET', feature_path)
    documentation = feature.get('documentation') or ''
    if manifest['section'].strip() not in documentation:
        documentation += manifest['section']
    note = manifest.get('verificationNote')
    if note and note.strip() not in documentation:
        documentation += note
    if documentation != feature.get('documentation'):
        client.request('PUT', feature_path, {'documentation': documentation})
    criterion = next((ac for ac in feature['acceptanceCriteria'] if ac['acId'] == 'AC-17'), None)
    if criterion:
        client.request('PUT', base + '/acceptance-criteria/' + str(criterion['id']), {'text': manifest['criterion']})
    else:
        client.request('POST', base + '/acceptance-criteria', {'featureId': manifest['featureId'], 'acKey': 'AC-17', 'text': manifest['criterion']})
    checks = []
    for case in manifest['cases']:
        path = base + '/test-cases/' + case['testId']
        old = client.get_optional(path)
        client.request('PUT' if old else 'POST', path if old else base + '/test-cases', case)
        saved = client.request('GET', path)
        assert saved['featureId'] == manifest['featureId'] and saved['acId'] == 'AC-17'
        assert saved['title'] == case['title'] and saved['steps'] == case['steps']
        if case.get('uiAutomationIds'):
            assert saved['uiAutomationIds'] == case['uiAutomationIds'] and saved['automation']
        checks.append({'testId': saved['testId'], 'id': saved['id'], 'automation': saved['automation']})
    saved = client.request('GET', feature_path)
    assert manifest['section'].strip() in saved['documentation']
    if note:
        assert note.strip() in saved['documentation']
    ac = next(ac for ac in saved['acceptanceCriteria'] if ac['acId'] == 'AC-17')
    assert ac['text'] == manifest['criterion']
    assert set(ac['testIds']) >= {c['testId'] for c in manifest['cases']}
    print(json.dumps({'endpoint': client.base_url, 'featureId': saved['id'], 'acId': ac['id'], 'verifiedCases': checks}, ensure_ascii=True))

if __name__ == '__main__':
    main()

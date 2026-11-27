"""Idempotent local TCM definitions/results sync with verified readback; production uses MCP."""
import argparse
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient
from sync_tcm_mshp_excel import import_run

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', type=Path)
    parser.add_argument('--payload', type=Path, default=AUDIT / 'equipment-restore-history-tcm-payload.json')
    parser.add_argument('--output-prefix', default='equipment-restore-history')
    args = parser.parse_args()
    payload = json.loads(args.payload.read_text(encoding='utf-8-sig'))
    config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', config['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    prefix = '/api/ai/projects/1'
    path = prefix + '/features/' + payload['feature']['featureId']
    old = client.get_optional(path)
    client.request('PUT' if old else 'POST', path if old else prefix + '/features', payload['feature'])
    for criterion in payload['acs']:
        feature = client.request('GET', path)
        old = next((a for a in feature['acceptanceCriteria'] if a['acId'] == criterion['acKey']), None)
        client.request('PUT' if old else 'POST', prefix + '/acceptance-criteria' + (f"/{old['id']}" if old else ''), criterion)
    feature = client.request('GET', path)
    assert feature['documentation'] == payload['feature']['documentation']
    for criterion in payload['acs']:
        assert next(a['text'] for a in feature['acceptanceCriteria'] if a['acId'] == criterion['acKey']) == criterion['text']
    verified = []
    for case in payload['cases']:
        case_path = prefix + '/test-cases/' + case['testId']
        old = client.get_optional(case_path)
        ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == case['acKey'])
        client.request('PUT' if old else 'POST', case_path if old else prefix + '/test-cases', dict(case, acceptanceCriterionId=ac['id']))
        saved = client.request('GET', case_path)
        for key in ('title', 'description', 'expectedResult', 'status', 'apiAutomationIds', 'uiAutomationIds'):
            assert saved[key] == case[key], (case['testId'], key)
        assert saved['automation'] and saved['featureId'] == case['featureId'] and saved['acId'] == case['acKey']
        assert [(s['actionText'], s['expectedText']) for s in saved['steps']] == [(s['actionText'], s['expectedText']) for s in case['steps']]
        verified.append(saved)
    output = dict(baseUrl=client.base_url, feature=feature, cases=verified)
    if args.results:
        body = json.loads(args.results.read_text(encoding='utf-8'))
        body['featureId'] = feature['id']
        output['run'] = import_run(client, body)
    output_name = (body['remoteRunId'] + '-tcm-local-run.json') if args.results else args.output_prefix + '-tcm-local-definitions.json'
    (AUDIT / output_name).write_text(
        json.dumps(output, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(dict(baseUrl=client.base_url, featureDbId=feature['id'], casesVerified=len(verified),
                          runId=output.get('run', {}).get('importResponse', {}).get('runId'))))

if __name__ == '__main__': main()

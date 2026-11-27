"""Idempotent local TCM AC-20/case sync; prod uses tcm-ai-prod MCP."""
import json
import argparse
import re
from pathlib import Path
import tomllib
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-27'

def main(payload_path):
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    payload = json.loads(payload_path.read_text(encoding='utf-8'))
    prefix = '/api/ai/projects/1'
    feature_path = prefix + '/features/REQ-OPER-HIST'
    current = client.request('GET', feature_path)
    # Preserve environment-specific documentation; append only the shared feature section.
    heading = '## Коментар несерійного використання'
    section = heading + payload['feature']['documentation'].split(heading)[1].split('\n## ', 1)[0]
    pattern = r'(?ms)^' + re.escape(heading) + r'\n.*?(?=^## |\Z)'
    doc = (re.sub(pattern, lambda _: section.rstrip()+'\n\n', current['documentation'])
           if heading in current['documentation'] else current['documentation'].rstrip()+'\n\n'+section)
    client.request('PUT', feature_path, {'documentation': doc})
    criterion = next(a for a in payload['feature']['acceptanceCriteria'] if a['acId'] == 'AC-20')
    existing = next((a for a in current['acceptanceCriteria'] if a['acId'] == 'AC-20'), None)
    body = dict(featureId='REQ-OPER-HIST', acKey='AC-20', text=criterion['text'])
    client.request('PUT' if existing else 'POST', prefix + '/acceptance-criteria' + (f"/{existing['id']}" if existing else ''), body)
    f = client.request('GET', feature_path)
    ac = next(a for a in f['acceptanceCriteria'] if a['acId'] == 'AC-20')
    verified = []
    for case in payload['cases']:
        path = prefix + '/test-cases/' + case['testId']
        before = client.get_optional(path)
        client.request('PUT' if before else 'POST', path if before else prefix+'/test-cases', dict(case, acceptanceCriterionId=ac['id']))
        after = client.request('GET', path)
        for key in ('title', 'description', 'expectedResult', 'preconditions', 'testData', 'status', 'priority', 'severity', 'testType'):
            if key in case:
                assert after.get(key) == case[key], (case['testId'], key)
        actual_steps = [{k:s.get(k) for k in ('stepOrder','actionText','expectedText')} for s in after['steps']]
        assert actual_steps == case['steps'], (case['testId'], 'steps')
        for key in ('apiAutomationIds', 'uiAutomationIds'):
            if key in case:
                assert after[key] == case[key], (case['testId'], key)
        verified.append({'testId': case['testId'], 'id': after['id']})
    f = client.request('GET', feature_path)
    assert next(a for a in f['acceptanceCriteria'] if a['acId']=='AC-20')['text'] == criterion['text']
    assert f['documentation'] == doc
    result = dict(baseUrl=client.base_url, featureDbId=f['id'], acDbId=ac['id'], verified=verified)
    (AUDIT/(payload_path.stem.replace('-tcm-payload', '-tcm-local-sync')+'.json')).write_text(json.dumps(result, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps(result, ensure_ascii=True))

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--payload', type=Path, default=AUDIT/'nsp-history-comment-tcm-payload.json')
    main(parser.parse_args().payload)

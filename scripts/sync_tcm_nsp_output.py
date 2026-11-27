"""Create/read back only REQ-NSP-OUTPUT and its eleven cases on local TCM :18100.

Existing records must match the saved payload. No parent feature or existing
documentation is updated. Results are imported separately by the run reporter.
"""
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'
FEATURE = 'REQ-NSP-OUTPUT'

def main():
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    payload=json.loads((AUDIT/'nsp-output-tcm-payload.json').read_text(encoding='utf-8'))
    assert payload['feature']['featureId']==FEATURE
    assert len(payload['acs'])==7 and len(payload['cases'])==11
    assert all(c['featureId']==FEATURE and c['testId'].startswith('TC-NSP-OUT-') for c in payload['cases'])
    prefix='/api/ai/projects/1'
    path=prefix+'/features/'+FEATURE
    before=client.get_optional(path)
    if before is None: client.request('POST',prefix+'/features',payload['feature'])
    f=client.request('GET',path)
    for key in ('title','documentation','description'):
        assert f[key]==payload['feature'][key], ('Existing feature differs; no overwrite',key)
    for ac in payload['acs']:
        existing=next((a for a in f['acceptanceCriteria'] if a['acId']==ac['acKey']),None)
        if existing is None: client.request('POST',prefix+'/acceptance-criteria',dict(ac,featureId=FEATURE))
        else: assert existing['text']==ac['text'], ('Existing AC differs; no overwrite',ac['acKey'])
    f=client.request('GET',path)
    verified=[]
    for c in payload['cases']:
        casepath=prefix+'/test-cases/'+c['testId']
        before=client.get_optional(casepath)
        criterion=next(a for a in f['acceptanceCriteria'] if a['acId']==c['acKey'])
        if before is None: client.request('POST',prefix+'/test-cases',dict(c,acceptanceCriterionId=criterion['id']))
        after=client.request('GET',casepath)
        for key in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds','status'):
            assert after[key]==c[key], ('Existing case differs; no overwrite',c['testId'],key)
        verified.append(after)
    result=dict(endpoint=client.base_url,feature=client.request('GET',path),cases=verified)
    (AUDIT/'nsp-output-local-catalog.json').write_text(json.dumps(result,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url,featureDbId=f['id'],cases=len(verified))))

if __name__=='__main__': main()

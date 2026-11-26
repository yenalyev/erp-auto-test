"""Publish actual non-series-output results to local TCM :18100, then read back."""
import json
import os
import sys
import tomllib
import urllib.request
import urllib.error
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=Path(__file__).resolve().parents[1]

def main():
    path=Path(sys.argv[1])
    body=json.loads(path.read_text(encoding='utf-8'))
    assert body['suite']=='non-series-output' and body['environment']=='dev'
    assert all(r['testCaseId'].startswith('TC-NSP-OUT-') for r in body['results'])
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    prefix='/api/ai/projects/1'
    feature=client.request('GET',prefix+'/features/REQ-NSP-OUTPUT')
    body['featureId']=feature['id']
    try:
        imported=client.request('POST',prefix+'/test-runs/import',body)
    except RuntimeError as e:
        if 'HTTP 405' not in str(e): raise
        token=os.environ.get('TCM_AUTOTEST_TOKEN')
        if not token:
            values={}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key,sep,value=line.partition('=')
                if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
            token=values['TCM_AUTOTEST_TOKEN']
        suite_request=urllib.request.Request(client.base_url+'/api/autotest/suites/features/'+str(feature['id']),headers={'X-TCM-Api-Token':token})
        with urllib.request.urlopen(suite_request,timeout=90) as response: suite=json.load(response)
        assert {r['testCaseId'] for r in body['results']}.issubset(set(suite['automationTestIds']))
        request=urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',data=json.dumps(body,ensure_ascii=False).encode('utf-8'),headers={'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'})
        try:
            with urllib.request.urlopen(request,timeout=90) as response: imported=json.load(response)
        except urllib.error.HTTPError as error:
            raise RuntimeError('Local run import HTTP '+str(error.code)+': '+error.read().decode('utf-8',errors='replace')) from None
    assert imported['matched']==len(body['results']) and not imported['unmatched'] and not imported['outOfScope'], imported
    run=client.request('GET',prefix+'/test-runs/'+str(imported['runId']))
    assert run['environment']=='dev'
    assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in body['results']}
    dest=path.with_name(body['remoteRunId']+'-local-tcm-run.json')
    dest.write_text(json.dumps(dict(endpoint=client.base_url,importResponse=imported,run=run),ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(runId=imported['runId'],verified=len(run['items']))))

if __name__=='__main__': main()

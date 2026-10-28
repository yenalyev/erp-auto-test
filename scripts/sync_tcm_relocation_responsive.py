"""Read-before-write local TCM sync; production uses tcm-ai-prod MCP."""
import argparse
import json
import tomllib
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
BASE = '/api/ai/projects/1'

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--automated', action='store_true')
    parser.add_argument('--out', required=True)
    parser.add_argument('--results', nargs='+')
    parser.add_argument('--results-only', action='store_true')
    parser.add_argument('--plan', default=str(ROOT/'docs/relocation-responsive-cases.json'))
    args = parser.parse_args()
    cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client = TcmClient('http://localhost:18100', cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    plan = json.loads(Path(args.plan).read_text(encoding='utf-8'))
    feature_path = BASE + '/features/' + plan['featureId']
    previous = client.get_optional(feature_path)
    payload = dict(featureId=plan['featureId'], parentFeatureId='REQ-EDIT_REL', module='REL',
        title='Адаптивна таблиця Видано/отримано без горизонтального скролу', priority='HIGH',
        documentation=(ROOT/'docs/REQ-REL-RESP.md').read_text(encoding='utf-8'))
    if not args.results_only:
        client.request('PUT' if previous else 'POST', feature_path if previous else BASE+'/features', payload)
    feature = client.request('GET', feature_path)
    existing = {a['acId']:a for a in feature['acceptanceCriteria']}
    for key, text in plan['acs']:
        if args.results_only: continue
        ac = existing.get(key)
        client.request('PUT' if ac else 'POST', BASE+'/acceptance-criteria'+('/'+str(ac['id']) if ac else ''),
                       dict(featureId=plan['featureId'],acKey=key,text=text))
    report = dict(endpoint=client.base_url, feature=client.request('GET',feature_path), cases=[])
    assert report['feature']['documentation'] == payload['documentation']
    assert {a['acId']:a['text'] for a in report['feature']['acceptanceCriteria']} == dict(plan['acs'])
    for case in plan['cases']:
        path = BASE+'/test-cases/'+case['testId']
        before = client.get_optional(path)
        value = dict(case, featureId=plan['featureId'])
        if args.automated:
            assert (ROOT/'src/test/java/com/erp/tests/ui/RelocationResponsiveUiTest.java').exists()
            value['uiAutomationIds']=[case['testId']]
        if not args.results_only:
            client.request('PUT' if before else 'POST',path if before else BASE+'/test-cases',value)
        saved = before if args.results_only else client.request('GET',path)
        assert saved['title']==case['title'] and saved['steps']==case['steps']
        assert saved['featureId']==plan['featureId'] and saved['acId']==case['acKey']
        if args.automated: assert saved['automation'] and saved['uiAutomationIds']==[case['testId']]
        report['cases'].append(saved)
    for result_path in args.results or []:
        import os, urllib.request
        result = json.loads(Path(result_path).read_text(encoding='utf-8'))
        result['featureId']=report['feature']['id']
        try: imported=client.request('POST',BASE+'/test-runs/import',result)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error): raise
            values={}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key,sep,value=line.partition('=')
                if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
            headers={'X-TCM-Api-Token':os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN'], 'Content-Type':'application/json; charset=utf-8'}
            req=urllib.request.Request(client.base_url+f"/api/autotest/suites/features/{result['featureId']}",headers=headers)
            with urllib.request.urlopen(req,timeout=90) as response: prepared=json.load(response)
            assert {r['testCaseId'] for r in result['results']}.issubset(set(prepared['automationTestIds']))
            req=urllib.request.Request(client.base_url+'/api/autotest/runs',headers=headers,method='POST',data=json.dumps(result,ensure_ascii=False).encode())
            with urllib.request.urlopen(req,timeout=90) as response: imported=json.load(response)
        assert imported['matched']==len(result['results']) and not imported['unmatched'] and not imported.get('outOfScope')
        run=client.request('GET',BASE+'/test-runs/'+str(imported['runId']))
        assert run['environment']=='dev'
        assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in result['results']}
        report['run']=run
        report.setdefault('runs',[]).append(run)
    if args.results:
        report['casesAfterRun']=[client.request('GET',BASE+'/test-cases/'+c['testId']) for c in plan['cases']]
    Path(args.out).write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(endpoint=client.base_url,feature=report['feature']['id'],cases=len(report['cases']),runId=report.get('run',{}).get('id'),verified=True)))

if __name__=='__main__': main()

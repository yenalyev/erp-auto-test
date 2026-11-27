"""Preserve one actual TestNG/Allure execution and optionally publish to local TCM."""
import argparse
from collections import Counter
from datetime import datetime, timedelta, timezone
import json
import os
from pathlib import Path
import shutil
import tomllib
import urllib.request
import xml.etree.ElementTree as ET
from sync_tcm_global_plan_improvements import payload, ROOT, AUDIT
from sync_tcm_relocation_batch_accounting import TcmClient

def extract(run):
    spec=payload()
    expected={c['testId'] for c in spec['cases']}
    actual={}
    for path in (run/'allure-results').glob('*-result.json'):
        value=json.loads(path.read_text(encoding='utf-8'))
        ids={l['value'] for l in value.get('labels',[]) if l['name']=='testCaseId'} & expected
        for tid in ids:
            assert tid not in actual,tid
            actual[tid]=value
    assert set(actual)==expected,expected-set(actual)
    tree=ET.parse(run/'surefire-reports/testng-results.xml').getroot()
    configs=[dict(name=m.get('name'),status=m.get('status'),
                  error=(m.findtext('exception/message') or '').strip())
             for m in tree.iter('test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
    evidence=AUDIT/(run.name+'-evidence')
    evidence.mkdir(parents=True,exist_ok=True)
    shutil.copy2(run/'surefire-reports/testng-results.xml',evidence/'testng-results.xml')
    records=[]
    screenshots=[]
    requests=[]
    for tid,value in sorted(actual.items()):
        status=dict(passed='PASS',failed='FAIL',broken='FAIL',skipped='SKIPPED')[value['status']]
        records.append(dict(testCaseId=tid,status=status,durationMs=value['stop']-value['start'],
          executedAt=datetime.fromtimestamp(value['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(),
          errorMessage=value.get('statusDetails',{}).get('message') if status!='PASS' else None))
        attachments=[]
        def collect(node):
            attachments.extend(node.get('attachments',[]))
            for step in node.get('steps',[]): collect(step)
        collect(value)
        for i,a in enumerate(attachments):
            if a.get('type')=='image/png':
                destination=evidence/f'{tid}-{i}.png'
                shutil.copy2(run/'allure-results'/a['source'],destination)
                screenshots.append(dict(testId=tid,name=a['name'],path=str(destination.relative_to(ROOT))))
            elif a['name'] in ('Період плану та фактичний analytics request','Фактичний POST needed-resources'):
                destination=evidence/f'{tid}-request-{i}.md'
                text=(run/'allure-results'/a['source']).read_text(encoding='utf-8')
                destination.write_text('# '+a['name']+'\n\n```text\n'+text+'\n```\n',encoding='utf-8')
                requests.append(str(destination.relative_to(ROOT)))
    data=dict(runId=run.name,environment='dev',timezone='Europe/Kyiv',utcOffset='+02:00',
              counts=dict(Counter(r['status'] for r in records)),configurationResults=configs,
              records=records,screenshots=screenshots,requests=requests)
    target=AUDIT/(run.name+'-results.json')
    target.write_text(json.dumps(data,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(path=str(target),counts=data['counts'],configurationResults=configs),ensure_ascii=True))
    return data

def publish(data):
    cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    client=TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
    outputs=[]
    for feature,suffix in [('REQ-GLOBAL-PLAN','global'),('REQ-PLN-002','selection')]:
        records=[r for r in data['records'] if r['testCaseId'].startswith('TC-GP-')==(suffix=='global')]
        f=client.request('GET','/api/ai/projects/1/features/'+feature)
        body=dict(projectId=1,featureId=f['id'],remoteRunId=data['runId']+'-'+suffix,environment='dev',
          suite='global-plan-improvements',runName='Глобальні плани — покращення / dev / '+data['runId']+' / '+suffix,
          buildName='configuration issues: '+str(len(data['configurationResults'])),results=records)
        try: imported=client.request('POST','/api/ai/projects/1/test-runs/import',body)
        except RuntimeError as error:
            if 'HTTP 405' not in str(error): raise
            values={}
            for line in (ROOT.parent/'tcm/.env').read_text(encoding='utf-8').splitlines():
                key,sep,value=line.partition('=')
                if sep and not key.lstrip().startswith('#'): values[key.strip()]=value.strip().strip('"\'')
            token=os.environ.get('TCM_AUTOTEST_TOKEN') or values['TCM_AUTOTEST_TOKEN']
            headers={'X-TCM-Api-Token':token,'Content-Type':'application/json; charset=utf-8'}
            request=urllib.request.Request(client.base_url+'/api/autotest/suites/features/'+str(f['id']),headers=headers)
            with urllib.request.urlopen(request,timeout=60) as response: suite=json.load(response)
            assert {r['testCaseId'] for r in records}.issubset(set(suite['automationTestIds']))
            request=urllib.request.Request(client.base_url+'/api/autotest/runs',method='POST',
                data=json.dumps(body,ensure_ascii=False).encode('utf-8'),headers=headers)
            with urllib.request.urlopen(request,timeout=60) as response: imported=json.load(response)
        assert imported['matched']==len(records) and not imported['unmatched'] and not imported['outOfScope'],imported
        saved=client.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
        assert saved['environment']=='dev'
        assert {i['testId']:i['status'] for i in saved['items']}=={r['testCaseId']:r['status'] for r in records}
        case_statuses=[]
        for record in records:
            case=client.request('GET','/api/ai/projects/1/test-cases/'+record['testCaseId'])
            assert case['executionStatus']==record['status'] and case['automation'] is True
            case_statuses.append(dict(testId=case['testId'],status=case['executionStatus'],automation=True))
        outputs.append(dict(featureId=feature,importResponse=imported,run=saved,caseStatuses=case_statuses))
    (AUDIT/(data['runId']+'-tcm-local-runs.json')).write_text(json.dumps(outputs,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps([dict(featureId=o['featureId'],runId=o['importResponse']['runId'],verified=True) for o in outputs]))

if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--run',type=Path,required=True)
    parser.add_argument('--publish-local',action='store_true')
    args=parser.parse_args()
    data=extract(args.run)
    if args.publish_local: publish(data)

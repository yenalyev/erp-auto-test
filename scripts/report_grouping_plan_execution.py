"""Preserve actual TestNG/Allure results, including configuration and cleanup evidence."""
from pathlib import Path
from collections import Counter
import argparse
import json
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_grouping_plan_execution import AUDIT, CASES

def collect(run, scope='all'):
    dest=AUDIT/run.name; dest.mkdir(parents=True,exist_ok=True)
    source=run/'surefire-reports/testng-results.xml'
    root=ET.parse(source).getroot();shutil.copy2(source,dest/source.name)
    methods={method:'TC-PLAN-GROUP-UI-'+suffix for suffix,ac,method,title in CASES}
    actual=[];configs=[];checks=[]
    for m in root.iter('test-method'):
        exc=m.find('exception/message')
        error=''.join(exc.itertext()).strip() if exc is not None else None
        if m.get('is-config')=='true':
            if m.get('status')=='FAIL':configs.append(dict(method=m.get('name'),message=error))
            if m.get('name') in ['cleanupGroups','verifyNavigationDidNotMutateLocations','prepareGroups']:
                checks.append(dict(method=m.get('name'),status=m.get('status'),error=error))
            continue
        if m.get('name') not in methods:continue
        actual.append(dict(testCaseId=methods[m.get('name')],status='SKIPPED' if m.get('status')=='SKIP' else m.get('status'),
                           durationMs=int(m.get('duration-ms','0')),executedAt=m.get('started-at','')[:19],errorMessage=error))
    attachments=[]
    for p in (run/'allure-results').glob('*.json'):
        item=json.loads(p.read_text(encoding='utf-8'))
        def recurse(o):
            if isinstance(o,dict):
                for a in o.get('attachments',[]):
                    src=run/'allure-results'/a['source']
                    if src.exists() and a['source'] not in {x['source'] for x in attachments}:
                        shutil.copy2(src,dest/src.name);attachments.append(a)
                for k,v in o.items():
                    if k!='attachments':recurse(v)
            elif isinstance(o,list):
                for v in o:recurse(v)
        recurse(item)
        shutil.copy2(p,dest/p.name)
    expected=set(methods.values()) if scope=='all' else {'TC-PLAN-GROUP-UI-'+n for n in ['001','003','005','006']}
    missing=expected-{r['testCaseId'] for r in actual}
    result=dict(runId=run.name,scope=scope,environment='dev',baseUrl='https://dev.cukerochka.sbs',
                counts=dict(Counter(r['status'] for r in actual)),configurationFailures=configs,
                lifecycle=checks,results=actual,missing=sorted(missing),attachments=attachments)
    (AUDIT/(run.name+'-results.json')).write_text(json.dumps(result,ensure_ascii=False,indent=2),encoding='utf-8')
    payload=dict(projectId=1,remoteRunId=run.name,environment='dev',suite='plan-execution-grouping',
                 runName='Виконання плану по групуючій локації — '+run.name,results=actual)
    for row in payload['results']:
        if row['status']=='SKIPPED' and configs:
            row['status']='BLOCKED';row['errorMessage']='Configuration failure: '+str(configs)
        elif row.get('errorMessage') and 'Середовище не містить активної локації' in row['errorMessage']:
            row['status']='BLOCKED'
    (AUDIT/(run.name+'-tcm-payload.json')).write_text(json.dumps(payload,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(dict(runId=run.name,counts=result['counts'],configurationFailures=configs,lifecycle=checks,missing=sorted(missing),attachments=len(attachments)),ensure_ascii=True))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('run',type=Path);p.add_argument('--scope',choices=['electronics','all'],default='all');a=p.parse_args();collect(a.run,a.scope)

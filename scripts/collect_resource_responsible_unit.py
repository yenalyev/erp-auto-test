"""Preserve actual TestNG invocations, configuration outcomes and safe Allure evidence."""
import argparse
import collections
from datetime import datetime
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET
from sync_tcm_resource_responsible_unit import AUDIT, ROOT

def collect(output, run_id):
    root = ET.parse(output/'surefire-reports/testng-results.xml').getroot()
    AUDIT.mkdir(parents=True, exist_ok=True)
    shutil.copy2(output/'surefire-reports/testng-results.xml', AUDIT/(run_id+'-testng-results.xml'))
    invocations=[]; configs=[]
    for clazz in root.findall('.//class'):
        source=ROOT/'src/test/java'/Path(*clazz.get('name').split('.')).with_suffix('.java')
        ids={}
        if source.exists():
            ids={method:tid for tid,method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public\s+void\s+(\w+)\s*\(',source.read_text(encoding='utf-8'))}
        for m in clazz.findall('test-method'):
            record=dict(className=clazz.get('name'),method=m.get('name'),status=m.get('status'))
            if m.get('is-config')=='true': configs.append(record);continue
            tid=ids.get(m.get('name'))
            if not tid: raise AssertionError(('Missing TestCaseId',record))
            record.update(testCaseId=tid,durationMs=int(m.get('duration-ms',0)),startedAt=m.get('started-at'),
                errorMessage=(m.findtext('exception/message') or '').strip()[:6000])
            invocations.append(record)
    grouped=collections.defaultdict(list)
    for record in invocations: grouped[record['testCaseId']].append(record)
    results=[]
    for tid,items in grouped.items():
        states=[x['status'] for x in items]
        state='FAIL' if 'FAIL' in states else 'SKIPPED' if 'SKIP' in states else 'PASS'
        stamp=items[0]['startedAt'].rsplit(' ',1)[0]
        results.append(dict(testCaseId=tid,status=state,durationMs=sum(x['durationMs'] for x in items),
            executedAt=datetime.fromisoformat(stamp).isoformat(),errorMessage='\n'.join(x['errorMessage'] for x in items if x['errorMessage']) or None,
            actualResult=f'{len(items)} фактичних TestNG invocation(s). '+str(dict(collections.Counter(states)))))
    evidence=[];cleanup=[];allure=[]
    dest=AUDIT/run_id;dest.mkdir(exist_ok=True)
    def visit(node,owner):
        for a in node.get('attachments',[]):
            src=output/'allure-results'/a['source'];label=a.get('name','')
            if not src.exists():continue
            if src.suffix in ['.png','.xlsx'] or label.startswith(('Cleanup ','Owned ','Concurrent intervals','Multi-output cleanup')):
                filename=re.sub(r'[^\w .-]','_',label)[:100]+'-'+src.name
                if src.suffix not in ['.png','.xlsx']:
                    filename+='.md'
                    (dest/filename).write_text('# '+label+'\n\n```text\n'+src.read_text(encoding='utf-8')+'\n```\n',encoding='utf-8')
                else:shutil.copy2(src,dest/filename)
                evidence.append(dict(owner=owner,label=label,file=run_id+'/'+filename))
                if label.startswith(('Cleanup ','Multi-output cleanup')):cleanup.append(dict(label=label,value=src.read_text(encoding='utf-8')))
        for key in ['steps','befores','afters']:
            for n in node.get(key,[]):visit(n,owner)
    for path in (output/'allure-results').glob('*.json'):
        value=json.loads(path.read_text(encoding='utf-8'));visit(value,value.get('fullName',value.get('name')))
        if path.name.endswith('-result.json'):allure.append(dict(name=value.get('name'),status=value.get('status')))
    summary=dict(runId=run_id,invocationCounts=dict(collections.Counter(x['status'] for x in invocations)),
        configurationFailures=[x for x in configs if x['status']!='PASS'],invocations=invocations,allure=allure,cleanupReadbacks=cleanup,evidence=evidence)
    payload=dict(projectId=1,remoteRunId=run_id,environment='dev',suite='resource-responsible-unit',runName='CPMA-1298 ресурси та суміжні сценарії dev',results=results)
    for suffix,value in [('evidence',summary),('tcm-payload',payload)]:
        (AUDIT/(run_id+'-'+suffix+'.md')).write_text('# '+suffix+'\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(runId=run_id,counts=summary['invocationCounts'],configurationFailures=summary['configurationFailures'],cleanupReadbacks=len(cleanup),evidence=len(evidence)),ensure_ascii=False))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--output',type=Path,required=True);p.add_argument('--run-id',required=True);a=p.parse_args();collect(a.output,a.run_id)

import json,re,xml.etree.ElementTree as ET
from pathlib import Path
from datetime import datetime,timezone,timedelta
p=Path('docs/audits/2026-12-16/equipment-assignment-history-r1')
plans=[('', 'dev', {'REQ-EQU-004':{'TC-EQ-AH-API-001','TC-EQ-AH-API-002','TC-EQ-AH-UI-001'},'REQ-OPER-HIST':{'TC-EQ-AH-UI-002'}},'equipment-assignment-history-dev-20261216-r1'),('access','dev',{'REQ-EQU-004':{'TC-EQ-AH-API-001'},'REQ-OPER-HIST':{'TC-EQ-AH-API-003'}},'equipment-assignment-access-dev-20261216-r2'),('migrations','windows-runner',{'REQ-EQU-004':{'TC-EQ-AH-MIG-001','TC-EQ-AH-MIG-002'}},'equipment-assignment-migrations-20261216-r1'),('migrations-r2','isolated-postgresql-17',{'REQ-EQU-004':{'TC-EQ-AH-MIG-001','TC-EQ-AH-MIG-002'}},'equipment-assignment-migrations-20261216-r2')]
payloads=[];summary=[]
for sub,env,features,remote in plans:
 d=p/sub;root=ET.parse(d/'surefire/testng-results.xml').getroot()
 bad=[m.attrib for m in root.iter('test-method') if m.get('is-config')=='true' and m.get('status')!='PASS']
 assert not bad,bad
 summary.append(dict(run=remote,environment=env,totals=root.attrib,configurationFailures=bad))
 results={}
 for f in (d/'allure').glob('*-result.json'):
  x=json.loads(f.read_text(encoding='utf-8')); m=re.search(r'\[(TC-[^\]]+)\]',x['name']);assert m,x['name'];tid=m[1]
  results[tid]=dict(testCaseId=tid,status={'passed':'PASS','failed':'FAIL','skipped':'SKIPPED','broken':'BLOCKED'}[x['status']],durationMs=x['stop']-x['start'],executedAt=datetime.fromtimestamp(x['start']/1000,timezone(timedelta(hours=2))).replace(tzinfo=None).isoformat(timespec='seconds'),errorMessage=(x.get('statusDetails',{}).get('message') or '')[:6000] or None)
 if sub=='migrations':
  for row in results.values():
   assert row['status']=='FAIL' and 'SecurityError' in row['errorMessage'] and 'UnauthorizedAccess' in row['errorMessage']
   row['status']='BLOCKED'
 assert set(results)==set().union(*features.values()),results.keys()
 for feature,ids in features.items():
  payloads.append(dict(featureBusinessId=feature,remoteRunId=remote+'-'+feature.lower(),runName=remote+' / '+feature,environment=env,suite='equipment-assignment-migrations' if sub.startswith('migrations') else 'equipment-history',buildName='backend-ref-c81ebdd; dev-deployment-sha-unverified' if env=='dev' else 'backend-c81ebdd',results=[results[tid] for tid in sorted(ids)]))
(p/'run-payloads.md').write_text('# Actual automated run payloads\n\n```json\n'+json.dumps(payloads,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
cleanup=[]
for sub in ['', 'access']:
 for f in (p/sub/'allure').glob('*-attachment.txt'):
  text=f.read_text(encoding='utf-8',errors='replace')
  if text.startswith('marker=') and 'errors=' in text:
   assert text.endswith('errors=0'),text
   cleanup.append(dict(evidence=str(f.relative_to(p)).replace('\\','/'),summary=text))
framework=ET.parse(p/'framework-final-r2/surefire/testng-results.xml').getroot()
assert framework.get('failed')=='0' and framework.get('skipped')=='0'
complete=[m.attrib for m in framework.iter('test-method') if m.get('name')=='allRunnableErpTestsAreRegisteredInRegressionSuite']
assert len(complete)==1 and complete[0]['status']=='PASS'
(p/'execution-summary.md').write_text('# Verified execution summary\n\n```json\n'+json.dumps(dict(runs=summary,cleanup=cleanup,framework=framework.attrib,regressionCompleteness=complete),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
print(json.dumps(dict(runs=summary,cleanup=len(cleanup),framework=framework.attrib)))




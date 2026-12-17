"""CPMA-5879 contract, discovery and actual run synchronization at explicit endpoints."""
import argparse
import json
import sys
import socket
from functools import lru_cache
import xml.etree.ElementTree as ET
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
from urllib.parse import quote
from sync_tcm_product_weight import client
from sync_tcm_location_region_archive import publish

socket.getaddrinfo = lru_cache(maxsize=32)(socket.getaddrinfo)

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-17/cpma-5879-r1'
FEATURE = 'REQ-BAT-FILTER'
PREFIX = '/api/ai/projects/1'
SPECS = [
 ('API-001','AC-02','singleAndCombinedLocationsHaveExactIsolatedStock','Точні залишки окремої точки та комбінації точок і складу'),
 ('API-002','AC-04','outsiderPointIsDeniedAndStocksAreUnchanged','Чужа точка недоступна, читання не змінює запасів'),
 ('UI-001','AC-01','flyPointsCanBeSelectedAndComparedWithWarehouse','Точки вильоту й склад доступні, фільтруються та порівнюються'),
 ('UI-002','AC-03','removingSelectionRestoresBattalionAndOutsiderIsAbsent','Прибирання вибору повертає батальйон; чужа точка відсутня')]

def save(name,data):
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/(name+'.md')).write_text('# '+name+'\n\n```json\n'+json.dumps(data,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def work(env,args):
 try:
  c=client(env)
  if not args.sync and not args.run_dir and not args.finalize:
   data={q:c.request('GET',PREFIX+'/test-cases?q='+quote(q)+'&limit=100') for q in ['5879','батальйону','точках вильоту']}
   save(env+'-discovery',dict(endpoint=c.base_url,data=data))
   print(env,'discovery saved',flush=True)
   return
  doc=(ROOT/'docs/REQ-BAT-FILTER.md').read_text(encoding='utf-8')
  acs=dict(__import__('re').findall(r'^\| (AC-\d+) \| (.+?) \|$',doc,__import__('re').M))
  if args.finalize:
   feature=c.request('GET',PREFIX+'/features/'+FEATURE)
   assert feature['documentation']==doc
   assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==acs
   latest=json.loads((AUDIT/'cpma-5879-dev-r3-actual-results.md').read_text(encoding='utf-8').split('```json\n')[1].rsplit('```',1)[0])['payload']['results']
   expected={r['testCaseId']:r['status'] for r in latest}
   cases=[c.request('GET',PREFIX+'/test-cases/TC-BAT-FILTER-'+suffix) for suffix,ac,method,title in SPECS]
   assert {r['testId']:r['executionStatus'] for r in cases}==expected
   runs=[]
   for path in sorted(AUDIT.glob(env+'-*-run-readback.md')):
    saved=json.loads(path.read_text(encoding='utf-8').split('```json\n')[1].rsplit('```',1)[0])['run']
    actual=c.request('GET',PREFIX+'/test-runs/'+str(saved['id']))
    assert {r['testId']:r['status'] for r in actual['items']}=={r['testId']:r['status'] for r in saved['items']}
    runs.append(dict(id=actual['id'],name=actual['name'],url=c.base_url+'/test-runs/'+str(actual['id'])))
   save(env+'-final-readback',dict(endpoint=c.base_url,feature=feature,cases=cases,runs=runs,verified=True))
   print(env,'final verified',expected,flush=True)
   return
  if args.sync:
   before=c.get_optional(PREFIX+'/features/'+FEATURE)
   save(env+'-before',dict(feature=before,cases=c.request('GET',PREFIX+'/test-cases?featureId='+FEATURE+'&limit=100')))
   body=dict(featureId=FEATURE,title='CPMA-5879: точки вильоту у фільтрі залишків батальйону',description='Додати точки вильоту до фільтра Локації.',documentation=doc,module='WMS',priority='HIGH')
   c.request('PUT' if before else 'POST',PREFIX+'/features/'+FEATURE if before else PREFIX+'/features',body)
   feature=c.request('GET',PREFIX+'/features/'+FEATURE)
   old={a['acId']:a for a in feature['acceptanceCriteria']}
   for key,text in acs.items():
    if key in old: assert old[key]['text']==text
    else:c.request('POST',PREFIX+'/acceptance-criteria',dict(featureId=FEATURE,acKey=key,text=text))
   cases=[]
   for suffix,ac,method,title in SPECS:
    tid='TC-BAT-FILTER-'+suffix; ui=suffix.startswith('UI')
    source='src/test/java/com/erp/tests/'+('ui/BattalionLocationFilterUiTest.java' if ui else 'functional/inventory/BattalionLocationFilterApiTest.java')
    runnable=(ROOT/source).exists() and ('void '+method+'(' in (ROOT/source).read_text(encoding='utf-8'))
    body=dict(featureId=FEATURE,acKey=ac,testId=tid,title=title,description=source+'#'+method,
      jiraIssueKey='CPMA-5879',expectedResult=acs[ac],preconditions='ERP dev; власні батальйон, 2 точки, склад, чужа точка; ADMIN arrange, окремий користувач з правами на створене піддерево.',
      steps=[dict(stepOrder=1,actionText=title,expectedText=acs[ac])],priority='HIGH',severity='MAJOR',
      status='ACTIVE' if runnable else 'DRAFT',automation=runnable,testType='UI' if ui else 'FUNCTIONAL',
      apiAutomationIds=[tid] if runnable and not ui else [],uiAutomationIds=[tid] if runnable and ui else [])
    path=PREFIX+'/test-cases/'+tid; prior=c.get_optional(path)
    c.request('PUT' if prior else 'POST',path if prior else PREFIX+'/test-cases',body)
    actual=c.request('GET',path)
    assert actual['featureId']==FEATURE and actual['acId']==ac and actual['automation']==runnable
    assert actual['expectedResult']==acs[ac]
    cases.append(actual)
   actual=c.request('GET',PREFIX+'/features/'+FEATURE)
   assert actual['documentation']==doc
   save(env+'-contract-readback',dict(endpoint=c.base_url,feature=actual,cases=cases,verified=True))
   print(env,'contract verified',actual['id'],len(cases),flush=True)
  if args.run_dir:
   root=ET.parse(args.run_dir/'surefire-reports/testng-results.xml').getroot()
   mapping={method:'TC-BAT-FILTER-'+suffix for suffix,ac,method,title in SPECS}
   if args.adjacent:
    mapping={'zeroLeafDoesNotDuplicateQuantity':'TC-INV-LEAF-UI-002',
             'parentBreakdownThenArchivedChildReturnsToLeaf':'TC-INV-LEAF-UI-004'}
   configs=[dict(name=n.get('name'),status=n.get('status'),message=n.findtext('exception/message')) for n in root.findall('.//test-method') if n.get('is-config')=='true' and n.get('status')!='PASS']
   rows=[dict(testCaseId=mapping[n.get('name')],status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[n.get('status')],durationMs=int(n.get('duration-ms','0')),executedAt=n.get('started-at')[:19],errorMessage=n.findtext('exception/message') or (str(configs) if configs else None)) for n in root.findall('.//test-method') if n.get('is-config')!='true' and n.get('name') in mapping]
   assert rows
   payload=dict(remoteRunId=args.run_dir.name,environment='dev',suite='inventory-leaf-stock' if args.adjacent else 'battalion-stock-filter',runName='CPMA-5879 — '+args.run_dir.name,results=rows)
   save(args.run_dir.name+'-actual-results',dict(payload=payload,configurationFailures=configs))
   readback=publish(c,payload,'REQ-WMS-007' if args.adjacent else FEATURE)
   save(env+'-'+args.run_dir.name+'-run-readback',readback)
   print(env,'run verified',readback['run']['id'],flush=True)
 except Exception as e:
  save(env+'-blocked',dict(error=str(e)));print(env,type(e).__name__,str(e)[:500],flush=True)
  raise

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--sync',action='store_true');p.add_argument('--run-dir',type=Path);p.add_argument('--adjacent',action='store_true');p.add_argument('--finalize',action='store_true');a=p.parse_args()
 list(ThreadPoolExecutor(2).map(lambda env:work(env,a),['production','stage']))

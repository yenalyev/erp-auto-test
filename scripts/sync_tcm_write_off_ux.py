"""Idempotent business-contract sync and verified actual TestNG result publication."""
import argparse
import json
import re
import urllib.parse
import xml.etree.ElementTree as ET
import socket
from functools import lru_cache
from pathlib import Path
from sync_tcm_expense_tooltip import client

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/write-off-ux-r1'
PREFIX='/api/ai/projects/1'
FEATURE='REQ-WRITEOFF-UX'
# Windows resolves the mDNS TCM host slowly; keep the first resolution in this process.
socket.getaddrinfo=lru_cache(maxsize=32)(socket.getaddrinfo)
CASES=[
 ('001','AC-01','sharedControlsAndCreation','Спільні фільтри, кнопки та форми активної вкладки'),
 ('002','AC-02','expenseFiltersSummaryAndExcel','Витрати: перетин фільтрів, скидання, підсумки та Excel'),
 ('003','AC-03','reasonFiltersSummaryAndExcel','МШП: пошук причини, підсумки, Excel та область локацій'),
 ('004','AC-04','fullTextTooltips','Повний текст опису, причини та приміток при наведенні'),
 ('005','AC-05','narrowFilterLayout','Фільтри без перекриття на екранах 390/768 px'),
]

def save(name,data):
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/(name+'.md')).write_text('```json\n'+json.dumps(data,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def sync(c,label):
 doc=(ROOT/'docs/REQ-WRITEOFF-UX.md').read_text(encoding='utf-8')
 criteria={k:' '.join(v.split()) for k,v in re.findall(r'- (AC-\d+): (.*?)(?=\n- AC-|\n\n##)',doc,re.S)}
 assert len(criteria)==5
 # Search before creating a new business feature; preserve existing related suites/cases.
 found=c.request('GET',PREFIX+'/test-cases?limit=500&q='+urllib.parse.quote('уніф'))
 save(label+'-search-before',found)
 path=PREFIX+'/features/'+FEATURE
 before=c.get_optional(path);save(label+'-feature-before',before)
 body=dict(featureId=FEATURE,title='Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»',
           description='Погоджений контракт користувача 17.12.2026; базовий UI — Списання витрат.',
           documentation=doc,priority='HIGH',parentFeatureId='REQ-WMS-EXPENSE')
 c.request('PUT' if before else 'POST',path if before else PREFIX+'/features',body)
 feature=c.request('GET',path)
 for key,text in criteria.items():
  ac=next((x for x in feature['acceptanceCriteria'] if x['acId']==key),None)
  c.request('PUT' if ac else 'POST',PREFIX+'/acceptance-criteria'+('/'+str(ac['id']) if ac else ''),dict(featureId=FEATURE,acKey=key,text=text))
 feature=c.request('GET',path); acs={x['acId']:x for x in feature['acceptanceCriteria']}
 verified=[]
 for suffix,key,method,title in CASES:
  test_id='TC-WOUX-UI-'+suffix; case_path=PREFIX+'/test-cases/'+test_id
  current=c.get_optional(case_path);save(label+'-'+test_id+'-before',current)
  text=criteria[key]
  if suffix in ('002','003'):text=criteria['AC-02']+' '+criteria['AC-03']
  body=dict(testId=test_id,title=title,featureId=FEATURE,acceptanceCriterionId=acs[key]['id'],
    description='WriteOffUxUiTest#'+method+'; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; '+('AC-02 та AC-03.' if suffix in ('002','003') else key),
    expectedResult=text,preconditions='ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.',
    status='ACTIVE',priority='HIGH',severity='MAJOR',testType='UI',tags='write-off-ux,expense,mshp,dev',uiAutomationIds=[test_id],
    steps=[dict(stepOrder=1,actionText='Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.',expectedText='Видно лише записи поточної області.'),
           dict(stepOrder=2,actionText=title+'; виконати '+method+' реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.',expectedText=text),
           dict(stepOrder=3,actionText='Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.',expectedText='Дані ізольовані; створені операції видалено, локації й ресурси архівовано.')])
  c.request('PUT' if current else 'POST',case_path if current else PREFIX+'/test-cases',body)
  saved=c.request('GET',case_path)
  for k in ('title','description','expectedResult','uiAutomationIds'):assert saved[k]==body[k],(test_id,k)
  assert saved['automation'] and saved['featureId']==FEATURE and saved['acId']==key
  verified.append(saved)
 saved=c.request('GET',path);assert saved['documentation']==doc
 assert {x['acId']:x['text'] for x in saved['acceptanceCriteria']}==criteria
 save(label+'-sync-verified',dict(endpoint=c.base_url,feature=saved,cases=verified))
 print(label,'feature',saved['id'],'cases',len(verified),'verified',flush=True)

def publish(c,label,xml,run_id):
 tree=ET.parse(xml).getroot(); grouped={}; config=[]
 for method in tree.findall('.//test-method'):
  if method.get('is-config')=='true':
   if method.get('status')=='FAIL':config.append(method.get('name'))
   continue
  # Locate the stable automation annotation through the test class source.
  cls=next(cl for cl in tree.findall('.//class') if method in list(cl))
  source=ROOT/'src/test/java'/Path(*cls.get('name').split('.')).with_suffix('.java')
  match=re.search(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId).)*?void\s+'+re.escape(method.get('name'))+r'\s*\(',source.read_text(encoding='utf-8'),re.S)
  assert match,method.get('name')
  test_id=match[1];case=c.request('GET',PREFIX+'/test-cases/'+test_id)
  status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[method.get('status')]
  error=method.findtext('exception/message')
  result=dict(testCaseId=test_id,status=status,durationMs=int(method.get('duration-ms','0')),executedAt=method.get('started-at','')[:19])
  if error:result['errorMessage']=error[:6000]
  grouped.setdefault(case['featureId'],[]).append(result)
 runs=[]
 for business,results in grouped.items():
  feature=c.request('GET',PREFIX+'/features/'+business)
  body=dict(projectId=1,featureId=feature['id'],environment='dev',suite='write-off-ux',remoteRunId=run_id+'-'+business,runName=run_id,results=results)
  save(label+'-'+run_id+'-'+business+'-payload',body)
  imported=c.request('POST',PREFIX+'/test-runs/import',body)
  run=c.request('GET',PREFIX+'/test-runs/'+str(imported['runId']))
  actual={x['automationTestId']:x['status'] for x in run['items']}
  assert actual=={x['testCaseId']:x['status'] for x in results}
  assert run['environment']=='dev'
  for result in results:
   saved_case=c.request('GET',PREFIX+'/test-cases/'+result['testCaseId'])
   assert saved_case['executionStatus']==result['status'],(label,result['testCaseId'],saved_case['executionStatus'])
  runs.append(run)
 save(label+'-'+run_id+'-runs-verified',dict(endpoint=c.base_url,runs=runs,configurationFailures=config))
 print(label,run_id,[(x['id'],len(x['items'])) for x in runs],'verified',flush=True)

def legacy(c,label):
 path=PREFIX+'/features/REQ-WMS-EXPENSE';before=c.request('GET',path);save(label+'-expense-before',before)
 text=('Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній області локацій. '
       'Підсумки: кількість списань, позицій ресурсів, людино-годин. Excel містить саме відфільтровані дані. '
       'На МШП пошук за текстом причини списання з назвою «Пошук за причиною»; уточнення користувача 17.12.2026 (REQ-WRITEOFF-UX).')
 ac=next(x for x in before['acceptanceCriteria'] if x['acId']=='AC-07')
 c.request('PUT',PREFIX+'/acceptance-criteria/'+str(ac['id']),dict(text=text))
 heading='## Уточнення уніфікації 17.12.2026'
 doc=before.get('documentation') or ''
 section=heading+'\n\n'+text+'\n'
 doc=re.sub(r'(?ms)^'+re.escape(heading)+r'\n.*?(?=^## |\Z)',lambda _:section,doc) if heading in doc else doc.rstrip()+'\n\n'+section
 c.request('PUT',path,dict(documentation=doc))
 case_path=PREFIX+'/test-cases/TC-EXP-UI-004';case=c.request('GET',case_path);save(label+'-expense-case-before',case)
 steps=[{k:s[k] for k in ('stepOrder','actionText','expectedText') if k in s} for s in case['steps']]
 steps[-1]['actionText']='Скинути фільтри; перейти на МШП та перевірити поле «Пошук за причиною».'
 c.request('PUT',case_path,dict(title='UI-фільтри витрат, підсумки, Excel та пошук причини МШП',expectedResult=text,steps=steps))
 saved=c.request('GET',path);saved_case=c.request('GET',case_path)
 assert next(x for x in saved['acceptanceCriteria'] if x['acId']=='AC-07')['text']==text
 assert saved_case['expectedResult']==text and saved_case['steps'][-1]['actionText']==steps[-1]['actionText']
 save(label+'-expense-refinement-verified',dict(feature=saved,case=saved_case))
 print(label,'expense refinement verified',flush=True)

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--label',choices=['prod','stage'],required=True);p.add_argument('--xml',type=Path);p.add_argument('--run-id');p.add_argument('--legacy',action='store_true')
 args=p.parse_args();c=client(args.label)
 if args.legacy:legacy(c,args.label)
 elif args.xml:publish(c,args.label,args.xml,args.run_id)
 else:sync(c,args.label)

"""Idempotent business-contract/case sync and import of actual TestNG results only."""
import argparse
import json
import re
import sys
import socket
from functools import lru_cache
import tomllib
import xml.etree.ElementTree as ET
from pathlib import Path
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/equipment-responsibility-contract-r2'
BASE='/api/ai/projects/1'
REQ='REQ-EQU-RESP'
socket.getaddrinfo=lru_cache(maxsize=64)(socket.getaddrinfo)
CASES=[
 ('API-001','AC-01','Відфільтрований bulk payload змінює лише позначене службою майно','filteredSelectionUpdatesOnlyMarkedAsset'),
 ('API-002','AC-01','Поставити, замінити та зняти відповідального без зміни тимчасового використання','responsibleLifecyclePreservesTemporaryUse'),
 ('API-003','AC-02','Служба отримує 403 на видачу й повернення тимчасового використання','serviceCannotAssignOrReturnTemporaryUse'),
 ('API-004','AC-03','Керівник видає непозначене майно тільки своєї локації і не змінює відповідального','locationOwnerCanUseUnmarkedButCannotChangeResponsible'),
 ('API-005','AC-07','Зняття позначки служби зберігає обох осіб','removingServicePreservesBothPeople'),
 ('API-006','AC-06','Повернення дозволяє переміщення зі збереженням відповідального','returnAllowsRelocationAndKeepsResponsible'),
 ('API-007','AC-10','Усі локації у довіднику та незалежні фільтри двох полів','candidatesAndIndependentFilters'),
 ('API-008','AC-11','Конкурентні зміни двох полів не втрачають дані','concurrentIndependentFieldsDoNotLoseUpdates'),
 ('UI-001','AC-01','Bulk служби має відповідального і приховує тимчасове використання','serviceBulkHasResponsibleAndMixedWarning'),
 ('UI-002','AC-03','Bulk керівника не показує відповідального і не змінює збережене призначення','ownerBulkOmitsResponsibleAndPreservesIt'),
 ('UI-003','AC-04','Окремі колонки та незалежні UI-фільтри включно з Не призначено','columnsAndIndependentUiFilters'),
 ('UI-004','AC-04','Завантажений Excel містить дві колонки з правильними людьми','downloadedExcelContainsBothPeopleInTheirColumns'),
 ('UI-009','AC-03','Керівник через bulk видає та знімає тимчасове використання непозначеного майна','ownerBulkAssignsAndClearsTemporaryUse'),
 ('MIG-001','AC-12','V268 зберігає legacy тимчасове використання та додає незалежне nullable FK','responsibleMigrationPreservesLegacyTemporaryUse'),
 ('API-009','AC-10','Лише керівник власної локації та адмін створюють осіб','onlyOwnerAndAdminCreatePeople'),
 ('API-010','AC-01','Служба не ставить відповідального непозначеному майну','serviceCannotSetResponsibleOnUnmarkedAsset'),
]
RETIRED=['TC-EQU-RESP-UI-005','TC-EQU-RESP-UI-006','TC-EQU-RESP-UI-007']
PENDING=[
 ('API-011','AC-05','Комплект з тимчасово виданим компонентом не переміщується',
  'kitWithTemporarilyUsedPartCannotMove',
  'Створити власний комплект і стан з одним виданим компонентом; зберегти kit/parts/control snapshot; виконати реальний send комплекту.',
  'Відмова без relocation і без змін комплекту, його компонентів та контролю.',
  'Публічні API забороняють assign окремого компонента в комплекті та додавання вже виданого компонента. Потрібен погоджений відтворюваний arrange цього legacy-стану; прямі зміни ERP БД не використовуються. План Java: EquipmentResponsibilityApiTest.'),
 ('UI-008','AC-01','Змішана bulk-вибірка показує попередження X/Y і змінює лише дозволене майно',
  'mixedBulkWarningAndEligibleSave',
  'Служба обирає своє позначене і стороннє майно; відкриває Редагувати вибране; встановлює особу і зберігає; повторні GET обох одиниць.',
  'Над кнопками Відповідального буде змінено для 1 з 2 одиниць; своє майно змінене, стороннє незмінне.',
  'Поточна вітрина не дає такого bulk-flow. Користувач уточнив: форма відсіює сторонні ID. Очікується реалізація UI. План Java: EquipmentResponsibilityUiTest.'),
]

def save(name,obj):
 AUDIT.mkdir(parents=True,exist_ok=True)
 if name.endswith('-before') and (AUDIT/(name+'.md')).exists():return
 (AUDIT/(name+'.md')).write_text('# TCM evidence\n\n```json\n'+json.dumps(obj,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def prepare(t,label):
 doc=(ROOT/'docs/REQ-EQU-RESP.md').read_text(encoding='utf-8')
 path=BASE+'/features/'+REQ
 feature=t.get_optional(path)
 save(label+'-feature-before',feature)
 body=dict(title='Відповідальний та тимчасове використання майна',description='Два незалежні поля, рольовий доступ та переміщення. Уточнення 17.12.2026: відповідальний зберігається при знятті служби, прихований у bulk керівника; запит нової особи виключено.',documentation=doc,priority='HIGH')
 if feature is None:t.request('POST',BASE+'/features',dict(body,featureId=REQ,module='EQU'))
 elif any(feature.get(k)!=v for k,v in body.items()):t.request('PUT',path,body)
 feature=t.request('GET',path)
 for k,v in body.items():assert feature[k]==v,(label,k)
 for key,text in re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M):
  ac=next((a for a in feature['acceptanceCriteria'] if a.get('acId',a.get('acKey'))==key),None)
  if ac is None:t.request('POST',BASE+'/acceptance-criteria',dict(featureId=REQ,acKey=key,text=text))
  elif ac['text']!=text:t.request('PUT',BASE+'/acceptance-criteria/'+str(ac['id']),dict(text=text))
 feature=t.request('GET',path)
 for key,text in re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M):
  assert next(a for a in feature['acceptanceCriteria'] if a['acId']==key)['text']==text
 save(label+'-feature-verified',feature)
 for suffix,ac,title,method in CASES:
  tid='TC-EQU-RESP-'+suffix;api=not suffix.startswith('UI');cls='EquipmentAssignmentMigrationTest' if suffix.startswith('MIG') else ('EquipmentResponsibilityApiTest' if api else 'EquipmentResponsibilityUiTest')
  file='src/test/java/com/erp/tests/'+('functional/equipment/' if api else 'ui/')+cls+'.java'
  source=(ROOT/file).read_text(encoding='utf-8');assert '@TestCaseId("'+tid+'")' in source and method in source
  old=t.get_optional(BASE+'/test-cases/'+tid);save(label+'-'+suffix+'-before',old)
  b=dict(title=title,description=f'{REQ}/{ac}; {file}#{method}. Очікування за бізнес-контрактом. Обсяг кейсу обмежений цим методом; не доводить решту AC.',
   featureId=REQ,acKey=ac,status='ACTIVE',priority='HIGH',severity='MAJOR',testType='FUNCTIONAL' if api else 'UI',
   automation=True,apiAutomationIds=[tid] if api else [],uiAutomationIds=[] if api else [tid],
   preconditions='ERP dev; ADMIN для підготовки; власні динамічні локації, служби та особи; permission actors для рольових дій.',
   steps=[dict(stepOrder=1,actionText='Створити ізольовані дані фікстурою та виконати '+method,expectedText=title),
          dict(stepOrder=2,actionText='Повторно прочитати змінені й контрольні сутності; перевірити cleanup.',expectedText='Зміни відповідають контракту, контроль незмінний, створені локації архівовані.')],expectedResult=title)
  if suffix=='API-001':b['description']+=' Уточнення користувача 17.12.2026: UI відсіює сторонні ID до запиту; API може відхилити змішаний список. Кейс перевіряє збереження відфільтрованого payload, не саму UI-фільтрацію. Історичний FAIL 404 належить попередньому непогодженому API-очікуванню, не є дефектом продукту.'
  if suffix in ['API-005','UI-002']:b['description']+=' Уточнення користувача 17.12.2026 замінює попереднє очікування. Попередній FAIL збережений в історії та не вважається актуальним дефектом.'
  changed=old is None or any(old.get(k)!=v for k,v in b.items() if k not in ['acKey','featureId'])
  if changed:t.request('PUT' if old else 'POST',BASE+'/test-cases'+('/'+tid if old else ''),b if old else dict(b,testId=tid))
  saved=t.request('GET',BASE+'/test-cases/'+tid)
  for k in b:
   if k not in ['acKey','featureId']:assert saved[k]==b[k],(tid,k,saved.get(k))
  assert saved['featureId']==REQ and saved['acId']==ac
  save(label+'-'+suffix+'-verified',saved)
 for suffix,ac,title,method,action,expected,blocker in PENDING:
  tid='TC-EQU-RESP-'+suffix;path=BASE+'/test-cases/'+tid;old=t.get_optional(path);save(label+'-'+suffix+'-before',old)
  body=dict(title=title,description='Запланована Java автоматизація: '+method+'. '+blocker,featureId=REQ,acKey=ac,
   status='DRAFT',priority='HIGH',severity='MAJOR',testType='UI' if suffix.startswith('UI') else 'FUNCTIONAL',
   apiAutomationIds=[],uiAutomationIds=[],automation=False,dependencies=blocker,
   preconditions='Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.',
   steps=[dict(stepOrder=1,actionText=action,expectedText=expected)],expectedResult=expected)
  if old is None or any(old.get(k)!=v for k,v in body.items() if k not in ['acKey','featureId']):
   t.request('PUT' if old else 'POST',path if old else BASE+'/test-cases',body if old else dict(body,testId=tid))
  saved=t.request('GET',path);assert saved['status']=='DRAFT' and not saved['automation'];save(label+'-'+suffix+'-verified',saved)
 for tid in RETIRED:
  path=BASE+'/test-cases/'+tid;old=t.request('GET',path);save(label+'-'+tid+'-before',old)
  history=t.request('GET',path+'/results')
  body=dict(title=old['title'],status='DEPRECATED',description='Виключено з обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Історичні кроки, очікування та результати збережені; попередній FAIL не є актуальним дефектом.',
            apiAutomationIds=[],uiAutomationIds=[],automation=False)
  if any(old.get(k)!=v for k,v in body.items()):t.request('PUT',path,body)
  saved=t.request('GET',path)
  for k,v in body.items():assert saved[k]==v,(tid,k)
  for k in ['id','steps','expectedResult','executionStatus']:assert saved[k]==old[k],(tid,k,'historical case data changed')
  assert t.request('GET',path+'/results')==history,(tid,'historical results changed')
  save(label+'-'+tid+'-retired-verified',dict(case=saved,history=history,historyUnchanged=True))
 print(label,'verified feature, 12 AC,',len(CASES),'automated,',len(PENDING),'DRAFT and',len(RETIRED),'DEPRECATED cases',flush=True)

def results(t,label,run):
 tree=ET.parse(ROOT/'target'/run/'surefire-reports/testng-results.xml')
 rows=[]
 ids={method:'TC-EQU-RESP-'+suffix for suffix,_,_,method in CASES}
 ids['mixedSelectionUpdatesOnlyMarkedAsset']='TC-EQU-RESP-API-001' # Preserve pre-clarification execution history.
 ids['removingServiceClearsOnlyResponsible']='TC-EQU-RESP-API-005'
 ids['ownerBulkShowsReadOnlyResponsibleAndTemporaryUse']='TC-EQU-RESP-UI-002'
 for m in tree.findall('.//test-method'):
  if m.get('is-config')=='true' or m.get('name') not in ids:continue
  status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[m.get('status')]
  message=''.join(m.find('exception').itertext()).strip() if m.find('exception') is not None else None
  rows.append(dict(testCaseId=ids[m.get('name')],status=status,durationMs=int(m.get('duration-ms','0')),errorMessage=message,
                   executedAt=m.get('started-at').split(' ')[0]))
 assert rows,'No actual feature execution; refusing invented run'
 feature=t.request('GET',BASE+'/features/'+REQ)
 payload=dict(remoteRunId=run,runName=run,environment='local-disposable-postgres' if 'migration' in run else 'dev',suite='equipment-responsibility',featureId=feature['id'],results=rows)
 save(run+'-import-input',payload)
 imported=t.request('POST',BASE+'/test-runs/import',payload);save(label+'-'+run+'-import',imported)
 rid=imported.get('id',imported.get('runId'));assert rid is not None,imported
 saved=t.request('GET',BASE+'/test-runs/'+str(rid));save(label+'-'+run+'-verified',saved)
 assert saved['id']==rid
 assert {item['testId']:item['status'] for item in saved['items']}=={row['testCaseId']:row['status'] for row in rows}
 for item in saved['items']:
  expected=next(row for row in rows if row['testCaseId']==item['testId'])
  assert item['executedAt'].startswith(expected['executedAt']),(item['testId'],item['executedAt'],expected['executedAt'])
 for row in rows:
  case=t.request('GET',BASE+'/test-cases/'+row['testCaseId'])
  assert case['executionStatus']==row['status'],(row['testCaseId'],case['executionStatus'],row['status'])
 save(label+'-'+run+'-case-statuses-verified',dict(endpoint=t.base_url,results=rows,readbackVerified=True))
 print(label,'imported/read run',rid,flush=True)

if __name__=='__main__':
 sys.stdout.reconfigure(encoding='utf-8');p=argparse.ArgumentParser();p.add_argument('mode',choices=['prepare','results']);p.add_argument('--run',default='equipment-responsibility-contract-dev-r9');a=p.parse_args()
 config=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
 for label,key,url in [('production','tcm-ai-prod','http://tcm.local'),('stage','tcm-ai','http://localhost:18100')]:
  client=TcmClient(url,config['mcp_servers'][key]['env']['TCM_AI_TOKEN'])
  if a.mode=='prepare':prepare(client,label)
  else:results(client,label,a.run)

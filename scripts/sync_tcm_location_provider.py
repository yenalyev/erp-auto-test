"""Idempotent location-provider contract/cases/results sync on explicit TCM endpoints."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
from sync_tcm_resource_responsible_unit import client

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-15/location-provider-r1'
FEATURE = 'REQ-LOC-PROVIDER'
SPECS = [
 ('API-001','AC-01','Опційне джерело при створенні та повторне читання','optionalCreateAndRead','POST без provider, з null, GOVERNMENT та ARSENAL; GET і filtered list.','Без значення null; обране збережено; parent/control незмінні.'),
 ('API-002','AC-03','Зміна, очищення й звичайне редагування зберігають метадані','updateClearAndPreserveMetadata','Повний PUT зі snapshot: GOVERNMENT → ARSENAL → null; звичайна зміна alias через StorageDataFactory.','provider та alias правильні; усі інші поля й сусіди незмінні.'),
 ('API-003','AC-05','Невідомий provider відхилено без зміни даних','unknownProviderCannotMutate','PUT UNKNOWN_PROVIDER та government.','400; повний persisted snapshot target/parent/control незмінний.'),
 ('API-004','AC-04','Reader і anonymous не змінюють джерело','readerAndAnonymousCannotEdit','Власний reader з location.read лише на target та anonymous надсилають PUT ARSENAL.','Reader GET 200, PUT 403; anonymous 401/403; дані незмінні.'),
 ('API-005','AC-03','Архівація та розархівація зберігають джерело','archiveAndUnarchivePreserveProvider','GOVERNMENT, archive, GET, unarchive, GET.','active false/true; provider і решта метаданих збережені; сусіди незмінні.'),
 ('API-006','AC-06','Конкурентні PUT зберігають цілий snapshot','concurrentSavesPersistWholePayload','Два прогріті PUT через barrier зі спільного snapshot: GOVERNMENT/alias A та ARSENAL/alias B.','Інтервали перекриваються; 200 або 409, хоча б один 200; фінальна пара відповідає успішному payload; сусіди незмінні.'),
 ('UI-001','AC-02','ADMIN обирає, змінює та очищає джерело після reload','adminEditsAndClearsWithReload','Справжня форма: МОУ → АРСЕНАЛ → Clear; кожен раз Зберегти, GET, повторне відкриття та reload.','Значення або Не обрано відновлене; інші поля й сусіди незмінні; PNG ключових кроків.'),
 ('UI-002','AC-03','Скасування зміни джерела не зберігає форму','cancelDoesNotPersistProvider','Початкове GOVERNMENT; у формі обрати ARSENAL, Скасувати, відкрити знову.','МОУ відновлене, persisted snapshot target/parent/control незмінний; PNG.'),
]

def evidence(name, value):
 AUDIT.mkdir(parents=True, exist_ok=True)
 (AUDIT/name).write_text('# TCM evidence\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def configure(prepare=False):
 core.FEATURE_ID=FEATURE; core.FEATURE_PARENT_ID=None
 core.FEATURE_TITLE='Локації — опційне джерело постачання (приналежність)'
 core.FEATURE_DESCRIPTION='Погоджено 2026-12-15: наявне Джерело постачання/provider відповідає запитаній Приналежності; редагування через адмінку.'
 core.FEATURE_MODULE='LOC'; core.FEATURE_PRIORITY='HIGH'
 core.DOCUMENTATION_PATH=ROOT/'docs/REQ-LOC-PROVIDER.md'
 core.ACCEPTANCE_CRITERIA=[
  ('AC-01','Локація створюється без джерела або з ним; повторний GET зберігає значення.'),
  ('AC-02','ADMIN обирає, змінює та очищає джерело в адмінці; збереження, reopen і reload підтверджують актуальний стан.'),
  ('AC-03','Джерело незалежне від relation/parent/kind/features та сусідів; rename, archive/unarchive його зберігають, Cancel не зберігає зміни.'),
  ('AC-04','Reader лише на власній локації та anonymous не можуть змінити джерело; відмова не змінює дані.'),
  ('AC-05','Невідоме значення enum відхиляється без зміни локації та сусідів.'),
  ('AC-06','Конкурентні збереження не утворюють змішаний snapshot; кінцевий стан відповідає цілому успішному payload.'),
 ]
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI'); tc='TC-LOC-PROVIDER-'+suffix
  cls='StorageProviderUiTest' if ui else 'StorageProviderApiTest'
  source=('src/test/java/com/erp/tests/ui/' if ui else 'src/test/java/com/erp/tests/functional/storage/')+cls+'.java'
  core.CASES.append(dict(testId=tc,featureId=FEATURE,acKey=ac,title=title,
   description=source+'#'+method+'\n'+action,expectedResult=expected,
   preconditions='ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.',
   priority='HIGH',severity='MAJOR',status='DRAFT' if prepare else 'ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
   tags='locations,provider,automated,dev',apiAutomationIds=[] if ui or prepare else [tc],
   uiAutomationIds=[tc] if ui and not prepare else [],steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def sync(env,prepare):
 configure(prepare); c=client(env)
 report=core.sync(c)
 feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 cases=[c.request('GET','/api/ai/projects/1/test-cases/'+x['testId']) for x in core.CASES]
 assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 acs={a['acId']:a['text'] for a in feature['acceptanceCriteria']}
 assert all(acs[k]==v for k,v in core.ACCEPTANCE_CRITERIA)
 for want,actual in zip(core.CASES,cases):
  for k in ['title','description','expectedResult','status','apiAutomationIds','uiAutomationIds']: assert actual.get(k)==want[k],(want['testId'],k)
  assert actual['featureId']==FEATURE and actual['acId']==want['acKey']
 evidence('tcm-'+env+('-planned' if prepare else '-records')+'.md',dict(endpoint=c.base_url,report=report,feature=feature,cases=cases,readbackVerified=True))
 print(json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],cases=len(cases),readbackVerified=True)))

def results(env,path):
 c=client(env); payload=json.loads(path.read_text(encoding='utf-8'))
 feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE);payload['featureId']=feature['id']
 imported=c.request('POST','/api/ai/projects/1/test-runs/import',payload)
 assert imported['matched']==len(payload['results']) and not imported['unmatched'] and not imported.get('outOfScope'),imported
 run=c.request('GET',f"/api/ai/projects/1/test-runs/{imported['runId']}")
 assert run['environment']=='dev'
 assert {r['testId']:r['status'] for r in run['items']}=={r['testCaseId']:r['status'] for r in payload['results']}
 cases=[c.request('GET','/api/ai/projects/1/test-cases/'+r['testCaseId']) for r in payload['results']]
 assert all(a['executionStatus']==w['status'] for a,w in zip(cases,payload['results']))
 evidence(payload['remoteRunId']+'-tcm-'+env+'.md',dict(endpoint=c.base_url,imported=imported,run=run,cases=cases,readbackVerified=True))
 print(json.dumps(dict(endpoint=c.base_url,runId=imported['runId'],matched=imported['matched'],readbackVerified=True)))

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--prepare',action='store_true');p.add_argument('--results',type=Path)
 a=p.parse_args()
 if a.results: results(a.environment,a.results)
 else: sync(a.environment,a.prepare)

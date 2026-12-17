"""Synchronize PERSONAL receipt contract and actual runs with explicit TCM endpoints."""
import argparse,json,socket,functools
from pathlib import Path
import sync_tcm_product_weight as transport
import sync_tcm_relocation_batch_accounting as core
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-16/personal-provider-r1'
FEATURE='REQ-EQU-PERSONAL'
SPECS=[
 ('API-001','AC-02','Особисте та МОУ зберігаються незалежно','personalAndExistingSourcePersistIndependently','Multipart: PERSONAL count=2 і GOVERNMENT count=1; GET кожної одиниці.','Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний.'),
 ('API-002','AC-04','Порожнє й невідоме джерело відхиляються атомарно','missingOrUnknownSourceRejectsWholeReceipt','Два data rows: null, UNKNOWN_PERSONAL; сусідня валідна PERSONAL позиція.','400; жодної нової одиниці; контрольний snapshot та локація незмінні.'),
 ('API-003','AC-04','Особисте не обходить права локації','personalDoesNotBypassLocationPermissions','Новий scoped owner recipient пробує отримання PERSONAL у чужу supplier локацію.','403/404; жодного майна на supplier; recipient і контроль незмінні.'),
 ('API-004','AC-05','Конфлікт ручного інвентарного номера має зрозумілу відмову','concurrentPersonalReceiptsKeepUniqueNumbers','ADMIN і створений scoped owner: прогріті сесії, barrier; два multipart PERSONAL count=1 з одним вільним ручним номером і різними назвами/серійними номерами.','HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06.'),
 ('API-005','AC-06','Відхилений конкурентний запит відкочується повністю','rejectedConcurrentReceiptRollsBackAllPositions','Два користувачі й barrier: у кожному multipart спочатку незалежна вільна позиція, потім позиція зі спільним ручним номером. Повторний GET реєстру майна, отримань, моделей та залишків.','201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні.'),
 ('API-006','AC-07','Різні вільні ручні номери зберігаються незалежно','concurrentDistinctManualNumbersPersistIndependently','Два прогріті користувачі й barrier: різні вільні ручні inventoryNumber, name, serialNumber, description; PERSONAL.','HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні.'),
 ('API-007','AC-07','Конкурентна генерація автоматичних номерів без дублів','concurrentAutomaticNumbersRemainUnique','Два прогріті користувачі й barrier: порожні inventoryNumber, різні name, serialNumber, description; PERSONAL.','HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні.'),
 ('UI-001','AC-01','Кнопка Особисте, незалежні позиції та збереження після reload','selectsPersonalIndependentlyAndPersistsAfterReload','Форма отримання: без джерела save disabled; Особисте → МОУ → Особисте; друга позиція МОУ; UI submit; reload та картка.','Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02.'),
 ('UI-002','AC-03','Особисте зберігається у комплекті та складових','receivesPersonalKitAndAllParts','Обрати шаблон з трьома одиницями; Особисте; реальний UI submit; GET kit і всіх parts.','201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний.'),
]
def configure():
 core.FEATURE_ID=FEATURE;core.FEATURE_PARENT_ID=None;core.FEATURE_TITLE='Особисте у джерелах постачання при отриманні майна'
 core.FEATURE_DESCRIPTION='Запит 2026-12-16: нова кнопка Особисте при отриманні; API/UI та суміжні інваріанти отримання.'
 core.FEATURE_MODULE='EQU';core.FEATURE_PRIORITY='HIGH';core.DOCUMENTATION_PATH=ROOT/'docs/REQ-EQU-PERSONAL.md'
 import re
 doc=core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 core.ACCEPTANCE_CRITERIA=[(key,' '.join(text.split())) for key,text in re.findall(r'- \*\*(AC-\d+):\*\* (.*?)(?=\n- \*\*|\n\n##)',doc,re.S)]
 assert len(core.ACCEPTANCE_CRITERIA)==7
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI');test='TC-EQU-PERSONAL-'+suffix
  source=('src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java')
  core.CASES.append(dict(testId=test,featureId=FEATURE,acKey=ac,title=title,description=source+'#'+method,
   expectedResult=expected,preconditions='ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.',
   testData='Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.',
   priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',tags='equipment,receipt,personal,automated,dev',
   apiAutomationIds=[] if ui else [test],uiAutomationIds=[test] if ui else [],steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))
def sync(env):
 configure();c=transport.client(env);AUDIT.mkdir(parents=True,exist_ok=True)
 searches={}
 from urllib.parse import quote
 for query in ['Особисте','PERSONAL','provider']:
  found=c.request('GET','/api/ai/projects/1/test-cases?limit=100&q='+quote(query))
  searches[query]=found
 # Read existing objects in core.sync before writes, retain stable business IDs.
 result=core.sync(c)
 feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 cases=[c.request('GET','/api/ai/projects/1/test-cases/'+s['testId']) for s in core.CASES]
 assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 assert all({a['acId']:a['text'] for a in feature['acceptanceCriteria']}[k]==v for k,v in core.ACCEPTANCE_CRITERIA)
 for expected,actual in zip(core.CASES,cases):
  for key in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds','steps']:assert actual[key]==expected[key],(actual['testId'],key)
  assert actual['featureId']==FEATURE and actual['acId']==expected['acKey']
 evidence=dict(endpoint=c.base_url,searches=searches,feature=feature,cases=cases,verification=result,readbackVerified=True)
 (AUDIT/f'tcm-{env}-definitions.md').write_text('# TCM definitions readback\n\n```json\n'+json.dumps(evidence,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(json.dumps(dict(environment=env,featureId=feature['id'],cases=len(cases),readbackVerified=True)),flush=True)
if __name__=='__main__':
 socket.getaddrinfo=functools.lru_cache(maxsize=16)(socket.getaddrinfo)
 p=argparse.ArgumentParser();p.add_argument('environment',choices=['production','stage']);p.add_argument('--results',type=Path);p.add_argument('--audit',type=Path);a=p.parse_args()
 if a.audit:AUDIT=a.audit.resolve();AUDIT.mkdir(parents=True,exist_ok=True)
 if a.results:
  temp=ROOT/'target/personal-provider-tcm';temp.mkdir(parents=True,exist_ok=True);transport.AUDIT=temp
  transport.import_results(a.environment,a.results,FEATURE)
  payload=json.loads(a.results.read_text(encoding='utf-8'))
  data=json.loads((temp/f"{payload['remoteRunId']}-tcm-{a.environment}-run.json").read_text(encoding='utf-8'))
  (AUDIT/f"{payload['remoteRunId']}-tcm-{a.environment}-run.md").write_text('# TCM run readback\n\n```json\n'+json.dumps(data,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 else:sync(a.environment)

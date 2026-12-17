"""Agreed receipt documents contract and actual results on explicit TCM endpoints."""
import argparse,json,http.client,urllib.parse
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-15/receipt-documents-01'
FEATURE='REQ-REL-DOCS'
LEGACY_DEV_REFRESH_NOTE='Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.'
original_client=transport.client
class PersistentTcmClient(core.TcmClient):
 def __post_init__(self):
  super().__post_init__();url=urllib.parse.urlsplit(self.base_url)
  assert url.scheme=='http' and self.base_url in {'http://tcm.local','http://localhost:18100'}
  self.connection=http.client.HTTPConnection(url.hostname,url.port,timeout=90)
 def request(self,method,path,body=None):
  data=None if body is None else json.dumps(body,ensure_ascii=False).encode('utf-8')
  self.connection.request(method,path,body=data,headers={'X-TCM-Ai-Token':self.token,'Accept':'application/json','Content-Type':'application/json; charset=utf-8'})
  response=self.connection.getresponse();raw=response.read().decode('utf-8')
  if response.status>=400: raise RuntimeError(f'{method} {path} -> HTTP {response.status}: {raw}')
  return json.loads(raw) if raw else None
def client(environment):
 c=original_client(environment);return PersistentTcmClient(c.base_url,c.token)
transport.client=client
SPECS=[
 ('API-001','AC-01','П’ять файлів зберігаються з точним вмістом','fiveFilesRoundTrip','Multipart request + files: PDF, PNG, JPG, XLSX і PDF; GET; download кожного та ZIP.','П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0.'),
 ('API-002','AC-06','Шість файлів відхиляються атомарно','sixFilesRejectedAtomically','POST з шістьма PDF; повторний GET scoped journal і stock.','400; список і залишок не змінилися.'),
 ('API-003','AC-06','Межа 50 МБ та відсутність окремого ліміту','sizeBoundaryAndNoPerFileLimit','Один PDF рівно 50 МіБ, GET/download; окремий POST 50 МіБ +1 байт.','Рівно 50 дозволено; більше відхилено без часткового receipt/stock.'),
 ('API-004','AC-09','Редагування враховує збережені й видалені файли','editRespectsCountAndRemovals','П’ять файлів; додати шостий; видалити один + додати новий; GET обох отримань.','Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні.'),
 ('API-005','AC-06','Сума розмірів враховує вже збережені файли','editRespectsStoredBytes','Збережені 30 МБ; додати 21 МБ; потім видалити 30 МБ і додати 21 МБ.','51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти.'),
 ('API-006','AC-09','Ізоляція завантаження й видалення файлів','fileIdsAndScopeAreIsolated','Підмінити file ID сусіднім отриманням, storageId контрольною локацією; removedFileIds чужого файлу.','403/404/400; жодних байтів чи змін збережених файлів.'),
 ('API-007','AC-06','Конкурентне додавання не обходить п’ять файлів','concurrentEditsPreserveLimit','Два прогріті клієнти: barrier append до receipt із чотирма файлами; потім append до різних receipt.','Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні.'),
 ('API-008','AC-08','Сумісність старого multipart file','legacyMultipartStillDownloads','POST з одним файлом у part file; GET/download.','Файл у масиві files, точні назва/байти. Це не доказ історичної міграції.'),
 ('UI-001','AC-03','Заголовок, лічильник, tooltip та checkbox','formLayoutAndLongName','Відкрити реальну форму; довга назва через chooser.','Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається.'),
 ('UI-002','AC-02','Кілька виборів і видалення на межі п’яти','sequentialSelectionsAndRemoval','Chooser 2, потім ще 4; перевірити перші 5, disabled та помилку; прибрати кожен.','Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна.'),
 ('UI-003','AC-02','Drag/drop не перевищує п’ять файлів','dropStopsAtFive','Drop п’яти, потім шостого.','П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній.'),
 ('UI-004','AC-05','Недозволений формат не додається','unsupportedFormatIsRejected','Chooser TXT разом із PDF.','Лише PDF, точний текст помилки з назвою TXT.'),
 ('UI-005','AC-04','Червоні бейджі й блокування збереження понад 50','overflowBlocksUntilRemoved','Відкрити редагування валідного receipt; chooser 30+21 МБ; перевірити помилку й кольори; прибрати 21.','Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled.'),
 ('UI-006','AC-01','Реальне UI створення всіх форматів','uiCreatePersistsSupportedFormats','Заповнити форму і chooser PDF/PNG/JPG/XLSX; submit; GET/download.','Усі чотири файли з точними байтами збережено; stock +1, контроль 0.'),
 ('UI-007','AC-07','Один файл, порожній стан і завантаження','singleDownloadAndEmptyState','Журнал власного receipt без файлів та з одним; клік скрепки.','Сіре без документів; tooltip назви; одразу download точних байтів, без попапу.'),
 ('UI-008','AC-07','Попап, нова вкладка та окремі/ZIP download','popupOpensAndDownloadsAll','PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.','Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP.'),
 ('UI-009','AC-09','UI видаляє й додає збережені документи','uiEditAddsAndRemoves','API два файли й sibling; UI edit → remove → chooser нового → submit → reload/GET.','Старий файл видалений, новий і решта збережені; sibling і stock незмінні.'),
 ('API-009','AC-06','Конкурентне додавання не обходить 50 МБ','concurrentEditsPreserveTotalBytes','Збережені 30 МБ; два прогріті barrier append по 11 МБ; повторний GET.','HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний.'),
 ('UI-010','AC-08','Справжній історичний файл після міграції','actualPreMigrationReceiptDownloads','Read-only DB: receipt created/updated до V251, file size NULL; журнал історичної локації; скрепка download.','Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних.'),
]
def configure(planned):
 core.FEATURE_ID=FEATURE;core.FEATURE_PARENT_ID=None;core.FEATURE_TITLE='Документи отримання — до 5 файлів'
 core.FEATURE_DESCRIPTION='Контракт користувача 2026-12-15: 5 документів / 50 МБ, форма, журнал, редагування, міграція.'
 core.FEATURE_MODULE='WMS';core.FEATURE_PRIORITY='HIGH';core.DOCUMENTATION_PATH=ROOT/'docs/REQ-REL-DOCS.md'
 core.ACCEPTANCE_CRITERIA=[(l.split('**')[1].split('.')[0],l.split('**',2)[2].strip()) for l in core.DOCUMENTATION_PATH.read_text(encoding='utf-8').splitlines() if l.startswith('- **AC-')]
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI');tid='TC-REL-DOCS-'+suffix
  cls='src/test/java/com/erp/tests/'+('ui/ReceiptDocumentsUiTest' if ui else 'functional/relocation/ReceiptDocumentsApiTest')+'.java'
  preconditions='ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.'
  if suffix=='UI-010': preconditions+=' Потрібен доступний фізичний файл історичного отримання до V251. '+LEGACY_DEV_REFRESH_NOTE
  core.CASES.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description=cls+'#'+method,
    preconditions=preconditions,
    expectedResult=expected,status='DRAFT' if planned else 'ACTIVE',priority='HIGH',severity='MAJOR',testType='UI' if ui else 'FUNCTIONAL',
    apiAutomationIds=[] if planned or ui else [tid],uiAutomationIds=[] if planned or not ui else [tid],
    steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))
def sync(environment,planned):
 configure(planned);c=transport.client(environment);report=core.sync(c)
 f=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 assert f['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 cases=[]
 for expected in core.CASES:
  actual=c.request('GET','/api/ai/projects/1/test-cases/'+expected['testId'])
  for field in ['title','description','status','expectedResult','apiAutomationIds','uiAutomationIds']: assert actual.get(field)==expected[field],(actual['testId'],field)
  assert actual['featureId']==FEATURE and actual['acId']==expected['acKey'];cases.append(actual)
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/f'tcm-{environment}-definitions.md').write_text('# TCM definitions readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,feature=f,cases=cases,report=report,verified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(json.dumps(dict(endpoint=c.base_url,featureDbId=f['id'],cases=len(cases),verified=True)),flush=True)
def sync_adjacent(environment):
 stage=client('stage');prefix='/api/ai/projects/1';feature='REQ-WMS-EXPENSE';tid='TC-EXP-UI-003'
 source=stage.request('GET',prefix+'/features/'+feature)
 case=stage.request('GET',prefix+'/test-cases/'+tid)
 doc=(ROOT/'docs/REQ-WMS-EXPENSE.md').read_text(encoding='utf-8')
 text='Журнал має колонки Дата, Локація, Ресурси, Створив, Опис, Люди · люд-год, Дії. Під описом — спільна скрепка документів: один файл завантажується одразу; кілька відкривають попап Документи · N. Назви PDF/JPG/PNG відкривають нову вкладку, назва XLSX завантажує файл; є окремий download і ZIP. Остання явна домовленість 2026-12-15. Перегляд містить номер, дату, локацію, звіт, автора/час, редактора, вкладення та матеріали. Редагування й видалення доступні з журналу.'
 c=client(environment);fp=prefix+'/features/'+feature;before=c.get_optional(fp)
 payload={k:source.get(k) for k in ['featureId','title','description','module','priority','status']};payload['documentation']=doc
 c.request('PUT' if before else 'POST',fp if before else prefix+'/features',payload)
 saved=c.request('GET',fp);acs={a['acId']:a for a in saved['acceptanceCriteria']}
 for ac in source['acceptanceCriteria']:
  key=ac['acId'];expected=text if key=='AC-08' else ac['text']
  if key not in acs: c.request('POST',prefix+'/acceptance-criteria',dict(featureId=feature,acKey=key,text=expected))
  elif key=='AC-08': c.request('PUT',prefix+'/acceptance-criteria/'+str(acs[key]['id']),dict(text=expected))
 saved=c.request('GET',fp);ac=next(a for a in saved['acceptanceCriteria'] if a['acId']=='AC-08')
 cp=prefix+'/test-cases/'+tid;current=c.get_optional(cp)
 body={k:case.get(k) for k in ['testId','title','description','preconditions','status','priority','severity','testType','tags','apiAutomationIds','uiAutomationIds']}
 body.update(featureId=feature,acceptanceCriterionId=ac['id'],expectedResult='UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline.',
  steps=[dict(s) for s in case['steps']])
 body['steps'][2]['actionText']='З журналу натиснути скрепку одного файла; звірити tooltip, назву й точні завантажені байти; відредагувати кількість до 10 й опис через UI.'
 body['steps'][-1]['expectedText']=body['expectedResult']
 c.request('PUT' if current else 'POST',cp if current else prefix+'/test-cases',body)
 actual=c.request('GET',cp);assert actual['expectedResult']==body['expectedResult'] and actual['steps']==body['steps']
 assert saved['documentation']==doc and ac['text']==text
 (AUDIT/f'tcm-{environment}-adjacent.md').write_text('# Adjacent shared document regression\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,feature=saved,case=actual,verified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(json.dumps(dict(endpoint=c.base_url,adjacentFeatureId=saved['id'],testCaseId=actual['id'],verified=True)),flush=True)
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--planned',action='store_true');p.add_argument('--adjacent',action='store_true');p.add_argument('--import-results',type=Path);a=p.parse_args()
 if a.import_results:
  transport.AUDIT=ROOT/'.tmp';transport.import_results(a.environment,a.import_results,'REQ-WMS-EXPENSE' if a.adjacent else FEATURE)
  payload=json.loads(a.import_results.read_text(encoding='utf-8'));name=payload['remoteRunId']+'-tcm-'+a.environment+'-run'
  readback=json.loads((transport.AUDIT/(name+'.json')).read_text(encoding='utf-8'))
  (AUDIT/(name+'.md')).write_text('# TCM run readback\n\n```json\n'+json.dumps(readback,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 elif a.adjacent: sync_adjacent(a.environment)
 else: sync(a.environment,a.planned)

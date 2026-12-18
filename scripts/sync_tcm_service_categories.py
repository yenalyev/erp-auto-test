"""CPMA-6637 definitions/results on explicit production + stage endpoints; never print secrets."""
import argparse
import json
import re
import socket
import tomllib
import xml.etree.ElementTree as ET
from datetime import datetime, timezone
from concurrent.futures import ThreadPoolExecutor
from functools import lru_cache
from pathlib import Path
from urllib.parse import quote
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-17/CPMA-6637-service-categories-r1'
BASE='/api/ai/projects/1'
REQ='REQ-EQU-SCAT'
socket.getaddrinfo=lru_cache(maxsize=64)(socket.getaddrinfo)
CASES=[
 ('API-001','AC-03','namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices','Обов’язкова назва, унікальність у службі та незалежність A/B'),
 ('API-002','AC-04','renameAndDeleteKeepMarkAndNeighboringEquipment','Перейменування/видалення зберігає позначку й інші бізнес-поля'),
 ('API-003','AC-07','mixedAssignAndClearOnlyTouchMarkedUnits','Змішане призначення та очищення змінює лише позначені одиниці'),
 ('API-004','AC-12','unmarkAndRemarkNeverRestoreCategory','Зняття й повторна позначка не відновлює категорію'),
 ('API-005','AC-13','locationEditorCannotReadServiceCategoryDirectory','Керівник локації не читає довідник чужої служби'),
 ('API-006','AC-13','foreignServiceCannotReadOrMutateCategory','Керівник служби Б не читає й не змінює категорії А'),
 ('API-007','AC-01','serviceLocationHeadCanMaintainOwnCategories','Керівник локації (служби) підтримує власні категорії зі стандартною роллю'),
 ('API-008','AC-02','concurrentUniqueNamesStayUniqueAndDistinctNamesPersist','Конкурентна унікальність назв і збереження сумісних створень'),
 ('API-009','AC-12','concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory','Одночасне зняття позначки та категоризація не відновлює службу чи категорію'),
 ('API-010','AC-07','markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate','Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації'),
 ('UI-001','AC-01','createSearchAndZeroCount','UI створення, пошук, нульова кількість та повторне читання'),
 ('UI-002','AC-02','blankDuplicateRenameAndCancel','UI порожня/дубльована назва, inline помилка та скасування'),
 ('UI-003','AC-04','renameAppearsOnServiceAsset','Перейменування через UI оновлює бейдж на майні служби'),
 ('UI-004','AC-05','deleteUsedCategoryWithConfirmation','Видалення використаної категорії з підтвердженням і скасуванням'),
 ('UI-005','AC-06','deleteEmptyCategoryWithoutConfirmation','Порожня категорія видаляється без підтвердження'),
 ('UI-006','AC-07','mixedBulkShowsWarningAndChangesOnlyTwo','Масове редагування 2 із 3 із попередженням до збереження'),
 ('UI-007','AC-08','keepDefaultAndExplicitClear','Не змінювати та явне очищення категорій через UI'),
 ('UI-008','AC-10','inlineCreateSelectsAndAssignsCategory','Нова категорія у bulk одразу вибрана і зберігається на майні'),
 ('UI-009','AC-14','serviceAssetsColumnAndCombinedCategoryFilters','Колонка та фільтри категорії: керівник служби, історична перевірка ADMIN збережена'),
 ('UI-010','AC-11','countLinkOpensServiceAssetsFilteredByCategory','Кількість у довіднику веде на відфільтровану вітрину'),
 ('UI-011','AC-15','downloadedExcelContainsServiceCategoryAndValue','Excel вітрини містить категорію та правильне значення'),
 ('UI-012','AC-13','locationEditorCannotSeePrivateServiceCategory','UI керівника локації приховує внутрішні категорії служби'),
 ('UI-013','AC-10','inlineCategoryValidatesBlankDuplicateAndCancel','Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування'),
 ('UI-014','AC-13','serviceBDirectoryShowsOnlyOwnCategories','Довідник служби Б у UI не показує категорії А'),
]
REGRESSION={
 'locationEditorCannotWriteOffFreeOrMarkedEquipment':'TC-EQU-SREQ-API-010',
 'onlyMarkingServiceCanRemoveItsMark':'TC-EQU-SREQ-API-011',
 'markedEquipmentCountsInServiceDashboardAndLocationFilters':'TC-EQU-SREQ-API-012',
}

def save(name,value):
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/(name+'.md')).write_text('# CPMA-6637 TCM evidence\n\n```json\n'+json.dumps(value,ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')

def client(label):
 cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
 key,url=('tcm-ai-prod','http://tcm.local') if label=='production' else ('tcm-ai','http://localhost:18100')
 return TcmClient(url,cfg['mcp_servers'][key]['env']['TCM_AI_TOKEN'])

def discover(c,label):
 found={q:c.request('GET',BASE+'/test-cases?q='+quote(q)+'&limit=200') for q in ['CPMA-6637','Категорії служби','REQ-EQU-SCAT']}
 save(label+'-discovery',dict(endpoint=c.base_url,queries=found))
 print(label,'discovered', {k:len(v) for k,v in found.items()},flush=True)

def prepare(c,label):
 discover(c,label)
 doc=(ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
 path=BASE+'/features/'+REQ
 old=c.get_optional(path);save(label+'-feature-before',old)
 body=dict(title='CPMA-6637: Категорії служби для позначеного майна',description='Внутрішній довідник служби, категоризація позначеного майна, UI/Excel та ізоляція доступу.',documentation=doc,priority='HIGH')
 c.request('PUT' if old else 'POST',path if old else BASE+'/features',body if old else dict(body,featureId=REQ,module='EQU'))
 feature=c.request('GET',path)
 for key,text in re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M):
  ac=next((a for a in feature['acceptanceCriteria'] if a.get('acId',a.get('acKey'))==key),None)
  if ac is None:c.request('POST',BASE+'/acceptance-criteria',dict(featureId=REQ,acKey=key,text=text))
  elif ac['text']!=text:c.request('PUT',BASE+'/acceptance-criteria/'+str(ac['id']),dict(text=text))
 feature=c.request('GET',path)
 assert all(feature[k]==v for k,v in body.items())
 for key,text in re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M):assert next(a for a in feature['acceptanceCriteria'] if a['acId']==key)['text']==text
 save(label+'-feature-verified',feature)
 def case(spec):
  suffix,ac,method,title=spec;tid='TC-EQU-SCAT-'+suffix;ui=suffix.startswith('UI');cls='ServiceCategoryUiTest' if ui else 'ServiceCategoryApiTest'
  file='src/test/java/com/erp/tests/'+('ui/' if ui else 'functional/equipment/')+cls+'.java'
  source=(ROOT/file).read_text(encoding='utf-8');assert '@TestCaseId("'+tid+'")' in source and method in source
  old=c.get_optional(BASE+'/test-cases/'+tid);save(label+'-'+suffix+'-before',old)
  body=dict(title=title,description=f'CPMA-6637; {REQ}/{ac}; {file}#{method}. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.',
   featureId=REQ,acKey=ac,status='ACTIVE',priority='HIGH',severity='MAJOR',testType='UI' if ui else 'FUNCTIONAL',automation=True,
   apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],preconditions='ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.',
   steps=[dict(stepOrder=1,actionText='Підготувати ізольовані дані та виконати '+method,expectedText=title),dict(stepOrder=2,actionText='Перевірити повторні GET, контроль та cleanup.',expectedText='Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані.')],expectedResult=title)
  if suffix in ['API-007','UI-001']:
   body['preconditions']='ERP dev; штатна роль Керівник локації лише на власній динамічній службі A; без вручну доданих permission keys. Role definition, grant і effective permissions збережені; фізична target та служба B без equipment.update.'
   body['description']+=' Ретест на прямий запит користувача: Керівник локації (служби). API-007 історично отримав 403 для explicit read/decide актора БЕЗ цієї ролі; такий FAIL не підтверджує дефект керівника служби. UI-001 історично виконувався ADMIN. Історія збережена; новий прогін окремий. Загальний доступ будь-якого співробітника цими рольовими кейсами не доводиться.'
  if suffix in ['API-005','API-006','UI-003','UI-009','UI-010','UI-011','UI-012','UI-014']:
   scope='звичайній фізичній локації без прав на службу A' if suffix in ['API-005','UI-012'] else ('службі B без прав на службу A' if suffix in ['API-006','UI-014'] else 'службі A')
   body['preconditions']='ERP dev. Штатна системна роль Керівник локації лише на '+scope+'. Рівно один scoped role grant, жодних вручну доданих permission keys; ADMIN готує власні динамічні дані. Role definition, grants/effective й cleanup перевіряються.'
   body['description']+=' Повторна перевірка решти дефектів на прямий запит користувача під штатною роллю Керівник локації (служби). Історичні ADMIN/explicit-permission результати збережені, новий прогін окремий.'
   if suffix=='UI-009':body['description']+=' Чинний рольовий ретест перевіряє AC-11; первинний зв’язок AC-14 збережений для історичного ADMIN доказу. Поточний прогін не є повторною перевіркою ADMIN.'
  c.request('PUT' if old else 'POST',BASE+'/test-cases'+('/'+tid if old else ''),body if old else dict(body,testId=tid))
  saved=c.request('GET',BASE+'/test-cases/'+tid)
  for key,value in body.items():
   if key not in ['acKey','featureId']:assert saved[key]==value,(tid,key)
  assert saved['featureId']==REQ and saved['acId']==ac
  save(label+'-'+suffix+'-verified',saved)
 with ThreadPoolExecutor(max_workers=4) as pool:list(pool.map(case,CASES))
 print(label,'verified feature, 15 AC,',len(CASES),'cases',flush=True)

def results(c,label,run):
 path=ROOT/'target'/run/'surefire-reports/testng-results.xml'
 tree=ET.parse(path);ids={**REGRESSION,**{method:'TC-EQU-SCAT-'+suffix for suffix,_,method,_ in CASES},'serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate':'TC-EQU-SCAT-API-007'};rows=[]
 for method in tree.findall('.//test-method'):
  if method.get('is-config')=='true' or method.get('name') not in ids:continue
  exception=method.find('exception');message=''.join(exception.itertext()).strip() if exception is not None else None
  # TCM AutotestResultDto uses LocalDateTime; preserve the Kyiv wall time from TestNG.
  started=method.get('started-at');assert started.endswith(' EET'),started
  stamp=datetime.fromisoformat(started.removesuffix(' EET')).isoformat()
  rows.append(dict(testCaseId=ids[method.get('name')],status={'PASS':'PASS','FAIL':'FAIL','SKIP':'SKIPPED'}[method.get('status')],durationMs=int(method.get('duration-ms','0')),errorMessage=message,executedAt=stamp))
 assert rows,'No actual execution; refuse invented run'
 for feature_id,suffix in [(REQ,''),('REQ-EQU-SREQ','-regression')]:
  selected=[r for r in rows if r['testCaseId'].startswith('TC-EQU-SCAT-')==(suffix=='')]
  if not selected:continue
  remote=run+suffix;stem=label+'-'+remote
  feature=c.request('GET',BASE+'/features/'+feature_id)
  body=dict(remoteRunId=remote,runName='CPMA-6637 '+remote,environment='dev',suite='service-categories',featureId=feature['id'],results=selected)
  previous=AUDIT/(stem+'-import.md');imported=None
  if previous.exists():
   imported=json.loads(previous.read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
   if imported.get('outOfScope'):
    save(stem+'-mixed-scope-attempt',dict(response=imported,note='Related REQ-EQU-SREQ results are imported separately in their original feature scope.'))
  save(stem+'-import-input',body)
  # A completed import is read back rather than posted again: preserve its exact execution history.
  if imported is None:
   imported=c.request('POST',BASE+'/test-runs/import',body);save(stem+'-import',imported)
  rid=imported.get('id',imported.get('runId'));assert rid is not None
  saved=c.request('GET',BASE+'/test-runs/'+str(rid))
  assert {r['testId']:r['status'] for r in saved['items']}=={r['testCaseId']:r['status'] for r in selected}
  save(stem+'-verified',dict(endpoint=c.base_url,run=saved,readbackVerified=True))
  for row in selected:
   case=c.request('GET',BASE+'/test-cases/'+row['testCaseId'])
   if case['executionStatus']!=row['status']:
    # An older run cannot override a later execution; validate this run's item in history instead.
    history=c.request('GET',BASE+'/test-cases/'+row['testCaseId']+'/results')
    assert any(item['runId']==rid and item['status']==row['status'] for item in history['runResults'])
    save(stem+'-'+row['testCaseId']+'-historical-status',dict(case=case,history=history,verifiedRunId=rid))
  print(label,remote,'run verified',rid,flush=True)

RUNS=['cpma-6637-dev-r1','cpma-6637-supplement-r1','cpma-6637-bulk-r2','cpma-6637-confirm-r2','cpma-6637-bulk-r3','cpma-6637-service-ownership-r1']

def final_verify(c,label):
 latest={}
 for run in RUNS:
  artifact=json.loads((AUDIT/(run+'-actual-results.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
  assert not artifact['configurationFailures'],run
  assert all(row['status']=='PASS' for row in artifact['cleanup']),run
  for row in artifact['rows']:latest[row['testId']]=row['status']
 feature=c.request('GET',BASE+'/features/'+REQ)
 doc=(ROOT/'docs/REQ-EQU-SCAT.md').read_text(encoding='utf-8')
 assert feature['documentation']==doc
 assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==dict(re.findall(r'^\| (AC-\d+) \| (.+) \|$',doc,re.M))
 def read_case(tid):
  saved=c.request('GET',BASE+'/test-cases/'+tid)
  assert saved['executionStatus']==latest[tid],(label,tid,saved['executionStatus'],latest[tid])
  assert saved['automation'] and saved['status']=='ACTIVE'
  assert saved['featureId']==(REQ if tid.startswith('TC-EQU-SCAT-') else 'REQ-EQU-SREQ')
  return saved
 with ThreadPoolExecutor(max_workers=4) as pool:cases=list(pool.map(read_case,latest))
 runs={}
 for run in RUNS+['cpma-6637-supplement-r1-regression']:
  imported=json.loads((AUDIT/(label+'-'+run+'-verified.md')).read_text(encoding='utf-8').split('```json\n')[1].split('\n```')[0])
  saved=c.request('GET',BASE+'/test-runs/'+str(imported['run']['id']))
  # AiTestRunDto exposes the run ID/name, not remoteRunId; compare all persisted execution fields.
  assert saved['id']==imported['run']['id'] and saved['name']=='AUTO CPMA-6637 '+run
  assert saved['environment']=='dev' and saved['status']=='COMPLETED'
  assert {(r['testId'],r['status'],r['executedAt']) for r in saved['items']}=={(r['testId'],r['status'],r['executedAt']) for r in imported['run']['items']}
  runs[run]=saved['id']
 save(label+'-final-sync-verified',dict(endpoint=c.base_url,feature=feature,cases=cases,runs=runs,latestStatuses=latest,readbackVerified=True))
 print(label,'FINAL verified',len(cases),'cases and',len(runs),'runs',flush=True)

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('mode',choices=['discover','prepare','results','finalize']);p.add_argument('--run',default='cpma-6637-dev-r1');a=p.parse_args()
 def execute(label):
  c=client(label)
  if a.mode=='prepare':prepare(c,label)
  elif a.mode=='discover':discover(c,label)
  elif a.mode=='finalize':final_verify(c,label)
  else:results(c,label,a.run)
 with ThreadPoolExecutor(max_workers=2) as pool:list(pool.map(execute,['production','stage']))

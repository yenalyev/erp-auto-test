"""Idempotent CPMA-1066 contract/case sync; local endpoint is explicitly port 18100."""
import argparse
import json
import tomllib
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
from sync_tcm_production_location_column import import_local_results

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'
core.FEATURE_ID = 'REQ-NON-SER-MAN'
core.FEATURE_PARENT_ID = 'REQ-MFG'
core.FEATURE_TITLE = 'Несерійне виробництво'
core.FEATURE_MODULE = 'NON-SER-MAN'
core.FEATURE_PRIORITY = 'MEDIUM'
core.FEATURE_DESCRIPTION = 'Виготовлення несерійного ресурсу з партією та переміщення результату між локаціями. Без статусів; строк керівника — два дні від початку, адміністратор без обмеження.'
core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-NSP-TRANSFER.md'
core.ACCEPTANCE_CRITERIA = [
 ('AC-01', 'Керівник локації або адміністратор може використати ресурси для несерійного виробництва лише в межах доступного залишку; після операції залишок не стає від’ємним.'),
 ('AC-02', 'Керівник локації може створювати, виправляти й видаляти несерійне виробництво в межах двох календарних днів від дати початку включно. Пізніша дія відхиляється без зміни даних.'),
 ('AC-03', 'Адміністратор може створювати, виправляти й видаляти несерійне виробництво незалежно від дати початку.'),
 ('AC-04', 'Редагування дати початку старого запису не обходить двохденний строк керівника: перевіряється також початкова дата запису.'),
 ('AC-05', 'Видалення несерійного виробництва повертає використані ресурси на вихідну локацію й забирає доступний вироблений результат. Уже передані результати не можна знищити редагуванням або видаленням виробництва.'),
 ('AC-06', 'Керівник локації або адміністратор може зареєструвати несерійне виробництво без витрати ресурсів.'),
 ('AC-07', 'Контракт і форма несерійного виробництва не містять статусів «В роботі/Завершено»; збережений результат одразу обліковується на залишках.'),
 ('AC-08', 'У журналі несерійного виробництва керівник локації, адміністратор і користувач із правом аудиту бачать загальну кількість виготовленої продукції.'),
 ('AC-09', 'Новий або існуючий несерійний виріб обліковується як ресурс з одиницею та партією. Часткова й повна передача між локаціями зберігає ресурс, партію й точні кількості; виробничий запис, сировина й контрольна локація незмінні.'),
 ('AC-10', 'Керівник переміщує результат лише з дозволеної локації. Підміна senderId/storageId не надає доступу до чужої локації й не змінює дані.'),
 ('AC-11', 'Переміщення з кількістю понад залишок або нуль відхиляється без змін. Зменшення чи видалення виробництва не може анулювати вже переданий результат; відмова атомарна.'),
 ('AC-12', 'Конфліктні конкурентні видачі не витрачають спільний результат двічі; сумісні видачі зберігають точні кількості без lost update. Для сумісних видач погоджено контрольований 409 з узгодженими залишками та одним безпечним повтором після GET. Одночасне виготовлення одного виробу створює різні партії з точними залишками сировини й продукції.'),
 ('AC-13', 'У виробництві можна вибрати наявний несерійний виріб. У спільному списку видачі несерійний виріб має відповідну позначку, звичайна сировина показана без неї. Видача зберігає ресурс, UUID партії та кількість.'),
]
SPECS = [
 ('API','001','AC-09','Результат є складським ресурсом з партією без статусу','outputIsStockResourceWithBatchWithoutStatus','POST newProduct з amount=10, usage=2; повторний GET ресурсу/виробництва/історії й залишків A/B/C.','Output=10, raw=80; nonSeries=true, партія збережена, PRODUCED=10, USED=20, статус відсутній; B/C=0.'),
 ('API','002','AC-09','Часткова й повна передача результату зі збереженням партії','partialThenFullTransferPreservesBatchAndProduction','Send+receive A→B 4, потім 6; повторні GET залишків/партій/виробництва.','Після 4: A=6/B=4; після 6: A=0/B=10. UUID партії однаковий, raw=80, C=0, виробництво незмінне.'),
 ('API','003','AC-11','Overdraw і нуль не змінюють стан','overdrawAndZeroTransferLeaveStockUnchanged','Зі snapshot stock=10 відправити 11 і 0.','Обидва запити відхилені 400/409/422; усі власні залишки й запис виробництва незмінні.'),
 ('API','004','AC-11','Зменшення й видалення вже переданого результату атомарно відхилені','reductionAndDeletionCannotInvalidateMovedOutput','Передати 7; replay PUT snapshot amount=6; DELETE виробництва.','Обидві дії відхилені; A=3/B=7, raw=80, C=0 та виробничий запис незмінні.'),
 ('API','005','AC-12','Конфліктні одночасні передачі 7+7 зі stock=10','competingTransfersCannotDoubleSpendOutput','Два payload зі snapshot, прогріта сесія, latch, замір інтервалів.','Інтервали перекриваються; один 200 й одна контрольована 4xx, A=3, B/C=0 до приймання; усі успішні ID tracked.'),
 ('API','006','AC-12','Сумісні одночасні передачі 4+6 не втрачають оновлення','compatibleTransfersDoNotLoseStockUpdates','Два конкурентні payload 4 та 6 з однієї партії stock=10. За погодженого 409 — GET залишку і один повтор того самого запиту.','200 або контрольований 409 без часткового списання. Після безпечного повтору обидва 200, різні ID з точними кількостями 4/6, A=0, raw=80, B/C=0 до приймання.'),
 ('API','007','AC-12','Одночасне виготовлення створює різні партії','simultaneousProductionMintsDistinctBatches','Два конкурентні POST productResourceId, amount=2, usage=2 зі спільного snapshot.','Обидва 200; різні UUID/номери партій; GET кожного запису збігається; output=14/raw=72, B/C=0.'),
 ('API','008','AC-02','Два дні від start, захист від обходу та виняток адміністратора','twoDayBoundaryUsesStartAndAdminMayBackdate','Власний owner A: створити, редагувати й видалити запис зі start=today-2; відмови для today-3 і спроби пересунути start старого запису; ADMIN створює/редагує/видаляє today-3.','На межі today-2 owner дозволені create/update/delete з повторним GET; today-3 owner відмовлено без зміни запису/залишків, включно з підміною start. ADMIN може створити/оновити старий запис і видалити його під час cleanup.'),
 ('API','009','AC-10','Права на динамічну локацію не можна підмінити','ownerScopeCannotBeForgedByStorageId','Owner лише A: send від C; PUT з storageId=B; потім дозволений send A→B.','Чужі дії 403 без змін; дозволений send A→B 200, A=9, B/C=0, сировина й запис незмінні.'),
 ('UI','001','AC-13','UI створює існуючий несерійний виріб без статусів','existingProductCanBeProducedThroughFormWithoutStatus','Відкрити форму, вибрати власний існуючий продукт, 2 одиниці без сировини, зберегти UI.','Статусів немає; POST 200, повторний GET, нова партія того самого ресурсу; output=12/raw=80, B/C=0.'),
 ('UI','002','AC-13','UI видає несерійний виріб з його партією','commonResourcePickerDistinguishesAndSendsNonSeriesBatch','Вибрати створену локацію B, звірити позначку несерійного виробу та її відсутність у звичайної сировини. Оформити видачу 4 одиниць з власної партії.','POST 200, повторний GET з тим самим ресурсом, UUID, номером і кількістю партії. A=6, B=0 до приймання, raw=80/C=0, виробничий запис незмінний.'),
 ('API','010','AC-05','Редагування, видалення та total нового контракту','editDeleteAndFilteredTotalPreserveSibling','POST існуючого виробу amount=2; PUT snapshot amount=3; GET total; DELETE; GET total.','Output/raw=13/74 після редагування, total=13; після DELETE output/raw=10/80, total=10. GET видаленого 404/400; main/B/C незмінні.'),
 ('API','011','AC-09','Невалідні продукт і кількість не створюють phantom stock','invalidProductAndAmountDoNotCreatePhantomStock','POST regular productResourceId і POST amount=0 зі snapshot.','Обидва 400; точні залишки A/B/C і виробничий запис незмінні.'),
]
core.CASES = []
for layer, suffix, ac, title, method, action, expected in SPECS:
 test_id=f'TC-NSP-MOVE-{layer}-{suffix}'
 class_path=('functional/non_series_production/NonSeriesTransferApiTest' if layer=='API' else 'ui/NonSeriesTransferUiTest')
 core.CASES.append(dict(testId=test_id,featureId=core.FEATURE_ID,acKey=ac,title=title,
  description=f'src/test/java/com/erp/tests/{class_path}.java#{method}',expectedResult=expected,
  preconditions='ERP dev. ADMIN створює власні динамічні A/B/C, raw=100 і результат=10. Тимчасовий керівник отримує грант тільки на створену локацію A.',
  testData='Маркер nsp-transfer-UUID. Усі успішні операції tracked; cleanup передач→виробництв→надходжень, архівація ресурсів/локацій з GET.',
  priority='HIGH',severity='MAJOR',status='ACTIVE',testType='FUNCTIONAL' if layer=='API' else 'UI',
  tags='non-series,transfer,CPMA-1066,automated,dev',
  apiAutomationIds=[test_id] if layer=='API' else [],uiAutomationIds=[test_id] if layer=='UI' else [],
  steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def payload():
 return dict(feature=dict(featureId=core.FEATURE_ID,description=core.FEATURE_DESCRIPTION,documentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8')),
  acceptanceCriteria=[dict(acKey=k,text=t) for k,t in core.ACCEPTANCE_CRITERIA],cases=core.CASES)

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__)
 parser.add_argument('--payload',action='store_true')
 parser.add_argument('--local',action='store_true')
 parser.add_argument('--results',nargs='*',default=[])
 args=parser.parse_args()
 if args.payload: print(json.dumps(payload(),ensure_ascii=False))
 if args.local:
  cfg=tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
  client=core.TcmClient('http://localhost:18100',cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
  report=core.sync(client)
  feature=client.request('GET','/api/ai/projects/1/features/'+core.FEATURE_ID)
  runs=import_local_results(client,feature['id'],args.results)
  cases=[client.request('GET','/api/ai/projects/1/test-cases/'+c['testId']) for c in core.CASES]
  for expected,actual in zip(core.CASES,cases):
   for field in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']: assert expected[field]==actual[field],(expected['testId'],field)
  AUDIT.mkdir(parents=True,exist_ok=True)
  (AUDIT/'nsp-transfer-local-tcm.json').write_text(json.dumps(dict(report=report,feature=feature,cases=cases,runs=runs),ensure_ascii=False,indent=2),encoding='utf-8')
  print(json.dumps(dict(endpoint=client.base_url,feature=feature['id'],cases=len(cases),runs=[r['id'] for r in runs],readbackVerified=True)))

"""Sync code-derived invoice import contract and actual dev results to explicit TCM endpoints."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as shared

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-11-24/invoice-import-20261124-r1'
FEATURE = 'REQ-REL-INVOICE-IMPORT'
SPECS = [
 ('API-001','AC-01','Парсинг справжнього XLSX та точні значення','xlsxPreservesInvoiceValues','XLSX: 1234,5 × 2,50; сума 3086,25; точна назва ресурсу.','200; номер/дата/сторони/одиниця; MATCHED, один рядок; каталог, journal та залишки незмінні.'),
 ('API-002','AC-01','Парсинг справжнього legacy XLS','xlsPreservesInvoiceValues','Той самий шаблон у HSSF XLS.','Ті самі значення й зіставлення; ізоляція.'),
 ('API-003','AC-02','Коректні, невідомі та нерозпізнані рядки','partialRowsRemainAvailable','Відомий ресурс, нечислова кількість, невідомий товар.','Два рядки; MATCHED/UNMATCHED; один unrecognized; підсумок виключено; дані незмінні.'),
 ('API-004','AC-03','Інший формат відхиляється','unsupportedFileIsRejected','Файл invoice.pdf із довільними байтами.','400; errors містить file; стан незмінний.'),
 ('API-005','AC-03','Пошкоджений XLSX відхиляється','brokenWorkbookIsRejected','Файл invoice.xlsx із байтами 1,2,3.','400; errors містить file; стан незмінний.'),
 ('API-006','AC-03','Порожній файл відхиляється','emptyWorkbookIsRejected','Порожній invoice.xlsx.','400; errors містить file; стан незмінний.'),
 ('API-007','AC-04','Право власної локації не дозволяє парсинг для чужої','recipientPermissionIsEnforced','Новий location owner на recipient; той самий XLSX на recipient/control.','200 для дозволеної, 403 для контрольної; обидві локації та каталог незмінні.'),
 ('API-008','AC-02','ACCOUNTING alias має пріоритет над схожою назвою','accountingAliasOverridesNameSuggestions','Parse схожої назви; створити alias articleCode на sibling; replay того самого файлу.','Спочатку SUGGESTED, після alias MATCHED на sibling; stock і journal незмінні.'),
 ('API-009','AC-07','Невідомий шаблон повертає нерозпізнані рядки','unknownTemplateReturnsUnrecognizedRows','Справжній XLSX без заголовків таблиці.','200; lines порожній; 2 unrecognizedRows; стан незмінний.'),
 ('API-010','AC-08','Ідемпотентне конкурентне збереження ACCOUNTING mappings','concurrentAccountingMappingsStayUnique','Прогріти два HTTP-клієнти; перевірити відсутність mappings; barrier: однаковий payload двічі; GET; послідовний replay; barrier для двох різних ресурсів одного externalId; GET обох.','HTTP перекриття; обидва 200 та ID з GET; одна трійка source/externalId/resourceId; повтор зберігає повний запис та ID; сумісні mapping зберігаються окремо; контроль незмінний.'),
 ('UI-001','AC-05','Реальне завантаження та скасування імпорту','uploadPreviewAndCancel','ADMIN: own workspace; XLSX через input file; перегляд і cancel.','Реквізити/рядок/числа відображено; після cancel форма та ERP незмінні.'),
 ('UI-002','AC-05','Невідомий рядок, кількість і перенесення в форму','resolveRowsAndApplyToForm','Завантажити partial XLSX; обрати own source; видалити unknown; quantity=0, потім 1234.5; apply без remember.','Apply блокується на unknown/0; форма містить ресурс, кількість, суму й номер; ERP до submit незмінна.'),
 ('UI-003','AC-07','Неправильний формат і розмір не викликають парсинг','invalidUploadDoesNotCallParser','Спробувати PDF та XLSX >25MiB через реальний input.','Повідомлення формату/розміру; діалог не відкрито; запитів invoice-parse немає; дані незмінні.'),
 ('UI-004','AC-06','Ручне зіставлення та отримання з файлом зберігаються','rememberedMappingAndReceiptPersist','Upload XLSX; manual candidate; remember; apply; replay parse; UI submit receive; GET journal/stock.','Повторний parse MATCHED; отримання з номером/датою/кількістю та файлом; stock +1234.5; контроль 0; cleanup видаляє отримання/mappings.'),
 ('UI-005','AC-07','UI показує невідомий шаблон без apply','unknownTemplateHasNoApplicableRows','Upload XLSX без заголовків; переглянути unrecognized; cancel.','Два unrecognized; рядків немає; apply disabled; ERP незмінна.'),
]

def configure():
 core.FEATURE_ID=FEATURE
 core.FEATURE_PARENT_ID='REQ-EDIT_REL'
 core.FEATURE_TITLE='Парсинг Excel накладних по шаблону'
 core.FEATURE_DESCRIPTION='CPMA-1151. Контракт відновлено з Forgejo develop за прямою вказівкою користувача 2026-11-24.'
 core.FEATURE_MODULE='REL'; core.FEATURE_PRIORITY='HIGH'
 core.DOCUMENTATION_PATH=ROOT/'docs/REQ-REL-INVOICE-IMPORT.md'
 text=core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 import re
 core.ACCEPTANCE_CRITERIA=[(a,t) for a,t in re.findall(r'^- \*\*(AC-\d+)\.\*\* (.+)$',text,re.M)]
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI'); tid='TC-REL-IP-'+suffix
  source=('src/test/java/com/erp/tests/ui/InvoiceImportUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/invoice/InvoiceImportApiTest.java')
  core.CASES.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,
   description=source+'#'+method,expectedResult=expected,preconditions='ERP dev; ізольовані parent/recipient/control; власні ресурси. ADMIN для arrange; власний owner для RBAC.',
   testData='Справжні POI XLSX/XLS; UUID marker; cleanup архівує лише власні сутності та перевіряє GET.',
   priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',tags='relocation,invoice,excel,automated,dev',
   apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else [],
   steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def sync(env):
 configure(); c=shared.client(env)
 report=core.sync(c)
 feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 cases=[c.request('GET','/api/ai/projects/1/test-cases/'+case['testId']) for case in core.CASES]
 assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==dict(core.ACCEPTANCE_CRITERIA)
 for expected,actual in zip(core.CASES,cases):
  for field in ('title','description','expectedResult','apiAutomationIds','uiAutomationIds'): assert expected[field]==actual.get(field),(field,expected['testId'])
 AUDIT.mkdir(parents=True,exist_ok=True)
 (AUDIT/f'tcm-{env}-records.json').write_text(json.dumps(dict(endpoint=c.base_url,report=report,feature=feature,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2),encoding='utf-8')
 print(json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],cases=len(cases),readbackVerified=True)))

if __name__=='__main__':
 parser=argparse.ArgumentParser(description=__doc__)
 parser.add_argument('--environment',choices=['production','stage'],required=True)
 parser.add_argument('--import-results',type=Path)
 args=parser.parse_args()
 if args.import_results:
  shared.AUDIT=AUDIT
  shared.import_results(args.environment,args.import_results,FEATURE)
 else: sync(args.environment)

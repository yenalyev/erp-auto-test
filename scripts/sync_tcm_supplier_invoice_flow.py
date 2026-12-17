"""Sync the agreed supplier invoice contract and actual execution to the explicit TCM endpoints."""
import argparse,json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport
ROOT=Path(__file__).resolve().parents[1]
AUDIT=ROOT/'docs/audits/2026-12-08/supplier-invoice-flow'
FEATURE='REQ-SUPPLIER-INVOICE-FLOW'
SPECS=[
 ('API-001','AC-01','Ресурси й накладна зберігаються разом','goodsAndInvoiceAreSavedTogether','Receive multipart supplierInvoice + invoiceLineIndex; повторні GET invoice/documents/stock.','CLOSED; matched=4; COVERED; оригінальна назва; sibling=0.'),
 ('API-002','AC-02','Внесення з надходження одразу закриває обидва записи','invoiceFromReceiptClosesBothImmediately','Прийняти 4 без документа; створити накладну sourceRelocationId; GET обох.','CLOSED та COVERED; sourceReceipt правильний.'),
 ('API-003','AC-03','Чернетка й приймання за накладною в різні дні','draftIsReadBackAndCoversReceiptsOnDifferentDays','DRAFT 8 → enter → receive 3 вчора → receive 5 сьогодні; GET після кожного.','Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED.'),
 ('API-004','AC-02','Дубль з надходження незалежно від дати','duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice','Документ три дні тому; duplicate без date; create sourceRelocationId з тим самим номером сьогодні.','Дубль знайдений; 400/409; попередня накладна незмінна, кількість не покрита.'),
 ('API-005','AC-04','Невідомий рядок, ідентифікація та звільнення зв’язку','unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability','UNKNOWN → identify → match 2/4 → unlink; GET накладної, надходження й кандидатів.','Оригінальна назва; NEEDS_IDENTIFICATION; 2/4; після unlink covered=0 available=4.'),
 ('API-006','AC-06','Надходження закривається раніше накладної','receiptAndInvoiceCloseIndependently','Receive 3; invoice 5 from receipt; explicit close; GET.','Receipt COVERED; invoice ENTERED matched=3; close відхилений без зміни стану.'),
 ('API-007','AC-07','Видалення після перевідкриття звільняє лише свій рядок','reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory','Receive 5; match rows 2+3; close; reopen з причиною; UI-shaped positions лишає рядок 3, видаляє 2, додає UNKNOWN.','Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005).'),
 ('API-008','AC-08','Anonymous і користувач без документарних прав','anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt','ADMIN arrange; anonymous GET; створений location owner на власній локації пробує cancel; GET.','Anonymous 401/403; owner 403/404; накладна й покриття незмінні.'),
 ('API-009','AC-02','Конкурентне й сумісне покриття спільного надходження','concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity','Два прогріті клієнти; barrier; 4+4 на 5; unlink; barrier 2+3 на 5; GET.','Рівно один конфліктний успіх; сумісні успішні; covered 4/5; stock=5; HTTP overlap>0.'),
 ('UI-001','AC-03','Чернетка створюється та відкривається з реєстру','draftCreatedThroughUiReopensFromRegistry','Реальна форма: supplier/service/UNKNOWN → save draft; реєстр → Відкрити накладну.','DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис.'),
 ('UI-002','AC-01','Excel preview і підтвердження приймання з накладною','excelPreviewAndReceiveSaveInvoiceTogether','Реальне завантаження XLSX → preview → source → apply → service → submit; GET.','Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED.'),
 ('UI-003','AC-07','Додавання й видалення рядка на перевідкритій картці','reopenedCardSupportsAddingAndRemovingPositions','Картка → reopen з причиною → Додати позицію → save → Редагувати позиції → видалити покритий рядок → save.','Обидві кнопки доступні; попередження про звільнення; matched/covered=0 після GET.'),
]
SPECS.extend([
 ('API-010','AC-01','Обладнання з serial і бухгалтерською назвою приймається разом','equipmentSerialAndAccountingNamePersistWithInvoice','Equipment receipts multipart з invoiceLineIndex і serial; GET invoice/documents.','CLOSED; одна конкретна equipment ID у match та units; оригінальна назва.'),
 ('API-011','AC-05','Комплект зберігає версію шаблону та приймає пізню складову','kitUsesReceivedTemplateVersionAndClosesAfterLatePart','Шаблон v1 з двома складовими; прийняти одну; створити v2 із третьою; прийняти пізню складову v1 до того самого kit.','Спочатку KIT_INCOMPLETE/ENTERED; після складової CLOSED; templateVersion=v1; PART_RECEIVED в історії.'),
 ('API-012','AC-05','Комплект без шаблону дотримується погодженого складу','kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart','Прийняти комплект без шаблону з погодженими двома частинами, одна пізніше; прийняти її в той самий kit.','Приймання дозволене; до повноти ENTERED; пізня складова закриває накладну.'),
 ('API-013','AC-02','Конкурентне внесення одного номера не створює дубль','concurrentDuplicateCreationHasOnePersistedInvoice','Два прогріті клієнти; однаковий snapshot; barrier create sourceRelocationId; GET registry/invoice/receipt.','HTTP overlap>0; один 2xx, інший 400/409; рівно одна накладна; matched=covered=2.'),
 ('UI-004','AC-01','Excel обладнання переносить serial і назви та зберігає накладну','equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation','Реальний equipment XLSX upload; preview форми; дві serial/назви; service; submit; GET.','Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED.'),
 ('UI-005','AC-03','Приймання з картки підставляє тільки залишок','receivingFromInvoicePrefillsOnlyOutstandingQuantity','Invoice 8, прийнято 3; картка → Прийняти ресурси за накладною; submit 5; GET.','Номер підставлено; постачальник підставлено; кількість 5; та сама накладна CLOSED.'),
])
SPECS.extend([
 ('UI-006','AC-02','Контроль блокує дубль будь-якої дати з поверненням із preview','controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview','Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → переглянути → назад; popup надходження.','Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну.'),
 ('UI-007','AC-08','Реєстр показує чотири статуси, причину уваги й дію кожного рядка','registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow','Створити власні DRAFT/ENTERED UNKNOWN/CLOSED/CANCELLED; реєстр; фільтр маркером.','Чотири правильні українські статуси; кожен рядок має Відкрити накладну; UNKNOWN має Потрібна ідентифікація.'),
])
SPECS.append(('API-014','AC-02','Serial обирає конкретну раніше прийняту одиницю','serialSelectsOnlyTheRequestedPreviouslyReceivedUnit','Прийняти дві одиниці однієї моделі; suggestions за serial B; внести накладну з цього надходження; GET.','SERIAL кандидат B; invoice CLOSED; match лише B; A covered=0, B covered=1.'))
SPECS.append(('UI-008','AC-05','Склад комплекту й пізня складова в попапах із поверненням','kitCompositionPopupReturnsAndLatePartClosesInvoice','Прийняти комплект за v1 з однією відкладеною складовою; картка → надходження → попап складу → пізня складова → cancel → повторити й submit.','Видно обидві складові; cancel зберігає поточний попап; UI submit додає складову в той самий kit; invoice CLOSED.'))
SPECS.append(('API-015','AC-02','Неоднозначні одиниці однієї моделі вимагають підтвердження','ambiguousEquipmentRequiresUserConfirmationBeforeMatching','Прийняти дві одиниці однієї моделі; накладна з надходження на одну без serial/inventory; GET; користувач обирає другу.','До підтвердження matched=0 і ENTERED; після ручного вибору зіставлено тільки вибрану одиницю.'))
def configure():
 core.FEATURE_ID=FEATURE;core.FEATURE_PARENT_ID=None;core.FEATURE_TITLE='Improvement — документообіг накладних'
 core.FEATURE_DESCRIPTION='Погоджений контракт 2026-12-08: будь-який порядок документа й товару, часткове покриття, комплекти, окреме закриття та виправлення.'
 core.FEATURE_MODULE='WMS';core.FEATURE_PRIORITY='HIGH';core.DOCUMENTATION_PATH=ROOT/'docs/REQ-SUPPLIER-INVOICE-FLOW.md'
 doc=core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 core.ACCEPTANCE_CRITERIA=[(line.split('**')[1].split('.')[0],line.split('**',2)[2].strip()) for line in doc.splitlines() if line.startswith('- **AC-')]
 core.CASES=[]
 for suffix,ac,title,method,action,expected in SPECS:
  ui=suffix.startswith('UI');tid='TC-SIF-'+suffix
  source=('src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java')
  core.CASES.append(dict(testId=tid,featureId=FEATURE,acKey=ac,title=title,description=source+'#'+method,
   preconditions='ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.',
   expectedResult=expected,steps=[dict(stepOrder=1,actionText=action,expectedText=expected)],priority='HIGH',severity='MAJOR',
   status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',tags='supplier-invoice,document-flow,dev,automated',
   apiAutomationIds=[] if ui else [tid],uiAutomationIds=[tid] if ui else []))
def sync(env):
 configure();c=transport.client(env);r=core.sync(c)
 f=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
 assert f['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
 assert {x['acId']:x['text'] for x in f['acceptanceCriteria']}==dict(core.ACCEPTANCE_CRITERIA)
 cases=[]
 for expected in core.CASES:
  saved=c.request('GET','/api/ai/projects/1/test-cases/'+expected['testId'])
  for field in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']: assert saved.get(field)==expected[field]
  cases.append(saved)
 path=AUDIT/f'tcm-{env}-definitions.md'
 path.write_text('# TCM definitions readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,feature=f,cases=cases,verification=r,verified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
 print(json.dumps(dict(endpoint=c.base_url,featureDbId=f['id'],cases=len(cases),verified=True)))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--import-results',type=Path);a=p.parse_args()
 if a.import_results: transport.AUDIT=AUDIT;transport.import_results(a.environment,a.import_results,FEATURE)
 else: sync(a.environment)

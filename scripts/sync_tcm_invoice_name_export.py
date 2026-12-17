"""Idempotent agreed invoice-name export contract sync on explicit project TCM endpoints."""
import argparse
import json
from pathlib import Path
import sync_tcm_relocation_batch_accounting as core
import sync_tcm_product_weight as transport

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-07/invoice-name-export'
FEATURE = 'REQ-INVNAME-EXPORT'
SPECS = [
 ('API-001','AC-01','Обидва API експорту переміщень зберігають назви отримань та порожні значення','resourceExportsKeepReceiptNamesAndBlankValues',
  'Створити три отримання одного ресурсу з назвами А, Б і без назви. GET партій; GET обох XLSX endpoints з include_batches=false і true.',
  'Рівно одна колонка Назва в накладній; точні А/Б/порожньо за ID; кількості 1/2/3.'),
 ('API-002','AC-03','Експорт майна зберігає назву за інвентарним номером','equipmentExportKeepsNamesPerInventoryNumber',
  'Отримати три одиниці з різними/порожньою accResourceId; GET equipment XLSX власної локації.',
  'Колонка Назва в накладній; кожен інвентарний номер має свою назву або порожню клітинку.'),
 ('API-003','AC-04','Фільтр локації та anonymous не розкривають назви накладних','scopedAndAnonymousExportsDoNotLeakInvoiceNames',
  'Експортувати переміщення й майно контрольної локації; anonymous перевірити для журналу, глобального експорту переміщень і майна; GET вихідних даних.',
  'Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні.'),
 ('UI-001','AC-01','Видати/Отримати завантажує назви отримань у XLSX','receivedJournalDownloadsInvoiceNames',
  'Власна локація; Видати/Отримати → Отримано → сьогодні → Експорт в Excel; повторити через меню По партійно.',
  'Обидва завантажені XLSX мають правильні назви А/Б/порожньо за ID та кількості; повторний GET без змін.'),
 ('UI-002','AC-01','Експорт даних завантажує назви у звичайному і попартійному XLSX','globalExportDownloadsInvoiceNames',
  'Експорт даних → Переміщення → сьогодні → завантажити; увімкнути партії і повторити.',
  'У кожному файлі назва відповідає своєму отриманню/партії; відсутня назва порожня.'),
 ('UI-003','AC-03','Експорт списку майна включає назву в накладній','equipmentListDownloadsInvoiceNames',
  'Відкрити список майна власної локації та натиснути Експорт в Excel.',
  'Завантажений XLSX має рівно одну колонку Назва в накладній і точні значення за інвентарним номером.'),
 ('UI-004','AC-02','Перейменоване поле отримання зберігає введену назву','renamedReceiptFieldSavesEnteredInvoiceName',
  'Відкрити Нове майно; перевірити підпис; ввести Unicode назву, зберегти через UI; GET отримання, reload, експорт.',
  'Підпис Назва в накладній; старого підпису немає; збережена назва точно збігається в XLSX, контрольні одиниці незмінні.'),
]

def configure():
    core.FEATURE_ID = FEATURE
    core.FEATURE_PARENT_ID = None
    core.FEATURE_TITLE = 'Експорт назв з накладних в Excel'
    core.FEATURE_DESCRIPTION = 'CPMA-1271, контракт повторно наданий 2026-12-12: назва у переміщеннях з обох сторінок, новий підпис поля отримання майна та назва в експорті майна.'
    core.FEATURE_MODULE = 'EXPORT'
    core.FEATURE_PRIORITY = 'HIGH'
    core.DOCUMENTATION_PATH = ROOT / 'docs/REQ-INVNAME-EXPORT.md'
    core.ACCEPTANCE_CRITERIA = [
        ('AC-01','XLSX переміщень з Видати/Отримати і Експорт даних містить Назва в накладній: значення, внесене при отриманні ресурсу; без назви клітинка порожня. Назви відповідають отриманню/партії у звичайному й попартійному режимах; кількості збережені.'),
        ('AC-02','У формі отримання обладнання/майна Бухгалтерська назва перейменовано на Назва в накладній. Введене значення зберігається після submit та повторного читання/reload.'),
        ('AC-03','XLSX експорту обладнання/майна містить Назва в накладній: значення з отримання саме цієї одиниці; без назви порожньо; інвентарні номери не змішуються.'),
        ('AC-04','Експорт зберігає фільтр локації і заборону anonymous; читання не змінює дані отримань, назви і кількості.'),
    ]
    core.CASES=[]
    for suffix,ac,title,method,action,expected in SPECS:
        ui=suffix.startswith('UI'); test_id='TC-INVNAME-EXP-'+suffix
        source=('src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java' if ui else 'src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java')
        core.CASES.append(dict(testId=test_id,featureId=FEATURE,acKey=ac,title=title,
            description=source+'#'+method,expectedResult=expected,
            preconditions='ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.',
            testData='Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.',
            priority='HIGH',severity='MAJOR',status='ACTIVE',testType='UI' if ui else 'FUNCTIONAL',
            tags='export,invoice-name,xlsx,automated,dev',apiAutomationIds=[] if ui else [test_id],uiAutomationIds=[test_id] if ui else [],
            steps=[dict(stepOrder=1,actionText=action,expectedText=expected)]))

def sync(environment):
    configure(); c=transport.client(environment); result=core.sync(c)
    feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    cases=[c.request('GET','/api/ai/projects/1/test-cases/'+s['testId']) for s in core.CASES]
    assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    assert {a['acId']:a['text'] for a in feature['acceptanceCriteria']}==dict(core.ACCEPTANCE_CRITERIA)
    for expected,actual in zip(core.CASES,cases):
        for field in ['title','description','expectedResult','apiAutomationIds','uiAutomationIds']:
            assert actual.get(field)==expected[field],(expected['testId'],field)
    # Current explicit request supersedes only the earlier exclusion of export names.
    legacy=c.get_optional('/api/ai/projects/1/features/REQ-EDIT_REL-008')
    if legacy:
        old=next((a for a in legacy['acceptanceCriteria'] if a['acId']=='AC-05'),None)
        if old and 'експорті' in old['text']:
            text=old['text'].replace('в журналі, залишках, експорті чи накладній','в журналі, залишках чи накладній')
            text+=' Виняток за вимогою 2026-12-07: назва в накладній експортується у XLSX переміщень за REQ-INVNAME-EXPORT/AC-01.'
            c.request('PUT',f"/api/ai/projects/1/acceptance-criteria/{old['id']}",dict(text=text))
            saved=c.request('GET','/api/ai/projects/1/features/REQ-EDIT_REL-008')
            assert next(a for a in saved['acceptanceCriteria'] if a['acId']=='AC-05')['text']==text
        old_case=c.get_optional('/api/ai/projects/1/test-cases/TC-REL-ACC-019')
        if old_case:
            expected='Наявні кількості не дублюються і не спотворюються. Суми не додаються до downstream-представлень. Нову колонку Назва в накладній у XLSX переміщень перевіряють TC-INVNAME-EXP-API-001, UI-001 та UI-002 за контрактом 2026-12-07.'
            steps=[dict(stepOrder=s['stepOrder'],actionText=s['actionText'],expectedText=expected) for s in old_case['steps']]
            c.request('PUT','/api/ai/projects/1/test-cases/TC-REL-ACC-019',dict(title=old_case['title'],expectedResult=expected,steps=steps))
            assert c.request('GET','/api/ai/projects/1/test-cases/TC-REL-ACC-019')['expectedResult']==expected
    AUDIT.mkdir(parents=True,exist_ok=True)
    (AUDIT/f'tcm-{environment}-records.md').write_text('# TCM readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,result=result,feature=feature,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],cases=len(cases),readbackVerified=True)))

def verify_results(environment, payloads):
    configure(); c=transport.client(environment); expected={}
    for path in payloads:
        for r in json.loads(path.read_text(encoding='utf-8'))['results']: expected[r['testCaseId']]=r['status']
    assert set(expected)=={s['testId'] for s in core.CASES}
    feature=c.request('GET','/api/ai/projects/1/features/'+FEATURE)
    assert feature['documentation']==core.DOCUMENTATION_PATH.read_text(encoding='utf-8')
    cases=[c.request('GET','/api/ai/projects/1/test-cases/'+s['testId']) for s in core.CASES]
    assert {s['testId']:s['executionStatus'] for s in cases}==expected
    for spec,saved in zip(core.CASES,cases):
        assert saved['featureId']==FEATURE and saved['acId']==spec['acKey']
        assert saved['apiAutomationIds']==spec['apiAutomationIds'] and saved['uiAutomationIds']==spec['uiAutomationIds']
    (AUDIT/f'tcm-{environment}-final-readback.md').write_text('# Final TCM readback\n\n```json\n'+json.dumps(dict(endpoint=c.base_url,featureId=feature['id'],expected=expected,cases=cases,readbackVerified=True),ensure_ascii=False,indent=2)+'\n```\n',encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url,statusCounts={s:list(expected.values()).count(s) for s in ['PASS','FAIL','SKIPPED']},readbackVerified=True)))

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('--environment',choices=['production','stage'],required=True);p.add_argument('--import-results',type=Path);p.add_argument('--verify-results',type=Path,nargs='+');p.add_argument('--audit-dir',type=Path);args=p.parse_args()
    if args.audit_dir: AUDIT=args.audit_dir
    AUDIT.mkdir(parents=True,exist_ok=True)
    if args.import_results:
        transport.AUDIT=AUDIT;transport.import_results(args.environment,args.import_results,FEATURE)
    elif args.verify_results: verify_results(args.environment,args.verify_results)
    else: sync(args.environment)

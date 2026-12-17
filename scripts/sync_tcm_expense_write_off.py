"""Verified, idempotent expense write-off requirements/cases and actual run publication."""
from pathlib import Path
import argparse
import json
import tomllib
import urllib.parse
from sync_tcm_relocation_batch_accounting import TcmClient

ROOT = Path(__file__).resolve().parents[1]
FEATURE = 'REQ-WMS-EXPENSE'
AUDIT = ROOT / 'docs/audits/2026-12-07/expense-write-off-01'
CASES = [
 ('API-001','AC-03','lifecycleRoundTrip','Збереження, точні залишки, редагування та видалення'),
 ('API-002','AC-02','invalidRequestsAreAtomic','Обов’язкові поля, кількості та атомарність відмови'),
 ('API-003','AC-05','fifoRestoresOriginalBatches','FIFO та відновлення вихідних партій'),
 ('API-004','AC-07','combinedFiltersAndExport','Поєднані фільтри, підсумки, пагінація та вміст Excel'),
 ('API-005','AC-09','locationAndPermissionIsolation','Ізоляція локацій і заборона без права'),
 ('API-006','AC-10','concurrentConflictingAndCompatibleCreates','Конкурентні сумісні та конфліктні списання'),
 ('API-007','AC-10','concurrentEditsAndDeletes','Конкурентне редагування і видалення одного списання'),
 ('UI-001','AC-01','navigationFeatureAndColumns','Сайдбар, доступність вкладки, кнопки та колонки'),
 ('UI-002','AC-06','formValidationAndTimeControls','Люди, години, пресети, матеріали та валідація форми'),
 ('UI-003','AC-08','createEditDeleteAndAttachment','Створення, перегляд, редагування, видалення й вкладення'),
 ('UI-004','AC-07','descriptionFiltersAndExcel','UI-фільтри, підсумки, Excel та пошук опису МШП'),
 ('UI-005','AC-05','explicitBatchSelection','Попартійний вибір у формі й точне списання'),
 ('UI-006','AC-09','deniedUserCannotOpenExpense','Заборона сайдбара і прямого UI-маршруту без права'),
 ('UI-007','AC-11','fullDescriptionTooltip','Повний довгий багаторядковий опис у tooltip'),
 ('UI-008','AC-11','shortDescriptionTooltipAndRowIsolation','Короткий опис і незалежні tooltip сусідніх записів'),
 ('UI-009','AC-11','editedDescriptionTooltip','Актуальний tooltip після UI-редагування опису'),
]
ACTIONS = {
 'UI-007':['Створити власне списання з довгим українським описом, переносами рядків і спеціальними символами; зберегти GET і партії.', 'Відкрити журнал у власній локації, перевірити скорочення комірки; навести курсор на опис.', 'Звірити повний tooltip із точним збереженим текстом, відвести курсор і перевірити закриття; повторити GET та звірити незмінність запису, партій і контрольного складу.'],
 'UI-008':['Створити два власні списання з різними короткими описами.', 'Навести курсор послідовно на перший, другий і знову перший опис; після кожного відвести курсор.', 'Кожен tooltip містить точний опис лише свого запису; обидва записи та контрольний склад не змінені.'],
 'UI-009':['Створити власне списання; відкрити журнал і звірити початковий опис.', 'Через UI відредагувати тільки опис на багаторядковий текст зі спеціальними символами; зберегти та повторити GET.', 'Повторно відкрити журнал і навести на опис: tooltip містить актуальний збережений текст; кількість матеріалів і контрольний склад незмінні.'],
 'API-001':['Створити multipart списання 2,5 raw + 1,25 second: 3 людей × 0,5 години; повторити GET.', 'Змінити списання на весь початковий залишок raw=10; спробувати невалідне збільшення до 10,5.', 'Видалити запис і перевірити відновлення залишків A та незмінність контрольної B.'],
 'API-002':['Зберегти ID журналу, залишки й партії власних ресурсів.', 'Надіслати клієнтський multipart без кожного обов’язкового поля, з порожнім описом, нульовими людьми, нульовими/від’ємними годинами й кількостями, порожніми рядками та перевищенням одного з двох матеріалів.', 'Для кожного запиту перевірити контрольовану помилку з errors та незмінність ID, залишків і партій.'],
 'API-003':['Підготувати дві FIFO партії raw: 6 за позавчора і 4 за вчора; зберегти snapshot.', 'Списати 7 без batchUuid; повторним GET перевірити 6 зі старішої і 1 з новішої партії.', 'Видалити списання; звірити обидві партії зі snapshot і контрольну локацію.'],
 'API-004':['Створити два власні записи з різними описами.', 'Поєднати description, resourceName, categoryIds і межі поточного дня; звірити точні ID та підсумки.', 'Пройти дві сторінки size=1 без втрат/дублів; завантажити Excel і прочитати клітинки.', 'Задати відсутній опис; перевірити порожній список і нульові підсумки.'],
 'API-005':['Створити списання в A; повторити GET, PUT та DELETE з storageId=B.', 'Створити нового актора без прав списань, надати лише location/inventory/resource.read на A.', 'Актором перевірити 403 на читання й створення; звірити незмінність списання й залишків.'],
 'API-006':['Прогріти авторизацію; підготувати два payload зі спільного snapshot залишку raw=10.', 'Через barrier одночасно надіслати 2+2; повторити окремий цикл 7+7 після відновлення baseline.', 'Перевірити клієнтське перекриття, 2 сумісні успіхи або 1 успіх і контрольовану відмову, унікальні ID, GET кожного прийнятого запису, точні залишки й контроль B.'],
 'API-007':['Створити списання raw=1 і два PUT payload зі спільного початкового snapshot: raw=2/edit-one та raw=7/edit-two.', 'Через barrier одночасно виконати PUT; GET має містити один цілісний payload, а залишок дорівнювати 10 мінус його кількість.', 'Двома конкурентними DELETE видалити той самий ID; повторний GET=404 і відновлення рівно до 10.'],
 'UI-001':['Вибрати A через реальний workspace; відкрити «Списання» через сайдбар.', 'Звірити дві вкладки, кнопки створення/експорту та всі сім колонок.', 'Вибрати B без EXPENSE_WRITE_OFF; після автоматичного переходу повторно відкрити групу Списання: вкладка витрат прихована, сторінка МШП доступна. Смуга з однією вкладкою приховується чинним PageTabs.'],
 'UI-002':['Відкрити «Нове списання»; перевірити поточну дату, локацію і disabled submit.', 'Обрати raw; перевірити людей −/+, усі пресети 4/6/8/12, поле 0,5 і добуток.', 'Перевірити порожній опис, 0/-1/перевищення матеріалу і невалідні години; перевищення видиме та блокує submit.', 'Виправити на повний залишок; додати/видалити рядок; скасувати без зміни складу.'],
 'UI-003':['Через UI створити 2 raw, 2 людей × 0,5 години з PNG-вкладенням.', 'Переглянути запис і повторно GET дані; звірити склад і байти файла.', 'З журналу натиснути спільну скрепку одного файла; перевірити назву та точні завантажені байти; відредагувати кількість до 10 й опис через UI.', 'Видалити з журналу, підтвердити 404 та відновлення baseline.'],
 'UI-004':['Підготувати два власні записи з різними описами.', 'У реальному журналі ввести опис і назву ресурсу; перевірити рядки й підсумки.', 'Натиснути Excel, прочитати браузерне завантаження; звірити точні клітинки й виключення іншого опису.', 'Скинути фільтри; перейти на МШП і перевірити наявність пошуку за описом.'],
 'UI-005':['На власній A увімкнути попартійний режим raw; зберегти snapshot партій.', 'Через форму обрати raw; до вибору партії submit неактивна.', 'Обрати новішу партію в native select та списати 2; GET має зберегти саме її UUID.', 'Звірити дельту лише обраної партії, видалити запис, вимкнути режим і звірити відновлення.'],
 'UI-006':['Створити нового актора без прав списань із location/inventory/resource.read лише на A.', 'Увійти його сесією; підтвердити автоматично вибрану єдину A на залишках і перевірити відсутність сайдбара «Списання».', 'Перейти за прямим /expense-write-offs: 403, форми створення немає, склад незмінний.', 'Деактивувати власного актора та підтвердити повторним GET.'],
}

def client(label):
    config = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
    key, base = ('tcm-ai-prod','http://tcm.local') if label == 'prod' else ('tcm-ai','http://localhost:18100')
    return TcmClient(base, config['mcp_servers'][key]['env']['TCM_AI_TOKEN'])

def sync(label):
    c = client(label); prefix = '/api/ai/projects/1'
    doc = (ROOT/'docs/REQ-WMS-EXPENSE.md').read_text(encoding='utf-8')
    path = f'{prefix}/features/{FEATURE}'
    before = c.get_optional(path)
    snapshot=AUDIT/f'{label}-feature-before.json'
    if not snapshot.exists():snapshot.write_text(json.dumps(before,ensure_ascii=False,indent=2),encoding='utf-8')
    body = dict(featureId=FEATURE,module='WMS',title='Списання витрат',priority='HIGH',
                description='Людей × годин; одна дата; FIFO/попартійне списання, вкладення, журнал та Excel.',documentation=doc)
    c.request('PUT' if before else 'POST',path if before else prefix+'/features',body)
    feature = c.request('GET',path)
    acs = {x['acId']:x for x in feature['acceptanceCriteria']}
    import re
    for key, text in re.findall(r'- (AC-\d+): (.*?)(?=\n- AC-|\n\n##)',doc,re.S):
        body = dict(featureId=FEATURE,acKey=key,text=' '.join(text.split()))
        current = acs.get(key)
        c.request('PUT' if current else 'POST',f"{prefix}/acceptance-criteria/{current['id']}" if current else prefix+'/acceptance-criteria',body)
    feature = c.request('GET',path); acs = {x['acId']:x for x in feature['acceptanceCriteria']}
    verified = []
    for suffix,ac,method,title in CASES:
        test_id = 'TC-EXP-'+suffix
        cls = 'ExpenseWriteOffUiTest' if suffix.startswith('UI') else 'ExpenseWriteOffApiTest'
        code = ROOT/('src/test/java/com/erp/tests/ui/' if suffix.startswith('UI') else 'src/test/java/com/erp/tests/functional/storage/')/(cls+'.java')
        exists = code.exists() and f'void {method}(' in code.read_text(encoding='utf-8')
        cp = f'{prefix}/test-cases/{test_id}'; current = c.get_optional(cp)
        body = dict(testId=test_id,title=title,featureId=FEATURE,acceptanceCriterionId=acs[ac]['id'],
                    description=f'{cls}#{method}; suite expense-write-off. docs/REQ-WMS-EXPENSE.md.' + (' Пошук за описом на МШП окремо підтверджений користувачем як вимога 07.12.2026; поточний FAIL зберігається до реалізації.' if suffix=='UI-004' else ''),
                    preconditions='ERP dev. Власні локації A/B, постачальник і ресурси; ADMIN для підготовки. Cleanup лише власних ID.',
                    expectedResult=acs[ac]['text'],status='ACTIVE' if exists else 'DRAFT',priority='HIGH',severity='MAJOR',
                    testType='UI' if suffix.startswith('UI') else 'FUNCTIONAL',tags='expense-write-off,dev',
                    apiAutomationIds=[test_id] if exists and suffix.startswith('API') else [],
                    uiAutomationIds=[test_id] if exists and suffix.startswith('UI') else [],
                    steps=[dict(stepOrder=i,actionText=action,expectedText=acs[ac]['text'] if i==len(ACTIONS[suffix]) else 'Крок виконано; власні ID відстежуються для cleanup.') for i,action in enumerate(ACTIONS[suffix],1)])
        c.request('PUT' if current else 'POST',cp if current else prefix+'/test-cases',body)
        saved = c.request('GET',cp)
        for key in ['title','description','expectedResult','status','apiAutomationIds','uiAutomationIds']:
            assert saved.get(key)==body[key],(label,test_id,key)
        assert saved['featureId']==FEATURE and saved['acId']==ac
        verified.append(dict(testId=test_id,id=saved['id'],status=saved['status']))
    saved=c.request('GET',path); assert saved['documentation']==doc
    out=dict(baseUrl=c.base_url,featureDbId=saved['id'],criteria=len(saved['acceptanceCriteria']),cases=verified,verified=True)
    (AUDIT/f'{label}-sync.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
    print(json.dumps(out,ensure_ascii=True))

def publish_run(label,result_path):
    c=client(label);prefix='/api/ai/projects/1';data=json.loads(result_path.read_text(encoding='utf-8'))
    assert data['results']
    f=c.request('GET',f'{prefix}/features/{FEATURE}')
    body=dict(data['tcmImport'],featureId=f['id'])
    # Configuration failures are kept as blocking evidence, never converted into product FAIL/PASS.
    for r in body['results']:
        if r['status']=='SKIPPED' and data['configurationFailures']:
            r['status']='BLOCKED';r['errorMessage']='Setup blocked: '+str(data['configurationFailures'])
    imported=c.request('POST',prefix+'/test-runs/import',body)
    saved=c.request('GET',f"{prefix}/test-runs/{imported['runId']}")
    (AUDIT/f'{label}-{data["run"]}-run.json').write_text(json.dumps(dict(imported=imported,run=saved),ensure_ascii=False,indent=2),encoding='utf-8')
    assert saved.get('environment')=='dev'
    actual={x['automationTestId']:x for x in saved['items'] if x.get('automationTestId') in {r['testCaseId'] for r in body['results']}}
    assert set(actual)=={r['testCaseId'] for r in body['results']}
    for row in body['results']:assert actual[row['testCaseId']]['status']==row['status']
    print(json.dumps(dict(label=label,runId=imported['runId'],verifiedEnvironment=saved['environment'])))

if __name__ == '__main__':
    p=argparse.ArgumentParser();p.add_argument('--label',choices=['prod','stage'],required=True);p.add_argument('--results',type=Path);a=p.parse_args()
    AUDIT.mkdir(parents=True,exist_ok=True)
    if a.results:publish_run(a.label,a.results)
    else:sync(a.label)

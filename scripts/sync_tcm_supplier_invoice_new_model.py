"""Sync only AC-11 and its cases, preserving other supplier invoice requirements."""
import argparse
import json
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import sync_tcm_product_weight as transport
import sync_tcm_supplier_invoice_manual_sum as results

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-15/invoice-new-equipment-20261215-r1'
FEATURE = 'REQ-SUPPLIER-INVOICE-FLOW'
SPECS = [
 ('API-024', 'Нова модель зберігається, наявна назва повторно використовується', 'newModelPersistsAndExistingNameIsReused',
  'Multipart draft із equipmentModelName і контрольним рядком; GET моделі й накладної; entered накладна з назвою в іншому регістрі та пробілами.',
  'Одна ACTIVE модель; обидві накладні посилаються на її ID; назва документа, serial та контрольний рядок збережені; запаси незмінні.'),
 ('API-025', 'Невалідні рядки не залишають моделей чи накладних', 'invalidNewModelRequestsAreAtomic',
  'Порожня назва; архівна власна модель; нова назва разом із невалідним другим рядком; після кожного GET каталогу/реєстру/контрольної накладної.',
  'Запити відхилені 4xx; нових моделей/накладних немає; архівний запис і контрольні дані незмінні.'),
 ('API-026', 'Редагування рядка прив’язує нову модель', 'editCreatesNewModelWithoutChangingSiblings',
  'UNKNOWN із контрольним рядком → повний GET snapshot → заміна першого рядка новим equipmentModelName → PUT → GET.',
  'Збережена нова ACTIVE модель і правильний зв’язок; ті самі ID накладної/рядка, оригінальна назва й сусідній рядок незмінні. На дефекті HTTP 500 кейс має FAIL.'),
 ('API-027', 'Конкурентні накладні не дублюють і не змішують моделі', 'concurrentNewModelNamesRemainUniqueAndIsolated',
  'Прогріти два API клієнти; barrier create двох різних накладних із однією новою назвою; повторити з двома різними назвами; зберегти інтервали HTTP, GET усіх успіхів та моделей.',
  'Обидві незалежні накладні збережені; спільна назва має один ID, різні — різні ID; payload не змішані; позитивний overlap у кожній фазі, контроль незмінний.'),
 ('API-028', 'Нова назва не обходить права накладної', 'newModelNameCannotBypassInvoicePermissions',
  'ADMIN створює динамічні локації та контрольну накладну; anonymous і створений owner тільки recipient надсилають create з новою моделлю та update чужої накладної.',
  '401/403/404; жодної нової моделі чи накладної, контрольний snapshot і каталог/запаси незмінні.'),
 ('UI-015', 'Модель створюється у формі накладної й відкривається повторно', 'newModelCanBeCreatedAndReopenedThroughInvoiceUi',
  'Реєстр → нова накладна → Майно → пошук унікальної назви → Створити модель → badge нова; до save перевірити відсутність моделі; прикріпити PNG → Внести → реєстр → картка → редактор.',
  'Одна ACTIVE модель після save; ENTERED; та сама назва/ID, бухгалтерська назва, serial і кількість після повторного відкриття; до save моделі немає.'),
 ('UI-016', 'Скасування нової моделі не створює записів; наявний вибір працює', 'cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable',
  'Власна наявна модель; форма з другою новою назвою → Створити → Скасувати → GET; нова форма → пошук наявної → вибір → save draft → повторне відкриття.',
  'Скасована назва не збережена, накладна не створена; опція створення для точного активного збігу відсутня; DRAFT використовує наявний ID без дубля.'),
 ('UI-017', 'Редагування створює модель реальними UI діями', 'editNewModelThroughInvoiceUi',
  'Чернетка UNKNOWN із контрольним рядком → картка → редагування → Майно → Створити модель → save/reopen.',
  'Нова ACTIVE модель збережена; оригінальна документарна назва, ID рядка та контрольний рядок незмінні. На дефекті HTTP 500 кейс має FAIL.'),
 ('API-029', 'Ідентифікація UNKNOWN створює нову модель', 'identifyCreatesNewModelWithoutChangingControlInvoice',
  'Власна контрольна накладна; UNKNOWN з бухгалтерською назвою → identify EQUIPMENT з новим equipmentModelName → повторний GET.',
  'Нова ACTIVE модель з правильним зв’язком; ті самі ID накладної/рядка та бухгалтерська назва; контрольний документ і запаси незмінні.'),
 ('UI-018', 'Ідентифікація створює модель реальними UI діями', 'identifyNewModelThroughInvoiceUi',
  'UNKNOWN → картка → Визначити → Майно → пошук нової назви → Створити модель → submit/reload.',
  'Зв’язок із новою ACTIVE моделлю збережений; бухгалтерська назва та ID рядка незмінні; контрольна накладна й запаси незмінні.'),
]

def sync(environment, planned=False):
    c = transport.client(environment)
    prefix = '/api/ai/projects/1'
    before = c.request('GET', prefix + '/features/' + FEATURE)
    doc = (ROOT / 'docs/REQ-SUPPLIER-INVOICE-FLOW.md').read_text(encoding='utf-8')
    ac_text = doc.split('### AC-11. Нова модель майна з рядка накладної\n\n', 1)[1].split('\nАвтоматизація AC-11:', 1)[0].strip()
    old_ac = next((a for a in before['acceptanceCriteria'] if a['acId'] == 'AC-11'), None)
    if old_ac is None:
        ac = c.request('POST', prefix + '/acceptance-criteria', dict(featureId=FEATURE, acKey='AC-11', text=ac_text))
    elif old_ac['text'] != ac_text:
        ac = c.request('PUT', prefix + '/acceptance-criteria/' + str(old_ac['id']), dict(text=ac_text))
    else:
        ac = old_ac
    if before.get('documentation') != doc:
        c.request('PUT', prefix + '/features/' + FEATURE, dict(documentation=doc))
    cases = []
    for suffix, title, method, action, expected in SPECS:
        ui = suffix.startswith('UI')
        tid = 'TC-SIF-' + suffix
        source = ('src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java' if ui else
                  'src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java')
        cases.append(dict(testId=tid, featureId=FEATURE, acKey='AC-11', acceptanceCriterionId=ac['id'],
            title=title, description=source + '#' + method,
            preconditions='ERP dev; ADMIN arrange; власні динамічні root/supplier/recipient/service локації, ресурси й маркер; GET cleanup моделей та локацій.',
            expectedResult=expected, steps=[dict(stepOrder=1, actionText=action, expectedText=expected)],
            priority='HIGH', severity='MAJOR', status='DRAFT' if planned else 'ACTIVE',
            testType='UI' if ui else 'FUNCTIONAL', tags='supplier-invoice,new-model,dev,automated',
            apiAutomationIds=[] if planned or ui else [tid], uiAutomationIds=[tid] if ui and not planned else []))
    def read(case):
        return c.get_optional(prefix + '/test-cases/' + case['testId'])
    with ThreadPoolExecutor(max_workers=4) as pool:
        previous = list(pool.map(read, cases))
    for case, old in zip(cases, previous):
        if planned and old:
            case['status'] = old['status']
            case['apiAutomationIds'] = old['apiAutomationIds']
            case['uiAutomationIds'] = old['uiAutomationIds']
        keys = ('title', 'description', 'preconditions', 'expectedResult', 'priority', 'severity', 'status',
                'testType', 'tags', 'apiAutomationIds', 'uiAutomationIds')
        old_steps = [{k: s[k] for k in ('stepOrder', 'actionText', 'expectedText')} for s in (old or {}).get('steps', [])]
        if old is None or any(old.get(k) != case[k] for k in keys) or old_steps != case['steps']:
            c.request('PUT' if old else 'POST', prefix + '/test-cases/' + case['testId'] if old else prefix + '/test-cases', case)
    feature = c.request('GET', prefix + '/features/' + FEATURE)
    with ThreadPoolExecutor(max_workers=4) as pool:
        saved = list(pool.map(read, cases))
    assert feature['documentation'] == doc
    by_key = {a['acId']: a for a in feature['acceptanceCriteria']}
    assert by_key['AC-11']['text'] == ac_text
    assert all(by_key[a['acId']]['id'] == a['id'] and by_key[a['acId']]['text'] == a['text']
               for a in before['acceptanceCriteria'] if a['acId'] != 'AC-11')
    for expected, actual, old in zip(cases, saved, previous):
        for key in ('title', 'description', 'preconditions', 'expectedResult', 'priority', 'severity',
                    'status', 'testType', 'tags', 'apiAutomationIds', 'uiAutomationIds'):
            assert actual.get(key) == expected[key], (expected['testId'], key)
        assert actual['featureId'] == FEATURE and actual['acId'] == 'AC-11'
        assert not old or old['id'] == actual['id']
        assert [{k: s[k] for k in ('stepOrder', 'actionText', 'expectedText')} for s in actual['steps']] == expected['steps']
    stage = 'planned' if planned else 'implemented'
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'tcm-{environment}-{stage}-definitions.md').write_text('# TCM readback\n\n```json\n' +
        json.dumps(dict(endpoint=c.base_url, feature=feature, cases=saved, verified=True), ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    print(json.dumps(dict(endpoint=c.base_url, featureDbId=feature['id'], acId=by_key['AC-11']['id'], cases=len(saved), verified=True)), flush=True)

if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--environment', choices=['production', 'stage'], required=True)
    p.add_argument('--planned', action='store_true')
    p.add_argument('--import-results', type=Path)
    a = p.parse_args()
    if a.import_results:
        results.AUDIT = AUDIT
        results.import_results(a.environment, a.import_results)
    else:
        sync(a.environment, a.planned)

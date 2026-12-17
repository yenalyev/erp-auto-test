"""Maintain fly point history contract/cases and import verified actual dev executions."""
import argparse
import json
import re
import xml.etree.ElementTree as ET
from pathlib import Path
from urllib.parse import urlencode

from sync_tcm_resource_request_row import clients
from sync_tcm_location_region_archive import publish

PREFIX = '/api/ai/projects/1'
FEATURE = 'REQ-FLY-POINT-HISTORY'
ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-12-08/fly-point-operation-history-r1'
DOCUMENT = (ROOT / 'docs/REQ-FLY-POINT-HISTORY.md').read_text(encoding='utf-8')
CRITERIA = dict(re.findall(r'^- \*\*(AC-\d+)\.\*\* (.+)$', DOCUMENT, re.M))
WAIT_POLICY = ('Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків '
               'історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх '
               'значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна '
               'затримка і не підтверджений production SLA.')
CASES = [
    ('TC-FP-HIST-API-015', 'AC-07', 'FlyPointOperationHistoryApiTest', 'attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete',
     'Списання Файти від прикріпленого екіпажу входить у повну денну історію точки',
     'Створити власну точку з дочірнім екіпажем, контрольну точку та ресурс. Прийняти 15 учора й 20 сьогодні на точку; підготувати власний PENDING FLIGHT запис на 7 зі storageId екіпажу та flyPointStorageId точки; провести через PUT complete (writeOffIdentifiers). Перечитати фізичні запаси й повну історію без відбору контрагента; очікувати точні залишки до 300 секунд.',
     'Фізичний запас точки 28, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Власний source перевіряється close; проведений документ лишається аудитом. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02.'),
    ('TC-FP-HIST-API-012', 'AC-08', 'FlyPointOperationHistoryApiTest', 'sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot',
     'Найраніше надходження заднім числом без знімка: послідовний контроль',
     'Створити власні точку, ресурс і постачальників. Провести +10 у D−1, JDBC підтвердити відсутність знімків; послідовно провести +3 у D−2 та +5 у D. Перечитати історію без фільтрів, за періодом та контрагентом, контрольну точку й запас.',
     'До 300 секунд залишки 3/13/18, кінці повних днів 3/13/18 та останні операції узгоджені. Відбори зберігають залишки. Запас 18, контрольні 40 незмінні; cleanup архівує власні сутності з GET.'),
    ('TC-FP-HIST-API-013', 'AC-08', 'FlyPointOperationHistoryApiTest', 'multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters',
     'Кілька рухів найранішого дня без знімка та приховані фільтром сусіди',
     'Провести +10 D−1, підтвердити відсутність знімків; +3 і +2 D−2 від різних постачальників, +5 D. Застосувати період D−2 та окремо кожного контрагента; також лише D.',
     'До 300 секунд залишки 3/5/15/20. Кінець D−2=5, D−1=15, D=20. Прихований наступний або попередній рух не спотворює відповідно 3 або 5. Лише D показує 20, запас 20, контрольна точка незмінна; cleanup підтверджений GET.'),
    ('TC-FP-HIST-API-014', 'AC-08', 'FlyPointOperationHistoryApiTest', 'openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent',
     'Початковий знімок і кілька рухів найранішого дня з фільтрами',
     'Повторити багаторуховий сценарій API-013 із достовірним нульовим початковим знімком D−2 до першого руху. JDBC seam лише для власної пари точка/ресурс; stock_balance_at підтверджує 0. Глобальні jobs не викликати.',
     'До 300 секунд залишки 3/5/15/20 і денні кінці узгоджені; кожен відбір контрагента зберігає повний баланс. Власний знімок видалений у finally з readback, локації та ресурс архівовані. Нічний cron не перевіряється.'),
    ('TC-FP-HIST-UI-005', 'AC-08', 'FlyPointsUiTest', 'earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters',
     'Найраніший день без знімка: деталі, денні кінці й UI-фільтри',
     'На власній точці провести +10 D−1, +3 D−2 від іншого контрагента, +5 D. Підтвердити відсутність знімків. Відкрити картку через список, Історію операцій і розгорнути всі дні. Вибрати контрагента D−2, скинути й вибрати період 1 день.',
     'До 300 секунд API та UI мають 3/13/18. Денний кінець та єдина розгорнута операція кожного дня узгоджені. Відбір контрагента залишає 3, періоду D — 18. Скріншоти збережені, запас 18, cleanup підтверджений GET.'),
    ('TC-FP-HIST-API-011', 'AC-07', 'FlyPointOperationHistoryApiTest', 'dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements',
     'Денні залишки: формула 15+20−7=28 і перенесення на наступний день',
     'Прийняти 15 у D−3 та 20 у D−2, видати 7 у D−2 та 3 у D−1. Дочекатися доступності асинхронних поправок. Перечитати історію з відбором періоду та без; звірити контрольну точку.',
     'D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються.'),
    ('TC-FP-HIST-UI-004', 'AC-07', 'FlyPointsUiTest', 'dailySummaryMatchesExpandedMovementsAndCurrentStock',
     'Денний підсумок у вкладці історії узгоджений з деталями операцій',
     'На власній точці прийняти 15 учора, 20 сьогодні та видати 7. Відкрити картку через список точок, натиснути Історія операцій, перевірити денні колонки і розгорнути рядок сьогодні.',
     'Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET.'),
    ('TC-UI-FLY-POINTS-005', 'AC-01', 'FlyPointsUiTest', 'pointCardOpensDetailWithStocksAsDefaultTab',
     'Картка точки відкриває її дані', 'Відкрити картку порожньої точки й перейти до історії.',
     'Початковою є вкладка «Залишки». Вкладка «Історія операцій» відкривається; історія порожня, старих вкладок немає.'),
    ('TC-UI-FLY-POINTS-006', 'AC-01', 'FlyPointsUiTest', 'stocksTabShowsInventoryScopedToFlyPoint',
     'Таблиця залишків вибраної точки після переходу з історії', 'Із вкладки історії повернутися до «Залишків».',
     'Таблиця запасів завантажується для ID вибраної точки.'),
    ('TC-FP-HIST-UI-002', 'AC-02', 'FlyPointsUiTest', 'operationHistoryTableExposesRequestedColumnsAndFilters',
     'Денні колонки, поля відбору та розгорнута операція', 'Відкрити історію точки з проведеним надходженням +9 та перевірити денні колонки. Розгорнути день і перевірити надходження, кількість та залишок.',
     'Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9.'),
    ('TC-FP-HIST-UI-003', 'AC-03', 'FlyPointsUiTest', 'historyFiltersRealMovementsAndShowsSignedAmounts',
     'Знаки, кольори, фільтри, початковий порядок і залишок у UI', 'Провести надходження та видачу; ресурси двох різних листових категорій, контрольний має тип LOW_VALUE_ITEM. Відкрити історію, змінити шість фільтрів, скинути їх; перевірити початковий порядок від найновішої дати. Для категорії та типу перевірити обидва значення.',
     'Надходження +11 зелене, видача −3 червона, залишок 8. Категорія основного ресурсу і REGULAR залишають лише його два рухи; категорія контрольного ресурсу й LOW_VALUE_ITEM — лише контрольний рух. Інші відбори працюють, скидання відновлює три групи.'),
    ('TC-FP-HIST-API-001', 'AC-02', 'FlyPointOperationHistoryApiTest', 'historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint',
     'Надходження, видача, надзвичайна подія та інвентаризація в історії точки',
     'Провести отримання 20, видати 6, оформити повну втрату 3 під час окремої видачі та зменшити запас до 10 інвентаризацією. Перечитати обидві точки.',
     'Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано.'),
    ('TC-FP-HIST-API-002', 'AC-04', 'FlyPointOperationHistoryApiTest', 'backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder',
     'Надходження заднім числом перераховує наступні залишки',
     'Провести +10 у D−2, +7 у D, перечитати історію, додати +5 у D−1 і повторити читання з фільтром та без нього.',
     'У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін.'),
    ('TC-FP-HIST-API-003', 'AC-03', 'FlyPointOperationHistoryApiTest', 'historyFiltersResourcePeriodCounterpartySupplierAndType',
     'Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу',
     'На окремо створеній точці провести рухи двох ресурсів різних листових категорій і типів REGULAR/LOW_VALUE_ITEM. Перевірити API-відбори, обидві категорії й обидва типи, порожні збіги та обидва ресурси у вибраному періоді.',
     'Кожна категорія і тип повертають тільки власні документи без рухів іншого ресурсу. Контрагент працює для отримання та видачі, період повертає обидва ресурси. Запаси основного/контрольного ресурсу точки 6/4, отримувача 2, складу-відправника 4; відбори їх не змінюють.'),
    ('TC-FP-HIST-API-008', 'AC-04', 'FlyPointOperationHistoryApiTest', 'backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock',
     'Видача заднім числом перераховує наступні залишки',
     'Прийняти +10 у D−2 і +7 у D; зберегти історію контрольного ресурсу; видати 4 у D−1 на власну іншу точку й підтвердити доставку відправником. Перечитати історію за всі дати та лише D.',
     'Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний.'),
    ('TC-FP-HIST-API-009', 'AC-02', 'FlyPointOperationHistoryApiTest', 'incidentAtPointDebitsStockOnceAndCancellationRestoresHistory',
     'Надзвичайна подія безпосередньо на точці та скасування',
     'Прийняти 10 на точку та 7 на контрольну. Створити надзвичайну подію на точці на 3 через POST incidents/storages. Перечитати історію, потім скасувати подію.',
     'Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна.'),
    ('TC-FP-HIST-API-010', 'AC-02', 'FlyPointOperationHistoryApiTest', 'completedFlightWriteOffAppearsExactlyOnceInPointHistory',
     'Проведене списання Файти відображається в історії точки',
     'На власних точках прийняти 10 і 7. Підготувати власний PENDING FLIGHT запис на 3 у storage_item_write_off через JDBC, провести через write-off/complete та перечитати журнал й історію. Повторити complete.',
     'Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти.'),
    ('TC-FP-HIST-API-004', 'AC-05', 'FlyPointOperationHistoryApiTest', 'simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock',
     'Паралельні отримання зі спільним ресурсом і різними датами',
     'До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. JDBC підтвердити відсутність знімків. Підтвердити перекриття клієнтських викликів, зберегти стан поправок; перевірити також денні кінці.',
     'Є три окремі записи, залишки 3, 13, 18 за датами, денні кінці 3/13/18 узгоджені з деталями, підсумковий запас 18, історія контрольної точки без змін. Також AC-08.'),
    ('TC-FP-HIST-API-005', 'AC-05', 'FlyPointOperationHistoryApiTest', 'conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory',
     'Одночасна видача понад доступний залишок', 'Зі спільного залишку 10 одночасно видати двічі по 7. Завершити прийняту операцію й перечитати обидві точки.',
     'Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі.'),
    ('TC-FP-HIST-API-007', 'AC-02', 'FlyPointOperationHistoryApiTest', 'lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory',
     'Списання малоцінного ресурсу та скасування в історії точки',
     'Створити ресурс LOW_VALUE_ITEM; прийняти 10 на точку та 7 на контрольну; списати 3, перечитати історію, скасувати власне списання й повторити GET.',
     'Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна.'),
    ('TC-FP-HIST-API-006', 'AC-06', 'FlyPointOperationHistoryApiTest', 'keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit',
     'Ізоляція історії за правами локацій', 'Комірником свого підрозділу запросити історію власної точки, потім точки іншого підрозділу з рухом того самого ресурсу.',
     'Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403.'),
]

WAIT_CASES = {'TC-FP-HIST-API-002', 'TC-FP-HIST-API-008', 'TC-FP-HIST-API-004',
              'TC-FP-HIST-API-011', 'TC-FP-HIST-UI-004', 'TC-FP-HIST-API-012',
              'TC-FP-HIST-API-013', 'TC-FP-HIST-API-014', 'TC-FP-HIST-UI-005'}
CASES = [(code, ac, clazz, method, title,
          action + (' ' + WAIT_POLICY if code in WAIT_CASES else ''), expected)
         for code, ac, clazz, method, title, action, expected in CASES]


def save(label, name, value):
    AUDIT.mkdir(parents=True, exist_ok=True)
    (AUDIT / f'{label}-{name}.md').write_text('# ' + label + ' ' + name + '\n\n```json\n' + json.dumps(value, ensure_ascii=False, indent=2)+'\n```\n', encoding='utf-8')


def synchronize(label, client):
    parent = 'REQ-CREW-STOCK' if label == 'production' else 'REQ-CREW-003'
    parent_path = PREFIX + '/features/' + parent
    existing_parent = client.request('GET', parent_path)
    path = PREFIX + '/features/' + FEATURE
    feature = client.get_optional(path)
    save(label, 'feature-before', feature)
    required = dict(featureId=FEATURE, parentFeatureId=parent, title='Історія операцій точки вильоту',
                    module='CREW', priority='HIGH', description=CRITERIA['AC-01'], documentation=DOCUMENT)
    if not feature or feature.get('documentation') != DOCUMENT:
        client.request('PUT' if feature else 'POST', path if feature else PREFIX+'/features', required)
    feature = client.request('GET', path)
    for key, value in CRITERIA.items():
        current = next((a for a in feature['acceptanceCriteria'] if a['acId'] == key), None)
        if not current or current['text'] != value:
            ac_path = f"/acceptance-criteria/{current['id']}" if current else '/acceptance-criteria'
            client.request('PUT' if current else 'POST', PREFIX+ac_path,
                           dict(featureId=FEATURE, acKey=key, text=value))
    feature = client.request('GET', path)
    by_key = {a['acId']: a for a in feature['acceptanceCriteria']}
    assert feature['documentation'] == DOCUMENT
    assert all(by_key[key]['text'] == value for key, value in CRITERIA.items())
    updated_parent = None
    if label == 'production':
        key = 'AC-27'
        old = next(a for a in existing_parent['acceptanceCriteria'] if a['acId'] == key)
        text = old['text'].replace('залишки, надходження й використання точки', 'залишки та історію операцій точки')
        doc = existing_parent['documentation'].replace(
            'її залишки, надходження, використання й перехід', 'її залишки, історія операцій і перехід').replace(
            'залишки, надходження й використання точки', 'залишки та історію операцій точки')
        if doc != existing_parent['documentation']:
            client.request('PUT', parent_path, dict(documentation=doc))
        if text != old['text']:
            client.request('PUT', PREFIX+f"/acceptance-criteria/{old['id']}",
                           dict(featureId=parent, acKey=key, text=text))
        updated_parent = client.request('GET', parent_path)
        assert updated_parent['documentation'] == doc
        assert next(a for a in updated_parent['acceptanceCriteria'] if a['acId'] == key)['text'] == text
        assert {a['acId']: a['text'] for a in existing_parent['acceptanceCriteria'] if a['acId'] != key} == {
            a['acId']: a['text'] for a in updated_parent['acceptanceCriteria'] if a['acId'] != key}
    saved = []
    for code, ac, clazz, method, title, action, expected in CASES:
        case_path = PREFIX+'/test-cases/'+code
        old = client.get_optional(case_path)
        save(label, code + '-before', old)
        owner = FEATURE
        if updated_parent and code.startswith('TC-UI-FLY-POINTS-'):
            owner = parent
            ac = 'AC-27'
            criterion = next(a for a in updated_parent['acceptanceCriteria'] if a['acId'] == ac)
        else:
            criterion = by_key[ac]
        ui = clazz.endswith('UiTest')
        assert old is None or old['featureId'] == owner, (code, old['featureId'])
        payload = dict(testId=code, featureId=owner, acKey=ac, acceptanceCriterionId=criterion['id'],
                       title=title, description=f'{clazz}#{method}. docs/REQ-FLY-POINT-HISTORY.md',
                       expectedResult=expected, automation=True, apiAutomationIds=[] if ui else [code],
                       uiAutomationIds=[code] if ui else [], steps=[
                           dict(stepOrder=1, actionText=action, expectedText=expected)])
        if not old:
            payload.update(status='ACTIVE', priority='HIGH', severity='MAJOR', testType='UI' if ui else 'FUNCTIONAL')
        keys = ('title', 'automation', 'description', 'expectedResult', 'steps', 'apiAutomationIds', 'uiAutomationIds')
        if not old or any(old.get(k) != payload[k] for k in keys) or old.get('acId') != ac:
            client.request('PUT' if old else 'POST', case_path if old else PREFIX+'/test-cases', payload)
        actual = client.request('GET', case_path)
        assert actual['featureId'] == owner and actual['acId'] == ac
        for k in keys:
            assert actual[k] == payload[k], (code, k)
        saved.append(actual)
    save(label, 'contract-readback', dict(endpoint=client.base_url, feature=feature,
                                         relatedFeature=updated_parent, testCases=saved))
    print(label, 'feature', feature['id'], 'related', updated_parent and updated_parent['id'],
          'criteria', len(CRITERIA), 'cases', len(saved), flush=True)


def import_results(label, client, result_files, tag):
    indexed = {method: code for code, _, _, method, *_ in CASES}
    by_scope = {}
    configuration_failures = []
    for file in result_files:
        root = ET.parse(file).getroot()
        configs = [n for n in root.findall('.//test-method') if n.get('is-config') == 'true' and n.get('status') == 'FAIL']
        configuration_failures.extend(dict(method=n.get('name'),
            message=(n.findtext('exception/message') or '').strip()) for n in configs)
        for n in root.findall('.//test-method'):
            if n.get('is-config') == 'true' or n.get('name') not in indexed:
                continue
            code = indexed[n.get('name')]
            scope = 'REQ-CREW-STOCK' if label == 'production' and code.startswith('TC-UI-FLY-POINTS-') else FEATURE
            status = n.get('status')
            error = (n.findtext('exception/message') or '').strip()
            if status == 'SKIP' and configs:
                error += '\n' + '\n'.join((x.findtext('exception/message') or '').strip() for x in configs)
            by_scope.setdefault(scope, {})[code] = dict(testCaseId=code,
                status='SKIPPED' if status == 'SKIP' else status,
                durationMs=int(n.get('duration-ms') or 0), executedAt=n.get('started-at')[:19],
                errorMessage=error[:4000] or None)
    assert by_scope
    for scope, indexed_results in by_scope.items():
        results = list(indexed_results.values())
        if (AUDIT / f'{label}-{tag}-{scope}.md').exists():
            print(label, tag, scope, 'already verified', flush=True)
            continue
        remote_id = args.run_id_prefix + '-' + tag + ('-card' if scope != FEATURE else '')
        config_note = (' [configuration FAIL: ' + ', '.join(x['method'] for x in configuration_failures) + ']'
                       if configuration_failures else '')
        payload = dict(remoteRunId=remote_id, runName='Історія операцій точки — dev — '+ remote_id + config_note,
                       environment='dev', suite='fly-point-operation-history', results=results)
        result = publish(client, payload, scope)
        result['configurationFailures'] = configuration_failures
        save(label, f'{tag}-{scope}', result)
        print(label, 'run', result['run']['id'], 'scope', scope, 'statuses',
              [(x['testCaseId'], x['status']) for x in results], flush=True)


parser = argparse.ArgumentParser()
parser.add_argument('--tag')
parser.add_argument('--run-id-prefix', default='fp-history-dev-20261208')
parser.add_argument('--audit-dir', type=Path)
parser.add_argument('--tcm', choices=['all','production','stage'], default='all')
parser.add_argument('--case-ids', nargs='+', help='Synchronize only these existing scenario IDs')
parser.add_argument('xml', nargs='*', type=Path)
args = parser.parse_args()
if args.case_ids:
    unknown = set(args.case_ids) - {case[0] for case in CASES}
    assert not unknown, 'Unknown case IDs: ' + str(unknown)
    CASES = [case for case in CASES if case[0] in args.case_ids]
if args.audit_dir: AUDIT = args.audit_dir
for label, client in clients():
    if args.tcm not in ('all', label): continue
    try:
        if args.tag:
            import_results(label, client, args.xml, args.tag)
        else:
            synchronize(label, client)
    except Exception as exc:
        print(label, type(exc).__name__, str(exc)[:1200], flush=True)

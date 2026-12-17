# Історія операцій точки вильоту — 8 грудня 2026

ERP dev: https://dev.cukerochka.sbs, API /server. API виконується під ADMIN, UI/RBAC — тимчасовими акторами на власних динамічних локаціях. Продуктовий код не змінювався. Дата й час — Europe/Kyiv.

**Фінально: 7 PASS / 4 FAIL / 0 SKIP на 11 останніх виконаних сценаріях.** API r4 — 5 PASS / 2 FAIL; UI r5 після виправлення фікстури — 2 PASS / 2 FAIL. Це сукупність актуальних результатів двох прогонів, не вигаданий єдиний suite. Configuration failures відсутні. [Підсумок із джерелом кожного результату](final-results.md), [API TestNG r4](feature-r4-testng.xml), [UI TestNG r5](ui-r5-testng.xml).

Стан продукту: виявлено дефекти історичних балансів, колонок та UI-сортування. Статус роботи агента: **частково виконано**, бо звичайне інтеграційне списання Файти заблоковано доступом до ізольованого джерела події. AC-01 і AC-06 перевірено; AC-02/03 частково з FAIL у UI, AC-04 FAIL, AC-05 частково — сумісні рухи мають неправильні історичні залишки, конфліктні видачі захищені.

## Погоджений контракт

[Вимога, AC і методи автотестів](../../../REQ-FLY-POINT-HISTORY.md). У цьому чаті користувач погодив поточну модель втрати в дорозі: окрема видача OUT та окрема інформаційна подія NONE, без другого списання й без збільшення totalOut. Попередній FAIL цього сценарію у r2 відповідав очікуванню до уточнення; він не є актуальним дефектом.

## Дефекти, підтверджені фінальними перевірками

### Баланс після операції заднім числом

Кроки: прийняти +10 у D−2, +7 у D, потім +5 у D−1; перечитати всю історію та відбір за D.

Очікувано: за датами залишки 10 / 15 / 22; рядок D у будь-якому відборі містить 22.

Фактично: післяопераційний залишок D — 17, хоча balanceEnd і поточний запас — 22. Контрольна точка незмінна. [API-відповідь відбору D](feature-r4/TC-FP-HIST-API-002-04.md).

Суміжний конкурентний сценарій: до +10 у D−1 barrier запускає +3 у D−2 і +5 у D. Клієнтські інтервали перекриваються. Є три записи та кінцевий запас 18; післяопераційні залишки за датами 13 / 10 / 18 замість 3 / 13 / 18. Це також порушення відображення історичних залишків; конкретна спільна причина коду не доведена. [Інтервали](feature-r4/TC-FP-HIST-API-004-01.md), [відповіді](feature-r4/TC-FP-HIST-API-004.md).

Вплив: користувач не може відновити правильну послідовність залишків за рядками історії, навіть якщо поточний запас правильний.

### Колонки таблиці не відповідають вимозі

Кроки: на власну точку провести надходження, відкрити «Історія операцій» та перевірити заголовки.

Очікувано: «Дата операції», «Ресурс», «Операція», «Кількість по операції», «Залишок після операції».

Фактично: «Дата», «Ресурс», «Залишок на початок», «Надходження», «Списання / видача», «Залишок на кінець». Рухи приховані в розгортанні групи дата/ресурс. [Скріншот](ui-r5/TC-FP-HIST-UI-002-01.png).

### Немає UI-сортування за датою, ресурсом та операцією

Кроки: відкрити історію з надходженням і видачею, знайти й натиснути відповідні заголовки для сортування.

Очікувано: доступні три види сортування, змінюються запит і порядок записів.

Фактично: жодної з трьох потрібних кнопок немає. API підтримує сортування; UI не надає дії. [UI-докази](ui-r5/TC-FP-HIST-UI-003.md).

## Фінальне покриття AC: API r4 та UI r5

- AC-01 → TC-UI-FLY-POINTS-005/006 → FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab, #stocksTabShowsInventoryScopedToFlyPoint → PASS: історія відкривається, старих вкладок немає, порожній стан і повернення до залишків. [Докази](ui-r5/TC-UI-FLY-POINTS-005.md).
- AC-02 → TC-FP-HIST-API-001 → FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint → PASS за уточненим контрактом: +20, видачі −6/−3, інформаційна втрата NONE=3, інвентаризація −1, totalOut=10, запас 10; отримувач має лише 6. [Докази](feature-r4/TC-FP-HIST-API-001.md).
- AC-02 → TC-FP-HIST-API-007 → #lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory → PASS: списання 3/10, залишок 7, скасування й повторні GET повертають 10, контрольна точка незмінна. [Докази](feature-r4/TC-FP-HIST-API-007.md). AC-02 загалом перевірено частково: звичайне Файта-списання заблоковано, погоджені колонки відсутні.
- AC-02/03 → TC-FP-HIST-UI-002/003 → FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort, #historyFiltersAndSortsRealMovementsAndShowsSignedAmounts → FAIL через колонки та відсутність сортування. Знаки +11/−3, зелена/червона заливка, залишок 8, шість наявних UI-фільтрів, скидання й період одного дня перевірені до FAIL. [Докази](ui-r5/TC-FP-HIST-UI-003.md).
- AC-03 → TC-FP-HIST-API-003 → FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType → PASS: ресурс, склад-відправник, точка-отримувач, постачальник, тип, позитивний відбір спільної категорії, відсутні збіги й сортування API. У UI один контроль «Склад / Точка» відбирає інший бік операції, саму точку визначає картка. [Докази](feature-r4/TC-FP-HIST-API-003.md).
- AC-04 → TC-FP-HIST-API-002 → #backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder → FAIL: newest balanceAfter=17 замість 22 без фільтра й за D. Сортування дат та ізоляція контрольної точки пройшли. [Докази](feature-r4/TC-FP-HIST-API-002.md).
- AC-05 → TC-FP-HIST-API-004 → #simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock → FAIL: історичні баланси 13/10/18 замість 3/13/18. Є три окремі записи, кінцевий запас 18 і незмінний контроль. TC-FP-HIST-API-005 → #conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory → PASS: дві видачі по 7 із 10, одна 200 та одна 400; запаси 3/7, без дублів. Клієнтські інтервали перекриваються; одночасність транзакцій БД не доведена. [Докази](feature-r4/TC-FP-HIST-API-004.md), [конфлікт](feature-r4/TC-FP-HIST-API-005.md).
- AC-06 → TC-FP-HIST-API-006 → #keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit → PASS: своя точка 200 і один власний рух, сторонній підрозділ 403. [Докази](feature-r4/TC-FP-HIST-API-006.md).

## Перевірки тестового коду

Framework: 191 PASS / 0 FAIL / 0 SKIP, включно з RegressionSuiteCompletenessTest. [остаточний TestNG після всіх змін](framework-r5-testng.xml), [методи та результати](framework-r5-results.md). Java API-клас і FlyPointsUiTest вже зареєстровані в regression.xml; API-клас входить до підтримуваного fly-point-operation-history suite, UI-клас також до ui.xml. Повну ERP-регресію не запускали: зміни стосуються тестів однієї фічі, суміжні перевірки відкриття картки й повернення до залишків входять у feature suite. Python-скрипти пройшли py_compile, збір доказів і TCM sync виконуються на фактичних даних.

## Інфраструктурні спроби та історія

- Sandbox r1: 0 PASS / 0 FAIL / 10 SKIP у бізнес-тестах; два setup failures через DNS і один secondary cleanup failure через users=null. Null guard виправлено; до авторизації тестові дані не створювалися. [Фактичні результати](sandbox-blocked-results.md).
- Framework у sandbox не міг підняти loopback HTTP-сервери й був зупинений; часткові Allure-результати не є повним TestNG-прогоном. Після запуску поза sandbox усі 191 перевірки пройшли. [Проміжні докази](framework-sandbox-blocked.md).
- Підтримуваний feature r2: 6 PASS / 5 FAIL / 0 SKIP, configuration failures відсутні. Cleanup API/UI — PASS. [TestNG](feature-r2-testng.xml), [методи](feature-r2-results.md). Історію цього виконання збережено окремо від r3.

## Межі перевірки

Звичайне інтеграційне списання FLIGHT/Файта не виконано: безпечне створення ізольованої події потребує JDBC, dev налаштований use.database=false/ssh.enabled=false, TCP до налаштованого PostgreSQL :5432 завершився timeout. Не використовували чужих подій. [Перевірка доступу](write-off-source-access.md). Списання малоцінного перевірено окремо й не замінює цей сценарій. Для завершення потрібне доступне ізольоване джерело FLIGHT/Файта або dev JDBC із відповідною fixture. Повноту всіх можливих типів рухів не підтверджено.

Свіжість backend коду не підтверджена через Forgejo authentication failure; frontend fetch успішний. Гілки, HEAD, отримані й прочитані SHA та причина незмінного checkout наведені у [плані та ревізіях](plan.md). SHA розгортання dev не встановлено.

## Зміни тестових активів

Розширено FlyPointOperationHistoryApiTest списанням малоцінного й скасуванням, уточнено assert інформаційної втрати та totalOut після відповіді користувача, додано null guard cleanup після setup failure. У FlyPointsUiTest батьківський root, профільний батальйон, точки й екіпажі тепер створюються власною fixture; їхню архівацію перевіряють повторним GET. Підтримувані scripts/report_fly_point_history.py та scripts/sync_tcm_fly_point_history.py зберігають докази й перевіряють TCM readback.

## Ізольований повтор r4

r4: 6 PASS / 5 FAIL / 0 SKIP, configuration failures відсутні. API: 5 PASS / 2 FAIL. UI: один PASS і три FAIL на переході до картки через помилку setup без milUnitType=BATALION; цільові assert цих трьох UI-сценаріїв не виконалися. Cleanup обох класів PASS. [TestNG](feature-r4-testng.xml), [результати](feature-r4-results.md). Framework після першої зміни ізоляції: 191 PASS, [TestNG](framework-r4-testng.xml). Після виправлення BATALION framework r5 повторено: 191 PASS / 0 FAIL / 0 SKIP, RegressionSuiteCompletenessTest PASS.

## Остаточний cleanup

API r4 cleanUpHistoryFixtures — PASS. UI r5 cleanupFlyPointsScenario — PASS. Власні root, батальйон, склад, точки, екіпажі та постачальники архівовані; active=false для кожної створеної локації й ресурсу перевірено повторним GET. Списання малоцінного видалено й GET повернув 404, запас і історія відновлені до початкового надходження. Права тимчасових акторів відкликано чинною UserFixture. Не змінювали чужі локації/події, глобальний sweep вимкнено. [API cleanup у TestNG](feature-r4-testng.xml), [UI cleanup у TestNG](ui-r5-testng.xml).

UI r5 викликано через підтримуваний діагностичний -Dtest з чотирма методами; він не завантажує suite reporting listeners. Публікацію фактичних результатів виконує окремий scripts/sync_tcm_fly_point_history.py з читанням збереженого прогону й статусів усіх кейсів.

## Синхронізація TCM

Підтверджено збереження 6 AC і 11 автоматизованих кейсів загалом, включно зі списанням малоцінного та погодженою моделлю інформаційної втрати. Перед кожною зміною прочитано поточний запис; після — звірено поля та зв’язки. У production два чинні кейси картки збережені у REQ-CREW-STOCK / AC-27, решта — у REQ-FLY-POINT-HISTORY. [Production readback контракту](contract-v2/production-contract-readback.md), [stage readback контракту](contract-v2/stage-contract-readback.md).

MCP мав застарілі адреси tcm.lab і localhost:8100; використано прямий AI API погоджених tcm.local та localhost:18100. Токени у звіт не включено.

- Production: [фінальний прогін 541](http://tcm.local/test-runs/541), ERP environment=dev, {'PASS': 2}; 2 результатів. [Readback прогону і статусів кейсів](production-final-r4-api-r5-ui-REQ-CREW-STOCK.md).

- Production: [фінальний прогін 540](http://tcm.local/test-runs/540), ERP environment=dev, {'PASS': 5, 'FAIL': 4}; 9 результатів. [Readback прогону і статусів кейсів](production-final-r4-api-r5-ui-REQ-FLY-POINT-HISTORY.md).

- Stage: [фінальний прогін 241](http://localhost:18100/test-runs/241), ERP environment=dev, {'PASS': 7, 'FAIL': 4}; 11 результатів. [Readback прогону і статусів кейсів](stage-final-r4-api-r5-ui-REQ-FLY-POINT-HISTORY.md).

Вимоги й кейси: [production REQ-FLY-POINT-HISTORY](http://tcm.local/projects/1?feature=214), [production суміжна REQ-CREW-STOCK](http://tcm.local/projects/1?feature=145), [stage REQ-FLY-POINT-HISTORY](http://localhost:18100/projects/1?feature=139). Фінальні результати звірені з TestNG і з executionStatus кожного кейса. У production сукупно 7 PASS / 4 FAIL; у stage 7 PASS / 4 FAIL. Попередню історію збережено: [production r2 історії](http://tcm.local/test-runs/536), [production r2 картки](http://tcm.local/test-runs/537), [stage r2](http://localhost:18100/test-runs/238). Проміжні r3/r4 і sandbox-спроби збережені локально; вони не підміняють фінальний результат.

## Тестові активи

[API-тести](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/FlyPointsUiTest.java), [підтримуваний suite](../../../../src/test/resources/suites/fly-point-operation-history.xml), [збір доказів](../../../../scripts/report_fly_point_history.py), [синхронізація TCM](../../../../scripts/sync_tcm_fly_point_history.py).

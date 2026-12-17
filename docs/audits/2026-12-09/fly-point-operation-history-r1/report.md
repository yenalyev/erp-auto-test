# Історія операцій точки вильоту — dev, 09.12.2026

ERP: https://dev.cukerochka.sbs, API /server. Дата й час — Europe/Kyiv. API-підготовка через ADMIN; UI та права — тимчасові актори на власних динамічних локаціях. Продуктовий код не змінювався.

**Актуальні результати: 9 PASS / 5 FAIL / 0 SKIP на 14 сценаріях.** Це останні результати окремих фактичних виконань: feature-r1, incident-final, flight-r2; єдиного процесу з 14 тестами не було. [Методи, результати та джерела](final-results.md). Статус продукту: **виявлено дефекти**, вимоги до залишків, колонок і сортування не виконані.

## Покриття AC та фактичні результати

- **AC-01 → TC-UI-FLY-POINTS-005/006 → FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab / #stocksTabShowsInventoryScopedToFlyPoint → PASS.** Історія відкривається з картки, старих вкладок немає, порожній стан та повернення до залишків вибраної точки працюють. [Докази](feature-r1/TC-UI-FLY-POINTS-005.md), [TestNG](feature-r1-testng.xml).
- **AC-02 → TC-FP-HIST-API-001 → FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint → PASS.** Надходження +20, видачі −6/−3, інформаційна втрата в дорозі NONE=3 та інвентаризація −1; totalOut=10, запас точки 10; отримувач має лише прийняті 6. [Докази](feature-r1/TC-FP-HIST-API-001.md).
- **AC-02 → TC-FP-HIST-API-007 → #lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory → PASS.** Списання малоцінного 3 із 10, залишок 7; скасування відновлює 10 і прибирає видатковий рядок. Контрольна точка незмінна. [Докази](feature-r1/TC-FP-HIST-API-007.md).
- **AC-02 → TC-FP-HIST-API-009 → #incidentAtPointDebitsStockOnceAndCancellationRestoresHistory → PASS.** Пряма надзвичайна подія на точці на 3, окремий INCIDENT_WRITE_OFF_INV OUT, залишок 7; totalOut=3. Скасування повертає запас 10 і початкову історію; контрольна точка має 7 без змін. Остаточний сценарій надсилає вибрану партію з GET і часткову кількість точно як useInventoryCreateIncident. [Остаточні докази](incident-final/TC-FP-HIST-API-009.md), [перше виконання](extra-r1/TC-FP-HIST-API-009.md).
- **AC-02 → TC-FP-HIST-API-010 → #completedFlightWriteOffAppearsExactlyOnceInPointHistory → PASS після виправлення фікстури.** Власний PENDING FLIGHT документ 838082 проведено API: COMPLETED, один REMOVED OUT із WRITE_OFF на 3, запас 7. Повторне complete не змінює запас або історію; контрольна точка незмінна. [Докази](flight-r2/TC-FP-HIST-API-010.md).
- **AC-02/03 → TC-FP-HIST-UI-002/003 → FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort / #historyFiltersAndSortsRealMovementsAndShowsSignedAmounts → FAIL.** Колонки й три дії сортування не відповідають вимозі. До FAIL пройшли +11 зеленим, −3 червоним, залишок 8, відбір ресурсу, категорії, отримувача, постачальника, типу та періоду, скидання відборів. [Колонки](feature-r1/TC-FP-HIST-UI-002.md), [фільтри й сортування](feature-r1/TC-FP-HIST-UI-003.md).
- **AC-03 → TC-FP-HIST-API-003 → FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType → PASS.** Ресурс, період, контрагент-відправник і контрагент-отримувач, постачальник, тип, позитивний відбір спільної категорії; порожні збіги та API-сортування за ресурсом/операцією. [Докази](feature-r1/TC-FP-HIST-API-003.md). UI має один відбір «Склад / Точка» для іншої сторони операції, а вибрану точку визначає картка.
- **AC-04 → TC-FP-HIST-API-002 → #backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder → FAIL.** Очікувані залишки за датами 10/15/22, фактичні 10/22/17. Запас і balanceEnd поточного дня — 22; balanceAfter його операції — 17, також за відбором одного дня. [Повна історія](feature-r1/TC-FP-HIST-API-002-03.md), [відбір D](feature-r1/TC-FP-HIST-API-002-04.md).
- **AC-04 → TC-FP-HIST-API-008 → #backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock → FAIL.** Очікувані залишки 10/6/13 після +10, −4, +7; фактичні 10/13/17. Поточні запаси правильні: відправник 13, отримувач 4, контрольний ресурс 9 без змін. [Повна історія](feature-r1/TC-FP-HIST-API-008-04.md), [відбір D](feature-r1/TC-FP-HIST-API-008-05.md).
- **AC-05 → TC-FP-HIST-API-004 → #simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock → FAIL.** Barrier додає +3 у D−2 та +5 у D до наявних +10 у D−1. Є три окремі записи та запас 18, контроль незмінний. Історичні залишки за датами 18/10/15 замість 3/13/18. [Перекриття запитів](feature-r1/TC-FP-HIST-API-004-01.md), [історія](feature-r1/TC-FP-HIST-API-004-03.md).
- **AC-05 → TC-FP-HIST-API-005 → #conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory → PASS.** Одночасні видачі по 7 зі спільних 10: одна прийнята, друга відхилена; запаси 3 і 7, без подвійного списання або дублів історії. [Докази](feature-r1/TC-FP-HIST-API-005.md). Перекриття доведено для клієнтських запитів; перекриття транзакцій БД не вимірювалось.
- **AC-06 → TC-FP-HIST-API-006 → #keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit → PASS.** Своя точка 200 і лише власний рух, точка стороннього підрозділу 403. [Докази](feature-r1/TC-FP-HIST-API-006.md).

Підсумок AC: AC-01 і AC-06 пройшли; AC-02/03 виконані частково з FAIL щодо екрана; AC-04 FAIL; AC-05 частково PASS (захист від подвійної видачі), FAIL щодо історичних залишків сумісних операцій. Наявність коду тесту не зараховується як повний PASS вимоги.

## Підтверджені дефекти

### 1. Післяопераційні залишки не відповідають датам заднім числом

Кроки: прийняти 10 у D−2, прийняти 7 у D; потім додати надходження 5 або видачу 4 у D−1. Відкрити історію та відбір лише за D.

Expected: залишки за датами 10/15/22 для надходження або 10/6/13 для видачі. Фільтри не змінюють значення залишку.

Actual: відповідно 10/22/17 та 10/13/17; поточний запас правильний. Суміжний concurrent сценарій також має неправильні історичні залишки. Вплив: неможливо відновити правильний стан ресурсу після операцій. Спільна конкретна причина в коді для послідовного й конкурентного сценаріїв не доведена.

### 2. Таблиця історії не має погоджених колонок

Кроки: провести надходження на точку, відкрити її «Історію операцій», перевірити заголовки.

Expected: «Дата операції», «Ресурс», «Операція», «Кількість по операції», «Залишок після операції».

Actual: «Дата», «Ресурс», «Залишок на початок», «Надходження», «Списання / видача», «Залишок на кінець»; операції знаходяться в розгортанні групи дня/ресурсу. [Скріншот](feature-r1/TC-FP-HIST-UI-002-01.png).

### 3. Немає UI-сортування за датою, ресурсом та операцією

Кроки: відкрити історію з надходженням та видачею, спробувати натиснути відповідні заголовки.

Expected: кожен із трьох заголовків дає змогу змінити порядок операцій.

Actual: потрібних кнопок немає; API-сортування працює. [UI-докази](feature-r1/TC-FP-HIST-UI-003.md).

## Перевірки тестового коду та історія виконань

Додано API-008/009/010 до наявного класу, endpoints і fixture прямої події та обмежений dev-only FLIGHT source seam. API/UI класи вже зареєстровані в regression.xml і підтримуваних feature/UI suites. Нових runnable класів не створено. Продукт не виправлявся.

- Feature-r1: 12 тестів, 7 PASS / 5 FAIL / 0 SKIP; configuration failures відсутні. [TestNG](feature-r1-testng.xml).
- Extra-r1: 2 тести, 1 PASS / 1 FAIL / 0 SKIP. FAIL належить фікстурі: source_id мав маркер довший за varchar(50), INSERT відхилено до створення запису. Маркер скорочено до 43 символів, твердження продукту не змінювалися. [TestNG](extra-r1-testng.xml).
- Flight-r2: лише зачеплений сценарій, 1 PASS / 0 FAIL / 0 SKIP. [TestNG](flight-r2-testng.xml).
- Incident-final: 1 PASS / 0 FAIL / 0 SKIP після уточнення payload часткового списання: замість автоматичного FIFO передається конкретна вибрана партія, як у UI. [TestNG](incident-final-testng.xml).
- Framework після остаточної зміни: 191 PASS / 0 FAIL / 0 SKIP, у тому числі RegressionSuiteCompletenessTest. [TestNG](framework-final-testng.xml), [результати](framework-final-results.md). Попередній framework також мав 191 PASS. Python sync/collector пройшли py_compile; git diff --check не знайшов whitespace errors.

Незмінні продуктові FAIL не перезапускалися задля зеленого результату. Повна ERP-регресія не запускалася: зміна лише тестів цієї фічі; суміжні картка й повернення до запасів включені до feature suite.

## Cleanup та межі

API cleanUpHistoryFixtures і UI cleanupFlyPointsScenario — PASS у фактичних виконаннях; усі створені локації й ресурси деактивовані з повторним GET. Тимчасові користувачі деактивовані. Пряма надзвичайна подія скасована, її відсутність і відновлений запас перевірені; малоцінне списання також скасоване.

Проведені бізнес-документи зберігаються як історія власних архівованих локацій, як і створені надходження/видачі. FLIGHT документ 838082 COMPLETED залишено на архівованій тестовій точці 15872; це зберігає цілісність історії. [Доказ cleanup джерела](flight-r2/TC-FP-HIST-API-010-08.md). Непроведений seed фікстура прибирає лише за точним власним ID і маркером із повторним SELECT. Загальний sweep вимкнений, сторонні дані не змінювалися.

Повний імпорт зовнішньої події Файти не перевірявся: сценарій починається з приватного PENDING запису після імпорту, а його проведення, дебет і історія перевірені справжніми API. Глобальний sync не запускався. Категорія перевірена позитивно на спільній категорії; виключення реального ресурсу іншої категорії цим прогоном не доведено. Точність розгортання dev до конкретного SHA не встановлена. [Ревізії Forgejo, scope і процедура](plan.md), [доступність JDBC](write-off-source-access.md).

## TCM

В обох TCM перевірено збереження 6 AC та 14 автоматизованих кейсів загалом. Production зберігає два існуючих кейси картки під REQ-CREW-STOCK / AC-27, інші — REQ-FLY-POINT-HISTORY; stage — під вимогою історії. Поточні об'єкти прочитано до змін, після — звірено поля, зв'язки й фактичні executionStatus. Для ERP усі результати environment=dev.

- Production: [вимога та кейси](http://tcm.local/projects/1?feature=214), [суміжна вимога картки](http://tcm.local/projects/1?feature=145); [перевірений контракт](production-contract-readback.md).
- Stage: [вимога та кейси](http://localhost:18100/projects/1?feature=139); [перевірений контракт](stage-contract-readback.md).
- Production: [прогін 547](http://tcm.local/test-runs/547), 7 PASS / 5 FAIL; [картка, прогін 548](http://tcm.local/test-runs/548), 2 PASS. [Readback історії](production-final-REQ-FLY-POINT-HISTORY.md), [картки](production-final-REQ-CREW-STOCK.md).
- Stage: [прогін 246](http://localhost:18100/test-runs/246), 9 PASS / 5 FAIL. [Readback](stage-final-REQ-FLY-POINT-HISTORY.md).
- Окремий остаточний ретест API-009 з точно вибраною партією: [production 549](http://tcm.local/test-runs/549), [stage 247](http://localhost:18100/test-runs/247), обидва PASS. [Production readback](production-incident-final-REQ-FLY-POINT-HISTORY.md), [stage readback](stage-incident-final-REQ-FLY-POINT-HISTORY.md). Актуальний сукупний підсумок лишається 9 PASS / 5 FAIL / 0 SKIP.

Ці TCM-записи містять явно зведені останні результати кількох фактичних запусків. Історію початкових запусків збережено: production 544/545, stage 244; помилка фікстури — production 546, stage 245. Токени не виводились. Застарілі MCP endpoints замінено прямими AI API погоджених tcm.local і localhost:18100.

## Тестові активи

[API-тести](../../../../src/test/java/com/erp/tests/functional/storage/FlyPointOperationHistoryApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/FlyPointsUiTest.java), [fixture FLIGHT](../../../../src/main/java/com/erp/fixtures/FlyPointHistoryWriteOffFixture.java), [fixture інцидентів](../../../../src/main/java/com/erp/fixtures/IncidentFixture.java), [вимога](../../../REQ-FLY-POINT-HISTORY.md), [suite](../../../../src/test/resources/suites/fly-point-operation-history.xml).

Статус роботи агента: **виконано визначений набір перевірок, виявлено дефекти**. Кожен AC має фактичний результат і доказ; межі покриття наведено вище. Продукт не пройшов приймання. Після виправлення SUT потрібен окремий ретест п'яти FAIL зі збереженням історії.

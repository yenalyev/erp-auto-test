# stage contract-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 139,
    "featureId": "REQ-FLY-POINT-HISTORY",
    "title": "Історія операцій точки вильоту",
    "description": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
    "documentation": "# Історія операцій точки вильоту\n\nTCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.\n\n## Критерії приймання\n\n- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.\n- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.\n- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.\n- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.\n- **AC-07.** Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n\n- **AC-08.** Найраніша операція заднім числом має історичний залишок навіть без знімка початку дня: після +10 у D−1, +3 у D−2 та +5 у D залишки за датами дорівнюють 3 / 13 / 18 до 300 секунд. Це справедливо для конкурентного й аналогічного послідовного сценаріїв. Кінець повного дня узгоджений із залишком останньої операції. За кількох рухів одного дня обчислення враховує всі попередні та наступні рухи незалежно від відбору періоду й контрагента. За +3 і +2 у D−2, +10 у D−1, +5 у D залишки операцій дорівнюють 3 / 5 / 15 / 20; відбір одного з двох контрагентів D−2 зберігає відповідно 3 або 5. Поведінка з достовірним початковим знімком і без нього однакова для однакової історії. Залишок відновлюється з достовірної опорної точки та повної історії, а не з поточного запасу на момент проведення документа.\n\n## Асинхронний перерахунок і час очікування\n\nОстаннє погодження користувача 15.12.2026: час очікування збільшено з 2 до 5 хвилин. Після операцій заднім числом та сумісних паралельних рухів тести очікують узгоджені залишки історії **до 5 хвилин (300 секунд)** після завершення останньої операції сценарію. Це граничний час очікування в тестах, а не виміряна фактична затримка чи підтверджений production SLA. Сервіс поправок запускається щохвилини; очікування наступного запуску та обробка черги можуть затримувати оновлення історії. Точний час переходу від старих до правильних значень у первинному прогоні не вимірювали.\n\nОчікування реалізоване повторними GET з інтервалом до 2 секунд і завершується раніше, щойно **всі перевірювані залишки дорівнюють точним очікуваним значенням**. Наявності ненульового поля недостатньо. Якщо за 300 секунд значення не узгодилися, тест дає FAIL і зберігає останню відповідь та час очікування. Перевірки кількості рухів, дат, фізичних запасів, ізоляції й перекриття конкурентних запитів залишаються чинними.\n\nЦе правило застосовується до AC-04, залишків історії в AC-05 та AC-07. Воно не дозволяє подвійне списання або дублювання рухів і не змінює вимоги до UI-сортування. Первинні результати прогону з негайним читанням збережені як історичні докази; нове виконання публікується окремо.\n\n## Перевірки\n\n- AC-08, AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`: клієнтське перекриття +3 D−2 і +5 D після +10 D−1, відсутність знімків підтверджена JDBC, залишки 3/13/18 і денні кінці.\n- AC-08, AC-04 → `TC-FP-HIST-API-012` → `FlyPointOperationHistoryApiTest#sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot`: послідовний контроль 3/13/18, динамічна окрема точка, денні кінці та API-відбори.\n- AC-08, AC-03 → `TC-FP-HIST-API-013` → `FlyPointOperationHistoryApiTest#multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters`: без знімка, два контрагенти одного дня, залишки 3/5/15/20; кожен прихований сусідній рух врахований.\n- AC-08 → `TC-FP-HIST-API-014` → `FlyPointOperationHistoryApiTest#openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent`: та сама історія з ізольованим початковим нульовим знімком до першого руху. Знімок створюється окремим тестовим JDBC seam, перевіряється `stock_balance_at`, видаляється в `finally`; глобальні jobs не викликаються. Це перевірка обчислення за наявного знімка, не тест нічного створення знімків.\n- AC-08, AC-03, AC-07 → `TC-FP-HIST-UI-005` → `FlyPointsUiTest#earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters`: реальне відкриття точки, розгортання D−2/D−1/D, денні кінці та деталі 3/13/18, відбір контрагента і періоду зі скриншотами.\n\n- AC-07 → `TC-FP-HIST-API-011` → `FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements`: надходження 15 у D−3, 20 у D−2, видача 7 у D−2 та 3 у D−1; денні залишки 15→28→25, повторне читання та ізоляція контрольної точки.\n- AC-07 → `TC-FP-HIST-UI-004` → `FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock`: реальна вкладка історії, 15 на початок, +20, −7, 28 на кінець; розгортання рядка й звірка проміжних залишків 35 та 28.\n\n- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.\n- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.\n- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.\n- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.\n- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.\n- AC-04 → `TC-FP-HIST-API-008` → `FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock`. Видача −4 у D−1 після надходжень +10 у D−2 і +7 у D: залишки 10 / 6 / 13; відбір D має показувати 13, отримувач має 4, контрольний ресурс не змінюється.\n- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.\n- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.\n- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.\n- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.\n\nПідтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.\n\n- AC-02 → `TC-FP-HIST-API-009` → `FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory`: надзвичайна подія безпосередньо на точці (окремо від інформаційної втрати в дорозі), списання один раз та скасування.\n- AC-02 → `TC-FP-HIST-API-010` → `FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory`: API-проведення власного PENDING FLIGHT запису після JDBC seed, одноразове списання, повторне проведення й ізоляція. Повний імпорт зовнішніх подій Файти не є предметом цього сценарію.\n",
    "module": "FLY",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-CREW-003",
    "acceptanceCriteria": [
      {
        "id": 638,
        "acId": "AC-01",
        "text": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-UI-FLY-POINTS-005",
          "TC-UI-FLY-POINTS-006"
        ]
      },
      {
        "id": 639,
        "acId": "AC-02",
        "text": "Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-001",
          "TC-FP-HIST-API-007",
          "TC-FP-HIST-API-009",
          "TC-FP-HIST-API-010",
          "TC-FP-HIST-UI-002"
        ]
      },
      {
        "id": 640,
        "acId": "AC-03",
        "text": "Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-003",
          "TC-FP-HIST-UI-003"
        ]
      },
      {
        "id": 641,
        "acId": "AC-04",
        "text": "Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-002",
          "TC-FP-HIST-API-008"
        ]
      },
      {
        "id": 642,
        "acId": "AC-05",
        "text": "Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-004",
          "TC-FP-HIST-API-005"
        ]
      },
      {
        "id": 643,
        "acId": "AC-06",
        "text": "Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-006"
        ]
      },
      {
        "id": 740,
        "acId": "AC-07",
        "text": "Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-011",
          "TC-FP-HIST-UI-004"
        ]
      },
      {
        "id": 788,
        "acId": "AC-08",
        "text": "Найраніша операція заднім числом має історичний залишок навіть без знімка початку дня: після +10 у D−1, +3 у D−2 та +5 у D залишки за датами дорівнюють 3 / 13 / 18 до 300 секунд. Це справедливо для конкурентного й аналогічного послідовного сценаріїв. Кінець повного дня узгоджений із залишком останньої операції. За кількох рухів одного дня обчислення враховує всі попередні та наступні рухи незалежно від відбору періоду й контрагента. За +3 і +2 у D−2, +10 у D−1, +5 у D залишки операцій дорівнюють 3 / 5 / 15 / 20; відбір одного з двох контрагентів D−2 зберігає відповідно 3 або 5. Поведінка з достовірним початковим знімком і без нього однакова для однакової історії. Залишок відновлюється з достовірної опорної точки та повної історії, а не з поточного запасу на момент проведення документа.",
        "featureDbId": 139,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": []
      }
    ]
  },
  "relatedFeature": null,
  "testCases": [
    {
      "id": 1822,
      "testId": "TC-FP-HIST-API-012",
      "title": "Найраніше надходження заднім числом без знімка: послідовний контроль",
      "description": "FlyPointOperationHistoryApiTest#sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "До 300 секунд залишки 3/13/18, кінці повних днів 3/13/18 та останні операції узгоджені. Відбори зберігають залишки. Запас 18, контрольні 40 незмінні; cleanup архівує власні сутності з GET.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 788,
      "acId": "AC-08",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні точку, ресурс і постачальників. Провести +10 у D−1, JDBC підтвердити відсутність знімків; послідовно провести +3 у D−2 та +5 у D. Перечитати історію без фільтрів, за періодом та контрагентом, контрольну точку й запас. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "До 300 секунд залишки 3/13/18, кінці повних днів 3/13/18 та останні операції узгоджені. Відбори зберігають залишки. Запас 18, контрольні 40 незмінні; cleanup архівує власні сутності з GET."
        }
      ],
      "createdAt": "2026-12-16T09:55:41.296728",
      "updatedAt": "2026-12-16T09:55:41.321946"
    },
    {
      "id": 1823,
      "testId": "TC-FP-HIST-API-013",
      "title": "Кілька рухів найранішого дня без знімка та приховані фільтром сусіди",
      "description": "FlyPointOperationHistoryApiTest#multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "До 300 секунд залишки 3/5/15/20. Кінець D−2=5, D−1=15, D=20. Прихований наступний або попередній рух не спотворює відповідно 3 або 5. Лише D показує 20, запас 20, контрольна точка незмінна; cleanup підтверджений GET.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-013"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 788,
      "acId": "AC-08",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести +10 D−1, підтвердити відсутність знімків; +3 і +2 D−2 від різних постачальників, +5 D. Застосувати період D−2 та окремо кожного контрагента; також лише D. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "До 300 секунд залишки 3/5/15/20. Кінець D−2=5, D−1=15, D=20. Прихований наступний або попередній рух не спотворює відповідно 3 або 5. Лише D показує 20, запас 20, контрольна точка незмінна; cleanup підтверджений GET."
        }
      ],
      "createdAt": "2026-12-16T09:55:47.554542",
      "updatedAt": "2026-12-16T09:55:47.57185"
    },
    {
      "id": 1824,
      "testId": "TC-FP-HIST-API-014",
      "title": "Початковий знімок і кілька рухів найранішого дня з фільтрами",
      "description": "FlyPointOperationHistoryApiTest#openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "До 300 секунд залишки 3/5/15/20 і денні кінці узгоджені; кожен відбір контрагента зберігає повний баланс. Власний знімок видалений у finally з readback, локації та ресурс архівовані. Нічний cron не перевіряється.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 788,
      "acId": "AC-08",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Повторити багаторуховий сценарій API-013 із достовірним нульовим початковим знімком D−2 до першого руху. JDBC seam лише для власної пари точка/ресурс; stock_balance_at підтверджує 0. Глобальні jobs не викликати. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "До 300 секунд залишки 3/5/15/20 і денні кінці узгоджені; кожен відбір контрагента зберігає повний баланс. Власний знімок видалений у finally з readback, локації та ресурс архівовані. Нічний cron не перевіряється."
        }
      ],
      "createdAt": "2026-12-16T09:55:53.758719",
      "updatedAt": "2026-12-16T09:55:53.775002"
    },
    {
      "id": 1825,
      "testId": "TC-FP-HIST-UI-005",
      "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
      "description": "FlyPointsUiTest#earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "До 300 секунд API та UI мають 3/13/18. Денний кінець та єдина розгорнута операція кожного дня узгоджені. Відбір контрагента залишає 3, періоду D — 18. Скріншоти збережені, запас 18, cleanup підтверджений GET.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-FP-HIST-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 788,
      "acId": "AC-08",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На власній точці провести +10 D−1, +3 D−2 від іншого контрагента, +5 D. Підтвердити відсутність знімків. Відкрити картку через список, Історію операцій і розгорнути всі дні. Вибрати контрагента D−2, скинути й вибрати період 1 день. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "До 300 секунд API та UI мають 3/13/18. Денний кінець та єдина розгорнута операція кожного дня узгоджені. Відбір контрагента залишає 3, періоду D — 18. Скріншоти збережені, запас 18, cleanup підтверджений GET."
        }
      ],
      "createdAt": "2026-12-16T09:55:59.97405",
      "updatedAt": "2026-12-16T09:55:59.991633"
    },
    {
      "id": 1523,
      "testId": "TC-FP-HIST-API-004",
      "title": "Паралельні отримання зі спільним ресурсом і різними датами",
      "description": "FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Є три окремі записи, залишки 3, 13, 18 за датами, денні кінці 3/13/18 узгоджені з деталями, підсумковий запас 18, історія контрольної точки без змін. Також AC-08.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T12:04:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 642,
      "acId": "AC-05",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. JDBC підтвердити відсутність знімків. Підтвердити перекриття клієнтських викликів, зберегти стан поправок; перевірити також денні кінці. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "Є три окремі записи, залишки 3, 13, 18 за датами, денні кінці 3/13/18 узгоджені з деталями, підсумковий запас 18, історія контрольної точки без змін. Також AC-08."
        }
      ],
      "createdAt": "2026-12-07T07:53:11.212657",
      "updatedAt": "2026-12-16T09:56:06.306601"
    }
  ]
}
```

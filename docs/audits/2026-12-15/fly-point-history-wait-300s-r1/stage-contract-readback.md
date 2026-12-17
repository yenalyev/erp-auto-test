# stage contract-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 139,
    "featureId": "REQ-FLY-POINT-HISTORY",
    "title": "Історія операцій точки вильоту",
    "description": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
    "documentation": "# Історія операцій точки вильоту\n\nTCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.\n\n## Критерії приймання\n\n- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.\n- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.\n- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.\n- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.\n- **AC-07.** Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n\n## Асинхронний перерахунок і час очікування\n\nОстаннє погодження користувача 15.12.2026: час очікування збільшено з 2 до 5 хвилин. Після операцій заднім числом та сумісних паралельних рухів тести очікують узгоджені залишки історії **до 5 хвилин (300 секунд)** після завершення останньої операції сценарію. Це граничний час очікування в тестах, а не виміряна фактична затримка чи підтверджений production SLA. Сервіс поправок запускається щохвилини; очікування наступного запуску та обробка черги можуть затримувати оновлення історії. Точний час переходу від старих до правильних значень у первинному прогоні не вимірювали.\n\nОчікування реалізоване повторними GET з інтервалом до 2 секунд і завершується раніше, щойно **всі перевірювані залишки дорівнюють точним очікуваним значенням**. Наявності ненульового поля недостатньо. Якщо за 300 секунд значення не узгодилися, тест дає FAIL і зберігає останню відповідь та час очікування. Перевірки кількості рухів, дат, фізичних запасів, ізоляції й перекриття конкурентних запитів залишаються чинними.\n\nЦе правило застосовується до AC-04, залишків історії в AC-05 та AC-07. Воно не дозволяє подвійне списання або дублювання рухів і не змінює вимоги до UI-сортування. Первинні результати прогону з негайним читанням збережені як історичні докази; нове виконання публікується окремо.\n\n## Перевірки\n\n- AC-07 → `TC-FP-HIST-API-011` → `FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements`: надходження 15 у D−3, 20 у D−2, видача 7 у D−2 та 3 у D−1; денні залишки 15→28→25, повторне читання та ізоляція контрольної точки.\n- AC-07 → `TC-FP-HIST-UI-004` → `FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock`: реальна вкладка історії, 15 на початок, +20, −7, 28 на кінець; розгортання рядка й звірка проміжних залишків 35 та 28.\n\n- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.\n- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.\n- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.\n- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.\n- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.\n- AC-04 → `TC-FP-HIST-API-008` → `FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock`. Видача −4 у D−1 після надходжень +10 у D−2 і +7 у D: залишки 10 / 6 / 13; відбір D має показувати 13, отримувач має 4, контрольний ресурс не змінюється.\n- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.\n- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.\n- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.\n- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.\n\nПідтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.\n\n- AC-02 → `TC-FP-HIST-API-009` → `FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory`: надзвичайна подія безпосередньо на точці (окремо від інформаційної втрати в дорозі), списання один раз та скасування.\n- AC-02 → `TC-FP-HIST-API-010` → `FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory`: API-проведення власного PENDING FLIGHT запису після JDBC seed, одноразове списання, повторне проведення й ізоляція. Повний імпорт зовнішніх подій Файти не є предметом цього сценарію.\n",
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
      }
    ]
  },
  "relatedFeature": null,
  "testCases": [
    {
      "id": 1722,
      "testId": "TC-FP-HIST-API-011",
      "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
      "description": "FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T10:37:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 740,
      "acId": "AC-07",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 15 у D−3 та 20 у D−2, видати 7 у D−2 та 3 у D−1. Дочекатися доступності асинхронних поправок. Перечитати історію з відбором періоду та без; звірити контрольну точку. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються."
        }
      ],
      "createdAt": "2026-12-15T08:43:45.622325",
      "updatedAt": "2026-12-15T10:07:50.544023"
    },
    {
      "id": 1723,
      "testId": "TC-FP-HIST-UI-004",
      "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
      "description": "FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-FP-HIST-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T10:40:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 740,
      "acId": "AC-07",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На власній точці прийняти 15 учора, 20 сьогодні та видати 7. Відкрити картку через список точок, натиснути Історія операцій, перевірити денні колонки і розгорнути рядок сьогодні. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET."
        }
      ],
      "createdAt": "2026-12-15T08:43:51.928273",
      "updatedAt": "2026-12-15T10:07:56.880421"
    },
    {
      "id": 1521,
      "testId": "TC-FP-HIST-API-002",
      "title": "Надходження заднім числом перераховує наступні залишки",
      "description": "FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T10:36:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 641,
      "acId": "AC-04",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести +10 у D−2, +7 у D, перечитати історію, додати +5 у D−1 і повторити читання з фільтром та без нього. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін."
        }
      ],
      "createdAt": "2026-12-07T07:52:58.723406",
      "updatedAt": "2026-12-15T10:08:03.133231"
    },
    {
      "id": 1678,
      "testId": "TC-FP-HIST-API-008",
      "title": "Видача заднім числом перераховує наступні залишки",
      "description": "FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T10:36:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 641,
      "acId": "AC-04",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти +10 у D−2 і +7 у D; зберегти історію контрольного ресурсу; видати 4 у D−1 на власну іншу точку й підтвердити доставку відправником. Перечитати історію за всі дати та лише D. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний."
        }
      ],
      "createdAt": "2026-12-09T07:23:15.956862",
      "updatedAt": "2026-12-15T10:08:09.403608"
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
      "expectedResult": "Є три окремі записи, залишки 3, 13, 18 за датами, підсумковий запас 18, історія контрольної точки без змін.",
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
      "executionStatusAt": "2026-12-15T10:38:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 642,
      "acId": "AC-05",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. Підтвердити перекриття клієнтських викликів. Погоджено 15.12.2026: після останньої операції сценарію polling точних залишків історії до 300 секунд з інтервалом до 2 секунд. Ранній вихід після збігу всіх значень; таймаут або невірні залишки — FAIL. Це тестовий таймаут, не виміряна затримка і не підтверджений production SLA.",
          "expectedText": "Є три окремі записи, залишки 3, 13, 18 за датами, підсумковий запас 18, історія контрольної точки без змін."
        }
      ],
      "createdAt": "2026-12-07T07:53:11.212657",
      "updatedAt": "2026-12-15T10:08:15.68416"
    }
  ]
}
```

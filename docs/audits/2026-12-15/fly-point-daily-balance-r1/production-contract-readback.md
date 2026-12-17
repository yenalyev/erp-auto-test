# production contract-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 214,
    "featureId": "REQ-FLY-POINT-HISTORY",
    "title": "Історія операцій точки вильоту",
    "description": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
    "documentation": "# Історія операцій точки вильоту\n\nTCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.\n\n## Критерії приймання\n\n- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.\n- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.\n- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.\n- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій.\n- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені.\n- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.\n- **AC-07.** Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv.\n\n## Перевірки\n\n- AC-07 → `TC-FP-HIST-API-011` → `FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements`: надходження 15 у D−3, 20 у D−2, видача 7 у D−2 та 3 у D−1; денні залишки 15→28→25, повторне читання та ізоляція контрольної точки.\n- AC-07 → `TC-FP-HIST-UI-004` → `FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock`: реальна вкладка історії, 15 на початок, +20, −7, 28 на кінець; розгортання рядка й звірка проміжних залишків 35 та 28.\n\n- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.\n- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.\n- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.\n- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.\n- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.\n- AC-04 → `TC-FP-HIST-API-008` → `FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock`. Видача −4 у D−1 після надходжень +10 у D−2 і +7 у D: залишки 10 / 6 / 13; відбір D має показувати 13, отримувач має 4, контрольний ресурс не змінюється.\n- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.\n- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.\n- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.\n- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.\n\nПідтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.\n\n- AC-02 → `TC-FP-HIST-API-009` → `FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory`: надзвичайна подія безпосередньо на точці (окремо від інформаційної втрати в дорозі), списання один раз та скасування.\n- AC-02 → `TC-FP-HIST-API-010` → `FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory`: API-проведення власного PENDING FLIGHT запису після JDBC seed, одноразове списання, повторне проведення й ізоляція. Повний імпорт зовнішніх подій Файти не є предметом цього сценарію.\n",
    "module": "FLY",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-CREW-STOCK",
    "acceptanceCriteria": [
      {
        "id": 1136,
        "acId": "AC-01",
        "text": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": []
      },
      {
        "id": 1137,
        "acId": "AC-02",
        "text": "Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.",
        "featureDbId": 214,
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
        "id": 1138,
        "acId": "AC-03",
        "text": "Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-003",
          "TC-FP-HIST-UI-003"
        ]
      },
      {
        "id": 1139,
        "acId": "AC-04",
        "text": "Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-002",
          "TC-FP-HIST-API-008"
        ]
      },
      {
        "id": 1140,
        "acId": "AC-05",
        "text": "Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-004",
          "TC-FP-HIST-API-005"
        ]
      },
      {
        "id": 1141,
        "acId": "AC-06",
        "text": "Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": [
          "TC-FP-HIST-API-006"
        ]
      },
      {
        "id": 1195,
        "acId": "AC-07",
        "text": "Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv.",
        "featureDbId": 214,
        "featureId": "REQ-FLY-POINT-HISTORY",
        "featureTitle": "Історія операцій точки вильоту",
        "testIds": []
      }
    ]
  },
  "relatedFeature": {
    "id": 145,
    "featureId": "REQ-CREW-STOCK",
    "title": "Залишки та звіти екіпажів і точок вильоту",
    "description": "Користувач переглядає залишки, надходження і використання ресурсів екіпажів та точок вильоту з урахуванням прав доступу.",
    "documentation": "# Залишки та звіти екіпажів і точок вильоту\n\n## Як обліковуються ресурси\n\nПісля видачі ресурсів екіпажу користувач із належним доступом бачить його поточний залишок. Звіт про надходження показує видані ресурси за вибраний період. Якщо екіпаж прикріплений до точки вильоту, його ресурси обліковуються на цій точці; для екіпажу без точки залишок обліковується на самому екіпажі.\n\n## Перегляд і доступ\n\nВ аналітиці екіпажів можна знайти залишки доступних екіпажів. Архівні екіпажі приховані за замовчуванням; фільтр дозволяє показати архівні або всі екіпажі. Прямий перегляд залишків та інвентаризація екіпажу залежать від прав користувача й участі в області доступу екіпажів відповідного підрозділу. Менеджер екіпажів може переглядати й інвентаризувати доступний вільний екіпаж; власник підрозділу без відповідного права не може відкрити його пряму інвентаризацію.\n\nНа сторінці «Екіпажі → Точки вильоту» комірник підрозділу бачить картки точок і екіпажів без точки, шукає та впорядковує їх. Картка точки показує кількість екіпажів і проблеми зі списанням. Після відкриття точки доступні її залишки, історія операцій і перехід до [інвентаризації](/projects/1?feature=146). Після завантаження залишків вкладкою можна користуватися, навіть якщо інші підсумки ще завантажуються.\n\n## Критерії приймання\n\n- **AC-01:** Після видачі ресурсів екіпажу звіт про залишки показує їхню актуальну кількість.\n- **AC-02:** Звіт про надходження показує кількість ресурсів, виданих екіпажу за вибраний період.\n- **AC-03:** Для доступного вільного екіпажу кількість у звіті про залишки збігається з його фактичним залишком.\n- **AC-04:** Користувач без права прямої інвентаризації екіпажу не може відкрити її, навіть якщо працює з ресурсами підрозділу.\n- **AC-05:** Менеджер екіпажів може переглянути залишки доступного вільного екіпажу та провести їх інвентаризацію.\n- **AC-06:** Користувач без доступу до області екіпажів підрозділу не бачить залишків чужого екіпажу.\n- **AC-25:** Архівні екіпажі приховані в аналітиці за замовчуванням; фільтр дозволяє показати архівні або всі екіпажі.\n- **AC-26:** Вкладка залишків точки вильоту доступна після завантаження залишків і не блокується під час завантаження інших підсумків.\n- **AC-27:** Комірник може знайти точку або екіпаж, побачити залишки та історію операцій точки та перейти до її інвентаризації.\n\n## Примітки для перевірок\n\nУ чинних автоматизованих перевірках звіт про залишки позначений як `STOCK`, звіт про надходження — `INCOME`. Прямий перегляд інвентаризації перевіряється для ролей `CREW_MANAGER` і `OWNER_1`; відсутність доступу — для користувачів поза областю `CREWS` або без участі в ній. Звітні й прямі залишки порівнюються для одного екіпажу та ресурсу. Перевірки дашборду окремо фіксують, що завантаження коротких підсумків не утримує індикатор поверх уже завантажених залишків. Історичні технічні нотатки: [архів REQ-CREW-003](/projects/1?feature=76).",
    "module": "CREW",
    "priority": "MEDIUM",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-CREW",
    "acceptanceCriteria": [
      {
        "id": 251,
        "acId": "AC-01",
        "text": "Після видачі ресурсів екіпажу звіт про залишки показує їхню актуальну кількість.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-001",
          "TC-CREW-RBAC-003"
        ]
      },
      {
        "id": 252,
        "acId": "AC-02",
        "text": "Звіт про надходження показує кількість ресурсів, виданих екіпажу за вибраний період.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-002"
        ]
      },
      {
        "id": 253,
        "acId": "AC-03",
        "text": "Для доступного вільного екіпажу кількість у звіті про залишки збігається з його фактичним залишком.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-006"
        ]
      },
      {
        "id": 254,
        "acId": "AC-04",
        "text": "Користувач без права прямої інвентаризації екіпажу не може відкрити її, навіть якщо працює з ресурсами підрозділу.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-007"
        ]
      },
      {
        "id": 255,
        "acId": "AC-05",
        "text": "Менеджер екіпажів може переглянути залишки доступного вільного екіпажу та провести їх інвентаризацію.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-007b",
          "TC-CREW-INV-015"
        ]
      },
      {
        "id": 256,
        "acId": "AC-06",
        "text": "Користувач без доступу до області екіпажів підрозділу не бачить залишків чужого екіпажу.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-INV-008",
          "TC-CREW-INV-008b",
          "TC-CREW-RBAC-004"
        ]
      },
      {
        "id": 436,
        "acId": "AC-25",
        "text": "Архівні екіпажі приховані в аналітиці за замовчуванням; фільтр дозволяє показати архівні або всі екіпажі.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-CREW-ANL-001",
          "TC-UI-CREW-RBAC-001"
        ]
      },
      {
        "id": 444,
        "acId": "AC-26",
        "text": "Вкладка залишків точки вильоту доступна після завантаження залишків і не блокується під час завантаження інших підсумків.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-FLY-DASH-001",
          "TC-FLY-DASH-002",
          "TC-UI-FLY-LOAD-001",
          "TC-UI-FLY-LOAD-002",
          "TC-UI-FLY-LOAD-003",
          "TC-UI-FLY-LOAD-004"
        ]
      },
      {
        "id": 670,
        "acId": "AC-27",
        "text": "Комірник підрозділу може знайти точку вильоту або екіпаж без точки, побачити на картці точки кількість екіпажів і проблеми зі списанням, переглянути залишки та історію операцій точки та перейти до її інвентаризації.",
        "featureDbId": 145,
        "featureId": "REQ-CREW-STOCK",
        "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
        "testIds": [
          "TC-UI-FLY-POINTS-001",
          "TC-UI-FLY-POINTS-002",
          "TC-UI-FLY-POINTS-003",
          "TC-UI-FLY-POINTS-004",
          "TC-UI-FLY-POINTS-005",
          "TC-UI-FLY-POINTS-006"
        ]
      }
    ]
  },
  "testCases": [
    {
      "id": 2782,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1195,
      "acId": "AC-07",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 15 у D−3 та 20 у D−2, видати 7 у D−2 та 3 у D−1. Дочекатися доступності асинхронних поправок. Перечитати історію з відбором періоду та без; звірити контрольну точку.",
          "expectedText": "D−2: початок 15, надходження 20, видача 7, кінець 28; деталі мають 35 і 28. D−1: початок 28, видача 3, кінець 25. Поточний запас 25; контрольна точка незмінна. Нічний cron і production міграції цим сценарієм не перевіряються."
        }
      ],
      "createdAt": "2026-12-15T08:36:07.956299",
      "updatedAt": "2026-12-15T08:36:07.996246"
    },
    {
      "id": 2783,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1195,
      "acId": "AC-07",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На власній точці прийняти 15 учора, 20 сьогодні та видати 7. Відкрити картку через список точок, натиснути Історія операцій, перевірити денні колонки і розгорнути рядок сьогодні.",
          "expectedText": "Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET."
        }
      ],
      "createdAt": "2026-12-15T08:36:49.608499",
      "updatedAt": "2026-12-15T08:36:49.643484"
    },
    {
      "id": 1616,
      "testId": "TC-UI-FLY-POINTS-005",
      "title": "Картка точки відкриває її дані",
      "description": "FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Початковою є вкладка «Залишки». Вкладка «Історія операцій» відкривається; історія порожня, старих вкладок немає.",
      "tags": "erp-auto-test,regression",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-FLY-POINTS-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:19:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 670,
      "acId": "AC-27",
      "featureDbId": 145,
      "featureId": "REQ-CREW-STOCK",
      "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити картку порожньої точки й перейти до історії.",
          "expectedText": "Початковою є вкладка «Залишки». Вкладка «Історія операцій» відкривається; історія порожня, старих вкладок немає."
        }
      ],
      "createdAt": "2026-10-10T14:42:49.088499",
      "updatedAt": "2026-12-11T10:02:07.80711"
    },
    {
      "id": 1617,
      "testId": "TC-UI-FLY-POINTS-006",
      "title": "Таблиця залишків вибраної точки після переходу з історії",
      "description": "FlyPointsUiTest#stocksTabShowsInventoryScopedToFlyPoint. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Таблиця запасів завантажується для ID вибраної точки.",
      "tags": "erp-auto-test,regression",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-UI-FLY-POINTS-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:19:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 670,
      "acId": "AC-27",
      "featureDbId": 145,
      "featureId": "REQ-CREW-STOCK",
      "featureTitle": "Залишки та звіти екіпажів і точок вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Із вкладки історії повернутися до «Залишків».",
          "expectedText": "Таблиця запасів завантажується для ID вибраної точки."
        }
      ],
      "createdAt": "2026-10-10T14:42:56.364634",
      "updatedAt": "2026-12-11T10:02:07.857709"
    },
    {
      "id": 2664,
      "testId": "TC-FP-HIST-UI-002",
      "title": "Колонки операцій і сортування за операцією",
      "description": "FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Є дата операції, ресурс, операція, кількість по операції та залишок після операції. Сортування за операцією змінює запит і застосовується.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-FP-HIST-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:19:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1137,
      "acId": "AC-02",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити історію точки з проведеним надходженням та перевірити заголовки. Застосувати сортування за операцією.",
          "expectedText": "Є дата операції, ресурс, операція, кількість по операції та залишок після операції. Сортування за операцією змінює запит і застосовується."
        }
      ],
      "createdAt": "2026-12-07T07:52:01.157934",
      "updatedAt": "2026-12-11T09:56:56.766104"
    },
    {
      "id": 2665,
      "testId": "TC-FP-HIST-UI-003",
      "title": "Знаки, кольори, сортування, фільтри й залишок у UI",
      "description": "FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-FP-HIST-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:19:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1138,
      "acId": "AC-03",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести надходження та видачу, відкрити історію, змінити шість фільтрів і сортування за датою та ресурсом.",
          "expectedText": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю."
        }
      ],
      "createdAt": "2026-12-07T07:52:01.44933",
      "updatedAt": "2026-12-11T09:56:56.811621"
    },
    {
      "id": 2666,
      "testId": "TC-FP-HIST-API-001",
      "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
      "description": "FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1137,
      "acId": "AC-02",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести отримання 20, видати 6, оформити повну втрату 3 під час окремої видачі та зменшити запас до 10 інвентаризацією. Перечитати обидві точки.",
          "expectedText": "Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано."
        }
      ],
      "createdAt": "2026-12-07T07:52:01.682587",
      "updatedAt": "2026-12-11T09:56:56.338271"
    },
    {
      "id": 2667,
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
      "executionStatusAt": "2026-12-11T11:17:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1139,
      "acId": "AC-04",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести +10 у D−2, +7 у D, перечитати історію, додати +5 у D−1 і повторити читання з фільтром та без нього.",
          "expectedText": "У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін."
        }
      ],
      "createdAt": "2026-12-07T07:52:01.919295",
      "updatedAt": "2026-12-11T09:56:56.386945"
    },
    {
      "id": 2668,
      "testId": "TC-FP-HIST-API-003",
      "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
      "description": "FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Відбори повертають відповідні записи, контрагент працює для отримання та видачі, сортування змінює порядок груп.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1138,
      "acId": "AC-03",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести рухи двох ресурсів і перевірити API-відбори, порожні збіги та сортування за ресурсом.",
          "expectedText": "Відбори повертають відповідні записи, контрагент працює для отримання та видачі, сортування змінює порядок груп."
        }
      ],
      "createdAt": "2026-12-07T07:52:02.172011",
      "updatedAt": "2026-12-11T09:56:56.429484"
    },
    {
      "id": 2731,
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
      "executionStatusAt": "2026-12-11T11:16:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1139,
      "acId": "AC-04",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти +10 у D−2 і +7 у D; зберегти історію контрольного ресурсу; видати 4 у D−1 на власну іншу точку й підтвердити доставку відправником. Перечитати історію за всі дати та лише D.",
          "expectedText": "Дати D−2/D−1/D мають залишки 10/6/13. Видатковий рядок REMOVED OUT має кількість 4, відбір D — залишок 13. Поточні запаси 13/4; контрольний ресурс незмінний."
        }
      ],
      "createdAt": "2026-12-09T07:22:31.738999",
      "updatedAt": "2026-12-11T09:56:56.640554"
    },
    {
      "id": 2732,
      "testId": "TC-FP-HIST-API-009",
      "title": "Надзвичайна подія безпосередньо на точці та скасування",
      "description": "FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1137,
      "acId": "AC-02",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 10 на точку та 7 на контрольну. Створити надзвичайну подію на точці на 3 через POST incidents/storages. Перечитати історію, потім скасувати подію.",
          "expectedText": "Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна."
        }
      ],
      "createdAt": "2026-12-09T07:26:19.149922",
      "updatedAt": "2026-12-11T09:56:56.681612"
    },
    {
      "id": 2733,
      "testId": "TC-FP-HIST-API-010",
      "title": "Проведене списання Файти відображається в історії точки",
      "description": "FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1137,
      "acId": "AC-02",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На власних точках прийняти 10 і 7. Підготувати власний PENDING FLIGHT запис на 3 у storage_item_write_off через JDBC, провести через write-off/complete та перечитати журнал й історію. Повторити complete.",
          "expectedText": "Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти."
        }
      ],
      "createdAt": "2026-12-09T07:26:19.439006",
      "updatedAt": "2026-12-11T09:56:56.72546"
    },
    {
      "id": 2669,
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
      "executionStatusAt": "2026-12-11T11:18:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1140,
      "acId": "AC-05",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. Підтвердити перекриття клієнтських викликів.",
          "expectedText": "Є три окремі записи, залишки 3, 13, 18 за датами, підсумковий запас 18, історія контрольної точки без змін."
        }
      ],
      "createdAt": "2026-12-07T07:52:02.403652",
      "updatedAt": "2026-12-11T09:56:56.472761"
    },
    {
      "id": 2670,
      "testId": "TC-FP-HIST-API-005",
      "title": "Одночасна видача понад доступний залишок",
      "description": "FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1140,
      "acId": "AC-05",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зі спільного залишку 10 одночасно видати двічі по 7. Завершити прийняту операцію й перечитати обидві точки.",
          "expectedText": "Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі."
        }
      ],
      "createdAt": "2026-12-07T07:55:52.530222",
      "updatedAt": "2026-12-11T09:56:56.514448"
    },
    {
      "id": 2730,
      "testId": "TC-FP-HIST-API-007",
      "title": "Списання малоцінного ресурсу та скасування в історії точки",
      "description": "FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:18:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1137,
      "acId": "AC-02",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ресурс LOW_VALUE_ITEM; прийняти 10 на точку та 7 на контрольну; списати 3, перечитати історію, скасувати власне списання й повторити GET.",
          "expectedText": "Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна."
        }
      ],
      "createdAt": "2026-12-08T15:14:10.919688",
      "updatedAt": "2026-12-11T09:56:56.596342"
    },
    {
      "id": 2671,
      "testId": "TC-FP-HIST-API-006",
      "title": "Ізоляція історії за правами локацій",
      "description": "FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T11:17:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1141,
      "acId": "AC-06",
      "featureDbId": 214,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Комірником свого підрозділу запросити історію власної точки, потім точки іншого підрозділу з рухом того самого ресурсу.",
          "expectedText": "Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403."
        }
      ],
      "createdAt": "2026-12-07T07:55:52.78303",
      "updatedAt": "2026-12-11T09:56:56.554809"
    }
  ]
}
```

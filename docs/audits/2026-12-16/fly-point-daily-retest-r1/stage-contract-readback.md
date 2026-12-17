# stage contract-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 139,
    "featureId": "REQ-FLY-POINT-HISTORY",
    "title": "Історія операцій точки вильоту",
    "description": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
    "documentation": "# Історія операцій точки вильоту\n\nTCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.\n\n## Критерії приймання\n\n- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.\n- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.\n- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.\n- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.\n- **AC-07.** Для повного дня без відбору контрагента денний залишок відповідає формулі «на початок + надходження − списання / видача = на кінець». Наприклад, 15 + 20 − 7 = 28. Залишок на кінець попереднього дня є залишком на початок наступного дня; операції заднім числом перераховують зачеплені дні без зсуву на добу. У UI денні підсумки узгоджені з розгорнутими операціями та їхніми залишками. Дати визначаються за Europe/Kyiv. Погоджено 15.12.2026: для залишків історії після останньої операції сценарію застосовується тестове очікування до 300 секунд; числові очікування незмінні.\n\n- **AC-08.** Найраніша операція заднім числом має історичний залишок навіть без знімка початку дня: після +10 у D−1, +3 у D−2 та +5 у D залишки за датами дорівнюють 3 / 13 / 18 до 300 секунд. Це справедливо для конкурентного й аналогічного послідовного сценаріїв. Кінець повного дня узгоджений із залишком останньої операції. За кількох рухів одного дня обчислення враховує всі попередні та наступні рухи незалежно від відбору періоду й контрагента. За +3 і +2 у D−2, +10 у D−1, +5 у D залишки операцій дорівнюють 3 / 5 / 15 / 20; відбір одного з двох контрагентів D−2 зберігає відповідно 3 або 5. Поведінка з достовірним початковим знімком і без нього однакова для однакової історії. Залишок відновлюється з достовірної опорної точки та повної історії, а не з поточного запасу на момент проведення документа.\n\n## Асинхронний перерахунок і час очікування\n\nОстаннє погодження користувача 15.12.2026: час очікування збільшено з 2 до 5 хвилин. Після операцій заднім числом та сумісних паралельних рухів тести очікують узгоджені залишки історії **до 5 хвилин (300 секунд)** після завершення останньої операції сценарію. Це граничний час очікування в тестах, а не виміряна фактична затримка чи підтверджений production SLA. Сервіс поправок запускається щохвилини; очікування наступного запуску та обробка черги можуть затримувати оновлення історії. Точний час переходу від старих до правильних значень у первинному прогоні не вимірювали.\n\nОчікування реалізоване повторними GET з інтервалом до 2 секунд і завершується раніше, щойно **всі перевірювані залишки дорівнюють точним очікуваним значенням**. Наявності ненульового поля недостатньо. Якщо за 300 секунд значення не узгодилися, тест дає FAIL і зберігає останню відповідь та час очікування. Перевірки кількості рухів, дат, фізичних запасів, ізоляції й перекриття конкурентних запитів залишаються чинними.\n\nЦе правило застосовується до AC-04, залишків історії в AC-05 та AC-07. Воно не дозволяє подвійне списання або дублювання рухів і не змінює вимоги до UI-сортування. Первинні результати прогону з негайним читанням збережені як історичні докази; нове виконання публікується окремо.\n\n## Перевірки\n\n- AC-02, AC-07 → `TC-FP-HIST-API-015` → `FlyPointOperationHistoryApiTest#attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete`: надходження 15 учора та 20 сьогодні на власну точку, списання Файти 7 від її дочірнього екіпажу через PUT complete після ізольованого PENDING source seed. Повна історія точки без відбору контрагента має включати рух, що списав її фізичний запас: 15/+20/−7/28; деталі 35/28, контрольна точка 9 без змін. Розширення покриття наявних AC, без зміни бізнес-очікувань.\n\n- AC-08, AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`: клієнтське перекриття +3 D−2 і +5 D після +10 D−1, відсутність знімків підтверджена JDBC, залишки 3/13/18 і денні кінці.\n- AC-08, AC-04 → `TC-FP-HIST-API-012` → `FlyPointOperationHistoryApiTest#sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot`: послідовний контроль 3/13/18, динамічна окрема точка, денні кінці та API-відбори.\n- AC-08, AC-03 → `TC-FP-HIST-API-013` → `FlyPointOperationHistoryApiTest#multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters`: без знімка, два контрагенти одного дня, залишки 3/5/15/20; кожен прихований сусідній рух врахований.\n- AC-08 → `TC-FP-HIST-API-014` → `FlyPointOperationHistoryApiTest#openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent`: та сама історія з ізольованим початковим нульовим знімком до першого руху. Знімок створюється окремим тестовим JDBC seam, перевіряється `stock_balance_at`, видаляється в `finally`; глобальні jobs не викликаються. Це перевірка обчислення за наявного знімка, не тест нічного створення знімків.\n- AC-08, AC-03, AC-07 → `TC-FP-HIST-UI-005` → `FlyPointsUiTest#earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters`: реальне відкриття точки, розгортання D−2/D−1/D, денні кінці та деталі 3/13/18, відбір контрагента і періоду зі скриншотами.\n\n- AC-07 → `TC-FP-HIST-API-011` → `FlyPointOperationHistoryApiTest#dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements`: надходження 15 у D−3, 20 у D−2, видача 7 у D−2 та 3 у D−1; денні залишки 15→28→25, повторне читання та ізоляція контрольної точки.\n- AC-07 → `TC-FP-HIST-UI-004` → `FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock`: реальна вкладка історії, 15 на початок, +20, −7, 28 на кінець; розгортання рядка й звірка проміжних залишків 35 та 28.\n\n- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.\n- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.\n- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.\n- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.\n- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.\n- AC-04 → `TC-FP-HIST-API-008` → `FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock`. Видача −4 у D−1 після надходжень +10 у D−2 і +7 у D: залишки 10 / 6 / 13; відбір D має показувати 13, отримувач має 4, контрольний ресурс не змінюється.\n- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.\n- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.\n- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.\n- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.\n\nПідтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.\n\n- AC-02 → `TC-FP-HIST-API-009` → `FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory`: надзвичайна подія безпосередньо на точці (окремо від інформаційної втрати в дорозі), списання один раз та скасування.\n- AC-02 → `TC-FP-HIST-API-010` → `FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory`: API-проведення власного PENDING FLIGHT запису після JDBC seed, одноразове списання, повторне проведення й ізоляція. Повний імпорт зовнішніх подій Файти не є предметом цього сценарію.\n",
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
          "TC-FP-HIST-API-015",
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
        "testIds": [
          "TC-FP-HIST-API-012",
          "TC-FP-HIST-API-013",
          "TC-FP-HIST-API-014",
          "TC-FP-HIST-UI-005"
        ]
      }
    ]
  },
  "relatedFeature": null,
  "testCases": [
    {
      "id": 1827,
      "testId": "TC-FP-HIST-API-015",
      "title": "Списання Файти від прикріпленого екіпажу входить у повну денну історію точки",
      "description": "FlyPointOperationHistoryApiTest#attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Фізичний запас точки 28, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Власний source перевіряється close; проведений документ лишається аудитом. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-FP-HIST-API-015"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 740,
      "acId": "AC-07",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власну точку з дочірнім екіпажем, контрольну точку та ресурс. Прийняти 15 учора й 20 сьогодні на точку; підготувати власний PENDING FLIGHT запис на 7 зі storageId екіпажу та flyPointStorageId точки; провести через PUT complete (writeOffIdentifiers). Перечитати фізичні запаси й повну історію без відбору контрагента; очікувати точні залишки до 300 секунд.",
          "expectedText": "Фізичний запас точки 28, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Власний source перевіряється close; проведений документ лишається аудитом. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02."
        }
      ],
      "createdAt": "2026-12-16T10:34:51.073349",
      "updatedAt": "2026-12-16T10:34:51.121787"
    },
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:58:04",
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
      "updatedAt": "2026-12-16T10:06:35.81985"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:56:37",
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
      "updatedAt": "2026-12-16T10:06:35.860014"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:57:05",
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
      "updatedAt": "2026-12-16T10:06:35.892777"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:02:14",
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
      "updatedAt": "2026-12-16T10:06:36.051495"
    },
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
      "executionStatusAt": "2026-12-16T11:55:14",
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
      "updatedAt": "2026-12-16T10:06:35.785423"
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
      "executionStatusAt": "2026-12-16T12:01:48",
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
      "updatedAt": "2026-12-16T10:06:36.013857"
    },
    {
      "id": 1516,
      "testId": "TC-UI-FLY-POINTS-005",
      "title": "Картка точки відкриває її дані",
      "description": "FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Початковою є вкладка «Залишки». Вкладка «Історія операцій» відкривається; історія порожня, старих вкладок немає.",
      "tags": null,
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
      "executionStatusAt": "2026-12-16T12:03:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 638,
      "acId": "AC-01",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити картку порожньої точки й перейти до історії.",
          "expectedText": "Початковою є вкладка «Залишки». Вкладка «Історія операцій» відкривається; історія порожня, старих вкладок немає."
        }
      ],
      "createdAt": "2026-12-07T07:52:27.599862",
      "updatedAt": "2026-12-16T10:06:36.109826"
    },
    {
      "id": 1517,
      "testId": "TC-UI-FLY-POINTS-006",
      "title": "Таблиця залишків вибраної точки після переходу з історії",
      "description": "FlyPointsUiTest#stocksTabShowsInventoryScopedToFlyPoint. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Таблиця запасів завантажується для ID вибраної точки.",
      "tags": null,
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
      "executionStatusAt": "2026-12-16T12:03:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 638,
      "acId": "AC-01",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Із вкладки історії повернутися до «Залишків».",
          "expectedText": "Таблиця запасів завантажується для ID вибраної точки."
        }
      ],
      "createdAt": "2026-12-07T07:52:33.846162",
      "updatedAt": "2026-12-16T10:06:36.174493"
    },
    {
      "id": 1518,
      "testId": "TC-FP-HIST-UI-002",
      "title": "Денні колонки, розгорнута операція та сортування за операцією",
      "description": "FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort. docs/REQ-FLY-POINT-HISTORY.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": null,
      "testData": null,
      "expectedResult": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9. За AC-03 сортування за операцією доступне, змінює запит і застосовується. Денний формат AC-07 не скасовує сортування.",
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
      "executionStatusAt": "2026-12-16T12:07:28",
      "executionStatusComment": null,
      "acceptanceCriterionId": 639,
      "acId": "AC-02",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити історію точки з проведеним надходженням +9 та перевірити денні колонки. Розгорнути день і перевірити надходження, кількість та залишок. Застосувати сортування за операцією.",
          "expectedText": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9. За AC-03 сортування за операцією доступне, змінює запит і застосовується. Денний формат AC-07 не скасовує сортування."
        }
      ],
      "createdAt": "2026-12-07T07:52:40.082574",
      "updatedAt": "2026-12-16T10:09:04.826203"
    },
    {
      "id": 1519,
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
      "executionStatusAt": "2026-12-16T12:01:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 640,
      "acId": "AC-03",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести надходження та видачу, відкрити історію, змінити шість фільтрів і сортування за датою та ресурсом.",
          "expectedText": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю."
        }
      ],
      "createdAt": "2026-12-07T07:52:46.305778",
      "updatedAt": "2026-12-16T10:06:35.974496"
    },
    {
      "id": 1520,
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
      "executionStatusAt": "2026-12-16T11:56:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 639,
      "acId": "AC-02",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести отримання 20, видати 6, оформити повну втрату 3 під час окремої видачі та зменшити запас до 10 інвентаризацією. Перечитати обидві точки.",
          "expectedText": "Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано."
        }
      ],
      "createdAt": "2026-12-07T07:52:52.525829",
      "updatedAt": "2026-12-16T10:06:35.329389"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:54:05",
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
      "updatedAt": "2026-12-16T10:06:35.374198"
    },
    {
      "id": 1522,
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
      "executionStatusAt": "2026-12-16T11:56:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 640,
      "acId": "AC-03",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Провести рухи двох ресурсів і перевірити API-відбори, порожні збіги та сортування за ресурсом.",
          "expectedText": "Відбори повертають відповідні записи, контрагент працює для отримання та видачі, сортування змінює порядок груп."
        }
      ],
      "createdAt": "2026-12-07T07:53:04.973896",
      "updatedAt": "2026-12-16T10:06:35.416309"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:52:59",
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
      "updatedAt": "2026-12-16T10:06:35.655679"
    },
    {
      "id": 1679,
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
      "executionStatusAt": "2026-12-16T11:56:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 639,
      "acId": "AC-02",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прийняти 10 на точку та 7 на контрольну. Створити надзвичайну подію на точці на 3 через POST incidents/storages. Перечитати історію, потім скасувати подію.",
          "expectedText": "Окремий видатковий рядок надзвичайної події на 3 із залишком 7, totalOut=3. Після скасування запас 10 та лише надходження; контрольна точка незмінна."
        }
      ],
      "createdAt": "2026-12-09T07:27:07.901888",
      "updatedAt": "2026-12-16T10:06:35.701653"
    },
    {
      "id": 1680,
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
      "executionStatusAt": "2026-12-16T11:55:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 639,
      "acId": "AC-02",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На власних точках прийняти 10 і 7. Підготувати власний PENDING FLIGHT запис на 3 у storage_item_write_off через JDBC, провести через write-off/complete та перечитати журнал й історію. Повторити complete.",
          "expectedText": "Запис COMPLETED, запас точки 7, один REMOVED OUT із джерелом WRITE_OFF на 3 та залишком 7. Повторне проведення не змінює запас або історію. Контрольна точка незмінна. Перевірка починається після імпорту джерела, без виклику глобальної синхронізації Файти."
        }
      ],
      "createdAt": "2026-12-09T07:27:14.237232",
      "updatedAt": "2026-12-16T10:06:35.744983"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T12:06:50",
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
      "updatedAt": "2026-12-16T10:09:04.788988"
    },
    {
      "id": 1524,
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
      "executionStatusAt": "2026-12-16T11:55:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 642,
      "acId": "AC-05",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зі спільного залишку 10 одночасно видати двічі по 7. Завершити прийняту операцію й перечитати обидві точки.",
          "expectedText": "Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі."
        }
      ],
      "createdAt": "2026-12-07T07:57:01.762536",
      "updatedAt": "2026-12-16T10:06:35.510585"
    },
    {
      "id": 1677,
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
      "executionStatusAt": "2026-12-16T11:56:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 639,
      "acId": "AC-02",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ресурс LOW_VALUE_ITEM; прийняти 10 на точку та 7 на контрольну; списати 3, перечитати історію, скасувати власне списання й повторити GET.",
          "expectedText": "Рівно один LOW_VALUE_WRITE_OFF OUT на 3 із залишком 7; після скасування запас 10 та лише початкове надходження. Контрольна точка незмінна."
        }
      ],
      "createdAt": "2026-12-08T15:15:03.616073",
      "updatedAt": "2026-12-16T10:06:35.611866"
    },
    {
      "id": 1525,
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
      "executionStatusAt": "2026-12-16T11:56:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 643,
      "acId": "AC-06",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Комірником свого підрозділу запросити історію власної точки, потім точки іншого підрозділу з рухом того самого ресурсу.",
          "expectedText": "Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403."
        }
      ],
      "createdAt": "2026-12-07T07:57:07.993959",
      "updatedAt": "2026-12-16T10:06:35.568515"
    }
  ]
}
```

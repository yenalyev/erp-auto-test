# stage feature-before

```json
{
  "id": 139,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "title": "Історія операцій точки вильоту",
  "description": "Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.",
  "documentation": "# Історія операцій точки вильоту\n\nTCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.\n\n## Критерії приймання\n\n- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.\n- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії.\n- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.\n- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій.\n- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені.\n- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.\n\n## Перевірки\n\n- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.\n- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.\n- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.\n- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.\n- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.\n- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.\n- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.\n- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.\n- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.\n\nПідтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.\n",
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
      "text": "Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії.",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "testIds": [
        "TC-FP-HIST-API-001",
        "TC-FP-HIST-API-007",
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
      "text": "Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій.",
      "featureDbId": 139,
      "featureId": "REQ-FLY-POINT-HISTORY",
      "featureTitle": "Історія операцій точки вильоту",
      "testIds": [
        "TC-FP-HIST-API-002"
      ]
    },
    {
      "id": 642,
      "acId": "AC-05",
      "text": "Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені.",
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
    }
  ]
}
```

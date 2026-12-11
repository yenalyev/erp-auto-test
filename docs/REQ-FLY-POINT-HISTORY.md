# Історія операцій точки вильоту

TCM — `REQ-FLY-POINT-HISTORY`. Суміжний сценарій відкриття картки та перегляду залишків зберігається у `REQ-CREW-STOCK / AC-27`.

## Критерії приймання

- **AC-01.** Користувач із доступом до вибраної точки відкриває «Історію операцій» на сторінці її залишків і ресурсів. Вкладка замінює «Надходження» та «Використання». Точка без рухів має порожню історію.
- **AC-02.** Історія містить усі рухи, що змінюють запас вибраної точки. Серед них надходження, видача з точки, списання, надзвичайна подія та інвентаризаційна зміна. Один рух має один запис із датою, ресурсом, операцією, кількістю та залишком після цього руху. Вхідна кількість додатна із зеленою заливкою, вихідна від’ємна з червоною. Операції інших точок відображаються в їхній власній історії. Погоджено 08.12.2026: втрата в дорозі після вже проведеної видачі відображається як реалізовано зараз — два рядки: видача OUT та окрема інформаційна надзвичайна подія NONE. Вона показує кількість втрати й актуальний залишок, але повторно не змінює запас і не збільшує видатковий підсумок.
- **AC-03.** Доступні відбори за ресурсом, періодом, складом або точкою вильоту, відправником або отримувачем, категорією, постачальником і типом ресурсу. За замовчуванням дата від найновішої. Користувач може сортувати за датою, ресурсом та операцією.
- **AC-04.** Після внесення операції заднім числом запис відображається за датою операції. Залишок на цю дату та після наступних операцій відповідає оновленій послідовності рухів. Фільтр періоду приховує рядки поза діапазоном і зберігає правильні залишки видимих операцій.
- **AC-05.** Одночасні сумісні рухи за одним ресурсом відображаються по одному разу. Дві паралельні видачі не можуть перевищити спільний доступний залишок. Залишки після рухів, підсумковий запас та історія контрольної точки узгоджені.
- **AC-06.** Комірник читає історію точки в області доступу своєї локації. Запит до історії точки стороннього підрозділу не повертає записи.

## Перевірки

- AC-01 → `TC-UI-FLY-POINTS-005` → `FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab`.
- AC-02 → `TC-FP-HIST-API-001` → `FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint`. Знаки, кольори та залишок у UI входять також до `TC-FP-HIST-UI-003`.
- AC-02, AC-03 → `TC-FP-HIST-UI-002` → `FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort`.
- AC-03 → `TC-FP-HIST-API-003` → `FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType`. `TC-FP-HIST-UI-003` → `FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts`.
- AC-04 → `TC-FP-HIST-API-002` → `FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder`.
- AC-04 → `TC-FP-HIST-API-008` → `FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock`. Видача −4 у D−1 після надходжень +10 у D−2 і +7 у D: залишки 10 / 6 / 13; відбір D має показувати 13, отримувач має 4, контрольний ресурс не змінюється.
- AC-05 → `TC-FP-HIST-API-004` → `FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock`.
- AC-05 → `TC-FP-HIST-API-005` → `FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory`.
- AC-06 → `TC-FP-HIST-API-006` → `FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit`.
- AC-02 → `TC-FP-HIST-API-007` → `FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory`. Окреме списання малоцінного ресурсу, від'ємний напрямок, залишок та скасування з повторним GET; контрольна точка не змінюється. Цей сценарій не замінює звичайне інтеграційне списання Файти.

Підтримуваний suite `mvn test -Denv=dev -Dsuite=fly-point-operation-history` також перевіряє повернення з історії до залишків у `TC-UI-FLY-POINTS-006`.

- AC-02 → `TC-FP-HIST-API-009` → `FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory`: надзвичайна подія безпосередньо на точці (окремо від інформаційної втрати в дорозі), списання один раз та скасування.
- AC-02 → `TC-FP-HIST-API-010` → `FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory`: API-проведення власного PENDING FLIGHT запису після JDBC seed, одноразове списання, повторне проведення й ізоляція. Повний імпорт зовнішніх подій Файти не є предметом цього сценарію.

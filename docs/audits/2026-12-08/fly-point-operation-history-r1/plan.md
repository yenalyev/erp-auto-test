# Історія операцій точки — план перевірки 2026-12-08

ERP dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. Підготовка ADMIN, UI і RBAC — тимчасові актори на створених локаціях. Глобальний sweep вимкнений. Продуктовий код не змінюється.

## Заплановане покриття

- AC-01 → TC-UI-FLY-POINTS-005/006 → FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab, #stocksTabShowsInventoryScopedToFlyPoint → заплановано: порожня історія, заміна старих вкладок, перехід назад до залишків.
- AC-02 → TC-FP-HIST-API-001 → FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint → заплановано: отримання, видача, втрата, інвентаризація та ізоляція.
- AC-02 → TC-FP-HIST-API-007 → #lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory → заплановано: списання малоцінного, скасування, повторні GET і контрольна точка.
- AC-02/03 → TC-FP-HIST-UI-002/003 → FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort, #historyFiltersAndSortsRealMovementsAndShowsSignedAmounts → заплановано: колонки, знаки/кольори, залишок, шість наявних UI-відборів, скидання й сортування.
- AC-03 → TC-FP-HIST-API-003 → #historyFiltersResourcePeriodCounterpartySupplierAndType → заплановано: ресурс, період, склад-відправник/точка-отримувач, категорія, постачальник, тип, порожні збіги та API сортування.
- AC-04 → TC-FP-HIST-API-002 → #backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder → заплановано: +10 D−2, +7 D, потім +5 D−1; баланси 10/15/22; відбір D=22; контрольна точка без змін.
- AC-05 → TC-FP-HIST-API-004/005 → #simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock, #conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory → заплановано: barrier, фактичне перекриття двох клієнтських запитів, сумісні отримання і конфліктні видачі 7+7 зі спільних 10. Клієнтське перекриття не доводить одночасності транзакцій БД.
- AC-06 → TC-FP-HIST-API-006 → #keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit → заплановано: 200 власної точки, 403 сторонньої.

## Межі

Звичайне інтеграційне списання FLIGHT/Файта не має безпечного джерела тестової події без JDBC: наявний FlightWriteOffNoStockTest потребує use.database=true та seed у storage_item_write_off. Новий кейс малоцінного списання не замінює цю прогалину. Жодних чужих інтеграційних подій не використано. Повноту всіх можливих джерел рухів не буде оголошено за цими сценаріями.

## Свіжість коду

- Backend https://forgejo.faita.army/CandyShop/candyshop-backend.git: codex/planerka HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; дерево має локальні зміни. Fetch відхилено через прострочені/невірні credentials. Прочитано наявний forgejo/develop 0684b95b6710939be94cd771be1fcbb7647b52c5; це не підтверджений новим fetch SHA. Локальна develop eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a: 0 власних, 405 відсутніх комітів відносно ref. Checkout не змінено.
- Frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git: codex/planerka HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; дерево має локальні зміни. Fetch успішний; отримано й прочитано forgejo/develop e37a719497e0212d0f1805b6521f1d4abd10cb96. Локальна develop 3d7bbc089eb320b8918e7a43f79492023f13a836: 0 власних, 513 відсутніх комітів. Checkout не змінено.

SHA розгортання dev не встановлено; висновки щодо стенду — лише з фактичного прогону. Реальний payload списання: useLowValueWriteOff.ts#submit: storageId/date/reason/comment/assets[{resourceId,amount}] без вибраних партій.

## Уточнення в цьому чаті

08.12.2026 користувач на питання про втрату в дорозі відповів «як зараз реалізовано». AC-02 уточнено: видача OUT і окрема подія втрати NONE, totalOut без повторного списання. Збережено попередні результати r2 із попереднім очікуванням; вони не є актуальним висновком про надзвичайну подію. Фінальний r3 перевіряє погоджену модель.

## Остаточна ізоляція UI

Під час перевірки helpers знайдено LocationProfileFixture.create, який резолвив pooled parent. У FlyPointsUiTest цей виклик замінено на StorageFixture.createRootStorage та LocationProfileFixture.buildRequest з отриманим root ID. Root, батальйон, точки та екіпажі включено до повторних GET-перевірок архівації. Новий r4 перевіряє підтримуваний feature suite; framework повторюється після цієї зміни.

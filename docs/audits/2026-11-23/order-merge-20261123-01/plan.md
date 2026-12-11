# Об’єднання замовлень — план нового прогону 23.11.2026

ERP dev: https://dev.cukerochka.sbs; API /server. Preflight frontend 200, users/me 401 без сесії. Stage TCM http://localhost:18100 і production TCM http://tcm.local доступні (200 login). Конектори мають застарілі 8100/tcm.lab, використовується AI API актуальних адрес.

Контракт: вихідний запит та існуюча REQ-ORD-MERGE зі збереженим уточненням активних станів. Нові припущення щодо бізнес-очікувань не вводяться. Тестові активи розширюються, SUT не змінюється. Власні динамічні локації, користувачі, ресурси; sweep вимкнений.

## AC → TC → автотест → запланована перевірка

Усі методи у OrderMergeTest, зареєстрованому в order-merge/orders/ui/regression.

- AC-01 → API-001/002/005/011, UI-004 → adminMergesQuantitiesAndCommentsAndRejectsReplay / handlerLocationHeadCanMerge / readOnlyActorCannotMerge / handlerHeadCannotMergeOutsideGrantedLocation / handlerHeadSeesMergeControls → заплановано: ролі та ізоляція локацій.
- AC-02 → API-009/010, UI-001/005/006 → inProgressOrdersCanBeMerged / readyOrdersCanBeMerged / selectionThresholdTooltipAndHelp / inProgressRowsRemainSelectable / readyRowsRemainSelectable → заплановано: NEW, IN_PROGRESS, READY. IN_DELIVERY не покривається цими сценаріями; окремий flow доставки відсутній.
- AC-03 → API-004, UI-001 → fewerThanTwoDistinctOrdersAreRejected / selectionThresholdTooltipAndHelp → заплановано: 0/1/2, дубль ID, deselect, точний hover tooltip.
- AC-04 → API-003/008, UI-003 → differentRequestersAreRejectedAtomically / differentDestinationsAreRejectedAtomically / uiDifferentRequestersShowErrorWithoutMutation → заплановано: обидві відмови без мутації.
- AC-05/06 → API-001, UI-002 → adminMergesQuantitiesAndCommentsAndRejectsReplay / uiMergePersistsCommentsAndQuantities → заплановано: один результат, суми, коментарі з автором/часом, повторний GET, UI відкриття, replay, контроль і stock.
- AC-07 → UI-001/007 → selectionThresholdTooltipAndHelp / helpDoesNotExcludeAuthorizedHandlerHead → заплановано: довідка доступна й узгоджена з ролями.
- AC-08 → API-006/007 → concurrentSameSourcesCreateOneMergedOrder / concurrentDisjointPairsRemainIsolated → заплановано: конфліктні та сумісні barrier-запити. Ризик подвійного споживання джерел; процедура concurrency прочитана. Інтервали доводять client overlap, не перекриття транзакцій БД.

Суміжна регресія: заборона replay/невалідного merge, незмінність контрольних orders/stock та cleanup. Повна ERP-регресія не запускається. Після зміни Java — framework suite з RegressionSuiteCompletenessTest.

## Уточнення користувача23.11.2026

Після початку доставки об’єднання заборонене. NEW/IN_PROGRESS/READY залишаються в позитивному scope; IN_DELIVERY — негативний scope. Додано TC-ORD-MERGE-UI-008 → deliveryStartedCannotMergeThroughApiOrUi, окремий фактичний прогін02. Заплановано реальні READY/pack/receive на власну B, API400/409 без мутації parcel/orders/stock, UI без checkbox для доставки. Cleanup завершує лише власну доставку та обнуляє власний stock. Початкові18 тестів прогону01 виконуються на початковій збірці; нове очікування їх не змінює.

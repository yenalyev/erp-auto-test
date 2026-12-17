# Завершення перевірки REQ-EQU-SREQ

Запит користувача: завершити фільтри й масові дії, події сповіщень та зміну власника при переміщенні. ERP dev; production ERP не тестується. Контракт незалежного запиту/рішення на одиницю чинний.

| AC | Запланований TC → метод | Доказ і очікування |
|---|---|---|
| AC-08 | UI-008 → freeFiltersSearchLocationCategoryAndResetShowExactIds | Реальні name/inventory/SN/location/category/reset, точні DOM ID та незмінність даних. |
| AC-08/09/10 | UI-009 → bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService | Масові hide/restore/claim; особистий count, opacity, B та контроль. |
| AC-06/07 | UI-010 → requestTabsAndBulkDecisionsPreserveIndependentStatuses | Нові/Розглянуті/Усі, bulk accept/reject, точні індивідуальні статуси. |
| AC-08 | UI-011 → rejectInRequestOpensCorrectRequestAndPersistsReason | «Відхилити в запиті», правильна картка, причина й GET. |
| AC-10 | UI-012 → serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations | Власне+позначене, all/stock/issued/repair/location/category/model/inventory/reset. |
| AC-12 | UI-013 → dashboardNewRequestCounterNavigationAndAttentionCards | Counter, навігація й картки «Потребує уваги». |
| AC-12 | API-015 → cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService | new/cancel двом користувачам A; не creator/B. |
| AC-12 | API-016 → acceptAndRejectNotifyLocationAndPreserveSiblingRequests | Події accept/reject creator, не A/B; незалежність контролю. |
| AC-12 | API-017 → directHideRestoreClaimAndUnmarkCreateNoNotifications | Відсутність зайвих сповіщень без запиту, реальне зняття за явним grant. |
| AC-12 | API-018 → claimFromRequestNotifiesLocationWithoutAffectingSibling | Спеціальне сповіщення «Моє» із запиту. |
| AC-12 | UI-014 → realBellNavigationAndColleagueInvalidationRequireActualDeliveries | Реальні доставка/перехід/read/інвалідація колеги; без підміни повідомлень. |
| AC-11 | API-019 → transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA | Умовний контракт «переміщено І B стала власником»: send/receive зі збереженим GET, потім явна зміна власника B. A більше не обліковує одиницю, B обліковує; старий актор A не змінює B. Саме отримання не прирівнюється до зміни власника без уточнення. |
| AC-11 | API-020 → administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment | Позитив ADMIN free та відповідна A; GET і cleanup. |
| AC-14 | API-021 → mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects | Застарілий змішаний bulk snapshot не дає часткового запису. |

Усі TC мають префікс `TC-EQU-SREQ-`; нові методи додаються в існуючі класи підтримуваного suite `equipment-service-requests`, група `equipment-service-completion`. Після Java змін — framework і RegressionSuiteCompletenessTest. Результати кожного нового виконання публікуються окремо в обидва TCM.

Свіжість коду: fetch обох Forgejo URL відхилено через Authentication failed; незмінні dirty working trees не перемикались. Прочитано кешовані refs: backend `3a7351663a3a5d83e8066a1ad18fc08bbe2e0176`, frontend `7dcd16e0fed1d145671253ff2188378ebc8f2cf5`. Це не доводить свіжість чи версію розгортання dev.

Конкурентні create/claim і сумісна генерація номерів покриті минулими API-007/013. Нові масові UI сценарії перевіряють точні зміни та сусідню ізоляцію; destructive browser notification pulls накопичуються, щоб читання не втрачало попередню доставку.

Уточнення користувача: відповідальна служба може змінитися без переміщення. API-019 у completion-r6 спершу перевіряє A → B на тій самій локації: фізичні поля незмінні, A виключає одиницю, B включає, старий актор A не повертає позначку. Потім незалежно перевіряється send/receive + явна зміна B. Автоматична зміна служби лише від receipt не є погодженою вимогою.

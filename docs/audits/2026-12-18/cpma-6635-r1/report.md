# CPMA-6635 — результати 18.12.2026

## Підтверджено користувачем 18.12.2026: фільтр без категорії

Користувач прямо підтвердив фізичну область фільтра. Фільтр «без категорії» служби A містить усе майно, що належить A (власне та позначене A) і не має категорії служби, незалежно від фізичної локації. Майно інших служб і майно без служби не включається. Автоматичний storageIds=A не повинен виключати віддалене майно A.

UI-016 лишається підтвердженим дефектом за збереженими доказами: 4524 і 4525 обидві мають serviceId A=19703 та serviceCategory=null, тому повинні відображатися обидві; відсутність 4524 не пояснюється виключенням іншої служби або майна без служби. Нового ERP-прогону не було; фактичний FAIL, ID кейсу, автоматизація та історія збережені. Після виправлення потрібні bulk select → category → save → GET та перевірка виключення B/майна без служби. Поточні відкриті групи: UI-014 (дзвіночок без polling) та UI-016 (фільтр категорії). Прийняті тексти сповіщень більше не є продуктовим дефектом.



## Уточнення користувача 18.12.2026: тексти сповіщень
Користувач прийняв поточні формулювання сповіщень. Новий запит: заголовок «🆕 Новий запит №N: <назва майна>», опис «<Локація> просить закріпити майно за службою <служба>». Прийняття, у тому числі Моє з адресованого запиту: заголовок «✅ Запит №N прийнято: <назва майна>», опис «Служба <служба> прийняла майно». Відхилення: заголовок «❌ Запит №N відхилено: <назва майна>», опис «Служба <служба> відхилила запит: <причина>». Окремий агрегований текст «розглянула запит: прийнято X, відхилено Y» і формулювання «просить позначити» не вимагаються. Правила доставки, адресатів, виключення ініціатора, переходів, прочитання та неактуальності повідомлень не скасовані.

Попередні FAIL TC-EQU-SREQ-API-015/016 через текст класифіковані як історичні за попереднім контрактом, а не поточні продуктові дефекти. Фактичні статуси, час, докази та прогони збережені без перетворення на PASS. Цей запит стосується документації; новий ERP-прогін не виконувався. У Java залишилися попередні текстові assert; їх слід привести до нового контракту перед наступним прогоном, не оголошуючи такий прогін виконаним. UI-014 про відсутній polling дзвіночка лишається окремою невідповідністю. Користувач підтвердив: усе майно A без категорії незалежно від фізичної локації; попередній FAIL UI-016 залишається підтвердженим дефектом.

Документ: docs/audits/2026-12-18/cpma-6635-contract-clarification-r1/report.md.



ERP **dev**: **32 PASS / 4 FAIL / 0 SKIP** за останнім фактичним виконанням кожного з 36 активних кейсів. Це зведення кількох прогонів, а не результат одного suite.

Користувач підтвердив уточнення 16–17.12: окремий запит на одиницю та SUPERSEDED із причиною. Production ERP не тестувалася. UI: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server.

## Виконання та помилки передумов

| Прогін | PASS / FAIL / SKIP | Configuration failures | Cleanup failures |
|---|---|---|---|
| [independent-r1](independent-r1-results.md) | 0 / 0 / 24 | 48 | 24 |
| [independent-r2](independent-r2-results.md) | 19 / 5 / 0 | 0 | 0 |
| [contract-r1](contract-r1-results.md) | 12 / 1 / 0 | 0 | 0 |
| [rbac-ui-r1](rbac-ui-r1-results.md) | 2 / 1 / 0 | 0 | 0 |
| [notification-r1](notification-r1-results.md) | 2 / 2 / 0 | 0 | 0 |
| [scope-r1](scope-r1-results.md) | 2 / 0 / 0 | 0 | 0 |
| [bell-r1](bell-r1-results.md) | 0 / 1 / 0 | 0 | 0 |
| [adjacent-r1](adjacent-r1-results.md) | 8 / 1 / 0 | 0 | 0 |
| [adjacent-r2](adjacent-r2-results.md) | 1 / 0 / 0 | 0 | 0 |

Початковий independent-r1 заблокований DNS sandbox до створення даних; його SKIP/configuration failures збережено. 403 у першому API-020 — неповна передумова (не було equipment.service.write-off A). Перші API-016/018 використовували creator permission замість бізнес-ролі location-head. Ці помилки виправлені й перевірені окремими прогонами; історичні FAIL не приховано.

## AC → TC → метод → результат і доказ

| AC | TC та фактичний результат | Оцінка |
|---|---|---|
| AC-01 | [API-001: PASS](contract-r1-results.md); [UI-001: PASS](contract-r1-results.md) | PASS перевірених сценаріїв |
| AC-02 | [UI-002: PASS](scope-r1-results.md); [API-005: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-03 | [UI-004: PASS](contract-r1-results.md); [UI-015: PASS](contract-r1-results.md) | PASS перевірених сценаріїв |
| AC-04 | [API-007: PASS](independent-r2-results.md); [API-013: PASS](independent-r2-results.md); [API-021: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-05 | [API-003: PASS](independent-r2-results.md); [UI-005: PASS](contract-r1-results.md) | PASS перевірених сценаріїв |
| AC-06 | [API-003: PASS](independent-r2-results.md); [UI-006: PASS](contract-r1-results.md); [UI-011: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-07 | [API-008: PASS](independent-r2-results.md); [API-014: PASS](contract-r1-results.md); [UI-010: PASS](contract-r1-results.md) | PASS перевірених сценаріїв |
| AC-08 | [API-004: PASS](independent-r2-results.md); [UI-003: PASS](independent-r2-results.md); [UI-008: PASS](independent-r2-results.md); [UI-009: PASS](independent-r2-results.md); [UI-011: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-09 | [API-004: PASS](independent-r2-results.md); [API-017: PASS](notification-r1-results.md); [UI-003: PASS](independent-r2-results.md); [UI-009: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-10 | [API-011: PASS](independent-r2-results.md); [API-012: PASS](independent-r2-results.md); [UI-007: PASS](contract-r1-results.md); [UI-012: PASS](independent-r2-results.md); [UI-015: PASS](contract-r1-results.md); [UI-016: FAIL](rbac-ui-r1-results.md) | FAIL / часткове виконання очікувань |
| AC-11 | [API-010: PASS](rbac-ui-r1-results.md); [API-019: PASS](independent-r2-results.md); [API-020: PASS](rbac-ui-r1-results.md) | PASS перевірених сценаріїв |
| AC-12 | [API-009: PASS](independent-r2-results.md); [API-015: FAIL](notification-r1-results.md); [API-016: FAIL](notification-r1-results.md); [API-017: PASS](notification-r1-results.md); [API-018: PASS](notification-r1-results.md); [UI-013: PASS](contract-r1-results.md); [UI-014: FAIL](bell-r1-results.md) | FAIL / часткове виконання очікувань |
| AC-13 | [API-006: PASS](scope-r1-results.md); [API-010: PASS](rbac-ui-r1-results.md); [API-011: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |
| AC-14 | [API-005: PASS](independent-r2-results.md); [API-007: PASS](independent-r2-results.md); [API-013: PASS](independent-r2-results.md); [API-014: PASS](contract-r1-results.md); [API-021: PASS](independent-r2-results.md) | PASS перевірених сценаріїв |

Нижче кожен TC прив’язаний до конкретного Java-методу та фактичного прогону. Наявність TC не замінює виконання. AC-12 оцінюється окремо за доставкою, текстом, навігацією, read/invalidation та відсутністю зайвих подій; один PASS не є оцінкою всіх його підпунктів.

| TC | Метод | Результат і доказ |
|---|---|---|
| TC-EQU-SREQ-API-001 | [EquipmentServiceRequestApiTest#threeUnitsCreateThreeIndependentRequests](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-API-003 | [EquipmentServiceRequestApiTest#cancelRejectResendAndAcceptPersist](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-004 | [EquipmentServiceRequestApiTest#notMineIsPrivateAndClaimChangesOnlyService](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-005 | [EquipmentServiceRequestApiTest#stalePreviewAndDecisionCannotPartiallyPersist](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-006 | [EquipmentServiceRequestApiTest#scopedRolesCannotCrossLocationOrService](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / scope-r1](scope-r1-results.md) |
| TC-EQU-SREQ-API-007 | [EquipmentServiceRequestApiTest#concurrentRequestsAndClaimsHaveOneWinner](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-008 | [EquipmentServiceRequestApiTest#claimAcceptsRequestAndHideCannotBypassRejectionReason](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-009 | [EquipmentServiceRequestApiTest#newRequestNotifiesEveryServiceWorkspaceUser](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-010 | [EquipmentServiceRequestApiTest#locationEditorCannotWriteOffFreeOrMarkedEquipment](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / rbac-ui-r1](rbac-ui-r1-results.md) |
| TC-EQU-SREQ-API-011 | [EquipmentServiceRequestApiTest#onlyMarkingServiceCanRemoveItsMark](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-012 | [EquipmentServiceRequestApiTest#markedEquipmentCountsInServiceDashboardAndLocationFilters](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-013 | [EquipmentServiceRequestApiTest#concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-014 | [EquipmentServiceRequestApiTest#otherServiceClaimSupersedesRequestWithTakingServiceReason](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-API-015 | [EquipmentServiceRequestApiTest#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [FAIL / notification-r1](notification-r1-results.md) |
| TC-EQU-SREQ-API-016 | [EquipmentServiceRequestApiTest#acceptAndRejectNotifyLocationAndPreserveSiblingRequests](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [FAIL / notification-r1](notification-r1-results.md) |
| TC-EQU-SREQ-API-017 | [EquipmentServiceRequestApiTest#directHideRestoreClaimAndUnmarkCreateNoNotifications](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / notification-r1](notification-r1-results.md) |
| TC-EQU-SREQ-API-018 | [EquipmentServiceRequestApiTest#claimFromRequestNotifiesLocationWithoutAffectingSibling](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / notification-r1](notification-r1-results.md) |
| TC-EQU-SREQ-API-019 | [EquipmentServiceRequestApiTest#transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-API-020 | [EquipmentServiceRequestApiTest#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / rbac-ui-r1](rbac-ui-r1-results.md) |
| TC-EQU-SREQ-API-021 | [EquipmentServiceRequestApiTest#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-001 | [EquipmentServiceRequestUiTest#bulkEditCreatesIndependentRequestsWithoutNavigation](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-002 | [EquipmentServiceRequestUiTest#eligibilityAndNoChangePreserveExistingRequests](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / scope-r1](scope-r1-results.md) |
| TC-EQU-SREQ-UI-003 | [EquipmentServiceRequestUiTest#freeEquipmentHideRestoreAndClaimThroughUi](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-004 | [EquipmentServiceRequestUiTest#previousRejectionWarningDoesNotBlockResend](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-005 | [EquipmentServiceRequestUiTest#cancelledRequestShowsCancelledStatusAndNoDecisions](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-006 | [EquipmentServiceRequestUiTest#rejectionRequiresReasonAndLocationShowsIt](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-007 | [EquipmentServiceRequestUiTest#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-008 | [EquipmentServiceRequestUiTest#freeFiltersSearchLocationCategoryAndResetShowExactIds](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-009 | [EquipmentServiceRequestUiTest#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-010 | [EquipmentServiceRequestUiTest#requestTabsAndBulkDecisionsPreserveIndependentStatuses](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-011 | [EquipmentServiceRequestUiTest#rejectInRequestOpensCorrectRequestAndPersistsReason](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-012 | [EquipmentServiceRequestUiTest#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / independent-r2](independent-r2-results.md) |
| TC-EQU-SREQ-UI-013 | [EquipmentServiceRequestUiTest#dashboardAggregateNewRequestBlockOpensExactRequestList](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-014 | [EquipmentServiceRequestUiTest#realBellNavigationAndColleagueInvalidationRequireActualDeliveries](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [FAIL / bell-r1](bell-r1-results.md) |
| TC-EQU-SREQ-UI-015 | [EquipmentServiceRequestUiTest#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [PASS / contract-r1](contract-r1-results.md) |
| TC-EQU-SREQ-UI-016 | [EquipmentServiceRequestUiTest#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) | [FAIL / rbac-ui-r1](rbac-ui-r1-results.md) |

## Межі та джерела

API-002 («не знаю яка служба» / надсилання всім) DEPRECATED за раніше погодженим відкладенням, не SKIP цього запуску. Спільні На розгляді/Частково, агрегатне збереження, порівняння категорій, обов’язкові окремі пояснення скасування/порожньої причини замінено уточненнями 16–17.12. Авторизована служба у позитивному списанні має нове окреме право equipment.service.write-off; UI-категоризація перевірена також з equipment.service.update лише на службі, без update фізичної локації.

Конкурентні create/create, claim A/B і сумісні create перевіряють HTTP overlap, persisted GET, унікальність та контроль. HTTP overlap не доводить перекриття транзакцій БД. Повна ERP-регресія не запускалася; суміжна регресія — equipment-bulk-edit.

[Forgejo URL/гілки/SHA/fetch](source-revisions.md): обидва fetch відхилені Authentication failed. Dirty SUT дерева не змінювалися; прочитано cached forgejo/develop, свіжість і SHA dev deployment не підтверджені. Прототип Claude недоступний через web і не використаний як доказ.

[Покажчик скріншотів і доказів](evidence-index.md). [План](plan.md). Стан cleanup, точний перелік дефектів, framework та readback TCM наведено у final-verification.md.

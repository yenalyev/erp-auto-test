# Прив’язки імпрувів до чинних AC, TC та автотестів

Первинний REQ всіх кейсів — REQ-EQU-SREQ. Класифікація не змінює case ID, AC ID, automation ID, метод чи фактичний результат.

## IMP-EQU-SREQ-LIFECYCLE

| TC | Вихідний AC | Обсяг | Останній результат | Production | Stage |
|---|---|---|---|---|---|
| TC-EQU-SREQ-API-010 | AC-11 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2913) | [кейс](http://localhost:18100/test-cases/1847) |
| TC-EQU-SREQ-API-009 | AC-12 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2912) | [кейс](http://localhost:18100/test-cases/1846) |
| TC-EQU-SREQ-API-015 | AC-12 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2928) | [кейс](http://localhost:18100/test-cases/1862) |
| TC-EQU-SREQ-API-016 | AC-12 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2929) | [кейс](http://localhost:18100/test-cases/1863) |
| TC-EQU-SREQ-API-018 | AC-12 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2931) | [кейс](http://localhost:18100/test-cases/1865) |
| TC-EQU-SREQ-UI-014 | AC-12 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2940) | [кейс](http://localhost:18100/test-cases/1874) |
| TC-EQU-SREQ-API-014 | AC-14 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2926) | [кейс](http://localhost:18100/test-cases/1860) |
| TC-EQU-SREQ-API-017 | AC-12 | Суміжна регресія | PASS | [кейс](http://tcm.local/test-cases/2930) | [кейс](http://localhost:18100/test-cases/1864) |
| TC-EQU-SREQ-API-020 | AC-11 | Суміжна регресія | PASS | [кейс](http://tcm.local/test-cases/2932) | [кейс](http://localhost:18100/test-cases/1866) |

Автотести (методи збережені):

- TC-EQU-SREQ-API-010 → [locationEditorCannotWriteOffFreeOrMarkedEquipment](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → role-r1/FAIL.
- TC-EQU-SREQ-API-009 → [newRequestNotifiesEveryServiceWorkspaceUser](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → r2/FAIL.
- TC-EQU-SREQ-API-015 → [cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → completion-r1/FAIL.
- TC-EQU-SREQ-API-016 → [acceptAndRejectNotifyLocationAndPreserveSiblingRequests](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → completion-r1/FAIL.
- TC-EQU-SREQ-API-018 → [claimFromRequestNotifiesLocationWithoutAffectingSibling](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → completion-r1/FAIL.
- TC-EQU-SREQ-UI-014 → [realBellNavigationAndColleagueInvalidationRequireActualDeliveries](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) → completion-r1/FAIL.
- TC-EQU-SREQ-API-014 → [otherServiceClaimSupersedesRequestWithTakingServiceReason](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → contract-r1/FAIL.
- TC-EQU-SREQ-API-017 → [directHideRestoreClaimAndUnmarkCreateNoNotifications](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → completion-r1/PASS.
- TC-EQU-SREQ-API-020 → [administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java) → role-r1/PASS.

## IMP-EQU-SREQ-REMOTE-CATEGORY

| TC | Вихідний AC | Обсяг | Останній результат | Production | Stage |
|---|---|---|---|---|---|
| TC-EQU-SREQ-UI-016 | AC-10 | Основний | FAIL | [кейс](http://tcm.local/test-cases/2961) | [кейс](http://localhost:18100/test-cases/1895) |
| TC-EQU-SREQ-UI-015 | AC-10 | Суміжна регресія | PASS | [кейс](http://tcm.local/test-cases/2959) | [кейс](http://localhost:18100/test-cases/1893) |

Автотести (методи збережені):

- TC-EQU-SREQ-UI-016 → [remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) → remote-category-ui-r1/FAIL.
- TC-EQU-SREQ-UI-015 → [acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker](C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java) → marking-r2/PASS.


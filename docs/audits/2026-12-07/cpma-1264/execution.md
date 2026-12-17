# CPMA-1264 — докази виконання на dev

## Форма й app-config — повторний прогін

TestNG — 7 PASS, 1 FAIL, 0 SKIP.
[Результати TestNG](../../../../target/cpma-1264-request-20261207-r2/surefire-reports/testng-results.xml)

Конфігураційні збої — 0.

Cleanup та перевірки ізоляції.

- `cleanupOwnedLocations` — 1, PASS.
- `verifyIsolation` — 7, PASS.

- `TC-INV-REMOVE-RES-API-002` — **PASS**. `[TC-INV-REMOVE-RES-API-002] inventoryResourceSelectionFlagIsAbsent`.

  **Inventory flag lookup** — `canSubmitResources present: false`.

- `TC-INV-HELP-UI-001` — **PASS**. `[TC-INV-HELP-UI-001] helpShowsReasons`.
- `TC-INV-HELP-UI-006` — **PASS**. `[TC-INV-HELP-UI-006] requestValidationAndPersistence`.
- `TC-INV-REMOVE-RES-UI-001` — **PASS**. `[TC-INV-REMOVE-RES-UI-001] requestFormHasNoResourceSelection`.
- `TC-INV-HELP-UI-004` — **FAIL**. `[TC-INV-HELP-UI-004] typedReasonControlsExampleWithoutChangingDraft`.

  ```text
  Locator expected to have attribute 'data-state': selected
  Received: <element(s) not found>
  
  Call log:
    - Locator.expect with timeout 5000ms
    - waiting for locator("internal:attr=[data-testid=\"inventory-request-reason-row-0\"]")
  ```

- `TC-INV-HELP-UI-005` — **PASS**. `[TC-INV-HELP-UI-005] helpPreservesDraftAndCancelIsReadOnly`.
- `TC-INV-HELP-UI-002` — **PASS**. `[TC-INV-HELP-UI-002] helpShowsRequestGuidance`.
- `TC-INV-HELP-UI-003` — **PASS**. `[TC-INV-HELP-UI-003] helpShowsAdditionalReasonExamples`.

- [TC-INV-HELP-UI-006 — valid request](evidence/TC-INV-HELP-UI-006-0.png)
- [TC-INV-HELP-UI-006 - final state](evidence/TC-INV-HELP-UI-006-1.png)
- [TC-INV-REMOVE-RES-UI-001 — порожня форма](evidence/TC-INV-REMOVE-RES-UI-001-0.png)
- [TC-INV-REMOVE-RES-UI-001 — заповнена форма](evidence/TC-INV-REMOVE-RES-UI-001-1.png)
- [TC-INV-REMOVE-RES-UI-001 - final state](evidence/TC-INV-REMOVE-RES-UI-001-2.png)
- [TC-INV-HELP-UI-004 - failure](evidence/TC-INV-HELP-UI-004-0.png)

Власні локації форми — [15093 inv-help-root-loc_1796629599569_T1, 15094 inv-help-subject-loc_1796629604640_T1, 15095 inv-help-control-loc_1796629605202_T1].

## Форма й app-config — початковий прогін з помилковим ключем

TestNG — 6 PASS, 2 FAIL, 0 SKIP.
[Результати TestNG](../../../../target/cpma-1264-request-20261207-r1/surefire-reports/testng-results.xml)

Конфігураційні збої — 0.

Cleanup та перевірки ізоляції.

- `cleanupOwnedLocations` — 1, PASS.
- `verifyIsolation` — 7, PASS.

- `TC-INV-HELP-UI-002` — **PASS**. `[TC-INV-HELP-UI-002] helpShowsRequestGuidance`.
- `TC-INV-HELP-UI-006` — **PASS**. `[TC-INV-HELP-UI-006] requestValidationAndPersistence`.
- `TC-INV-HELP-UI-004` — **FAIL**. `[TC-INV-HELP-UI-004] typedReasonControlsExampleWithoutChangingDraft`.

  ```text
  Locator expected to have attribute 'data-state': selected
  Received: <element(s) not found>
  
  Call log:
    - Locator.expect with timeout 5000ms
    - waiting for locator("internal:attr=[data-testid=\"inventory-request-reason-row-0\"]")
  ```

- `TC-INV-REMOVE-RES-UI-001` — **PASS**. `[TC-INV-REMOVE-RES-UI-001] requestFormHasNoResourceSelection`.
- `TC-INV-HELP-UI-005` — **PASS**. `[TC-INV-HELP-UI-005] helpPreservesDraftAndCancelIsReadOnly`.
- `TC-INV-REMOVE-RES-API-002` — **FAIL**. `[TC-INV-REMOVE-RES-API-002] resourceChangeRequestsFlagIsRemoved`.

  ```text
  [Global feature flag names] 
  Expecting
    ["resource_change_requests", "order_merge", "equipment_kits"]
  not to contain
    ["resource_change_requests"]
  but found
    ["resource_change_requests"]
  ```


  **Global feature flag names** — `[resource_change_requests, order_merge, equipment_kits]`.

- `TC-INV-HELP-UI-003` — **PASS**. `[TC-INV-HELP-UI-003] helpShowsAdditionalReasonExamples`.
- `TC-INV-HELP-UI-001` — **PASS**. `[TC-INV-HELP-UI-001] helpShowsReasons`.

- [TC-INV-HELP-UI-006 — valid request](evidence/TC-INV-HELP-UI-006-0-r1.png)
- [TC-INV-HELP-UI-006 - final state](evidence/TC-INV-HELP-UI-006-1-r1.png)
- [TC-INV-HELP-UI-004 - failure](evidence/TC-INV-HELP-UI-004-0-r1.png)
- [TC-INV-REMOVE-RES-UI-001 — порожня форма](evidence/TC-INV-REMOVE-RES-UI-001-0-r1.png)
- [TC-INV-REMOVE-RES-UI-001 — заповнена форма](evidence/TC-INV-REMOVE-RES-UI-001-1-r1.png)
- [TC-INV-REMOVE-RES-UI-001 - final state](evidence/TC-INV-REMOVE-RES-UI-001-2-r1.png)

Власні локації форми — [15067 inv-help-root-loc_1796628981437_T1, 15068 inv-help-subject-loc_1796628986061_T1, 15069 inv-help-control-loc_1796628986509_T1].

## Історія й колишні маршрути

TestNG — 13 PASS, 0 FAIL, 0 SKIP.
[Результати TestNG](../../../../target/cpma-1264-history-20261207-r1/surefire-reports/testng-results.xml)

Конфігураційні збої — 0.

Cleanup та перевірки ізоляції.

- `cleanup` — 8, PASS.

- `TC-INV-COMMENTS-UI-007` — **PASS**. `[TC-INV-COMMENTS-UI-007] stockOpensTheSameCardForPendingRejectedAndLastInventory`.
- `TC-INV-COMMENTS-API-001` — **PASS**. `[TC-INV-COMMENTS-API-001] openCountAndRevertKeepTheSameHistory`.
- `TC-INV-COMMENTS-UI-010` — **PASS**. `[TC-INV-COMMENTS-UI-010] rejectAndRevertDialogsRetainTheHistory`.
- `TC-INV-REMOVE-RES-API-001` — **PASS**. `[TC-INV-REMOVE-RES-API-001] legacyResourceActionsAreUnavailable`.

  **Legacy HTTP status** — `edit=404, apply=405`.

- `TC-INV-COMMENTS-UI-008` — **PASS**. `[TC-INV-COMMENTS-UI-008] stockkeeperSeesOpeningCommentOnStockAndCountPages`.
- `TC-INV-COMMENTS-UI-005` — **PASS**. `[TC-INV-COMMENTS-UI-005] longMultilineCommentsAreFullyExpanded`.
- `TC-INV-COMMENTS-UI-003` — **PASS**. `[TC-INV-COMMENTS-UI-003] manualClosureShowsOnlyItsOwnComments`.
- `TC-INV-COMMENTS-UI-004` — **PASS**. `[TC-INV-COMMENTS-UI-004] missingOptionalCommentsLeaveNoStaleText`.
- `TC-INV-COMMENTS-UI-002` — **PASS**. `[TC-INV-COMMENTS-UI-002] rejectedReasonIsVisibleWithoutHover`.
- `TC-INV-COMMENTS-UI-006` — **PASS**. `[TC-INV-COMMENTS-UI-006] filteringAndReloadKeepCommentsWithTheirProcess`.
- `TC-INV-COMMENTS-API-002` — **PASS**. `[TC-INV-COMMENTS-API-002] rejectAndManualCloseKeepEarlierEvents`.
- `TC-INV-COMMENTS-UI-009` — **PASS**. `[TC-INV-COMMENTS-UI-009] actionDialogsShowEarlierEventsAboveCommentAndCloseAcceptsEmptyComment`.
- `TC-INV-COMMENTS-UI-001` — **PASS**. `[TC-INV-COMMENTS-UI-001] completedCommentsAreVisibleWithoutHover`.

- [TC-INV-COMMENTS-UI-010 — картка запиту](evidence/TC-INV-COMMENTS-UI-010-0.png)
- [TC-INV-COMMENTS-UI-010 - final state](evidence/TC-INV-COMMENTS-UI-010-4.png)


Підтверджено повторним GET — Archived location 15071, archived location 15072, archived location 15073, archived location 15074, archived location 15075, archived location 15076, archived location 15077, archived location 15078, archived location 15079, archived location 15080, archived location 15081, archived location 15082, archived location 15083, archived location 15084, archived location 15085, archived location 15086, archived location 15087, archived location 15088, archived location 15089, archived location 15090, archived location 15091, archived location 15092.


## Framework

TestNG — 191 PASS, 0 FAIL, 0 SKIP.
[Результати TestNG](../../../../target/cpma-1264-framework-20261207-r3/surefire-reports/testng-results.xml)

`RegressionSuiteCompletenessTest` — PASS.
Конфігураційні збої — 0.


# Batch Inspector — batch-inspector-access-20261028-final

Source: TestNG XML; environment ERP dev.

- TC-WMS-012-009 / adminSearchesBatchAndSeesMovementAndActualStock []: **PASS**, 11869 ms
- TC-WMS-012-010 / unknownBatchShowsNotFoundState []: **PASS**, 11386 ms
- TC-WMS-012-014 / availableInvoiceNumberIsInteractive []: **PASS**, 9079 ms
- TC-WMS-012-001 / externalBatchKeepsOneUuidAcrossContracts []: **PASS**, 1952 ms
- TC-WMS-012-004 / partialRelocationPreservesUuidAndSplitsActualStock []: **PASS**, 4621 ms
- TC-WMS-012-005 / sameNameCannotBeReusedForAnotherResource []: **PASS**, 1614 ms
- TC-WMS-012-003 / productionBatchExposesDateRangeAndOneTechMap []: **PASS**, 22487 ms
- TC-WMS-012-015 / businessRolesReadFullRouteAcrossLocations ['\n                QUALITY_DEPARTMENT\n              ']: **PASS**, 8701 ms
- TC-WMS-012-015 / businessRolesReadFullRouteAcrossLocations ['\n                ACCOUNTANT\n              ']: **PASS**, 5673 ms
- TC-WMS-012-016 / businessRolesNavigateSearchAndReload ['\n                QUALITY_DEPARTMENT\n              ']: **PASS**, 12686 ms
- TC-WMS-012-016 / businessRolesNavigateSearchAndReload ['\n                ACCOUNTANT\n              ']: **PASS**, 13169 ms
- TC-WMS-012-018 / adminRetainsNavigationAndFullRoute []: **PASS**, 10538 ms
- TC-WMS-012-007 / ownerAndAnonymousCannotReadBatch []: **PASS**, 4774 ms
- TC-WMS-012-013 / ownerCannotNavigateOrOpenDirectUrl []: **PASS**, 8499 ms
- TC-WMS-012-017 / revokedRoleLosesAccess ['\n                QUALITY_DEPARTMENT\n              ']: **PASS**, 2814 ms
- TC-WMS-012-017 / revokedRoleLosesAccess ['\n                ACCOUNTANT\n              ']: **PASS**, 2994 ms

## Configuration failures

- cleanupAccessScenario: FAIL; [Cleanup failures: [org.opentest4j.AssertionFailedError: Expecting value to be false but was true]] Expecting empty but was: [org.opentest4j.AssertionFailedError: Expecting value to be false but was true at com.erp.fixtures.BatchInspectorAccessFixture.lambda$cleanup$10(BatchInspectorAccessFixture.java:138) at com.erp.fixtures.BatchInspectorAccessFixture.attempt(BatchInspectorAccessFixture.java:145) at com.erp.fixtures.BatchInspectorAccessFixture.cleanup(BatchInspectorAccessFixture.java:136) ...(30 remaining lines not displayed - this can be changed with Assertions.setMaxStackTraceElementsDisplayed)]

TestNG: total=16, passed=16, failed=0, skipped=0.

## Allure screenshots

- [TC-WMS-012-017 - final state](batch-inspector-access-20261028-final-screenshot-1.png) — [TC-WMS-012-017] revokedRoleLosesAccess
- [TC-WMS-012-007 - final state](batch-inspector-access-20261028-final-screenshot-2.png) — [TC-WMS-012-007] ownerAndAnonymousCannotReadBatch
- [TC-WMS-012-010 — batch not found](batch-inspector-access-20261028-final-screenshot-3.png) — [TC-WMS-012-010] unknownBatchShowsNotFoundState
- [TC-WMS-012-010 - final state](batch-inspector-access-20261028-final-screenshot-4.png) — [TC-WMS-012-010] unknownBatchShowsNotFoundState
- [TC-WMS-012-017 - final state](batch-inspector-access-20261028-final-screenshot-5.png) — [TC-WMS-012-017] revokedRoleLosesAccess
- [TC-WMS-012-015 - final state](batch-inspector-access-20261028-final-screenshot-6.png) — [TC-WMS-012-015] businessRolesReadFullRouteAcrossLocations
- [TC-WMS-012-016 — ACCOUNTANT search](batch-inspector-access-20261028-final-screenshot-7.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-016 — ACCOUNTANT direct URL reload](batch-inspector-access-20261028-final-screenshot-8.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-016 - final state](batch-inspector-access-20261028-final-screenshot-9.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-014 — invoice action is available](batch-inspector-access-20261028-final-screenshot-10.png) — [TC-WMS-012-014] availableInvoiceNumberIsInteractive
- [TC-WMS-012-014 - final state](batch-inspector-access-20261028-final-screenshot-11.png) — [TC-WMS-012-014] availableInvoiceNumberIsInteractive
- [TC-WMS-012-018 — Admin regression](batch-inspector-access-20261028-final-screenshot-12.png) — [TC-WMS-012-018] adminRetainsNavigationAndFullRoute
- [TC-WMS-012-018 - final state](batch-inspector-access-20261028-final-screenshot-13.png) — [TC-WMS-012-018] adminRetainsNavigationAndFullRoute
- [TC-WMS-012-013 — location owner denied](batch-inspector-access-20261028-final-screenshot-14.png) — [TC-WMS-012-013] ownerCannotNavigateOrOpenDirectUrl
- [TC-WMS-012-013 - final state](batch-inspector-access-20261028-final-screenshot-15.png) — [TC-WMS-012-013] ownerCannotNavigateOrOpenDirectUrl
- [TC-WMS-012-009 — admin batch inspection](batch-inspector-access-20261028-final-screenshot-16.png) — [TC-WMS-012-009] adminSearchesBatchAndSeesMovementAndActualStock
- [TC-WMS-012-009 - final state](batch-inspector-access-20261028-final-screenshot-17.png) — [TC-WMS-012-009] adminSearchesBatchAndSeesMovementAndActualStock
- [TC-WMS-012-016 — QUALITY_DEPARTMENT search](batch-inspector-access-20261028-final-screenshot-18.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-016 — QUALITY_DEPARTMENT direct URL reload](batch-inspector-access-20261028-final-screenshot-19.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-016 - final state](batch-inspector-access-20261028-final-screenshot-20.png) — [TC-WMS-012-016] businessRolesNavigateSearchAndReload
- [TC-WMS-012-015 - final state](batch-inspector-access-20261028-final-screenshot-21.png) — [TC-WMS-012-015] businessRolesReadFullRouteAcrossLocations

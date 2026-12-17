# baseline-r1 — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "21",
    "passed": "17",
    "failed": "4",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12709",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete",
      "configuration": false,
      "status": "PASS",
      "durationMs": "15563",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "2",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock",
      "configuration": false,
      "status": "PASS",
      "durationMs": "59540",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder",
      "configuration": false,
      "status": "PASS",
      "durationMs": "57769",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "completedFlightWriteOffAppearsExactlyOnceInPointHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "7607",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "8635",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements",
      "configuration": false,
      "status": "PASS",
      "durationMs": "45461",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyFiltersResourcePeriodCounterpartySupplierAndType",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "7316",
      "message": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  [18463L, 18461L, 18462L, 18465L, 18467L, 18468L, 18464L]\nto contain exactly in any order:\n  [18467L, 18468L]\nbut the following elements were unexpected:\n  [18463L, 18461L, 18462L, 18465L, 18464L]\nat FlyPointOperationHistoryApiTest.lambda$historyFiltersResourcePeriodCounterpartySupplierAndType$9(FlyPointOperationHistoryApiTest.java:470)"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint",
      "configuration": false,
      "status": "PASS",
      "durationMs": "7681",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "incidentAtPointDebitsStockOnceAndCancellationRestoresHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "5503",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit",
      "configuration": false,
      "status": "PASS",
      "durationMs": "17414",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "5910",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "multipleEarliestDayMovementsKeepFullBalancesUnderCounterpartyAndPeriodFilters",
      "configuration": false,
      "status": "PASS",
      "durationMs": "16426",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "openingSnapshotKeepsMultipleBackdatedMovementsAndFilteredBalancesConsistent",
      "configuration": false,
      "status": "PASS",
      "durationMs": "61475",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "sequentialEarliestBackdatedReceiptMatchesDailyEndWithoutSnapshot",
      "configuration": false,
      "status": "PASS",
      "durationMs": "59337",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock",
      "configuration": false,
      "status": "PASS",
      "durationMs": "58426",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "cleanUpHistoryFixtures",
      "configuration": true,
      "status": "PASS",
      "durationMs": "53325",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "globalSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "6704",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "13730",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "124",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "operationHistoryTableExposesRequestedColumnsAndFilters",
      "configuration": false,
      "status": "PASS",
      "durationMs": "6825",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "7",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "2",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "149",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersRealMovementsAndShowsSignedAmounts",
      "configuration": false,
      "status": "PASS",
      "durationMs": "41894",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "7",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "166",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "dailySummaryMatchesExpandedMovementsAndCurrentStock",
      "configuration": false,
      "status": "PASS",
      "durationMs": "73795",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "5",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "106",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "earliestBackdatedDetailsMatchDailyEndsAndStayCorrectUnderUiFilters",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "79415",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=GURRdwMnu_ubMNzQYt0eZ2BTICKD-6aKR7VsIZmaDz8%3D&…\""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "4",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "91",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "pointCardOpensDetailWithStocksAsDefaultTab",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "30463",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=7DiVSZSsnwHNg-9smSfeq9WYRnVrM5VO1j2-jX3w5GQ%3D&…\""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "3",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "1",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "101",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "stocksTabShowsInventoryScopedToFlyPoint",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "30881",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=5VWTPPjUHzpbzZHIdaOFuYS4KvE9L2bjqc86NEGYtDU%3D&…\""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "7",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "cleanupFlyPointsScenario",
      "configuration": true,
      "status": "PASS",
      "durationMs": "32898",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "5",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "globalTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "125",
      "message": ""
    }
  ]
}
```

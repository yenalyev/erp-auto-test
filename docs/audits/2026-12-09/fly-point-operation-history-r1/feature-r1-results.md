# feature-r1 — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "12",
    "passed": "7",
    "failed": "5",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "11038",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "8",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "10199",
      "message": "Multiple Failures (3 failures)\n-- failure 1 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:480)\n-- failure 2 --\n[Залишок після операції 32539] \nexpected: 6\n but was: 13.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:472)\n-- failure 3 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:480)"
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
      "durationMs": "4",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "4504",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:480)\n-- failure 2 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:480)"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "3105",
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
      "durationMs": "0",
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
      "status": "PASS",
      "durationMs": "6716",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint",
      "configuration": false,
      "status": "PASS",
      "durationMs": "6281",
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
      "durationMs": "0",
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
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit",
      "configuration": false,
      "status": "PASS",
      "durationMs": "11381",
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
      "method": "lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory",
      "configuration": false,
      "status": "PASS",
      "durationMs": "5432",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "2948",
      "message": "Multiple Failures (3 failures)\n-- failure 1 --\n[Залишок після операції 32561] \nexpected: 3\n but was: 18.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:472)\n-- failure 2 --\n[Залишок після операції 32558] \nexpected: 13\n but was: 10.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:472)\n-- failure 3 --\n[Залишок після операції 32560] \nexpected: 18\n but was: 15.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:472)"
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
      "durationMs": "0",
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
      "method": "cleanUpHistoryFixtures",
      "configuration": true,
      "status": "PASS",
      "durationMs": "24041",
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
      "durationMs": "6611",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "11075",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "155",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "operationHistoryTableExposesRequestedColumnsFiltersAndSort",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "6848",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:304)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:308)"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "11",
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
      "durationMs": "147",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersAndSortsRealMovementsAndShowsSignedAmounts",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "35967",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)\n-- failure 2 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)"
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
      "durationMs": "126",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "pointCardOpensDetailWithStocksAsDefaultTab",
      "configuration": false,
      "status": "PASS",
      "durationMs": "4707",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "9",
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
      "durationMs": "112",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "stocksTabShowsInventoryScopedToFlyPoint",
      "configuration": false,
      "status": "PASS",
      "durationMs": "8921",
      "message": ""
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
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "cleanupFlyPointsScenario",
      "configuration": true,
      "status": "PASS",
      "durationMs": "25635",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "globalTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "226",
      "message": ""
    }
  ]
}
```

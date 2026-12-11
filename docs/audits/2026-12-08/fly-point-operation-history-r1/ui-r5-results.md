# ui-r5 — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "4",
    "passed": "2",
    "failed": "2",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "globalSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "6868",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "21808",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "175",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersAndSortsRealMovementsAndShowsSignedAmounts",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "34486",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)\n-- failure 2 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "19",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "4",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "175",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "operationHistoryTableExposesRequestedColumnsFiltersAndSort",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "8637",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:304)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:308)"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "16",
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
      "durationMs": "220",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "pointCardOpensDetailWithStocksAsDefaultTab",
      "configuration": false,
      "status": "PASS",
      "durationMs": "7548",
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
      "durationMs": "2",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "151",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "stocksTabShowsInventoryScopedToFlyPoint",
      "configuration": false,
      "status": "PASS",
      "durationMs": "8797",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12",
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
      "method": "cleanupFlyPointsScenario",
      "configuration": true,
      "status": "PASS",
      "durationMs": "26946",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "8",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "globalTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "280",
      "message": ""
    }
  ]
}
```

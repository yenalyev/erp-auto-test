# filters-r2 — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "2",
    "passed": "0",
    "failed": "2",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "globalSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "9190",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12525",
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
      "durationMs": "15231",
      "message": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  [33350L, 33349L, 33351L]\nto contain exactly in any order:\n  [33349L, 33350L]\nbut the following elements were unexpected:\n  [33351L]\nat FlyPointOperationHistoryApiTest.lambda$historyFiltersResourcePeriodCounterpartySupplierAndType$5(FlyPointOperationHistoryApiTest.java:466)"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "3",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "cleanUpHistoryFixtures",
      "configuration": true,
      "status": "PASS",
      "durationMs": "11728",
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
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "globalTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "216",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12071",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "128",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersRealMovementsAndShowsSignedAmounts",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "25478",
      "message": "Locator expected to have count: 2\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='fly-point-history-row-']:not([data-testid$='-toggle'])\")\n    2 × locator resolved to 0 elements\n      - unexpected value \"0\"\n    7 × locator resolved to 3 elements\n      - unexpected value \"3\""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "uiTestTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "6",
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
      "method": "cleanupFlyPointsScenario",
      "configuration": true,
      "status": "PASS",
      "durationMs": "16378",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "6",
      "message": ""
    }
  ]
}
```

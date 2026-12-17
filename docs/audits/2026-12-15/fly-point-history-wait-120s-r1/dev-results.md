# dev — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "5",
    "passed": "4",
    "failed": "1",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "globalSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "10605",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12883",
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
      "durationMs": "17750",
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
      "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder",
      "configuration": false,
      "status": "PASS",
      "durationMs": "57124",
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
      "method": "dailyBalancesFollowFormulaAndCarryForwardAfterBackdatedMovements",
      "configuration": false,
      "status": "PASS",
      "durationMs": "60291",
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
      "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "122523",
      "message": "History balances did not converge within 120 seconds; expected={32963=3, 32964=18, 32961=13}; lastResponse={\"content\":[{\"date\":\"2026-12-15\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":5.0,\"totalOut\":0,\"balanceStart\":13.0,\"balanceEnd\":18.0,\"operations\":[{\"id\":286074,\"dateTime\":\"2026-12-14T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32964,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":5.0,\"direction\":\"IN\",\"balanceAfter\":18.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-14\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":10.0,\"totalOut\":0,\"balanceStart\":3.0,\"balanceEnd\":13.0,\"operations\":[{\"id\":286068,\"dateTime\":\"2026-12-13T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32961,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":10.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-13\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":3.0,\"totalOut\":0,\"balanceStart\":null,\"balanceEnd\":3.0,\"operations\":[{\"id\":286072,\"dateTime\":\"2026-12-12T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32963,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":3.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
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
      "method": "cleanUpHistoryFixtures",
      "configuration": true,
      "status": "PASS",
      "durationMs": "16448",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "0",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "globalTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "258",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12188",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "testSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "170",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "dailySummaryMatchesExpandedMovementsAndCurrentStock",
      "configuration": false,
      "status": "PASS",
      "durationMs": "36580",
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
      "method": "cleanupFlyPointsScenario",
      "configuration": true,
      "status": "PASS",
      "durationMs": "16366",
      "message": ""
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "classTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "10",
      "message": ""
    }
  ]
}
```

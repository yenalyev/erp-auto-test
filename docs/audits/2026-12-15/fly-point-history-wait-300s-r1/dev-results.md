# dev — фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "methods": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "globalSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "12014",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "13175",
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
      "status": "FAIL",
      "durationMs": "304047",
      "message": "History balances did not converge within 300 seconds; expected={32968=13, 32971=18, 32970=3}; lastResponse={\"content\":[{\"date\":\"2026-12-15\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":5.0,\"totalOut\":0,\"balanceStart\":13.0,\"balanceEnd\":18.0,\"operations\":[{\"id\":286100,\"dateTime\":\"2026-12-14T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32971,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":5.0,\"direction\":\"IN\",\"balanceAfter\":18.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-14\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":10.0,\"totalOut\":0,\"balanceStart\":3.0,\"balanceEnd\":13.0,\"operations\":[{\"id\":286094,\"dateTime\":\"2026-12-13T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32968,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":10.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-13\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":3.0,\"totalOut\":0,\"balanceStart\":null,\"balanceEnd\":3.0,\"operations\":[{\"id\":286098,\"dateTime\":\"2026-12-12T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32970,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":3.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "testTeardown",
      "configuration": true,
      "status": "PASS",
      "durationMs": "11",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "cleanUpHistoryFixtures",
      "configuration": true,
      "status": "PASS",
      "durationMs": "9573",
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
      "durationMs": "194",
      "message": ""
    }
  ]
}
```

# crew-r1 — фактичні результати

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
      "durationMs": "10689",
      "message": ""
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "baseTestClassSetup",
      "configuration": true,
      "status": "PASS",
      "durationMs": "15063",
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
      "method": "attachedCrewIssueKeepsPointDailyFormulaAndHistoryComplete",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "7141",
      "message": "Fixture setup critical failure: Send relocation (status=400, body={\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для fp-history-crew-daily-_1797416998578_T1\"]}]}, request=Request method: POST Request URI: https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: { \"description\": \"Іграшки, Для автомобілів & Прикраси\", \"items\": [ { \"resourceId\": 18356, \"amount\": 7.0, \"batchUuid\": null, \"version\": null, \"batches\": [ ] } ], \"senderId\": 17189, \"recipientId\": 17186, \"date\": \"2026-12-16\", \"sendingPersonName\": \"Test Sender\", \"sendingPersonRank\": \"Сержант\", \"receivingPersonName\": \"Test Receiver\", \"receivingPersonRank\": \"Лейтенант\" })"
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
      "durationMs": "13017",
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
      "durationMs": "320",
      "message": ""
    }
  ]
}
```

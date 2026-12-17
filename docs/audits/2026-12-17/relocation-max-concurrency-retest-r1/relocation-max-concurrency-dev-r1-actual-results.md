# relocation-max-concurrency-dev-r1-actual-results

```json
{
  "payload": {
    "remoteRunId": "relocation-max-concurrency-dev-r1",
    "environment": "dev",
    "suite": "relocations",
    "runName": "Видача: швидке наповнення total партії — relocation-max-concurrency-dev-r1",
    "results": [
      {
        "testCaseId": "TC-REL-QF-API-001",
        "status": "FAIL",
        "durationMs": 3648,
        "executedAt": "2026-12-17T16:29:51",
        "errorMessage": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  \"{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для receipt-24b4701c-product_1797517763636_T1\"]}]}\"\nto contain pattern:\n  \"(?iu)(залишк|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)\"\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$3(RelocationBatchQuickFillApiTest.java:66)"
      },
      {
        "testCaseId": "TC-REL-QF-API-002",
        "status": "PASS",
        "durationMs": 4095,
        "executedAt": "2026-12-17T16:29:55",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-API-003",
        "status": "PASS",
        "durationMs": 21561,
        "executedAt": "2026-12-17T16:29:59",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "PASS"
    }
  ]
}
```

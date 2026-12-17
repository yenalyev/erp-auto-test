# relocation-max-concurrency-dev-r1-testng

```json
{
  "run": "relocation-max-concurrency-dev-r1",
  "totals": {
    "FAIL": 1,
    "PASS": 2
  },
  "tests": [
    {
      "method": "concurrentMaximumCannotDoubleSpendBatch",
      "status": "FAIL",
      "durationMs": "3648",
      "message": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  \"{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для receipt-24b4701c-product_1797517763636_T1\"]}]}\"\nto contain pattern:\n  \"(?iu)(залишк|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)\"\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$3(RelocationBatchQuickFillApiTest.java:66)"
    },
    {
      "method": "compatibleConcurrentBatchIssuesBothPersist",
      "status": "PASS",
      "durationMs": "4095",
      "message": ""
    },
    {
      "method": "batchPayloadHonorsCreatedLocationPermissions",
      "status": "PASS",
      "durationMs": "21561",
      "message": ""
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "PASS",
      "durationMs": "26139",
      "message": ""
    }
  ]
}
```

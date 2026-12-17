# relocation-quick-fill-dev-r2-testng

```json
{
  "run": "relocation-quick-fill-dev-r2",
  "totals": {
    "FAIL": 5,
    "PASS": 2
  },
  "tests": [
    {
      "method": "maximumFillsOnlyTargetBatchAndRecalculatesTotal",
      "status": "FAIL",
      "durationMs": "33543",
      "message": "Timeout 30000ms exceeded"
    },
    {
      "method": "nextBatchFillsOnlyPreviousEmptyValues",
      "status": "FAIL",
      "durationMs": "34137",
      "message": "Timeout 30000ms exceeded"
    },
    {
      "method": "collapseRemovalAndOverLimitPreserveValues",
      "status": "FAIL",
      "durationMs": "33614",
      "message": "Timeout 30000ms exceeded"
    },
    {
      "method": "confirmedQuickFillPersistsExactBatchesAndStock",
      "status": "FAIL",
      "durationMs": "33335",
      "message": "Timeout 30000ms exceeded"
    },
    {
      "method": "concurrentMaximumCannotDoubleSpendBatch",
      "status": "FAIL",
      "durationMs": "892",
      "message": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:41)"
    },
    {
      "method": "compatibleConcurrentBatchIssuesBothPersist",
      "status": "PASS",
      "durationMs": "5079",
      "message": ""
    },
    {
      "method": "batchPayloadHonorsCreatedLocationPermissions",
      "status": "PASS",
      "durationMs": "36991",
      "message": ""
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "PASS",
      "durationMs": "18028",
      "message": ""
    },
    {
      "method": "cleanupQuickFill",
      "status": "PASS",
      "durationMs": "28885",
      "message": ""
    }
  ]
}
```

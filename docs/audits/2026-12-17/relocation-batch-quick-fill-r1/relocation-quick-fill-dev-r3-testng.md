# relocation-quick-fill-dev-r3-testng

```json
{
  "run": "relocation-quick-fill-dev-r3",
  "totals": {
    "PASS": 5,
    "FAIL": 2
  },
  "tests": [
    {
      "method": "maximumFillsOnlyTargetBatchAndRecalculatesTotal",
      "status": "PASS",
      "durationMs": "9324",
      "message": ""
    },
    {
      "method": "nextBatchFillsOnlyPreviousEmptyValues",
      "status": "PASS",
      "durationMs": "7275",
      "message": ""
    },
    {
      "method": "collapseRemovalAndOverLimitPreserveValues",
      "status": "PASS",
      "durationMs": "6087",
      "message": ""
    },
    {
      "method": "confirmedQuickFillPersistsExactBatchesAndStock",
      "status": "FAIL",
      "durationMs": "33707",
      "message": "Timeout 30000ms exceeded"
    },
    {
      "method": "concurrentMaximumCannotDoubleSpendBatch",
      "status": "FAIL",
      "durationMs": "3803",
      "message": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:45)"
    },
    {
      "method": "compatibleConcurrentBatchIssuesBothPersist",
      "status": "PASS",
      "durationMs": "3923",
      "message": ""
    },
    {
      "method": "batchPayloadHonorsCreatedLocationPermissions",
      "status": "PASS",
      "durationMs": "22758",
      "message": ""
    }
  ],
  "configurationFailures": [
    {
      "method": "cleanupQuickFill",
      "status": "FAIL",
      "durationMs": "14689",
      "message": "Quick-fill cleanup failed"
    }
  ],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "FAIL",
      "durationMs": "14689",
      "message": "Quick-fill cleanup failed"
    },
    {
      "method": "cleanupQuickFill",
      "status": "PASS",
      "durationMs": "22943",
      "message": ""
    }
  ]
}
```

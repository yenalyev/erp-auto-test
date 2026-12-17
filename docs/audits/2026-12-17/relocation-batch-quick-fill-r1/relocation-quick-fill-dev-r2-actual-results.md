# relocation-quick-fill-dev-r2-actual-results

```json
{
  "payload": {
    "remoteRunId": "relocation-quick-fill-dev-r2",
    "environment": "dev",
    "suite": "relocations",
    "runName": "Видача: швидке наповнення total партії — relocation-quick-fill-dev-r2",
    "results": [
      {
        "testCaseId": "TC-REL-QF-UI-001",
        "status": "FAIL",
        "durationMs": 33543,
        "executedAt": "2026-12-17T12:31:22",
        "errorMessage": "Timeout 30000ms exceeded"
      },
      {
        "testCaseId": "TC-REL-QF-UI-002",
        "status": "FAIL",
        "durationMs": 34137,
        "executedAt": "2026-12-17T12:31:58",
        "errorMessage": "Timeout 30000ms exceeded"
      },
      {
        "testCaseId": "TC-REL-QF-UI-003",
        "status": "FAIL",
        "durationMs": 33614,
        "executedAt": "2026-12-17T12:32:34",
        "errorMessage": "Timeout 30000ms exceeded"
      },
      {
        "testCaseId": "TC-REL-QF-UI-004",
        "status": "FAIL",
        "durationMs": 33335,
        "executedAt": "2026-12-17T12:33:10",
        "errorMessage": "Timeout 30000ms exceeded"
      },
      {
        "testCaseId": "TC-REL-QF-API-001",
        "status": "FAIL",
        "durationMs": 892,
        "executedAt": "2026-12-17T12:34:11",
        "errorMessage": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:41)"
      },
      {
        "testCaseId": "TC-REL-QF-API-002",
        "status": "PASS",
        "durationMs": 5079,
        "executedAt": "2026-12-17T12:34:12",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-API-003",
        "status": "PASS",
        "durationMs": 36991,
        "executedAt": "2026-12-17T12:34:17",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "PASS"
    },
    {
      "method": "cleanupQuickFill",
      "status": "PASS"
    }
  ]
}
```

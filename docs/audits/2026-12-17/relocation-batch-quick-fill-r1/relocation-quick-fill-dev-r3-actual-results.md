# relocation-quick-fill-dev-r3-actual-results

```json
{
  "payload": {
    "remoteRunId": "relocation-quick-fill-dev-r3",
    "environment": "dev",
    "suite": "relocations",
    "runName": "Видача: швидке наповнення total партії — relocation-quick-fill-dev-r3",
    "results": [
      {
        "testCaseId": "TC-REL-QF-UI-001",
        "status": "PASS",
        "durationMs": 9324,
        "executedAt": "2026-12-17T12:38:10",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-UI-002",
        "status": "PASS",
        "durationMs": 7275,
        "executedAt": "2026-12-17T12:38:21",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-UI-003",
        "status": "PASS",
        "durationMs": 6087,
        "executedAt": "2026-12-17T12:38:31",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-UI-004",
        "status": "FAIL",
        "durationMs": 33707,
        "executedAt": "2026-12-17T12:38:39",
        "errorMessage": "Timeout 30000ms exceeded"
      },
      {
        "testCaseId": "TC-REL-QF-API-001",
        "status": "FAIL",
        "durationMs": 3803,
        "executedAt": "2026-12-17T12:39:35",
        "errorMessage": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:45)"
      },
      {
        "testCaseId": "TC-REL-QF-API-002",
        "status": "PASS",
        "durationMs": 3923,
        "executedAt": "2026-12-17T12:39:39",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-REL-QF-API-003",
        "status": "PASS",
        "durationMs": 22758,
        "executedAt": "2026-12-17T12:39:43",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": [
    {
      "method": "cleanupQuickFill",
      "status": "FAIL",
      "message": "Quick-fill cleanup failed"
    }
  ],
  "cleanup": [
    {
      "method": "cleanupQuickFill",
      "status": "FAIL"
    },
    {
      "method": "cleanupQuickFill",
      "status": "PASS"
    }
  ]
}
```

# Adjacent retest actual results

```json
{
  "projectId": 1,
  "runName": "CPMA-5854 adjacent retest: stale endpoint wait",
  "environment": "dev",
  "suite": "equipment-quantity",
  "buildName": "Maven",
  "remoteRunId": "cpma-5854-dev-20261211-adjacent-02",
  "importSource": "RUNNER_FALLBACK",
  "results": [
    {
      "testCaseId": "TC-EQU-QTY-API-001",
      "status": "PASS",
      "durationMs": 5270,
      "executedAt": "2026-12-11T17:38:49",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-QTY-API-003",
      "status": "PASS",
      "durationMs": 3748,
      "executedAt": "2026-12-11T17:38:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-QTY-API-002",
      "status": "PASS",
      "durationMs": 7079,
      "executedAt": "2026-12-11T17:38:58",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-QTY-UI-001",
      "status": "PASS",
      "durationMs": 2603,
      "executedAt": "2026-12-11T17:39:21",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-QTY-UI-003",
      "status": "PASS",
      "durationMs": 5400,
      "executedAt": "2026-12-11T17:39:24",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-QTY-UI-004",
      "status": "FAIL",
      "durationMs": 35265,
      "executedAt": "2026-12-11T17:39:30",
      "errorMessage": "Test wait used legacy /equipment endpoint; actual UI receipt /equipment/receipts succeeded; cleanup passed. Timeout 30000ms exceeded"
    },
    {
      "testCaseId": "TC-EQU-QTY-UI-002",
      "status": "PASS",
      "durationMs": 2409,
      "executedAt": "2026-12-11T17:40:05",
      "errorMessage": null
    }
  ]
}
```

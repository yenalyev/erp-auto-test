# stage r2-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 329,
    "name": "AUTO Історія операцій точки — dev — fp-earliest-dev-20261216-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T10:09:04.721846",
    "completedAt": "2026-12-16T10:09:04.821211",
    "createdAt": "2026-12-16T10:09:04.722128",
    "items": [
      {
        "id": 18104,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-16T12:06:50"
      },
      {
        "id": 18105,
        "testId": "TC-FP-HIST-UI-002",
        "title": "Денні колонки, розгорнута операція та сортування за операцією",
        "status": "FAIL",
        "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:318)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-002",
        "executedAt": "2026-12-16T12:07:28"
      }
    ]
  },
  "importResponse": {
    "runId": 329,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-002",
      "executionStatus": "FAIL"
    }
  ]
}
```

# stage extra-r1-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 245,
    "name": "AUTO Історія операцій точки — dev — fp-history-dev-20261209-extra-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-09T07:37:36.461248",
    "completedAt": "2026-12-09T07:37:36.541654",
    "createdAt": "2026-12-09T07:37:36.461399",
    "items": [
      {
        "id": 17595,
        "testId": "TC-FP-HIST-API-009",
        "title": "Надзвичайна подія безпосередньо на точці та скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-009",
        "executedAt": "2026-12-09T09:30:18"
      },
      {
        "id": 17596,
        "testId": "TC-FP-HIST-API-010",
        "title": "Проведене списання Файти відображається в історії точки",
        "status": "FAIL",
        "actualResult": "ERROR: value too long for type character varying(50)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-010",
        "executedAt": "2026-12-09T09:30:14"
      }
    ]
  },
  "importResponse": {
    "runId": 245,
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
      "testId": "TC-FP-HIST-API-010",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-API-009",
      "executionStatus": "PASS"
    }
  ]
}
```

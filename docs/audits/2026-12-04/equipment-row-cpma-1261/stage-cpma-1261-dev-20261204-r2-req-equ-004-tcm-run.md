# stage TCM — суміжна перевірка історії

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 162,
    "name": "AUTO CPMA-1261 — Суміжна перевірка історії — REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-04T08:08:45.944532",
    "completedAt": "2026-12-04T08:08:46.026159",
    "createdAt": "2026-12-04T08:08:45.944613",
    "items": [
      {
        "id": 17029,
        "testId": "TC-EQ-AH-API-001",
        "title": "Закріплення і повернення утворюють спільну історію обладнання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-001",
        "executedAt": "2026-12-04T10:02:48"
      },
      {
        "id": 17030,
        "testId": "TC-EQ-AH-API-002",
        "title": "Два перекриті повернення створюють одну подію повернення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-002",
        "executedAt": "2026-12-04T10:03:16"
      },
      {
        "id": 17031,
        "testId": "TC-EQ-AH-UI-001",
        "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-UI-001",
        "executedAt": "2026-12-04T10:04:05"
      }
    ]
  },
  "importResponse": {
    "runId": 162,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-EQ-AH-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-EQ-AH-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-EQ-AH-UI-001",
      "executionStatus": "PASS"
    }
  ]
}
```

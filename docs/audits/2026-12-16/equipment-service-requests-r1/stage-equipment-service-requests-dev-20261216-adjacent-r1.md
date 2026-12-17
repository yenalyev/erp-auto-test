# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 352,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 352,
    "name": "AUTO Equipment service requests / adjacent-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 59,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-16T13:32:29.384788",
    "completedAt": "2026-12-16T13:32:29.502671",
    "createdAt": "2026-12-16T13:32:29.384897",
    "items": [
      {
        "id": 18312,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-16T15:15:48"
      },
      {
        "id": 18313,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-16T15:16:32"
      },
      {
        "id": 18314,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-16T15:17:23"
      },
      {
        "id": 18315,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-16T15:16:12"
      }
    ]
  },
  "readbackVerified": true
}
```

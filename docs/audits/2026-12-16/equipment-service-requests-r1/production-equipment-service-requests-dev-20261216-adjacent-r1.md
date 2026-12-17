# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 679,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 679,
    "name": "AUTO Equipment service requests / adjacent-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-16T13:27:47.549926",
    "completedAt": "2026-12-16T13:27:47.770005",
    "createdAt": "2026-12-16T13:27:47.550038",
    "items": [
      {
        "id": 22293,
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
        "id": 22294,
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
        "id": 22295,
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
        "id": 22296,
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

# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 690,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 690,
    "name": "AUTO Equipment service requests / completion-adjacent",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-16T14:19:20.23571",
    "completedAt": "2026-12-16T14:19:20.439803",
    "createdAt": "2026-12-16T14:19:20.235823",
    "items": [
      {
        "id": 22329,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-16T15:53:58"
      },
      {
        "id": 22330,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-16T15:54:45"
      },
      {
        "id": 22331,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-16T15:55:29"
      },
      {
        "id": 22332,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-16T15:54:21"
      }
    ]
  },
  "readbackVerified": true
}
```

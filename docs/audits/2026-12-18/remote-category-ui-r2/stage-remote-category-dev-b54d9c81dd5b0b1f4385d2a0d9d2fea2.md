# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 482,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 482,
    "name": "AUTO Equipment service requests / remote-category-adjacent-20261218-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T11:07:05.102814",
    "completedAt": "2026-12-18T11:07:05.175293",
    "createdAt": "2026-12-18T11:07:05.10287",
    "items": [
      {
        "id": 19017,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-18T13:01:34"
      },
      {
        "id": 19018,
        "testId": "TC-EQU-SREQ-UI-015",
        "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
        "status": "FAIL",
        "actualResult": "TEST/PRODUCT ROUTE MISMATCH: /equipment now opens service dashboard in service workspace. Legacy list helper times out before category selection; not proof of category API defect. API-012 independently executed. Category assignment part unverified.\nTimeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-015",
        "executedAt": "2026-12-18T13:02:52"
      }
    ]
  },
  "readbackVerified": true
}
```

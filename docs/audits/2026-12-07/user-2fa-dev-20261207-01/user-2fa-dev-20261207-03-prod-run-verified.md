# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 519,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 519,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261207-03",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 115,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-07T16:05:28.998688",
    "completedAt": "2026-12-07T16:05:29.230243",
    "createdAt": "2026-12-07T16:05:28.998796",
    "items": [
      {
        "id": 21268,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "FAIL",
        "actualResult": "\n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-07T16:05:29.037291"
      },
      {
        "id": 21269,
        "testId": "TC-UI-USR-2FA-003",
        "title": "Скасування не скидає налаштований TOTP",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-003",
        "executedAt": "2026-12-07T16:05:29.089056"
      },
      {
        "id": 21270,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "FAIL",
        "actualResult": "\n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-07T16:05:29.142436"
      },
      {
        "id": 21271,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting actual:\n  500\nto be in:\n  [200, 409]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-07T16:05:29.188681"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

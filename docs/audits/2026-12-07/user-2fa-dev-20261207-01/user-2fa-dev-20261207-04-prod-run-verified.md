# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 520,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 520,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261207-04",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 115,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-07T16:08:19.469025",
    "completedAt": "2026-12-07T16:08:19.639154",
    "createdAt": "2026-12-07T16:08:19.469238",
    "items": [
      {
        "id": 21272,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-07T16:08:19.501361"
      },
      {
        "id": 21273,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-07T16:08:19.55045"
      },
      {
        "id": 21274,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting actual:\n  500\nto be in:\n  [200, 409]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-07T16:08:19.60408"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

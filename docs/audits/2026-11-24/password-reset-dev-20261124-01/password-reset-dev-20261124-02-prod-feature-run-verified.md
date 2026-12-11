# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 359,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 359,
    "name": "AUTO Скидання пароля — ERP dev — feature",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 81,
    "testPlanName": "AUTO TP REQ-ADM-USERS-RESET",
    "startedAt": "2026-11-24T13:09:53.613667",
    "completedAt": "2026-11-24T13:09:53.828647",
    "createdAt": "2026-11-24T13:09:53.61381",
    "items": [
      {
        "id": 20309,
        "testId": "TC-UI-USR-RESET-001",
        "title": "Скидання з форми користувача та перший вхід",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-RESET-001",
        "executedAt": "2026-11-24T15:07:56"
      },
      {
        "id": 20310,
        "testId": "TC-UI-USR-RESET-003",
        "title": "Читач user.read не бачить кнопку reset",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-RESET-003",
        "executedAt": "2026-11-24T15:07:29"
      },
      {
        "id": 20311,
        "testId": "TC-USR-RESET-001",
        "title": "Алфавіт тимчасового пароля та ізоляція профілю і grants",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-001",
        "executedAt": "2026-11-24T15:06:43"
      },
      {
        "id": 20312,
        "testId": "TC-USR-RESET-004",
        "title": "API забороняє reset читачеві й анонімному клієнту",
        "status": "FAIL",
        "actualResult": "\n              Failed to parse the JSON document\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-004",
        "executedAt": "2026-11-24T15:07:06"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

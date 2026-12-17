# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 357,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 357,
    "name": "AUTO Скидання пароля — ERP dev — feature",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 81,
    "testPlanName": "AUTO TP REQ-ADM-USERS-RESET",
    "startedAt": "2026-11-24T13:05:22.911084",
    "completedAt": "2026-11-24T13:05:23.303274",
    "createdAt": "2026-11-24T13:05:22.911276",
    "items": [
      {
        "id": 20296,
        "testId": "TC-UI-USR-RESET-001",
        "title": "Скидання з форми користувача та перший вхід",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting value to be true but was false\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-RESET-001",
        "executedAt": "2026-11-24T15:01:18"
      },
      {
        "id": 20297,
        "testId": "TC-UI-USR-RESET-002",
        "title": "Скасування reset зберігає поточний пароль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-RESET-002",
        "executedAt": "2026-11-24T15:00:50"
      },
      {
        "id": 20298,
        "testId": "TC-UI-USR-RESET-003",
        "title": "Читач user.read не бачить кнопку reset",
        "status": "FAIL",
        "actualResult": "\n              Unknown canonical permission keys: [user.read]\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-RESET-003",
        "executedAt": "2026-11-24T15:01:03"
      },
      {
        "id": 20299,
        "testId": "TC-USR-RESET-001",
        "title": "Алфавіт тимчасового пароля та ізоляція профілю і grants",
        "status": "FAIL",
        "actualResult": "\n              Unknown canonical permission keys: [user.read]\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-001",
        "executedAt": "2026-11-24T14:59:25"
      },
      {
        "id": 20300,
        "testId": "TC-USR-RESET-002",
        "title": "Обов'язкова заміна й одноразовість тимчасового пароля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-002",
        "executedAt": "2026-11-24T14:59:48"
      },
      {
        "id": 20301,
        "testId": "TC-USR-RESET-003",
        "title": "Повторне скидання анулює попередній тимчасовий пароль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-003",
        "executedAt": "2026-11-24T15:00:19"
      },
      {
        "id": 20302,
        "testId": "TC-USR-RESET-004",
        "title": "API забороняє reset читачеві й анонімному клієнту",
        "status": "FAIL",
        "actualResult": "\n              Unknown canonical permission keys: [user.read]\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-004",
        "executedAt": "2026-11-24T15:00:02"
      },
      {
        "id": 20303,
        "testId": "TC-USR-RESET-005",
        "title": "Невідомий користувач не змінює наявний профіль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-005",
        "executedAt": "2026-11-24T15:00:30"
      },
      {
        "id": 20304,
        "testId": "TC-USR-RESET-006",
        "title": "Конкурентні скидання залишають один чинний пароль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-RESET-006",
        "executedAt": "2026-11-24T14:59:03"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

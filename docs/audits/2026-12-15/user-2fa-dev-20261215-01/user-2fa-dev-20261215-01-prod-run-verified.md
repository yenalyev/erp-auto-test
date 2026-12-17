# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 620,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 620,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261215-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 115,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-15T14:11:58.212861",
    "completedAt": "2026-12-15T14:11:58.593086",
    "createdAt": "2026-12-15T14:11:58.212958",
    "items": [
      {
        "id": 21937,
        "testId": "TC-UI-USR-2FA-001",
        "title": "Точний напис кнопки Скинути 2FA у профілі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-001",
        "executedAt": "2026-12-15T14:11:58.243818"
      },
      {
        "id": 21938,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-15T14:11:58.300608"
      },
      {
        "id": 21939,
        "testId": "TC-UI-USR-2FA-003",
        "title": "Скасування не скидає налаштований TOTP",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-003",
        "executedAt": "2026-12-15T14:11:58.35413"
      },
      {
        "id": 21940,
        "testId": "TC-UI-USR-2FA-004",
        "title": "Читач без users.update не бачить кнопку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-004",
        "executedAt": "2026-12-15T14:11:58.402934"
      },
      {
        "id": 21941,
        "testId": "TC-USR-2FA-001",
        "title": "Повторний reset без OTP не змінює профілі й доступ",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-001",
        "executedAt": "2026-12-15T14:11:58.437947"
      },
      {
        "id": 21942,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-15T14:11:58.476825"
      },
      {
        "id": 21943,
        "testId": "TC-USR-2FA-003",
        "title": "Невідомий ID повертає контрольовану помилку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-003",
        "executedAt": "2026-12-15T14:11:58.519039"
      },
      {
        "id": 21944,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-15T14:11:58.560725"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

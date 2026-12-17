# Дані TCM

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 298,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 298,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261215-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 53,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-15T14:12:16.871343",
    "completedAt": "2026-12-15T14:12:17.082689",
    "createdAt": "2026-12-15T14:12:16.871454",
    "items": [
      {
        "id": 17950,
        "testId": "TC-UI-USR-2FA-001",
        "title": "Точний напис кнопки Скинути 2FA у профілі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-001",
        "executedAt": "2026-12-15T14:12:16.896379"
      },
      {
        "id": 17951,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-15T14:12:16.920146"
      },
      {
        "id": 17952,
        "testId": "TC-UI-USR-2FA-003",
        "title": "Скасування не скидає налаштований TOTP",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-003",
        "executedAt": "2026-12-15T14:12:16.943737"
      },
      {
        "id": 17953,
        "testId": "TC-UI-USR-2FA-004",
        "title": "Читач без users.update не бачить кнопку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-004",
        "executedAt": "2026-12-15T14:12:16.968608"
      },
      {
        "id": 17954,
        "testId": "TC-USR-2FA-001",
        "title": "Повторний reset без OTP не змінює профілі й доступ",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-001",
        "executedAt": "2026-12-15T14:12:16.99177"
      },
      {
        "id": 17955,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-15T14:12:17.017695"
      },
      {
        "id": 17956,
        "testId": "TC-USR-2FA-003",
        "title": "Невідомий ID повертає контрольовану помилку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-003",
        "executedAt": "2026-12-15T14:12:17.040854"
      },
      {
        "id": 17957,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-15T14:12:17.063395"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 516,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 516,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261207-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 115,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-07T16:00:20.108963",
    "completedAt": "2026-12-07T16:00:20.499478",
    "createdAt": "2026-12-07T16:00:20.109074",
    "items": [
      {
        "id": 21248,
        "testId": "TC-UI-USR-2FA-001",
        "title": "Точний напис кнопки Скинути 2FA у профілі",
        "status": "FAIL",
        "actualResult": "\n              \nexpected: \"Скинути 2FA\"\n but was: \"Скинути MFA\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-001",
        "executedAt": "2026-12-07T16:00:20.148342"
      },
      {
        "id": 21249,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n    at runNextTicks (node:internal/process/task_queues:65:5)\n    at process.processImmediate (node:internal/timers:459:9)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-07T16:00:20.199075"
      },
      {
        "id": 21250,
        "testId": "TC-UI-USR-2FA-003",
        "title": "Скасування не скидає налаштований TOTP",
        "status": "FAIL",
        "actualResult": "\n              Invalid authenticator secret encoding\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-003",
        "executedAt": "2026-12-07T16:00:20.2423"
      },
      {
        "id": 21251,
        "testId": "TC-UI-USR-2FA-004",
        "title": "Читач без users.update не бачить кнопку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-004",
        "executedAt": "2026-12-07T16:00:20.286274"
      },
      {
        "id": 21252,
        "testId": "TC-USR-2FA-001",
        "title": "Повторний reset без OTP не змінює профілі й доступ",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-001",
        "executedAt": "2026-12-07T16:00:20.331761"
      },
      {
        "id": 21253,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "FAIL",
        "actualResult": "\n              Invalid authenticator secret encoding\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-07T16:00:20.375788"
      },
      {
        "id": 21254,
        "testId": "TC-USR-2FA-003",
        "title": "Невідомий ID повертає контрольовану помилку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-003",
        "executedAt": "2026-12-07T16:00:20.429912"
      },
      {
        "id": 21255,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "FAIL",
        "actualResult": "\n              Invalid authenticator secret encoding\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-07T16:00:20.469244"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

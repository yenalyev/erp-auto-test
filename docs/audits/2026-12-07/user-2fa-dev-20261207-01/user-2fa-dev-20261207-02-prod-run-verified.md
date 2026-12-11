# Дані TCM

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 518,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 518,
    "name": "AUTO Скинути 2FA — ERP dev — user-2fa-dev-20261207-02",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 115,
    "testPlanName": "AUTO TP REQ-ADM-USERS-2FA",
    "startedAt": "2026-12-07T16:02:56.205773",
    "completedAt": "2026-12-07T16:02:56.429563",
    "createdAt": "2026-12-07T16:02:56.205879",
    "items": [
      {
        "id": 21264,
        "testId": "TC-UI-USR-2FA-002",
        "title": "Скидання налаштованої 2FA й обов'язкове повторне налаштування",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-002",
        "executedAt": "2026-12-07T16:02:56.245354"
      },
      {
        "id": 21265,
        "testId": "TC-UI-USR-2FA-003",
        "title": "Скасування не скидає налаштований TOTP",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-USR-2FA-003",
        "executedAt": "2026-12-07T16:02:56.306474"
      },
      {
        "id": 21266,
        "testId": "TC-USR-2FA-002",
        "title": "API не дозволяє скинути 2FA читачеві й анонімному клієнту",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-002",
        "executedAt": "2026-12-07T16:02:56.352795"
      },
      {
        "id": 21267,
        "testId": "TC-USR-2FA-004",
        "title": "Конкурентні скидання зберігають обов'язковий enrollment",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13697408161051196732\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-USR-2FA-004",
        "executedAt": "2026-12-07T16:02:56.397839"
      }
    ]
  },
  "configurationFailures": [],
  "verified": true
}
```

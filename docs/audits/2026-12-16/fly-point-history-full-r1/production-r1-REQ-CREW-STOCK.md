# production r1-REQ-CREW-STOCK

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 666,
    "name": "AUTO Історія операцій точки — dev — fp-history-full-dev-20261216-r1-card",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 111,
    "testPlanName": "AUTO TP REQ-CREW-STOCK",
    "startedAt": "2026-12-16T12:46:00.758037",
    "completedAt": "2026-12-16T12:46:00.89069",
    "createdAt": "2026-12-16T12:46:00.758754",
    "items": [
      {
        "id": 22232,
        "testId": "TC-UI-FLY-POINTS-005",
        "title": "Картка точки відкриває її дані",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=7DiVSZSsnwHNg-9smSfeq9WYRnVrM5VO1j2-jX3w5GQ%3D&…\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-005",
        "executedAt": "2026-12-16T14:36:34"
      },
      {
        "id": 22233,
        "testId": "TC-UI-FLY-POINTS-006",
        "title": "Таблиця залишків вибраної точки після переходу з історії",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=5VWTPPjUHzpbzZHIdaOFuYS4KvE9L2bjqc86NEGYtDU%3D&…\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-UI-FLY-POINTS-006",
        "executedAt": "2026-12-16T14:37:04"
      }
    ]
  },
  "importResponse": {
    "runId": 666,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-UI-FLY-POINTS-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-UI-FLY-POINTS-006",
      "executionStatus": "FAIL"
    }
  ]
}
```

# stage r1-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 338,
    "name": "AUTO Історія операцій точки — dev — fp-history-full-dev-20261216-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T12:46:05.859465",
    "completedAt": "2026-12-16T12:46:06.770045",
    "createdAt": "2026-12-16T12:46:05.860125",
    "items": [
      {
        "id": 18212,
        "testId": "TC-FP-HIST-API-001",
        "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-001",
        "executedAt": "2026-12-16T14:28:11"
      },
      {
        "id": 18213,
        "testId": "TC-FP-HIST-API-002",
        "title": "Надходження заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-002",
        "executedAt": "2026-12-16T14:26:04"
      },
      {
        "id": 18214,
        "testId": "TC-FP-HIST-API-003",
        "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
        "status": "FAIL",
        "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  [18463L, 18461L, 18462L, 18465L, 18467L, 18468L, 18464L]\nto contain exactly in any order:\n  [18467L, 18468L]\nbut the following elements were unexpected:\n  [18463L, 18461L, 18462L, 18465L, 18464L]\nat FlyPointOperationHistoryApiTest.lambda$historyFiltersResourcePeriodCounterpartySupplierAndType$9(FlyPointOperationHistoryApiTest.java:470)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-003",
        "executedAt": "2026-12-16T14:28:04"
      },
      {
        "id": 18215,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-16T14:31:05"
      },
      {
        "id": 18216,
        "testId": "TC-FP-HIST-API-005",
        "title": "Одночасна видача понад доступний залишок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-005",
        "executedAt": "2026-12-16T14:27:10"
      },
      {
        "id": 18217,
        "testId": "TC-FP-HIST-API-006",
        "title": "Ізоляція історії за правами локацій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-006",
        "executedAt": "2026-12-16T14:28:24"
      },
      {
        "id": 18218,
        "testId": "TC-FP-HIST-API-007",
        "title": "Списання малоцінного ресурсу та скасування в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-007",
        "executedAt": "2026-12-16T14:28:42"
      },
      {
        "id": 18219,
        "testId": "TC-FP-HIST-API-008",
        "title": "Видача заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-008",
        "executedAt": "2026-12-16T14:25:05"
      },
      {
        "id": 18220,
        "testId": "TC-FP-HIST-API-009",
        "title": "Надзвичайна подія безпосередньо на точці та скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-009",
        "executedAt": "2026-12-16T14:28:19"
      },
      {
        "id": 18221,
        "testId": "TC-FP-HIST-API-010",
        "title": "Проведене списання Файти відображається в історії точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-010",
        "executedAt": "2026-12-16T14:27:02"
      },
      {
        "id": 18222,
        "testId": "TC-FP-HIST-API-011",
        "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-011",
        "executedAt": "2026-12-16T14:27:18"
      },
      {
        "id": 18223,
        "testId": "TC-FP-HIST-API-012",
        "title": "Найраніше надходження заднім числом без знімка: послідовний контроль",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-012",
        "executedAt": "2026-12-16T14:30:06"
      },
      {
        "id": 18224,
        "testId": "TC-FP-HIST-API-013",
        "title": "Кілька рухів найранішого дня без знімка та приховані фільтром сусіди",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-013",
        "executedAt": "2026-12-16T14:28:48"
      },
      {
        "id": 18225,
        "testId": "TC-FP-HIST-API-014",
        "title": "Початковий знімок і кілька рухів найранішого дня з фільтрами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-014",
        "executedAt": "2026-12-16T14:29:04"
      },
      {
        "id": 18226,
        "testId": "TC-FP-HIST-API-015",
        "title": "Списання Файти від прикріпленого екіпажу входить у повну денну історію точки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-015",
        "executedAt": "2026-12-16T14:24:49"
      },
      {
        "id": 18227,
        "testId": "TC-FP-HIST-UI-002",
        "title": "Денні колонки, поля відбору та розгорнута операція",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-002",
        "executedAt": "2026-12-16T14:33:11"
      },
      {
        "id": 18228,
        "testId": "TC-FP-HIST-UI-003",
        "title": "Знаки, кольори, фільтри, початковий порядок і залишок у UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-003",
        "executedAt": "2026-12-16T14:33:18"
      },
      {
        "id": 18229,
        "testId": "TC-FP-HIST-UI-004",
        "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-004",
        "executedAt": "2026-12-16T14:34:00"
      },
      {
        "id": 18230,
        "testId": "TC-FP-HIST-UI-005",
        "title": "Найраніший день без знімка: деталі, денні кінці й UI-фільтри",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15388942042358550738\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Точки вильоту\")).first() to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Ffly-points\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=GURRdwMnu_ubMNzQYt0eZ2BTICKD-6aKR7VsIZmaDz8%3D&…\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-005",
        "executedAt": "2026-12-16T14:35:14"
      },
      {
        "id": 18231,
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
        "id": 18232,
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
    "runId": 338,
    "matched": 21,
    "created": 21,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-015",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-010",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-011",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-013",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-014",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-012",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-UI-005",
      "executionStatus": "FAIL"
    },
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

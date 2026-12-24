# stage-tr-user-role-dev-20261218-r2-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 456,
    "name": "AUTO Комірник: заявки на транспорт — tr-user-role-dev-20261218-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 73,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-18T08:22:42.652539",
    "completedAt": "2026-12-18T08:22:42.880561",
    "createdAt": "2026-12-18T08:22:42.652673",
    "items": [
      {
        "id": 18841,
        "testId": "TC-TR-ROLE-UI-001",
        "title": "Названа роль комірника дозволяє створення через API",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-001",
        "executedAt": "2026-12-18T10:19:22"
      },
      {
        "id": 18842,
        "testId": "TC-TR-ROLE-UI-002",
        "title": "Без ролі валідний POST заявки відхилено",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-002",
        "executedAt": "2026-12-18T10:19:31"
      },
      {
        "id": 18843,
        "testId": "TC-TR-ROLE-UI-003",
        "title": "Відкликання та повернення користувацької ролі контролюють API",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-003",
        "executedAt": "2026-12-18T10:19:40"
      },
      {
        "id": 18844,
        "testId": "TC-TR-ROLE-UI-004",
        "title": "Комірник із роллю надсилає заявку через реальний UI",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-my-create\\\"]\")\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-004",
        "executedAt": "2026-12-18T10:20:14"
      },
      {
        "id": 18845,
        "testId": "TC-TR-ROLE-UI-005",
        "title": "Без ролі UI і прямий URL не дозволяють створення",
        "status": "FAIL",
        "actualResult": "\n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-005",
        "executedAt": "2026-12-18T10:20:50"
      },
      {
        "id": 18846,
        "testId": "TC-TR-ROLE-UI-006",
        "title": "Відкликання ролі блокує submit уже відкритої форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-006",
        "executedAt": "2026-12-18T10:21:24"
      }
    ]
  },
  "importResponse": {
    "runId": 456,
    "matched": 6,
    "created": 6,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-ROLE-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-006",
      "executionStatus": "PASS"
    }
  ],
  "verified": true
}
```

# prod-battalion-internal-requests-dev-20261124-r3

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-dev-20261124-r3",
    "runName": "battalion-internal-requests-dev-20261124-r3",
    "environment": "dev",
    "suite": "battalion-internal-requests",
    "featureId": 201,
    "results": [
      {
        "testCaseId": "TC-BIR-API-001",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:08:52",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-002",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:09:02",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-003",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:09:00",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-004",
        "status": "PASS",
        "durationMs": 6334,
        "executedAt": "2026-11-24T21:07:57",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-005",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:08:56",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-006",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:08:54",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-007",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T21:08:58",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-008",
        "status": "PASS",
        "durationMs": 18607,
        "executedAt": "2026-11-24T21:08:08",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-009",
        "status": "PASS",
        "durationMs": 19954,
        "executedAt": "2026-11-24T21:08:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-UI-001",
        "status": "FAIL",
        "durationMs": 54663,
        "executedAt": "2026-11-24T21:10:33",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:1071:23)\n    at FrameDispatcher.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:171:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Оберіть ресурс...\")\n\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-002",
        "status": "FAIL",
        "durationMs": 53943,
        "executedAt": "2026-11-24T21:11:29",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:1071:23)\n    at FrameDispatcher.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:171:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Оберіть ресурс...\")\n\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-003",
        "status": "FAIL",
        "durationMs": 44476210,
        "executedAt": "2026-11-24T21:12:23",
        "errorMessage": "\n              Connection refused: getsockopt\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-004",
        "status": "PASS",
        "durationMs": 36440,
        "executedAt": "2026-11-25T09:34:01",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-UI-005",
        "status": "FAIL",
        "durationMs": 39199,
        "executedAt": "2026-11-25T09:34:39",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://tcm.local",
    "run": {
      "id": 367,
      "name": "AUTO battalion-internal-requests-dev-20261124-r3",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 83,
      "testPlanName": "AUTO TP REQ-BAT-INTERNAL-REQUESTS",
      "startedAt": "2026-11-25T07:38:18.260595",
      "completedAt": "2026-11-25T07:38:19.18481",
      "createdAt": "2026-11-25T07:38:18.262139",
      "items": [
        {
          "id": 20360,
          "testId": "TC-BIR-API-001",
          "title": "scoped create/read, відмова без create та на чужому складі.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-001",
          "executedAt": "2026-11-24T21:08:52"
        },
        {
          "id": 20361,
          "testId": "TC-BIR-API-002",
          "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-002",
          "executedAt": "2026-11-24T21:09:02"
        },
        {
          "id": 20362,
          "testId": "TC-BIR-API-003",
          "title": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-003",
          "executedAt": "2026-11-24T21:09:00"
        },
        {
          "id": 20363,
          "testId": "TC-BIR-API-004",
          "title": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-004",
          "executedAt": "2026-11-24T21:07:57"
        },
        {
          "id": 20364,
          "testId": "TC-BIR-API-005",
          "title": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-005",
          "executedAt": "2026-11-24T21:08:56"
        },
        {
          "id": 20365,
          "testId": "TC-BIR-API-006",
          "title": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-006",
          "executedAt": "2026-11-24T21:08:54"
        },
        {
          "id": 20366,
          "testId": "TC-BIR-API-007",
          "title": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-007",
          "executedAt": "2026-11-24T21:08:58"
        },
        {
          "id": 20367,
          "testId": "TC-BIR-API-008",
          "title": "barrier, перекриття, GET обох запитів, Δstock=0.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-008",
          "executedAt": "2026-11-24T21:08:08"
        },
        {
          "id": 20368,
          "testId": "TC-BIR-API-009",
          "title": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-009",
          "executedAt": "2026-11-24T21:08:29"
        },
        {
          "id": 20369,
          "testId": "TC-BIR-UI-001",
          "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:1071:23)\n    at FrameDispatcher.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:171:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Оберіть ресурс...\")\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-001",
          "executedAt": "2026-11-24T21:10:33"
        },
        {
          "id": 20370,
          "testId": "TC-BIR-UI-002",
          "title": "UI submit 11 із 10 не створює запиту.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:1071:23)\n    at FrameDispatcher.fill (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:171:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Оберіть ресурс...\")\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-002",
          "executedAt": "2026-11-24T21:11:29"
        },
        {
          "id": 20371,
          "testId": "TC-BIR-UI-003",
          "title": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
          "status": "FAIL",
          "actualResult": "\n              Connection refused: getsockopt\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-003",
          "executedAt": "2026-11-24T21:12:23"
        },
        {
          "id": 20372,
          "testId": "TC-BIR-UI-004",
          "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-004",
          "executedAt": "2026-11-25T09:34:01"
        },
        {
          "id": 20373,
          "testId": "TC-BIR-UI-005",
          "title": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-13024531768356379805\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-005",
          "executedAt": "2026-11-25T09:34:39"
        }
      ]
    },
    "importResponse": {
      "runId": 367,
      "matched": 14,
      "created": 14,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BIR-API-001",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-002",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-003",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-005",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-006",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-007",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-008",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-009",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-UI-001",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-UI-002",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-UI-003",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-UI-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-UI-005",
        "executionStatus": "FAIL"
      }
    ]
  },
  "configurationFailures": [
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Shipment cleanup 27802\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:248)\n            "
    },
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Close requests\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:258)\n            "
    }
  ]
}
```

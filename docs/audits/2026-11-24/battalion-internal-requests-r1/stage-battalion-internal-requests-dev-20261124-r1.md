# stage-battalion-internal-requests-dev-20261124-r1

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-dev-20261124-r1",
    "runName": "battalion-internal-requests-dev-20261124-r1",
    "environment": "dev",
    "suite": "battalion-internal-requests",
    "featureId": 199,
    "results": [
      {
        "testCaseId": "TC-BIR-API-001",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:19",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-002",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:20",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-003",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:20",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-004",
        "status": "PASS",
        "durationMs": 7260,
        "executedAt": "2026-11-24T17:48:10",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-005",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:19",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-006",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:19",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-007",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:20",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-008",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:18",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-009",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:48:18",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-001",
        "status": "FAIL",
        "durationMs": 53424,
        "executedAt": "2026-11-24T17:49:51",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-002",
        "status": "FAIL",
        "durationMs": 53579,
        "executedAt": "2026-11-24T17:50:46",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-003",
        "status": "PASS",
        "durationMs": 20461,
        "executedAt": "2026-11-24T17:51:40",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-UI-004",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-24T17:52:01",
        "errorMessage": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 14\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 458,
      "name": "AUTO battalion-internal-requests-dev-20261124-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 105,
      "testPlanName": "AUTO TP REQ-BAT-INTERNAL-REQUESTS",
      "startedAt": "2026-11-24T19:03:55.224886",
      "completedAt": "2026-11-24T19:03:55.935967",
      "createdAt": "2026-11-24T19:03:55.225556",
      "items": [
        {
          "id": 22427,
          "testId": "TC-BIR-API-001",
          "title": "scoped create/read, відмова без create та на чужому складі.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-001",
          "executedAt": "2026-11-24T17:48:19"
        },
        {
          "id": 22428,
          "testId": "TC-BIR-API-002",
          "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-002",
          "executedAt": "2026-11-24T17:48:20"
        },
        {
          "id": 22429,
          "testId": "TC-BIR-API-003",
          "title": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-003",
          "executedAt": "2026-11-24T17:48:20"
        },
        {
          "id": 22430,
          "testId": "TC-BIR-API-004",
          "title": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-004",
          "executedAt": "2026-11-24T17:48:10"
        },
        {
          "id": 22431,
          "testId": "TC-BIR-API-005",
          "title": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-005",
          "executedAt": "2026-11-24T17:48:19"
        },
        {
          "id": 22432,
          "testId": "TC-BIR-API-006",
          "title": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-006",
          "executedAt": "2026-11-24T17:48:19"
        },
        {
          "id": 22433,
          "testId": "TC-BIR-API-007",
          "title": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-007",
          "executedAt": "2026-11-24T17:48:20"
        },
        {
          "id": 22434,
          "testId": "TC-BIR-API-008",
          "title": "barrier, перекриття, GET обох запитів, Δstock=0.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-008",
          "executedAt": "2026-11-24T17:48:18"
        },
        {
          "id": 22435,
          "testId": "TC-BIR-API-009",
          "title": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-009",
          "executedAt": "2026-11-24T17:48:18"
        },
        {
          "id": 22436,
          "testId": "TC-BIR-UI-001",
          "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-001",
          "executedAt": "2026-11-24T17:49:51"
        },
        {
          "id": 22437,
          "testId": "TC-BIR-UI-002",
          "title": "UI submit 11 із 10 не створює запиту.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-6818755676562481158\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-002",
          "executedAt": "2026-11-24T17:50:46"
        },
        {
          "id": 22438,
          "testId": "TC-BIR-UI-003",
          "title": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-003",
          "executedAt": "2026-11-24T17:51:40"
        },
        {
          "id": 22439,
          "testId": "TC-BIR-UI-004",
          "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-004",
          "executedAt": "2026-11-24T17:52:01"
        }
      ]
    },
    "importResponse": {
      "runId": 458,
      "matched": 13,
      "created": 13,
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
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BIR-API-009",
        "executionStatus": "SKIPPED"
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
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-UI-004",
        "executionStatus": "SKIPPED"
      }
    ]
  },
  "configurationFailures": [
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 13\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (11 failures)\n-- failure 1 --Close requests\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:244)\n-- failure 2 --\n[Archive 7733] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:251)\n-- failure 3 --\n[GET archived 7733] \nExpecting value to be false but was true\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:252)\n-- failure 4 --\n[Archive 7732] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:251)\n-- failure 5 --\n[GET archived 7732] \nExpecting value to be false but was true\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:252)\n-- failure 6 --\n[Archive 7731] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:251)\n-- failure 7 --\n[GET archived 7731] \nExpecting value to be false but was true\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:252)\n-- failure 8 --\n[Archive 7730] \nExpecting value to be true but was false\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:251)\n-- failure 9 --\n[GET archived 7730] \nExpecting value to be false but was true\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:252)\n-- failure 10 --Category cleanup 154\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:262)\n-- failure 11 --Category cleanup 155\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:262)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 14\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "closeScenarioRequests",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (1 failure)\n-- failure 1 --Request cleanup 14\nat BattalionInternalRequestFixture.closeRequests(BattalionInternalRequestFixture.java:230)\n            "
    },
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              \nMultiple Failures (3 failures)\n-- failure 1 --Close requests\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:244)\n-- failure 2 --Category cleanup 156\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:262)\n-- failure 3 --Category cleanup 157\nat BattalionInternalRequestFixture.cleanup(BattalionInternalRequestFixture.java:262)\n            "
    }
  ]
}
```

# stage-battalion-internal-requests-dev-20261125-ui-base

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-dev-20261125-ui-base",
    "runName": "battalion-internal-requests-dev-20261125-ui-base",
    "environment": "dev",
    "suite": "battalion-internal-requests",
    "featureId": 199,
    "results": [
      {
        "testCaseId": "TC-BIR-UI-001",
        "status": "FAIL",
        "durationMs": 27941,
        "executedAt": "2026-11-25T09:39:27",
        "errorMessage": "\n              Locator expected to contain text: 3\nReceived: \n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-create-stock-requester-7475\\\"]\")\n    3 × locator resolved to <input readonly value=\"\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/80 fi…/>\n      - unexpected value \"\"\n    6 × locator resolved to <input readonly value=\"3 шт\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/8…/>\n      - unexpected value \"\"\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-002",
        "status": "FAIL",
        "durationMs": 18508,
        "executedAt": "2026-11-25T09:39:57",
        "errorMessage": "\n              [Cannot save above supplier stock: [{\"id\":31,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171251Z\",\"updatedAt\":\"2026-11-25T07:40:15.566171251Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":0,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-003",
        "status": "PASS",
        "durationMs": 20080,
        "executedAt": "2026-11-25T09:40:19",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-UI-004",
        "status": "FAIL",
        "durationMs": 24723,
        "executedAt": "2026-11-25T09:40:40",
        "errorMessage": "\n              Locator expected to have value: 4\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByPlaceholder(\"Кількість\").first()\n            "
      },
      {
        "testCaseId": "TC-BIR-UI-005",
        "status": "FAIL",
        "durationMs": 40719,
        "executedAt": "2026-11-25T09:41:07",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 462,
      "name": "AUTO battalion-internal-requests-dev-20261125-ui-base",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 105,
      "testPlanName": "AUTO TP REQ-BAT-INTERNAL-REQUESTS",
      "startedAt": "2026-11-25T07:43:24.778417",
      "completedAt": "2026-11-25T07:43:25.232603",
      "createdAt": "2026-11-25T07:43:24.77876",
      "items": [
        {
          "id": 22477,
          "testId": "TC-BIR-UI-001",
          "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to contain text: 3\nReceived: \n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-create-stock-requester-7475\\\"]\")\n    3 × locator resolved to <input readonly value=\"\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/80 fi…/>\n      - unexpected value \"\"\n    6 × locator resolved to <input readonly value=\"3 шт\" tabindex=\"-1\" data-slot=\"input\" data-testid=\"location-request-create-stock-requester-7475\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled:bg-input/8…/>\n      - unexpected value \"\"\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-001",
          "executedAt": "2026-11-25T09:39:27"
        },
        {
          "id": 22478,
          "testId": "TC-BIR-UI-002",
          "title": "UI submit 11 із 10 не створює запиту.",
          "status": "FAIL",
          "actualResult": "\n              [Cannot save above supplier stock: [{\"id\":31,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7775,\"name\":\"bir-5f6a298a-requester-loc_1795592305544_T3\"},\"supplierStorage\":{\"id\":7776,\"name\":\"bir-5f6a298a-supplier-loc_1795592305975_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-a93bac3652e2\",\"createdAt\":\"2026-11-25T07:40:15.566171251Z\",\"updatedAt\":\"2026-11-25T07:40:15.566171251Z\",\"lines\":[{\"id\":32,\"resource\":{\"id\":7475,\"name\":\"bir-5f6a298a-resource_1795592310104_T3\"},\"unit\":\"шт\",\"requestedAmount\":11,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":0,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-002",
          "executedAt": "2026-11-25T09:39:57"
        },
        {
          "id": 22479,
          "testId": "TC-BIR-UI-003",
          "title": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-003",
          "executedAt": "2026-11-25T09:40:19"
        },
        {
          "id": 22480,
          "testId": "TC-BIR-UI-004",
          "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to have value: 4\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByPlaceholder(\"Кількість\").first()\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-004",
          "executedAt": "2026-11-25T09:40:40"
        },
        {
          "id": 22481,
          "testId": "TC-BIR-UI-005",
          "title": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5507953092370621474\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"location-request-tab-outgoing\\\"]\") to be visible\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-UI-005",
          "executedAt": "2026-11-25T09:41:07"
        }
      ]
    },
    "importResponse": {
      "runId": 462,
      "matched": 5,
      "created": 5,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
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
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-UI-005",
        "executionStatus": "FAIL"
      }
    ]
  },
  "configurationFailures": []
}
```

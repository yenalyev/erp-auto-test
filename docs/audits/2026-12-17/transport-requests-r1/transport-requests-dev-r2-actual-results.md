# transport-requests-dev-r2-actual-results

```json
{
  "payload": {
    "remoteRunId": "transport-requests-dev-r2",
    "environment": "dev",
    "suite": "transport-requests",
    "runName": "Заявки на транспорт — transport-requests-dev-r2",
    "results": [
      {
        "testCaseId": "TC-TR-UI-007",
        "status": "FAIL",
        "durationMs": 32856,
        "executedAt": "2026-12-17T13:28:18",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            "
      },
      {
        "testCaseId": "TC-TR-UI-004",
        "status": "PASS",
        "durationMs": 10333,
        "executedAt": "2026-12-17T13:28:51",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-UI-005",
        "status": "FAIL",
        "durationMs": 32346,
        "executedAt": "2026-12-17T13:29:03",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            "
      },
      {
        "testCaseId": "TC-TR-UI-001",
        "status": "FAIL",
        "durationMs": 9091,
        "executedAt": "2026-12-17T13:29:36",
        "errorMessage": "\n              Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\"\n            "
      },
      {
        "testCaseId": "TC-TR-UI-002",
        "status": "PASS",
        "durationMs": 7964,
        "executedAt": "2026-12-17T13:29:48",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-UI-006",
        "status": "FAIL",
        "durationMs": 32125,
        "executedAt": "2026-12-17T13:29:56",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            "
      },
      {
        "testCaseId": "TC-TR-UI-003",
        "status": "PASS",
        "durationMs": 7292,
        "executedAt": "2026-12-17T13:30:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-005",
        "status": "PASS",
        "durationMs": 6587,
        "executedAt": "2026-12-17T13:26:10",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-001",
        "status": "PASS",
        "durationMs": 5448,
        "executedAt": "2026-12-17T13:26:17",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-009",
        "status": "PASS",
        "durationMs": 6348,
        "executedAt": "2026-12-17T13:26:22",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-008",
        "status": "PASS",
        "durationMs": 3031,
        "executedAt": "2026-12-17T13:26:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-010",
        "status": "PASS",
        "durationMs": 4303,
        "executedAt": "2026-12-17T13:26:32",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-003",
        "status": "PASS",
        "durationMs": 3796,
        "executedAt": "2026-12-17T13:26:36",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-002",
        "status": "FAIL",
        "durationMs": 7527,
        "executedAt": "2026-12-17T13:26:40",
        "errorMessage": "\n              [Required fields and invalid cargo] \nExpecting empty but was: [\"loadingDate -> HTTP 200\", \"loadingTime -> HTTP 200\"]\n            "
      },
      {
        "testCaseId": "TC-TR-API-006",
        "status": "PASS",
        "durationMs": 38266,
        "executedAt": "2026-12-17T13:26:47",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-007",
        "status": "PASS",
        "durationMs": 4341,
        "executedAt": "2026-12-17T13:27:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-004",
        "status": "PASS",
        "durationMs": 975,
        "executedAt": "2026-12-17T13:27:30",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```

# Execution evidence

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "nav-20261218-service-head-category-routes-20261218-r1",
    "runName": "Equipment service requests / service-head-category-routes-20261218-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-016",
        "status": "FAIL",
        "durationMs": 46570,
        "executedAt": "2026-12-18T15:00:14",
        "errorMessage": "Page URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\""
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-017",
        "status": "FAIL",
        "durationMs": 62182,
        "executedAt": "2026-12-18T15:01:37",
        "errorMessage": "TEST FLOW TIMEOUT: form closed after UI category selection before explicit save click; test timed out waiting for equipment-form-submit, GET persistence not reached. Not proof of a category API defect. Diagnostic retest: service-head-direct-category-20261218-r2\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-form-submit\\\"]\")\n"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "nav-20261218-service-head-direct-category-20261218-r2",
    "runName": "Equipment service requests / service-head-direct-category-20261218-r2",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-017",
        "status": "PASS",
        "durationMs": 43513,
        "executedAt": "2026-12-18T15:05:51",
        "errorMessage": null
      }
    ]
  }
]
```

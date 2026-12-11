# Дані TCM

```json
{
  "request": {
    "remoteRunId": "user-2fa-dev-20261207-01",
    "runName": "Скинути 2FA — ERP dev — user-2fa-dev-20261207-01",
    "featureId": 218,
    "environment": "dev",
    "suite": "users",
    "results": [
      {
        "testCaseId": "TC-UI-USR-2FA-003",
        "status": "FAIL",
        "durationMs": 6991,
        "errorMessage": "\n              Invalid authenticator secret encoding\n            "
      },
      {
        "testCaseId": "TC-UI-USR-2FA-001",
        "status": "FAIL",
        "durationMs": 7849,
        "errorMessage": "\n              \nexpected: \"Скинути 2FA\"\n but was: \"Скинути MFA\"\n            "
      },
      {
        "testCaseId": "TC-UI-USR-2FA-004",
        "status": "PASS",
        "durationMs": 14267,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-UI-USR-2FA-002",
        "status": "FAIL",
        "durationMs": 40088,
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11717988505446489037\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n    at runNextTicks (node:internal/process/task_queues:65:5)\n    at process.processImmediate (node:internal/timers:459:9)\n}\nCall log:\n-   - waiting for locator(\"#saveTOTP, #kc-form-buttons input[type='submit'], #kc-form-buttons button[type='submit']\").first()\n\n            "
      },
      {
        "testCaseId": "TC-USR-2FA-004",
        "status": "FAIL",
        "durationMs": 24631,
        "errorMessage": "\n              Invalid authenticator secret encoding\n            "
      },
      {
        "testCaseId": "TC-USR-2FA-002",
        "status": "FAIL",
        "durationMs": 12991,
        "errorMessage": "\n              Invalid authenticator secret encoding\n            "
      },
      {
        "testCaseId": "TC-USR-2FA-001",
        "status": "PASS",
        "durationMs": 12702,
        "errorMessage": null
      },
      {
        "testCaseId": "TC-USR-2FA-003",
        "status": "PASS",
        "durationMs": 4765,
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```

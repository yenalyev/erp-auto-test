# Retest actual results

```json
{
  "projectId": 1,
  "runName": "CPMA-5854 dev retest 02 (before layout assertion)",
  "environment": "dev",
  "suite": "equipment-bulk-edit",
  "buildName": "Maven",
  "remoteRunId": "cpma-5854-dev-20261211-02-retest",
  "importSource": "RUNNER_FALLBACK",
  "results": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 13280,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:22:11"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 7917,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:22:38"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 8000,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:22:57"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 27722,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:23:16"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "PASS",
      "durationMs": 18223,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:24:01"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "PASS",
      "durationMs": 27300,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:24:31"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "FAIL",
      "durationMs": 39067,
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText(\"Назва\")).first()\n\nTest selector issue; no product conclusion. Visual review separately discovered horizontal overflow; strengthened regression follows.",
      "executedAt": "2026-12-11T17:25:18"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "PASS",
      "durationMs": 14704,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:26:09"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 6584,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:26:36"
    }
  ]
}
```

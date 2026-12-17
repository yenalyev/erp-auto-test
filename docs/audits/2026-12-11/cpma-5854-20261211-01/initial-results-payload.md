# Initial actual results

```json
{
  "projectId": 1,
  "runName": "CPMA-5854 initial dev 20261211-01 (test corrections required)",
  "environment": "dev",
  "suite": "equipment-bulk-edit",
  "buildName": "Maven",
  "remoteRunId": "cpma-5854-dev-20261211-01-initial",
  "importSource": "RUNNER_FALLBACK",
  "results": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 12256,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:17:05"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 5862,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:17:30"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 5482,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:17:47"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "FAIL",
      "durationMs": 6696,
      "errorMessage": "Unknown canonical permission keys: [storage.read]\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
      "executedAt": "2026-12-11T17:18:03"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "PASS",
      "durationMs": 5409,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:18:20"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "FAIL",
      "durationMs": 599,
      "errorMessage": "\r\nexpected: \"eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна \"\r\n but was: \"eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна\"\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
      "executedAt": "2026-12-11T17:18:35"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "FAIL",
      "durationMs": 37285,
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText(\"Назва\")).first().getByRole(AriaRole.BUTTON)\n\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
      "executedAt": "2026-12-11T17:18:45"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "FAIL",
      "durationMs": 6521,
      "errorMessage": "Unknown canonical permission keys: [storage.read]\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
      "executedAt": "2026-12-11T17:19:34"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 6115,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:19:52"
    }
  ]
}
```

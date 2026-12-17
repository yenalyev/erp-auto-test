```json
{
  "projectId": 1,
  "featureId": 238,
  "environment": "dev",
  "suite": "write-off-ux",
  "remoteRunId": "write-off-ux-r3-REQ-WRITEOFF-UX",
  "runName": "write-off-ux-r3",
  "results": [
    {
      "testCaseId": "TC-WOUX-UI-002",
      "status": "FAIL",
      "durationMs": 41007,
      "executedAt": "2026-12-17T16:13:17",
      "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-filter-categories-item-1\\\"]\")\n\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-004",
      "status": "FAIL",
      "durationMs": 12723,
      "executedAt": "2026-12-17T16:13:58",
      "errorMessage": "\n              Locator expected to contain regex: Списань:\\s*1(?:\\s|$)\nReceived: Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-statistics\\\"]\")\n    9 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год\"\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-005",
      "status": "FAIL",
      "durationMs": 12878,
      "executedAt": "2026-12-17T16:14:11",
      "errorMessage": "\n              Locator expected to contain regex: Списань:\\s*0(?:\\s|$)\nReceived: Списань: 0Позицій ресурсів: 0Людино-годин: 0 год\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-statistics\\\"]\")\n    2 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 2Позицій ресурсів: 2Людино-годин: 3 год\"\n    7 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 0Позицій ресурсів: 0Людино-годин: 0 год\"\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-003",
      "status": "FAIL",
      "durationMs": 15286,
      "executedAt": "2026-12-17T16:14:25",
      "errorMessage": "\n              Locator expected to contain regex: Списань:\\s*1(?:\\s|$)\nReceived: Списань: 1Позицій ресурсів: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"low-value-write-off-statistics\\\"]\")\n    9 × locator resolved to <div data-testid=\"low-value-write-off-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 1Позицій ресурсів: 1\"\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-001",
      "status": "FAIL",
      "durationMs": 13413,
      "executedAt": "2026-12-17T16:14:41",
      "errorMessage": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Люди · люд-год\").setExact(true))\n            "
    }
  ]
}
```

```json
{
  "projectId": 1,
  "featureId": 238,
  "environment": "dev",
  "suite": "write-off-ux",
  "remoteRunId": "write-off-ux-r2-REQ-WRITEOFF-UX",
  "runName": "write-off-ux-r2",
  "results": [
    {
      "testCaseId": "TC-WOUX-UI-002",
      "status": "FAIL",
      "durationMs": 39419,
      "executedAt": "2026-12-17T16:07:37",
      "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-filter-categories-item-1\\\"]\")\n\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-004",
      "status": "PASS",
      "durationMs": 22586,
      "executedAt": "2026-12-17T16:08:17"
    },
    {
      "testCaseId": "TC-WOUX-UI-005",
      "status": "FAIL",
      "durationMs": 30457,
      "executedAt": "2026-12-17T16:08:40",
      "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-003",
      "status": "FAIL",
      "durationMs": 15367,
      "executedAt": "2026-12-17T16:09:12",
      "errorMessage": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-radix-popper-content-wrapper] [data-slot='calendar']\").first().locator(\"button[data-day='17.12.2026'], button[data-day='17.12.2026']\").first()\n            "
    },
    {
      "testCaseId": "TC-WOUX-UI-001",
      "status": "FAIL",
      "durationMs": 7939,
      "executedAt": "2026-12-17T16:09:28",
      "errorMessage": "\n              \nExpecting actual:\n  [\"Пошук за описом \", \"Назва ресурсу \", \"Категорії \", \"Період \"]\nto contain exactly (and in same order):\n  [\"Пошук за описом\", \"Назва ресурсу\", \"Категорії\", \"Період\"]\nbut some elements were not found:\n  [\"Пошук за описом\", \"Назва ресурсу\", \"Категорії\", \"Період\"]\nand others were not expected:\n  [\"Пошук за описом \", \"Назва ресурсу \", \"Категорії \", \"Період \"]\n\n            "
    }
  ]
}
```

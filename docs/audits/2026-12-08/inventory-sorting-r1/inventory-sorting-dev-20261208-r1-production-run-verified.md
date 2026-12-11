# inventory-sorting-dev-20261208-r1-production-run-verified

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 531,
    "name": "AUTO Залишки — dev — inventory-sorting-dev-20261208-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 72,
    "testPlanName": "AUTO TP REQ-WMS-007",
    "startedAt": "2026-12-08T12:49:51.746276",
    "completedAt": "2026-12-08T12:49:52.006639",
    "createdAt": "2026-12-08T12:49:51.746426",
    "items": [
      {
        "id": 21369,
        "testId": "TC-INV-SORT-UI-001",
        "title": "Початковий порядок Ресурс A–Z, включно з попередженням",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-001",
        "executedAt": "2026-12-08T14:46:29"
      },
      {
        "id": 21370,
        "testId": "TC-INV-SORT-UI-002",
        "title": "Ресурс: обидва напрямки сортування",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-002",
        "executedAt": "2026-12-08T14:47:49"
      },
      {
        "id": 21371,
        "testId": "TC-INV-SORT-UI-003",
        "title": "Всього: перший клік задає DESC",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-003",
        "executedAt": "2026-12-08T14:47:07"
      },
      {
        "id": 21372,
        "testId": "TC-INV-SORT-UI-004",
        "title": "Всього: числове ASC/DESC і пошук",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-004",
        "executedAt": "2026-12-08T14:48:25"
      }
    ]
  },
  "importResponse": {
    "runId": 531,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-INV-SORT-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-INV-SORT-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-INV-SORT-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-INV-SORT-UI-004",
      "executionStatus": "FAIL"
    }
  ]
}
```

# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 489,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 489,
    "name": "AUTO Equipment service requests / service-head-category-routes-20261218-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T13:06:49.069164",
    "completedAt": "2026-12-18T13:06:49.160654",
    "createdAt": "2026-12-18T13:06:49.069282",
    "items": [
      {
        "id": 19030,
        "testId": "TC-EQU-SREQ-UI-016",
        "title": "Керівник служби: перехід з лічильника Не вказано до віддаленого майна",
        "status": "FAIL",
        "actualResult": "Page URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-016",
        "executedAt": "2026-12-18T15:00:14"
      },
      {
        "id": 19031,
        "testId": "TC-EQU-SREQ-UI-017",
        "title": "Керівник служби: категорія віддаленого майна безпосередньо через Майно служби",
        "status": "FAIL",
        "actualResult": "TEST FLOW TIMEOUT: form closed after UI category selection before explicit save click; test timed out waiting for equipment-form-submit, GET persistence not reached. Not proof of a category API defect. Diagnostic retest: service-head-direct-category-20261218-r2\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-1498262407946040683\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-form-submit\\\"]\")\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-017",
        "executedAt": "2026-12-18T15:01:37"
      }
    ]
  },
  "readbackVerified": true
}
```

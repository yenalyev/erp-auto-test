# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 809,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 809,
    "name": "AUTO Equipment service requests / remote-category-ui-20261218-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T11:06:57.840203",
    "completedAt": "2026-12-18T11:06:57.92726",
    "createdAt": "2026-12-18T11:06:57.840305",
    "items": [
      {
        "id": 23003,
        "testId": "TC-EQU-SREQ-UI-016",
        "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
        "status": "FAIL",
        "actualResult": "UI count is static: clicking two uncategorized units leaves category directory open, list wait times out. Product route blocker, not the previously observed storageIds filtering. Refined assertion/readback in r3.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Пошук за назвою, інв.№, S/N\") to be visible\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-016",
        "executedAt": "2026-12-18T13:01:49"
      }
    ]
  },
  "readbackVerified": true
}
```

# stage-cpma-5854-dev-20261211-02-retest-results

```json
{
  "importResult": {
    "runId": 262,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 262,
    "name": "AUTO CPMA-5854 dev retest 02 (before layout assertion)",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 59,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-11T15:28:42.452618",
    "completedAt": "2026-12-11T15:28:42.753157",
    "createdAt": "2026-12-11T15:28:42.452863",
    "items": [
      {
        "id": 17712,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-11T17:22:11"
      },
      {
        "id": 17713,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-11T17:22:57"
      },
      {
        "id": 17714,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-11T17:23:16"
      },
      {
        "id": 17715,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-11T17:22:38"
      },
      {
        "id": 17716,
        "testId": "TC-EQU-BULK-UI-001",
        "title": "Одиниці, згорнутий список, ellipsis і прокрутка",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-001",
        "executedAt": "2026-12-11T17:24:31"
      },
      {
        "id": 17717,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-002",
        "executedAt": "2026-12-11T17:24:01"
      },
      {
        "id": 17718,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела, збереження, фільтри й сортування",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12919727578101245327\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText(\"Назва\")).first()\n\nTest selector issue; no product conclusion. Visual review separately discovered horizontal overflow; strengthened regression follows.",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-11T17:25:18"
      },
      {
        "id": 17719,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-004",
        "executedAt": "2026-12-11T17:26:36"
      },
      {
        "id": 17720,
        "testId": "TC-EQU-BULK-UI-005",
        "title": "Читач не бачить масове редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-005",
        "executedAt": "2026-12-11T17:26:09"
      }
    ]
  }
}
```

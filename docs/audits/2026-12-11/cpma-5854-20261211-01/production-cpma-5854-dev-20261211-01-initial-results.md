# production-cpma-5854-dev-20261211-01-initial-results

```json
{
  "importResult": {
    "runId": 564,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 564,
    "name": "AUTO CPMA-5854 initial dev 20261211-01 (test corrections required)",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-11T15:23:34.377028",
    "completedAt": "2026-12-11T15:23:34.776747",
    "createdAt": "2026-12-11T15:23:34.377122",
    "items": [
      {
        "id": 21563,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-11T17:17:05"
      },
      {
        "id": 21564,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-11T17:17:47"
      },
      {
        "id": 21565,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "FAIL",
        "actualResult": "Unknown canonical permission keys: [storage.read]\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-11T17:18:03"
      },
      {
        "id": 21566,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-11T17:17:30"
      },
      {
        "id": 21567,
        "testId": "TC-EQU-BULK-UI-001",
        "title": "Одиниці, згорнутий список, ellipsis і прокрутка",
        "status": "FAIL",
        "actualResult": "\r\nexpected: \"eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна \"\r\n but was: \"eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна\"\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-001",
        "executedAt": "2026-12-11T17:18:35"
      },
      {
        "id": 21568,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-002",
        "executedAt": "2026-12-11T17:18:20"
      },
      {
        "id": 21569,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела, збереження, фільтри й сортування",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17483308666610846855\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText(\"Назва\")).first().getByRole(AriaRole.BUTTON)\n\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-11T17:18:45"
      },
      {
        "id": 21570,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-004",
        "executedAt": "2026-12-11T17:19:52"
      },
      {
        "id": 21571,
        "testId": "TC-EQU-BULK-UI-005",
        "title": "Читач не бачить масове редагування",
        "status": "FAIL",
        "actualResult": "Unknown canonical permission keys: [storage.read]\nInitial execution: test setup/selector error, not confirmed product defect. Evidence: docs\\audits\\2026-12-11\\cpma-5854-20261211-01\\report.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-005",
        "executedAt": "2026-12-11T17:19:34"
      }
    ]
  }
}
```

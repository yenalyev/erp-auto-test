```json
{
  "endpoint": "http://tcm.local",
  "runs": [
    {
      "id": 738,
      "name": "AUTO write-off-ux-r3",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 134,
      "testPlanName": "AUTO TP REQ-WRITEOFF-UX",
      "startedAt": "2026-12-17T14:19:00.580765",
      "completedAt": "2026-12-17T14:19:00.830823",
      "createdAt": "2026-12-17T14:19:00.580857",
      "items": [
        {
          "id": 22586,
          "testId": "TC-WOUX-UI-001",
          "title": "Спільні фільтри, кнопки та форми активної вкладки",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Люди · люд-год\").setExact(true))\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-001",
          "executedAt": "2026-12-17T16:14:41"
        },
        {
          "id": 22587,
          "testId": "TC-WOUX-UI-002",
          "title": "Витрати: перетин фільтрів, скидання, підсумки та Excel",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-8781872524184100275\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-filter-categories-item-1\\\"]\")\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-002",
          "executedAt": "2026-12-17T16:13:17"
        },
        {
          "id": 22588,
          "testId": "TC-WOUX-UI-003",
          "title": "МШП: пошук причини, підсумки, Excel та область локацій",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to contain regex: Списань:\\s*1(?:\\s|$)\nReceived: Списань: 1Позицій ресурсів: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"low-value-write-off-statistics\\\"]\")\n    9 × locator resolved to <div data-testid=\"low-value-write-off-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 1Позицій ресурсів: 1\"\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-003",
          "executedAt": "2026-12-17T16:14:25"
        },
        {
          "id": 22589,
          "testId": "TC-WOUX-UI-004",
          "title": "Повний текст опису, причини та приміток при наведенні",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to contain regex: Списань:\\s*1(?:\\s|$)\nReceived: Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-statistics\\\"]\")\n    9 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 1Позицій ресурсів: 1Людино-годин: 1.5 год\"\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-004",
          "executedAt": "2026-12-17T16:13:58"
        },
        {
          "id": 22590,
          "testId": "TC-WOUX-UI-005",
          "title": "Фільтри без перекриття на екранах 390/768 px",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to contain regex: Списань:\\s*0(?:\\s|$)\nReceived: Списань: 0Позицій ресурсів: 0Людино-годин: 0 год\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-statistics\\\"]\")\n    2 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 2Позицій ресурсів: 2Людино-годин: 3 год\"\n    7 × locator resolved to <div data-testid=\"expense-write-offs-statistics\" class=\"mt-4 flex flex-wrap gap-6 border-t pt-3 text-sm text-muted-foreground\">…</div>\n      - unexpected value \"Списань: 0Позицій ресурсів: 0Людино-годин: 0 год\"\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-005",
          "executedAt": "2026-12-17T16:14:11"
        }
      ]
    },
    {
      "id": 739,
      "name": "AUTO write-off-ux-r3",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 125,
      "testPlanName": "AUTO TP REQ-WMS-EXPENSE",
      "startedAt": "2026-12-17T14:19:01.334487",
      "completedAt": "2026-12-17T14:19:01.516189",
      "createdAt": "2026-12-17T14:19:01.334593",
      "items": [
        {
          "id": 22591,
          "testId": "TC-EXP-UI-004",
          "title": "UI-фільтри витрат, підсумки, Excel та пошук причини МШП",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-004",
          "executedAt": "2026-12-17T16:15:41"
        },
        {
          "id": 22592,
          "testId": "TC-EXP-UI-006",
          "title": "Заборона сайдбара і прямого UI-маршруту без права",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-006",
          "executedAt": "2026-12-17T16:16:11"
        },
        {
          "id": 22593,
          "testId": "TC-EXP-UI-007",
          "title": "Повний довгий багаторядковий опис у tooltip",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-007",
          "executedAt": "2026-12-17T16:15:55"
        }
      ]
    },
    {
      "id": 740,
      "name": "AUTO write-off-ux-r3",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 60,
      "testPlanName": "AUTO TP REQ-MSHP-EXCEL",
      "startedAt": "2026-12-17T14:19:01.821028",
      "completedAt": "2026-12-17T14:19:01.937917",
      "createdAt": "2026-12-17T14:19:01.821128",
      "items": [
        {
          "id": 22594,
          "testId": "TC-MSHP-XLSX-UI-003",
          "title": "Категорії та робочий простір визначають вибірку Excel",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-MSHP-XLSX-UI-003",
          "executedAt": "2026-12-17T16:17:10"
        },
        {
          "id": 22595,
          "testId": "TC-MSHP-XLSX-UI-008",
          "title": "Доступ Бухгалтера й заборона користувачу без права",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-MSHP-XLSX-UI-008",
          "executedAt": "2026-12-17T16:17:35"
        }
      ]
    }
  ],
  "configurationFailures": []
}
```

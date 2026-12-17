```json
{
  "endpoint": "http://localhost:18100",
  "runs": [
    {
      "id": 407,
      "name": "AUTO write-off-ux-r2",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 75,
      "testPlanName": "AUTO TP REQ-WRITEOFF-UX",
      "startedAt": "2026-12-17T14:18:03.210506",
      "completedAt": "2026-12-17T14:18:03.369766",
      "createdAt": "2026-12-17T14:18:03.210619",
      "items": [
        {
          "id": 18589,
          "testId": "TC-WOUX-UI-001",
          "title": "Спільні фільтри, кнопки та форми активної вкладки",
          "status": "FAIL",
          "actualResult": "\n              \nExpecting actual:\n  [\"Пошук за описом \", \"Назва ресурсу \", \"Категорії \", \"Період \"]\nto contain exactly (and in same order):\n  [\"Пошук за описом\", \"Назва ресурсу\", \"Категорії\", \"Період\"]\nbut some elements were not found:\n  [\"Пошук за описом\", \"Назва ресурсу\", \"Категорії\", \"Період\"]\nand others were not expected:\n  [\"Пошук за описом \", \"Назва ресурсу \", \"Категорії \", \"Період \"]\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-001",
          "executedAt": "2026-12-17T16:09:28"
        },
        {
          "id": 18590,
          "testId": "TC-WOUX-UI-002",
          "title": "Витрати: перетин фільтрів, скидання, підсумки та Excel",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"expense-write-offs-filter-categories-item-1\\\"]\")\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-002",
          "executedAt": "2026-12-17T16:07:37"
        },
        {
          "id": 18591,
          "testId": "TC-WOUX-UI-003",
          "title": "МШП: пошук причини, підсумки, Excel та область локацій",
          "status": "FAIL",
          "actualResult": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-radix-popper-content-wrapper] [data-slot='calendar']\").first().locator(\"button[data-day='17.12.2026'], button[data-day='17.12.2026']\").first()\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-003",
          "executedAt": "2026-12-17T16:09:12"
        },
        {
          "id": 18592,
          "testId": "TC-WOUX-UI-004",
          "title": "Повний текст опису, причини та приміток при наведенні",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-004",
          "executedAt": "2026-12-17T16:08:17"
        },
        {
          "id": 18593,
          "testId": "TC-WOUX-UI-005",
          "title": "Фільтри без перекриття на екранах 390/768 px",
          "status": "FAIL",
          "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18321790757146380751\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-WOUX-UI-005",
          "executedAt": "2026-12-17T16:08:40"
        }
      ]
    },
    {
      "id": 408,
      "name": "AUTO write-off-ux-r2",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 46,
      "testPlanName": "AUTO TP REQ-WMS-EXPENSE",
      "startedAt": "2026-12-17T14:18:09.81869",
      "completedAt": "2026-12-17T14:18:09.924845",
      "createdAt": "2026-12-17T14:18:09.818804",
      "items": [
        {
          "id": 18594,
          "testId": "TC-EXP-UI-004",
          "title": "UI-фільтри витрат, підсумки, Excel та пошук причини МШП",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-004",
          "executedAt": "2026-12-17T16:10:26"
        },
        {
          "id": 18595,
          "testId": "TC-EXP-UI-006",
          "title": "Заборона сайдбара і прямого UI-маршруту без права",
          "status": "FAIL",
          "actualResult": "\n              com/erp/models/response/UserModelResponse$UserModelResponseBuilder\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-006",
          "executedAt": "2026-12-17T16:10:59"
        },
        {
          "id": 18596,
          "testId": "TC-EXP-UI-007",
          "title": "Повний довгий багаторядковий опис у tooltip",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EXP-UI-007",
          "executedAt": "2026-12-17T16:10:43"
        }
      ]
    },
    {
      "id": 409,
      "name": "AUTO write-off-ux-r2",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 35,
      "testPlanName": "AUTO TP REQ-MSHP-EXCEL",
      "startedAt": "2026-12-17T14:18:16.217657",
      "completedAt": "2026-12-17T14:18:16.290662",
      "createdAt": "2026-12-17T14:18:16.217771",
      "items": [
        {
          "id": 18597,
          "testId": "TC-MSHP-XLSX-UI-003",
          "title": "Категорії та робочий простір визначають вибірку Excel",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-MSHP-XLSX-UI-003",
          "executedAt": "2026-12-17T16:11:50"
        },
        {
          "id": 18598,
          "testId": "TC-MSHP-XLSX-UI-008",
          "title": "Доступ Бухгалтера й заборона користувачу без права",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-MSHP-XLSX-UI-008",
          "executedAt": "2026-12-17T16:12:16"
        }
      ]
    }
  ],
  "configurationFailures": []
}
```

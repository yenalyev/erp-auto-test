# production-transport-requests-dev-r2-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 720,
    "name": "AUTO Заявки на транспорт — transport-requests-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-17T11:32:13.224493",
    "completedAt": "2026-12-17T11:32:14.050735",
    "createdAt": "2026-12-17T11:32:13.224649",
    "items": [
      {
        "id": 22498,
        "testId": "TC-TR-API-001",
        "title": "500 г × 600 = 300 кг; збереження та ізоляція складу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-001",
        "executedAt": "2026-12-17T13:26:17"
      },
      {
        "id": 22499,
        "testId": "TC-TR-API-002",
        "title": "Обов’язкові поля й невалідний вантаж відхиляються",
        "status": "FAIL",
        "actualResult": "\n              [Required fields and invalid cargo] \nExpecting empty but was: [\"loadingDate -> HTTP 200\", \"loadingTime -> HTTP 200\"]\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-002",
        "executedAt": "2026-12-17T13:26:40"
      },
      {
        "id": 22500,
        "testId": "TC-TR-API-003",
        "title": "Ручна вага та повернення розрахунку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-003",
        "executedAt": "2026-12-17T13:26:36"
      },
      {
        "id": 22501,
        "testId": "TC-TR-API-004",
        "title": "Текстові місця, чотири типи вантажу, габарити й підсумки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-004",
        "executedAt": "2026-12-17T13:27:30"
      },
      {
        "id": 22502,
        "testId": "TC-TR-API-005",
        "title": "Адреси без дублів та незмінність знімка після зміни довідників",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-005",
        "executedAt": "2026-12-17T13:26:10"
      },
      {
        "id": 22503,
        "testId": "TC-TR-API-006",
        "title": "Права автора/логіста, життєвий цикл і причина відхилення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-006",
        "executedAt": "2026-12-17T13:26:47"
      },
      {
        "id": 22504,
        "testId": "TC-TR-API-007",
        "title": "Застаріле рішення не переписує відредаговану заявку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-007",
        "executedAt": "2026-12-17T13:27:26"
      },
      {
        "id": 22505,
        "testId": "TC-TR-API-008",
        "title": "Конкурентні редагування й рішення мають одного переможця",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-008",
        "executedAt": "2026-12-17T13:26:29"
      },
      {
        "id": 22506,
        "testId": "TC-TR-API-009",
        "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-009",
        "executedAt": "2026-12-17T13:26:22"
      },
      {
        "id": 22507,
        "testId": "TC-TR-API-010",
        "title": "Фільтри, лічильники, сортування та групування палет",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-010",
        "executedAt": "2026-12-17T13:26:32"
      },
      {
        "id": 22508,
        "testId": "TC-TR-UI-001",
        "title": "Порожня форма підсвічує всі обов’язкові поля",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-001",
        "executedAt": "2026-12-17T13:29:36"
      },
      {
        "id": 22509,
        "testId": "TC-TR-UI-002",
        "title": "UI розрахунок, ручна вага, reset та збереження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-002",
        "executedAt": "2026-12-17T13:29:48"
      },
      {
        "id": 22510,
        "testId": "TC-TR-UI-003",
        "title": "Текстові місця й вантаж, збереження та формат дат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-003",
        "executedAt": "2026-12-17T13:30:29"
      },
      {
        "id": 22511,
        "testId": "TC-TR-UI-004",
        "title": "Адреса внутрішньої незмінна, зовнішня зберігається та підставляється",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-004",
        "executedAt": "2026-12-17T13:28:51"
      },
      {
        "id": 22512,
        "testId": "TC-TR-UI-005",
        "title": "Журнал, деталі, групування та планшет 744 px",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-005",
        "executedAt": "2026-12-17T13:29:03"
      },
      {
        "id": 22513,
        "testId": "TC-TR-UI-006",
        "title": "Конфлікт версії пропонує оновлену заявку",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-006",
        "executedAt": "2026-12-17T13:29:56"
      },
      {
        "id": 22514,
        "testId": "TC-TR-UI-007",
        "title": "Причина відхилення та підтвердження скасування",
        "status": "FAIL",
        "actualResult": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-007",
        "executedAt": "2026-12-17T13:28:18"
      }
    ]
  },
  "importResponse": {
    "runId": 720,
    "matched": 17,
    "created": 17,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-UI-007",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-006",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-010",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-API-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-004",
      "executionStatus": "PASS"
    }
  ],
  "verified": true
}
```

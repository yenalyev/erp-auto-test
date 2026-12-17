# Stage TCM — відкладена синхронізація

Endpoint `http://localhost:18100`, project 1 відхилив з’єднання (WinError 10061). Записів stage не змінювали. Потрібно відновити доступність endpoint, виконати sync_tcm_supplier_invoice_manual_sum.py --environment stage, потім імпортувати обидва фактичні прогони у порядку r1 → r2. Нижче збережені операційні payload без облікових даних.

## supplier-invoice-manual-sum-dev-20261214-r1

```json
{
  "projectId": 1,
  "remoteRunId": "supplier-invoice-manual-sum-dev-20261214-r1",
  "runName": "supplier-invoice-manual-sum-dev-20261214-r1",
  "environment": "dev",
  "suite": "supplier-invoices",
  "results": [
    {
      "testCaseId": "TC-SIF-UI-013",
      "status": "PASS",
      "durationMs": 17232,
      "executedAt": "2026-12-14T17:34:08",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-017",
      "status": "PASS",
      "durationMs": 4772,
      "executedAt": "2026-12-14T17:32:53",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-014",
      "status": "FAIL",
      "durationMs": 38210,
      "executedAt": "2026-12-14T17:36:09",
      "errorMessage": "TEST ERROR: fixture omitted the mandatory reopen before EDIT_LINES; corrected source and r2 retest. Actual failure: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-edit-lines\\\"]\")\n"
    },
    {
      "testCaseId": "TC-SIF-API-021",
      "status": "PASS",
      "durationMs": 8881,
      "executedAt": "2026-12-14T17:33:11",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-020",
      "status": "PASS",
      "durationMs": 33738,
      "executedAt": "2026-12-14T17:31:21",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-019",
      "status": "PASS",
      "durationMs": 3810,
      "executedAt": "2026-12-14T17:33:34",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-010",
      "status": "PASS",
      "durationMs": 15319,
      "executedAt": "2026-12-14T17:34:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-009",
      "status": "PASS",
      "durationMs": 15317,
      "executedAt": "2026-12-14T17:35:22",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-012",
      "status": "PASS",
      "durationMs": 17146,
      "executedAt": "2026-12-14T17:35:44",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-023",
      "status": "PASS",
      "durationMs": 5246,
      "executedAt": "2026-12-14T17:33:51",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-016",
      "status": "PASS",
      "durationMs": 3990,
      "executedAt": "2026-12-14T17:32:13",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-018",
      "status": "PASS",
      "durationMs": 5265,
      "executedAt": "2026-12-14T17:32:30",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-011",
      "status": "PASS",
      "durationMs": 14840,
      "executedAt": "2026-12-14T17:34:32",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-022",
      "status": "PASS",
      "durationMs": 8693,
      "executedAt": "2026-12-14T17:30:59",
      "errorMessage": null
    }
  ]
}
```

## supplier-invoice-manual-sum-dev-20261214-r2

```json
{
  "projectId": 1,
  "remoteRunId": "supplier-invoice-manual-sum-dev-20261214-r2",
  "runName": "supplier-invoice-manual-sum-dev-20261214-r2",
  "environment": "dev",
  "suite": "supplier-invoices",
  "results": [
    {
      "testCaseId": "TC-SIF-UI-001",
      "status": "PASS",
      "durationMs": 15059,
      "executedAt": "2026-12-14T17:40:55",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-003",
      "status": "PASS",
      "durationMs": 5478,
      "executedAt": "2026-12-14T17:39:32",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-007",
      "status": "PASS",
      "durationMs": 6303,
      "executedAt": "2026-12-14T17:40:37",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-021",
      "status": "PASS",
      "durationMs": 9161,
      "executedAt": "2026-12-14T17:40:14",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-001",
      "status": "PASS",
      "durationMs": 3017,
      "executedAt": "2026-12-14T17:39:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-012",
      "status": "PASS",
      "durationMs": 18206,
      "executedAt": "2026-12-14T17:41:41",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-022",
      "status": "PASS",
      "durationMs": 8329,
      "executedAt": "2026-12-14T17:39:10",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-014",
      "status": "PASS",
      "durationMs": 15239,
      "executedAt": "2026-12-14T17:42:06",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-API-008",
      "status": "PASS",
      "durationMs": 13077,
      "executedAt": "2026-12-14T17:38:38",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-SIF-UI-009",
      "status": "PASS",
      "durationMs": 16823,
      "executedAt": "2026-12-14T17:41:17",
      "errorMessage": null
    }
  ]
}
```


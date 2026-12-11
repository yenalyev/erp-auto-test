# Фактичні результати та докази

```json
{
  "runId": "invoice-name-export-dev-20261207-r4",
  "counts": {
    "PASS": 1,
    "FAIL": 6,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-002",
      "status": "FAIL",
      "durationMs": 1562,
      "errorMessage": "expected: \"Назва «А» / №1 ✓ iex-321e0aa6\"\n but was: \"\""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "FAIL",
      "durationMs": 1715,
      "errorMessage": "expected: 200\n but was: 500"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "PASS",
      "durationMs": 5064,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-003",
      "status": "FAIL",
      "durationMs": 2447,
      "errorMessage": "expected: \"Назва «А» / №1 ✓ iex-6aceab45\"\n but was: \"\""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "FAIL",
      "durationMs": 32653,
      "errorMessage": "Timeout 30000ms exceeded"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "FAIL",
      "durationMs": 8286,
      "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "FAIL",
      "durationMs": 33051,
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16257116267079184371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16257116267079184371\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16257116267079184371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16257116267079184371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16257116267079184371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Зберегти\").setExact(true))\n-     - locator resolved to <button disabled type=\"submit\" data-testid=\"equipment-create-submit\" class=\"flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500\">Зберегти</button>\n-   - attempting click action\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-       - waiting 100ms\n-     58 × waiting for element to be visible, enabled and stable\n-        - element is not enabled\n-      - retrying click action\n-        - waiting 500ms"
    }
  ],
  "configurationFailures": [],
  "allure": [
    {
      "name": "[TC-INVNAME-EXP-API-003] scopedAndAnonymousExportsDoNotLeakInvoiceNames",
      "status": "passed"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-002] globalExportDownloadsInvoiceNames",
      "status": "broken"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-004] renamedReceiptFieldSavesEnteredInvoiceName",
      "status": "broken"
    },
    {
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "failed"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-003] equipmentListDownloadsInvoiceNames",
      "status": "failed"
    },
    {
      "name": "[TC-INVNAME-EXP-API-002] equipmentExportKeepsNamesPerInventoryNumber",
      "status": "failed"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-001] receivedJournalDownloadsInvoiceNames",
      "status": "failed"
    }
  ],
  "evidence": [
    {
      "label": "TC-INVNAME-EXP-UI-002 — Експорт даних",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-002 _ Експорт даних-d4a90fb9-e378-4e4d-8848-5ae2e1f21890-attachment.png"
    },
    {
      "label": "Переміщення_2026-12-07_2026-12-07.xlsx",
      "file": "invoice-name-export-dev-20261207-r4/Переміщення_2026-12-07_2026-12-07.xlsx-ec1c993f-c6e4-4b57-955c-a92e19eeb6d9-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - failure",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-002 - failure-48b7a152-123f-4208-befe-626d12b09730-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export XLSX-7085e75f-50b7-475b-a11a-ce310c144f5b-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export rows-cdd61656-90e2-4c1d-8ff3-3543f4a4d409-attachment.txt"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r4/Owned invoice export data-6ab6f801-053c-478c-8a10-73d8fd3aba4e-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r4/Cleanup invoice export-1db4d557-2760-4b63-8ff3-8df6cb053796-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r4/Equipment comments cleanup-23df8cb1-2369-4379-be7f-2cc1930bc6c7-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — підпис поля отримання",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-004 _ підпис поля отримання-0dc9ec27-d971-4322-94f8-739246d3dd86-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 - failure",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-004 - failure-8b27a024-33a3-4fe5-8a29-4936eb188814-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export XLSX-47910f50-ba88-4492-8204-7d5a346c93d2-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export rows-3be53bcc-0439-4e1e-8227-bf2539601698-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export XLSX-22545326-c53c-4c0b-9b71-6a21ca8fa4b3-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export rows-520629b1-ee85-454b-b43a-401fa502c96c-attachment.txt"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r4/Owned invoice export data-8a38488c-3304-4a83-b26a-1e21fd7647ca-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r4/Cleanup invoice export-20f598f6-9638-41e8-a703-65f7dd5ed286-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r4/Equipment comments cleanup-83b66582-c554-4ec8-be09-858c00b8152e-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 — експорт майна",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-003 _ експорт майна-b905e375-9d81-4faf-badd-7ca51a54a69d-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 - failure",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-003 - failure-6c99823c-8b5f-43c4-8546-6fd3ab74014f-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export XLSX-adc09dd5-b328-486e-9beb-c5ddca11fea6-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export rows-5c4027d1-fbd8-4b73-a2ce-377c0b605975-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export XLSX-1f747cde-f2e0-4b8a-9e9d-eefd62fbd4cc-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r4/Invoice export rows-11f8e16d-5da4-41d1-a766-6d16440cca42-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - failure",
      "file": "invoice-name-export-dev-20261207-r4/TC-INVNAME-EXP-UI-001 - failure-317a432e-eda9-4f44-9cb0-e9021c67b1de-attachment.png"
    }
  ]
}
```

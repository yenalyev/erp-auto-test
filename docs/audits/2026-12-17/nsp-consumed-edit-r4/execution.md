# Execution results and screenshots

```json
{
  "testng": {
    "ignored": "0",
    "total": "8",
    "passed": "6",
    "failed": "2",
    "skipped": "0"
  },
  "counts": {
    "PASS": 6,
    "FAIL": 2,
    "SKIPPED": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testCaseId": "TC-NSP-STOCK-API-001",
      "status": "PASS",
      "durationMs": 2458,
      "executedAt": "2026-12-17T12:05:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-005",
      "status": "FAIL",
      "durationMs": 24744,
      "executedAt": "2026-12-17T12:06:34",
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --Locator expected to have count: 2\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)\n-- failure 2 --Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)"
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-006",
      "status": "FAIL",
      "durationMs": 10347,
      "executedAt": "2026-12-17T12:06:59",
      "errorMessage": "Locator expected to have count: 0\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\""
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-004",
      "status": "PASS",
      "durationMs": 6613,
      "executedAt": "2026-12-17T12:07:10",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-007",
      "status": "PASS",
      "durationMs": 6979,
      "executedAt": "2026-12-17T12:07:17",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-001",
      "status": "PASS",
      "durationMs": 5453,
      "executedAt": "2026-12-17T12:07:24",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-002",
      "status": "PASS",
      "durationMs": 14316,
      "executedAt": "2026-12-17T12:07:30",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-003",
      "status": "PASS",
      "durationMs": 17915,
      "executedAt": "2026-12-17T12:07:44",
      "errorMessage": null
    }
  ],
  "screenshots": [
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 — усі варіанти сировини",
      "file": "allure/50e63fdb-3842-4f7f-afd5-de398f4ed3b4-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 — пошук нульового залишку",
      "file": "allure/57082d77-b42e-41f2-a6cd-11d46cf48617-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 - final state",
      "file": "allure/92e7bb52-b952-4da2-9125-dcbc9eb54f75-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — новий рядок: лише локальні додатні залишки",
      "file": "allure/43c729c9-31f6-4e89-8c22-9f3eed18ebff-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-a406bb22-positive_1797501975347_T3",
      "file": "allure/6e9852df-2d19-47ae-98f4-c8e8216eadda-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-a406bb22-elsewhere_1797501976451_T3",
      "file": "allure/9344b840-f0ec-4e8b-a728-fc0f527d41c7-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-a406bb22-catalog_1797501976804_T3",
      "file": "allure/e3548087-1247-4dcd-8f79-086fc388df3c-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — додано нову сировину перед збереженням",
      "file": "allure/111a5932-2068-4dd1-8894-26bb33358d6b-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 - failure",
      "file": "allure/851221be-7689-458f-983a-94377239219e-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 — поповнення 0.5",
      "file": "allure/021e6edb-ba80-4b9d-9b13-5d3d01d74540-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 — повторне відкриття після обнулення",
      "file": "allure/afe3f471-1c85-49c2-8d22-3185077aa453-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 - final state",
      "file": "allure/92b3de7c-81cb-4510-85c2-2d0649f39e60-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock",
      "name": "TC-NSP-STOCK-UI-004 — уся збережена сировина: нульовий і додатний залишок",
      "file": "allure/264a6e90-610e-4201-8c03-cb0d5ffe9732-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock",
      "name": "TC-NSP-STOCK-UI-004 - final state",
      "file": "allure/60d20bb7-3d2b-4a45-b14b-e799bd1612a5-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — межа 0.125 + 0.125 дозволена",
      "file": "allure/b08d89d9-eb79-4f82-942d-54f0ae14e9f1-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — перевищення 0.25 заблоковано",
      "file": "allure/e6364e85-8edd-4f69-8553-2f00c7b0c030-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — перевищення 0 + 3 заблоковано",
      "file": "allure/59c77784-251d-4df1-8158-c1fc39498a3f-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — збережені 3 при поточному 0 дозволені",
      "file": "allure/58cae6c6-8837-4246-998e-9ab0c6a4ab72-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 - final state",
      "file": "allure/4f18f20c-5411-4d34-82f2-79353eb09fb1-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 — контрольна локація",
      "file": "allure/3af16d58-aa56-4f56-b0fb-f937520b6b36-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 — порожня локація",
      "file": "allure/88a933db-5255-4710-9878-74e08470fe04-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 - final state",
      "file": "allure/b728ced8-8dfe-43a8-8478-be53e06cd9ba-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 — жодного додатного залишку для додавання",
      "file": "allure/7485a1ce-b68d-4a6d-b268-760558d3ecf8-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 - failure",
      "file": "allure/d14638b0-008a-4451-8037-a95f5f38ac14-attachment.png"
    }
  ]
}
```

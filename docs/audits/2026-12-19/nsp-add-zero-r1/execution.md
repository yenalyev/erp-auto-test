# Execution results and screenshots

```json
{
  "testng": {
    "ignored": "0",
    "total": "8",
    "passed": "8",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 8,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testCaseId": "TC-NSP-STOCK-API-001",
      "status": "PASS",
      "durationMs": 2394,
      "executedAt": "2026-12-19T11:04:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-005",
      "status": "PASS",
      "durationMs": 18803,
      "executedAt": "2026-12-19T11:05:49",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-006",
      "status": "PASS",
      "durationMs": 8566,
      "executedAt": "2026-12-19T11:06:08",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-004",
      "status": "PASS",
      "durationMs": 7896,
      "executedAt": "2026-12-19T11:06:17",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-007",
      "status": "PASS",
      "durationMs": 8625,
      "executedAt": "2026-12-19T11:06:25",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-001",
      "status": "PASS",
      "durationMs": 6308,
      "executedAt": "2026-12-19T11:06:34",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-002",
      "status": "PASS",
      "durationMs": 16139,
      "executedAt": "2026-12-19T11:06:40",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-003",
      "status": "PASS",
      "durationMs": 18155,
      "executedAt": "2026-12-19T11:06:57",
      "errorMessage": null
    }
  ],
  "screenshots": [
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 — жодного додатного залишку для додавання",
      "file": "allure/57b5d5d1-6c12-423a-b83a-1d04aa27a4e7-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 — пошук нульового ресурсу nsp-stock-8d8627a2-positive_1797671130926_T3",
      "file": "allure/afa470e2-a54f-4ca8-97be-f46d8b90c28c-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 — пошук нульового ресурсу nsp-stock-8d8627a2-fraction_1797671131256_T3",
      "file": "allure/194e4c66-68a9-47ef-afc4-37e73c791f8c-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 — пошук нульового ресурсу nsp-stock-8d8627a2-zero_1797671131588_T3",
      "file": "allure/5a548dd2-5d93-4541-9f72-83b0cd591825-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editHasNoAddOptionsWhenAllLocalStockIsConsumed",
      "name": "TC-NSP-STOCK-UI-006 - final state",
      "file": "allure/3cb7abb4-5b76-42ef-90b7-b0a7a7a399a1-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — межа 0.125 + 0.125 дозволена",
      "file": "allure/2e5c598f-1350-426d-aa89-5d722b077d50-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — перевищення 0.25 заблоковано",
      "file": "allure/3f42b89a-8e23-48fc-91f5-665874c5dc09-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — перевищення 0 + 3 заблоковано",
      "file": "allure/bc284444-6153-4a1b-8b03-8797a02d6850-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 — збережені 3 при поточному 0 дозволені",
      "file": "allure/685c7c9a-3bf3-431a-ad63-7261750a0933-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editValidatesCurrentStockPlusPreviouslyConsumedQuantity",
      "name": "TC-NSP-STOCK-UI-007 - final state",
      "file": "allure/a06ab43e-6b5b-49be-a900-7cc387f772e5-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 — контрольна локація",
      "file": "allure/7b16b26e-b5a3-41f7-90c6-51d8e59887e1-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 — порожня локація",
      "file": "allure/096f587f-a5f3-4c76-982e-af36404ff990-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.switchingLocationsDoesNotLeakOptionsIntoEmptyLocation",
      "name": "TC-NSP-STOCK-UI-003 - final state",
      "file": "allure/cd438645-6f51-47aa-9559-361af3190816-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 — усі варіанти сировини",
      "file": "allure/acae06b3-f83a-47c9-9cbc-905367e5e8d5-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 — пошук нульового залишку",
      "file": "allure/4b151150-c880-4012-a1fb-d535a18e2d16-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.listsOnlyNonZeroLocalStockIncludingFractions",
      "name": "TC-NSP-STOCK-UI-001 - final state",
      "file": "allure/2471bd47-f903-48ed-8004-80973b6c67ae-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock",
      "name": "TC-NSP-STOCK-UI-004 — уся збережена сировина: нульовий і додатний залишок",
      "file": "allure/081b0af6-8031-41b1-8eb2-fb33e6dbdab9-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editKeepsPreviouslyConsumedMaterialAtZeroStock",
      "name": "TC-NSP-STOCK-UI-004 - final state",
      "file": "allure/e2f287df-7ab5-405c-b4b8-ffe5a4d4e937-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 — поповнення 0.5",
      "file": "allure/c0a58252-9cfe-4c59-ab40-9689daf94b37-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 — повторне відкриття після обнулення",
      "file": "allure/4083a60b-016d-445f-8d18-92204bdb80aa-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.reopeningReflectsStockTransitions",
      "name": "TC-NSP-STOCK-UI-002 - final state",
      "file": "allure/21181e10-6732-4099-b0c8-b621eb55153d-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — новий рядок: лише локальні додатні залишки",
      "file": "allure/88e68681-3ee8-441c-9dca-5f5d7220015e-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-8d8627a2-positive_1797671130926_T3",
      "file": "allure/d08ee44e-9b4d-4b80-8c54-2a6b6a4de203-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-8d8627a2-elsewhere_1797671131927_T3",
      "file": "allure/b2c470e7-8962-4430-a8ae-7c60c3a294db-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — пошук виключеного ресурсу nsp-stock-8d8627a2-catalog_1797671132250_T3",
      "file": "allure/9ecd0860-1758-40d6-83c0-739982d54e34-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 — додано нову сировину перед збереженням",
      "file": "allure/78e05e78-f08b-4fdb-8175-60df8f1887b1-attachment.png"
    },
    {
      "test": "com.erp.tests.ui.NonSeriesStockOptionsUiTest.editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage",
      "name": "TC-NSP-STOCK-UI-005 - final state",
      "file": "allure/ad3aafbe-4dce-4e3c-ae5f-06b87a0d9a88-attachment.png"
    }
  ]
}
```

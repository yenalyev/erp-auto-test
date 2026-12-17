# supplier-invoice-manual-sum-dev-20261214-r1 — cleanup та конкурентні запити

## [TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

```json
{
  "test": "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
  "phase": "test evidence",
  "evidence": [
    "[Concurrent document edits](supplier-invoice-manual-sum-dev-20261214-r1/b473d010-f3cd-4375-b75a-fa7b63b82493-attachment.md)",
    "[Concurrent document edits](supplier-invoice-manual-sum-dev-20261214-r1/49db2a0d-b600-408b-8e80-d92e327e5f4c-attachment.md)"
  ]
}
```

- [Concurrent document edits](supplier-invoice-manual-sum-dev-20261214-r1/b473d010-f3cd-4375-b75a-fa7b63b82493-attachment.md)
- [Concurrent document edits](supplier-invoice-manual-sum-dev-20261214-r1/49db2a0d-b600-408b-8e80-d92e327e5f4c-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/c6cba2fd-f117-457d-bc46-d7497a5b6317-attachment.md)",
    "[Cleanup resource 18024](supplier-invoice-manual-sum-dev-20261214-r1/50cbc311-1b02-4009-b924-7991613280c7-attachment.md)",
    "[Cleanup resource 18025](supplier-invoice-manual-sum-dev-20261214-r1/bd0db266-0dab-4d4d-ba3d-61f1c3e62094-attachment.md)",
    "[Cleanup storage 16310](supplier-invoice-manual-sum-dev-20261214-r1/edba16d0-9060-49f2-9f8c-23ff310e2468-attachment.md)",
    "[Cleanup storage 16311](supplier-invoice-manual-sum-dev-20261214-r1/c8b0edba-7830-4f29-b642-2b49972a74f8-attachment.md)",
    "[Cleanup storage 16312](supplier-invoice-manual-sum-dev-20261214-r1/c6a585d8-7ce9-41d1-8b1d-995c7bef3615-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/c6cba2fd-f117-457d-bc46-d7497a5b6317-attachment.md)
- [Cleanup resource 18024](supplier-invoice-manual-sum-dev-20261214-r1/50cbc311-1b02-4009-b924-7991613280c7-attachment.md)
- [Cleanup resource 18025](supplier-invoice-manual-sum-dev-20261214-r1/bd0db266-0dab-4d4d-ba3d-61f1c3e62094-attachment.md)
- [Cleanup storage 16310](supplier-invoice-manual-sum-dev-20261214-r1/edba16d0-9060-49f2-9f8c-23ff310e2468-attachment.md)
- [Cleanup storage 16311](supplier-invoice-manual-sum-dev-20261214-r1/c8b0edba-7830-4f29-b642-2b49972a74f8-attachment.md)
- [Cleanup storage 16312](supplier-invoice-manual-sum-dev-20261214-r1/c6a585d8-7ce9-41d1-8b1d-995c7bef3615-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-023] positionsManualSumWithoutPricePreservesCoverageAndSibling"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/9eaa9d4c-3827-4a54-8f0a-6a693a9bf375-attachment.md)",
    "[Cleanup resource 18016](supplier-invoice-manual-sum-dev-20261214-r1/a3fbc1ec-6909-4f34-ab25-9e244f389278-attachment.md)",
    "[Cleanup resource 18017](supplier-invoice-manual-sum-dev-20261214-r1/e94edf51-8779-4f63-a028-81a6429a2d63-attachment.md)",
    "[Cleanup storage 16294](supplier-invoice-manual-sum-dev-20261214-r1/2fb7001c-e479-43c1-9aad-f53f1e3ba3a4-attachment.md)",
    "[Cleanup storage 16295](supplier-invoice-manual-sum-dev-20261214-r1/ec5322d3-4b29-45d0-a429-dff039640877-attachment.md)",
    "[Cleanup storage 16296](supplier-invoice-manual-sum-dev-20261214-r1/98c4b8be-a9b8-4af6-a5cf-38f524975fb8-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/9eaa9d4c-3827-4a54-8f0a-6a693a9bf375-attachment.md)
- [Cleanup resource 18016](supplier-invoice-manual-sum-dev-20261214-r1/a3fbc1ec-6909-4f34-ab25-9e244f389278-attachment.md)
- [Cleanup resource 18017](supplier-invoice-manual-sum-dev-20261214-r1/e94edf51-8779-4f63-a028-81a6429a2d63-attachment.md)
- [Cleanup storage 16294](supplier-invoice-manual-sum-dev-20261214-r1/2fb7001c-e479-43c1-9aad-f53f1e3ba3a4-attachment.md)
- [Cleanup storage 16295](supplier-invoice-manual-sum-dev-20261214-r1/ec5322d3-4b29-45d0-a429-dff039640877-attachment.md)
- [Cleanup storage 16296](supplier-invoice-manual-sum-dev-20261214-r1/98c4b8be-a9b8-4af6-a5cf-38f524975fb8-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/47c8affe-851e-4351-84bd-f8ea5f615c83-attachment.md)",
    "[Cleanup resource 18006](supplier-invoice-manual-sum-dev-20261214-r1/5e586f26-4ed1-4349-b9ad-67e1c0b76211-attachment.md)",
    "[Cleanup resource 18007](supplier-invoice-manual-sum-dev-20261214-r1/2f703d5d-193a-4a3f-b566-fbf1e0e50698-attachment.md)",
    "[Cleanup storage 16274](supplier-invoice-manual-sum-dev-20261214-r1/a577a3c7-fcfb-4f31-8c14-a2dd2440bb79-attachment.md)",
    "[Cleanup storage 16275](supplier-invoice-manual-sum-dev-20261214-r1/c9b8ed43-ceea-4355-a97d-3d50ab0be57d-attachment.md)",
    "[Cleanup storage 16276](supplier-invoice-manual-sum-dev-20261214-r1/b5b56c5f-06a9-443b-9f99-c071041def8b-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/47c8affe-851e-4351-84bd-f8ea5f615c83-attachment.md)
- [Cleanup resource 18006](supplier-invoice-manual-sum-dev-20261214-r1/5e586f26-4ed1-4349-b9ad-67e1c0b76211-attachment.md)
- [Cleanup resource 18007](supplier-invoice-manual-sum-dev-20261214-r1/2f703d5d-193a-4a3f-b566-fbf1e0e50698-attachment.md)
- [Cleanup storage 16274](supplier-invoice-manual-sum-dev-20261214-r1/a577a3c7-fcfb-4f31-8c14-a2dd2440bb79-attachment.md)
- [Cleanup storage 16275](supplier-invoice-manual-sum-dev-20261214-r1/c9b8ed43-ceea-4355-a97d-3d50ab0be57d-attachment.md)
- [Cleanup storage 16276](supplier-invoice-manual-sum-dev-20261214-r1/b5b56c5f-06a9-443b-9f99-c071041def8b-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-014] positionsDialogSavesManualSumWithoutPrice"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/2dca9656-382a-449e-9033-74bae4a3e1a3-attachment.md)",
    "[Cleanup resource 18028](supplier-invoice-manual-sum-dev-20261214-r1/09baf967-ba60-4564-b79a-aa91fe0a677f-attachment.md)",
    "[Cleanup resource 18029](supplier-invoice-manual-sum-dev-20261214-r1/9a5f6da0-5136-4856-a59b-364786c32aa9-attachment.md)",
    "[Cleanup storage 16318](supplier-invoice-manual-sum-dev-20261214-r1/cb9d7fba-978f-42d0-a90e-cc84e1f25a75-attachment.md)",
    "[Cleanup storage 16319](supplier-invoice-manual-sum-dev-20261214-r1/ea539eb6-1a34-46a3-b619-af254955acdb-attachment.md)",
    "[Cleanup storage 16320](supplier-invoice-manual-sum-dev-20261214-r1/8a124afd-0e3f-40ce-bd4c-838643cb0343-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/2dca9656-382a-449e-9033-74bae4a3e1a3-attachment.md)
- [Cleanup resource 18028](supplier-invoice-manual-sum-dev-20261214-r1/09baf967-ba60-4564-b79a-aa91fe0a677f-attachment.md)
- [Cleanup resource 18029](supplier-invoice-manual-sum-dev-20261214-r1/9a5f6da0-5136-4856-a59b-364786c32aa9-attachment.md)
- [Cleanup storage 16318](supplier-invoice-manual-sum-dev-20261214-r1/cb9d7fba-978f-42d0-a90e-cc84e1f25a75-attachment.md)
- [Cleanup storage 16319](supplier-invoice-manual-sum-dev-20261214-r1/ea539eb6-1a34-46a3-b619-af254955acdb-attachment.md)
- [Cleanup storage 16320](supplier-invoice-manual-sum-dev-20261214-r1/8a124afd-0e3f-40ce-bd4c-838643cb0343-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/c96ede01-76df-4366-8151-490382806325-attachment.md)",
    "[Cleanup resource 18010](supplier-invoice-manual-sum-dev-20261214-r1/69248b62-130f-4828-a6c6-766b1c77a531-attachment.md)",
    "[Cleanup resource 18011](supplier-invoice-manual-sum-dev-20261214-r1/6c0bb6f4-56b7-4abb-a73f-abe064035f2f-attachment.md)",
    "[Cleanup storage 16282](supplier-invoice-manual-sum-dev-20261214-r1/7db58108-a313-4547-a08e-3863775665aa-attachment.md)",
    "[Cleanup storage 16283](supplier-invoice-manual-sum-dev-20261214-r1/ffe2d103-fd9f-4981-bb64-404ef6a1136d-attachment.md)",
    "[Cleanup storage 16284](supplier-invoice-manual-sum-dev-20261214-r1/225780fd-c1f2-431c-bf5c-efb0b47c2db4-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/c96ede01-76df-4366-8151-490382806325-attachment.md)
- [Cleanup resource 18010](supplier-invoice-manual-sum-dev-20261214-r1/69248b62-130f-4828-a6c6-766b1c77a531-attachment.md)
- [Cleanup resource 18011](supplier-invoice-manual-sum-dev-20261214-r1/6c0bb6f4-56b7-4abb-a73f-abe064035f2f-attachment.md)
- [Cleanup storage 16282](supplier-invoice-manual-sum-dev-20261214-r1/7db58108-a313-4547-a08e-3863775665aa-attachment.md)
- [Cleanup storage 16283](supplier-invoice-manual-sum-dev-20261214-r1/ffe2d103-fd9f-4981-bb64-404ef6a1136d-attachment.md)
- [Cleanup storage 16284](supplier-invoice-manual-sum-dev-20261214-r1/225780fd-c1f2-431c-bf5c-efb0b47c2db4-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-012] manualSumWithoutPricePersistsAcrossUiCreateAndEdit"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/45e8f86f-b508-4698-9aa3-93bb283be00c-attachment.md)",
    "[Cleanup resource 18026](supplier-invoice-manual-sum-dev-20261214-r1/cab26974-4053-4223-99fb-75f4bfb2100e-attachment.md)",
    "[Cleanup resource 18027](supplier-invoice-manual-sum-dev-20261214-r1/48f808ca-140f-4928-884e-cc6055e05abf-attachment.md)",
    "[Cleanup storage 16314](supplier-invoice-manual-sum-dev-20261214-r1/120a521c-b1aa-4bb4-b14c-5da8aa5ec821-attachment.md)",
    "[Cleanup storage 16315](supplier-invoice-manual-sum-dev-20261214-r1/61fa463b-d024-4811-842a-c22151c1df7e-attachment.md)",
    "[Cleanup storage 16316](supplier-invoice-manual-sum-dev-20261214-r1/421b58fc-272f-4714-942e-819b29a284db-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/45e8f86f-b508-4698-9aa3-93bb283be00c-attachment.md)
- [Cleanup resource 18026](supplier-invoice-manual-sum-dev-20261214-r1/cab26974-4053-4223-99fb-75f4bfb2100e-attachment.md)
- [Cleanup resource 18027](supplier-invoice-manual-sum-dev-20261214-r1/48f808ca-140f-4928-884e-cc6055e05abf-attachment.md)
- [Cleanup storage 16314](supplier-invoice-manual-sum-dev-20261214-r1/120a521c-b1aa-4bb4-b14c-5da8aa5ec821-attachment.md)
- [Cleanup storage 16315](supplier-invoice-manual-sum-dev-20261214-r1/61fa463b-d024-4811-842a-c22151c1df7e-attachment.md)
- [Cleanup storage 16316](supplier-invoice-manual-sum-dev-20261214-r1/421b58fc-272f-4714-942e-819b29a284db-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/4eaa1e85-8f48-47a9-a2e1-ab81f8642cd7-attachment.md)",
    "[Cleanup resource 18022](supplier-invoice-manual-sum-dev-20261214-r1/bbca0a5f-3db2-4b49-b365-2877e16ac863-attachment.md)",
    "[Cleanup resource 18023](supplier-invoice-manual-sum-dev-20261214-r1/ed1e0c82-f01e-4d98-b504-29199aa11500-attachment.md)",
    "[Cleanup storage 16306](supplier-invoice-manual-sum-dev-20261214-r1/a419fde0-05c5-40f8-baf7-eaa5b1df66cf-attachment.md)",
    "[Cleanup storage 16307](supplier-invoice-manual-sum-dev-20261214-r1/3fe41f98-1a62-4399-91de-eb3fb71eb501-attachment.md)",
    "[Cleanup storage 16308](supplier-invoice-manual-sum-dev-20261214-r1/79462b6a-d115-4f57-a814-a6bd7c065244-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/4eaa1e85-8f48-47a9-a2e1-ab81f8642cd7-attachment.md)
- [Cleanup resource 18022](supplier-invoice-manual-sum-dev-20261214-r1/bbca0a5f-3db2-4b49-b365-2877e16ac863-attachment.md)
- [Cleanup resource 18023](supplier-invoice-manual-sum-dev-20261214-r1/ed1e0c82-f01e-4d98-b504-29199aa11500-attachment.md)
- [Cleanup storage 16306](supplier-invoice-manual-sum-dev-20261214-r1/a419fde0-05c5-40f8-baf7-eaa5b1df66cf-attachment.md)
- [Cleanup storage 16307](supplier-invoice-manual-sum-dev-20261214-r1/3fe41f98-1a62-4399-91de-eb3fb71eb501-attachment.md)
- [Cleanup storage 16308](supplier-invoice-manual-sum-dev-20261214-r1/79462b6a-d115-4f57-a814-a6bd7c065244-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-021] manualSumWithoutPriceSurvivesCreateAndFullEdit"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/f8ffbe0f-3f05-4cca-84ce-001160917a70-attachment.md)",
    "[Cleanup resource 18012](supplier-invoice-manual-sum-dev-20261214-r1/1712e9fb-e169-46b1-8d43-0feddebdd215-attachment.md)",
    "[Cleanup resource 18013](supplier-invoice-manual-sum-dev-20261214-r1/62249559-593f-4ced-bb22-ff28f3dbcb83-attachment.md)",
    "[Cleanup storage 16286](supplier-invoice-manual-sum-dev-20261214-r1/682c984a-a770-4719-b5b6-dc0b7c743386-attachment.md)",
    "[Cleanup storage 16287](supplier-invoice-manual-sum-dev-20261214-r1/d9dcb3ad-b0b8-452f-8ca6-cd908561d2e2-attachment.md)",
    "[Cleanup storage 16288](supplier-invoice-manual-sum-dev-20261214-r1/5f535acf-8a72-4da6-98ae-192396cb93c3-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/f8ffbe0f-3f05-4cca-84ce-001160917a70-attachment.md)
- [Cleanup resource 18012](supplier-invoice-manual-sum-dev-20261214-r1/1712e9fb-e169-46b1-8d43-0feddebdd215-attachment.md)
- [Cleanup resource 18013](supplier-invoice-manual-sum-dev-20261214-r1/62249559-593f-4ced-bb22-ff28f3dbcb83-attachment.md)
- [Cleanup storage 16286](supplier-invoice-manual-sum-dev-20261214-r1/682c984a-a770-4719-b5b6-dc0b7c743386-attachment.md)
- [Cleanup storage 16287](supplier-invoice-manual-sum-dev-20261214-r1/d9dcb3ad-b0b8-452f-8ca6-cd908561d2e2-attachment.md)
- [Cleanup storage 16288](supplier-invoice-manual-sum-dev-20261214-r1/5f535acf-8a72-4da6-98ae-192396cb93c3-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/d60af9f4-736d-4ad7-aa33-d3bdc0054804-attachment.md)",
    "[Cleanup resource 18008](supplier-invoice-manual-sum-dev-20261214-r1/4b813578-7773-4473-8a0d-a42b709aa600-attachment.md)",
    "[Cleanup resource 18009](supplier-invoice-manual-sum-dev-20261214-r1/25351e24-7e15-4f48-a377-3b6c5154bfcd-attachment.md)",
    "[Cleanup storage 16278](supplier-invoice-manual-sum-dev-20261214-r1/e361ca9d-e80f-4a60-b090-2a437ecae041-attachment.md)",
    "[Cleanup storage 16279](supplier-invoice-manual-sum-dev-20261214-r1/3ef5116a-0c07-41da-a92b-178842dea338-attachment.md)",
    "[Cleanup storage 16280](supplier-invoice-manual-sum-dev-20261214-r1/fdd014b4-9c32-426e-b584-1e5c69d30d9a-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/d60af9f4-736d-4ad7-aa33-d3bdc0054804-attachment.md)
- [Cleanup resource 18008](supplier-invoice-manual-sum-dev-20261214-r1/4b813578-7773-4473-8a0d-a42b709aa600-attachment.md)
- [Cleanup resource 18009](supplier-invoice-manual-sum-dev-20261214-r1/25351e24-7e15-4f48-a377-3b6c5154bfcd-attachment.md)
- [Cleanup storage 16278](supplier-invoice-manual-sum-dev-20261214-r1/e361ca9d-e80f-4a60-b090-2a437ecae041-attachment.md)
- [Cleanup storage 16279](supplier-invoice-manual-sum-dev-20261214-r1/3ef5116a-0c07-41da-a92b-178842dea338-attachment.md)
- [Cleanup storage 16280](supplier-invoice-manual-sum-dev-20261214-r1/fdd014b4-9c32-426e-b584-1e5c69d30d9a-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/6c5b5b58-e97e-4358-8566-c668a2c44586-attachment.md)",
    "[Cleanup resource 18004](supplier-invoice-manual-sum-dev-20261214-r1/1168207f-c3fe-4732-859a-50984d62497b-attachment.md)",
    "[Cleanup resource 18005](supplier-invoice-manual-sum-dev-20261214-r1/751ffd60-a66b-468b-aee3-c7afb63f4848-attachment.md)",
    "[Cleanup storage 16270](supplier-invoice-manual-sum-dev-20261214-r1/5103d955-098d-4855-8226-ea84d1df70d6-attachment.md)",
    "[Cleanup storage 16271](supplier-invoice-manual-sum-dev-20261214-r1/d612c77a-487a-4480-aeb9-33a0a8b7c15f-attachment.md)",
    "[Cleanup storage 16272](supplier-invoice-manual-sum-dev-20261214-r1/f91e1598-8846-493f-b6ed-e608266f7dcf-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/6c5b5b58-e97e-4358-8566-c668a2c44586-attachment.md)
- [Cleanup resource 18004](supplier-invoice-manual-sum-dev-20261214-r1/1168207f-c3fe-4732-859a-50984d62497b-attachment.md)
- [Cleanup resource 18005](supplier-invoice-manual-sum-dev-20261214-r1/751ffd60-a66b-468b-aee3-c7afb63f4848-attachment.md)
- [Cleanup storage 16270](supplier-invoice-manual-sum-dev-20261214-r1/5103d955-098d-4855-8226-ea84d1df70d6-attachment.md)
- [Cleanup storage 16271](supplier-invoice-manual-sum-dev-20261214-r1/d612c77a-487a-4480-aeb9-33a0a8b7c15f-attachment.md)
- [Cleanup storage 16272](supplier-invoice-manual-sum-dev-20261214-r1/f91e1598-8846-493f-b6ed-e608266f7dcf-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-022] automaticSumUpdatesUntilManualOverrideIsSaved"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/a258e4b8-9cb8-4705-8b62-2caa188cf45b-attachment.md)",
    "[Cleanup resource 18002](supplier-invoice-manual-sum-dev-20261214-r1/c7dc9fed-0244-4f85-b1b9-4d5f7c9787ee-attachment.md)",
    "[Cleanup resource 18003](supplier-invoice-manual-sum-dev-20261214-r1/cc243cce-0a14-4e1d-a001-050fda755f43-attachment.md)",
    "[Cleanup storage 16266](supplier-invoice-manual-sum-dev-20261214-r1/44c32bc9-de0e-4f43-a6ab-fbde49edb0f8-attachment.md)",
    "[Cleanup storage 16267](supplier-invoice-manual-sum-dev-20261214-r1/381536c4-3c58-4739-975f-dc74145e5d3d-attachment.md)",
    "[Cleanup storage 16268](supplier-invoice-manual-sum-dev-20261214-r1/471d8189-7508-4b31-bfba-faa30b7a3ecb-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/a258e4b8-9cb8-4705-8b62-2caa188cf45b-attachment.md)
- [Cleanup resource 18002](supplier-invoice-manual-sum-dev-20261214-r1/c7dc9fed-0244-4f85-b1b9-4d5f7c9787ee-attachment.md)
- [Cleanup resource 18003](supplier-invoice-manual-sum-dev-20261214-r1/cc243cce-0a14-4e1d-a001-050fda755f43-attachment.md)
- [Cleanup storage 16266](supplier-invoice-manual-sum-dev-20261214-r1/44c32bc9-de0e-4f43-a6ab-fbde49edb0f8-attachment.md)
- [Cleanup storage 16267](supplier-invoice-manual-sum-dev-20261214-r1/381536c4-3c58-4739-975f-dc74145e5d3d-attachment.md)
- [Cleanup storage 16268](supplier-invoice-manual-sum-dev-20261214-r1/471d8189-7508-4b31-bfba-faa30b7a3ecb-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/ce1124ba-9ce6-4875-826a-cd16097d7afa-attachment.md)",
    "[Cleanup resource 18020](supplier-invoice-manual-sum-dev-20261214-r1/a6b64866-9257-4957-a46c-1dd308143f9a-attachment.md)",
    "[Cleanup resource 18021](supplier-invoice-manual-sum-dev-20261214-r1/8f26f000-4536-401a-8247-3aac962517f4-attachment.md)",
    "[Cleanup storage 16302](supplier-invoice-manual-sum-dev-20261214-r1/476c2be4-6f99-47eb-87c5-fbdd37a54889-attachment.md)",
    "[Cleanup storage 16303](supplier-invoice-manual-sum-dev-20261214-r1/c2a4ae09-947b-41e8-9705-a715b758f993-attachment.md)",
    "[Cleanup storage 16304](supplier-invoice-manual-sum-dev-20261214-r1/e70d9da2-e89c-4873-9d95-3f075db123c1-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/ce1124ba-9ce6-4875-826a-cd16097d7afa-attachment.md)
- [Cleanup resource 18020](supplier-invoice-manual-sum-dev-20261214-r1/a6b64866-9257-4957-a46c-1dd308143f9a-attachment.md)
- [Cleanup resource 18021](supplier-invoice-manual-sum-dev-20261214-r1/8f26f000-4536-401a-8247-3aac962517f4-attachment.md)
- [Cleanup storage 16302](supplier-invoice-manual-sum-dev-20261214-r1/476c2be4-6f99-47eb-87c5-fbdd37a54889-attachment.md)
- [Cleanup storage 16303](supplier-invoice-manual-sum-dev-20261214-r1/c2a4ae09-947b-41e8-9705-a715b758f993-attachment.md)
- [Cleanup storage 16304](supplier-invoice-manual-sum-dev-20261214-r1/e70d9da2-e89c-4873-9d95-3f075db123c1-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/7e483b8d-df0f-4a6a-a15f-da821595afa9-attachment.md)",
    "[Cleanup resource 18014](supplier-invoice-manual-sum-dev-20261214-r1/1c3c495c-56b0-4704-93d0-384b78bc6ca6-attachment.md)",
    "[Cleanup resource 18015](supplier-invoice-manual-sum-dev-20261214-r1/39d4725e-8ec8-4311-b6a8-3bee776fd44e-attachment.md)",
    "[Cleanup storage 16290](supplier-invoice-manual-sum-dev-20261214-r1/f7bc8732-72ba-426d-9dc2-2c7a50202ff2-attachment.md)",
    "[Cleanup storage 16291](supplier-invoice-manual-sum-dev-20261214-r1/67d531ec-e6db-43b2-b88a-b12b4f77e0ca-attachment.md)",
    "[Cleanup storage 16292](supplier-invoice-manual-sum-dev-20261214-r1/2cc1bf1f-9b22-4d2f-a6d9-a8266b993b49-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/7e483b8d-df0f-4a6a-a15f-da821595afa9-attachment.md)
- [Cleanup resource 18014](supplier-invoice-manual-sum-dev-20261214-r1/1c3c495c-56b0-4704-93d0-384b78bc6ca6-attachment.md)
- [Cleanup resource 18015](supplier-invoice-manual-sum-dev-20261214-r1/39d4725e-8ec8-4311-b6a8-3bee776fd44e-attachment.md)
- [Cleanup storage 16290](supplier-invoice-manual-sum-dev-20261214-r1/f7bc8732-72ba-426d-9dc2-2c7a50202ff2-attachment.md)
- [Cleanup storage 16291](supplier-invoice-manual-sum-dev-20261214-r1/67d531ec-e6db-43b2-b88a-b12b4f77e0ca-attachment.md)
- [Cleanup storage 16292](supplier-invoice-manual-sum-dev-20261214-r1/2cc1bf1f-9b22-4d2f-a6d9-a8266b993b49-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-013] automaticSumRecalculatesThroughUiAndAfterReopen"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/817d660c-5ce2-46c8-b2d1-6d356223b0ed-attachment.md)",
    "[Cleanup resource 18018](supplier-invoice-manual-sum-dev-20261214-r1/f94ba0e6-88ed-4e7e-9baa-bb8c985cb524-attachment.md)",
    "[Cleanup resource 18019](supplier-invoice-manual-sum-dev-20261214-r1/86a9c12c-2e82-4043-95e7-d375b8c277e9-attachment.md)",
    "[Cleanup storage 16298](supplier-invoice-manual-sum-dev-20261214-r1/420d6cea-ac41-4cc7-aee9-8b4c8bdf2d2f-attachment.md)",
    "[Cleanup storage 16299](supplier-invoice-manual-sum-dev-20261214-r1/bb4910de-12c3-42aa-929f-738b1336c80d-attachment.md)",
    "[Cleanup storage 16300](supplier-invoice-manual-sum-dev-20261214-r1/91c22a86-9908-405a-86ed-b4b4d054da0e-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-manual-sum-dev-20261214-r1/817d660c-5ce2-46c8-b2d1-6d356223b0ed-attachment.md)
- [Cleanup resource 18018](supplier-invoice-manual-sum-dev-20261214-r1/f94ba0e6-88ed-4e7e-9baa-bb8c985cb524-attachment.md)
- [Cleanup resource 18019](supplier-invoice-manual-sum-dev-20261214-r1/86a9c12c-2e82-4043-95e7-d375b8c277e9-attachment.md)
- [Cleanup storage 16298](supplier-invoice-manual-sum-dev-20261214-r1/420d6cea-ac41-4cc7-aee9-8b4c8bdf2d2f-attachment.md)
- [Cleanup storage 16299](supplier-invoice-manual-sum-dev-20261214-r1/bb4910de-12c3-42aa-929f-738b1336c80d-attachment.md)
- [Cleanup storage 16300](supplier-invoice-manual-sum-dev-20261214-r1/91c22a86-9908-405a-86ed-b4b4d054da0e-attachment.md)


# supplier-invoice-fields-dev-20261212-r1 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '8', 'passed': '6', 'failed': '2', 'skipped': '0'}`. Allure test counts: `{'PASS': 6, 'FAIL': 2}`. Configuration failures: 0.

## TC-SIF-UI-010 — PASS

[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/bb48e3e4-9b87-42ed-aa0b-4a25e992d4ce-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/cc243302-36c1-409a-b4a1-985efb392345-attachment.md)
- [TC-SIF-UI-010 — document columns before editing](supplier-invoice-fields-dev-20261212-r1/1b1f29f8-e132-40cf-8f73-53f42ebe0229-attachment.png)
- [TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-fields-dev-20261212-r1/12ad80a6-272c-46c0-9376-45d48b9b80b6-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/68d786f1-c495-4dd6-b8b6-8f6a10b061b6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/fd41e30f-7f39-4c7b-a5af-839d9842f872-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/7341df0b-3365-4898-8a6a-8b171b4fd9ad-attachment.md)
- [TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-fields-dev-20261212-r1/982cc5ac-e965-49bb-a9bf-fbf10eafe6f7-attachment.png)
- [TC-SIF-UI-010 - final state](supplier-invoice-fields-dev-20261212-r1/cff36465-1251-40a4-b531-0f04c96ad299-attachment.png)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/2602c84b-7aff-44a5-8bb8-0f61064cc895-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261212-r1/9e61831e-4718-44e5-ad5c-2557a4d9b26a-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/c28ab4a7-4579-4d83-90c9-32fc88fb5803-attachment.md)

## TC-SIF-API-020 — PASS

[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/dee38ac7-4927-4080-8d8a-c3af9ecc103d-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/fbe9e7b5-ba52-4daf-bfc8-d5f36af481f6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/53615c0e-73c8-49fc-b2df-e3e182fbbf7e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/b18679f8-da33-49cd-85cb-a58c609258e6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/339a55fb-21d6-45fe-bad7-36c96803e493-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/c4f3c594-ef5a-46f7-a027-4419c42450bb-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3466865f-c5f6-4810-bab7-8e2cb748f349-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/2f915cd9-d209-46ef-9843-e06d5d09f89a-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/77b91b7d-e42d-4ca0-958f-f86943f9c8db-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/28cdb2af-e7bb-436b-bfb6-55fd5aa94e51-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/d7a24075-7547-43e2-8c3a-5351beacdeb4-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/a5c8bc3a-dcfd-4cea-89f8-71d493f9579c-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/ceadde92-2a9a-42e7-92bb-3683c24d396f-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261212-r1/04aa98c2-15e3-4a63-9e0c-aff8a53fec28-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/6a2d91ea-6dbb-4c80-a409-850f9a07f387-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/35d01271-5cdf-41fc-be0d-5833464f4037-attachment.md)

## TC-SIF-API-017 — FAIL

[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated

```
[manually entered sum must persist independently of amount × price] 
expected: 99.99
 but was: 20.5
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3d14da72-f13f-4795-b0cf-93612412f862-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/821e8292-bee5-48db-865a-9a28873e1391-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/efde5941-e01f-45f3-8a3f-3fdfebbd649c-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/6c4f19f5-b3e4-43d6-9ba8-54b24b047037-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/7aa17ebd-7253-48fc-b82c-be3c5b6d80b5-attachment.md)

## TC-SIF-UI-009 — FAIL

[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen

```
Locator expected to have count: 1
Received: 0

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-line-0-sum\"]").and(locator("input, textarea, [contenteditable='true']"))
    9 × locator resolved to 0 elements
      - unexpected value "0"
```

- [TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-fields-dev-20261212-r1/0f56a2dd-5244-4491-ae1b-fc68e3bfacee-attachment.png)
- [TC-SIF-UI-009 - failure](supplier-invoice-fields-dev-20261212-r1/52d32981-1cc2-4de4-9a6b-7b618372506f-attachment.png)

## TC-SIF-API-018 — PASS

[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/835c4650-5d87-44d3-928d-20fb64848a16-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/b8e0d2d6-f48a-4a8f-b87f-824e0151707e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/0ad10b01-0ddc-46a6-8d43-ff542774a074-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/f6554e5a-21e6-4596-bd9b-53d056673a3d-attachment.md)
- [SUPPLIER_INVOICE_POSITIONS](supplier-invoice-fields-dev-20261212-r1/388a24b3-c5ec-4817-bfdc-521fb652a0e6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/ce56c27e-dd88-421e-ace8-bbb00c75816b-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/aa16d5ca-ae14-4c2e-b55e-daf3a0e8248c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/f73ef014-db96-4820-8f01-4964de8372d4-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/23d41050-d862-4860-bcb1-5175381092dc-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261212-r1/fc605c00-c176-4496-b029-888cf5b1c9cf-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/560c6e2b-aeb1-49c7-a4fb-7a7b26e685bb-attachment.md)

## TC-SIF-API-016 — PASS

[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/49af6743-22f9-4073-8543-6aeff4d0937c-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/2a14d3f3-e6df-48d3-b93f-3820de12a17e-attachment.md)

## TC-SIF-API-019 — PASS

[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/2d717a7c-3dac-4d79-8b44-ed46edb35973-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261212-r1/021dd5a0-db4c-4b03-be96-246a1835688a-attachment.md)

## TC-SIF-UI-011 — PASS

[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi

- [TC-SIF-UI-011 — optional fields left blank](supplier-invoice-fields-dev-20261212-r1/b9af873d-98ed-406d-acbf-b98783f0b640-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/c02cf99e-ee0f-44b2-85c0-e2d13dc8373c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3ee38cdb-f0b6-4ab6-85cc-b76736caa40d-attachment.md)
- [TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-fields-dev-20261212-r1/e847de91-b919-4eb3-a94f-1adede74580f-attachment.png)
- [TC-SIF-UI-011 - final state](supplier-invoice-fields-dev-20261212-r1/e15db0a7-6584-4677-ba64-05711c5b9baf-attachment.png)

## Деталі та конфігурації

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
    "FAIL": 2
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-010",
      "name": "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
        {
          "name": "Arrange: власні parent/recipient/control локації та два ресурси",
          "status": "passed"
        },
        {
          "name": "API: створити ізольовану батьківську локацію «invoice-import-parent»",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити дочірню локацію parentId=16177, prefix=invoice-import-recipient",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити EXTERNAL дочірню локацію parentId=16177, prefix=invoice-import-control",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17911 на складі 16178",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17912 на складі 16178",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17911 на складі 16179",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17912 на складі 16179",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: reopen invoice with required reason",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17911 на складі 16178",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17912 на складі 16178",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17911 на складі 16179",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/bb48e3e4-9b87-42ed-aa0b-4a25e992d4ce-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/cc243302-36c1-409a-b4a1-985efb392345-attachment.md)",
        "[TC-SIF-UI-010 — document columns before editing](supplier-invoice-fields-dev-20261212-r1/1b1f29f8-e132-40cf-8f73-53f42ebe0229-attachment.png)",
        "[TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-fields-dev-20261212-r1/12ad80a6-272c-46c0-9376-45d48b9b80b6-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/68d786f1-c495-4dd6-b8b6-8f6a10b061b6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/fd41e30f-7f39-4c7b-a5af-839d9842f872-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/7341df0b-3365-4898-8a6a-8b171b4fd9ad-attachment.md)",
        "[TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-fields-dev-20261212-r1/982cc5ac-e965-49bb-a9bf-fbf10eafe6f7-attachment.png)",
        "[TC-SIF-UI-010 - final state](supplier-invoice-fields-dev-20261212-r1/cff36465-1251-40a4-b531-0f04c96ad299-attachment.png)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/2602c84b-7aff-44a5-8bb8-0f61064cc895-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261212-r1/9e61831e-4718-44e5-ad5c-2557a4d9b26a-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/c28ab4a7-4579-4d83-90c9-32fc88fb5803-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-020",
      "name": "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17899 на складі 16154",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17900 на складі 16154",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17899 на складі 16155",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/dee38ac7-4927-4080-8d8a-c3af9ecc103d-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/fbe9e7b5-ba52-4daf-bfc8-d5f36af481f6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/53615c0e-73c8-49fc-b2df-e3e182fbbf7e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/b18679f8-da33-49cd-85cb-a58c609258e6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/339a55fb-21d6-45fe-bad7-36c96803e493-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/c4f3c594-ef5a-46f7-a027-4419c42450bb-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3466865f-c5f6-4810-bab7-8e2cb748f349-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/2f915cd9-d209-46ef-9843-e06d5d09f89a-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/77b91b7d-e42d-4ca0-958f-f86943f9c8db-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/28cdb2af-e7bb-436b-bfb6-55fd5aa94e51-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/d7a24075-7547-43e2-8c3a-5351beacdeb4-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/a5c8bc3a-dcfd-4cea-89f8-71d493f9579c-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/ceadde92-2a9a-42e7-92bb-3683c24d396f-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261212-r1/04aa98c2-15e3-4a63-9e0c-aff8a53fec28-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/6a2d91ea-6dbb-4c80-a409-850f9a07f387-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/35d01271-5cdf-41fc-be0d-5833464f4037-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-017",
      "name": "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated",
      "status": "FAIL",
      "error": "[manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5",
      "trace": "org.opentest4j.AssertionFailedError: [manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.manualSumIsPersistedInsteadOfRecalculated(SupplierInvoiceFlowApiTest.java:53)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:565)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17905 на складі 16166",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17906 на складі 16166",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17905 на складі 16167",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17906 на складі 16167",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17906 на складі 16166",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17905 на складі 16167",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3d14da72-f13f-4795-b0cf-93612412f862-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/821e8292-bee5-48db-865a-9a28873e1391-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/efde5941-e01f-45f3-8a3f-3fdfebbd649c-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/6c4f19f5-b3e4-43d6-9ba8-54b24b047037-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/7aa17ebd-7253-48fc-b82c-be3c5b6d80b5-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-009",
      "name": "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "status": "FAIL",
      "error": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.hasCount(LocatorAssertionsImpl.java:209)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.hasCount(LocatorAssertions.java:1634)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.manualSumCanBeEnteredAndSurvivesSaveAndReopen(SupplierInvoiceFlowUiTest.java:37)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:565)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
        {
          "name": "Arrange: власні parent/recipient/control локації та два ресурси",
          "status": "passed"
        },
        {
          "name": "API: створити ізольовану батьківську локацію «invoice-import-parent»",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити дочірню локацію parentId=16185, prefix=invoice-import-recipient",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити EXTERNAL дочірню локацію parentId=16185, prefix=invoice-import-control",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17915 на складі 16186",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17916 на складі 16186",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17915 на складі 16187",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17916 на складі 16187",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-fields-dev-20261212-r1/0f56a2dd-5244-4491-ae1b-fc68e3bfacee-attachment.png)",
        "[TC-SIF-UI-009 - failure](supplier-invoice-fields-dev-20261212-r1/52d32981-1cc2-4de4-9a6b-7b618372506f-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-018",
      "name": "[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17903 на складі 16162",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17904 на складі 16162",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17903 на складі 16163",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/835c4650-5d87-44d3-928d-20fb64848a16-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261212-r1/b8e0d2d6-f48a-4a8f-b87f-824e0151707e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/0ad10b01-0ddc-46a6-8d43-ff542774a074-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/f6554e5a-21e6-4596-bd9b-53d056673a3d-attachment.md)",
        "[SUPPLIER_INVOICE_POSITIONS](supplier-invoice-fields-dev-20261212-r1/388a24b3-c5ec-4817-bfdc-521fb652a0e6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/ce56c27e-dd88-421e-ace8-bbb00c75816b-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261212-r1/aa16d5ca-ae14-4c2e-b55e-daf3a0e8248c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/f73ef014-db96-4820-8f01-4964de8372d4-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/23d41050-d862-4860-bcb1-5175381092dc-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261212-r1/fc605c00-c176-4496-b029-888cf5b1c9cf-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/560c6e2b-aeb1-49c7-a4fb-7a7b26e685bb-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-016",
      "name": "[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17901 на складі 16158",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17902 на складі 16158",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17901 на складі 16159",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17902 на складі 16159",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17902 на складі 16158",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17901 на складі 16159",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/49af6743-22f9-4073-8543-6aeff4d0937c-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/2a14d3f3-e6df-48d3-b93f-3820de12a17e-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-019",
      "name": "[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17907 на складі 16170",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17908 на складі 16170",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17907 на складі 16171",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17908 на складі 16171",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17908 на складі 16170",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17907 на складі 16171",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/2d717a7c-3dac-4d79-8b44-ed46edb35973-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261212-r1/021dd5a0-db4c-4b03-be96-246a1835688a-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-011",
      "name": "[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
        {
          "name": "Arrange: власні parent/recipient/control локації та два ресурси",
          "status": "passed"
        },
        {
          "name": "API: створити ізольовану батьківську локацію «invoice-import-parent»",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити дочірню локацію parentId=16173, prefix=invoice-import-recipient",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити EXTERNAL дочірню локацію parentId=16173, prefix=invoice-import-control",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17909 на складі 16174",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17910 на складі 16174",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17909 на складі 16175",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17910 на складі 16175",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17909 на складі 16174",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17910 на складі 16174",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17909 на складі 16175",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17910 на складі 16175",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17910 на складі 16174",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17909 на складі 16175",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-011 — optional fields left blank](supplier-invoice-fields-dev-20261212-r1/b9af873d-98ed-406d-acbf-b98783f0b640-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/c02cf99e-ee0f-44b2-85c0-e2d13dc8373c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261212-r1/3ee38cdb-f0b6-4ab6-85cc-b76736caa40d-attachment.md)",
        "[TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-fields-dev-20261212-r1/e847de91-b919-4eb3-a94f-1adede74580f-attachment.png)",
        "[TC-SIF-UI-011 - final state](supplier-invoice-fields-dev-20261212-r1/e15db0a7-6584-4677-ba64-05711c5b9baf-attachment.png)"
      ]
    }
  ]
}
```

# supplier-invoice-fields-dev-20261211-r2 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '1', 'passed': '1', 'failed': '0', 'skipped': '0'}`. Allure test counts: `{'PASS': 1}`. Configuration failures: 0.

## TC-SIF-UI-010 — PASS

[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/9e59d303-534e-486b-82cc-6b93f5d444ca-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/d38b7e70-7425-4cf7-ab03-4f5c56c2cf2d-attachment.md)
- [TC-SIF-UI-010 — document columns before editing](supplier-invoice-fields-dev-20261211-r2/0892f5ad-ea4e-4f8e-a4d5-cfca180ef2dd-attachment.png)
- [TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-fields-dev-20261211-r2/41aaf9f0-4398-476e-8e52-7f50541b1ffd-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/c37e0a0f-ed49-4de7-93e7-0bc65879b1c1-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/13ac0916-aa6d-484c-ac93-ecc86c7c04d7-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r2/311959d8-6bf5-44e4-8998-8a6aea5a9121-attachment.md)
- [TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-fields-dev-20261211-r2/97412919-9f44-4125-b7fe-e6e87d421b79-attachment.png)
- [TC-SIF-UI-010 - final state](supplier-invoice-fields-dev-20261211-r2/4aef31e7-5a6f-48be-9fb4-4e32279b7fa4-attachment.png)
- [Create invoice](supplier-invoice-fields-dev-20261211-r2/fc71940b-9940-4154-b449-42473c5c623a-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261211-r2/7bc7541b-d853-4aa7-85cb-276600803ae2-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r2/07d92797-ba5f-4c94-ab7c-17a63e1f4210-attachment.md)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 1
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
          "name": "API: створити дочірню локацію parentId=15980, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15980, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17883 на складі 15982",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17884 на складі 15982",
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
          "name": "API: Залишок ресурсу 17883 на складі 15983",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17884 на складі 15983",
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
          "name": "API: Залишок ресурсу 17883 на складі 15982",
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
          "name": "API: Залишок ресурсу 17884 на складі 15982",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17883 на складі 15983",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/9e59d303-534e-486b-82cc-6b93f5d444ca-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/d38b7e70-7425-4cf7-ab03-4f5c56c2cf2d-attachment.md)",
        "[TC-SIF-UI-010 — document columns before editing](supplier-invoice-fields-dev-20261211-r2/0892f5ad-ea4e-4f8e-a4d5-cfca180ef2dd-attachment.png)",
        "[TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-fields-dev-20261211-r2/41aaf9f0-4398-476e-8e52-7f50541b1ffd-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/c37e0a0f-ed49-4de7-93e7-0bc65879b1c1-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r2/13ac0916-aa6d-484c-ac93-ecc86c7c04d7-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r2/311959d8-6bf5-44e4-8998-8a6aea5a9121-attachment.md)",
        "[TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-fields-dev-20261211-r2/97412919-9f44-4125-b7fe-e6e87d421b79-attachment.png)",
        "[TC-SIF-UI-010 - final state](supplier-invoice-fields-dev-20261211-r2/4aef31e7-5a6f-48be-9fb4-4e32279b7fa4-attachment.png)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r2/fc71940b-9940-4154-b449-42473c5c623a-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261211-r2/7bc7541b-d853-4aa7-85cb-276600803ae2-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r2/07d92797-ba5f-4c94-ab7c-17a63e1f4210-attachment.md)"
      ]
    }
  ]
}
```

# supplier-invoice-flow-dev-20261208-r6 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '1', 'passed': '1', 'failed': '0', 'skipped': '0'}`. Allure test counts: `{'PASS': 1}`. Configuration failures: 0.

## TC-SIF-UI-008 — PASS

[TC-SIF-UI-008] kitCompositionPopupReturnsAndLatePartClosesInvoice

- [KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r6/b0e635ee-72ca-4ce0-b3ed-6720f02b1196-attachment.md)
- [Equipment receipt](supplier-invoice-flow-dev-20261208-r6/a98c5a9c-7350-4dd8-90c1-e0ed6ddc5d2c-attachment.md)
- [TC-SIF-UI-008 — frozen kit composition in receipt popup](supplier-invoice-flow-dev-20261208-r6/656d1084-39cb-4431-bce1-c2d63b81fc6f-attachment.png)
- [TC-SIF-UI-008 — late part confirmation](supplier-invoice-flow-dev-20261208-r6/fd905bc7-55ac-4d86-8004-aec6dcbe72c3-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r6/3752c236-2c50-4ae2-9e4f-70dd8a1eafd8-attachment.md)
- [TC-SIF-UI-008 - final state](supplier-invoice-flow-dev-20261208-r6/9d32d881-352a-47bb-b2a0-b44b942f4019-attachment.png)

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
      "testCaseId": "TC-SIF-UI-008",
      "name": "[TC-SIF-UI-008] kitCompositionPopupReturnsAndLatePartClosesInvoice",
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
          "name": "API: створити дочірню локацію parentId=15727, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15727, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17736 на складі 15728",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17737 на складі 15728",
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
          "name": "API: Залишок ресурсу 17736 на складі 15729",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17737 на складі 15729",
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
          "name": "API Request: POST /api/v1/equipment/kits/specifications [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: receive equipment and kits with invoice as ADMIN",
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
          "name": "API: Залишок ресурсу 17737 на складі 15728",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17736 на складі 15729",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r6/b0e635ee-72ca-4ce0-b3ed-6720f02b1196-attachment.md)",
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r6/a98c5a9c-7350-4dd8-90c1-e0ed6ddc5d2c-attachment.md)",
        "[TC-SIF-UI-008 — frozen kit composition in receipt popup](supplier-invoice-flow-dev-20261208-r6/656d1084-39cb-4431-bce1-c2d63b81fc6f-attachment.png)",
        "[TC-SIF-UI-008 — late part confirmation](supplier-invoice-flow-dev-20261208-r6/fd905bc7-55ac-4d86-8004-aec6dcbe72c3-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r6/3752c236-2c50-4ae2-9e4f-70dd8a1eafd8-attachment.md)",
        "[TC-SIF-UI-008 - final state](supplier-invoice-flow-dev-20261208-r6/9d32d881-352a-47bb-b2a0-b44b942f4019-attachment.png)"
      ]
    }
  ]
}
```

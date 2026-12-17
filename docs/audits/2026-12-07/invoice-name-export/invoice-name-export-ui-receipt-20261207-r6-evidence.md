# Фактичні результати та докази

```json
{
  "runId": "invoice-name-export-ui-receipt-20261207-r6",
  "counts": {
    "PASS": 1,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "PASS",
      "durationMs": 10650,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
    {
      "name": "[TC-INVNAME-EXP-UI-004] renamedReceiptFieldSavesEnteredInvoiceName",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "XLSX: назва в накладній відповідає інвентарному номеру, без витоку між одиницями",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "Повторний GET: назви в отриманнях та контрольна порожня локація",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/equipment/{id} [default] → EquipmentResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        }
      ]
    }
  ],
  "evidence": [
    {
      "label": "TC-INVNAME-EXP-UI-004 — підпис поля отримання",
      "file": "invoice-name-export-ui-receipt-20261207-r6/TC-INVNAME-EXP-UI-004 _ підпис поля отримання-c24ac53d-edb4-4487-a4b4-f32f06adc149-attachment.png"
    },
    {
      "label": "UI receipt export",
      "file": "invoice-name-export-ui-receipt-20261207-r6/UI receipt export-0c217f11-5cf9-43cc-bb2f-8cba1da3af1a-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — збережене майно після reload",
      "file": "invoice-name-export-ui-receipt-20261207-r6/TC-INVNAME-EXP-UI-004 _ збережене майно після reload-5c34fae6-1b24-4918-b70b-507aac61cd34-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 - final state",
      "file": "invoice-name-export-ui-receipt-20261207-r6/TC-INVNAME-EXP-UI-004 - final state-0698b3e0-dc11-40af-aa5a-8b26bd448309-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-ui-receipt-20261207-r6/Invoice export XLSX-1f22f5d9-7ee1-455d-b37d-7d20955fbfa3-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-ui-receipt-20261207-r6/Invoice export rows-3a80d9d1-773f-41df-bb52-98cf41c14c69-attachment.txt"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-ui-receipt-20261207-r6/Owned invoice export data-8a3a4d3a-28e1-4093-9f8b-5ceb62236791-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-ui-receipt-20261207-r6/Cleanup invoice export-eca8df68-d0f7-47a8-8188-326ca6ac961f-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-ui-receipt-20261207-r6/Equipment comments cleanup-d1bec740-481e-4f15-abb4-4a28b6241c44-attachment.txt"
    }
  ]
}
```

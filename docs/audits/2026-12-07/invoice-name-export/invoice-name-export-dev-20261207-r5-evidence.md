# Фактичні результати та докази

```json
{
  "runId": "invoice-name-export-dev-20261207-r5",
  "counts": {
    "PASS": 4,
    "FAIL": 3,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-002",
      "status": "PASS",
      "durationMs": 5532,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "FAIL",
      "durationMs": 5585,
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 200\n but was: 500\nat InvoiceNameExportApiTest.lambda$checkResource$0(InvoiceNameExportApiTest.java:40)\n-- failure 2 --\nexpected: 200\n but was: 500\nat InvoiceNameExportApiTest.lambda$checkResource$0(InvoiceNameExportApiTest.java:40)"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "PASS",
      "durationMs": 4715,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-003",
      "status": "PASS",
      "durationMs": 2668,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "FAIL",
      "durationMs": 32715,
      "errorMessage": "Timeout 30000ms exceeded"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "PASS",
      "durationMs": 4155,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "FAIL",
      "durationMs": 32890,
      "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Інше (волонтери, тощо)\").setExact(true))"
    }
  ],
  "configurationFailures": [],
  "allure": [
    {
      "name": "[TC-INVNAME-EXP-UI-004] renamedReceiptFieldSavesEnteredInvoiceName",
      "status": "broken",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4158494222910454875\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Інше (волонтери, тощо)\").setExact(true))\n",
      "steps": []
    },
    {
      "name": "[TC-INVNAME-EXP-API-003] scopedAndAnonymousExportsDoNotLeakInvoiceNames",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "API Request: GET /api/v1/relocations/export [default] → byte[] as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/relocations/export [default] → byte[] as ANONYMOUS with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/export-analytics/equipment [default] → byte[] as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/export-analytics/equipment [default] → byte[] as ANONYMOUS with query params",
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
    },
    {
      "name": "[TC-INVNAME-EXP-UI-003] equipmentListDownloadsInvoiceNames",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "Перехід: Майно (/equipment)",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "XLSX: назва в накладній відповідає інвентарному номеру, без витоку між одиницями",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    },
    {
      "name": "[TC-INVNAME-EXP-UI-002] globalExportDownloadsInvoiceNames",
      "status": "broken",
      "message": "Timeout 30000ms exceeded",
      "steps": [
        {
          "name": "Перехід: Експорт даних (/export-analytics)",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    },
    {
      "name": "[TC-INVNAME-EXP-API-002] equipmentExportKeepsNamesPerInventoryNumber",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "API Request: GET /api/v1/export-analytics/equipment [default] → byte[] as ADMIN with query params",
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
    },
    {
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "failed",
      "message": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\nexpected: 200\r\n but was: 500\r\nat InvoiceNameExportApiTest.lambda$checkResource$0(InvoiceNameExportApiTest.java:40)\r\n-- failure 2 --\r\nexpected: 200\r\n but was: 500\r\nat InvoiceNameExportApiTest.lambda$checkResource$0(InvoiceNameExportApiTest.java:40)",
      "steps": [
        {
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=15386, type=RESOURCE, include_batches=false}",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations/export [default] → byte[] as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {include_batches=false, start=2026-12-07, end=2026-12-07}",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            },
            {
              "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=15386, type=RESOURCE, include_batches=true}",
          "status": "failed",
          "message": "\r\nexpected: 200\r\n but was: 500",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations/export [default] → byte[] as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {include_batches=true, start=2026-12-07, end=2026-12-07}",
          "status": "failed",
          "message": "\r\nexpected: 200\r\n but was: 500",
          "steps": [
            {
              "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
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
    },
    {
      "name": "[TC-INVNAME-EXP-UI-001] receivedJournalDownloadsInvoiceNames",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    }
  ],
  "evidence": [
    {
      "label": "TC-INVNAME-EXP-UI-004 - failure",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-004 - failure-183b1bf7-da73-46fc-8310-b2b026b5496e-attachment.png"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r5/Owned invoice export data-dac089e5-7ece-4b76-9a53-399732a2cf52-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r5/Cleanup invoice export-9fd696c5-7508-493d-a781-89a345c8e064-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r5/Equipment comments cleanup-73ac8742-085b-4e41-9180-c80c896633b3-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 — експорт майна",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-003 _ експорт майна-59d98b27-7f50-49cf-8018-82cea61b9b84-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 - final state",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-003 - final state-38a2280c-493b-419b-a71e-387201d04fd0-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-94e1c250-95cf-477a-99fc-e933d16297eb-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-0798a146-7bb7-4ed9-b91a-55abdf9d6745-attachment.txt"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r5/Owned invoice export data-73f7b8d8-e441-4db5-9c5b-700830b6aa38-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r5/Cleanup invoice export-9b15d79a-ac71-4ce4-90da-d89052eee907-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r5/Equipment comments cleanup-0309c456-e871-4763-bd7d-7b6c3e7bf953-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — Експорт даних",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-002 _ Експорт даних-ea5fde1e-f2b6-4bd1-b154-864c9dee86aa-attachment.png"
    },
    {
      "label": "Переміщення_2026-12-07_2026-12-07.xlsx",
      "file": "invoice-name-export-dev-20261207-r5/Переміщення_2026-12-07_2026-12-07.xlsx-cf9d1683-551c-4e4e-8218-57342f6dfd2d-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - failure",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-002 - failure-61c23b00-adf7-4df9-93da-4334db1e944d-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-36e36d54-bb40-48c1-b6d0-61a5c818c5f3-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-9678d9b8-9cd1-4602-9c8b-3459e0ea88bd-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-21f0698e-185a-498c-8bd3-6c5d4da548a7-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-dd49f854-d06d-4f7f-8873-7a6ee5fb31c7-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-c782c8c3-014a-4fb2-bba9-7be242bb45ea-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-5766372c-65d5-47e3-85ca-5937e49901e8-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-c098595e-d5a0-4f08-b6ea-209ba31594c4-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-b72200c9-314f-442b-a7c4-c0e5d1ccf96e-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — експорт отримань",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-001 _ експорт отримань-cf46caa5-5b75-4e61-8fd7-3f26e2675073-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - final state",
      "file": "invoice-name-export-dev-20261207-r5/TC-INVNAME-EXP-UI-001 - final state-f3880bea-9de2-4d15-9014-82f5c138c750-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export XLSX-7d53d4c3-8224-4117-b6e4-c5c40335e247-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-name-export-dev-20261207-r5/Invoice export rows-91d0bf17-80a4-428e-abd3-a6aaf525d4ff-attachment.txt"
    }
  ]
}
```

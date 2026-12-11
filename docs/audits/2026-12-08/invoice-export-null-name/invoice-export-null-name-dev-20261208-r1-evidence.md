# Фактичні результати та докази

```json
{
  "runId": "invoice-export-null-name-dev-20261208-r1",
  "counts": {
    "PASS": 4,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "PASS",
      "durationMs": 8562,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "PASS",
      "durationMs": 5492,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "PASS",
      "durationMs": 12267,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "PASS",
      "durationMs": 10561,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
    {
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=15732, type=RESOURCE, startDate=2026-12-08, endDate=2026-12-08, include_batches=false}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {include_batches=false, start=2026-12-08, end=2026-12-08}",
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
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=15732, type=RESOURCE, startDate=2026-12-08, endDate=2026-12-08, include_batches=true}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {include_batches=true, start=2026-12-08, end=2026-12-08}",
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
          "name": "Повторний GET: назви в отриманнях та контрольна порожня локація",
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
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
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
        },
        {
          "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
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
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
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
      "name": "[TC-INVNAME-EXP-UI-002] globalExportDownloadsInvoiceNames",
      "status": "passed",
      "message": "",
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
        },
        {
          "name": "XLSX: точні назви та кількість у трьох незалежних отриманнях ресурсу",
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
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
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
      "label": "Owned invoice export data",
      "file": "invoice-export-null-name-dev-20261208-r1/Owned invoice export data-465d9afa-b49d-46b7-9e6f-68214f808844-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-export-null-name-dev-20261208-r1/Cleanup invoice export-dbdc62e3-58b6-4a1a-a815-47df545f8c96-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-export-null-name-dev-20261208-r1/Equipment comments cleanup-5b796406-ae84-4b8f-8500-c2ee65df97f6-attachment.txt"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP GET _api_v1_rel-e866384e-99cc-4cc7-9034-e68dc23e2e5e-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-783435aa-8a64-4e6c-bb5b-4e1a612d9d96-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-a9782719-f9fc-4eb6-8b1e-2dbd92ffb9d8-attachment.txt"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP GET _api_v1_exp-af64a29a-fb38-49fd-9707-3de7edf6384b-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-9edacf39-8265-4b82-b859-e329bed6eaf4-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-2d242062-df69-4913-aa6c-ba847e83d8bc-attachment.txt"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP GET _api_v1_rel-b64b5ce5-3081-4645-be5b-ac784801bf1f-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-b9f6c03e-da24-492d-ad40-e5386e3e93c6-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-6c1ff6ee-767d-4947-af39-b6e65d5b65cd-attachment.txt"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP GET _api_v1_exp-74cc0c92-7500-4883-b1ca-e075d15ff112-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-2647fc4e-c30f-4cce-9de0-2a76bdda0fa1-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-09ba5aa7-1667-4327-b013-b60e04850c2e-attachment.txt"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export persisted readback-c14a72cb-d3e3-4f32-bf67-c10852bd8c6f-attachment.txt"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-export-null-name-dev-20261208-r1/Owned invoice export data-b0aac6a0-4240-436e-b578-f1ad31d9f4d9-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-export-null-name-dev-20261208-r1/Cleanup invoice export-383579a3-144a-428b-b9f5-e5a604465a2b-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-export-null-name-dev-20261208-r1/Equipment comments cleanup-71e6df16-6f39-4113-9b1c-a533163f5532-attachment.txt"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export persisted readback-6113d1b2-4cfe-4d2a-b44d-f75d93648fe4-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — експорт отримань",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-001 _ експорт отр-b7b671f9-e107-4e06-81b9-e9ec7d5b4428-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "invoice-export-null-name-dev-20261208-r1/Запит експорту-025d42f0-aae6-45e3-a178-55f9c9788762-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — меню По партійно",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-001 _ меню По пар-e1b8ec80-72d8-4da1-a24d-c9c64a0ea0d7-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "invoice-export-null-name-dev-20261208-r1/Запит експорту-fde8f169-9b93-4002-b1a1-0fa7cdaef4c4-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - final state",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-001 - final state-c9aaa488-3ec5-4c14-9e24-54ea79097a72-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-85ba8ad9-4d12-4abe-9528-0d63467e5534-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-c4e94026-a8f8-41f1-9ea5-715bbe566080-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-5798283c-7995-4b5b-b8b3-b332b7c1ea61-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-3778d41e-6c8d-4960-8212-fd477a1fd746-attachment.txt"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export persisted readback-bc21d702-7fa3-4e6a-a1d5-3c9dae3534fa-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — Експорт даних",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-002 _ Експорт дан-8043bb10-6bb0-4e58-a471-e1512e6a3acf-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP UI-5a4ea574-1e5f-4190-99be-9d2f6af2d142-attachment.txt"
    },
    {
      "label": "Переміщення_2026-12-08_2026-12-08.xlsx",
      "file": "invoice-export-null-name-dev-20261208-r1/Переміщення_2026-12-08_2026-12-08.x-94714657-33cf-454c-b18a-e3f9f63b8ba8-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — включити партії та техкарти",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-002 _ включити па-16a98103-3f26-46f7-bf3f-289f4f423638-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export HTTP UI-577db2a4-94e3-4857-86f5-470bdc86b702-attachment.txt"
    },
    {
      "label": "Переміщення_2026-12-08_2026-12-08.xlsx",
      "file": "invoice-export-null-name-dev-20261208-r1/Переміщення_2026-12-08_2026-12-08.x-e051f0d6-86ce-4c55-9576-39d2576ad8cd-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - final state",
      "file": "invoice-export-null-name-dev-20261208-r1/TC-INVNAME-EXP-UI-002 - final state-ce82b928-f521-4f0e-9d82-bde38d8f360b-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-1e331f45-e056-4ebc-9b79-86f3dcd260a1-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-53f9ee60-1f37-42f8-a990-3b524fe13a02-attachment.txt"
    },
    {
      "label": "Invoice export XLSX",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export XLSX-1ae05aa4-73eb-4ce0-9055-bbafea0321a8-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export rows-b1a9e6ea-d933-4180-85d6-1cf2bbcab7e7-attachment.txt"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "invoice-export-null-name-dev-20261208-r1/Invoice export persisted readback-f8187bdc-b7e4-4b67-996d-b96d6ec6cb3c-attachment.txt"
    }
  ]
}
```

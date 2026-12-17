# Фактичні результати та докази

```json
{
  "runId": "cpma-1271-dev-20261212-r1",
  "counts": {
    "PASS": 7,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-002",
      "status": "PASS",
      "durationMs": 7034,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "PASS",
      "durationMs": 6187,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "PASS",
      "durationMs": 5395,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-003",
      "status": "PASS",
      "durationMs": 5766,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "PASS",
      "durationMs": 7936,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "PASS",
      "durationMs": 7888,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "PASS",
      "durationMs": 10668,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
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
    },
    {
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=16141, type=RESOURCE, startDate=2026-12-12, endDate=2026-12-12, include_batches=false}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {end=2026-12-12, start=2026-12-12, include_batches=false}",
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
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=16141, type=RESOURCE, startDate=2026-12-12, endDate=2026-12-12, include_batches=true}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {end=2026-12-12, start=2026-12-12, include_batches=true}",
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
          "name": "Anonymous не отримує глобальний експорт переміщень",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ANONYMOUS with query params",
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
    }
  ],
  "evidence": [
    {
      "label": "TC-INVNAME-EXP-UI-001 — експорт отримань",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-001 _ експорт отр-73f4212c-0605-48a7-bc87-e8b4b1d067af-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r1/Запит експорту-84d09e55-02cb-4024-b04f-0a08203a04de-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — меню По партійно",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-001 _ меню По пар-a25f8bd8-1d4c-4a7a-bfa2-7e4912b42536-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r1/Запит експорту-6a179331-1843-4066-b1dc-9006e198f492-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - final state",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-001 - final state-10a7c8cb-1674-46c4-aad2-e692e5f7fb09-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-d8c0f116-906e-4b4f-96b9-bdff9c0d06ba-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-ab34518c-2465-464c-b18f-da90a93d8409-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-6f923de6-b3db-4d9f-9cae-d3bf48383a65-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-c805c797-985f-4aad-a935-d9985d35cfa7-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-92c98f4c-33b7-4250-8551-723bed0b69c9-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-17aaacb8-f58c-4c2e-a4c9-0c6605b837db-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-ab16f993-656f-428b-958c-9faa746cca58-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-948e6eef-b558-4530-965e-804d3328275b-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 — експорт майна",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-003 _ експорт май-98e67efe-4c3d-45e4-a0f5-99b1286bd4e6-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r1/Запит експорту-cf997738-d7d3-46b7-a927-eedb5d07db67-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 - final state",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-003 - final state-1124b92f-0ca3-4691-8065-24f8308f48f7-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-478da16b-f75c-4c1c-b6e0-40dd5cb514ba-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-1a3cbcdc-7152-4dfc-8218-d1db7794b7ad-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-dfd2d59c-1f28-4782-aff8-0c61c2484c4f-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — Експорт даних",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-002 _ Експорт дан-7429989d-e334-4d8a-88a7-6058ec63a544-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP UI-79e1e8cf-0b3d-462e-948f-857e94535613-attachment.txt.md"
    },
    {
      "label": "Переміщення_2026-12-12_2026-12-12.xlsx",
      "file": "cpma-1271-dev-20261212-r1/Переміщення_2026-12-12_2026-12-12.x-384b14f0-6aa6-4456-8531-ec1f09266cb3-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — включити партії та техкарти",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-002 _ включити па-d473e504-6c00-4fa1-805d-e3ea8df0b9fc-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP UI-69850135-7050-4c80-b6ee-7eb6235a7c97-attachment.txt.md"
    },
    {
      "label": "Переміщення_2026-12-12_2026-12-12.xlsx",
      "file": "cpma-1271-dev-20261212-r1/Переміщення_2026-12-12_2026-12-12.x-6fefe18e-62f8-460f-ac08-1a6383752c60-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - final state",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-002 - final state-c021c2c5-78ea-4cdd-a5f5-9b019aaf7300-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-66bc7758-ea2d-4d09-b650-6fab7235e560-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-35f65289-7ce7-4e65-81df-6e88b80fd990-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-6be6b404-93b3-4ffa-a6cb-437dd02b7b28-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-6dd6fd02-762f-4db3-8d68-44990cf23897-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-1d751d1d-b433-4def-a093-d5819650e150-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP GET _api_v1_rel-4e88223c-91f1-4f89-856d-442587f8bb51-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-d386f868-22a8-482d-8998-2a30074db2c5-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-6ea265ac-ec20-444f-b56e-35b7ca006d06-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP GET _api_v1_exp-1a0d94aa-6389-4d39-8fde-4d9f0f8bd4a9-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-87e840f1-3acc-4b52-848b-865eb1eb7b0b-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-65d43d9c-5183-4b5d-b176-c46f09204b1f-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP GET _api_v1_rel-7fc448a4-ea3a-4dd8-a481-e4cf857e3777-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-d15664ee-a5b6-4a7c-885f-87d5fdeafa93-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-c03bb586-a173-4896-8010-1a17bfba98f5-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "cpma-1271-dev-20261212-r1/Invoice export HTTP GET _api_v1_exp-e3a3675c-7b69-40c4-95a1-135466904a32-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-6e5162a4-db24-4dd2-b1c9-aba2da8e7482-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-fac616e8-1f34-4ccf-9331-6f3932137fa3-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-13cfa542-2fa1-4eee-a9a2-9d7a679b89ca-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — підпис поля отримання",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-004 _ підпис поля-db23d5f3-dc4f-4f27-bd3a-af636ed0d494-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r1/Запит експорту-a84dbedc-1000-40ce-8a63-9f52cf969949-attachment.txt.md"
    },
    {
      "label": "UI receipt export",
      "file": "cpma-1271-dev-20261212-r1/UI receipt export-7d302e94-196b-498c-81f5-e83b5f9bf5c8-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — збережене майно після reload",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-004 _ збережене м-ff9378e2-e3d2-4365-9bbb-b6cb2ab29c81-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 - final state",
      "file": "cpma-1271-dev-20261212-r1/TC-INVNAME-EXP-UI-004 - final state-3ef48c9d-3e0c-46d8-886b-5a666c8396c0-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r1/Invoice export XLSX-5f63420e-32c6-4964-aff4-d9af90f7a085-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r1/Invoice export rows-76d2fe61-5412-4bcf-8ca8-dffe42cfe2bc-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-17e18666-483e-4f56-85d4-49401f7c5f6f-attachment.txt.md"
    },
    {
      "label": "Owned invoice export data",
      "file": "cpma-1271-dev-20261212-r1/Owned invoice export data-c4d73e1d-a33f-4e8d-a72b-c19e28a0a2ff-attachment.txt.md"
    },
    {
      "label": "Cleanup invoice export",
      "file": "cpma-1271-dev-20261212-r1/Cleanup invoice export-1922da19-fe17-4dd5-9f7c-7ca95d478b1e-attachment.txt.md"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "cpma-1271-dev-20261212-r1/Equipment comments cleanup-644f02de-0e79-4438-9e8e-3a0ca34a8bfc-attachment.txt.md"
    },
    {
      "label": "Owned invoice export data",
      "file": "cpma-1271-dev-20261212-r1/Owned invoice export data-290a5c43-0fa1-43ca-ad8f-042e433a7dfe-attachment.txt.md"
    },
    {
      "label": "Cleanup invoice export",
      "file": "cpma-1271-dev-20261212-r1/Cleanup invoice export-5b79cf7a-b64c-411b-b375-ec27fffc8e8d-attachment.txt.md"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "cpma-1271-dev-20261212-r1/Equipment comments cleanup-a3b68b92-73b1-4b80-aecf-39666ce55e76-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r1/Invoice export persisted readback-8166bcd5-6095-4f7e-9c47-6b08b434459c-attachment.txt.md"
    }
  ]
}
```

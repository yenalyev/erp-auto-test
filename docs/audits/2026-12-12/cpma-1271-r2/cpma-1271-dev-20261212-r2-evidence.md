# Фактичні результати та докази

```json
{
  "runId": "cpma-1271-dev-20261212-r2",
  "counts": {
    "PASS": 7,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-002",
      "status": "PASS",
      "durationMs": 6161,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "PASS",
      "durationMs": 6382,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "PASS",
      "durationMs": 7820,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-003",
      "status": "PASS",
      "durationMs": 8179,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "PASS",
      "durationMs": 8520,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "PASS",
      "durationMs": 9045,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "PASS",
      "durationMs": 9722,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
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
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=16206, type=RESOURCE, startDate=2026-12-12, endDate=2026-12-12, include_batches=false}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {start=2026-12-12, include_batches=false, end=2026-12-12}",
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
          "name": "GET GET /api/v1/relocations/export [default] → byte[] {receiverIds=16206, type=RESOURCE, startDate=2026-12-12, endDate=2026-12-12, include_batches=true}",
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
          "name": "GET GET /api/v1/export-analytics/export-relocation [default] → void {start=2026-12-12, include_batches=true, end=2026-12-12}",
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
    }
  ],
  "evidence": [
    {
      "label": "TC-INVNAME-EXP-UI-002 — Експорт даних",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-002 _ Експорт дан-a1441f8d-738a-4439-85ed-8c3bca6ed276-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP UI-5952f73a-60f9-4b76-9e97-80beb3fc5219-attachment.txt.md"
    },
    {
      "label": "Переміщення_2026-12-12_2026-12-12.xlsx",
      "file": "cpma-1271-dev-20261212-r2/Переміщення_2026-12-12_2026-12-12.x-bc532c1c-bdfc-4430-8bac-27bfcf3fcd09-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 — включити партії та техкарти",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-002 _ включити па-a90c8309-d6de-4d41-bfda-7471f506d019-attachment.png"
    },
    {
      "label": "Invoice export HTTP UI",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP UI-02f0524a-7005-4a2e-bac2-d54c01a183ec-attachment.txt.md"
    },
    {
      "label": "Переміщення_2026-12-12_2026-12-12.xlsx",
      "file": "cpma-1271-dev-20261212-r2/Переміщення_2026-12-12_2026-12-12.x-a3b99d7a-0145-4fa1-9888-16bd653d888d-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - final state",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-002 - final state-8e2c43cd-c50c-42bc-8786-c6cc6f30fdd5-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-7f81fe44-ce5b-4072-87aa-e11af86e2981-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-86471e52-623f-40df-8a90-76c76f18a77f-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-3390229f-a44d-427b-9e03-73f686230a53-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-67441dce-b4a3-4ce1-bada-b9de4ef99670-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-8841502f-4a3e-4688-9f16-70c702e1479d-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — експорт отримань",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-001 _ експорт отр-51b53316-122b-4d23-9183-c399289d9eed-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r2/Запит експорту-7d3faacf-2f46-478c-bfc7-aa1d20f6d165-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 — меню По партійно",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-001 _ меню По пар-a27ff971-e7fa-4114-a2b0-7a0554275f01-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r2/Запит експорту-7c769190-c05a-4a73-bf2e-9117a1deaa3f-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - final state",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-001 - final state-135aed51-959a-40f0-9fa0-957bbce0c015-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-a507dc99-9b74-4e4a-9fc6-4d5c5fde77b2-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-8a4260ae-ce86-4933-ac79-aebc5d4b1111-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-c9e01ef3-abbf-4687-8abd-06dfef3e7bcb-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-ac209ca3-e5a8-4278-9e9e-b6e360d9697b-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-392010a8-21b0-49cd-8954-7a06d4712f23-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP GET _api_v1_rel-b2d2d986-8922-475f-83ee-81904a299b72-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-c3a43eb4-fe7b-4119-a5d6-6e47426304b2-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-cfaa7ec9-d94e-4c3b-af07-3173db1e43a3-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP GET _api_v1_exp-0b29bb3a-9844-487f-894d-8a176359ce7b-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-b2a77f80-aa46-4f4f-9bdf-2a5d0f3944de-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-11c64765-8d3b-46f1-be06-6a0d3fd29fac-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/relocations/export [default] → byte[]",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP GET _api_v1_rel-ee40e0b6-ad3c-49d4-bca1-9045c705a9e5-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-8f4f3c45-7b74-47d2-9461-210ccaeb4c79-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-8a773994-5b13-45f9-9fb7-9642b8412229-attachment.txt.md"
    },
    {
      "label": "Invoice export HTTP GET /api/v1/export-analytics/export-relocation [default] → void",
      "file": "cpma-1271-dev-20261212-r2/Invoice export HTTP GET _api_v1_exp-7d543ecc-34db-4803-90de-a8771e9d3203-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-d70948af-8ede-4e12-8431-21120c392fe4-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-8e711e6d-7e83-40f8-8030-d55915ee2bc8-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-e7659895-3411-4d52-bce1-7423ea030fbd-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-6c780d23-3d40-4ffa-b3e0-7b4d3ccde59c-attachment.txt.md"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-0d87f2e3-93ee-4730-bbdb-482d9babf051-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-2fba17a4-138c-4d37-99b5-144a51d8dba5-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-4f40f1e3-ec26-4d34-86c7-b3342ad08e99-attachment.txt.md"
    },
    {
      "label": "Owned invoice export data",
      "file": "cpma-1271-dev-20261212-r2/Owned invoice export data-144154b0-e523-4cc9-996a-2745bea1944d-attachment.txt.md"
    },
    {
      "label": "Cleanup invoice export",
      "file": "cpma-1271-dev-20261212-r2/Cleanup invoice export-f40fa7fe-332d-4bcd-ba7c-1f8f11beb5ea-attachment.txt.md"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "cpma-1271-dev-20261212-r2/Equipment comments cleanup-37f1e9f9-0fab-483d-a77d-eb6f617db137-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 — експорт майна",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-003 _ експорт май-eaf37089-aa4c-4583-b943-c101b2d3f0eb-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r2/Запит експорту-d2e14513-1264-47af-b119-f3e90c6661d6-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 - final state",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-003 - final state-308e9dd4-3c7b-40b6-b135-8e92a41dee70-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-537355a0-13f0-4e9f-9f58-30b9ee53e8b1-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-4837251c-30db-488f-a137-a761812b588d-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-70f222c6-15a6-4730-8494-d4c4773e38fb-attachment.txt.md"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — підпис поля отримання",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-004 _ підпис поля-08ce64db-9a6e-47c2-85c1-b2fe24f5721c-attachment.png"
    },
    {
      "label": "Запит експорту",
      "file": "cpma-1271-dev-20261212-r2/Запит експорту-62974118-c6dd-49d8-8b6d-8885b57d17b0-attachment.txt.md"
    },
    {
      "label": "UI receipt export",
      "file": "cpma-1271-dev-20261212-r2/UI receipt export-f877062e-6d1f-4dbf-8a40-d33928c47ac6-attachment.xlsx"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 — збережене майно після reload",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-004 _ збережене м-ea4121be-2adc-410b-b2d4-d2c5a0697027-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 - final state",
      "file": "cpma-1271-dev-20261212-r2/TC-INVNAME-EXP-UI-004 - final state-c66fb46f-51bd-414c-9b1b-8f7b2643107b-attachment.png"
    },
    {
      "label": "Invoice export XLSX",
      "file": "cpma-1271-dev-20261212-r2/Invoice export XLSX-0e95de65-1526-4512-bc66-d356a7a217f2-attachment.xlsx"
    },
    {
      "label": "Invoice export rows",
      "file": "cpma-1271-dev-20261212-r2/Invoice export rows-d78d1965-1de2-4f15-bbe1-a6d0cc838785-attachment.txt.md"
    },
    {
      "label": "Invoice export persisted readback",
      "file": "cpma-1271-dev-20261212-r2/Invoice export persisted readback-f716d78f-aa0f-49b7-88f1-7a6d08f3ae8e-attachment.txt.md"
    },
    {
      "label": "Owned invoice export data",
      "file": "cpma-1271-dev-20261212-r2/Owned invoice export data-823b3244-64f4-4207-874a-df0c57d5c7f8-attachment.txt.md"
    },
    {
      "label": "Cleanup invoice export",
      "file": "cpma-1271-dev-20261212-r2/Cleanup invoice export-b00f5033-11b1-4930-bbc3-6220f6db544c-attachment.txt.md"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "cpma-1271-dev-20261212-r2/Equipment comments cleanup-4c75f8df-a9fa-4e9b-a2d7-293fe24b5790-attachment.txt.md"
    }
  ]
}
```

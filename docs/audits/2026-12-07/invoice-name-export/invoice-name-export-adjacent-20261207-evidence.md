# Фактичні результати та докази

```json
{
  "runId": "invoice-name-export-adjacent-20261207",
  "counts": {
    "PASS": 4,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-REL-COL-API-001",
      "status": "PASS",
      "durationMs": 8216,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-002",
      "status": "PASS",
      "durationMs": 29841,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-005",
      "status": "PASS",
      "durationMs": 3442,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-006",
      "status": "PASS",
      "durationMs": 991,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
    {
      "name": "[TC-REL-COL-API-002] kindBelongsToRecipientRow",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "API: створити ізольовану батьківську локацію «rel-columns-root-»",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: створити ізольований ресурс «rel-columns-A-»",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: створити ізольований ресурс «rel-columns-A-» у категорії 1",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: створити ізольований ресурс «rel-columns-A-» (unitId=1, categoryId=1)",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: створити ізольований ресурс «rel-columns-B-»",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: створити ізольований ресурс «rel-columns-B-» у категорії 1",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: створити ізольований ресурс «rel-columns-B-» (unitId=1, categoryId=1)",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: створити дочірню production-локацію parentId=15393, prefix=rel-columns-sender-",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API Request: PUT /api/v1/storages/{storageId}/batch-selection-resources/{resourceId} [UPDATE_RESOURCE_BATCH_SELECTION] → Void as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: PUT /api/v1/storages/{storageId}/batch-selection-resources/{resourceId} [UPDATE_RESOURCE_BATCH_SELECTION] → Void as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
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
          "name": "API Request: POST /api/v1/relocations/send?generateInvoice=false [CREATE_RELOCATIONS] → RelocationResponse as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API: resolve relocation 32343 → FINISHED",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /relocations/{id}/resolve as ADMIN",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: PUT /api/v1/relocations/{id}/resolve?storageId={storageId} [default] → RelocationResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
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
          "name": "API Request: POST /api/v1/relocations/send?generateInvoice=false [CREATE_RELOCATIONS] → RelocationResponse as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API: resolve relocation 32344 → FINISHED",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /relocations/{id}/resolve as ADMIN",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: PUT /api/v1/relocations/{id}/resolve?storageId={storageId} [default] → RelocationResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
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
          "name": "API Request: POST /api/v1/relocations/send?generateInvoice=false [CREATE_RELOCATIONS] → RelocationResponse as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API: resolve relocation 32345 → FINISHED",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /relocations/{id}/resolve as ADMIN",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: PUT /api/v1/relocations/{id}/resolve?storageId={storageId} [default] → RelocationResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Відкрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: створити запит на інвентаризацію складу 15394 з причиною",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: POST /api/v1/storages/inventory [REQUEST_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                },
                {
                  "name": "API: погодити запит на інвентаризацію складу 15394",
                  "status": "passed",
                  "message": "",
                  "steps": [
                    {
                      "name": "API Request: PUT /api/v1/storages/inventory [OPEN_INVENTORY_SESSION] → InventoryProcessResponse as ADMIN",
                      "status": "passed",
                      "message": "",
                      "steps": []
                    }
                  ]
                }
              ]
            }
          ]
        },
        {
          "name": "API: Список залишків на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 15394 з фільтрами",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory?size=500 [default] → List<StorageItemResponse> as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API: Провести інвентаризацію на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /api/v1/storages/{id}/inventory [UPDATE_INVENTORY] → StorageResponse as ADMIN",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: Закрити сесію інвентаризації на складі 15394",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 15394",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: GET /api/v1/storages/{id}/inventory/state [default] → InventoryStateResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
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
          "name": "API Request: POST /api/v1/relocations/send?generateInvoice=false [CREATE_RELOCATIONS] → RelocationResponse as ADMIN",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API: resolve relocation 32346 → FINISHED",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: PUT /relocations/{id}/resolve as ADMIN",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API Request: PUT /api/v1/relocations/{id}/resolve?storageId={storageId} [default] → RelocationResponse as ADMIN",
                  "status": "passed",
                  "message": "",
                  "steps": []
                }
              ]
            }
          ]
        },
        {
          "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    },
    {
      "name": "[TC-REL-COL-API-006] dateRangeIncludesTodayAndExcludesTomorrow",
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
          "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    },
    {
      "name": "[TC-REL-COL-API-001] exactHeadersAndColumnOrder",
      "status": "passed",
      "message": "",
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
      "name": "[TC-REL-COL-API-005] excelMatchesBothJournalTabsWithoutDuplicatingBatchRows",
      "status": "passed",
      "message": "",
      "steps": [
        {
          "name": "API: GET журнал переміщень (сторінка 0, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 1, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 0, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 0, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 0, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 1, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API: GET журнал переміщень (сторінка 2, size=2)",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
              "status": "passed",
              "message": "",
              "steps": []
            }
          ]
        },
        {
          "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        },
        {
          "name": "API Request: GET /api/v1/export-analytics/export-relocation [default] → void as ADMIN with query params",
          "status": "passed",
          "message": "",
          "steps": []
        }
      ]
    }
  ],
  "evidence": [
    {
      "label": "Переміщення 2026-12-07 — 2026-12-07",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-07 _ 2026-12-07-d52379ae-bd3a-4ac0-b947-46f69f8d8287-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-07 — 2026-12-07",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-07 _ 2026-12-07-ff52df7b-c3f9-42c8-8cee-375e95ad70e2-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-08 — 2026-12-08",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-08 _ 2026-12-08-8e9ca906-89f9-4e30-a5fc-33f2c3ea75eb-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-07 — 2026-12-07",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-07 _ 2026-12-07-ffc67a13-1e00-420b-aa6d-4f967bffe6b6-attachment.xlsx"
    },
    {
      "label": "Retained completed relocation history",
      "file": "invoice-name-export-adjacent-20261207/Retained completed relocation history-fb336e12-70c0-4c05-bfa8-e0c9eadcfcce-attachment.txt"
    },
    {
      "label": "Journal IDs: sent and received",
      "file": "invoice-name-export-adjacent-20261207/Journal IDs_ sent and received-a9e0fae5-6380-41af-8898-882bf9519465-attachment.txt"
    },
    {
      "label": "Переміщення 2026-12-07 — 2026-12-07",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-07 _ 2026-12-07-d0048a02-5e20-4aba-af65-2b3b7fc9277c-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-07 — 2026-12-07",
      "file": "invoice-name-export-adjacent-20261207/Переміщення 2026-12-07 _ 2026-12-07-0e41d1f4-fcff-4bb2-bcf2-00798d035dc9-attachment.xlsx"
    }
  ]
}
```

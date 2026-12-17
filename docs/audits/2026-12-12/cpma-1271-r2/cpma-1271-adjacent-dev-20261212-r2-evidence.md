# Фактичні результати та докази

```json
{
  "runId": "cpma-1271-adjacent-dev-20261212-r2",
  "counts": {
    "PASS": 4,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-REL-COL-API-001",
      "status": "PASS",
      "durationMs": 6972,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-002",
      "status": "PASS",
      "durationMs": 31681,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-005",
      "status": "PASS",
      "durationMs": 3845,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-006",
      "status": "PASS",
      "durationMs": 1003,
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
          "name": "API: створити дочірню production-локацію parentId=16213, prefix=rel-columns-sender-",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: resolve relocation 32758 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: resolve relocation 32759 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: resolve relocation 32760 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16214",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16214",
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
                  "name": "API: створити запит на інвентаризацію складу 16214 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16214",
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
          "name": "API: Список залишків на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16214 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16214",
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
          "name": "API: Закрити сесію інвентаризації на складі 16214",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16214",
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
          "name": "API: resolve relocation 32761 → FINISHED",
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
    }
  ],
  "evidence": [
    {
      "label": "Retained completed relocation history",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Retained completed relocation histo-6450e6be-ea1f-43ec-b996-2be6d2729365-attachment.txt.md"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-12 _ 2026-12-12-5f9a7b4c-d82b-469d-ad74-b789d47a4e01-attachment.xlsx"
    },
    {
      "label": "Journal IDs: sent and received",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Journal IDs_ sent and received-c1a79f66-de55-4791-b182-1814704b3b75-attachment.txt.md"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-12 _ 2026-12-12-5c4e4dec-1047-47c4-b29a-966f0b655aee-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-12 _ 2026-12-12-c326b4b2-1a72-47d2-a72b-32f976ded990-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-12 _ 2026-12-12-68a8ea2f-9d83-403f-9394-0e7074acff8b-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-13 — 2026-12-13",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-13 _ 2026-12-13-b20dad2c-6ae0-44a1-856a-f6f7253de538-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r2/Переміщення 2026-12-12 _ 2026-12-12-76278888-e4a8-40a8-ab8c-7f51b621fec5-attachment.xlsx"
    }
  ]
}
```

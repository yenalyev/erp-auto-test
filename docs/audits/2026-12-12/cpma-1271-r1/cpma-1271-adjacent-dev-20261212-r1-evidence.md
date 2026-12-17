# Фактичні результати та докази

```json
{
  "runId": "cpma-1271-adjacent-dev-20261212-r1",
  "counts": {
    "PASS": 4,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "results": [
    {
      "testCaseId": "TC-REL-COL-API-001",
      "status": "PASS",
      "durationMs": 7463,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-002",
      "status": "PASS",
      "durationMs": 29486,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-005",
      "status": "PASS",
      "durationMs": 3411,
      "errorMessage": ""
    },
    {
      "testCaseId": "TC-REL-COL-API-006",
      "status": "PASS",
      "durationMs": 838,
      "errorMessage": ""
    }
  ],
  "configurationFailures": [],
  "allure": [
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
          "name": "API: створити дочірню production-локацію parentId=16148, prefix=rel-columns-sender-",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: resolve relocation 32733 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: resolve relocation 32734 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: resolve relocation 32735 → FINISHED",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: Відкрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: змінити стан процесу інвентаризації open=true на складі 16149",
              "status": "passed",
              "message": "",
              "steps": [
                {
                  "name": "API: отримати поточний стан інвентаризації складу 16149",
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
                  "name": "API: створити запит на інвентаризацію складу 16149 з причиною",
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
                  "name": "API: погодити запит на інвентаризацію складу 16149",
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
          "name": "API: Список залишків на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: Список залишків на складі 16149 з фільтрами",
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
          "name": "API: Провести інвентаризацію на складі 16149",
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
          "name": "API: Закрити сесію інвентаризації на складі 16149",
          "status": "passed",
          "message": "",
          "steps": [
            {
              "name": "API: отримати поточний стан інвентаризації складу 16149",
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
          "name": "API: resolve relocation 32736 → FINISHED",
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
    }
  ],
  "evidence": [
    {
      "label": "Journal IDs: sent and received",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Journal IDs_ sent and received-a8c26d7c-d055-4c6e-a00b-013857301a6c-attachment.txt.md"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-12 _ 2026-12-12-b01a0f59-5081-4540-9c65-db310940beaa-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-12 _ 2026-12-12-2b8b15a1-3562-40d0-a9d9-ba317708086f-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-12 _ 2026-12-12-a880a80a-6c64-4c32-8227-3a17be22ef55-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-12 _ 2026-12-12-e4a9acfa-d39b-49da-a0a4-2bba4951e16f-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-13 — 2026-12-13",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-13 _ 2026-12-13-417085fe-9386-4138-a85f-87f5520eda47-attachment.xlsx"
    },
    {
      "label": "Переміщення 2026-12-12 — 2026-12-12",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Переміщення 2026-12-12 _ 2026-12-12-2a6417a3-742e-4f43-8ae0-4f86f94c1901-attachment.xlsx"
    },
    {
      "label": "Retained completed relocation history",
      "file": "cpma-1271-adjacent-dev-20261212-r1/Retained completed relocation histo-7be6d314-c379-45ca-b3e3-feb39102c380-attachment.txt.md"
    }
  ]
}
```

# Execution evidence

```json
{
  "label": "r3",
  "source": "target\\equipment-service-requests-r3",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "1",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-013",
      "status": "PASS",
      "durationMs": 8818,
      "executedAt": "2026-12-16T15:19:53",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-013] concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Compatible concurrent intervals",
          "content": "[Attempt[start=395372190610200, end=395372496582900, status=200, body=[{\"id\":22,\"equipment\":{\"id\":3921,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2269\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.230571846Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]], Attempt[start=395372190592500, end=395372496557700, status=200, body=[{\"id\":23,\"equipment\":{\"id\":3922,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2270\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.231361887Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]]]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":22,\"equipment\":{\"id\":3921,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2269\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.230571846Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":23,\"equipment\":{\"id\":3922,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2270\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.231361887Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "FAIL",
      "durationMs": 5692,
      "executedAt": "2026-12-16T15:20:17",
      "errorMessage": "Помилка тесту: query search у assets підтримує інвентарний/серійний номер; прибрано зайвий пошук за назвою в сценарії location filter. Повтор — r5.\n\r\nExpecting actual:\r\n  []\r\nto contain exactly (and in same order):\r\n  [3924L]\r\nbut could not find the following elements:\r\n  [3924L]\r\n",
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":17696,\"name\":\"eqqty-b5c01e99-service-A-loc_1797427211307_T1\"},\"categories\":[\"eqqty-b5c01e99\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":17694,\"name\":\"eqqty-b5c01e99-control-loc_1797427210124_T1\"},\"count\":1},{\"storage\":{\"id\":17693,\"name\":\"eqqty-b5c01e99-target-loc_1797427209760_T1\"},\"count\":1}]}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[23, 22], services=[17690, 17691], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-06029c10, locations=[17686, 17687, 17688, 17689], deleted equipment=[3921, 3922, 3923], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17696, 17697], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b5c01e99, locations=[17692, 17693, 17694, 17695], deleted equipment=[3924, 3926, 3925], errors=0"
    }
  ]
}
```

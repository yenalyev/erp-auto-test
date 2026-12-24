# Execution evidence

```json
{
  "label": "service-category-adjacent-nav-20261218-r1",
  "source": "target\\service-category-adjacent-nav-20261218-r1",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "2",
    "failed": "0",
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
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 9426,
      "executedAt": "2026-12-18T13:51:48",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":20061,\"name\":\"eqqty-f698da54-service-A-loc_1797594698401_T1\"},\"categories\":[\"eqqty-f698da54\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":20059,\"name\":\"eqqty-f698da54-control-loc_1797594697203_T1\"},\"count\":1},{\"storage\":{\"id\":20058,\"name\":\"eqqty-f698da54-target-loc_1797594696755_T1\"},\"count\":1}]}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4657,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2941\",\"serialNumber\":null,\"name\":\"eqqty-f698da54-dashboard-a\",\"category\":{\"id\":931,\"name\":\"eqqty-f698da54\"},\"serviceCategory\":null,\"storage\":{\"id\":20058,\"name\":\"eqqty-f698da54-target-loc_1797594696755_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4658,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2942\",\"serialNumber\":null,\"name\":\"eqqty-f698da54-dashboard-b\",\"category\":{\"id\":931,\"name\":\"eqqty-f698da54\"},\"serviceCategory\":null,\"storage\":{\"id\":20059,\"name\":\"eqqty-f698da54-control-loc_1797594697203_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "PASS",
      "durationMs": 35169,
      "executedAt": "2026-12-18T13:52:42",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 — own equipment in filtered service workspace list",
          "path": "screenshots/service-category-adjacent-nav-20261218-r1/cd424683-66af-416e-adbb-231577136d40-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 — own service category ready to save",
          "path": "screenshots/service-category-adjacent-nav-20261218-r1/af5a9d42-eb8f-4881-bfdd-a2da4deb8004-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 — service classification saved",
          "path": "screenshots/service-category-adjacent-nav-20261218-r1/ad5ef1ad-d25b-440a-aead-2ba3a2af5013-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 - final state",
          "path": "screenshots/service-category-adjacent-nav-20261218-r1/2d4eb555-190b-42e2-8369-33768d289ed9-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Service category assignment",
          "content": "{\"updated\":2,\"skipped\":[]}"
        },
        {
          "name": "Service marking and category readback",
          "content": "{\"control\":{\"4663\":{\"id\":4663,\"name\":\"eqqty-364f5772-category-control\",\"modelId\":2732,\"modelName\":\"eqqty-364f5772-category-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2947\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20064,\"name\":\"eqqty-364f5772-target-loc_1797594725169_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]}},\"categories\":{\"categories\":[{\"id\":109,\"name\":\"eqqty-364f5772-own-classification\",\"equipmentCount\":3,\"createdAt\":\"2026-12-18T11:52:36.293006Z\"}],\"withoutCategory\":0},\"after\":{\"4660\":{\"id\":4660,\"name\":\"eqqty-364f5772-mark-request\",\"modelId\":2729,\"modelName\":\"eqqty-364f5772-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2944\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20064,\"name\":\"eqqty-364f5772-target-loc_1797594725169_T1\"},\"route\":null,\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"serviceCategory\":{\"id\":109,\"name\":\"eqqty-364f5772-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]},\"4661\":{\"id\":4661,\"name\":\"eqqty-364f5772-mark-direct\",\"modelId\":2730,\"modelName\":\"eqqty-364f5772-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2945\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":933,\"name\":\"eqqty-364f5772-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20065,\"name\":\"eqqty-364f5772-control-loc_1797594725565_T1\"},\"route\":null,\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"serviceCategory\":{\"id\":109,\"name\":\"eqqty-364f5772-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]},\"4662\":{\"id\":4662,\"name\":\"eqqty-364f5772-own-category\",\"modelId\":2731,\"modelName\":\"eqqty-364f5772-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2946\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"route\":null,\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"serviceCategory\":{\"id\":109,\"name\":\"eqqty-364f5772-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]}},\"before\":{\"4660\":{\"id\":4660,\"name\":\"eqqty-364f5772-mark-request\",\"modelId\":2729,\"modelName\":\"eqqty-364f5772-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2944\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20064,\"name\":\"eqqty-364f5772-target-loc_1797594725169_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]},\"4661\":{\"id\":4661,\"name\":\"eqqty-364f5772-mark-direct\",\"modelId\":2730,\"modelName\":\"eqqty-364f5772-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2945\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":933,\"name\":\"eqqty-364f5772-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20065,\"name\":\"eqqty-364f5772-control-loc_1797594725565_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]},\"4662\":{\"id\":4662,\"name\":\"eqqty-364f5772-own-category\",\"modelId\":2731,\"modelName\":\"eqqty-364f5772-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2946\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"route\":null,\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]}},\"request\":{\"id\":136,\"equipment\":{\"id\":4660,\"name\":\"eqqty-364f5772-mark-request\",\"inventoryNumber\":\"EQ-2026-2944\",\"kind\":\"UNIT\",\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"}},\"storage\":{\"id\":20064,\"name\":\"eqqty-364f5772-target-loc_1797594725169_T1\"},\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-364f5772\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T11:52:14.247307Z\",\"decidedBy\":\"autotest-permission-a6150705db59\",\"decidedAt\":\"2026-12-18T11:52:30.753080Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4662,\"name\":\"eqqty-364f5772-own-category\",\"modelId\":2731,\"modelName\":\"eqqty-364f5772-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2946\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"route\":null,\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-364f5772 description\",\"assignments\":[]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":136,\"equipment\":{\"id\":4660,\"name\":\"eqqty-364f5772-mark-request\",\"inventoryNumber\":\"EQ-2026-2944\",\"kind\":\"UNIT\",\"category\":{\"id\":932,\"name\":\"eqqty-364f5772\"}},\"storage\":{\"id\":20064,\"name\":\"eqqty-364f5772-target-loc_1797594725169_T1\"},\"service\":{\"id\":20067,\"name\":\"eqqty-364f5772-service-A-loc_1797594726846_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-364f5772\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T11:52:14.247307424Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"5e724383-16ae-4ca1-a9ec-55a04dc6c6e4\",\"locationId\":20067,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"5e724383-16ae-4ca1-a9ec-55a04dc6c6e4\",\"locationId\":20064,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"5e724383-16ae-4ca1-a9ec-55a04dc6c6e4\",\"locationId\":20065,\"expectedGranted\":false}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=20067, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[136], services=[20067, 20068], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-364f5772, locations=[20063, 20064, 20065, 20066], deleted equipment=[4663, 4660, 4661], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[20061, 20062], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f698da54, locations=[20057, 20058, 20059, 20060], deleted equipment=[4657, 4659, 4658], retained retired history=[], errors=0"
    }
  ]
}
```

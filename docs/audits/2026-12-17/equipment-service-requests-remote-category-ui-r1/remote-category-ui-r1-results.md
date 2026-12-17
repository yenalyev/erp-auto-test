# Execution evidence

```json
{
  "label": "remote-category-ui-r1",
  "source": "target\\equipment-service-requests-remote-category-ui-r1",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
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
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 41996,
      "executedAt": "2026-12-17T12:16:21",
      "errorMessage": "ПРОДУКТОВИЙ UI-БЛОКЕР: довідник служби показує 2 одиниці без категорії, але реальний перехід /equipment?serviceCategory=none надсилає storageIds=A разом із serviceId=A і показує лише фізично власну одиницю. Віддалене marked майно видно в assets, у його картці немає Редагувати. Права equipment.update A=true, physical target/control=false перевірені; категорія успішно створена через UI. Bulk select/category/save для remote недосяжні; жодного API assign, GET serviceCategory=null, фізичні й контрольні дані незмінні.\n[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/remote-category-ui-r1/1d2bc494-aaf3-4f03-a5e5-31d265dc291c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/remote-category-ui-r1/43056f00-0954-4f55-b60a-2ac1b61edffd-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/remote-category-ui-r1/dc308618-9b90-4976-9768-2c2d49ef71cf-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — actual uncategorized equipment link destination",
          "path": "screenshots/remote-category-ui-r1/813f3121-3224-433c-8609-39fdea8efcc7-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-category-ui-r1/1435afe5-b2a0-474e-a392-2e80a2333dae-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Remote service category UI evidence",
          "content": "{\"serviceId\":18120,\"categoryId\":3,\"categoryList\":{\"categories\":[{\"id\":3,\"name\":\"eqqty-d41dc6e5-remote-ui-classification\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T10:16:09.824250Z\"}],\"withoutCategory\":2},\"before\":{\"4098\":{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]},\"4099\":{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}},\"ui\":{\"remoteVisible\":false,\"ownVisible\":true,\"linkedListUrl\":\"https://dev.cukerochka.sbs/equipment?serviceCategory=none\",\"remoteDetailEditVisible\":false},\"remoteId\":4098,\"ownId\":4099,\"physicalLocationId\":18117,\"uiRequests\":[{\"url\":\"https://dev.cukerochka.sbs/server/api/v1/equipment/grouped?page=0&size=100&name=&states=IN_STOCK&states=ISSUED&states=ASSIGNED&states=IN_REPAIR&states=IN_MODIFICATION&storageIds=18120&nonSeries=false&serviceId=18120&serviceCategoryNotSet=true&sort=name%2CASC%2Cignorecase\",\"body\":\"\",\"method\":\"GET\"}],\"afterBeforeAssignment\":{\"4098\":{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]},\"4099\":{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18120}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"effective\":{\"equipment.read\":true,\"location.read\":true},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18117}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18117}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18118}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=18120, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18120, 18121], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d41dc6e5, locations=[18116, 18117, 18118, 18119], deleted equipment=[4098, 4100], retained retired history=[], errors=0"
    }
  ]
}
```

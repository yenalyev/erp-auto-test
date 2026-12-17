# Execution evidence

```json
{
  "label": "completion-r4",
  "source": "target\\equipment-service-requests-completion-r4",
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
      "testCaseId": "TC-EQU-SREQ-API-019",
      "status": "FAIL",
      "durationMs": 21186,
      "executedAt": "2026-12-16T16:08:25",
      "errorMessage": "HTTP 409 під час arrange receipt за GET version; cleanup повторним свіжим GET успішно завершив отримання і retired/archived власні дані. Fixture доповнено одним контрольованим reopen/GET replay на 409; незмінний snapshot не повторюється. Повтор completion-r5. Причину фонового інкременту version не встановлено.\n[{\"errors\":[{\"field\":null,\"messages\":[\"Переміщення змінили, поки ви його редагували. Поверніться до списку та відкрийте його заново\"]}]}] \r\nexpected: 200\r\n but was: 409",
      "name": "[TC-EQU-SREQ-API-019] transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Sent ownership transfer",
          "content": "{\"id\":33580,\"supplierInvoiceId\":null,\"version\":0,\"type\":\"EQUIPMENT\",\"state\":\"CREATED\",\"description\":\"eqqty-3ff2ad4b ownership transfer\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":632,\"name\":\"eqqty-3ff2ad4b\"},\"currentAssignee\":null,\"id\":4036,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2379\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2169,\"modelName\":\"eqqty-3ff2ad4b-owner-moved\",\"name\":\"eqqty-3ff2ad4b-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17906,\"name\":\"eqqty-3ff2ad4b-service-A-loc_1797430083371_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"IN_TRANSIT\",\"status\":\"IN_TRANSIT\",\"storage\":{\"id\":17903,\"name\":\"eqqty-3ff2ad4b-target-loc_1797430081787_T1\"}}],\"sender\":{\"id\":17903,\"name\":\"eqqty-3ff2ad4b-target-loc_1797430081787_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17902},\"recipient\":{\"id\":17907,\"name\":\"eqqty-3ff2ad4b-service-B-loc_1797430083739_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17903},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:08:23.918876693Z\",\"updatedAt\":\"2026-12-16T14:08:23.918876693Z\"}"
        },
        {
          "name": "Previous transfer cleanup readback",
          "content": "{\"manifest\":{\"source\":\"completion-r2 actual Equipment quantity cleanup / Service request cleanup attachments\",\"marker\":\"eqqty-abc49b56\",\"equipmentIds\":[4019],\"deletedEquipmentIds\":[4020],\"locationIds\":[17866,17867,17868,17869,17870,17871],\"reason\":\"Historical unit already retired; models and locations archived. Re-read after correcting hierarchical receipt filtering in cleanup.\"},\"units\":[{\"id\":4019,\"name\":\"eqqty-abc49b56-owner-moved\",\"modelId\":2159,\"modelName\":\"eqqty-abc49b56-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2362\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":625,\"name\":\"eqqty-abc49b56\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\"},\"route\":null,\"service\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-abc49b56 description\",\"assignments\":[]}],\"locations\":[{\"id\":17866,\"name\":\"eqqty-abc49b56-root-loc_1797429626346_T1\",\"alias\":null,\"items\":[],\"parent\":null,\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17866,\"name\":\"eqqty-abc49b56-root-loc_1797429626346_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:10.976203Z\",\"updatedBy\":\"vector\"},{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":17866,\"name\":\"eqqty-abc49b56-root-loc_1797429626346_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:10.369156Z\",\"updatedBy\":\"vector\"},{\"id\":17868,\"name\":\"eqqty-abc49b56-control-loc_1797429637650_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":17866,\"name\":\"eqqty-abc49b56-root-loc_1797429626346_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17868,\"name\":\"eqqty-abc49b56-control-loc_1797429637650_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:09.671785Z\",\"updatedBy\":\"vector\"},{\"id\":17869,\"name\":\"eqqty-abc49b56-supplier-loc_1797429637989_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":17866,\"name\":\"eqqty-abc49b56-root-loc_1797429626346_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17869,\"name\":\"eqqty-abc49b56-supplier-loc_1797429637989_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"EXTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:09.054270Z\",\"updatedBy\":\"vector\"},{\"id\":17870,\"name\":\"eqqty-abc49b56-service-A-loc_1797429638657_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17870,\"name\":\"eqqty-abc49b56-service-A-loc_1797429638657_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:02.655415Z\",\"updatedBy\":\"vector\"},{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\",\"alias\":null,\"items\":[],\"parent\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\",\"milUnitType\":null,\"korpus\":null,\"bryhada\":null,\"polk\":null,\"batalion\":null,\"rota\":null,\"vzvod\":null,\"hrupa\":null},\"relation\":\"INTERNAL\",\"active\":false,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"provider\":null,\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-16T14:01:02.150551Z\",\"updatedBy\":\"vector\"}],\"models\":[{\"id\":2160,\"name\":\"eqqty-abc49b56-owner-control\",\"createdAt\":\"2026-12-16T14:00:41.629689Z\",\"createdBy\":\"vector\",\"status\":\"ARCHIVED\",\"kind\":\"UNIT\",\"equipmentCount\":0,\"categories\":[]},{\"id\":2159,\"name\":\"eqqty-abc49b56-owner-moved\",\"createdAt\":\"2026-12-16T14:00:39.684161Z\",\"createdBy\":\"vector\",\"status\":\"ARCHIVED\",\"kind\":\"UNIT\",\"equipmentCount\":0,\"categories\":[{\"id\":625,\"name\":\"eqqty-abc49b56\"}]}],\"verified\":true}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17906, 17907], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3ff2ad4b, locations=[17902, 17903, 17904, 17905], deleted equipment=[4037], retained retired history=[4036], errors=0"
    }
  ]
}
```

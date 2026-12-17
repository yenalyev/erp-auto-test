# Execution evidence

```json
{
  "label": "completion-r6",
  "source": "target\\equipment-service-requests-completion-r6",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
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
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-019",
      "status": "PASS",
      "durationMs": 24518,
      "executedAt": "2026-12-16T16:18:04",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-019] transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Same-location ownership snapshots",
          "content": "{\"before\":{\"id\":4040,\"name\":\"eqqty-42783189-owner-moved\",\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-42783189 description\",\"assignments\":[]},\"afterOwnerChange\":{\"id\":4040,\"name\":\"eqqty-42783189-owner-moved\",\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"service\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-42783189 description\",\"assignments\":[]},\"AAssets\":{\"content\":[{\"id\":4041,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2384\",\"serialNumber\":null,\"name\":\"eqqty-42783189-owner-control\",\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"BAssets\":{\"content\":[{\"id\":4040,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"name\":\"eqqty-42783189-owner-moved\",\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}}"
        },
        {
          "name": "Sent ownership transfer",
          "content": "{\"id\":33586,\"supplierInvoiceId\":null,\"version\":0,\"type\":\"EQUIPMENT\",\"state\":\"CREATED\",\"description\":\"eqqty-42783189 ownership transfer\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"currentAssignee\":null,\"id\":4040,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2383\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"name\":\"eqqty-42783189-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"IN_TRANSIT\",\"status\":\"IN_TRANSIT\",\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"}}],\"sender\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17914},\"recipient\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17915},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:17:59.740660749Z\",\"updatedAt\":\"2026-12-16T14:17:59.740660749Z\"}"
        },
        {
          "name": "Transfer receipt attempt",
          "content": "attempt=0, version=0, status=409, response={\"errors\":[{\"field\":null,\"messages\":[\"Переміщення змінили, поки ви його редагували. Поверніться до списку та відкрийте його заново\"]}]}"
        },
        {
          "name": "Transfer receipt attempt",
          "content": "attempt=1, version=1, status=200, response={\"id\":33586,\"supplierInvoiceId\":null,\"version\":2,\"type\":\"EQUIPMENT\",\"state\":\"FINISHED\",\"description\":\"eqqty-42783189 ownership transfer eqqty-42783189\",\"invoiceNumber\":\"179151\",\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"currentAssignee\":null,\"id\":4040,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2383\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"name\":\"eqqty-42783189-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"ISSUED\",\"status\":\"AVAILABLE\",\"storage\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"}}],\"sender\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17914},\"recipient\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17915},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":\"2026-12-16T14:18:01.413027934Z\",\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":\"Autotest\",\"sendingPersonRank\":\"Сержант\",\"receivingPersonName\":\"Autotest receiver\",\"receivingPersonRank\":\"Лейтенант\",\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:17:59.740661Z\",\"updatedAt\":\"2026-12-16T14:18:01.420992697Z\"}"
        },
        {
          "name": "Received transfer",
          "content": "{\"id\":33586,\"supplierInvoiceId\":null,\"version\":2,\"type\":\"EQUIPMENT\",\"state\":\"FINISHED\",\"description\":\"eqqty-42783189 ownership transfer eqqty-42783189\",\"invoiceNumber\":\"179151\",\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"currentAssignee\":null,\"id\":4040,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2383\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"name\":\"eqqty-42783189-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"ISSUED\",\"status\":\"AVAILABLE\",\"storage\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"}}],\"sender\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17914},\"recipient\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17915},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":\"2026-12-16T14:18:01.413027934Z\",\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":\"Autotest\",\"sendingPersonRank\":\"Сержант\",\"receivingPersonName\":\"Autotest receiver\",\"receivingPersonRank\":\"Лейтенант\",\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:17:59.740661Z\",\"updatedAt\":\"2026-12-16T14:18:01.420992697Z\"}"
        },
        {
          "name": "Transfer ownership snapshots",
          "content": "{\"AAssets\":{\"content\":[{\"id\":4041,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2384\",\"serialNumber\":null,\"name\":\"eqqty-42783189-owner-control\",\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"BAssets\":{\"content\":[{\"id\":4040,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"name\":\"eqqty-42783189-owner-moved\",\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"storage\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"group\":\"STOCK\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"before\":{\"id\":4040,\"name\":\"eqqty-42783189-owner-moved\",\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17915,\"name\":\"eqqty-42783189-target-loc_1797430658017_T1\"},\"route\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-42783189 description\",\"assignments\":[]},\"afterReceipt\":{\"id\":4040,\"name\":\"eqqty-42783189-owner-moved\",\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"},\"route\":null,\"service\":{\"id\":17918,\"name\":\"eqqty-42783189-service-A-loc_1797430659514_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-42783189 description\",\"assignments\":[]},\"afterOwnerChange\":{\"id\":4040,\"name\":\"eqqty-42783189-owner-moved\",\"modelId\":2173,\"modelName\":\"eqqty-42783189-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2383\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":634,\"name\":\"eqqty-42783189\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"},\"route\":null,\"service\":{\"id\":17919,\"name\":\"eqqty-42783189-service-B-loc_1797430659887_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-42783189 description\",\"assignments\":[]}}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17918, 17919], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-42783189, locations=[17914, 17915, 17916, 17917], deleted equipment=[4041], retained retired history=[4040], errors=0"
    }
  ]
}
```

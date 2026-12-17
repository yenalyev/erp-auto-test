# Execution evidence

```json
{
  "label": "completion-r2",
  "source": "target\\equipment-service-requests-completion-r2",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
    }
  ],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "FAIL",
      "message": "Service request cleanup failed"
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
      "durationMs": 18594,
      "executedAt": "2026-12-16T16:00:57",
      "errorMessage": "Помилка тестового assert: явна зміна власника на поточну службу змінює похідний state ISSUED→IN_STOCK. Не є дефектом збереження власника. Cleanup також повідомив помилку перевірки sender через ієрархічний receiverIds; власні дані retired/archived. Див. виправлений повтор completion-r3 і cleanup manifest readback.\n[Equipment 4019 unchanged state] \r\nexpected: \"ISSUED\"\r\n but was: \"IN_STOCK\"",
      "name": "[TC-EQU-SREQ-API-019] transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Sent ownership transfer",
          "content": "{\"id\":33569,\"supplierInvoiceId\":null,\"version\":0,\"type\":\"EQUIPMENT\",\"state\":\"CREATED\",\"description\":\"eqqty-abc49b56 ownership transfer\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":625,\"name\":\"eqqty-abc49b56\"},\"currentAssignee\":null,\"id\":4019,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2362\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2159,\"modelName\":\"eqqty-abc49b56-owner-moved\",\"name\":\"eqqty-abc49b56-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17870,\"name\":\"eqqty-abc49b56-service-A-loc_1797429638657_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"IN_TRANSIT\",\"status\":\"IN_TRANSIT\",\"storage\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\"}}],\"sender\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17866},\"recipient\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17867},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:00:55.236637511Z\",\"updatedAt\":\"2026-12-16T14:00:55.236637511Z\"}"
        },
        {
          "name": "Received transfer",
          "content": "{\"id\":33569,\"supplierInvoiceId\":null,\"version\":1,\"type\":\"EQUIPMENT\",\"state\":\"FINISHED\",\"description\":\"eqqty-abc49b56 ownership transfer eqqty-abc49b56\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":625,\"name\":\"eqqty-abc49b56\"},\"currentAssignee\":null,\"id\":4019,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2362\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2159,\"modelName\":\"eqqty-abc49b56-owner-moved\",\"name\":\"eqqty-abc49b56-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":17870,\"name\":\"eqqty-abc49b56-service-A-loc_1797429638657_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"ISSUED\",\"status\":\"AVAILABLE\",\"storage\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\"}}],\"sender\":{\"id\":17867,\"name\":\"eqqty-abc49b56-target-loc_1797429637282_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":17866},\"recipient\":{\"id\":17871,\"name\":\"eqqty-abc49b56-service-B-loc_1797429638974_T1\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\",\"SERVICE\"],\"parentId\":17867},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-16\",\"receivedAt\":\"2026-12-16T14:00:56.327492666Z\",\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-16T14:00:55.236638Z\",\"updatedAt\":\"2026-12-16T14:00:56.346905119Z\"}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17870, 17871], errors=1"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-abc49b56, locations=[17866, 17867, 17868, 17869], deleted equipment=[4020], retained retired history=[4019], errors=1"
    }
  ]
}
```

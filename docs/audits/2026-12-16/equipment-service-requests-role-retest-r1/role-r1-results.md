# Execution evidence

```json
{
  "label": "role-r1",
  "source": "target\\equipment-service-requests-role-r1",
  "totals": {
    "ignored": "0",
    "total": "5",
    "passed": "4",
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
      "testCaseId": "TC-EQU-SREQ-API-020",
      "status": "PASS",
      "durationMs": 31399,
      "executedAt": "2026-12-16T16:39:52",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-020] administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by marking service",
          "content": "{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}"
        },
        {
          "name": "Write-off role readback",
          "content": "{\"before\":{\"4042\":{\"id\":4042,\"name\":\"eqqty-46295399-admin-writeoff\",\"modelId\":2175,\"modelName\":\"eqqty-46295399-admin-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2385\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]},\"4043\":{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}},\"control\":{\"4044\":{\"id\":4044,\"name\":\"eqqty-46295399-writeoff-control\",\"modelId\":2177,\"modelName\":\"eqqty-46295399-writeoff-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2387\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17922,\"name\":\"eqqty-46295399-control-loc_1797431958584_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}},\"after\":{\"4042\":{\"id\":4042,\"name\":\"eqqty-46295399-admin-writeoff\",\"modelId\":2175,\"modelName\":\"eqqty-46295399-admin-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2385\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]},\"4043\":{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"c7b6aeae-e58b-40bf-8556-e170ffc50f6c\",\"locationId\":17921,\"expectedGranted\":true}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "FAIL",
      "durationMs": 20388,
      "executedAt": "2026-12-16T16:40:36",
      "errorMessage": "ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)",
      "name": "[TC-EQU-SREQ-API-010] locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by location marked=false",
          "content": "{\"id\":4045,\"name\":\"eqqty-15da5223-free-retire\",\"modelId\":2178,\"modelName\":\"eqqty-15da5223-free-retire\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2388\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":636,\"name\":\"eqqty-15da5223\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17927,\"name\":\"eqqty-15da5223-target-loc_1797432014537_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-15da5223 description\",\"assignments\":[]}"
        },
        {
          "name": "Write-off by location marked=true",
          "content": "{\"id\":4046,\"name\":\"eqqty-15da5223-marked-retire\",\"modelId\":2179,\"modelName\":\"eqqty-15da5223-marked-retire\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2389\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":636,\"name\":\"eqqty-15da5223\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17927,\"name\":\"eqqty-15da5223-target-loc_1797432014537_T1\"},\"route\":null,\"service\":{\"id\":17930,\"name\":\"eqqty-15da5223-service-A-loc_1797432015795_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-15da5223 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17927,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17927,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service-request.decide\":false},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17930,\"expectedGranted\":false}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-004",
      "status": "PASS",
      "durationMs": 7469,
      "executedAt": "2026-12-16T16:41:01",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-004] notMineIsPrivateAndClaimChangesOnlyService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-011",
      "status": "PASS",
      "durationMs": 27871,
      "executedAt": "2026-12-16T16:41:44",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-011] onlyMarkingServiceCanRemoveItsMark",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Unmark role readback",
          "content": "{\"before\":{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":{\"id\":17942,\"name\":\"eqqty-069ed0c8-service-A-loc_1797432075808_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]},\"control\":{\"4050\":{\"id\":4050,\"name\":\"eqqty-069ed0c8-control\",\"modelId\":2183,\"modelName\":\"eqqty-069ed0c8-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2393\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17940,\"name\":\"eqqty-069ed0c8-control-loc_1797432074602_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}},\"after\":{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"506ffc9f-6bf3-4e5e-bcd3-f329b592df59\",\"locationId\":17939,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"actorId\":\"506ffc9f-6bf3-4e5e-bcd3-f329b592df59\",\"locationId\":17939,\"expectedGranted\":false}"
        },
        {
          "name": "Edit service",
          "content": "{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.manage\":true},\"actorId\":\"c7b10122-1792-4bf5-932d-06e2f6b1e4b9\",\"locationId\":17939,\"expectedGranted\":true}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 22416,
      "executedAt": "2026-12-16T16:42:27",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-006] scopedRolesCannotCrossLocationOrService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "Not allowed"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":52,\"equipment\":{\"id\":4051,\"name\":\"eqqty-255eb127-allowed\",\"inventoryNumber\":\"EQ-2026-2394\",\"kind\":\"UNIT\",\"category\":{\"id\":639,\"name\":\"eqqty-255eb127\"}},\"storage\":{\"id\":17945,\"name\":\"eqqty-255eb127-target-loc_1797432123016_T1\"},\"service\":{\"id\":17948,\"name\":\"eqqty-255eb127-service-A-loc_1797432124588_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-255eb127\",\"reason\":null,\"createdBy\":\"autotest-permission-32a71be924e2\",\"createdAt\":\"2026-12-16T14:42:16.930314168Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "Access Denied"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":52,\"equipment\":{\"id\":4051,\"name\":\"eqqty-255eb127-allowed\",\"inventoryNumber\":\"EQ-2026-2394\",\"kind\":\"UNIT\",\"category\":{\"id\":639,\"name\":\"eqqty-255eb127\"}},\"storage\":{\"id\":17945,\"name\":\"eqqty-255eb127-target-loc_1797432123016_T1\"},\"service\":{\"id\":17948,\"name\":\"eqqty-255eb127-service-A-loc_1797432124588_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-255eb127\",\"reason\":null,\"createdBy\":\"autotest-permission-32a71be924e2\",\"createdAt\":\"2026-12-16T14:42:16.930314Z\",\"decidedBy\":\"autotest-permission-e8ad0120dc6c\",\"decidedAt\":\"2026-12-16T14:42:26.853720341Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17942, 17943], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-069ed0c8, locations=[17938, 17939, 17940, 17941], deleted equipment=[4049, 4050], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17924, 17925], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-46295399, locations=[17920, 17921, 17922, 17923], deleted equipment=[4043, 4042, 4044], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17930, 17931], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-15da5223, locations=[17926, 17927, 17928, 17929], deleted equipment=[4046, 4045], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[52], services=[17948, 17949], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-255eb127, locations=[17944, 17945, 17946, 17947], deleted equipment=[4051, 4052], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17936, 17937], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-be519c58, locations=[17932, 17933, 17934, 17935], deleted equipment=[4047, 4048], retained retired history=[], errors=0"
    }
  ]
}
```

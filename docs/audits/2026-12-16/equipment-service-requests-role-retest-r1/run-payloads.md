# Execution evidence

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-role-r1",
    "runName": "Equipment service requests / role-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-020",
        "status": "PASS",
        "durationMs": 31399,
        "executedAt": "2026-12-16T16:39:52",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-010",
        "status": "FAIL",
        "durationMs": 20388,
        "executedAt": "2026-12-16T16:40:36",
        "errorMessage": "ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-004",
        "status": "PASS",
        "durationMs": 7469,
        "executedAt": "2026-12-16T16:41:01",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-011",
        "status": "PASS",
        "durationMs": 27871,
        "executedAt": "2026-12-16T16:41:44",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-006",
        "status": "PASS",
        "durationMs": 22416,
        "executedAt": "2026-12-16T16:42:27",
        "errorMessage": null
      }
    ]
  }
]
```

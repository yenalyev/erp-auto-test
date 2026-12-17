# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 363,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 363,
    "name": "AUTO Equipment service requests / role-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T14:43:23.682727",
    "completedAt": "2026-12-16T14:43:23.845977",
    "createdAt": "2026-12-16T14:43:23.683138",
    "items": [
      {
        "id": 18346,
        "testId": "TC-EQU-SREQ-API-004",
        "title": "Особисте «Не моє», повернення та позначка без зміни майна",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-004",
        "executedAt": "2026-12-16T16:41:01"
      },
      {
        "id": 18347,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-16T16:42:27"
      },
      {
        "id": 18348,
        "testId": "TC-EQU-SREQ-API-010",
        "title": "Локаційний редактор не списує вільне та позначене майно",
        "status": "FAIL",
        "actualResult": "ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-010",
        "executedAt": "2026-12-16T16:40:36"
      },
      {
        "id": 18349,
        "testId": "TC-EQU-SREQ-API-011",
        "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-011",
        "executedAt": "2026-12-16T16:41:44"
      },
      {
        "id": 18350,
        "testId": "TC-EQU-SREQ-API-020",
        "title": "Адміністратор і відповідна служба списують дозволене майно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-020",
        "executedAt": "2026-12-16T16:39:52"
      }
    ]
  },
  "readbackVerified": true
}
```

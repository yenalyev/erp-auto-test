# CPMA-6637 TCM evidence

```json
{
  "case": {
    "id": 1847,
    "testId": "TC-EQU-SREQ-API-010",
    "title": "Локаційний редактор не списує вільне та позначене майно",
    "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-010 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
    "testData": null,
    "expectedResult": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup.",
    "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-EQU-SREQ-API-010"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-17T16:59:05",
    "executionStatusComment": null,
    "acceptanceCriterionId": 800,
    "acId": "AC-11",
    "featureDbId": 160,
    "featureId": "REQ-EQU-SREQ",
    "featureTitle": "Запит до служби на закріплення майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Локаційний editor з equipment.update на власній target не є службою. Не може списати вільне та позначене службою A майно. Реальний PUT /status {status:RETIRED,comment}. Soft asserts з GET: очікувані відмови не змінюють майно. Якщо продукт прийняв, ADMIN відновлює тільки власну одиницю перед receipt cleanup.",
        "expectedText": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
        "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
      }
    ],
    "createdAt": "2026-12-16T13:14:21.818506",
    "updatedAt": "2026-12-17T15:08:11.692007"
  },
  "history": {
    "testId": "TC-EQU-SREQ-API-010",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 421,
        "runName": "AUTO CPMA-6637 cpma-6637-supplement-r1-regression",
        "itemId": 18653,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T16:59:05"
      },
      {
        "runId": 363,
        "runName": "AUTO Equipment service requests / role-r1",
        "itemId": 18348,
        "status": "FAIL",
        "actualResult": "ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)",
        "comment": null,
        "executedAt": "2026-12-16T16:40:36"
      },
      {
        "runId": 348,
        "runName": "AUTO Equipment service requests / r2",
        "itemId": 18299,
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)",
        "comment": null,
        "executedAt": "2026-12-16T15:14:46"
      }
    ],
    "manualResults": []
  }
}
```

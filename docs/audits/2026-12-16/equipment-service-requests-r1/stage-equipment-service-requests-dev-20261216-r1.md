# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 347,
    "matched": 11,
    "created": 11,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 347,
    "name": "AUTO Equipment service requests / r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:31:02.447906",
    "completedAt": "2026-12-16T13:31:02.951864",
    "createdAt": "2026-12-16T13:31:02.448138",
    "items": [
      {
        "id": 18286,
        "testId": "TC-EQU-SREQ-API-001",
        "title": "Окремий запит для кожної одиниці масового вибору",
        "status": "FAIL",
        "actualResult": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три позиції] \r\nExpected size: 1 but was: 3 in:\r\n[8L, 9L, 10L]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-001",
        "executedAt": "2026-12-16T15:11:20"
      },
      {
        "id": 18287,
        "testId": "TC-EQU-SREQ-API-002",
        "title": "Надсилання запиту всім службам без вибору конкретної",
        "status": "FAIL",
        "actualResult": "[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Оберіть службу\"]}]}] \r\nexpected: 200\r\n but was: 400",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-002",
        "executedAt": "2026-12-16T15:11:39"
      },
      {
        "id": 18288,
        "testId": "TC-EQU-SREQ-API-003",
        "title": "Скасування, відмова з причиною та повторне надсилання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-003",
        "executedAt": "2026-12-16T15:08:49"
      },
      {
        "id": 18289,
        "testId": "TC-EQU-SREQ-API-004",
        "title": "Особисте «Не моє», повернення та позначка без зміни майна",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-004",
        "executedAt": "2026-12-16T15:09:58"
      },
      {
        "id": 18290,
        "testId": "TC-EQU-SREQ-API-005",
        "title": "Застарілі preview і рішення не дають часткового запису",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-005",
        "executedAt": "2026-12-16T15:10:52"
      },
      {
        "id": 18291,
        "testId": "TC-EQU-SREQ-API-006",
        "title": "Ізоляція прав локації, служби та неавторизованого читання",
        "status": "FAIL",
        "actualResult": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.create]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-006",
        "executedAt": "2026-12-16T15:10:22"
      },
      {
        "id": 18292,
        "testId": "TC-EQU-SREQ-API-007",
        "title": "Конкурентні запити й позначки мають одного переможця",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-007",
        "executedAt": "2026-12-16T15:09:33"
      },
      {
        "id": 18293,
        "testId": "TC-EQU-SREQ-API-008",
        "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-008",
        "executedAt": "2026-12-16T15:09:12"
      },
      {
        "id": 18294,
        "testId": "TC-EQU-SREQ-UI-001",
        "title": "UI масового вибору створює незалежні запити без переходу",
        "status": "FAIL",
        "actualResult": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три одиниці] \r\nExpected size: 1 but was: 3 in:\r\n[{\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.882208Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3888, \"inventoryNumber\"=\"EQ-2026-2236\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=13, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.879843Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3887, \"inventoryNumber\"=\"EQ-2026-2235\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=12, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.876642Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3886, \"inventoryNumber\"=\"EQ-2026-2234\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=11, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0}]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-001",
        "executedAt": "2026-12-16T15:12:05"
      },
      {
        "id": 18295,
        "testId": "TC-EQU-SREQ-UI-002",
        "title": "UI виключає непридатне майно та зберігає інші зміни",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-002",
        "executedAt": "2026-12-16T15:12:45"
      },
      {
        "id": 18296,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "FAIL",
        "actualResult": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.decide]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-16T15:13:16"
      }
    ]
  },
  "readbackVerified": true
}
```

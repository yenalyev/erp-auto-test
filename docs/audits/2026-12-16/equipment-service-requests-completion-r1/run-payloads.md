# Execution evidence

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r1",
    "runName": "Equipment service requests / completion-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-016",
        "status": "FAIL",
        "durationMs": 72403,
        "executedAt": "2026-12-16T15:53:48",
        "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=34, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=35, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-020",
        "status": "FAIL",
        "durationMs": 16017,
        "executedAt": "2026-12-16T15:54:27",
        "errorMessage": "[Немає доступу до цього майна] \r\nexpected: 200\r\n but was: 403"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-015",
        "status": "FAIL",
        "durationMs": 69539,
        "executedAt": "2026-12-16T15:55:59",
        "errorMessage": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 3 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 4 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-018",
        "status": "FAIL",
        "durationMs": 45727,
        "executedAt": "2026-12-16T15:57:08",
        "errorMessage": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=38, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-017",
        "status": "PASS",
        "durationMs": 53713,
        "executedAt": "2026-12-16T15:58:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-API-021",
        "status": "PASS",
        "durationMs": 7758,
        "executedAt": "2026-12-16T15:58:57",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-009",
        "status": "PASS",
        "durationMs": 18934,
        "executedAt": "2026-12-16T15:59:31",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-013",
        "status": "FAIL",
        "durationMs": 13197,
        "executedAt": "2026-12-16T15:59:59",
        "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByText(\"Запит на позначку №40\")"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-008",
        "status": "PASS",
        "durationMs": 16697,
        "executedAt": "2026-12-16T16:00:30",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-014",
        "status": "FAIL",
        "durationMs": 44301,
        "executedAt": "2026-12-16T16:01:29",
        "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:293)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:294)"
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-011",
        "status": "PASS",
        "durationMs": 9465,
        "executedAt": "2026-12-16T16:01:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-010",
        "status": "PASS",
        "durationMs": 20398,
        "executedAt": "2026-12-16T16:02:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-SREQ-UI-012",
        "status": "PASS",
        "durationMs": 17007,
        "executedAt": "2026-12-16T16:03:09",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r2",
    "runName": "Equipment service requests / completion-r2",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-019",
        "status": "FAIL",
        "durationMs": 18594,
        "executedAt": "2026-12-16T16:00:57",
        "errorMessage": "Помилка тестового assert: явна зміна власника на поточну службу змінює похідний state ISSUED→IN_STOCK. Не є дефектом збереження власника. Cleanup також повідомив помилку перевірки sender через ієрархічний receiverIds; власні дані retired/archived. Див. виправлений повтор completion-r3 і cleanup manifest readback.\n[Equipment 4019 unchanged state] \r\nexpected: \"ISSUED\"\r\n but was: \"IN_STOCK\""
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r3",
    "runName": "Equipment service requests / completion-r3",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-019",
        "status": "FAIL",
        "durationMs": 14,
        "executedAt": "2026-12-16T16:05:04",
        "errorMessage": "Помилка парсера Markdown recovery manifest у тестовій фікстурі до виконання transfer. Виправлено; повтор completion-r4. Cleanup цього виконання перевіряється окремо.\nIndex 1 out of bounds for length 1"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r4",
    "runName": "Equipment service requests / completion-r4",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-019",
        "status": "FAIL",
        "durationMs": 21186,
        "executedAt": "2026-12-16T16:08:25",
        "errorMessage": "HTTP 409 під час arrange receipt за GET version; cleanup повторним свіжим GET успішно завершив отримання і retired/archived власні дані. Fixture доповнено одним контрольованим reopen/GET replay на 409; незмінний snapshot не повторюється. Повтор completion-r5. Причину фонового інкременту version не встановлено.\n[{\"errors\":[{\"field\":null,\"messages\":[\"Переміщення змінили, поки ви його редагували. Поверніться до списку та відкрийте його заново\"]}]}] \r\nexpected: 200\r\n but was: 409"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r5",
    "runName": "Equipment service requests / completion-r5",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-019",
        "status": "PASS",
        "durationMs": 28487,
        "executedAt": "2026-12-16T16:14:10",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-r6",
    "runName": "Equipment service requests / completion-r6",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-API-019",
        "status": "PASS",
        "durationMs": 24518,
        "executedAt": "2026-12-16T16:18:04",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-BULK-EDIT",
    "remoteRunId": "equipment-service-requests-dev-20261216-completion-adjacent",
    "runName": "Equipment service requests / completion-adjacent",
    "environment": "dev",
    "suite": "equipment-bulk-edit-adjacent",
    "results": [
      {
        "testCaseId": "TC-EQU-BULK-API-001",
        "status": "PASS",
        "durationMs": 22648,
        "executedAt": "2026-12-16T15:53:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-004",
        "status": "PASS",
        "durationMs": 8463,
        "executedAt": "2026-12-16T15:54:21",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-002",
        "status": "PASS",
        "durationMs": 9381,
        "executedAt": "2026-12-16T15:54:45",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQU-BULK-API-003",
        "status": "PASS",
        "durationMs": 29651,
        "executedAt": "2026-12-16T15:55:29",
        "errorMessage": null
      }
    ]
  }
]
```

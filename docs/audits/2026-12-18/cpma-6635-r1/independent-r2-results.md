# Execution evidence

```json
{
  "label": "independent-r2",
  "source": "target\\cpma-6635-dev-20261218-independent-r2",
  "totals": {
    "ignored": "0",
    "total": "24",
    "passed": "19",
    "failed": "5",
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
      "name": "cleanup",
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
      "testCaseId": "TC-EQU-SREQ-API-016",
      "status": "FAIL",
      "durationMs": 76486,
      "executedAt": "2026-12-18T10:52:38",
      "errorMessage": "ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право create, а контракт адресує рішення бізнес-ролі Керівник локації. Виправлено actual location-head і розділено assert доставки/тексту; повтор notification-r1.\n\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=77, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=78, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-016] acceptAndRejectNotifyLocationAndPreserveSiblingRequests",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":77,\"equipment\":{\"id\":4421,\"name\":\"eqqty-bab1ca45-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2705\",\"kind\":\"UNIT\",\"category\":{\"id\":828,\"name\":\"eqqty-bab1ca45\"}},\"storage\":{\"id\":19436,\"name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\"},\"service\":{\"id\":19439,\"name\":\"eqqty-bab1ca45-service-A-loc_1797583881617_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-bab1ca45\",\"reason\":null,\"createdBy\":\"autotest-permission-e069b2fc3c2e\",\"createdAt\":\"2026-12-18T08:51:57.899472773Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":78,\"equipment\":{\"id\":4422,\"name\":\"eqqty-bab1ca45-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2706\",\"kind\":\"UNIT\",\"category\":{\"id\":828,\"name\":\"eqqty-bab1ca45\"}},\"storage\":{\"id\":19436,\"name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\"},\"service\":{\"id\":19439,\"name\":\"eqqty-bab1ca45-service-A-loc_1797583881617_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-bab1ca45\",\"reason\":null,\"createdBy\":\"autotest-permission-e069b2fc3c2e\",\"createdAt\":\"2026-12-18T08:51:58.548893130Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":79,\"equipment\":{\"id\":4423,\"name\":\"eqqty-bab1ca45-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2707\",\"kind\":\"UNIT\",\"category\":{\"id\":828,\"name\":\"eqqty-bab1ca45\"}},\"storage\":{\"id\":19436,\"name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\"},\"service\":{\"id\":19439,\"name\":\"eqqty-bab1ca45-service-A-loc_1797583881617_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-bab1ca45\",\"reason\":null,\"createdBy\":\"autotest-permission-e069b2fc3c2e\",\"createdAt\":\"2026-12-18T08:51:59.060386047Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — drain initial request deliveries",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[{\"id\":9017,\"title\":\"🆕 Новий запит №77: eqqty-bab1ca45-decision-notifications\",\"description\":\"eqqty-bab1ca45-target-loc_1797583879950_T1 просить закріпити майно за службою eqqty-bab1ca45-service-A-loc_1797583881617_T1\",\"link\":\"/equipment/service/requests?request=77&storageId=19439\",\"params\":{\"storage_name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\",\"request_id\":\"77\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:51:57.966412Z\"},{\"id\":9018,\"title\":\"🆕 Новий запит №78: eqqty-bab1ca45-decision-notifications\",\"description\":\"eqqty-bab1ca45-target-loc_1797583879950_T1 просить закріпити майно за службою eqqty-bab1ca45-service-A-loc_1797583881617_T1\",\"link\":\"/equipment/service/requests?request=78&storageId=19439\",\"params\":{\"storage_name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\",\"request_id\":\"78\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:51:58.576236Z\"},{\"id\":9019,\"title\":\"🆕 Новий запит №79: eqqty-bab1ca45-decision-notifications\",\"description\":\"eqqty-bab1ca45-target-loc_1797583879950_T1 просить закріпити майно за службою eqqty-bab1ca45-service-A-loc_1797583881617_T1\",\"link\":\"/equipment/service/requests?request=79&storageId=19439\",\"params\":{\"storage_name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\",\"request_id\":\"79\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:51:59.087349Z\"}],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":77,\"equipment\":{\"id\":4421,\"name\":\"eqqty-bab1ca45-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2705\",\"kind\":\"UNIT\",\"category\":{\"id\":828,\"name\":\"eqqty-bab1ca45\"}},\"storage\":{\"id\":19436,\"name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\"},\"service\":{\"id\":19439,\"name\":\"eqqty-bab1ca45-service-A-loc_1797583881617_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-bab1ca45\",\"reason\":null,\"createdBy\":\"autotest-permission-e069b2fc3c2e\",\"createdAt\":\"2026-12-18T08:51:57.899473Z\",\"decidedBy\":\"autotest-permission-9ae406cc66ba\",\"decidedAt\":\"2026-12-18T08:52:02.258089622Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — accepted",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":78,\"equipment\":{\"id\":4422,\"name\":\"eqqty-bab1ca45-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2706\",\"kind\":\"UNIT\",\"category\":{\"id\":828,\"name\":\"eqqty-bab1ca45\"}},\"storage\":{\"id\":19436,\"name\":\"eqqty-bab1ca45-target-loc_1797583879950_T1\"},\"service\":{\"id\":19439,\"name\":\"eqqty-bab1ca45-service-A-loc_1797583881617_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-bab1ca45\",\"reason\":\"not our service\",\"createdBy\":\"autotest-permission-e069b2fc3c2e\",\"createdAt\":\"2026-12-18T08:51:58.548893Z\",\"decidedBy\":\"autotest-permission-9ae406cc66ba\",\"decidedAt\":\"2026-12-18T08:52:18.664886103Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — rejected",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-020",
      "status": "FAIL",
      "durationMs": 20941,
      "executedAt": "2026-12-18T10:53:26",
      "errorMessage": "ПОМИЛКА ПЕРЕДУМОВИ ТЕСТУ: не надано нове окреме equipment.service.write-off на A. Decide/update не дають цього права. 403 не доводить дефект; надано потрібне право, effective GET, повтор rbac-ui-r1.\n[Немає права списувати це майно] \r\nexpected: 200\r\n but was: 403",
      "name": "[TC-EQU-SREQ-API-020] administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by marking service",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"4d5fbbac-9c37-4d9f-8c3b-856fb8edb374\",\"locationId\":19442,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-003",
      "status": "PASS",
      "durationMs": 10770,
      "executedAt": "2026-12-18T10:53:55",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-003] cancelRejectResendAndAcceptPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":80,\"equipment\":{\"id\":4427,\"name\":\"eqqty-8f039639-lifecycle\",\"inventoryNumber\":\"EQ-2026-2711\",\"kind\":\"UNIT\",\"category\":{\"id\":830,\"name\":\"eqqty-8f039639\"}},\"storage\":{\"id\":19448,\"name\":\"eqqty-8f039639-target-loc_1797584022651_T1\"},\"service\":{\"id\":19451,\"name\":\"eqqty-8f039639-service-A-loc_1797584024297_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8f039639\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:53:48.107992009Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":81,\"equipment\":{\"id\":4427,\"name\":\"eqqty-8f039639-lifecycle\",\"inventoryNumber\":\"EQ-2026-2711\",\"kind\":\"UNIT\",\"category\":{\"id\":830,\"name\":\"eqqty-8f039639\"}},\"storage\":{\"id\":19448,\"name\":\"eqqty-8f039639-target-loc_1797584022651_T1\"},\"service\":{\"id\":19451,\"name\":\"eqqty-8f039639-service-A-loc_1797584024297_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8f039639\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:53:50.357040090Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Вкажіть причину відхилення\"]}]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":81,\"equipment\":{\"id\":4427,\"name\":\"eqqty-8f039639-lifecycle\",\"inventoryNumber\":\"EQ-2026-2711\",\"kind\":\"UNIT\",\"category\":{\"id\":830,\"name\":\"eqqty-8f039639\"}},\"storage\":{\"id\":19448,\"name\":\"eqqty-8f039639-target-loc_1797584022651_T1\"},\"service\":{\"id\":19451,\"name\":\"eqqty-8f039639-service-A-loc_1797584024297_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-8f039639\",\"reason\":\"Not our category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:53:50.357040Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:53:51.853791767Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":82,\"equipment\":{\"id\":4427,\"name\":\"eqqty-8f039639-lifecycle\",\"inventoryNumber\":\"EQ-2026-2711\",\"kind\":\"UNIT\",\"category\":{\"id\":830,\"name\":\"eqqty-8f039639\"}},\"storage\":{\"id\":19448,\"name\":\"eqqty-8f039639-target-loc_1797584022651_T1\"},\"service\":{\"id\":19451,\"name\":\"eqqty-8f039639-service-A-loc_1797584024297_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8f039639\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:53:53.716361415Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":82,\"equipment\":{\"id\":4427,\"name\":\"eqqty-8f039639-lifecycle\",\"inventoryNumber\":\"EQ-2026-2711\",\"kind\":\"UNIT\",\"category\":{\"id\":830,\"name\":\"eqqty-8f039639\"}},\"storage\":{\"id\":19448,\"name\":\"eqqty-8f039639-target-loc_1797584022651_T1\"},\"service\":{\"id\":19451,\"name\":\"eqqty-8f039639-service-A-loc_1797584024297_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-8f039639\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:53:53.716361Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:53:54.437994011Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-015",
      "status": "FAIL",
      "durationMs": 68323,
      "executedAt": "2026-12-18T10:55:19",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=83, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=83, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-015] cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":83,\"equipment\":{\"id\":4429,\"name\":\"eqqty-b5759d07-cancel-notifications\",\"inventoryNumber\":\"EQ-2026-2713\",\"kind\":\"UNIT\",\"category\":{\"id\":831,\"name\":\"eqqty-b5759d07\"}},\"storage\":{\"id\":19454,\"name\":\"eqqty-b5759d07-target-loc_1797584049025_T1\"},\"service\":{\"id\":19457,\"name\":\"eqqty-b5759d07-service-A-loc_1797584050564_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-b5759d07\",\"reason\":null,\"createdBy\":\"autotest-permission-0474301da654\",\"createdAt\":\"2026-12-18T08:54:47.423971406Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — new",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[{\"id\":9021,\"title\":\"🆕 Новий запит №83: eqqty-b5759d07-cancel-notifications\",\"description\":\"eqqty-b5759d07-target-loc_1797584049025_T1 просить закріпити майно за службою eqqty-b5759d07-service-A-loc_1797584050564_T1\",\"link\":\"/equipment/service/requests?request=83&storageId=19457\",\"params\":{\"storage_name\":\"eqqty-b5759d07-target-loc_1797584049025_T1\",\"request_id\":\"83\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:54:47.455398Z\"}],\"ORDER_SOURCE_KEEPER\":[{\"id\":9022,\"title\":\"🆕 Новий запит №83: eqqty-b5759d07-cancel-notifications\",\"description\":\"eqqty-b5759d07-target-loc_1797584049025_T1 просить закріпити майно за службою eqqty-b5759d07-service-A-loc_1797584050564_T1\",\"link\":\"/equipment/service/requests?request=83&storageId=19457\",\"params\":{\"storage_name\":\"eqqty-b5759d07-target-loc_1797584049025_T1\",\"request_id\":\"83\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:54:47.459399Z\"}],\"ORDER_ISOLATED_GATHERER\":[]}"
        },
        {
          "name": "Notification observation — cancelled",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[{\"id\":9023,\"title\":\"🚫 Запит №83 скасовано: eqqty-b5759d07-cancel-notifications\",\"description\":\"eqqty-b5759d07-target-loc_1797584049025_T1 скасувала запит до служби eqqty-b5759d07-service-A-loc_1797584050564_T1\",\"link\":\"/equipment/service/requests?request=83&storageId=19457\",\"params\":{\"storage_name\":\"eqqty-b5759d07-target-loc_1797584049025_T1\",\"request_id\":\"83\",\"template_code\":\"equipment_service_request_cancelled\"},\"createdAt\":\"2026-12-18T08:55:03.503143Z\"}],\"ORDER_SOURCE_KEEPER\":[{\"id\":9024,\"title\":\"🚫 Запит №83 скасовано: eqqty-b5759d07-cancel-notifications\",\"description\":\"eqqty-b5759d07-target-loc_1797584049025_T1 скасувала запит до служби eqqty-b5759d07-service-A-loc_1797584050564_T1\",\"link\":\"/equipment/service/requests?request=83&storageId=19457\",\"params\":{\"storage_name\":\"eqqty-b5759d07-target-loc_1797584049025_T1\",\"request_id\":\"83\",\"template_code\":\"equipment_service_request_cancelled\"},\"createdAt\":\"2026-12-18T08:55:03.506085Z\"}],\"ORDER_ISOLATED_GATHERER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-008",
      "status": "PASS",
      "durationMs": 6473,
      "executedAt": "2026-12-18T10:55:49",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-008] claimAcceptsRequestAndHideCannotBypassRejectionReason",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":84,\"equipment\":{\"id\":4430,\"name\":\"eqqty-7c4c7e94-claim-request\",\"inventoryNumber\":\"EQ-2026-2714\",\"kind\":\"UNIT\",\"category\":{\"id\":833,\"name\":\"eqqty-7c4c7e94\"}},\"storage\":{\"id\":19464,\"name\":\"eqqty-7c4c7e94-target-loc_1797584140494_T1\"},\"service\":{\"id\":19469,\"name\":\"eqqty-7c4c7e94-service-A-loc_1797584141945_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7c4c7e94\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:55:44.402548480Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":85,\"equipment\":{\"id\":4431,\"name\":\"eqqty-7c4c7e94-claim-request\",\"inventoryNumber\":\"EQ-2026-2715\",\"kind\":\"UNIT\",\"category\":{\"id\":833,\"name\":\"eqqty-7c4c7e94\"}},\"storage\":{\"id\":19464,\"name\":\"eqqty-7c4c7e94-target-loc_1797584140494_T1\"},\"service\":{\"id\":19469,\"name\":\"eqqty-7c4c7e94-service-A-loc_1797584141945_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7c4c7e94\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:55:44.806200089Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-018",
      "status": "FAIL",
      "durationMs": 50586,
      "executedAt": "2026-12-18T10:56:52",
      "errorMessage": "ПОМИЛКА ПЕРЕДУМОВИ: адресат мав лише пряме право create замість бізнес-ролі Керівник локації. Виправлено actual location-head; повтор notification-r1. Початковий FAIL не доводить відсутності події для належного адресата.\n\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=86, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-018] claimFromRequestNotifiesLocationWithoutAffectingSibling",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":86,\"equipment\":{\"id\":4437,\"name\":\"eqqty-cd74c6dd-claim-notification\",\"inventoryNumber\":\"EQ-2026-2721\",\"kind\":\"UNIT\",\"category\":{\"id\":834,\"name\":\"eqqty-cd74c6dd\"}},\"storage\":{\"id\":19472,\"name\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1\"},\"service\":{\"id\":19475,\"name\":\"eqqty-cd74c6dd-service-A-loc_1797584161680_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cd74c6dd\",\"reason\":null,\"createdBy\":\"autotest-permission-89d02b8f46b9\",\"createdAt\":\"2026-12-18T08:56:32.829978177Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":87,\"equipment\":{\"id\":4438,\"name\":\"eqqty-cd74c6dd-claim-notification\",\"inventoryNumber\":\"EQ-2026-2722\",\"kind\":\"UNIT\",\"category\":{\"id\":834,\"name\":\"eqqty-cd74c6dd\"}},\"storage\":{\"id\":19472,\"name\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1\"},\"service\":{\"id\":19475,\"name\":\"eqqty-cd74c6dd-service-A-loc_1797584161680_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cd74c6dd\",\"reason\":null,\"createdBy\":\"autotest-permission-89d02b8f46b9\",\"createdAt\":\"2026-12-18T08:56:33.103650475Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — initial requests",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[{\"id\":9025,\"title\":\"🆕 Новий запит №86: eqqty-cd74c6dd-claim-notification\",\"description\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1 просить закріпити майно за службою eqqty-cd74c6dd-service-A-loc_1797584161680_T1\",\"link\":\"/equipment/service/requests?request=86&storageId=19475\",\"params\":{\"storage_name\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1\",\"request_id\":\"86\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:56:32.854193Z\"},{\"id\":9026,\"title\":\"🆕 Новий запит №87: eqqty-cd74c6dd-claim-notification\",\"description\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1 просить закріпити майно за службою eqqty-cd74c6dd-service-A-loc_1797584161680_T1\",\"link\":\"/equipment/service/requests?request=87&storageId=19475\",\"params\":{\"storage_name\":\"eqqty-cd74c6dd-target-loc_1797584160012_T1\",\"request_id\":\"87\",\"template_code\":\"equipment_service_request_created\"},\"createdAt\":\"2026-12-18T08:56:33.135095Z\"}],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Notification observation — claim from request",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-013",
      "status": "PASS",
      "durationMs": 5754,
      "executedAt": "2026-12-18T10:57:20",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-013] concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Compatible concurrent intervals",
          "content": "[Attempt[start=552420968452899, end=552421261661600, status=200, body=[{\"id\":91,\"equipment\":{\"id\":4441,\"name\":\"eqqty-5b404232-compatible-race\",\"inventoryNumber\":\"EQ-2026-2725\",\"kind\":\"UNIT\",\"category\":{\"id\":836,\"name\":\"eqqty-5b404232\"}},\"storage\":{\"id\":19484,\"name\":\"eqqty-5b404232-target-loc_1797584232086_T1\"},\"service\":{\"id\":19491,\"name\":\"eqqty-5b404232-service-A-loc_1797584233473_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-5b404232\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:18.364316376Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]], Attempt[start=552420968426200, end=552421262831100, status=200, body=[{\"id\":90,\"equipment\":{\"id\":4442,\"name\":\"eqqty-5b404232-compatible-race\",\"inventoryNumber\":\"EQ-2026-2726\",\"kind\":\"UNIT\",\"category\":{\"id\":836,\"name\":\"eqqty-5b404232\"}},\"storage\":{\"id\":19484,\"name\":\"eqqty-5b404232-target-loc_1797584232086_T1\"},\"service\":{\"id\":19491,\"name\":\"eqqty-5b404232-service-A-loc_1797584233473_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-5b404232\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:18.363700484Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]]]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":91,\"equipment\":{\"id\":4441,\"name\":\"eqqty-5b404232-compatible-race\",\"inventoryNumber\":\"EQ-2026-2725\",\"kind\":\"UNIT\",\"category\":{\"id\":836,\"name\":\"eqqty-5b404232\"}},\"storage\":{\"id\":19484,\"name\":\"eqqty-5b404232-target-loc_1797584232086_T1\"},\"service\":{\"id\":19491,\"name\":\"eqqty-5b404232-service-A-loc_1797584233473_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-5b404232\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:18.364316376Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":90,\"equipment\":{\"id\":4442,\"name\":\"eqqty-5b404232-compatible-race\",\"inventoryNumber\":\"EQ-2026-2726\",\"kind\":\"UNIT\",\"category\":{\"id\":836,\"name\":\"eqqty-5b404232\"}},\"storage\":{\"id\":19484,\"name\":\"eqqty-5b404232-target-loc_1797584232086_T1\"},\"service\":{\"id\":19491,\"name\":\"eqqty-5b404232-service-A-loc_1797584233473_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-5b404232\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:18.363700484Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-007",
      "status": "PASS",
      "durationMs": 6763,
      "executedAt": "2026-12-18T10:57:41",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-007] concurrentRequestsAndClaimsHaveOneWinner",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Concurrent HTTP intervals and responses",
          "content": "[Attempt[start=552440328398300, end=552440751316200, status=200, body=[{\"id\":95,\"equipment\":{\"id\":4449,\"name\":\"eqqty-6057754b-request-race\",\"inventoryNumber\":\"EQ-2026-2733\",\"kind\":\"UNIT\",\"category\":{\"id\":838,\"name\":\"eqqty-6057754b\"}},\"storage\":{\"id\":19496,\"name\":\"eqqty-6057754b-target-loc_1797584253005_T1\"},\"service\":{\"id\":19499,\"name\":\"eqqty-6057754b-service-A-loc_1797584254387_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-6057754b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:37.841656069Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]], Attempt[start=552440328363999, end=552440779344200, status=409, body={\"errors\":[{\"field\":null,\"messages\":[\"Запит на це майно щойно надіслали. Оновіть сторінку\"]}]}]]"
        },
        {
          "name": "Concurrent HTTP intervals and responses",
          "content": "[Attempt[start=552443095933000, end=552443446684600, status=400, body={\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-6057754b-claim-race (EQ-2026-2734)» вже позначене іншою службою.\"]}]}], Attempt[start=552443095919500, end=552443397697699, status=200, body=]]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":95,\"equipment\":{\"id\":4449,\"name\":\"eqqty-6057754b-request-race\",\"inventoryNumber\":\"EQ-2026-2733\",\"kind\":\"UNIT\",\"category\":{\"id\":838,\"name\":\"eqqty-6057754b\"}},\"storage\":{\"id\":19496,\"name\":\"eqqty-6057754b-target-loc_1797584253005_T1\"},\"service\":{\"id\":19499,\"name\":\"eqqty-6057754b-service-A-loc_1797584254387_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-6057754b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:37.841656069Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит на це майно щойно надіслали. Оновіть сторінку\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-017",
      "status": "PASS",
      "durationMs": 69169,
      "executedAt": "2026-12-18T10:59:05",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-017] directHideRestoreClaimAndUnmarkCreateNoNotifications",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"5155b100-0722-4abc-8f35-c2ed8e2bca6a\",\"locationId\":19508,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.manage\":true}}"
        },
        {
          "name": "Notification observation — baseline",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Notification observation — silent hide",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Notification observation — silent restore",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Notification observation — silent claim",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4455,\"name\":\"eqqty-f6aa85ce-silent\",\"modelId\":2561,\"modelName\":\"eqqty-f6aa85ce-silent\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2739\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":841,\"name\":\"eqqty-f6aa85ce\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19508,\"name\":\"eqqty-f6aa85ce-target-loc_1797584273941_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f6aa85ce description\",\"assignments\":[]}"
        },
        {
          "name": "Notification observation — silent unmark",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "PASS",
      "durationMs": 24812,
      "executedAt": "2026-12-18T10:59:54",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-010] locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by location marked=false",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Write-off by location marked=true",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"2410ab50-69c7-492e-81ad-579f84a1bdbb\",\"locationId\":19538,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"2410ab50-69c7-492e-81ad-579f84a1bdbb\",\"locationId\":19538,\"expectedGranted\":false,\"effective\":{\"equipment.service.manage\":false}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"2410ab50-69c7-492e-81ad-579f84a1bdbb\",\"locationId\":19541,\"expectedGranted\":false,\"effective\":{\"equipment.service-request.decide\":false}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 6689,
      "executedAt": "2026-12-18T11:00:20",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":19559,\"name\":\"eqqty-81ce39cf-service-A-loc_1797584412765_T1\"},\"categories\":[\"eqqty-81ce39cf\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":19557,\"name\":\"eqqty-81ce39cf-control-loc_1797584411846_T1\"},\"count\":1},{\"storage\":{\"id\":19556,\"name\":\"eqqty-81ce39cf-target-loc_1797584411133_T1\"},\"count\":1}]}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4470,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2754\",\"serialNumber\":null,\"name\":\"eqqty-81ce39cf-dashboard-a\",\"category\":{\"id\":849,\"name\":\"eqqty-81ce39cf\"},\"storage\":{\"id\":19556,\"name\":\"eqqty-81ce39cf-target-loc_1797584411133_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4471,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2755\",\"serialNumber\":null,\"name\":\"eqqty-81ce39cf-dashboard-b\",\"category\":{\"id\":849,\"name\":\"eqqty-81ce39cf\"},\"storage\":{\"id\":19557,\"name\":\"eqqty-81ce39cf-control-loc_1797584411846_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-021",
      "status": "PASS",
      "durationMs": 6634,
      "executedAt": "2026-12-18T11:00:43",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-021] mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-009",
      "status": "PASS",
      "durationMs": 26954,
      "executedAt": "2026-12-18T11:01:24",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-009] newRequestNotifiesEveryServiceWorkspaceUser",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "First workspace user's new-request notifications",
          "content": "[PushNotificationResponse(id=9029, title=🆕 Новий запит №107: eqqty-7a5f8758-notification, description=eqqty-7a5f8758-target-loc_1797584455722_T1 просить закріпити майно за службою eqqty-7a5f8758-service-A-loc_1797584457121_T1, link=/equipment/service/requests?request=107&storageId=19583, params={storage_name=eqqty-7a5f8758-target-loc_1797584455722_T1, request_id=107, template_code=equipment_service_request_created}, createdAt=2026-12-18T09:01:24.002748Z)]"
        },
        {
          "name": "Second workspace user's new-request notifications",
          "content": "[PushNotificationResponse(id=9028, title=🆕 Новий запит №107: eqqty-7a5f8758-notification, description=eqqty-7a5f8758-target-loc_1797584455722_T1 просить закріпити майно за службою eqqty-7a5f8758-service-A-loc_1797584457121_T1, link=/equipment/service/requests?request=107&storageId=19583, params={storage_name=eqqty-7a5f8758-target-loc_1797584455722_T1, request_id=107, template_code=equipment_service_request_created}, createdAt=2026-12-18T09:01:24.000083Z)]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":107,\"equipment\":{\"id\":4480,\"name\":\"eqqty-7a5f8758-notification\",\"inventoryNumber\":\"EQ-2026-2764\",\"kind\":\"UNIT\",\"category\":{\"id\":853,\"name\":\"eqqty-7a5f8758\"}},\"storage\":{\"id\":19580,\"name\":\"eqqty-7a5f8758-target-loc_1797584455722_T1\"},\"service\":{\"id\":19583,\"name\":\"eqqty-7a5f8758-service-A-loc_1797584457121_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7a5f8758\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:23.972960520Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-004",
      "status": "PASS",
      "durationMs": 8297,
      "executedAt": "2026-12-18T11:01:51",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-004] notMineIsPrivateAndClaimChangesOnlyService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-011",
      "status": "PASS",
      "durationMs": 39206,
      "executedAt": "2026-12-18T11:02:44",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-011] onlyMarkingServiceCanRemoveItsMark",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Unmark role readback",
          "content": "{\"control\":{\"4488\":{\"id\":4488,\"name\":\"eqqty-f300c1b2-control\",\"modelId\":2591,\"modelName\":\"eqqty-f300c1b2-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2772\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":860,\"name\":\"eqqty-f300c1b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19621,\"name\":\"eqqty-f300c1b2-control-loc_1797584523602_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f300c1b2 description\",\"assignments\":[]}},\"after\":{\"id\":4487,\"name\":\"eqqty-f300c1b2-remove-mark\",\"modelId\":2590,\"modelName\":\"eqqty-f300c1b2-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2771\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":860,\"name\":\"eqqty-f300c1b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19620,\"name\":\"eqqty-f300c1b2-target-loc_1797584523289_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f300c1b2 description\",\"assignments\":[]},\"before\":{\"id\":4487,\"name\":\"eqqty-f300c1b2-remove-mark\",\"modelId\":2590,\"modelName\":\"eqqty-f300c1b2-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2771\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":860,\"name\":\"eqqty-f300c1b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19620,\"name\":\"eqqty-f300c1b2-target-loc_1797584523289_T1\"},\"route\":null,\"service\":{\"id\":19625,\"name\":\"eqqty-f300c1b2-service-A-loc_1797584524688_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f300c1b2 description\",\"assignments\":[]}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"0832416f-32ae-429b-83b3-0f0b6a42500d\",\"locationId\":19620,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"0832416f-32ae-429b-83b3-0f0b6a42500d\",\"locationId\":19620,\"expectedGranted\":false,\"effective\":{\"equipment.service.manage\":false}}"
        },
        {
          "name": "Edit service",
          "content": "{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"09056b40-0917-419d-9794-0d2d481d7feb\",\"locationId\":19620,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.manage\":true}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4487,\"name\":\"eqqty-f300c1b2-remove-mark\",\"modelId\":2590,\"modelName\":\"eqqty-f300c1b2-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2771\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":860,\"name\":\"eqqty-f300c1b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19620,\"name\":\"eqqty-f300c1b2-target-loc_1797584523289_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f300c1b2 description\",\"assignments\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 35024,
      "executedAt": "2026-12-18T11:03:38",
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
          "content": "[{\"id\":111,\"equipment\":{\"id\":4498,\"name\":\"eqqty-f8b6e1ec-allowed\",\"inventoryNumber\":\"EQ-2026-2782\",\"kind\":\"UNIT\",\"category\":{\"id\":864,\"name\":\"eqqty-f8b6e1ec\"}},\"storage\":{\"id\":19646,\"name\":\"eqqty-f8b6e1ec-target-loc_1797584582190_T1\"},\"service\":{\"id\":19650,\"name\":\"eqqty-f8b6e1ec-service-A-loc_1797584583396_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-f8b6e1ec\",\"reason\":null,\"createdBy\":\"autotest-permission-84e8f64b0be2\",\"createdAt\":\"2026-12-18T09:03:17.974892380Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "Access Denied"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":111,\"equipment\":{\"id\":4498,\"name\":\"eqqty-f8b6e1ec-allowed\",\"inventoryNumber\":\"EQ-2026-2782\",\"kind\":\"UNIT\",\"category\":{\"id\":864,\"name\":\"eqqty-f8b6e1ec\"}},\"storage\":{\"id\":19646,\"name\":\"eqqty-f8b6e1ec-target-loc_1797584582190_T1\"},\"service\":{\"id\":19650,\"name\":\"eqqty-f8b6e1ec-service-A-loc_1797584583396_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-f8b6e1ec\",\"reason\":null,\"createdBy\":\"autotest-permission-84e8f64b0be2\",\"createdAt\":\"2026-12-18T09:03:17.974892Z\",\"decidedBy\":\"autotest-permission-fb46bc66bbeb\",\"decidedAt\":\"2026-12-18T09:03:38.099729126Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-005",
      "status": "PASS",
      "durationMs": 7231,
      "executedAt": "2026-12-18T11:04:06",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-005] stalePreviewAndDecisionCannotPartiallyPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-cd851b09-stale (EQ-2026-2796)» вже має службу. Оновіть сторінку.\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":119,\"equipment\":{\"id\":4511,\"name\":\"eqqty-cd851b09-stale\",\"inventoryNumber\":\"EQ-2026-2795\",\"kind\":\"UNIT\",\"category\":{\"id\":869,\"name\":\"eqqty-cd851b09\"}},\"storage\":{\"id\":19676,\"name\":\"eqqty-cd851b09-target-loc_1797584636935_T1\"},\"service\":{\"id\":19679,\"name\":\"eqqty-cd851b09-service-A-loc_1797584638522_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cd851b09\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:04:04.227383511Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":119,\"equipment\":{\"id\":4511,\"name\":\"eqqty-cd851b09-stale\",\"inventoryNumber\":\"EQ-2026-2795\",\"kind\":\"UNIT\",\"category\":{\"id\":869,\"name\":\"eqqty-cd851b09\"}},\"storage\":{\"id\":19676,\"name\":\"eqqty-cd851b09-target-loc_1797584636935_T1\"},\"service\":{\"id\":19679,\"name\":\"eqqty-cd851b09-service-A-loc_1797584638522_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-cd851b09\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:04:04.227384Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T09:04:04.938503998Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-019",
      "status": "PASS",
      "durationMs": 34831,
      "executedAt": "2026-12-18T11:04:55",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-019] transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Same-location ownership snapshots",
          "content": "{\"afterOwnerChange\":{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"service\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]},\"AAssets\":{\"content\":[{\"id\":4520,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2804\",\"serialNumber\":null,\"name\":\"eqqty-ff036a3c-owner-control\",\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"BAssets\":{\"content\":[{\"id\":4519,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"name\":\"eqqty-ff036a3c-owner-moved\",\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"before\":{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]}}"
        },
        {
          "name": "Sent ownership transfer",
          "content": "{\"id\":34195,\"supplierInvoiceId\":null,\"version\":0,\"type\":\"EQUIPMENT\",\"state\":\"CREATED\",\"description\":\"eqqty-ff036a3c ownership transfer\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"currentAssignee\":null,\"id\":4519,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2803\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"name\":\"eqqty-ff036a3c-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"IN_TRANSIT\",\"status\":\"IN_TRANSIT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"}}],\"sender\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"parentId\":19687},\"recipient\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"SERVICE\",\"EQUIPMENT\"],\"parentId\":19688},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-18\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-18T09:04:48.051647667Z\",\"updatedAt\":\"2026-12-18T09:04:48.051647667Z\"}"
        },
        {
          "name": "Transfer receipt attempt",
          "content": "attempt=0, version=0, status=200, response={\"id\":34195,\"supplierInvoiceId\":null,\"version\":1,\"type\":\"EQUIPMENT\",\"state\":\"FINISHED\",\"description\":\"eqqty-ff036a3c ownership transfer eqqty-ff036a3c\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"currentAssignee\":null,\"id\":4519,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2803\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"name\":\"eqqty-ff036a3c-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"ISSUED\",\"status\":\"AVAILABLE\",\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"}}],\"sender\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"parentId\":19687},\"recipient\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"SERVICE\",\"EQUIPMENT\"],\"parentId\":19688},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-18\",\"receivedAt\":\"2026-12-18T09:04:49.936592329Z\",\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-18T09:04:48.051648Z\",\"updatedAt\":\"2026-12-18T09:04:49.943714220Z\"}"
        },
        {
          "name": "Received transfer",
          "content": "{\"id\":34195,\"supplierInvoiceId\":null,\"version\":1,\"type\":\"EQUIPMENT\",\"state\":\"FINISHED\",\"description\":\"eqqty-ff036a3c ownership transfer eqqty-ff036a3c\",\"invoiceNumber\":null,\"items\":[],\"equipmentItems\":[{\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"currentAssignee\":null,\"id\":4519,\"imagePath\":null,\"inventoryNumber\":\"EQ-2026-2803\",\"kind\":\"UNIT\",\"kit\":null,\"kitId\":null,\"kitItemName\":null,\"lastRejection\":null,\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"name\":\"eqqty-ff036a3c-owner-moved\",\"nonSeries\":false,\"parameters\":{},\"provider\":\"GOVERNMENT\",\"responsiblePerson\":null,\"route\":null,\"serialNumber\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"serviceRequest\":null,\"state\":\"ISSUED\",\"status\":\"AVAILABLE\",\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"}}],\"sender\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"EQUIPMENT\"],\"parentId\":19687},\"recipient\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\",\"kind\":\"LOCATION\",\"features\":[\"RELOCATIONS\",\"SERVICE\",\"EQUIPMENT\"],\"parentId\":19688},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"documents\":null,\"date\":\"2026-12-18\",\"receivedAt\":\"2026-12-18T09:04:49.936592329Z\",\"canGenerateInvoice\":true,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-12-18T09:04:48.051648Z\",\"updatedAt\":\"2026-12-18T09:04:49.943714220Z\"}"
        },
        {
          "name": "Transfer ownership snapshots",
          "content": "{\"before\":{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]},\"afterReceipt\":{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"route\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]},\"afterOwnerChange\":{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"route\":null,\"service\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]},\"AAssets\":{\"content\":[{\"id\":4520,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2804\",\"serialNumber\":null,\"name\":\"eqqty-ff036a3c-owner-control\",\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}},\"BAssets\":{\"content\":[{\"id\":4519,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"name\":\"eqqty-ff036a3c-owner-moved\",\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"group\":\"STOCK\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"actorId\":\"42846ccc-a926-48d4-9313-54e312883f4c\",\"locationId\":19691,\"expectedGranted\":true,\"effective\":{\"equipment.update\":true}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"service\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "Немає доступу до цього майна"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19688,\"name\":\"eqqty-ff036a3c-target-loc_1797584658020_T1\"},\"route\":null,\"service\":{\"id\":19691,\"name\":\"eqqty-ff036a3c-service-A-loc_1797584659721_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4519,\"name\":\"eqqty-ff036a3c-owner-moved\",\"modelId\":2615,\"modelName\":\"eqqty-ff036a3c-owner-moved\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2803\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":871,\"name\":\"eqqty-ff036a3c\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"route\":null,\"service\":{\"id\":19692,\"name\":\"eqqty-ff036a3c-service-B-loc_1797584660150_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff036a3c description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "Немає доступу до цього майна"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-009",
      "status": "PASS",
      "durationMs": 24633,
      "executedAt": "2026-12-18T11:05:44",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-009] bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-009 — private hidden count and opacity",
          "path": "screenshots/independent-r2/8e712fba-b9bf-4b48-aedc-949ee313e9be-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-009 — bulk claim confirmation",
          "path": "screenshots/independent-r2/487d6e3b-f2ec-4867-a0bc-9baf4e0807a9-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-009 - final state",
          "path": "screenshots/independent-r2/cc4629dd-2ac4-4a25-af9f-677b03a6e794-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 30424,
      "executedAt": "2026-12-18T11:06:34",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 — private not mine",
          "path": "screenshots/independent-r2/620a5b08-ada6-47f4-91b4-2ed935886089-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 — claim confirmation",
          "path": "screenshots/independent-r2/31fd66eb-1973-46b6-a356-5359d00ffc82-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 - final state",
          "path": "screenshots/independent-r2/7292b117-47ab-46eb-924c-8db1c270e252-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-008",
      "status": "PASS",
      "durationMs": 21087,
      "executedAt": "2026-12-18T11:07:14",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-008] freeFiltersSearchLocationCategoryAndResetShowExactIds",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-008 — combined location and category",
          "path": "screenshots/independent-r2/d5bf25bc-8604-4ae2-90e8-45a51c29672e-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-008 — search after reset",
          "path": "screenshots/independent-r2/e1fb568c-1280-4b0d-9c7e-9747bee3d329-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-008 - final state",
          "path": "screenshots/independent-r2/cadfe6f3-1a9d-4a8c-b3f4-61baf35e755a-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-014",
      "status": "FAIL",
      "durationMs": 63687,
      "executedAt": "2026-12-18T11:08:36",
      "errorMessage": "ПОЧАТКОВЕ UI-СПОСТЕРЕЖЕННЯ: порожній дзвіночок за 20 с. Для висновку вікно уточнено до 45 с (два UI poll по 15 с плюс асинхронна доставка), додано фактичний subscribedToNotifications, відповіді polling і діагностичний pull лише після невдалої UI-перевірки. Остаточний висновок — bell-r1.\n\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:405)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:406)",
      "name": "[TC-EQU-SREQ-UI-014] realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-014 — actual notification inbox before decisions",
          "path": "screenshots/independent-r2/bde31388-9efc-45c2-8707-3c8ac50141ae-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 — colleague inbox after decisions",
          "path": "screenshots/independent-r2/1f40f840-116e-4875-b762-26be4bb5230c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 - failure",
          "path": "screenshots/independent-r2/6cb0eaa3-9e8f-44e0-821a-2902c84390fa-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Bell dependency evidence",
          "content": "firstDelivered=false, secondDelivered=false, decisions persisted=ACCEPTED; missing delivery blocks real navigation/invalidation checks"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":120,\"equipment\":{\"id\":4545,\"name\":\"eqqty-4bebd79a-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2829\",\"kind\":\"UNIT\",\"category\":{\"id\":884,\"name\":\"eqqty-4bebd79a\"}},\"storage\":{\"id\":19760,\"name\":\"eqqty-4bebd79a-target-loc_1797584849880_T1\"},\"service\":{\"id\":19763,\"name\":\"eqqty-4bebd79a-service-A-loc_1797584851704_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-4bebd79a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:08:06.285840825Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":121,\"equipment\":{\"id\":4546,\"name\":\"eqqty-4bebd79a-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2830\",\"kind\":\"UNIT\",\"category\":{\"id\":884,\"name\":\"eqqty-4bebd79a\"}},\"storage\":{\"id\":19760,\"name\":\"eqqty-4bebd79a-target-loc_1797584849880_T1\"},\"service\":{\"id\":19763,\"name\":\"eqqty-4bebd79a-service-A-loc_1797584851704_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-4bebd79a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:08:06.701791476Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":120,\"equipment\":{\"id\":4545,\"name\":\"eqqty-4bebd79a-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2829\",\"kind\":\"UNIT\",\"category\":{\"id\":884,\"name\":\"eqqty-4bebd79a\"}},\"storage\":{\"id\":19760,\"name\":\"eqqty-4bebd79a-target-loc_1797584849880_T1\"},\"service\":{\"id\":19763,\"name\":\"eqqty-4bebd79a-service-A-loc_1797584851704_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-4bebd79a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:08:06.285841Z\",\"decidedBy\":\"autotest-permission-9d01685fbdf2\",\"decidedAt\":\"2026-12-18T09:08:30.672936409Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},{\"id\":121,\"equipment\":{\"id\":4546,\"name\":\"eqqty-4bebd79a-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2830\",\"kind\":\"UNIT\",\"category\":{\"id\":884,\"name\":\"eqqty-4bebd79a\"}},\"storage\":{\"id\":19760,\"name\":\"eqqty-4bebd79a-target-loc_1797584849880_T1\"},\"service\":{\"id\":19763,\"name\":\"eqqty-4bebd79a-service-A-loc_1797584851704_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-4bebd79a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:08:06.701791Z\",\"decidedBy\":\"autotest-permission-9d01685fbdf2\",\"decidedAt\":\"2026-12-18T09:08:30.686848592Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-011",
      "status": "PASS",
      "durationMs": 15754,
      "executedAt": "2026-12-18T11:09:14",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-011] rejectInRequestOpensCorrectRequestAndPersistsReason",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-011 — request opened by row action",
          "path": "screenshots/independent-r2/bc028a8f-c7d5-417e-b760-dec10766da7d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-011 - final state",
          "path": "screenshots/independent-r2/f1fa1025-17b9-4e30-9c21-bba33f4ca3cf-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":122,\"equipment\":{\"id\":4551,\"name\":\"eqqty-183ff832-reject-navigation\",\"inventoryNumber\":\"EQ-2026-2835\",\"kind\":\"UNIT\",\"category\":{\"id\":891,\"name\":\"eqqty-183ff832\"}},\"storage\":{\"id\":19802,\"name\":\"eqqty-183ff832-target-loc_1797584936550_T1\"},\"service\":{\"id\":19805,\"name\":\"eqqty-183ff832-service-A-loc_1797584938090_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-183ff832\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:09:00.995390476Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-012",
      "status": "PASS",
      "durationMs": 30926,
      "executedAt": "2026-12-18T11:10:00",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-012] serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-012 — own and marked model filter",
          "path": "screenshots/independent-r2/c5238df9-702a-4a24-b650-e66c559d0cde-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-012 - final state",
          "path": "screenshots/independent-r2/15e7b2ae-9fef-4fd3-bedf-0b89d6ee3cab-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4554,\"name\":\"eqqty-798d25f6-assets-own\",\"modelId\":2649,\"modelName\":\"eqqty-798d25f6-assets-own\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2838\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":894,\"name\":\"eqqty-798d25f6\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19827,\"name\":\"eqqty-798d25f6-service-A-loc_1797584969032_T1\"},\"route\":null,\"service\":{\"id\":19827,\"name\":\"eqqty-798d25f6-service-A-loc_1797584969032_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-798d25f6 description\",\"assignments\":[]}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[95], services=[19499, 19500], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6057754b, locations=[19495, 19496, 19497, 19498], deleted equipment=[4450, 4449, 4448], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19541, 19542], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-93c93105, locations=[19537, 19538, 19539, 19540], deleted equipment=[4467, 4466], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[83], services=[19457, 19458], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b5759d07, locations=[19453, 19454, 19455, 19456], deleted equipment=[4429], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[80, 81, 82], services=[19451, 19452], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8f039639, locations=[19447, 19448, 19449, 19450], deleted equipment=[4427, 4428], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[122], services=[19805, 19806], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-183ff832, locations=[19801, 19802, 19803, 19804], deleted equipment=[4551, 4552], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19716, 19717], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c79fea7e, locations=[19709, 19710, 19713, 19715], deleted equipment=[4529, 4527, 4528], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19571, 19572], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-e28db2ea, locations=[19567, 19568, 19569, 19570], deleted equipment=[4476, 4477], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[77, 78, 79], services=[19439, 19440], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-bab1ca45, locations=[19435, 19436, 19437, 19438], deleted equipment=[4421, 4422, 4423], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19511, 19512], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f6aa85ce, locations=[19507, 19508, 19509, 19510], deleted equipment=[4455, 4456], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19827, 19828], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-798d25f6, locations=[19819, 19821, 19822, 19824], deleted equipment=[4558, 4556, 4557], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19445, 19446], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-35b1d9aa, locations=[19441, 19442, 19443, 19444], deleted equipment=[4425, 4424, 4426], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[119], services=[19679, 19680], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-cd851b09, locations=[19675, 19676, 19677, 19678], deleted equipment=[4511, 4512], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19607, 19608], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ee1808e5, locations=[19603, 19604, 19605, 19606], deleted equipment=[4483, 4484], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19751, 19752], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-211c7abf, locations=[19747, 19748, 19749, 19750], deleted equipment=[4536, 4534, 4535], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19691, 19692], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ff036a3c, locations=[19687, 19688, 19689, 19690], deleted equipment=[4520], retained retired history=[4519], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[86, 87], services=[19475, 19476], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-cd74c6dd, locations=[19471, 19472, 19473, 19474], deleted equipment=[4437, 4438], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19559, 19560], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-81ce39cf, locations=[19555, 19556, 19557, 19558], deleted equipment=[4470, 4472, 4471], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[91, 90], services=[19491, 19493], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-5b404232, locations=[19483, 19484, 19486, 19488], deleted equipment=[4441, 4442, 4446], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19625, 19626], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f300c1b2, locations=[19619, 19620, 19621, 19623], deleted equipment=[4487, 4488], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[120, 121], services=[19763, 19764], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-4bebd79a, locations=[19759, 19760, 19761, 19762], deleted equipment=[4545, 4546], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[111], services=[19650, 19651], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f8b6e1ec, locations=[19645, 19646, 19647, 19648], deleted equipment=[4498, 4499], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[84, 85], services=[19469, 19470], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7c4c7e94, locations=[19463, 19464, 19465, 19467], deleted equipment=[4430, 4431], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[107], services=[19583, 19584], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7a5f8758, locations=[19579, 19580, 19581, 19582], deleted equipment=[4480], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19733, 19734], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f2827fe3, locations=[19729, 19730, 19731, 19732], deleted equipment=[4531, 4532], retained retired history=[], errors=0"
    }
  ]
}
```

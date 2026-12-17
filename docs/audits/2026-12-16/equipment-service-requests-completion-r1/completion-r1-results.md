# Execution evidence

```json
{
  "label": "completion-r1",
  "source": "target\\equipment-service-requests-completion-r1",
  "totals": {
    "ignored": "0",
    "total": "13",
    "passed": "7",
    "failed": "6",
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
      "durationMs": 72403,
      "executedAt": "2026-12-16T15:53:48",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[request=34, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=35, role=DYNAMIC_LOCATION_OWNER, event=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-016] acceptAndRejectNotifyLocationAndPreserveSiblingRequests",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":34,\"equipment\":{\"id\":3984,\"name\":\"eqqty-63b58db3-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2327\",\"kind\":\"UNIT\",\"category\":{\"id\":611,\"name\":\"eqqty-63b58db3\"}},\"storage\":{\"id\":17797,\"name\":\"eqqty-63b58db3-target-loc_1797429153968_T1\"},\"service\":{\"id\":17800,\"name\":\"eqqty-63b58db3-service-A-loc_1797429155677_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-63b58db3\",\"reason\":null,\"createdBy\":\"autotest-permission-b9da2e2f2741\",\"createdAt\":\"2026-12-16T13:53:09.105763681Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":35,\"equipment\":{\"id\":3985,\"name\":\"eqqty-63b58db3-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2328\",\"kind\":\"UNIT\",\"category\":{\"id\":611,\"name\":\"eqqty-63b58db3\"}},\"storage\":{\"id\":17797,\"name\":\"eqqty-63b58db3-target-loc_1797429153968_T1\"},\"service\":{\"id\":17800,\"name\":\"eqqty-63b58db3-service-A-loc_1797429155677_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-63b58db3\",\"reason\":null,\"createdBy\":\"autotest-permission-b9da2e2f2741\",\"createdAt\":\"2026-12-16T13:53:09.604736367Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":36,\"equipment\":{\"id\":3986,\"name\":\"eqqty-63b58db3-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2329\",\"kind\":\"UNIT\",\"category\":{\"id\":611,\"name\":\"eqqty-63b58db3\"}},\"storage\":{\"id\":17797,\"name\":\"eqqty-63b58db3-target-loc_1797429153968_T1\"},\"service\":{\"id\":17800,\"name\":\"eqqty-63b58db3-service-A-loc_1797429155677_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-63b58db3\",\"reason\":null,\"createdBy\":\"autotest-permission-b9da2e2f2741\",\"createdAt\":\"2026-12-16T13:53:10.011768686Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — drain initial request deliveries",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":34,\"equipment\":{\"id\":3984,\"name\":\"eqqty-63b58db3-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2327\",\"kind\":\"UNIT\",\"category\":{\"id\":611,\"name\":\"eqqty-63b58db3\"}},\"storage\":{\"id\":17797,\"name\":\"eqqty-63b58db3-target-loc_1797429153968_T1\"},\"service\":{\"id\":17800,\"name\":\"eqqty-63b58db3-service-A-loc_1797429155677_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-63b58db3\",\"reason\":null,\"createdBy\":\"autotest-permission-b9da2e2f2741\",\"createdAt\":\"2026-12-16T13:53:09.105764Z\",\"decidedBy\":\"autotest-permission-c5c5032c28f3\",\"decidedAt\":\"2026-12-16T13:53:13.457980807Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — accepted",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":35,\"equipment\":{\"id\":3985,\"name\":\"eqqty-63b58db3-decision-notifications\",\"inventoryNumber\":\"EQ-2026-2328\",\"kind\":\"UNIT\",\"category\":{\"id\":611,\"name\":\"eqqty-63b58db3\"}},\"storage\":{\"id\":17797,\"name\":\"eqqty-63b58db3-target-loc_1797429153968_T1\"},\"service\":{\"id\":17800,\"name\":\"eqqty-63b58db3-service-A-loc_1797429155677_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-63b58db3\",\"reason\":\"not our service\",\"createdBy\":\"autotest-permission-b9da2e2f2741\",\"createdAt\":\"2026-12-16T13:53:09.604736Z\",\"decidedBy\":\"autotest-permission-c5c5032c28f3\",\"decidedAt\":\"2026-12-16T13:53:29.537868479Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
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
      "durationMs": 16017,
      "executedAt": "2026-12-16T15:54:27",
      "errorMessage": "[Немає доступу до цього майна] \r\nexpected: 200\r\n but was: 403",
      "name": "[TC-EQU-SREQ-API-020] administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by marking service",
          "content": "Немає доступу до цього майна"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-015",
      "status": "FAIL",
      "durationMs": 69539,
      "executedAt": "2026-12-16T15:55:59",
      "errorMessage": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 2 --\r\n[request=37, role=DYNAMIC_GLOBAL_ACTOR, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 3 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)\r\n-- failure 4 --\r\n[request=37, role=ORDER_SOURCE_KEEPER, event=скасувала запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-015] cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":37,\"equipment\":{\"id\":4004,\"name\":\"eqqty-83f00347-cancel-notifications\",\"inventoryNumber\":\"EQ-2026-2347\",\"kind\":\"UNIT\",\"category\":{\"id\":616,\"name\":\"eqqty-83f00347\"}},\"storage\":{\"id\":17821,\"name\":\"eqqty-83f00347-target-loc_1797429287477_T1\"},\"service\":{\"id\":17824,\"name\":\"eqqty-83f00347-service-A-loc_1797429289259_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-83f00347\",\"reason\":null,\"createdBy\":\"autotest-permission-0d1f7181250c\",\"createdAt\":\"2026-12-16T13:55:26.830921613Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — new",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[],\"ORDER_ISOLATED_GATHERER\":[]}"
        },
        {
          "name": "Notification observation — cancelled",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[],\"ORDER_ISOLATED_GATHERER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-018",
      "status": "FAIL",
      "durationMs": 45727,
      "executedAt": "2026-12-16T15:57:08",
      "errorMessage": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[request=38, role=DYNAMIC_LOCATION_OWNER, event=прийняла] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:47)",
      "name": "[TC-EQU-SREQ-API-018] claimFromRequestNotifiesLocationWithoutAffectingSibling",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":38,\"equipment\":{\"id\":4005,\"name\":\"eqqty-3c7f959c-claim-notification\",\"inventoryNumber\":\"EQ-2026-2348\",\"kind\":\"UNIT\",\"category\":{\"id\":618,\"name\":\"eqqty-3c7f959c\"}},\"storage\":{\"id\":17831,\"name\":\"eqqty-3c7f959c-target-loc_1797429381176_T1\"},\"service\":{\"id\":17834,\"name\":\"eqqty-3c7f959c-service-A-loc_1797429382432_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-3c7f959c\",\"reason\":null,\"createdBy\":\"autotest-permission-493edd72b8b0\",\"createdAt\":\"2026-12-16T13:56:48.237022437Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":39,\"equipment\":{\"id\":4006,\"name\":\"eqqty-3c7f959c-claim-notification\",\"inventoryNumber\":\"EQ-2026-2349\",\"kind\":\"UNIT\",\"category\":{\"id\":618,\"name\":\"eqqty-3c7f959c\"}},\"storage\":{\"id\":17831,\"name\":\"eqqty-3c7f959c-target-loc_1797429381176_T1\"},\"service\":{\"id\":17834,\"name\":\"eqqty-3c7f959c-service-A-loc_1797429382432_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-3c7f959c\",\"reason\":null,\"createdBy\":\"autotest-permission-493edd72b8b0\",\"createdAt\":\"2026-12-16T13:56:48.574352944Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Notification observation — initial requests",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        },
        {
          "name": "Notification observation — claim from request",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-017",
      "status": "PASS",
      "durationMs": 53713,
      "executedAt": "2026-12-16T15:58:26",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-017] directHideRestoreClaimAndUnmarkCreateNoNotifications",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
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
          "name": "Notification observation — silent unmark",
          "content": "{\"DYNAMIC_LOCATION_OWNER\":[],\"DYNAMIC_GLOBAL_ACTOR\":[],\"ORDER_SOURCE_KEEPER\":[]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-021",
      "status": "PASS",
      "durationMs": 7758,
      "executedAt": "2026-12-16T15:58:57",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-021] mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-009",
      "status": "PASS",
      "durationMs": 18934,
      "executedAt": "2026-12-16T15:59:31",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-009] bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-009 — private hidden count and opacity",
          "path": "screenshots/completion-r1/9d25593c-7e32-4b46-9f43-63bfc8e38950-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-009 — bulk claim confirmation",
          "path": "screenshots/completion-r1/7a4770a4-2306-4352-8e26-0c47c7f3b087-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-009 - final state",
          "path": "screenshots/completion-r1/8e07cc36-8f29-4e7f-b39a-192e54de2694-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-013",
      "status": "FAIL",
      "durationMs": 13197,
      "executedAt": "2026-12-16T15:59:59",
      "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByText(\"Запит на позначку №40\")",
      "name": "[TC-EQU-SREQ-UI-013] dashboardNewRequestCounterNavigationAndAttentionCards",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-013 — request counter and attention block",
          "path": "screenshots/completion-r1/2a94d8d0-3ac2-4f93-9f4d-d3af8b8c51e5-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-013 - failure",
          "path": "screenshots/completion-r1/5a021d02-d457-464a-8894-9d816f28e478-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":40,\"equipment\":{\"id\":4014,\"name\":\"eqqty-330a9c1d-attention\",\"inventoryNumber\":\"EQ-2026-2357\",\"kind\":\"UNIT\",\"category\":{\"id\":622,\"name\":\"eqqty-330a9c1d\"}},\"storage\":{\"id\":17855,\"name\":\"eqqty-330a9c1d-target-loc_1797429584414_T1\"},\"service\":{\"id\":17858,\"name\":\"eqqty-330a9c1d-service-A-loc_1797429585767_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-330a9c1d\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:59:48.633532485Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":41,\"equipment\":{\"id\":4015,\"name\":\"eqqty-330a9c1d-attention\",\"inventoryNumber\":\"EQ-2026-2358\",\"kind\":\"UNIT\",\"category\":{\"id\":622,\"name\":\"eqqty-330a9c1d\"}},\"storage\":{\"id\":17855,\"name\":\"eqqty-330a9c1d-target-loc_1797429584414_T1\"},\"service\":{\"id\":17858,\"name\":\"eqqty-330a9c1d-service-A-loc_1797429585767_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-330a9c1d\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:59:49.060473523Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-008",
      "status": "PASS",
      "durationMs": 16697,
      "executedAt": "2026-12-16T16:00:30",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-008] freeFiltersSearchLocationCategoryAndResetShowExactIds",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-008 — combined location and category",
          "path": "screenshots/completion-r1/c3d1e0e5-cae4-45e4-8709-f6d05540364c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-008 — search after reset",
          "path": "screenshots/completion-r1/23a79d04-1f3a-401a-8f0f-a9fdfdfe853c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-008 - final state",
          "path": "screenshots/completion-r1/aa54d7fb-2d9e-477a-bd4e-1d5747632841-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-014",
      "status": "FAIL",
      "durationMs": 44301,
      "executedAt": "2026-12-16T16:01:29",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:293)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:294)",
      "name": "[TC-EQU-SREQ-UI-014] realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-014 — actual notification inbox before decisions",
          "path": "screenshots/completion-r1/04571805-9ae9-4c18-b42b-d5a148f48084-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 — colleague inbox after decisions",
          "path": "screenshots/completion-r1/b133ce0d-f41e-489f-bb4a-54573264b76d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-014 - failure",
          "path": "screenshots/completion-r1/c089a671-3f5a-4853-93f7-0d6b8ca4df1c-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Bell dependency evidence",
          "content": "firstDelivered=false, secondDelivered=false, decisions persisted=ACCEPTED; missing delivery blocks real navigation/invalidation checks"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":42,\"equipment\":{\"id\":4021,\"name\":\"eqqty-0ed30969-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2364\",\"kind\":\"UNIT\",\"category\":{\"id\":626,\"name\":\"eqqty-0ed30969\"}},\"storage\":{\"id\":17873,\"name\":\"eqqty-0ed30969-target-loc_1797429643980_T1\"},\"service\":{\"id\":17876,\"name\":\"eqqty-0ed30969-service-A-loc_1797429645047_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-0ed30969\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:01:03.210778646Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":43,\"equipment\":{\"id\":4022,\"name\":\"eqqty-0ed30969-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2365\",\"kind\":\"UNIT\",\"category\":{\"id\":626,\"name\":\"eqqty-0ed30969\"}},\"storage\":{\"id\":17873,\"name\":\"eqqty-0ed30969-target-loc_1797429643980_T1\"},\"service\":{\"id\":17876,\"name\":\"eqqty-0ed30969-service-A-loc_1797429645047_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-0ed30969\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:01:03.460946787Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":42,\"equipment\":{\"id\":4021,\"name\":\"eqqty-0ed30969-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2364\",\"kind\":\"UNIT\",\"category\":{\"id\":626,\"name\":\"eqqty-0ed30969\"}},\"storage\":{\"id\":17873,\"name\":\"eqqty-0ed30969-target-loc_1797429643980_T1\"},\"service\":{\"id\":17876,\"name\":\"eqqty-0ed30969-service-A-loc_1797429645047_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-0ed30969\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:01:03.210779Z\",\"decidedBy\":\"autotest-permission-de40b4111472\",\"decidedAt\":\"2026-12-16T14:01:26.634464155Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},{\"id\":43,\"equipment\":{\"id\":4022,\"name\":\"eqqty-0ed30969-bell-navigation\",\"inventoryNumber\":\"EQ-2026-2365\",\"kind\":\"UNIT\",\"category\":{\"id\":626,\"name\":\"eqqty-0ed30969\"}},\"storage\":{\"id\":17873,\"name\":\"eqqty-0ed30969-target-loc_1797429643980_T1\"},\"service\":{\"id\":17876,\"name\":\"eqqty-0ed30969-service-A-loc_1797429645047_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-0ed30969\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:01:03.460947Z\",\"decidedBy\":\"autotest-permission-de40b4111472\",\"decidedAt\":\"2026-12-16T14:01:26.651496784Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-011",
      "status": "PASS",
      "durationMs": 9465,
      "executedAt": "2026-12-16T16:01:58",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-011] rejectInRequestOpensCorrectRequestAndPersistsReason",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-011 — request opened by row action",
          "path": "screenshots/completion-r1/99349fa2-c2b1-4fdb-b4e8-804cd362f599-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-011 - final state",
          "path": "screenshots/completion-r1/a543ebb1-dc67-47fd-8177-4324bbb96f96-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":44,\"equipment\":{\"id\":4023,\"name\":\"eqqty-20d4f10a-reject-navigation\",\"inventoryNumber\":\"EQ-2026-2366\",\"kind\":\"UNIT\",\"category\":{\"id\":627,\"name\":\"eqqty-20d4f10a\"}},\"storage\":{\"id\":17879,\"name\":\"eqqty-20d4f10a-target-loc_1797429706918_T1\"},\"service\":{\"id\":17882,\"name\":\"eqqty-20d4f10a-service-A-loc_1797429708449_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-20d4f10a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:01:51.850064887Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-010",
      "status": "PASS",
      "durationMs": 20398,
      "executedAt": "2026-12-16T16:02:34",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-010] requestTabsAndBulkDecisionsPreserveIndependentStatuses",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-010 — bulk independent rejection",
          "path": "screenshots/completion-r1/114e80e8-6b98-439c-adf7-e5852a6d1448-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-010 - final state",
          "path": "screenshots/completion-r1/4acc4130-67de-4983-941f-88f39f7020f7-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":45,\"equipment\":{\"id\":4025,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2368\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:19.732223566Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":46,\"equipment\":{\"id\":4026,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2369\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:20.091476086Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":47,\"equipment\":{\"id\":4027,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2370\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:20.518881262Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":48,\"equipment\":{\"id\":4028,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2371\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:20.895710625Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":49,\"equipment\":{\"id\":4029,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2372\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:21.308032926Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":50,\"equipment\":{\"id\":4030,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2373\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:21.669632683Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":51,\"equipment\":{\"id\":4031,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2374\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:22.081396965Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":49,\"equipment\":{\"id\":4029,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2372\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-46889ba8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:21.308033Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T14:02:23.009642632Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},{\"id\":50,\"equipment\":{\"id\":4030,\"name\":\"eqqty-46889ba8-request-bulk\",\"inventoryNumber\":\"EQ-2026-2373\",\"kind\":\"UNIT\",\"category\":{\"id\":628,\"name\":\"eqqty-46889ba8\"}},\"storage\":{\"id\":17885,\"name\":\"eqqty-46889ba8-target-loc_1797429731866_T1\"},\"service\":{\"id\":17888,\"name\":\"eqqty-46889ba8-service-A-loc_1797429733275_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-46889ba8\",\"reason\":\"control rejection\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T14:02:21.669633Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T14:02:23.023401341Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-012",
      "status": "PASS",
      "durationMs": 17007,
      "executedAt": "2026-12-16T16:03:09",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-012] serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-012 — own and marked model filter",
          "path": "screenshots/completion-r1/1fe31381-9297-42e0-a6d1-b6956b370278-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-012 - final state",
          "path": "screenshots/completion-r1/183b2704-688a-4070-9fee-5670cada9d90-attachment.png"
        }
      ],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17810, 17812], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a890a3f2, locations=[17806, 17807, 17808, 17809], deleted equipment=[3997, 3996, 3998], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17864, 17865], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1ee423ef, locations=[17860, 17861, 17862, 17863], deleted equipment=[4018, 4016, 4017], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[37], services=[17824, 17825], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-83f00347, locations=[17820, 17821, 17822, 17823], deleted equipment=[4004], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[44], services=[17882, 17883], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-20d4f10a, locations=[17878, 17879, 17880, 17881], deleted equipment=[4023, 4024], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[45, 46, 47, 48, 49, 50, 51], services=[17888, 17889], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-46889ba8, locations=[17884, 17885, 17886, 17887], deleted equipment=[4025, 4026, 4027, 4028, 4029, 4030, 4031], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17846, 17847], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-0dc9c074, locations=[17842, 17843, 17844, 17845], deleted equipment=[4009, 4010], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[40, 41], services=[17858, 17859], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-330a9c1d, locations=[17854, 17855, 17856, 17857], deleted equipment=[4014, 4015], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[34, 35, 36], services=[17800, 17801], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-63b58db3, locations=[17796, 17797, 17798, 17799], deleted equipment=[3984, 3985, 3986], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[42, 43], services=[17876, 17877], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-0ed30969, locations=[17872, 17873, 17874, 17875], deleted equipment=[4021, 4022], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17894, 17895], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7151683e, locations=[17890, 17891, 17892, 17893], deleted equipment=[4035, 4033, 4034], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17840, 17841], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-96bb56f9, locations=[17836, 17837, 17838, 17839], deleted equipment=[4007, 4008], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[38, 39], services=[17834, 17835], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3c7f959c, locations=[17830, 17831, 17832, 17833], deleted equipment=[4005, 4006], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17852, 17853], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-deed0af2, locations=[17848, 17849, 17850, 17851], deleted equipment=[4013, 4011, 4012], retained retired history=[], errors=0"
    }
  ]
}
```

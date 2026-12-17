# Execution evidence

```json
{
  "runs": [
    {
      "label": "completion-r1",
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
      ]
    },
    {
      "label": "completion-r2",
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
      ]
    },
    {
      "label": "completion-r3",
      "totals": {
        "ignored": "0",
        "total": "1",
        "passed": "0",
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
          "name": "globalTeardown",
          "status": "PASS",
          "message": ""
        }
      ]
    },
    {
      "label": "completion-r4",
      "totals": {
        "ignored": "0",
        "total": "1",
        "passed": "0",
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
          "name": "globalTeardown",
          "status": "PASS",
          "message": ""
        }
      ]
    },
    {
      "label": "completion-r5",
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
      ]
    },
    {
      "label": "completion-r6",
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
      ]
    },
    {
      "label": "completion-adjacent",
      "totals": {
        "ignored": "0",
        "total": "4",
        "passed": "4",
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
      ]
    }
  ],
  "latest": {
    "TC-EQU-SREQ-API-016": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-API-020": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-API-015": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-API-018": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-API-017": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-API-021": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-009": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-013": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-008": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-014": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-011": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-010": {
      "label": "completion-r1",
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
    "TC-EQU-SREQ-UI-012": {
      "label": "completion-r1",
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
    },
    "TC-EQU-SREQ-API-019": {
      "label": "completion-r6",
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
    },
    "TC-EQU-BULK-API-001": {
      "label": "completion-adjacent",
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 22648,
      "executedAt": "2026-12-16T15:53:58",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-001] changesOnlyProviderForEverySelectedUnit",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    "TC-EQU-BULK-API-004": {
      "label": "completion-adjacent",
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 8463,
      "executedAt": "2026-12-16T15:54:21",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-004] concurrentBatchesPreserveAtomicProvider",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=397439218551600, end=397439593734900, status=200, provider=VOLUNTEER], Attempt[start=397439218537200, end=397439499230000, status=200, provider=VOLUNTEER]]"
        },
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=397440896102000, end=397441240305300, status=200, provider=VOLUNTEER], Attempt[start=397440896079000, end=397441174510000, status=200, provider=GOVERNMENT]]"
        }
      ]
    },
    "TC-EQU-BULK-API-002": {
      "label": "completion-adjacent",
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 9381,
      "executedAt": "2026-12-16T15:54:45",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-002] invalidRequestChangesNoUnits",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    "TC-EQU-BULK-API-003": {
      "label": "completion-adjacent",
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 29651,
      "executedAt": "2026-12-16T15:55:29",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-003] scopedPermissionsRejectEntireMixedSelection",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    }
  }
}
```

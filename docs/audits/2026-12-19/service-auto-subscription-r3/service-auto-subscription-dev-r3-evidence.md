# service-auto-subscription-dev-r3-evidence

```json
{
  "counts": {
    "FAIL": 3,
    "PASS": 4
  },
  "rows": [
    {
      "method": "concurrentServiceGrantsPreserveBothScopes",
      "status": "FAIL",
      "durationMs": 35525,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Automatic Запити на службу subscriptions for [20133, 20132]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:135)\n-- failure 2 --\n[Independent persisted WEB_PUSH subscriptions for [20133, 20132]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:142)"
    },
    {
      "method": "newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "status": "PASS",
      "durationMs": 43724,
      "message": ""
    },
    {
      "method": "newUserWithoutServiceRoleIsNotSubscribed",
      "status": "PASS",
      "durationMs": 16562,
      "message": ""
    },
    {
      "method": "physicalLocationHeadIsNotSubscribedToServiceRequests",
      "status": "PASS",
      "durationMs": 10509,
      "message": ""
    },
    {
      "method": "repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "status": "FAIL",
      "durationMs": 30124,
      "message": "Multiple Failures (4 failures)\n-- failure 1 --\n[Automatic Запити на службу subscriptions for [20155, 20154]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:135)\n-- failure 2 --\n[Independent persisted WEB_PUSH subscriptions for [20155, 20154]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:142)\n-- failure 3 --\n[Automatic Запити на службу subscriptions for [20155, 20154]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:135)\n-- failure 4 --\n[Independent persisted WEB_PUSH subscriptions for [20155, 20154]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:142)"
    },
    {
      "method": "serviceLocationHeadIsSubscribedOnFirstLogin",
      "status": "FAIL",
      "durationMs": 56730,
      "message": "Multiple Failures (4 failures)\n-- failure 1 --\n[Automatic Запити на службу subscriptions for [20158]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:135)\n-- failure 2 --\n[Independent persisted WEB_PUSH subscriptions for [20158]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:142)\n-- failure 3 --\n[Automatic Запити на службу subscriptions for [20159]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:135)\n-- failure 4 --\n[Independent persisted WEB_PUSH subscriptions for [20159]] \nExpecting actual:\n  []\nto contain exactly in any order:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nbut could not find the following elements:\n  [\"equipment_service_request_comment\",\n    \"equipment_service_request_accepted\",\n    \"equipment_service_request_rejected\",\n    \"equipment_service_request_cancelled\",\n    \"equipment_service_request_comment_location\",\n    \"equipment_service_request_created\"]\nat ServiceAutoSubscriptionTest.subscriptions(ServiceAutoSubscriptionTest.java:142)"
    },
    {
      "method": "getTemplatesContainsSeededCodes",
      "status": "PASS",
      "durationMs": 1665,
      "message": ""
    }
  ],
  "configurationFailures": [],
  "cleanupHooks": [
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 18186,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 31445,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 10529,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 10001,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 16361,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 16912,
      "message": ""
    }
  ],
  "cleanupReadback": [
    {
      "locations": [
        20157,
        20158,
        20159,
        20160
      ],
      "users": [
        "820e17a0-bb6a-4e82-b7dd-e6d871153e6b",
        "0e03b4b4-4f76-47e9-9675-ffc92ad50737"
      ],
      "failures": []
    },
    {
      "locations": [
        20149,
        20150,
        20151,
        20152
      ],
      "users": [
        "9b62a40a-66f3-4896-9407-0b0663b10f02"
      ],
      "failures": []
    },
    {
      "locations": [
        20145,
        20146,
        20147,
        20148
      ],
      "users": [
        "06370db6-7dbc-422b-8f05-01726abd697e",
        "67250c25-e071-40ba-9d2a-aa5de279e027"
      ],
      "failures": []
    },
    {
      "locations": [
        20153,
        20154,
        20155,
        20156
      ],
      "users": [
        "c58f4ee2-1894-4833-9b4e-ed16261ed048"
      ],
      "failures": []
    },
    {
      "locations": [
        20135,
        20136,
        20137,
        20138
      ],
      "users": [
        "974ae064-e1c0-47e8-8902-4574928a2cc9",
        "50627e18-c481-4403-b921-fceca7857be1"
      ],
      "failures": []
    },
    {
      "locations": [
        20131,
        20132,
        20133,
        20134
      ],
      "users": [
        "10d25b9a-973e-4ba0-b7f9-31213f16061b",
        "f23dd2f7-6ff9-4f1f-8bdb-4e4013b3e28f"
      ],
      "failures": []
    }
  ],
  "observations": [
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-003] physicalLocationHeadIsNotSubscribedToServiceRequests",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "9b62a40a-66f3-4896-9407-0b0663b10f02"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-003] physicalLocationHeadIsNotSubscribedToServiceRequests",
      "name": "Owned grants",
      "value": [
        {
          "id": 7596,
          "userId": "9b62a40a-66f3-4896-9407-0b0663b10f02",
          "username": "auto-sub-d2bed9a0-37c1-4e59-a3cf-770995c2b072",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20152,
            "name": "auto-sub-control-loc_1797669894471_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669893488_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:44:56.893221Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "820e17a0-bb6a-4e82-b7dd-e6d871153e6b"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7599,
          "userId": "820e17a0-bb6a-4e82-b7dd-e6d871153e6b",
          "username": "auto-sub-c8abff2f-744f-4f68-abd8-1867d3497e36",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20159,
            "name": "auto-sub-B-loc_1797669964153_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669963196_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:46:08.267345Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Automatic service subscriptions actual state DYNAMIC_GLOBAL_ACTOR",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1645
          }
        ],
        "templates": {
          "Виробничі замовлення": [
            {
              "subsystem": "Виробничі замовлення",
              "code": "delivery_task_created",
              "description": "Нове завдання на переміщення"
            },
            {
              "subsystem": "Виробничі замовлення",
              "code": "production_order_created",
              "description": "Нове виробниче замовлення"
            }
          ],
          "Залишки": [
            {
              "subsystem": "Залишки",
              "code": "stock_red",
              "description": "Ресурс повністю скінчився"
            },
            {
              "subsystem": "Залишки",
              "code": "stock_yellow",
              "description": "Низький запас ресурсу"
            }
          ],
          "Замовлення": [
            {
              "subsystem": "Замовлення",
              "code": "order_created",
              "description": "Нове замовлення"
            }
          ],
          "Запити": [
            {
              "subsystem": "Запити",
              "code": "location_request_created",
              "description": "Новий вхідний запит"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_declined",
              "description": "Запит відхилено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_not_delivered",
              "description": "Запит не доставлено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_shipped",
              "description": "Запит відправлено"
            }
          ],
          "Запити на ресурси": [
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_applied",
              "description": "Запит на ресурс прийнято"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_created",
              "description": "Новий запит на ресурс"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_rejected",
              "description": "Запит на ресурс відхилено"
            }
          ],
          "Запити на службу": [
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_accepted",
              "description": "Запит на закріплення майна прийнято"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_cancelled",
              "description": "Запит на закріплення майна скасовано"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment",
              "description": "Коментар до запиту (для служби)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment_location",
              "description": "Коментар до запиту (для локації)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_created",
              "description": "Новий запит на закріплення майна"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_rejected",
              "description": "Запит на закріплення майна відхилено"
            }
          ],
          "Запити на техкарти": [
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_applied",
              "description": "Запит на техкарту застосовано"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_created",
              "description": "Новий запит на техкарту"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_rejected",
              "description": "Запит на техкарту відхилено"
            }
          ],
          "Переміщення": [
            {
              "subsystem": "Переміщення",
              "code": "relocation_incoming",
              "description": "Нове вхідне переміщення"
            }
          ],
          "Технологічні карти": [
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_created",
              "description": "Створено нову версію"
            },
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_updated",
              "description": "Змінено поточну версію"
            }
          ]
        },
        "subscriptions": [
          {
            "templateCode": "stock_red",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "stock_yellow",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "relocation_incoming",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_created",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_declined",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_shipped",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_not_delivered",
            "storages": [
              {
                "id": 20159,
                "name": "auto-sub-B-loc_1797669964153_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "0e03b4b4-4f76-47e9-9675-ffc92ad50737"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7600,
          "userId": "0e03b4b4-4f76-47e9-9675-ffc92ad50737",
          "username": "auto-sub-7cb62ab7-03ee-45e8-a756-7cb4cf0650b6",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20158,
            "name": "auto-sub-A-loc_1797669963676_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669963196_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:46:35.342562Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "Automatic service subscriptions actual state DYNAMIC_LOCATION_OWNER",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1646
          }
        ],
        "templates": {
          "Виробничі замовлення": [
            {
              "subsystem": "Виробничі замовлення",
              "code": "delivery_task_created",
              "description": "Нове завдання на переміщення"
            },
            {
              "subsystem": "Виробничі замовлення",
              "code": "production_order_created",
              "description": "Нове виробниче замовлення"
            }
          ],
          "Залишки": [
            {
              "subsystem": "Залишки",
              "code": "stock_red",
              "description": "Ресурс повністю скінчився"
            },
            {
              "subsystem": "Залишки",
              "code": "stock_yellow",
              "description": "Низький запас ресурсу"
            }
          ],
          "Замовлення": [
            {
              "subsystem": "Замовлення",
              "code": "order_created",
              "description": "Нове замовлення"
            }
          ],
          "Запити": [
            {
              "subsystem": "Запити",
              "code": "location_request_created",
              "description": "Новий вхідний запит"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_declined",
              "description": "Запит відхилено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_not_delivered",
              "description": "Запит не доставлено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_shipped",
              "description": "Запит відправлено"
            }
          ],
          "Запити на ресурси": [
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_applied",
              "description": "Запит на ресурс прийнято"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_created",
              "description": "Новий запит на ресурс"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_rejected",
              "description": "Запит на ресурс відхилено"
            }
          ],
          "Запити на службу": [
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_accepted",
              "description": "Запит на закріплення майна прийнято"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_cancelled",
              "description": "Запит на закріплення майна скасовано"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment",
              "description": "Коментар до запиту (для служби)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment_location",
              "description": "Коментар до запиту (для локації)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_created",
              "description": "Новий запит на закріплення майна"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_rejected",
              "description": "Запит на закріплення майна відхилено"
            }
          ],
          "Запити на техкарти": [
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_applied",
              "description": "Запит на техкарту застосовано"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_created",
              "description": "Новий запит на техкарту"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_rejected",
              "description": "Запит на техкарту відхилено"
            }
          ],
          "Переміщення": [
            {
              "subsystem": "Переміщення",
              "code": "relocation_incoming",
              "description": "Нове вхідне переміщення"
            }
          ],
          "Технологічні карти": [
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_created",
              "description": "Створено нову версію"
            },
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_updated",
              "description": "Змінено поточну версію"
            }
          ]
        },
        "subscriptions": [
          {
            "templateCode": "stock_red",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "stock_yellow",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "relocation_incoming",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_created",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_declined",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_shipped",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_not_delivered",
            "storages": [
              {
                "id": 20158,
                "name": "auto-sub-A-loc_1797669963676_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceLocationHeadIsSubscribedOnFirstLogin",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "974ae064-e1c0-47e8-8902-4574928a2cc9"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7594,
          "userId": "974ae064-e1c0-47e8-8902-4574928a2cc9",
          "username": "auto-sub-914adf0e-d0a7-4ddb-874c-509febb56a4b",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20136,
            "name": "auto-sub-A-loc_1797669788737_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669788364_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:43:12.087030Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "50627e18-c481-4403-b921-fceca7857be1"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7595,
          "userId": "50627e18-c481-4403-b921-fceca7857be1",
          "username": "auto-sub-6ae00536-712b-4a09-b7c4-37afda6e2c96",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20137,
            "name": "auto-sub-B-loc_1797669789107_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669788364_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:43:22.710856Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Create requests",
      "value": [
        {
          "id": 138,
          "equipment": {
            "id": 4693,
            "name": "eqqty-2aa744c3-auto-sub-delivery",
            "inventoryNumber": "EQ-2026-2977",
            "kind": "UNIT",
            "category": {
              "id": 942,
              "name": "eqqty-2aa744c3"
            }
          },
          "storage": {
            "id": 20140,
            "name": "eqqty-2aa744c3-target-loc_1797669811197_T1"
          },
          "service": {
            "id": 20136,
            "name": "auto-sub-A-loc_1797669788737_T1"
          },
          "status": "NEW",
          "comment": "eqqty-2aa744c3",
          "reason": null,
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:43:37.178234019Z",
          "decidedBy": null,
          "decidedAt": null,
          "version": 0,
          "canCancel": true,
          "canDecide": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Notification observation — new request after first login",
      "value": {
        "DYNAMIC_LOCATION_OWNER": [
          {
            "id": 9054,
            "title": "🆕 Новий запит №138: eqqty-2aa744c3-auto-sub-delivery",
            "description": "eqqty-2aa744c3-target-loc_1797669811197_T1 просить закріпити майно за службою auto-sub-A-loc_1797669788737_T1",
            "link": "/equipment/service/requests?request=138&storageId=20136",
            "params": {
              "storage_name": "eqqty-2aa744c3-target-loc_1797669811197_T1",
              "request_id": "138",
              "template_code": "equipment_service_request_created"
            },
            "createdAt": "2026-12-19T08:43:37.258078Z"
          }
        ],
        "DYNAMIC_GLOBAL_ACTOR": []
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "c58f4ee2-1894-4833-9b4e-ed16261ed048"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Owned grants",
      "value": [
        {
          "id": 7597,
          "userId": "c58f4ee2-1894-4833-9b4e-ed16261ed048",
          "username": "auto-sub-ee6a4183-8548-446f-a106-5395da924b98",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20154,
            "name": "auto-sub-A-loc_1797669915664_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669915330_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:45:18.800569Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Owned grants",
      "value": [
        {
          "id": 7598,
          "userId": "c58f4ee2-1894-4833-9b4e-ed16261ed048",
          "username": "auto-sub-ee6a4183-8548-446f-a106-5395da924b98",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20155,
            "name": "auto-sub-B-loc_1797669915996_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669915330_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:45:20.589773Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        },
        {
          "id": 7597,
          "userId": "c58f4ee2-1894-4833-9b4e-ed16261ed048",
          "username": "auto-sub-ee6a4183-8548-446f-a106-5395da924b98",
          "role": {
            "id": 3,
            "name": "Керівник локації",
            "notes": null
          },
          "permissionKey": null,
          "name": "Керівник локації",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20154,
            "name": "auto-sub-A-loc_1797669915664_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797669915330_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:45:18.800569Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Automatic service subscriptions actual state DYNAMIC_LOCATION_OWNER",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1644
          }
        ],
        "templates": {
          "Виробничі замовлення": [
            {
              "subsystem": "Виробничі замовлення",
              "code": "delivery_task_created",
              "description": "Нове завдання на переміщення"
            },
            {
              "subsystem": "Виробничі замовлення",
              "code": "production_order_created",
              "description": "Нове виробниче замовлення"
            }
          ],
          "Залишки": [
            {
              "subsystem": "Залишки",
              "code": "stock_red",
              "description": "Ресурс повністю скінчився"
            },
            {
              "subsystem": "Залишки",
              "code": "stock_yellow",
              "description": "Низький запас ресурсу"
            }
          ],
          "Замовлення": [
            {
              "subsystem": "Замовлення",
              "code": "order_created",
              "description": "Нове замовлення"
            }
          ],
          "Запити": [
            {
              "subsystem": "Запити",
              "code": "location_request_created",
              "description": "Новий вхідний запит"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_declined",
              "description": "Запит відхилено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_not_delivered",
              "description": "Запит не доставлено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_shipped",
              "description": "Запит відправлено"
            }
          ],
          "Запити на ресурси": [
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_applied",
              "description": "Запит на ресурс прийнято"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_created",
              "description": "Новий запит на ресурс"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_rejected",
              "description": "Запит на ресурс відхилено"
            }
          ],
          "Запити на службу": [
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_accepted",
              "description": "Запит на закріплення майна прийнято"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_cancelled",
              "description": "Запит на закріплення майна скасовано"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment",
              "description": "Коментар до запиту (для служби)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment_location",
              "description": "Коментар до запиту (для локації)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_created",
              "description": "Новий запит на закріплення майна"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_rejected",
              "description": "Запит на закріплення майна відхилено"
            }
          ],
          "Запити на техкарти": [
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_applied",
              "description": "Запит на техкарту застосовано"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_created",
              "description": "Новий запит на техкарту"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_rejected",
              "description": "Запит на техкарту відхилено"
            }
          ],
          "Переміщення": [
            {
              "subsystem": "Переміщення",
              "code": "relocation_incoming",
              "description": "Нове вхідне переміщення"
            }
          ],
          "Технологічні карти": [
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_created",
              "description": "Створено нову версію"
            },
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_updated",
              "description": "Змінено поточну версію"
            }
          ]
        },
        "subscriptions": [
          {
            "templateCode": "stock_red",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "stock_yellow",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "relocation_incoming",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_created",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_declined",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_shipped",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_not_delivered",
            "storages": [
              {
                "id": 20155,
                "name": "auto-sub-B-loc_1797669915996_T1",
                "notes": null
              },
              {
                "id": 20154,
                "name": "auto-sub-A-loc_1797669915664_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-002] newUserWithoutServiceRoleIsNotSubscribed",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "67250c25-e071-40ba-9d2a-aa5de279e027"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-005] concurrentServiceGrantsPreserveBothScopes",
      "name": "Concurrent role grant timings and responses",
      "value": [
        {
          "status": 200,
          "body": "[{\"id\":7592,\"userId\":\"f23dd2f7-6ff9-4f1f-8bdb-4e4013b3e28f\",\"username\":\"autotest-permission-03fcd73794b8\",\"role\":{\"id\":3,\"name\":\"Керівник локації\"},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":20132,\"name\":\"auto-sub-A-loc_1797669733287_T1\"},\"storageKinds\":null,\"storagePath\":\"auto-sub-parent-loc_1797669720320_T1\",\"coveredCount\":1,\"comment\":\"Owned auto-sub concurrent grant\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-19T08:42:31.501576357Z\",\"revokedAt\":null,\"revokedBy\":null}]",
          "storageId": 20132,
          "finishedNs": 637935535226100,
          "startedNs": 637935007081000
        },
        {
          "status": 200,
          "body": "[{\"id\":7593,\"userId\":\"f23dd2f7-6ff9-4f1f-8bdb-4e4013b3e28f\",\"username\":\"autotest-permission-03fcd73794b8\",\"role\":{\"id\":3,\"name\":\"Керівник локації\"},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":20133,\"name\":\"auto-sub-B-loc_1797669733730_T1\"},\"storageKinds\":null,\"storagePath\":\"auto-sub-parent-loc_1797669720320_T1\",\"coveredCount\":1,\"comment\":\"Owned auto-sub concurrent grant\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-19T08:42:31.586066189Z\",\"revokedAt\":null,\"revokedBy\":null}]",
          "storageId": 20133,
          "finishedNs": 637935586743200,
          "startedNs": 637935007088700
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-005] concurrentServiceGrantsPreserveBothScopes",
      "name": "Automatic service subscriptions actual state DYNAMIC_LOCATION_OWNER",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1638
          }
        ],
        "templates": {
          "Виробничі замовлення": [
            {
              "subsystem": "Виробничі замовлення",
              "code": "delivery_task_created",
              "description": "Нове завдання на переміщення"
            },
            {
              "subsystem": "Виробничі замовлення",
              "code": "production_order_created",
              "description": "Нове виробниче замовлення"
            }
          ],
          "Залишки": [
            {
              "subsystem": "Залишки",
              "code": "stock_red",
              "description": "Ресурс повністю скінчився"
            },
            {
              "subsystem": "Залишки",
              "code": "stock_yellow",
              "description": "Низький запас ресурсу"
            }
          ],
          "Замовлення": [
            {
              "subsystem": "Замовлення",
              "code": "order_created",
              "description": "Нове замовлення"
            }
          ],
          "Запити": [
            {
              "subsystem": "Запити",
              "code": "location_request_created",
              "description": "Новий вхідний запит"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_declined",
              "description": "Запит відхилено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_not_delivered",
              "description": "Запит не доставлено"
            },
            {
              "subsystem": "Запити",
              "code": "location_request_shipped",
              "description": "Запит відправлено"
            }
          ],
          "Запити на ресурси": [
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_applied",
              "description": "Запит на ресурс прийнято"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_created",
              "description": "Новий запит на ресурс"
            },
            {
              "subsystem": "Запити на ресурси",
              "code": "resource_change_request_rejected",
              "description": "Запит на ресурс відхилено"
            }
          ],
          "Запити на службу": [
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_accepted",
              "description": "Запит на закріплення майна прийнято"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_cancelled",
              "description": "Запит на закріплення майна скасовано"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment",
              "description": "Коментар до запиту (для служби)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_comment_location",
              "description": "Коментар до запиту (для локації)"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_created",
              "description": "Новий запит на закріплення майна"
            },
            {
              "subsystem": "Запити на службу",
              "code": "equipment_service_request_rejected",
              "description": "Запит на закріплення майна відхилено"
            }
          ],
          "Запити на техкарти": [
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_applied",
              "description": "Запит на техкарту застосовано"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_created",
              "description": "Новий запит на техкарту"
            },
            {
              "subsystem": "Запити на техкарти",
              "code": "tech_map_change_request_rejected",
              "description": "Запит на техкарту відхилено"
            }
          ],
          "Переміщення": [
            {
              "subsystem": "Переміщення",
              "code": "relocation_incoming",
              "description": "Нове вхідне переміщення"
            }
          ],
          "Технологічні карти": [
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_created",
              "description": "Створено нову версію"
            },
            {
              "subsystem": "Технологічні карти",
              "code": "tech_map_updated",
              "description": "Змінено поточну версію"
            }
          ]
        },
        "subscriptions": [
          {
            "templateCode": "location_request_created",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_declined",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_not_delivered",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "location_request_shipped",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "relocation_incoming",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "stock_red",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "stock_yellow",
            "storages": [
              {
                "id": 20132,
                "name": "auto-sub-A-loc_1797669733287_T1",
                "notes": null
              },
              {
                "id": 20133,
                "name": "auto-sub-B-loc_1797669733730_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-005] concurrentServiceGrantsPreserveBothScopes",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "com.erp.tests.functional.notification.ServiceAutoSubscriptionTest.cleanupOwnedArtifacts",
      "name": "Service request cleanup",
      "value": "requests=[138], services=[20143, 20144], errors=0"
    },
    {
      "origin": "com.erp.tests.functional.notification.ServiceAutoSubscriptionTest.cleanupOwnedArtifacts",
      "name": "Equipment quantity cleanup",
      "value": "marker=eqqty-2aa744c3, locations=[20139, 20140, 20141, 20142], deleted equipment=[4693, 4694], retained retired history=[], errors=0"
    }
  ],
  "primaryFixtureCleanupSummary": {
    "users": [
      "06370db6-7dbc-422b-8f05-01726abd697e",
      "0e03b4b4-4f76-47e9-9675-ffc92ad50737",
      "10d25b9a-973e-4ba0-b7f9-31213f16061b",
      "50627e18-c481-4403-b921-fceca7857be1",
      "67250c25-e071-40ba-9d2a-aa5de279e027",
      "820e17a0-bb6a-4e82-b7dd-e6d871153e6b",
      "974ae064-e1c0-47e8-8902-4574928a2cc9",
      "9b62a40a-66f3-4896-9407-0b0663b10f02",
      "c58f4ee2-1894-4833-9b4e-ed16261ed048",
      "f23dd2f7-6ff9-4f1f-8bdb-4e4013b3e28f"
    ],
    "locations": [
      20131,
      20132,
      20133,
      20134,
      20135,
      20136,
      20137,
      20138,
      20145,
      20146,
      20147,
      20148,
      20149,
      20150,
      20151,
      20152,
      20153,
      20154,
      20155,
      20156,
      20157,
      20158,
      20159,
      20160
    ],
    "verified": true
  }
}
```

# service-auto-subscription-dev-r4-evidence

```json
{
  "counts": {
    "PASS": 8
  },
  "rows": [
    {
      "method": "concurrentServiceGrantsPreserveBothScopes",
      "status": "PASS",
      "durationMs": 21676,
      "message": ""
    },
    {
      "method": "newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "status": "PASS",
      "durationMs": 49409,
      "message": ""
    },
    {
      "method": "newUserWithoutServiceRoleIsNotSubscribed",
      "status": "PASS",
      "durationMs": 18553,
      "message": ""
    },
    {
      "method": "physicalLocationHeadIsNotSubscribedToServiceRequests",
      "status": "PASS",
      "durationMs": 11418,
      "message": ""
    },
    {
      "method": "repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "status": "PASS",
      "durationMs": 17448,
      "message": ""
    },
    {
      "method": "serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "status": "PASS",
      "durationMs": 11644,
      "message": ""
    },
    {
      "method": "serviceManagerIsSubscribedOnFirstLogin",
      "status": "PASS",
      "durationMs": 24515,
      "message": ""
    },
    {
      "method": "getTemplatesContainsSeededCodes",
      "status": "PASS",
      "durationMs": 1600,
      "message": ""
    }
  ],
  "configurationFailures": [],
  "cleanupHooks": [
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 15867,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 36005,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 11694,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 10946,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 10853,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 10242,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 15258,
      "message": ""
    }
  ],
  "cleanupReadback": [
    {
      "locations": [
        20179,
        20180,
        20181,
        20182
      ],
      "failures": [],
      "users": [
        "8dda1d3b-f0c4-45d6-b104-d7b9d69576e6"
      ]
    },
    {
      "locations": [
        20183,
        20184,
        20185,
        20186
      ],
      "failures": [],
      "users": [
        "6e908e5e-8965-4ecd-8873-324cf52b9412"
      ]
    },
    {
      "locations": [
        20165,
        20166,
        20167,
        20168
      ],
      "failures": [],
      "users": [
        "03ebe061-e6df-4b8e-8289-8de0a646f402",
        "d1843044-402f-48c3-9269-1de4288e08d3"
      ]
    },
    {
      "locations": [
        20161,
        20162,
        20163,
        20164
      ],
      "failures": [],
      "users": [
        "8504924f-53c1-4bb2-8718-8c13a36c0a55",
        "7909bc51-0101-42ab-a4ce-d7ca9c0a7850"
      ]
    },
    {
      "locations": [
        20191,
        20192,
        20193,
        20194
      ],
      "failures": [],
      "users": [
        "efd0fe86-0421-4ad3-84bf-d7fe3d904064",
        "9666aec8-1a47-494d-9866-d93f2c64bf92"
      ]
    },
    {
      "locations": [
        20187,
        20188,
        20189,
        20190
      ],
      "failures": [],
      "users": [
        "668b152f-edb2-4ba4-a8c3-e9b98e94018b"
      ]
    },
    {
      "locations": [
        20175,
        20176,
        20177,
        20178
      ],
      "failures": [],
      "users": [
        "5014c587-83f9-467a-a862-29f229ea3a8a",
        "e6f59aa5-2ca5-4ee8-8853-93e10179bdc8"
      ]
    }
  ],
  "observations": [
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-005] concurrentServiceGrantsPreserveBothScopes",
      "name": "Concurrent role grant timings and responses",
      "value": [
        {
          "startedNs": 638254419747700,
          "finishedNs": 638254887149800,
          "storageId": 20162,
          "body": "[{\"id\":7601,\"userId\":\"7909bc51-0101-42ab-a4ce-d7ca9c0a7850\",\"username\":\"autotest-permission-d6525c12826f\",\"role\":{\"id\":93,\"name\":\"Менеджер служби\"},\"permissionKey\":null,\"name\":\"Менеджер служби\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":20162,\"name\":\"auto-sub-A-loc_1797670053395_T1\"},\"storageKinds\":null,\"storagePath\":\"auto-sub-parent-loc_1797670041872_T1\",\"coveredCount\":1,\"comment\":\"Owned auto-sub concurrent grant\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-19T08:47:50.871051438Z\",\"revokedAt\":null,\"revokedBy\":null}]",
          "status": 200
        },
        {
          "startedNs": 638254419758700,
          "finishedNs": 638254911240600,
          "storageId": 20163,
          "body": "[{\"id\":7602,\"userId\":\"7909bc51-0101-42ab-a4ce-d7ca9c0a7850\",\"username\":\"autotest-permission-d6525c12826f\",\"role\":{\"id\":93,\"name\":\"Менеджер служби\"},\"permissionKey\":null,\"name\":\"Менеджер служби\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":20163,\"name\":\"auto-sub-B-loc_1797670053793_T1\"},\"storageKinds\":null,\"storagePath\":\"auto-sub-parent-loc_1797670041872_T1\",\"coveredCount\":1,\"comment\":\"Owned auto-sub concurrent grant\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-19T08:47:50.928065905Z\",\"revokedAt\":null,\"revokedBy\":null}]",
          "status": 200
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
            "recipientId": 1648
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
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_rejected",
            "storages": [
              {
                "id": 20162,
                "name": "auto-sub-A-loc_1797670053395_T1",
                "notes": null
              },
              {
                "id": 20163,
                "name": "auto-sub-B-loc_1797670053793_T1",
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
      "value": [
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1648,
          "recipientName": "autotest-permission-d6525c12826f",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20162,
              "name": "auto-sub-A-loc_1797670053395_T1",
              "notes": null
            },
            {
              "id": 20163,
              "name": "auto-sub-B-loc_1797670053793_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-003] physicalLocationHeadIsNotSubscribedToServiceRequests",
      "name": "Before first login",
      "value": {
        "userId": "8dda1d3b-f0c4-45d6-b104-d7b9d69576e6",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-003] physicalLocationHeadIsNotSubscribedToServiceRequests",
      "name": "Owned grants",
      "value": [
        {
          "id": 7607,
          "userId": "8dda1d3b-f0c4-45d6-b104-d7b9d69576e6",
          "username": "auto-sub-33f2dc3b-1751-4cf8-8180-f88cacf0fc8f",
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
            "id": 20182,
            "name": "auto-sub-control-loc_1797670212161_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670211085_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:50:14.824947Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Before first login",
      "value": {
        "userId": "6e908e5e-8965-4ecd-8873-324cf52b9412",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Owned grants",
      "value": [
        {
          "id": 7608,
          "userId": "6e908e5e-8965-4ecd-8873-324cf52b9412",
          "username": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20185,
            "name": "auto-sub-B-loc_1797670235640_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670234909_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:50:38.601776Z",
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
          "id": 7609,
          "userId": "6e908e5e-8965-4ecd-8873-324cf52b9412",
          "username": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20184,
            "name": "auto-sub-A-loc_1797670235315_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670234909_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:50:40.596606Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        },
        {
          "id": 7608,
          "userId": "6e908e5e-8965-4ecd-8873-324cf52b9412",
          "username": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20185,
            "name": "auto-sub-B-loc_1797670235640_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670234909_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:50:38.601776Z",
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
            "recipientId": 1654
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
            "templateCode": "equipment_service_request_rejected",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20184,
                "name": "auto-sub-A-loc_1797670235315_T1",
                "notes": null
              },
              {
                "id": 20185,
                "name": "auto-sub-B-loc_1797670235640_T1",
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
      "value": [
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": [
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1654,
          "recipientName": "auto-sub-9152a34b-4de7-428a-b348-868784011ab2",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20184,
              "name": "auto-sub-A-loc_1797670235315_T1",
              "notes": null
            },
            {
              "id": 20185,
              "name": "auto-sub-B-loc_1797670235640_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Before first login",
      "value": {
        "userId": "efd0fe86-0421-4ad3-84bf-d7fe3d904064",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7611,
          "userId": "efd0fe86-0421-4ad3-84bf-d7fe3d904064",
          "username": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20193,
            "name": "auto-sub-B-loc_1797670288616_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670287915_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:51:31.439167Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Automatic service subscriptions actual state DYNAMIC_GLOBAL_ACTOR",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1656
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
            "templateCode": "equipment_service_request_rejected",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20193,
                "name": "auto-sub-B-loc_1797670288616_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Before first login",
      "value": {
        "userId": "9666aec8-1a47-494d-9866-d93f2c64bf92",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7612,
          "userId": "9666aec8-1a47-494d-9866-d93f2c64bf92",
          "username": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20192,
            "name": "auto-sub-A-loc_1797670288292_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670287915_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:51:42.565446Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Automatic service subscriptions actual state DYNAMIC_LOCATION_OWNER",
      "value": {
        "recipients": [
          {
            "type": "WEB_PUSH",
            "recipientId": 1657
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
            "templateCode": "equipment_service_request_rejected",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20192,
                "name": "auto-sub-A-loc_1797670288292_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": [
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1657,
          "recipientName": "auto-sub-4880c5a6-7ac2-42ee-accd-b17beb4aac06",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20192,
              "name": "auto-sub-A-loc_1797670288292_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": [
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1656,
          "recipientName": "auto-sub-afedcaaa-85b5-4847-8fcb-2561410d1652",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20193,
              "name": "auto-sub-B-loc_1797670288616_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-007] serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "name": "Before first login",
      "value": {
        "userId": "668b152f-edb2-4ba4-a8c3-e9b98e94018b",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-007] serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7610,
          "userId": "668b152f-edb2-4ba4-a8c3-e9b98e94018b",
          "username": "auto-sub-ca73f24d-f5c0-4493-801f-881cebfa00ab",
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
            "id": 20188,
            "name": "auto-sub-A-loc_1797670265025_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670264681_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:51:08.154190Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-007] serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "name": "ADMIN owned WEB_PUSH service subscription readback",
      "value": []
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Before first login",
      "value": {
        "userId": "03ebe061-e6df-4b8e-8289-8de0a646f402",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7603,
          "userId": "03ebe061-e6df-4b8e-8289-8de0a646f402",
          "username": "auto-sub-c0b376a2-0a86-4729-a89f-3cdfd48943e3",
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
            "id": 20166,
            "name": "auto-sub-A-loc_1797670092571_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:16.237358Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7604,
          "userId": "03ebe061-e6df-4b8e-8289-8de0a646f402",
          "username": "auto-sub-c0b376a2-0a86-4729-a89f-3cdfd48943e3",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20166,
            "name": "auto-sub-A-loc_1797670092571_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:18.213742Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        },
        {
          "id": 7603,
          "userId": "03ebe061-e6df-4b8e-8289-8de0a646f402",
          "username": "auto-sub-c0b376a2-0a86-4729-a89f-3cdfd48943e3",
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
            "id": 20166,
            "name": "auto-sub-A-loc_1797670092571_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:16.237358Z",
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
        "userId": "d1843044-402f-48c3-9269-1de4288e08d3",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7605,
          "userId": "d1843044-402f-48c3-9269-1de4288e08d3",
          "username": "auto-sub-e964357e-5dfc-413d-adbe-ef1c5641c349",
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
            "id": 20167,
            "name": "auto-sub-B-loc_1797670092945_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:28.783912Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-006] newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "name": "Owned grants",
      "value": [
        {
          "id": 7606,
          "userId": "d1843044-402f-48c3-9269-1de4288e08d3",
          "username": "auto-sub-e964357e-5dfc-413d-adbe-ef1c5641c349",
          "role": {
            "id": 93,
            "name": "Менеджер служби",
            "notes": null
          },
          "permissionKey": null,
          "name": "Менеджер служби",
          "targetScopeKind": "LOCATION",
          "scopeKind": "LOCATION",
          "storage": {
            "id": 20167,
            "name": "auto-sub-B-loc_1797670092945_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:30.814929Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        },
        {
          "id": 7605,
          "userId": "d1843044-402f-48c3-9269-1de4288e08d3",
          "username": "auto-sub-e964357e-5dfc-413d-adbe-ef1c5641c349",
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
            "id": 20167,
            "name": "auto-sub-B-loc_1797670092945_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670092159_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:28.783912Z",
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
          "id": 139,
          "equipment": {
            "id": 4695,
            "name": "eqqty-e50deb4f-auto-sub-delivery",
            "inventoryNumber": "EQ-2026-2979",
            "kind": "UNIT",
            "category": {
              "id": 943,
              "name": "eqqty-e50deb4f"
            }
          },
          "storage": {
            "id": 20170,
            "name": "eqqty-e50deb4f-target-loc_1797670120386_T1"
          },
          "service": {
            "id": 20166,
            "name": "auto-sub-A-loc_1797670092571_T1"
          },
          "status": "NEW",
          "comment": "eqqty-e50deb4f",
          "reason": null,
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:48:46.131862101Z",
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
            "id": 9056,
            "title": "🆕 Новий запит №139: eqqty-e50deb4f-auto-sub-delivery",
            "description": "eqqty-e50deb4f-target-loc_1797670120386_T1 просить закріпити майно за службою auto-sub-A-loc_1797670092571_T1",
            "link": "/equipment/service/requests?request=139&storageId=20166",
            "params": {
              "storage_name": "eqqty-e50deb4f-target-loc_1797670120386_T1",
              "request_id": "139",
              "template_code": "equipment_service_request_created"
            },
            "createdAt": "2026-12-19T08:48:46.164441Z"
          }
        ],
        "DYNAMIC_GLOBAL_ACTOR": []
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-002] newUserWithoutServiceRoleIsNotSubscribed",
      "name": "Before first login",
      "value": {
        "userId": "e6f59aa5-2ca5-4ee8-8853-93e10179bdc8",
        "webPushRecipientPresent": false
      }
    },
    {
      "origin": "com.erp.tests.functional.notification.ServiceAutoSubscriptionTest.cleanupOwnedArtifacts",
      "name": "Service request cleanup",
      "value": "requests=[139], services=[20173, 20174], errors=0"
    },
    {
      "origin": "com.erp.tests.functional.notification.ServiceAutoSubscriptionTest.cleanupOwnedArtifacts",
      "name": "Equipment quantity cleanup",
      "value": "marker=eqqty-e50deb4f, locations=[20169, 20170, 20171, 20172], deleted equipment=[4695, 4696], retained retired history=[], errors=0"
    }
  ],
  "primaryFixtureCleanupSummary": {
    "users": [
      "03ebe061-e6df-4b8e-8289-8de0a646f402",
      "5014c587-83f9-467a-a862-29f229ea3a8a",
      "668b152f-edb2-4ba4-a8c3-e9b98e94018b",
      "6e908e5e-8965-4ecd-8873-324cf52b9412",
      "7909bc51-0101-42ab-a4ce-d7ca9c0a7850",
      "8504924f-53c1-4bb2-8718-8c13a36c0a55",
      "8dda1d3b-f0c4-45d6-b104-d7b9d69576e6",
      "9666aec8-1a47-494d-9866-d93f2c64bf92",
      "d1843044-402f-48c3-9269-1de4288e08d3",
      "e6f59aa5-2ca5-4ee8-8853-93e10179bdc8",
      "efd0fe86-0421-4ad3-84bf-d7fe3d904064"
    ],
    "locations": [
      20161,
      20162,
      20163,
      20164,
      20165,
      20166,
      20167,
      20168,
      20175,
      20176,
      20177,
      20178,
      20179,
      20180,
      20181,
      20182,
      20183,
      20184,
      20185,
      20186,
      20187,
      20188,
      20189,
      20190,
      20191,
      20192,
      20193,
      20194
    ],
    "verified": true
  }
}
```

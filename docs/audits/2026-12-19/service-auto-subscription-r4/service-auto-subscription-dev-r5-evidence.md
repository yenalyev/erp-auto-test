# service-auto-subscription-dev-r5-evidence

```json
{
  "counts": {
    "PASS": 2
  },
  "rows": [
    {
      "method": "repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "status": "PASS",
      "durationMs": 28275,
      "message": ""
    },
    {
      "method": "serviceManagerIsSubscribedOnFirstLogin",
      "status": "PASS",
      "durationMs": 39495,
      "message": ""
    }
  ],
  "configurationFailures": [],
  "cleanupHooks": [
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 12084,
      "message": ""
    },
    {
      "method": "cleanupOwnedArtifacts",
      "status": "PASS",
      "durationMs": 23122,
      "message": ""
    }
  ],
  "cleanupReadback": [
    {
      "users": [
        "5d4760b6-8513-41c2-a9eb-cb234cf8c564",
        "79a26d91-fcda-48fd-8c12-eb24ef54e72e"
      ],
      "failures": [],
      "locations": [
        20199,
        20200,
        20201,
        20202
      ]
    },
    {
      "users": [
        "a778ec13-d8e4-40aa-8622-b163c7e10b8e"
      ],
      "failures": [],
      "locations": [
        20195,
        20196,
        20197,
        20198
      ]
    }
  ],
  "observations": [
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Before first login",
      "value": {
        "webPushRecipientPresent": false,
        "userId": "a778ec13-d8e4-40aa-8622-b163c7e10b8e"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Persisted subscriptions immediately after first login before API session binding DYNAMIC_LOCATION_OWNER",
      "value": [
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-004] repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "name": "Owned grants",
      "value": [
        {
          "id": 7613,
          "userId": "a778ec13-d8e4-40aa-8622-b163c7e10b8e",
          "username": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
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
            "id": 20196,
            "name": "auto-sub-A-loc_1797670440077_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670428246_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:54:05.940383Z",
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
          "id": 7614,
          "userId": "a778ec13-d8e4-40aa-8622-b163c7e10b8e",
          "username": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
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
            "id": 20197,
            "name": "auto-sub-B-loc_1797670440488_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670428246_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:54:08.276437Z",
          "revokedAt": null,
          "revokedBy": null,
          "active": true
        },
        {
          "id": 7613,
          "userId": "a778ec13-d8e4-40aa-8622-b163c7e10b8e",
          "username": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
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
            "id": 20196,
            "name": "auto-sub-A-loc_1797670440077_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670428246_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:54:05.940383Z",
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
            "recipientId": 1658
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
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20197,
                "name": "auto-sub-B-loc_1797670440488_T1",
                "notes": null
              },
              {
                "id": 20196,
                "name": "auto-sub-A-loc_1797670440077_T1",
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
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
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
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1658,
          "recipientName": "auto-sub-f3c4c2e7-92a3-46af-a07d-2c8f411dc5c1",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20196,
              "name": "auto-sub-A-loc_1797670440077_T1",
              "notes": null
            },
            {
              "id": 20197,
              "name": "auto-sub-B-loc_1797670440488_T1",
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
        "webPushRecipientPresent": false,
        "userId": "5d4760b6-8513-41c2-a9eb-cb234cf8c564"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Persisted subscriptions immediately after first login before API session binding DYNAMIC_GLOBAL_ACTOR",
      "value": [
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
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
        "webPushRecipientPresent": false,
        "userId": "79a26d91-fcda-48fd-8c12-eb24ef54e72e"
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Persisted subscriptions immediately after first login before API session binding DYNAMIC_LOCATION_OWNER",
      "value": [
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        }
      ]
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7615,
          "userId": "5d4760b6-8513-41c2-a9eb-cb234cf8c564",
          "username": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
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
            "id": 20201,
            "name": "auto-sub-B-loc_1797670482423_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670481723_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:54:45.758634Z",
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
            "recipientId": 1659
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
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20201,
                "name": "auto-sub-B-loc_1797670482423_T1",
                "notes": null
              }
            ]
          }
        ]
      }
    },
    {
      "origin": "[TC-NOTIF-SERVICE-AUTO-001] serviceManagerIsSubscribedOnFirstLogin",
      "name": "Owned grants",
      "value": [
        {
          "id": 7616,
          "userId": "79a26d91-fcda-48fd-8c12-eb24ef54e72e",
          "username": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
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
            "id": 20200,
            "name": "auto-sub-A-loc_1797670482066_T1",
            "notes": null
          },
          "storageKinds": null,
          "storagePath": "auto-sub-parent-loc_1797670481723_T1",
          "coveredCount": 1,
          "comment": "Automated test fixture",
          "createdBy": "vector",
          "createdAt": "2026-12-19T08:55:04.053941Z",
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
            "recipientId": 1660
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
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment_location",
            "storages": [
              {
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_comment",
            "storages": [
              {
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_created",
            "storages": [
              {
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_cancelled",
            "storages": [
              {
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
                "notes": null
              }
            ]
          },
          {
            "templateCode": "equipment_service_request_accepted",
            "storages": [
              {
                "id": 20200,
                "name": "auto-sub-A-loc_1797670482066_T1",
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
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1660,
          "recipientName": "auto-sub-08b711d8-f4d1-48cd-aabc-f207ad2bb161",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20200,
              "name": "auto-sub-A-loc_1797670482066_T1",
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
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_rejected",
          "templateDescription": "Запити на службу / запит відхилено",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_comment_location",
          "templateDescription": "Запити на службу / відповідь служби",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_comment",
          "templateDescription": "Запити на службу / коментар локації",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_created",
          "templateDescription": "Запити на службу / новий запит",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_cancelled",
          "templateDescription": "Запити на службу / запит скасовано",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        },
        {
          "recipientId": 1659,
          "recipientName": "auto-sub-80997c5a-650f-4d58-b0ad-0fb1d2f7c7f4",
          "templateCode": "equipment_service_request_accepted",
          "templateDescription": "Запити на службу / запит прийнято",
          "storages": [
            {
              "id": 20201,
              "name": "auto-sub-B-loc_1797670482423_T1",
              "notes": null
            }
          ]
        }
      ]
    }
  ],
  "primaryFixtureCleanupSummary": {
    "users": [
      "5d4760b6-8513-41c2-a9eb-cb234cf8c564",
      "79a26d91-fcda-48fd-8c12-eb24ef54e72e",
      "a778ec13-d8e4-40aa-8622-b163c7e10b8e"
    ],
    "locations": [
      20195,
      20196,
      20197,
      20198,
      20199,
      20200,
      20201,
      20202
    ],
    "verified": true
  }
}
```

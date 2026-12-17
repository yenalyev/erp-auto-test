# Execution evidence

```json
{
  "label": "r1",
  "source": "target\\equipment-service-requests-r1",
  "totals": {
    "ignored": "0",
    "total": "11",
    "passed": "6",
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
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-003",
      "status": "PASS",
      "durationMs": 12214,
      "executedAt": "2026-12-16T15:08:49",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-003] cancelRejectResendAndAcceptPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":1,\"equipment\":{\"id\":3868,\"name\":\"eqqty-f679b828-lifecycle\",\"inventoryNumber\":\"EQ-2026-2216\",\"kind\":\"UNIT\",\"category\":{\"id\":565,\"name\":\"eqqty-f679b828\"}},\"storage\":{\"id\":17557,\"name\":\"eqqty-f679b828-target-loc_1797426514105_T1\"},\"service\":{\"id\":17560,\"name\":\"eqqty-f679b828-service-A-loc_1797426515953_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-f679b828\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:08:41.590452107Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":2,\"equipment\":{\"id\":3868,\"name\":\"eqqty-f679b828-lifecycle\",\"inventoryNumber\":\"EQ-2026-2216\",\"kind\":\"UNIT\",\"category\":{\"id\":565,\"name\":\"eqqty-f679b828\"}},\"storage\":{\"id\":17557,\"name\":\"eqqty-f679b828-target-loc_1797426514105_T1\"},\"service\":{\"id\":17560,\"name\":\"eqqty-f679b828-service-A-loc_1797426515953_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-f679b828\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:08:43.739237490Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Вкажіть причину відхилення\"]}]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":2,\"equipment\":{\"id\":3868,\"name\":\"eqqty-f679b828-lifecycle\",\"inventoryNumber\":\"EQ-2026-2216\",\"kind\":\"UNIT\",\"category\":{\"id\":565,\"name\":\"eqqty-f679b828\"}},\"storage\":{\"id\":17557,\"name\":\"eqqty-f679b828-target-loc_1797426514105_T1\"},\"service\":{\"id\":17560,\"name\":\"eqqty-f679b828-service-A-loc_1797426515953_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-f679b828\",\"reason\":\"Not our category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:08:43.739237Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:08:45.108404823Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":3,\"equipment\":{\"id\":3868,\"name\":\"eqqty-f679b828-lifecycle\",\"inventoryNumber\":\"EQ-2026-2216\",\"kind\":\"UNIT\",\"category\":{\"id\":565,\"name\":\"eqqty-f679b828\"}},\"storage\":{\"id\":17557,\"name\":\"eqqty-f679b828-target-loc_1797426514105_T1\"},\"service\":{\"id\":17560,\"name\":\"eqqty-f679b828-service-A-loc_1797426515953_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-f679b828\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:08:46.834272536Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":3,\"equipment\":{\"id\":3868,\"name\":\"eqqty-f679b828-lifecycle\",\"inventoryNumber\":\"EQ-2026-2216\",\"kind\":\"UNIT\",\"category\":{\"id\":565,\"name\":\"eqqty-f679b828\"}},\"storage\":{\"id\":17557,\"name\":\"eqqty-f679b828-target-loc_1797426514105_T1\"},\"service\":{\"id\":17560,\"name\":\"eqqty-f679b828-service-A-loc_1797426515953_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-f679b828\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:08:46.834273Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:08:47.500499532Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-008",
      "status": "PASS",
      "durationMs": 7180,
      "executedAt": "2026-12-16T15:09:12",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-008] claimAcceptsRequestAndHideCannotBypassRejectionReason",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":4,\"equipment\":{\"id\":3870,\"name\":\"eqqty-ad65cfd7-claim-request\",\"inventoryNumber\":\"EQ-2026-2218\",\"kind\":\"UNIT\",\"category\":{\"id\":566,\"name\":\"eqqty-ad65cfd7\"}},\"storage\":{\"id\":17563,\"name\":\"eqqty-ad65cfd7-target-loc_1797426542607_T1\"},\"service\":{\"id\":17566,\"name\":\"eqqty-ad65cfd7-service-A-loc_1797426543989_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-ad65cfd7\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:09:06.959399769Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":5,\"equipment\":{\"id\":3871,\"name\":\"eqqty-ad65cfd7-claim-request\",\"inventoryNumber\":\"EQ-2026-2219\",\"kind\":\"UNIT\",\"category\":{\"id\":566,\"name\":\"eqqty-ad65cfd7\"}},\"storage\":{\"id\":17563,\"name\":\"eqqty-ad65cfd7-target-loc_1797426542607_T1\"},\"service\":{\"id\":17566,\"name\":\"eqqty-ad65cfd7-service-A-loc_1797426543989_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-ad65cfd7\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:09:07.340247830Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-007",
      "status": "PASS",
      "durationMs": 6940,
      "executedAt": "2026-12-16T15:09:33",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-007] concurrentRequestsAndClaimsHaveOneWinner",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Concurrent HTTP intervals and responses",
          "content": "[Attempt[start=394750373039700, end=394750748145900, status=200, body=[{\"id\":6,\"equipment\":{\"id\":3873,\"name\":\"eqqty-da77fd48-request-race\",\"inventoryNumber\":\"EQ-2026-2221\",\"kind\":\"UNIT\",\"category\":{\"id\":567,\"name\":\"eqqty-da77fd48\"}},\"storage\":{\"id\":17569,\"name\":\"eqqty-da77fd48-target-loc_1797426564169_T1\"},\"service\":{\"id\":17572,\"name\":\"eqqty-da77fd48-service-A-loc_1797426565696_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-da77fd48\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:09:29.510498213Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]], Attempt[start=394750373006300, end=394750814536300, status=400, body={\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-da77fd48-request-race (EQ-2026-2221)» вже є в запиті №6. Оновіть сторінку.\"]}]}]]"
        },
        {
          "name": "Concurrent HTTP intervals and responses",
          "content": "[Attempt[start=394753193966800, end=394753517451100, status=200, body=], Attempt[start=394753193938600, end=394753564229500, status=400, body={\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-da77fd48-claim-race (EQ-2026-2222)» вже позначене іншою службою.\"]}]}]]"
        },
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-da77fd48-request-race (EQ-2026-2221)» вже є в запиті №6. Оновіть сторінку.\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":6,\"equipment\":{\"id\":3873,\"name\":\"eqqty-da77fd48-request-race\",\"inventoryNumber\":\"EQ-2026-2221\",\"kind\":\"UNIT\",\"category\":{\"id\":567,\"name\":\"eqqty-da77fd48\"}},\"storage\":{\"id\":17569,\"name\":\"eqqty-da77fd48-target-loc_1797426564169_T1\"},\"service\":{\"id\":17572,\"name\":\"eqqty-da77fd48-service-A-loc_1797426565696_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-da77fd48\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:09:29.510498213Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-004",
      "status": "PASS",
      "durationMs": 7766,
      "executedAt": "2026-12-16T15:09:58",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-004] notMineIsPrivateAndClaimChangesOnlyService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "FAIL",
      "durationMs": 8698,
      "executedAt": "2026-12-16T15:10:22",
      "errorMessage": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.create]",
      "name": "[TC-EQU-SREQ-API-006] scopedRolesCannotCrossLocationOrService",
      "allureStatus": "broken",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-005",
      "status": "PASS",
      "durationMs": 8942,
      "executedAt": "2026-12-16T15:10:52",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-005] stalePreviewAndDecisionCannotPartiallyPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-f23a1e37-stale (EQ-2026-2228)» вже має службу. Оновіть сторінку.\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":7,\"equipment\":{\"id\":3879,\"name\":\"eqqty-f23a1e37-stale\",\"inventoryNumber\":\"EQ-2026-2227\",\"kind\":\"UNIT\",\"category\":{\"id\":570,\"name\":\"eqqty-f23a1e37\"}},\"storage\":{\"id\":17587,\"name\":\"eqqty-f23a1e37-target-loc_1797426641041_T1\"},\"service\":{\"id\":17590,\"name\":\"eqqty-f23a1e37-service-A-loc_1797426643012_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-f23a1e37\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:10:49.856710819Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":7,\"equipment\":{\"id\":3879,\"name\":\"eqqty-f23a1e37-stale\",\"inventoryNumber\":\"EQ-2026-2227\",\"kind\":\"UNIT\",\"category\":{\"id\":570,\"name\":\"eqqty-f23a1e37\"}},\"storage\":{\"id\":17587,\"name\":\"eqqty-f23a1e37-target-loc_1797426641041_T1\"},\"service\":{\"id\":17590,\"name\":\"eqqty-f23a1e37-service-A-loc_1797426643012_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-f23a1e37\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:10:49.856711Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:10:50.849015921Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-001",
      "status": "FAIL",
      "durationMs": 8970,
      "executedAt": "2026-12-16T15:11:20",
      "errorMessage": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три позиції] \r\nExpected size: 1 but was: 3 in:\r\n[8L, 9L, 10L]",
      "name": "[TC-EQU-SREQ-API-001] threeUnitsBelongToOneRequest",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":8,\"equipment\":{\"id\":3881,\"name\":\"eqqty-3bdd2e6c-three\",\"inventoryNumber\":\"EQ-2026-2229\",\"kind\":\"UNIT\",\"category\":{\"id\":571,\"name\":\"eqqty-3bdd2e6c\"}},\"storage\":{\"id\":17593,\"name\":\"eqqty-3bdd2e6c-target-loc_1797426668992_T1\"},\"service\":{\"id\":17596,\"name\":\"eqqty-3bdd2e6c-service-A-loc_1797426670916_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-3bdd2e6c\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:11:18.281390163Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":9,\"equipment\":{\"id\":3882,\"name\":\"eqqty-3bdd2e6c-three\",\"inventoryNumber\":\"EQ-2026-2230\",\"kind\":\"UNIT\",\"category\":{\"id\":571,\"name\":\"eqqty-3bdd2e6c\"}},\"storage\":{\"id\":17593,\"name\":\"eqqty-3bdd2e6c-target-loc_1797426668992_T1\"},\"service\":{\"id\":17596,\"name\":\"eqqty-3bdd2e6c-service-A-loc_1797426670916_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-3bdd2e6c\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:11:18.283381076Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":10,\"equipment\":{\"id\":3883,\"name\":\"eqqty-3bdd2e6c-three\",\"inventoryNumber\":\"EQ-2026-2231\",\"kind\":\"UNIT\",\"category\":{\"id\":571,\"name\":\"eqqty-3bdd2e6c\"}},\"storage\":{\"id\":17593,\"name\":\"eqqty-3bdd2e6c-target-loc_1797426668992_T1\"},\"service\":{\"id\":17596,\"name\":\"eqqty-3bdd2e6c-service-A-loc_1797426670916_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-3bdd2e6c\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:11:18.284975169Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-002",
      "status": "FAIL",
      "durationMs": 2313,
      "executedAt": "2026-12-16T15:11:39",
      "errorMessage": "[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Оберіть службу\"]}]}] \r\nexpected: 200\r\n but was: 400",
      "name": "[TC-EQU-SREQ-API-002] unknownServiceBroadcastsToAllServices",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Оберіть службу\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-001",
      "status": "FAIL",
      "durationMs": 12136,
      "executedAt": "2026-12-16T15:12:05",
      "errorMessage": "Історичний FAIL за попереднім контрактом одного запиту на N одиниць. Користувач явно змінив вимогу на окремий запит для кожної одиниці; це не поточний дефект. Повтор — r4.\n[Один запит на три одиниці] \r\nExpected size: 1 but was: 3 in:\r\n[{\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.882208Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3888, \"inventoryNumber\"=\"EQ-2026-2236\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=13, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.879843Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3887, \"inventoryNumber\"=\"EQ-2026-2235\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=12, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0},\r\n    {\"canCancel\"=true, \"canDecide\"=true, \"comment\"=\"eqqty-3de4c4c5\", \"createdAt\"=\"2026-12-16T13:12:02.876642Z\", \"createdBy\"=\"vector\", \"decidedAt\"=null, \"decidedBy\"=null, \"equipment\"={\"category\"={\"id\"=573, \"name\"=\"eqqty-3de4c4c5\"}, \"id\"=3886, \"inventoryNumber\"=\"EQ-2026-2234\", \"kind\"=\"UNIT\", \"name\"=\"eqqty-3de4c4c5-three\"}, \"id\"=11, \"reason\"=null, \"service\"={\"id\"=17608, \"name\"=\"eqqty-3de4c4c5-service-A-loc_1797426712530_T1\"}, \"status\"=\"NEW\", \"storage\"={\"id\"=17605, \"name\"=\"eqqty-3de4c4c5-target-loc_1797426711153_T1\"}, \"version\"=0}]",
      "name": "[TC-EQU-SREQ-UI-001] bulkEditCreatesOneRequestWithoutNavigation",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-001 — service and three selected units",
          "path": "screenshots/r1/433a97d0-cc1f-49c2-a6c6-fcdcaee78f99-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-001 - failure",
          "path": "screenshots/r1/d7e67041-1b60-4f7b-9505-7c2ddb8834cf-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-002",
      "status": "PASS",
      "durationMs": 22757,
      "executedAt": "2026-12-16T15:12:45",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-002] eligibilityAndNoChangePreserveExistingRequests",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-002 — eligible and skipped equipment",
          "path": "screenshots/r1/b3757536-badd-4f79-8a6c-051684de041d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-002 - final state",
          "path": "screenshots/r1/4a687054-4013-4090-b4ac-1abe5ee8dc97-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":14,\"equipment\":{\"id\":3892,\"name\":\"eqqty-52822148-pending\",\"inventoryNumber\":\"EQ-2026-2240\",\"kind\":\"UNIT\",\"category\":{\"id\":574,\"name\":\"eqqty-52822148\"}},\"storage\":{\"id\":17611,\"name\":\"eqqty-52822148-target-loc_1797426740303_T1\"},\"service\":{\"id\":17614,\"name\":\"eqqty-52822148-service-A-loc_1797426742096_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-52822148\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:12:28.516654787Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "FAIL",
      "durationMs": 8514,
      "executedAt": "2026-12-16T15:13:16",
      "errorMessage": "Помилка тестового canonical permission key; виправлено, повтор — r2.\nUnknown canonical permission keys: [equipment-service-request.decide]",
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "broken",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 - failure",
          "path": "screenshots/r1/ff56b53c-7de5-4b4e-9527-8347ca74e906-attachment.png"
        }
      ],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17578, 17579], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-4f47ed6a, locations=[17574, 17575, 17576, 17577], deleted equipment=[3875, 3876], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17584, 17585], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-e4d24e92, locations=[17580, 17581, 17582, 17583], deleted equipment=[3877, 3878], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[7], services=[17590, 17591], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f23a1e37, locations=[17586, 17587, 17588, 17589], deleted equipment=[3879, 3880], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[1, 2, 3], services=[17560, 17561], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f679b828, locations=[17556, 17557, 17558, 17559], deleted equipment=[3868, 3869], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[14, 15], services=[17614, 17615], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-52822148, locations=[17610, 17611, 17612, 17613], deleted equipment=[3892, 3891, 3890], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[4, 5], services=[17566, 17567], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ad65cfd7, locations=[17562, 17563, 17564, 17565], deleted equipment=[3870, 3871], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[6], services=[17572, 17573], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-da77fd48, locations=[17568, 17569, 17570, 17571], deleted equipment=[3874, 3873, 3872], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17620, 17621], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a775a6c1, locations=[17616, 17617, 17618, 17619], deleted equipment=[3893, 3894], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[8, 9, 10], services=[17596, 17597], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3bdd2e6c, locations=[17592, 17593, 17594, 17595], deleted equipment=[3881, 3882, 3883, 3884], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17602, 17603], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-02598756, locations=[17598, 17599, 17600, 17601], deleted equipment=[3885], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[13, 12, 11], services=[17608, 17609], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3de4c4c5, locations=[17604, 17605, 17606, 17607], deleted equipment=[3886, 3887, 3888, 3889], errors=0"
    }
  ]
}
```

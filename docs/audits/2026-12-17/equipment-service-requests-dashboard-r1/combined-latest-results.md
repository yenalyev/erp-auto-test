# Execution evidence

```json
{
  "latest": {
    "TC-EQU-SREQ-API-003": {
      "label": "r1",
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-008": {
      "label": "contract-r1",
      "testCaseId": "TC-EQU-SREQ-API-008",
      "status": "PASS",
      "durationMs": 8204,
      "executedAt": "2026-12-17T09:49:22",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-008] claimAcceptsRequestAndHideCannotBypassRejectionReason",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":53,\"equipment\":{\"id\":4053,\"name\":\"eqqty-892eee20-claim-request\",\"inventoryNumber\":\"EQ-2026-2396\",\"kind\":\"UNIT\",\"category\":{\"id\":640,\"name\":\"eqqty-892eee20\"}},\"storage\":{\"id\":17951,\"name\":\"eqqty-892eee20-target-loc_1797493752025_T1\"},\"service\":{\"id\":17954,\"name\":\"eqqty-892eee20-service-A-loc_1797493753632_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-892eee20\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:49:17.389943539Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":54,\"equipment\":{\"id\":4054,\"name\":\"eqqty-892eee20-claim-request\",\"inventoryNumber\":\"EQ-2026-2397\",\"kind\":\"UNIT\",\"category\":{\"id\":640,\"name\":\"eqqty-892eee20\"}},\"storage\":{\"id\":17951,\"name\":\"eqqty-892eee20-target-loc_1797493752025_T1\"},\"service\":{\"id\":17954,\"name\":\"eqqty-892eee20-service-A-loc_1797493753632_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-892eee20\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:49:17.845809815Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-007": {
      "label": "r1",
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-004": {
      "label": "role-r1",
      "testCaseId": "TC-EQU-SREQ-API-004",
      "status": "PASS",
      "durationMs": 7469,
      "executedAt": "2026-12-16T16:41:01",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-004] notMineIsPrivateAndClaimChangesOnlyService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-006": {
      "label": "role-r1",
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 22416,
      "executedAt": "2026-12-16T16:42:27",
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
          "content": "[{\"id\":52,\"equipment\":{\"id\":4051,\"name\":\"eqqty-255eb127-allowed\",\"inventoryNumber\":\"EQ-2026-2394\",\"kind\":\"UNIT\",\"category\":{\"id\":639,\"name\":\"eqqty-255eb127\"}},\"storage\":{\"id\":17945,\"name\":\"eqqty-255eb127-target-loc_1797432123016_T1\"},\"service\":{\"id\":17948,\"name\":\"eqqty-255eb127-service-A-loc_1797432124588_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-255eb127\",\"reason\":null,\"createdBy\":\"autotest-permission-32a71be924e2\",\"createdAt\":\"2026-12-16T14:42:16.930314168Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "Access Denied"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":52,\"equipment\":{\"id\":4051,\"name\":\"eqqty-255eb127-allowed\",\"inventoryNumber\":\"EQ-2026-2394\",\"kind\":\"UNIT\",\"category\":{\"id\":639,\"name\":\"eqqty-255eb127\"}},\"storage\":{\"id\":17945,\"name\":\"eqqty-255eb127-target-loc_1797432123016_T1\"},\"service\":{\"id\":17948,\"name\":\"eqqty-255eb127-service-A-loc_1797432124588_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-255eb127\",\"reason\":null,\"createdBy\":\"autotest-permission-32a71be924e2\",\"createdAt\":\"2026-12-16T14:42:16.930314Z\",\"decidedBy\":\"autotest-permission-e8ad0120dc6c\",\"decidedAt\":\"2026-12-16T14:42:26.853720341Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-005": {
      "label": "contract-r1",
      "testCaseId": "TC-EQU-SREQ-API-005",
      "status": "PASS",
      "durationMs": 9692,
      "executedAt": "2026-12-17T09:50:18",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-005] stalePreviewAndDecisionCannotPartiallyPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "{\"errors\":[{\"field\":\"equipmentIds\",\"messages\":[\"Майно «eqqty-95ea568d-stale (EQ-2026-2401)» вже має службу. Оновіть сторінку.\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":57,\"equipment\":{\"id\":4057,\"name\":\"eqqty-95ea568d-stale\",\"inventoryNumber\":\"EQ-2026-2400\",\"kind\":\"UNIT\",\"category\":{\"id\":642,\"name\":\"eqqty-95ea568d\"}},\"storage\":{\"id\":17963,\"name\":\"eqqty-95ea568d-target-loc_1797493805923_T1\"},\"service\":{\"id\":17966,\"name\":\"eqqty-95ea568d-service-A-loc_1797493808042_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-95ea568d\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:50:15.266950247Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":57,\"equipment\":{\"id\":4057,\"name\":\"eqqty-95ea568d-stale\",\"inventoryNumber\":\"EQ-2026-2400\",\"kind\":\"UNIT\",\"category\":{\"id\":642,\"name\":\"eqqty-95ea568d\"}},\"storage\":{\"id\":17963,\"name\":\"eqqty-95ea568d-target-loc_1797493805923_T1\"},\"service\":{\"id\":17966,\"name\":\"eqqty-95ea568d-service-A-loc_1797493808042_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-95ea568d\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:50:15.266950Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T07:50:16.165728086Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-001": {
      "label": "r4",
      "testCaseId": "TC-EQU-SREQ-API-001",
      "status": "PASS",
      "durationMs": 11192,
      "executedAt": "2026-12-16T15:22:48",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-001] threeUnitsCreateThreeIndependentRequests",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":24,\"equipment\":{\"id\":3927,\"name\":\"eqqty-7a0db5ab-three\",\"inventoryNumber\":\"EQ-2026-2275\",\"kind\":\"UNIT\",\"category\":{\"id\":590,\"name\":\"eqqty-7a0db5ab\"}},\"storage\":{\"id\":17699,\"name\":\"eqqty-7a0db5ab-target-loc_1797427353861_T1\"},\"service\":{\"id\":17702,\"name\":\"eqqty-7a0db5ab-service-A-loc_1797427355870_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7a0db5ab\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:22:44.550269981Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":25,\"equipment\":{\"id\":3928,\"name\":\"eqqty-7a0db5ab-three\",\"inventoryNumber\":\"EQ-2026-2276\",\"kind\":\"UNIT\",\"category\":{\"id\":590,\"name\":\"eqqty-7a0db5ab\"}},\"storage\":{\"id\":17699,\"name\":\"eqqty-7a0db5ab-target-loc_1797427353861_T1\"},\"service\":{\"id\":17702,\"name\":\"eqqty-7a0db5ab-service-A-loc_1797427355870_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7a0db5ab\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:22:44.554823763Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":26,\"equipment\":{\"id\":3929,\"name\":\"eqqty-7a0db5ab-three\",\"inventoryNumber\":\"EQ-2026-2277\",\"kind\":\"UNIT\",\"category\":{\"id\":590,\"name\":\"eqqty-7a0db5ab\"}},\"storage\":{\"id\":17699,\"name\":\"eqqty-7a0db5ab-target-loc_1797427353861_T1\"},\"service\":{\"id\":17702,\"name\":\"eqqty-7a0db5ab-service-A-loc_1797427355870_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-7a0db5ab\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:22:44.558007245Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-001": {
      "label": "r4",
      "testCaseId": "TC-EQU-SREQ-UI-001",
      "status": "PASS",
      "durationMs": 17901,
      "executedAt": "2026-12-16T15:23:29",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-001] bulkEditCreatesIndependentRequestsWithoutNavigation",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-001 — service and three selected units",
          "path": "screenshots/r4/8d365125-489c-473a-b613-efb882c8547b-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-001 — independent request badges",
          "path": "screenshots/r4/98485125-f426-4507-afc5-f3718bb97c66-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-001 - final state",
          "path": "screenshots/r4/2df7860c-f762-40d9-a532-dd57cc89af0c-attachment.png"
        }
      ],
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-002": {
      "label": "r1",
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-003": {
      "label": "r2",
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 18145,
      "executedAt": "2026-12-16T15:18:53",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 — private not mine",
          "path": "screenshots/r2/0290576c-a4ea-419a-9e48-efb1230d9746-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 — claim confirmation",
          "path": "screenshots/r2/04fb7c51-9567-4a30-87b6-ff01e2ca33c4-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 - final state",
          "path": "screenshots/r2/c5bb7364-d98b-49da-adff-f393fa05ff9a-attachment.png"
        }
      ],
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-010": {
      "label": "role-r1",
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "FAIL",
      "durationMs": 20388,
      "executedAt": "2026-12-16T16:40:36",
      "errorMessage": "ПРОДУКТОВИЙ ДЕФЕКТ, повторено з перевіреними effective правами: локаційний редактор без service.manage/decide A отримав 200 на RETIRED для free і marked; GET підтверджує зміну. Помилки передумов позитивних API-011/020 до цього FAIL не належать.\n\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4045, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2388\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2178, \"modelName\"=\"eqqty-15da5223-free-retire\", \"name\"=\"eqqty-15da5223-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:210)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=636, \"name\"=\"eqqty-15da5223\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-15da5223 description\", \"hasKitDebt\"=false, \"id\"=4046, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2389\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2179, \"modelName\"=\"eqqty-15da5223-marked-retire\", \"name\"=\"eqqty-15da5223-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17930, \"name\"=\"eqqty-15da5223-service-A-loc_1797432015795_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17927, \"name\"=\"eqqty-15da5223-target-loc_1797432014537_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:211)",
      "name": "[TC-EQU-SREQ-API-010] locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by location marked=false",
          "content": "{\"id\":4045,\"name\":\"eqqty-15da5223-free-retire\",\"modelId\":2178,\"modelName\":\"eqqty-15da5223-free-retire\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2388\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":636,\"name\":\"eqqty-15da5223\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17927,\"name\":\"eqqty-15da5223-target-loc_1797432014537_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-15da5223 description\",\"assignments\":[]}"
        },
        {
          "name": "Write-off by location marked=true",
          "content": "{\"id\":4046,\"name\":\"eqqty-15da5223-marked-retire\",\"modelId\":2179,\"modelName\":\"eqqty-15da5223-marked-retire\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2389\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":636,\"name\":\"eqqty-15da5223\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17927,\"name\":\"eqqty-15da5223-target-loc_1797432014537_T1\"},\"route\":null,\"service\":{\"id\":17930,\"name\":\"eqqty-15da5223-service-A-loc_1797432015795_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-15da5223 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17927,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17927,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service-request.decide\":false},\"actorId\":\"40c5889c-b22f-4b54-9506-79dce054299d\",\"locationId\":17930,\"expectedGranted\":false}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-009": {
      "label": "r2",
      "testCaseId": "TC-EQU-SREQ-API-009",
      "status": "FAIL",
      "durationMs": 38299,
      "executedAt": "2026-12-16T15:15:42",
      "errorMessage": "[Новий запит сповіщає першого користувача служби] \r\nExpected size: 1 but was: 0 in:\r\n[]",
      "name": "[TC-EQU-SREQ-API-009] newRequestNotifiesEveryServiceWorkspaceUser",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "First workspace user's new-request notifications",
          "content": "[]"
        },
        {
          "name": "Second workspace user's new-request notifications",
          "content": "[]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":16,\"equipment\":{\"id\":3900,\"name\":\"eqqty-81fe3eb9-notification\",\"inventoryNumber\":\"EQ-2026-2248\",\"kind\":\"UNIT\",\"category\":{\"id\":577,\"name\":\"eqqty-81fe3eb9\"}},\"storage\":{\"id\":17629,\"name\":\"eqqty-81fe3eb9-target-loc_1797426902020_T1\"},\"service\":{\"id\":17632,\"name\":\"eqqty-81fe3eb9-service-A-loc_1797426903537_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-81fe3eb9\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:15:26.331311358Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-011": {
      "label": "role-r1",
      "testCaseId": "TC-EQU-SREQ-API-011",
      "status": "PASS",
      "durationMs": 27871,
      "executedAt": "2026-12-16T16:41:44",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-011] onlyMarkingServiceCanRemoveItsMark",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Unmark role readback",
          "content": "{\"before\":{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":{\"id\":17942,\"name\":\"eqqty-069ed0c8-service-A-loc_1797432075808_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]},\"control\":{\"4050\":{\"id\":4050,\"name\":\"eqqty-069ed0c8-control\",\"modelId\":2183,\"modelName\":\"eqqty-069ed0c8-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2393\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17940,\"name\":\"eqqty-069ed0c8-control-loc_1797432074602_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}},\"after\":{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"506ffc9f-6bf3-4e5e-bcd3-f329b592df59\",\"locationId\":17939,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"actorId\":\"506ffc9f-6bf3-4e5e-bcd3-f329b592df59\",\"locationId\":17939,\"expectedGranted\":false}"
        },
        {
          "name": "Edit service",
          "content": "{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.manage\":true},\"actorId\":\"c7b10122-1792-4bf5-932d-06e2f6b1e4b9\",\"locationId\":17939,\"expectedGranted\":true}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4049,\"name\":\"eqqty-069ed0c8-remove-mark\",\"modelId\":2182,\"modelName\":\"eqqty-069ed0c8-remove-mark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2392\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":638,\"name\":\"eqqty-069ed0c8\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17939,\"name\":\"eqqty-069ed0c8-target-loc_1797432074222_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-069ed0c8 description\",\"assignments\":[]}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-005": {
      "label": "r5",
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "FAIL",
      "durationMs": 13896,
      "executedAt": "2026-12-16T15:26:01",
      "errorMessage": "Locator expected to contain text: Локація скасувала цей запит.\nReceived: Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1l_\" data-state=\"open\" aria-labelledby=\"radix-_r_1m_\" aria-describedby=\"radix-_r_1n_\" data-testid=\"service-request-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[stat…>…</div>\n      - unexpected value \"Запит №32СкасованоЗапит на закріплення майна за службоюМайноeqqty-95fdc727-cancel-ui · EQ-2026-2293Категоріяeqqty-95fdc727Локаціяeqqty-95fdc727-target-loc_1797427545481_T1Службаeqqty-95fdc727-service-A-loc_1797427546844_T1Надісланоvector, 16.12.2026 15:25:49Коментарeqqty-95fdc727Закритоvector, 16.12.2026 15:25:53ОбговоренняКоментарів ще немає.НадіслатиClose\"",
      "name": "[TC-EQU-SREQ-UI-005] cancelledRequestIsReadOnlyWithExplanation",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-005 — cancelled request read only",
          "path": "screenshots/r5/f6c3474c-e858-4afe-8de0-6e350455bfbf-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-005 - failure",
          "path": "screenshots/r5/18e0df77-19c3-47d5-862f-2c02d81894dd-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":32,\"equipment\":{\"id\":3946,\"name\":\"eqqty-95fdc727-cancel-ui\",\"inventoryNumber\":\"EQ-2026-2293\",\"kind\":\"UNIT\",\"category\":{\"id\":597,\"name\":\"eqqty-95fdc727\"}},\"storage\":{\"id\":17738,\"name\":\"eqqty-95fdc727-target-loc_1797427545481_T1\"},\"service\":{\"id\":17741,\"name\":\"eqqty-95fdc727-service-A-loc_1797427546844_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-95fdc727\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:25:49.791892795Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-004": {
      "label": "r2",
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "FAIL",
      "durationMs": 9288,
      "executedAt": "2026-12-16T15:19:19",
      "errorMessage": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[Категорія поза профілем дає попередження] \r\nExpecting actual:\r\n  \"Редагування виділеного майна\n\nЗміни застосуються до 1 одиницю майна.\n\n1 позиція · 1 од.\n\neqqty-00255188-warnings\n1 од.\nДжерело постачання\nМОУ\n1 од.\nМАРІКЕЙТ\nБГВ\nАРСЕНАЛ\nІнше (волонтери, тощо)\nОсобисте\n\nЗараз у всіх: МОУ\n\nСлужба\neqqty-00255188-service-A-loc_1797427149685_T1\n\neqqty-00255188-service-A-loc_1797427149685_T1 раніше відмовилась від цього майна (1 од.). Запит можна надіслати повторно.\n\nСлужбі «eqqty-00255188-service-A-loc_1797427149685_T1» буде надіслано запит на 1 од. Служба з’явиться в майні після її підтвердження.\n\nКоментар для служби\nСкасувати\nЗберегти\nClose\"\r\nto contain:\r\n  \"не з профілю служби\" \r\nat EquipmentServiceRequestUiTest.previousRejectionAndCategoryWarningsDoNotBlockResend(EquipmentServiceRequestUiTest.java:96)",
      "name": "[TC-EQU-SREQ-UI-004] previousRejectionAndCategoryWarningsDoNotBlockResend",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-004 — rejection and category warnings",
          "path": "screenshots/r2/ab31779e-8a17-4a3d-b9ca-71e65d697152-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-004 - failure",
          "path": "screenshots/r2/cd51e670-0862-4db8-bf9f-f03581ac86f8-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":19,\"equipment\":{\"id\":3919,\"name\":\"eqqty-00255188-warnings\",\"inventoryNumber\":\"EQ-2026-2267\",\"kind\":\"UNIT\",\"category\":{\"id\":586,\"name\":\"eqqty-00255188\"}},\"storage\":{\"id\":17675,\"name\":\"eqqty-00255188-target-loc_1797427148063_T1\"},\"service\":{\"id\":17678,\"name\":\"eqqty-00255188-service-A-loc_1797427149685_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-00255188\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:11.406744918Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":19,\"equipment\":{\"id\":3919,\"name\":\"eqqty-00255188-warnings\",\"inventoryNumber\":\"EQ-2026-2267\",\"kind\":\"UNIT\",\"category\":{\"id\":586,\"name\":\"eqqty-00255188\"}},\"storage\":{\"id\":17675,\"name\":\"eqqty-00255188-target-loc_1797427148063_T1\"},\"service\":{\"id\":17678,\"name\":\"eqqty-00255188-service-A-loc_1797427149685_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-00255188\",\"reason\":\"wrong category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:11.406745Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:19:12.984309560Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-006": {
      "label": "r2",
      "testCaseId": "TC-EQU-SREQ-UI-006",
      "status": "FAIL",
      "durationMs": 9455,
      "executedAt": "2026-12-16T15:19:43",
      "errorMessage": "[Порожня причина показує Вкажіть причину відхилення] \r\nExpecting value to be true but was false",
      "name": "[TC-EQU-SREQ-UI-006] rejectionRequiresReasonAndLocationShowsIt",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-006 — missing rejection reason",
          "path": "screenshots/r2/c7bf2162-3ff3-4e01-97d8-71fc4888dbe1-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 — persisted rejection on location",
          "path": "screenshots/r2/e5649453-0349-4726-8272-acdf11cc4750-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 - failure",
          "path": "screenshots/r2/6d85e93b-3d46-40da-af89-a34796184886-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":21,\"equipment\":{\"id\":3920,\"name\":\"eqqty-d8398cc2-reject-ui\",\"inventoryNumber\":\"EQ-2026-2268\",\"kind\":\"UNIT\",\"category\":{\"id\":587,\"name\":\"eqqty-d8398cc2\"}},\"storage\":{\"id\":17681,\"name\":\"eqqty-d8398cc2-target-loc_1797427171500_T1\"},\"service\":{\"id\":17684,\"name\":\"eqqty-d8398cc2-service-A-loc_1797427172909_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-d8398cc2\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:34.826193234Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-013": {
      "label": "r3",
      "testCaseId": "TC-EQU-SREQ-API-013",
      "status": "PASS",
      "durationMs": 8818,
      "executedAt": "2026-12-16T15:19:53",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-013] concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Compatible concurrent intervals",
          "content": "[Attempt[start=395372190610200, end=395372496582900, status=200, body=[{\"id\":22,\"equipment\":{\"id\":3921,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2269\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.230571846Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]], Attempt[start=395372190592500, end=395372496557700, status=200, body=[{\"id\":23,\"equipment\":{\"id\":3922,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2270\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.231361887Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]]]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":22,\"equipment\":{\"id\":3921,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2269\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.230571846Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":23,\"equipment\":{\"id\":3922,\"name\":\"eqqty-06029c10-compatible-race\",\"inventoryNumber\":\"EQ-2026-2270\",\"kind\":\"UNIT\",\"category\":{\"id\":588,\"name\":\"eqqty-06029c10\"}},\"storage\":{\"id\":17687,\"name\":\"eqqty-06029c10-target-loc_1797427182448_T1\"},\"service\":{\"id\":17690,\"name\":\"eqqty-06029c10-service-A-loc_1797427183855_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-06029c10\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:51.231361887Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-012": {
      "label": "r5",
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 9698,
      "executedAt": "2026-12-16T15:25:11",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":17721,\"name\":\"eqqty-6ac219b1-service-A-loc_1797427500952_T1\"},\"categories\":[\"eqqty-6ac219b1\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":17719,\"name\":\"eqqty-6ac219b1-control-loc_1797427499590_T1\"},\"count\":1},{\"storage\":{\"id\":17718,\"name\":\"eqqty-6ac219b1-target-loc_1797427499028_T1\"},\"count\":1}]}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":3939,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2286\",\"serialNumber\":null,\"name\":\"eqqty-6ac219b1-dashboard-a\",\"category\":{\"id\":593,\"name\":\"eqqty-6ac219b1\"},\"storage\":{\"id\":17718,\"name\":\"eqqty-6ac219b1-target-loc_1797427499028_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":3940,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2287\",\"serialNumber\":null,\"name\":\"eqqty-6ac219b1-dashboard-b\",\"category\":{\"id\":593,\"name\":\"eqqty-6ac219b1\"},\"storage\":{\"id\":17719,\"name\":\"eqqty-6ac219b1-control-loc_1797427499590_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-014": {
      "label": "contract-r1",
      "testCaseId": "TC-EQU-SREQ-API-014",
      "status": "FAIL",
      "durationMs": 8650,
      "executedAt": "2026-12-17T09:49:47",
      "errorMessage": "\r\nexpected: \"Прийнято службою eqqty-83ab2f8a-service-B-loc_1797493778507_T1\"\r\n but was: null",
      "name": "[TC-EQU-SREQ-API-014] otherServiceClaimSupersedesRequestWithTakingServiceReason",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Request after another service claim",
          "content": "{id=55, equipment={id=4055, name=eqqty-83ab2f8a-taken-by-other, inventoryNumber=EQ-2026-2398, kind=UNIT, category={id=641, name=eqqty-83ab2f8a}}, storage={id=17957, name=eqqty-83ab2f8a-target-loc_1797493776428_T1}, service={id=17960, name=eqqty-83ab2f8a-service-A-loc_1797493777979_T1}, status=SUPERSEDED, comment=eqqty-83ab2f8a, reason=null, createdBy=vector, createdAt=2026-12-17T07:49:41.586002Z, decidedBy=vector, decidedAt=2026-12-17T07:49:44.381783Z, version=1, canCancel=false, canDecide=false}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":55,\"equipment\":{\"id\":4055,\"name\":\"eqqty-83ab2f8a-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2398\",\"kind\":\"UNIT\",\"category\":{\"id\":641,\"name\":\"eqqty-83ab2f8a\"}},\"storage\":{\"id\":17957,\"name\":\"eqqty-83ab2f8a-target-loc_1797493776428_T1\"},\"service\":{\"id\":17960,\"name\":\"eqqty-83ab2f8a-service-A-loc_1797493777979_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-83ab2f8a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:49:41.586002138Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":56,\"equipment\":{\"id\":4056,\"name\":\"eqqty-83ab2f8a-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2399\",\"kind\":\"UNIT\",\"category\":{\"id\":641,\"name\":\"eqqty-83ab2f8a\"}},\"storage\":{\"id\":17957,\"name\":\"eqqty-83ab2f8a-target-loc_1797493776428_T1\"},\"service\":{\"id\":17960,\"name\":\"eqqty-83ab2f8a-service-A-loc_1797493777979_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-83ab2f8a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:49:42.053174295Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Майно «eqqty-83ab2f8a-taken-by-other (EQ-2026-2398)» вже позначене іншою службою.\"]}]}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-007": {
      "label": "contract-r1",
      "testCaseId": "TC-EQU-SREQ-UI-007",
      "status": "PASS",
      "durationMs": 6250,
      "executedAt": "2026-12-17T09:50:45",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-007] markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-007 — marked equipment status on location",
          "path": "screenshots/contract-r1/eeb5285f-4155-4536-8c16-1d540d75c714-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-007 - final state",
          "path": "screenshots/contract-r1/0211c545-69a3-47af-a3a1-299f164a847c-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":58,\"equipment\":{\"id\":4059,\"name\":\"eqqty-a32fd4bf-location-status\",\"inventoryNumber\":\"EQ-2026-2402\",\"kind\":\"UNIT\",\"category\":{\"id\":643,\"name\":\"eqqty-a32fd4bf\"}},\"storage\":{\"id\":17969,\"name\":\"eqqty-a32fd4bf-target-loc_1797493837247_T1\"},\"service\":{\"id\":17972,\"name\":\"eqqty-a32fd4bf-service-A-loc_1797493838980_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-a32fd4bf\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:50:40.790375847Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":58,\"equipment\":{\"id\":4059,\"name\":\"eqqty-a32fd4bf-location-status\",\"inventoryNumber\":\"EQ-2026-2402\",\"kind\":\"UNIT\",\"category\":{\"id\":643,\"name\":\"eqqty-a32fd4bf\"}},\"storage\":{\"id\":17969,\"name\":\"eqqty-a32fd4bf-target-loc_1797493837247_T1\"},\"service\":{\"id\":17972,\"name\":\"eqqty-a32fd4bf-service-A-loc_1797493838980_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-a32fd4bf\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T07:50:40.790376Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T07:50:41.485694196Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-API-020": {
      "label": "role-r1",
      "testCaseId": "TC-EQU-SREQ-API-020",
      "status": "PASS",
      "durationMs": 31399,
      "executedAt": "2026-12-16T16:39:52",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-020] administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by marking service",
          "content": "{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}"
        },
        {
          "name": "Write-off role readback",
          "content": "{\"before\":{\"4042\":{\"id\":4042,\"name\":\"eqqty-46295399-admin-writeoff\",\"modelId\":2175,\"modelName\":\"eqqty-46295399-admin-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2385\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]},\"4043\":{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}},\"control\":{\"4044\":{\"id\":4044,\"name\":\"eqqty-46295399-writeoff-control\",\"modelId\":2177,\"modelName\":\"eqqty-46295399-writeoff-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2387\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17922,\"name\":\"eqqty-46295399-control-loc_1797431958584_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}},\"after\":{\"4042\":{\"id\":4042,\"name\":\"eqqty-46295399-admin-writeoff\",\"modelId\":2175,\"modelName\":\"eqqty-46295399-admin-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2385\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]},\"4043\":{\"id\":4043,\"name\":\"eqqty-46295399-service-writeoff\",\"modelId\":2176,\"modelName\":\"eqqty-46295399-service-writeoff\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2386\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":635,\"name\":\"eqqty-46295399\"},\"status\":\"RETIRED\",\"state\":\"RETIRED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":17921,\"name\":\"eqqty-46295399-target-loc_1797431957986_T1\"},\"route\":null,\"service\":{\"id\":17924,\"name\":\"eqqty-46295399-service-A-loc_1797431959867_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-46295399 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"c7b6aeae-e58b-40bf-8556-e170ffc50f6c\",\"locationId\":17921,\"expectedGranted\":true}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-013": {
      "label": "dashboard-r1",
      "testCaseId": "TC-EQU-SREQ-UI-013",
      "status": "PASS",
      "durationMs": 15421,
      "executedAt": "2026-12-17T10:12:58",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-013] dashboardAggregateNewRequestBlockOpensExactRequestList",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-013 — aggregate new request block",
          "path": "screenshots/dashboard-r1/ce973c7d-df16-4d31-a406-a7041b912c6b-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-013 — aggregate block opened exact request list",
          "path": "screenshots/dashboard-r1/c8236940-9519-4dd2-a578-6eb7962784da-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-013 - final state",
          "path": "screenshots/dashboard-r1/748de4ca-877e-4a4f-89c8-fdd4c3f7df43-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":59,\"equipment\":{\"id\":4060,\"name\":\"eqqty-1f694a6b-attention\",\"inventoryNumber\":\"EQ-2026-2403\",\"kind\":\"UNIT\",\"category\":{\"id\":644,\"name\":\"eqqty-1f694a6b\"}},\"storage\":{\"id\":17975,\"name\":\"eqqty-1f694a6b-target-loc_1797495160444_T1\"},\"service\":{\"id\":17978,\"name\":\"eqqty-1f694a6b-service-A-loc_1797495162042_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-1f694a6b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:12:45.881574591Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":60,\"equipment\":{\"id\":4061,\"name\":\"eqqty-1f694a6b-attention\",\"inventoryNumber\":\"EQ-2026-2404\",\"kind\":\"UNIT\",\"category\":{\"id\":644,\"name\":\"eqqty-1f694a6b\"}},\"storage\":{\"id\":17975,\"name\":\"eqqty-1f694a6b-target-loc_1797495160444_T1\"},\"service\":{\"id\":17978,\"name\":\"eqqty-1f694a6b-service-A-loc_1797495162042_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-1f694a6b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:12:46.314635018Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "accepted aggregate dashboard UI retest"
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
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-superseded-r1\\combined-latest-results.md"
    }
  },
  "excluded": {
    "TC-EQU-SREQ-API-002": {
      "label": "r1",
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
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-16\\equipment-service-requests-completion-r1\\combined-latest-results.md",
      "classification": "REQUIREMENT_WITHDRAWN",
      "reason": "Вимогу надсилання всім службам вилучено з поточного scope рішенням користувача 16.12.2026: служби вже бачать усе вільне майно. Кейс лишається лише для історії прогонів; попередній FAIL більше не є актуальним продуктовим дефектом."
    }
  },
  "counts": {
    "PASS": 24,
    "FAIL": 10,
    "SKIPPED": 0
  }
}
```

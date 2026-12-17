# Execution evidence

```json
{
  "latest": {
    "TC-EQU-SREQ-API-003": {
      "label": "cancellation-r1",
      "testCaseId": "TC-EQU-SREQ-API-003",
      "status": "PASS",
      "durationMs": 10856,
      "executedAt": "2026-12-17T10:38:54",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-003] cancelRejectResendAndAcceptPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":65,\"equipment\":{\"id\":4066,\"name\":\"eqqty-b547753b-lifecycle\",\"inventoryNumber\":\"EQ-2026-2409\",\"kind\":\"UNIT\",\"category\":{\"id\":647,\"name\":\"eqqty-b547753b\"}},\"storage\":{\"id\":18009,\"name\":\"eqqty-b547753b-target-loc_1797496721277_T1\"},\"service\":{\"id\":18012,\"name\":\"eqqty-b547753b-service-A-loc_1797496722954_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-b547753b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:38:47.510443657Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":66,\"equipment\":{\"id\":4066,\"name\":\"eqqty-b547753b-lifecycle\",\"inventoryNumber\":\"EQ-2026-2409\",\"kind\":\"UNIT\",\"category\":{\"id\":647,\"name\":\"eqqty-b547753b\"}},\"storage\":{\"id\":18009,\"name\":\"eqqty-b547753b-target-loc_1797496721277_T1\"},\"service\":{\"id\":18012,\"name\":\"eqqty-b547753b-service-A-loc_1797496722954_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-b547753b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:38:49.407033092Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Вкажіть причину відхилення\"]}]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":66,\"equipment\":{\"id\":4066,\"name\":\"eqqty-b547753b-lifecycle\",\"inventoryNumber\":\"EQ-2026-2409\",\"kind\":\"UNIT\",\"category\":{\"id\":647,\"name\":\"eqqty-b547753b\"}},\"storage\":{\"id\":18009,\"name\":\"eqqty-b547753b-target-loc_1797496721277_T1\"},\"service\":{\"id\":18012,\"name\":\"eqqty-b547753b-service-A-loc_1797496722954_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-b547753b\",\"reason\":\"Not our category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:38:49.407033Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T08:38:50.689709682Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":67,\"equipment\":{\"id\":4066,\"name\":\"eqqty-b547753b-lifecycle\",\"inventoryNumber\":\"EQ-2026-2409\",\"kind\":\"UNIT\",\"category\":{\"id\":647,\"name\":\"eqqty-b547753b\"}},\"storage\":{\"id\":18009,\"name\":\"eqqty-b547753b-target-loc_1797496721277_T1\"},\"service\":{\"id\":18012,\"name\":\"eqqty-b547753b-service-A-loc_1797496722954_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-b547753b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:38:52.336049932Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":67,\"equipment\":{\"id\":4066,\"name\":\"eqqty-b547753b-lifecycle\",\"inventoryNumber\":\"EQ-2026-2409\",\"kind\":\"UNIT\",\"category\":{\"id\":647,\"name\":\"eqqty-b547753b\"}},\"storage\":{\"id\":18009,\"name\":\"eqqty-b547753b-target-loc_1797496721277_T1\"},\"service\":{\"id\":18012,\"name\":\"eqqty-b547753b-service-A-loc_1797496722954_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-b547753b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:38:52.336050Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T08:38:52.964429973Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-003": {
      "label": "marking-r2",
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 19630,
      "executedAt": "2026-12-17T12:05:13",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 — private not mine",
          "path": "screenshots/marking-r2/55c692df-2000-4464-b14d-df13898961a0-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 — claim confirmation",
          "path": "screenshots/marking-r2/0f6ffc11-054b-40d5-ba02-7a61990115c2-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 - final state",
          "path": "screenshots/marking-r2/dbf16b00-f4cd-4331-ad11-7639f18eb604-attachment.png"
        }
      ],
      "attachments": [],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-005": {
      "label": "cancellation-r1",
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "PASS",
      "durationMs": 12544,
      "executedAt": "2026-12-17T10:39:31",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-005] cancelledRequestShowsCancelledStatusAndNoDecisions",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-005 — cancelled request read only",
          "path": "screenshots/cancellation-r1/b48b48f3-4a42-43a0-b886-f13a67233c30-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-005 - final state",
          "path": "screenshots/cancellation-r1/d0aae61d-3fb4-4287-ab35-08637cf2e2c6-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":68,\"equipment\":{\"id\":4068,\"name\":\"eqqty-8103b38f-cancel-ui\",\"inventoryNumber\":\"EQ-2026-2411\",\"kind\":\"UNIT\",\"category\":{\"id\":648,\"name\":\"eqqty-8103b38f\"}},\"storage\":{\"id\":18015,\"name\":\"eqqty-8103b38f-target-loc_1797496750610_T1\"},\"service\":{\"id\":18018,\"name\":\"eqqty-8103b38f-service-A-loc_1797496757750_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-8103b38f\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:39:21.509622077Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-004": {
      "label": "marking-r2",
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "PASS",
      "durationMs": 8084,
      "executedAt": "2026-12-17T12:05:38",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-004] previousRejectionWarningDoesNotBlockResend",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-004 — previous rejection warning permits resend",
          "path": "screenshots/marking-r2/0e1f7102-6af3-45d9-9549-a13d93c40823-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-004 - final state",
          "path": "screenshots/marking-r2/edc44b59-5706-43e6-9f16-cf88af54c5c5-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":73,\"equipment\":{\"id\":4097,\"name\":\"eqqty-03a37e99-warnings\",\"inventoryNumber\":\"EQ-2026-2426\",\"kind\":\"UNIT\",\"category\":{\"id\":662,\"name\":\"eqqty-03a37e99\"}},\"storage\":{\"id\":18107,\"name\":\"eqqty-03a37e99-target-loc_1797501928341_T1\"},\"service\":{\"id\":18110,\"name\":\"eqqty-03a37e99-service-A-loc_1797501929557_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-03a37e99\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T10:05:30.932750673Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":73,\"equipment\":{\"id\":4097,\"name\":\"eqqty-03a37e99-warnings\",\"inventoryNumber\":\"EQ-2026-2426\",\"kind\":\"UNIT\",\"category\":{\"id\":662,\"name\":\"eqqty-03a37e99\"}},\"storage\":{\"id\":18107,\"name\":\"eqqty-03a37e99-target-loc_1797501928341_T1\"},\"service\":{\"id\":18110,\"name\":\"eqqty-03a37e99-service-A-loc_1797501929557_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-03a37e99\",\"reason\":\"not our responsibility\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T10:05:30.932751Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T10:05:31.583698094Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-006": {
      "label": "rejection-r1",
      "testCaseId": "TC-EQU-SREQ-UI-006",
      "status": "PASS",
      "durationMs": 11483,
      "executedAt": "2026-12-17T10:22:59",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-006] rejectionRequiresReasonAndLocationShowsIt",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-006 — missing rejection reason",
          "path": "screenshots/rejection-r1/525dadb9-a720-4ad6-902f-dbbbdfa9989b-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 — persisted rejection on location",
          "path": "screenshots/rejection-r1/d6273baf-3770-413d-a65a-f968532d4a2e-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 - final state",
          "path": "screenshots/rejection-r1/5ed58e98-9e32-4132-ba17-1bf67b0b9a9b-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":64,\"equipment\":{\"id\":4064,\"name\":\"eqqty-2879e41a-reject-ui\",\"inventoryNumber\":\"EQ-2026-2407\",\"kind\":\"UNIT\",\"category\":{\"id\":646,\"name\":\"eqqty-2879e41a\"}},\"storage\":{\"id\":17987,\"name\":\"eqqty-2879e41a-target-loc_1797495765784_T1\"},\"service\":{\"id\":17990,\"name\":\"eqqty-2879e41a-service-A-loc_1797495767458_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-2879e41a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:51.385809061Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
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
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-015": {
      "label": "marking-r2",
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "PASS",
      "durationMs": 45399,
      "executedAt": "2026-12-17T12:04:28",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 — own service category ready to save",
          "path": "screenshots/marking-r2/f13adfa9-cb6a-4419-ab28-9c3631485c88-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 — service classification saved",
          "path": "screenshots/marking-r2/676700dd-4822-450b-8fcc-ee014cd2ce45-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 - final state",
          "path": "screenshots/marking-r2/4d7c2cce-23cc-4ced-8242-d950febe0eac-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Service category assignment",
          "content": "{\"updated\":2,\"skipped\":[]}"
        },
        {
          "name": "Service marking and category readback",
          "content": "{\"categories\":{\"categories\":[{\"id\":2,\"name\":\"eqqty-ccda4d22-own-classification\",\"equipmentCount\":3,\"createdAt\":\"2026-12-17T10:04:20.462036Z\"}],\"withoutCategory\":0},\"control\":{\"4094\":{\"id\":4094,\"name\":\"eqqty-ccda4d22-category-control\",\"modelId\":2222,\"modelName\":\"eqqty-ccda4d22-category-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2423\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18091,\"name\":\"eqqty-ccda4d22-target-loc_1797501820301_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]}},\"request\":{\"id\":72,\"equipment\":{\"id\":4091,\"name\":\"eqqty-ccda4d22-mark-request\",\"inventoryNumber\":\"EQ-2026-2420\",\"kind\":\"UNIT\",\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"}},\"storage\":{\"id\":18091,\"name\":\"eqqty-ccda4d22-target-loc_1797501820301_T1\"},\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-ccda4d22\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T10:03:52.001550Z\",\"decidedBy\":\"autotest-permission-76a0e75747bc\",\"decidedAt\":\"2026-12-17T10:04:13.006878Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},\"before\":{\"4091\":{\"id\":4091,\"name\":\"eqqty-ccda4d22-mark-request\",\"modelId\":2219,\"modelName\":\"eqqty-ccda4d22-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2420\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18091,\"name\":\"eqqty-ccda4d22-target-loc_1797501820301_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]},\"4092\":{\"id\":4092,\"name\":\"eqqty-ccda4d22-mark-direct\",\"modelId\":2220,\"modelName\":\"eqqty-ccda4d22-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2421\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":660,\"name\":\"eqqty-ccda4d22-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18092,\"name\":\"eqqty-ccda4d22-control-loc_1797501820783_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]},\"4093\":{\"id\":4093,\"name\":\"eqqty-ccda4d22-own-category\",\"modelId\":2221,\"modelName\":\"eqqty-ccda4d22-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2422\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"route\":null,\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]}},\"after\":{\"4091\":{\"id\":4091,\"name\":\"eqqty-ccda4d22-mark-request\",\"modelId\":2219,\"modelName\":\"eqqty-ccda4d22-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2420\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18091,\"name\":\"eqqty-ccda4d22-target-loc_1797501820301_T1\"},\"route\":null,\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"serviceCategory\":{\"id\":2,\"name\":\"eqqty-ccda4d22-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]},\"4092\":{\"id\":4092,\"name\":\"eqqty-ccda4d22-mark-direct\",\"modelId\":2220,\"modelName\":\"eqqty-ccda4d22-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2421\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":660,\"name\":\"eqqty-ccda4d22-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18092,\"name\":\"eqqty-ccda4d22-control-loc_1797501820783_T1\"},\"route\":null,\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"serviceCategory\":{\"id\":2,\"name\":\"eqqty-ccda4d22-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]},\"4093\":{\"id\":4093,\"name\":\"eqqty-ccda4d22-own-category\",\"modelId\":2221,\"modelName\":\"eqqty-ccda4d22-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2422\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"route\":null,\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"serviceCategory\":{\"id\":2,\"name\":\"eqqty-ccda4d22-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4093,\"name\":\"eqqty-ccda4d22-own-category\",\"modelId\":2221,\"modelName\":\"eqqty-ccda4d22-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2422\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"route\":null,\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ccda4d22 description\",\"assignments\":[]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":72,\"equipment\":{\"id\":4091,\"name\":\"eqqty-ccda4d22-mark-request\",\"inventoryNumber\":\"EQ-2026-2420\",\"kind\":\"UNIT\",\"category\":{\"id\":659,\"name\":\"eqqty-ccda4d22\"}},\"storage\":{\"id\":18091,\"name\":\"eqqty-ccda4d22-target-loc_1797501820301_T1\"},\"service\":{\"id\":18094,\"name\":\"eqqty-ccda4d22-service-A-loc_1797501821997_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-ccda4d22\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T10:03:52.001549894Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"expectedGranted\":true,\"locationId\":18094,\"actorId\":\"48770f7b-dd3c-43a9-a944-ec9ae7bd1e7f\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":18091,\"actorId\":\"48770f7b-dd3c-43a9-a944-ec9ae7bd1e7f\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":18092,\"actorId\":\"48770f7b-dd3c-43a9-a944-ec9ae7bd1e7f\"}"
        }
      ],
      "provenance": "previous invocation",
      "baselineEvidence": "docs\\audits\\2026-12-17\\equipment-service-requests-marking-r1\\combined-latest-results.md"
    },
    "TC-EQU-SREQ-UI-016": {
      "label": "remote-category-ui-r1",
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 41996,
      "executedAt": "2026-12-17T12:16:21",
      "errorMessage": "ПРОДУКТОВИЙ UI-БЛОКЕР: довідник служби показує 2 одиниці без категорії, але реальний перехід /equipment?serviceCategory=none надсилає storageIds=A разом із serviceId=A і показує лише фізично власну одиницю. Віддалене marked майно видно в assets, у його картці немає Редагувати. Права equipment.update A=true, physical target/control=false перевірені; категорія успішно створена через UI. Bulk select/category/save для remote недосяжні; жодного API assign, GET serviceCategory=null, фізичні й контрольні дані незмінні.\n[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/remote-category-ui-r1/1d2bc494-aaf3-4f03-a5e5-31d265dc291c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/remote-category-ui-r1/43056f00-0954-4f55-b60a-2ac1b61edffd-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/remote-category-ui-r1/dc308618-9b90-4976-9768-2c2d49ef71cf-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — actual uncategorized equipment link destination",
          "path": "screenshots/remote-category-ui-r1/813f3121-3224-433c-8609-39fdea8efcc7-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-category-ui-r1/1435afe5-b2a0-474e-a392-2e80a2333dae-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Remote service category UI evidence",
          "content": "{\"serviceId\":18120,\"categoryId\":3,\"categoryList\":{\"categories\":[{\"id\":3,\"name\":\"eqqty-d41dc6e5-remote-ui-classification\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T10:16:09.824250Z\"}],\"withoutCategory\":2},\"before\":{\"4098\":{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]},\"4099\":{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}},\"ui\":{\"remoteVisible\":false,\"ownVisible\":true,\"linkedListUrl\":\"https://dev.cukerochka.sbs/equipment?serviceCategory=none\",\"remoteDetailEditVisible\":false},\"remoteId\":4098,\"ownId\":4099,\"physicalLocationId\":18117,\"uiRequests\":[{\"url\":\"https://dev.cukerochka.sbs/server/api/v1/equipment/grouped?page=0&size=100&name=&states=IN_STOCK&states=ISSUED&states=ASSIGNED&states=IN_REPAIR&states=IN_MODIFICATION&storageIds=18120&nonSeries=false&serviceId=18120&serviceCategoryNotSet=true&sort=name%2CASC%2Cignorecase\",\"body\":\"\",\"method\":\"GET\"}],\"afterBeforeAssignment\":{\"4098\":{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]},\"4099\":{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4098,\"name\":\"eqqty-d41dc6e5-remote-ui-category\",\"modelId\":2226,\"modelName\":\"eqqty-d41dc6e5-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2427\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18117,\"name\":\"eqqty-d41dc6e5-target-loc_1797502536317_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4099,\"name\":\"eqqty-d41dc6e5-own-ui-category\",\"modelId\":2227,\"modelName\":\"eqqty-d41dc6e5-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2428\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":663,\"name\":\"eqqty-d41dc6e5\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"route\":null,\"service\":{\"id\":18120,\"name\":\"eqqty-d41dc6e5-service-A-loc_1797502538001_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-d41dc6e5 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18120}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"effective\":{\"equipment.read\":true,\"location.read\":true},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18117}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18117}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"effective\":{\"equipment.update\":false},\"actorId\":\"d3b7b4da-8f2e-4fee-9a33-939b7a82ba91\",\"locationId\":18118}"
        }
      ],
      "provenance": "remote service category UI verification"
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
    "PASS": 28,
    "FAIL": 8,
    "SKIPPED": 0
  }
}
```

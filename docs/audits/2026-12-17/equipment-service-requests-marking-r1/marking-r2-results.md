# Execution evidence

```json
{
  "label": "marking-r2",
  "source": "target\\equipment-service-requests-marking-r2",
  "totals": {
    "ignored": "0",
    "total": "3",
    "passed": "3",
    "failed": "0",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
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
      ]
    },
    {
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
      "attachments": []
    },
    {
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
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=18094, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[72], services=[18094, 18095], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ccda4d22, locations=[18090, 18091, 18092, 18093], deleted equipment=[4094, 4091, 4092], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18100, 18101], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-5844ae7d, locations=[18096, 18097, 18098, 18099], deleted equipment=[4095, 4096], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[73, 74], services=[18110, 18111], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-03a37e99, locations=[18106, 18107, 18108, 18109], deleted equipment=[4097], retained retired history=[], errors=0"
    }
  ]
}
```

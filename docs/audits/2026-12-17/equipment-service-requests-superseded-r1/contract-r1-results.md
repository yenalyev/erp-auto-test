# Execution evidence

```json
{
  "label": "contract-r1",
  "source": "target\\equipment-service-requests-contract-r1",
  "totals": {
    "ignored": "0",
    "total": "4",
    "passed": "3",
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
    }
  ],
  "tests": [
    {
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
      ]
    },
    {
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
      ]
    },
    {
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
      ]
    },
    {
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
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[58], services=[17972, 17973], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a32fd4bf, locations=[17968, 17969, 17970, 17971], deleted equipment=[4059], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[57], services=[17966, 17967], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-95ea568d, locations=[17962, 17963, 17964, 17965], deleted equipment=[4057, 4058], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[55, 56], services=[17960, 17961], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-83ab2f8a, locations=[17956, 17957, 17958, 17959], deleted equipment=[4055, 4056], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[53, 54], services=[17954, 17955], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-892eee20, locations=[17950, 17951, 17952, 17953], deleted equipment=[4053, 4054], retained retired history=[], errors=0"
    }
  ]
}
```

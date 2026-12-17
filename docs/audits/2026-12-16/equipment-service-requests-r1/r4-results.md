# Execution evidence

```json
{
  "label": "r4",
  "source": "target\\equipment-service-requests-r4",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "2",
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
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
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
      ]
    },
    {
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
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[29, 28, 27], services=[17708, 17709], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8640ed3d, locations=[17704, 17705, 17706, 17707], deleted equipment=[3931, 3932, 3933, 3934], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[24, 25, 26], services=[17702, 17703], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7a0db5ab, locations=[17698, 17699, 17700, 17701], deleted equipment=[3927, 3928, 3929, 3930], errors=0"
    }
  ]
}
```

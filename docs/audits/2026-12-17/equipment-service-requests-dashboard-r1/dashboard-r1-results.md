# Execution evidence

```json
{
  "label": "dashboard-r1",
  "source": "target\\equipment-service-requests-dashboard-r1",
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
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[59, 60], services=[17978, 17979], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1f694a6b, locations=[17974, 17975, 17976, 17977], deleted equipment=[4060, 4061], retained retired history=[], errors=0"
    }
  ]
}
```

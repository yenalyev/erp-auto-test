# Execution evidence

```json
{
  "label": "rejection-r1",
  "source": "target\\equipment-service-requests-rejection-r1",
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
      "testCaseId": "TC-EQU-SREQ-API-003",
      "status": "PASS",
      "durationMs": 11726,
      "executedAt": "2026-12-17T10:22:30",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-003] cancelRejectResendAndAcceptPersist",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":61,\"equipment\":{\"id\":4062,\"name\":\"eqqty-74940ddc-lifecycle\",\"inventoryNumber\":\"EQ-2026-2405\",\"kind\":\"UNIT\",\"category\":{\"id\":645,\"name\":\"eqqty-74940ddc\"}},\"storage\":{\"id\":17981,\"name\":\"eqqty-74940ddc-target-loc_1797495735953_T1\"},\"service\":{\"id\":17984,\"name\":\"eqqty-74940ddc-service-A-loc_1797495737717_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-74940ddc\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:22.653593866Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":null,\"messages\":[\"Запит уже змінили. Оновіть сторінку\"]}]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":62,\"equipment\":{\"id\":4062,\"name\":\"eqqty-74940ddc-lifecycle\",\"inventoryNumber\":\"EQ-2026-2405\",\"kind\":\"UNIT\",\"category\":{\"id\":645,\"name\":\"eqqty-74940ddc\"}},\"storage\":{\"id\":17981,\"name\":\"eqqty-74940ddc-target-loc_1797495735953_T1\"},\"service\":{\"id\":17984,\"name\":\"eqqty-74940ddc-service-A-loc_1797495737717_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-74940ddc\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:24.814418496Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Вкажіть причину відхилення\"]}]}"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":62,\"equipment\":{\"id\":4062,\"name\":\"eqqty-74940ddc-lifecycle\",\"inventoryNumber\":\"EQ-2026-2405\",\"kind\":\"UNIT\",\"category\":{\"id\":645,\"name\":\"eqqty-74940ddc\"}},\"storage\":{\"id\":17981,\"name\":\"eqqty-74940ddc-target-loc_1797495735953_T1\"},\"service\":{\"id\":17984,\"name\":\"eqqty-74940ddc-service-A-loc_1797495737717_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-74940ddc\",\"reason\":\"Not our category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:24.814418Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T08:22:26.193070894Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":63,\"equipment\":{\"id\":4062,\"name\":\"eqqty-74940ddc-lifecycle\",\"inventoryNumber\":\"EQ-2026-2405\",\"kind\":\"UNIT\",\"category\":{\"id\":645,\"name\":\"eqqty-74940ddc\"}},\"storage\":{\"id\":17981,\"name\":\"eqqty-74940ddc-target-loc_1797495735953_T1\"},\"service\":{\"id\":17984,\"name\":\"eqqty-74940ddc-service-A-loc_1797495737717_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-74940ddc\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:27.886384679Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":63,\"equipment\":{\"id\":4062,\"name\":\"eqqty-74940ddc-lifecycle\",\"inventoryNumber\":\"EQ-2026-2405\",\"kind\":\"UNIT\",\"category\":{\"id\":645,\"name\":\"eqqty-74940ddc\"}},\"storage\":{\"id\":17981,\"name\":\"eqqty-74940ddc-target-loc_1797495735953_T1\"},\"service\":{\"id\":17984,\"name\":\"eqqty-74940ddc-service-A-loc_1797495737717_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-74940ddc\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T08:22:27.886385Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T08:22:28.538042337Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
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
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[64], services=[17990, 17991], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-2879e41a, locations=[17986, 17987, 17988, 17989], deleted equipment=[4064, 4065], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[61, 62, 63], services=[17984, 17985], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-74940ddc, locations=[17980, 17981, 17982, 17983], deleted equipment=[4062, 4063], retained retired history=[], errors=0"
    }
  ]
}
```

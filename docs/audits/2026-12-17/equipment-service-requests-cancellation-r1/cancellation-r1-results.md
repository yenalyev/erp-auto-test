# Execution evidence

```json
{
  "label": "cancellation-r1",
  "source": "target\\equipment-service-requests-cancellation-r1",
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
      ]
    },
    {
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
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[68], services=[18018, 18019], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8103b38f, locations=[18014, 18015, 18016, 18017], deleted equipment=[4068, 4069], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[65, 66, 67], services=[18012, 18013], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b547753b, locations=[18008, 18009, 18010, 18011], deleted equipment=[4066, 4067], retained retired history=[], errors=0"
    }
  ]
}
```

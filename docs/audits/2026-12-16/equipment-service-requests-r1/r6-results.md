# Execution evidence

```json
{
  "label": "r6",
  "source": "target\\equipment-service-requests-r6",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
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
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-UI-007",
      "status": "FAIL",
      "durationMs": 16736,
      "executedAt": "2026-12-16T15:31:29",
      "errorMessage": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(\"eqqty-5cb0703a-location-status\")).first().getByText(\"На локації\", new Locator.GetByTextOptions().setExact(true))",
      "name": "[TC-EQU-SREQ-UI-007] markedEquipmentKeepsOnLocationStatusLabel",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-007 — marked equipment status on location",
          "path": "screenshots/r6/e59bfbaf-0a12-495b-ac0b-961d4f59db0d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-007 - failure",
          "path": "screenshots/r6/42ebd7a7-28bd-48e1-89b0-c8a84ee13b0d-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":33,\"equipment\":{\"id\":3960,\"name\":\"eqqty-5cb0703a-location-status\",\"inventoryNumber\":\"EQ-2026-2306\",\"kind\":\"UNIT\",\"category\":{\"id\":602,\"name\":\"eqqty-5cb0703a\"}},\"storage\":{\"id\":17757,\"name\":\"eqqty-5cb0703a-target-loc_1797427869377_T1\"},\"service\":{\"id\":17760,\"name\":\"eqqty-5cb0703a-service-A-loc_1797427871267_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-5cb0703a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:31:15.999163483Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":33,\"equipment\":{\"id\":3960,\"name\":\"eqqty-5cb0703a-location-status\",\"inventoryNumber\":\"EQ-2026-2306\",\"kind\":\"UNIT\",\"category\":{\"id\":602,\"name\":\"eqqty-5cb0703a\"}},\"storage\":{\"id\":17757,\"name\":\"eqqty-5cb0703a-target-loc_1797427869377_T1\"},\"service\":{\"id\":17760,\"name\":\"eqqty-5cb0703a-service-A-loc_1797427871267_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-5cb0703a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:31:15.999163Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:31:16.970790754Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[33], services=[17760, 17761], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-5cb0703a, locations=[17756, 17757, 17758, 17759], deleted equipment=[3960], errors=0"
    }
  ]
}
```

# Execution evidence

```json
{
  "label": "remote-category-adjacent-20261218-r2",
  "source": "target\\remote-category-adjacent-20261218-r2",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "1",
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
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 8747,
      "executedAt": "2026-12-18T13:01:34",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-012] markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Service overview",
          "content": "{\"service\":{\"id\":20043,\"name\":\"eqqty-6c658f9d-service-A-loc_1797591684578_T1\"},\"categories\":[\"eqqty-6c658f9d\"],\"total\":{\"assets\":2,\"kits\":0,\"units\":2},\"inStock\":0,\"inRepair\":0,\"issued\":{\"count\":2,\"locations\":2,\"responsibles\":0},\"incompleteKits\":0,\"needsAttention\":0,\"locations\":[{\"storage\":{\"id\":20041,\"name\":\"eqqty-6c658f9d-control-loc_1797591683343_T1\"},\"count\":1},{\"storage\":{\"id\":20040,\"name\":\"eqqty-6c658f9d-target-loc_1797591682874_T1\"},\"count\":1}]}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4635,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2919\",\"serialNumber\":null,\"name\":\"eqqty-6c658f9d-dashboard-a\",\"category\":{\"id\":927,\"name\":\"eqqty-6c658f9d\"},\"serviceCategory\":null,\"storage\":{\"id\":20040,\"name\":\"eqqty-6c658f9d-target-loc_1797591682874_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        },
        {
          "name": "Service assets by location",
          "content": "{\"content\":[{\"id\":4636,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2920\",\"serialNumber\":null,\"name\":\"eqqty-6c658f9d-dashboard-b\",\"category\":{\"id\":927,\"name\":\"eqqty-6c658f9d\"},\"serviceCategory\":null,\"storage\":{\"id\":20041,\"name\":\"eqqty-6c658f9d-control-loc_1797591683343_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "FAIL",
      "durationMs": 60557,
      "executedAt": "2026-12-18T13:02:52",
      "errorMessage": "TEST/PRODUCT ROUTE MISMATCH: /equipment now opens service dashboard in service workspace. Legacy list helper times out before category selection; not proof of category API defect. API-012 independently executed. Category assignment part unverified.\nTimeout 30000ms exceeded",
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "broken",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 - failure",
          "path": "screenshots/remote-category-adjacent-20261218-r2/f0a6dd6a-3090-4aa6-9abb-2784c47965ca-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4640,\"name\":\"eqqty-91c71f05-own-category\",\"modelId\":2716,\"modelName\":\"eqqty-91c71f05-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2924\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":928,\"name\":\"eqqty-91c71f05\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20049,\"name\":\"eqqty-91c71f05-service-A-loc_1797591711625_T1\"},\"route\":null,\"service\":{\"id\":20049,\"name\":\"eqqty-91c71f05-service-A-loc_1797591711625_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-91c71f05 description\",\"assignments\":[]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":135,\"equipment\":{\"id\":4638,\"name\":\"eqqty-91c71f05-mark-request\",\"inventoryNumber\":\"EQ-2026-2922\",\"kind\":\"UNIT\",\"category\":{\"id\":928,\"name\":\"eqqty-91c71f05\"}},\"storage\":{\"id\":20046,\"name\":\"eqqty-91c71f05-target-loc_1797591710408_T1\"},\"service\":{\"id\":20049,\"name\":\"eqqty-91c71f05-service-A-loc_1797591711625_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-91c71f05\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T11:01:58.290394668Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"b911cefa-cb79-4319-9c5e-7a76ec96b070\",\"locationId\":20049,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"b911cefa-cb79-4319-9c5e-7a76ec96b070\",\"locationId\":20046,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"b911cefa-cb79-4319-9c5e-7a76ec96b070\",\"locationId\":20047,\"expectedGranted\":false}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[20043, 20044], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6c658f9d, locations=[20039, 20040, 20041, 20042], deleted equipment=[4635, 4637, 4636], retained retired history=[], errors=0"
    },
    {
      "name": "Service category cleanup",
      "content": "service=20049, own categories deleted=0, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[135], services=[20049, 20050], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-91c71f05, locations=[20045, 20046, 20047, 20048], deleted equipment=[4641, 4638, 4639], retained retired history=[], errors=0"
    }
  ]
}
```

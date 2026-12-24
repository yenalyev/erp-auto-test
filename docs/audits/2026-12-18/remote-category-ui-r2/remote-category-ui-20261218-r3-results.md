# Execution evidence

```json
{
  "label": "remote-category-ui-20261218-r3",
  "source": "target\\remote-category-ui-20261218-r3",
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
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 43751,
      "executedAt": "2026-12-18T13:05:24",
      "errorMessage": "UI count does not navigate to selectable service equipment. Category/save/reopen after remote UI save not reached. See Remote category navigation readback and screenshots.\nPage URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/remote-category-ui-20261218-r3/67c50dd4-46be-4b99-9d32-a0560e8f4278-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/remote-category-ui-20261218-r3/6bd93822-89d2-47db-a2b5-ab6354d024a4-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/remote-category-ui-20261218-r3/cf344150-65ea-476b-8c6c-af6ad63e216a-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — uncategorized count navigation",
          "path": "screenshots/remote-category-ui-20261218-r3/99436131-f539-4d93-bda6-87da7ad54812-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-category-ui-20261218-r3/37a38cff-0d5b-41b1-ad43-1a88d5eda6fa-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4642,\"name\":\"eqqty-1d1467a4-remote-ui-category\",\"modelId\":2718,\"modelName\":\"eqqty-1d1467a4-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2926\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":930,\"name\":\"eqqty-1d1467a4\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20052,\"name\":\"eqqty-1d1467a4-target-loc_1797591878035_T1\"},\"route\":null,\"service\":{\"id\":20055,\"name\":\"eqqty-1d1467a4-service-A-loc_1797591879773_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-1d1467a4 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4643,\"name\":\"eqqty-1d1467a4-own-ui-category\",\"modelId\":2719,\"modelName\":\"eqqty-1d1467a4-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2927\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":930,\"name\":\"eqqty-1d1467a4\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20055,\"name\":\"eqqty-1d1467a4-service-A-loc_1797591879773_T1\"},\"route\":null,\"service\":{\"id\":20055,\"name\":\"eqqty-1d1467a4-service-A-loc_1797591879773_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-1d1467a4 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"locationId\":20055,\"actorId\":\"e9de1275-2252-4a03-9bbb-da1c50431821\",\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.update\":true}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"locationId\":20055,\"actorId\":\"e9de1275-2252-4a03-9bbb-da1c50431821\",\"effective\":{\"equipment.service.update\":true}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":true,\"locationId\":20052,\"actorId\":\"e9de1275-2252-4a03-9bbb-da1c50431821\",\"effective\":{\"equipment.read\":true,\"location.read\":true}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"locationId\":20052,\"actorId\":\"e9de1275-2252-4a03-9bbb-da1c50431821\",\"effective\":{\"equipment.update\":false}}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"expectedGranted\":false,\"locationId\":20053,\"actorId\":\"e9de1275-2252-4a03-9bbb-da1c50431821\",\"effective\":{\"equipment.update\":false}}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=20055, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[20055, 20056], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1d1467a4, locations=[20051, 20052, 20053, 20054], deleted equipment=[4642, 4644], retained retired history=[], errors=0"
    }
  ]
}
```

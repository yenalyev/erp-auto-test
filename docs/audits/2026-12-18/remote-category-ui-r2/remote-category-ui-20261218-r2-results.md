# Execution evidence

```json
{
  "label": "remote-category-ui-20261218-r2",
  "source": "target\\remote-category-ui-20261218-r2",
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
      "durationMs": 71571,
      "executedAt": "2026-12-18T13:01:49",
      "errorMessage": "UI count is static: clicking two uncategorized units leaves category directory open, list wait times out. Product route blocker, not the previously observed storageIds filtering. Refined assertion/readback in r3.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4567627179347377438\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByPlaceholder(\"Пошук за назвою, інв.№, S/N\") to be visible\n",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "broken",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/remote-category-ui-20261218-r2/235ffa88-b1b1-4140-8de3-7d1536a30f51-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/remote-category-ui-20261218-r2/adb819c1-fe36-431d-9b1e-7afefd335603-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/remote-category-ui-20261218-r2/a2807fcf-ff1f-4433-873f-fa87c74c13a4-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-category-ui-20261218-r2/0cf81aa2-0e1d-412f-8e72-a183a38712ba-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4632,\"name\":\"eqqty-ffe290bc-remote-ui-category\",\"modelId\":2708,\"modelName\":\"eqqty-ffe290bc-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2916\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":926,\"name\":\"eqqty-ffe290bc\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20034,\"name\":\"eqqty-ffe290bc-target-loc_1797591635307_T1\"},\"route\":null,\"service\":{\"id\":20037,\"name\":\"eqqty-ffe290bc-service-A-loc_1797591637288_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ffe290bc description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4633,\"name\":\"eqqty-ffe290bc-own-ui-category\",\"modelId\":2709,\"modelName\":\"eqqty-ffe290bc-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2917\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":926,\"name\":\"eqqty-ffe290bc\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20037,\"name\":\"eqqty-ffe290bc-service-A-loc_1797591637288_T1\"},\"route\":null,\"service\":{\"id\":20037,\"name\":\"eqqty-ffe290bc-service-A-loc_1797591637288_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ffe290bc description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.update\":true},\"actorId\":\"6b491b72-90d2-4847-bd4d-c6213b7ca272\",\"locationId\":20037,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.update\":true},\"actorId\":\"6b491b72-90d2-4847-bd4d-c6213b7ca272\",\"locationId\":20037,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.read\":true,\"location.read\":true},\"actorId\":\"6b491b72-90d2-4847-bd4d-c6213b7ca272\",\"locationId\":20034,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"6b491b72-90d2-4847-bd4d-c6213b7ca272\",\"locationId\":20034,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"6b491b72-90d2-4847-bd4d-c6213b7ca272\",\"locationId\":20035,\"expectedGranted\":false}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=20037, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[20037, 20038], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ffe290bc, locations=[20033, 20034, 20035, 20036], deleted equipment=[4632, 4634], retained retired history=[], errors=0"
    }
  ]
}
```

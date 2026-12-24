# Execution evidence

```json
{
  "label": "remote-only-service-20261218-r1",
  "source": "target\\remote-only-service-20261218-r1",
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
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "PASS",
      "durationMs": 33512,
      "executedAt": "2026-12-18T14:18:26",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndRemoteServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 — category created for remote-only service",
          "path": "screenshots/remote-only-service-20261218-r1/d61d1a38-0de3-4873-b2ef-b174a0ca58be-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 — service classification saved",
          "path": "screenshots/remote-only-service-20261218-r1/c773555c-6fe1-4c65-aa61-a81813339528-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 - final state",
          "path": "screenshots/remote-only-service-20261218-r1/7119a553-12b8-4983-a9c1-62bd40da93a4-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Service category assignment",
          "content": "{\"updated\":2,\"skipped\":[]}"
        },
        {
          "name": "Service marking and category readback",
          "content": "{\"after\":{\"4664\":{\"id\":4664,\"name\":\"eqqty-4c0c0fbe-mark-request\",\"modelId\":2733,\"modelName\":\"eqqty-4c0c0fbe-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2948\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":934,\"name\":\"eqqty-4c0c0fbe\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20082,\"name\":\"eqqty-4c0c0fbe-target-loc_1797596270175_T1\"},\"route\":null,\"service\":{\"id\":20085,\"name\":\"eqqty-4c0c0fbe-service-A-loc_1797596271843_T1\"},\"serviceCategory\":{\"id\":110,\"name\":\"eqqty-4c0c0fbe-remote-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-4c0c0fbe description\",\"assignments\":[]},\"4665\":{\"id\":4665,\"name\":\"eqqty-4c0c0fbe-mark-direct\",\"modelId\":2734,\"modelName\":\"eqqty-4c0c0fbe-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2949\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":935,\"name\":\"eqqty-4c0c0fbe-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20083,\"name\":\"eqqty-4c0c0fbe-control-loc_1797596270661_T1\"},\"route\":null,\"service\":{\"id\":20085,\"name\":\"eqqty-4c0c0fbe-service-A-loc_1797596271843_T1\"},\"serviceCategory\":{\"id\":110,\"name\":\"eqqty-4c0c0fbe-remote-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-4c0c0fbe description\",\"assignments\":[]}},\"before\":{\"4664\":{\"id\":4664,\"name\":\"eqqty-4c0c0fbe-mark-request\",\"modelId\":2733,\"modelName\":\"eqqty-4c0c0fbe-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2948\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":934,\"name\":\"eqqty-4c0c0fbe\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20082,\"name\":\"eqqty-4c0c0fbe-target-loc_1797596270175_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-4c0c0fbe description\",\"assignments\":[]},\"4665\":{\"id\":4665,\"name\":\"eqqty-4c0c0fbe-mark-direct\",\"modelId\":2734,\"modelName\":\"eqqty-4c0c0fbe-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2949\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":935,\"name\":\"eqqty-4c0c0fbe-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20083,\"name\":\"eqqty-4c0c0fbe-control-loc_1797596270661_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-4c0c0fbe description\",\"assignments\":[]}},\"request\":{\"id\":137,\"equipment\":{\"id\":4664,\"name\":\"eqqty-4c0c0fbe-mark-request\",\"inventoryNumber\":\"EQ-2026-2948\",\"kind\":\"UNIT\",\"category\":{\"id\":934,\"name\":\"eqqty-4c0c0fbe\"}},\"storage\":{\"id\":20082,\"name\":\"eqqty-4c0c0fbe-target-loc_1797596270175_T1\"},\"service\":{\"id\":20085,\"name\":\"eqqty-4c0c0fbe-service-A-loc_1797596271843_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-4c0c0fbe\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T12:17:58.541240Z\",\"decidedBy\":\"autotest-permission-490f9840cac7\",\"decidedAt\":\"2026-12-18T12:18:14.277259Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},\"control\":{\"4666\":{\"id\":4666,\"name\":\"eqqty-4c0c0fbe-category-control\",\"modelId\":2735,\"modelName\":\"eqqty-4c0c0fbe-category-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2950\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":934,\"name\":\"eqqty-4c0c0fbe\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20082,\"name\":\"eqqty-4c0c0fbe-target-loc_1797596270175_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-4c0c0fbe description\",\"assignments\":[]}},\"categories\":{\"categories\":[{\"id\":110,\"name\":\"eqqty-4c0c0fbe-remote-classification\",\"equipmentCount\":2,\"createdAt\":\"2026-12-18T12:18:19.529171Z\"}],\"withoutCategory\":0}}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":137,\"equipment\":{\"id\":4664,\"name\":\"eqqty-4c0c0fbe-mark-request\",\"inventoryNumber\":\"EQ-2026-2948\",\"kind\":\"UNIT\",\"category\":{\"id\":934,\"name\":\"eqqty-4c0c0fbe\"}},\"storage\":{\"id\":20082,\"name\":\"eqqty-4c0c0fbe-target-loc_1797596270175_T1\"},\"service\":{\"id\":20085,\"name\":\"eqqty-4c0c0fbe-service-A-loc_1797596271843_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-4c0c0fbe\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T12:17:58.541239693Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"actorId\":\"c1f4a6a4-80d5-4c7e-95dd-61e510598c83\",\"locationId\":20085,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"c1f4a6a4-80d5-4c7e-95dd-61e510598c83\",\"locationId\":20082,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"c1f4a6a4-80d5-4c7e-95dd-61e510598c83\",\"locationId\":20083,\"expectedGranted\":false}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 48843,
      "executedAt": "2026-12-18T14:19:36",
      "errorMessage": "Page URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/remote-only-service-20261218-r1/beeaf889-a77b-47f3-a98f-7fea0b057ab6-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/remote-only-service-20261218-r1/afda378a-0984-41e4-a487-9e079ed6ba7c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/remote-only-service-20261218-r1/b1805141-def9-4b44-a08f-bfbfd31cbb72-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — uncategorized count navigation",
          "path": "screenshots/remote-only-service-20261218-r1/cf98481d-10c9-4ea6-8163-5e853b6096e3-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/remote-only-service-20261218-r1/4952c39d-70dd-4e8f-9d27-37584edb312b-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Edit service",
          "content": "{\"id\":4667,\"name\":\"eqqty-3f6b61f4-remote-ui-category\",\"modelId\":2736,\"modelName\":\"eqqty-3f6b61f4-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2951\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":936,\"name\":\"eqqty-3f6b61f4\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20088,\"name\":\"eqqty-3f6b61f4-target-loc_1797596325600_T1\"},\"route\":null,\"service\":{\"id\":20091,\"name\":\"eqqty-3f6b61f4-service-A-loc_1797596327265_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-3f6b61f4 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4668,\"name\":\"eqqty-3f6b61f4-other-remote-ui-category\",\"modelId\":2737,\"modelName\":\"eqqty-3f6b61f4-other-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2952\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":936,\"name\":\"eqqty-3f6b61f4\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20089,\"name\":\"eqqty-3f6b61f4-control-loc_1797596326006_T1\"},\"route\":null,\"service\":{\"id\":20091,\"name\":\"eqqty-3f6b61f4-service-A-loc_1797596327265_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-3f6b61f4 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4670,\"name\":\"eqqty-3f6b61f4-foreign-ui-category\",\"modelId\":2739,\"modelName\":\"eqqty-3f6b61f4-foreign-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2954\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":936,\"name\":\"eqqty-3f6b61f4\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":20089,\"name\":\"eqqty-3f6b61f4-control-loc_1797596326006_T1\"},\"route\":null,\"service\":{\"id\":20092,\"name\":\"eqqty-3f6b61f4-service-B-loc_1797596327604_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-3f6b61f4 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true,\"equipment.service.update\":true},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20091,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.update\":true},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20091,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.read\":true,\"location.read\":true},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20088,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.read\":true,\"location.read\":true},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20089,\"expectedGranted\":true}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20088,\"expectedGranted\":false}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"actorId\":\"8226c051-d9c9-4df2-a1a9-698af759aba0\",\"locationId\":20089,\"expectedGranted\":false}"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service category cleanup",
      "content": "service=20091, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[20091, 20092], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3f6b61f4, locations=[20087, 20088, 20089, 20090], deleted equipment=[4669, 4667, 4670, 4668], retained retired history=[], errors=0"
    },
    {
      "name": "Service category cleanup",
      "content": "service=20085, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[137], services=[20085, 20086], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-4c0c0fbe, locations=[20081, 20082, 20083, 20084], deleted equipment=[4666, 4664, 4665], retained retired history=[], errors=0"
    }
  ]
}
```

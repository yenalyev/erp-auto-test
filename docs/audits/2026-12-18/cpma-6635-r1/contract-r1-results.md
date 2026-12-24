# Execution evidence

```json
{
  "label": "contract-r1",
  "source": "target\\cpma-6635-dev-20261218-contract-r1",
  "totals": {
    "ignored": "0",
    "total": "13",
    "passed": "12",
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
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "PASS",
      "durationMs": 49274,
      "executedAt": "2026-12-18T10:56:31",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-010] locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Write-off by unauthorized actor=DYNAMIC_LOCATION_OWNER, marked=false",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Write-off by unauthorized actor=DYNAMIC_LOCATION_OWNER, marked=true",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Write-off by unauthorized actor=DYNAMIC_GLOBAL_ACTOR, marked=false",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Write-off by unauthorized actor=DYNAMIC_GLOBAL_ACTOR, marked=true",
          "content": "Немає права списувати це майно"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true},\"expectedGranted\":true,\"locationId\":19460,\"actorId\":\"8cbfbda3-2905-46ee-a318-d82a53b5f19d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"expectedGranted\":false,\"locationId\":19460,\"actorId\":\"8cbfbda3-2905-46ee-a318-d82a53b5f19d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service-request.decide\":false},\"expectedGranted\":false,\"locationId\":19466,\"actorId\":\"8cbfbda3-2905-46ee-a318-d82a53b5f19d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"expectedGranted\":true,\"locationId\":19460,\"actorId\":\"b5b37374-b15b-4b64-a238-a2199480904e\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service-request.decide\":true},\"expectedGranted\":true,\"locationId\":19468,\"actorId\":\"b5b37374-b15b-4b64-a238-a2199480904e\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service-request.decide\":false},\"expectedGranted\":false,\"locationId\":19466,\"actorId\":\"b5b37374-b15b-4b64-a238-a2199480904e\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.service.manage\":false},\"expectedGranted\":false,\"locationId\":19460,\"actorId\":\"b5b37374-b15b-4b64-a238-a2199480904e\"}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-014",
      "status": "PASS",
      "durationMs": 6253,
      "executedAt": "2026-12-18T10:57:00",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-014] otherServiceClaimSupersedesRequestWithTakingServiceReason",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Request after another service claim",
          "content": "{id=88, equipment={id=4439, name=eqqty-49e694e6-taken-by-other, inventoryNumber=EQ-2026-2723, kind=UNIT, category={id=835, name=eqqty-49e694e6}}, storage={id=19478, name=eqqty-49e694e6-target-loc_1797584212476_T1}, service={id=19481, name=eqqty-49e694e6-service-A-loc_1797584213717_T1}, status=SUPERSEDED, comment=eqqty-49e694e6, reason=Прийнято службою eqqty-49e694e6-service-B-loc_1797584214026_T1, createdBy=vector, createdAt=2026-12-18T08:56:56.147440Z, decidedBy=vector, decidedAt=2026-12-18T08:56:58.210070Z, version=1, canCancel=false, canDecide=false}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":88,\"equipment\":{\"id\":4439,\"name\":\"eqqty-49e694e6-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2723\",\"kind\":\"UNIT\",\"category\":{\"id\":835,\"name\":\"eqqty-49e694e6\"}},\"storage\":{\"id\":19478,\"name\":\"eqqty-49e694e6-target-loc_1797584212476_T1\"},\"service\":{\"id\":19481,\"name\":\"eqqty-49e694e6-service-A-loc_1797584213717_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-49e694e6\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:56:56.147439651Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":89,\"equipment\":{\"id\":4440,\"name\":\"eqqty-49e694e6-taken-by-other\",\"inventoryNumber\":\"EQ-2026-2724\",\"kind\":\"UNIT\",\"category\":{\"id\":835,\"name\":\"eqqty-49e694e6\"}},\"storage\":{\"id\":19478,\"name\":\"eqqty-49e694e6-target-loc_1797584212476_T1\"},\"service\":{\"id\":19481,\"name\":\"eqqty-49e694e6-service-A-loc_1797584213717_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-49e694e6\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:56:56.554026193Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Майно «eqqty-49e694e6-taken-by-other (EQ-2026-2723)» вже позначене іншою службою.\"]}]}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-001",
      "status": "PASS",
      "durationMs": 7255,
      "executedAt": "2026-12-18T10:57:21",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-001] threeUnitsCreateThreeIndependentRequests",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":92,\"equipment\":{\"id\":4443,\"name\":\"eqqty-276a6e70-three\",\"inventoryNumber\":\"EQ-2026-2727\",\"kind\":\"UNIT\",\"category\":{\"id\":837,\"name\":\"eqqty-276a6e70\"}},\"storage\":{\"id\":19487,\"name\":\"eqqty-276a6e70-target-loc_1797584232588_T1\"},\"service\":{\"id\":19492,\"name\":\"eqqty-276a6e70-service-A-loc_1797584233816_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-276a6e70\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:19.411405773Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":93,\"equipment\":{\"id\":4444,\"name\":\"eqqty-276a6e70-three\",\"inventoryNumber\":\"EQ-2026-2728\",\"kind\":\"UNIT\",\"category\":{\"id\":837,\"name\":\"eqqty-276a6e70\"}},\"storage\":{\"id\":19487,\"name\":\"eqqty-276a6e70-target-loc_1797584232588_T1\"},\"service\":{\"id\":19492,\"name\":\"eqqty-276a6e70-service-A-loc_1797584233816_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-276a6e70\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:19.412870485Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true},{\"id\":94,\"equipment\":{\"id\":4445,\"name\":\"eqqty-276a6e70-three\",\"inventoryNumber\":\"EQ-2026-2729\",\"kind\":\"UNIT\",\"category\":{\"id\":837,\"name\":\"eqqty-276a6e70\"}},\"storage\":{\"id\":19487,\"name\":\"eqqty-276a6e70-target-loc_1797584232588_T1\"},\"service\":{\"id\":19492,\"name\":\"eqqty-276a6e70-service-A-loc_1797584233816_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-276a6e70\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:19.414426649Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "PASS",
      "durationMs": 42463,
      "executedAt": "2026-12-18T10:58:22",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-015] acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-015 — own service category ready to save",
          "path": "screenshots/contract-r1/beab2797-fa4c-4504-bb72-4988a89fae49-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 — service classification saved",
          "path": "screenshots/contract-r1/7863f8d1-b788-436e-866e-85507ef1177a-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-015 - final state",
          "path": "screenshots/contract-r1/5595d740-397c-4d87-89d9-75ae65c011a7-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Service category assignment",
          "content": "{\"updated\":2,\"skipped\":[]}"
        },
        {
          "name": "Service marking and category readback",
          "content": "{\"categories\":{\"categories\":[{\"id\":55,\"name\":\"eqqty-a20a22b2-own-classification\",\"equipmentCount\":3,\"createdAt\":\"2026-12-18T08:58:11.985383Z\"}],\"withoutCategory\":0},\"control\":{\"4454\":{\"id\":4454,\"name\":\"eqqty-a20a22b2-category-control\",\"modelId\":2560,\"modelName\":\"eqqty-a20a22b2-category-control\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2738\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19502,\"name\":\"eqqty-a20a22b2-target-loc_1797584257512_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]}},\"request\":{\"id\":97,\"equipment\":{\"id\":4451,\"name\":\"eqqty-a20a22b2-mark-request\",\"inventoryNumber\":\"EQ-2026-2735\",\"kind\":\"UNIT\",\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"}},\"storage\":{\"id\":19502,\"name\":\"eqqty-a20a22b2-target-loc_1797584257512_T1\"},\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-a20a22b2\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:45.073706Z\",\"decidedBy\":\"autotest-permission-a93a7c519c02\",\"decidedAt\":\"2026-12-18T08:58:03.869267Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},\"before\":{\"4451\":{\"id\":4451,\"name\":\"eqqty-a20a22b2-mark-request\",\"modelId\":2557,\"modelName\":\"eqqty-a20a22b2-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2735\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19502,\"name\":\"eqqty-a20a22b2-target-loc_1797584257512_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]},\"4452\":{\"id\":4452,\"name\":\"eqqty-a20a22b2-mark-direct\",\"modelId\":2558,\"modelName\":\"eqqty-a20a22b2-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2736\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":840,\"name\":\"eqqty-a20a22b2-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19503,\"name\":\"eqqty-a20a22b2-control-loc_1797584257832_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]},\"4453\":{\"id\":4453,\"name\":\"eqqty-a20a22b2-own-category\",\"modelId\":2559,\"modelName\":\"eqqty-a20a22b2-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2737\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"route\":null,\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]}},\"after\":{\"4451\":{\"id\":4451,\"name\":\"eqqty-a20a22b2-mark-request\",\"modelId\":2557,\"modelName\":\"eqqty-a20a22b2-mark-request\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2735\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19502,\"name\":\"eqqty-a20a22b2-target-loc_1797584257512_T1\"},\"route\":null,\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"serviceCategory\":{\"id\":55,\"name\":\"eqqty-a20a22b2-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]},\"4452\":{\"id\":4452,\"name\":\"eqqty-a20a22b2-mark-direct\",\"modelId\":2558,\"modelName\":\"eqqty-a20a22b2-mark-direct\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2736\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":840,\"name\":\"eqqty-a20a22b2-other-category\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19503,\"name\":\"eqqty-a20a22b2-control-loc_1797584257832_T1\"},\"route\":null,\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"serviceCategory\":{\"id\":55,\"name\":\"eqqty-a20a22b2-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]},\"4453\":{\"id\":4453,\"name\":\"eqqty-a20a22b2-own-category\",\"modelId\":2559,\"modelName\":\"eqqty-a20a22b2-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2737\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"route\":null,\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"serviceCategory\":{\"id\":55,\"name\":\"eqqty-a20a22b2-own-classification\"},\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4453,\"name\":\"eqqty-a20a22b2-own-category\",\"modelId\":2559,\"modelName\":\"eqqty-a20a22b2-own-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2737\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"route\":null,\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a20a22b2 description\",\"assignments\":[]}"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":97,\"equipment\":{\"id\":4451,\"name\":\"eqqty-a20a22b2-mark-request\",\"inventoryNumber\":\"EQ-2026-2735\",\"kind\":\"UNIT\",\"category\":{\"id\":839,\"name\":\"eqqty-a20a22b2\"}},\"storage\":{\"id\":19502,\"name\":\"eqqty-a20a22b2-target-loc_1797584257512_T1\"},\"service\":{\"id\":19505,\"name\":\"eqqty-a20a22b2-service-A-loc_1797584258991_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-a20a22b2\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:57:45.073706395Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"expectedGranted\":true,\"locationId\":19505,\"actorId\":\"7a917d51-3f2a-44e1-8353-0a0e21815c95\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":19502,\"actorId\":\"7a917d51-3f2a-44e1-8353-0a0e21815c95\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":19503,\"actorId\":\"7a917d51-3f2a-44e1-8353-0a0e21815c95\"}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-001",
      "status": "PASS",
      "durationMs": 13621,
      "executedAt": "2026-12-18T10:59:05",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-001] bulkEditCreatesIndependentRequestsWithoutNavigation",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-001 — service and three selected units",
          "path": "screenshots/contract-r1/bf51b8ab-3f21-4bb7-a6af-3d5ef960ec60-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-001 — independent request badges",
          "path": "screenshots/contract-r1/c704de28-fcba-4b57-8188-ecce74f330c4-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-001 - final state",
          "path": "screenshots/contract-r1/d85feb84-ba5a-426a-b563-f72c741d7808-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "PASS",
      "durationMs": 14235,
      "executedAt": "2026-12-18T10:59:37",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-005] cancelledRequestShowsCancelledStatusAndNoDecisions",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-005 — cancelled request read only",
          "path": "screenshots/contract-r1/2e9e9694-3111-4f56-ab90-5220bf43010c-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-005 - final state",
          "path": "screenshots/contract-r1/1f00b4b9-1ea7-4ac9-aad9-f9debb8b9f47-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":101,\"equipment\":{\"id\":4462,\"name\":\"eqqty-ea27f8d7-cancel-ui\",\"inventoryNumber\":\"EQ-2026-2746\",\"kind\":\"UNIT\",\"category\":{\"id\":845,\"name\":\"eqqty-ea27f8d7\"}},\"storage\":{\"id\":19532,\"name\":\"eqqty-ea27f8d7-target-loc_1797584360379_T1\"},\"service\":{\"id\":19535,\"name\":\"eqqty-ea27f8d7-service-A-loc_1797584361975_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-ea27f8d7\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:59:25.685709162Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-013",
      "status": "PASS",
      "durationMs": 17271,
      "executedAt": "2026-12-18T11:00:10",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-013] dashboardAggregateNewRequestBlockOpensExactRequestList",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-013 — aggregate new request block",
          "path": "screenshots/contract-r1/20a4f101-2b3e-42bc-bac5-34cbbc4b2dc3-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-013 — aggregate block opened exact request list",
          "path": "screenshots/contract-r1/7b1fe36f-2b20-4434-9fb7-d4b8553775a3-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-013 - final state",
          "path": "screenshots/contract-r1/686bd55f-76e9-468a-b41d-7a664034afc5-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":102,\"equipment\":{\"id\":4468,\"name\":\"eqqty-fafbf814-attention\",\"inventoryNumber\":\"EQ-2026-2752\",\"kind\":\"UNIT\",\"category\":{\"id\":848,\"name\":\"eqqty-fafbf814\"}},\"storage\":{\"id\":19550,\"name\":\"eqqty-fafbf814-target-loc_1797584390125_T1\"},\"service\":{\"id\":19553,\"name\":\"eqqty-fafbf814-service-A-loc_1797584391902_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-fafbf814\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:59:55.091840824Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":103,\"equipment\":{\"id\":4469,\"name\":\"eqqty-fafbf814-attention\",\"inventoryNumber\":\"EQ-2026-2753\",\"kind\":\"UNIT\",\"category\":{\"id\":848,\"name\":\"eqqty-fafbf814\"}},\"storage\":{\"id\":19550,\"name\":\"eqqty-fafbf814-target-loc_1797584390125_T1\"},\"service\":{\"id\":19553,\"name\":\"eqqty-fafbf814-service-A-loc_1797584391902_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-fafbf814\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:59:55.601716335Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-002",
      "status": "PASS",
      "durationMs": 21334,
      "executedAt": "2026-12-18T11:00:47",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-002] eligibilityAndNoChangePreserveExistingRequests",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-002 — eligible and skipped equipment",
          "path": "screenshots/contract-r1/0ac6bb76-5e13-4438-aefe-965692d58178-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-002 - final state",
          "path": "screenshots/contract-r1/8ee4d4e7-b8bf-4e02-8014-d2775dbad488-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":104,\"equipment\":{\"id\":4475,\"name\":\"eqqty-0b2bf31b-pending\",\"inventoryNumber\":\"EQ-2026-2759\",\"kind\":\"UNIT\",\"category\":{\"id\":850,\"name\":\"eqqty-0b2bf31b\"}},\"storage\":{\"id\":19562,\"name\":\"eqqty-0b2bf31b-target-loc_1797584424421_T1\"},\"service\":{\"id\":19565,\"name\":\"eqqty-0b2bf31b-service-A-loc_1797584425795_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-0b2bf31b\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:00:30.126082464Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-007",
      "status": "PASS",
      "durationMs": 8963,
      "executedAt": "2026-12-18T11:01:15",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-007] markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-007 — marked equipment status on location",
          "path": "screenshots/contract-r1/a50f0177-9445-4d79-84e6-be14185e003e-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-007 - final state",
          "path": "screenshots/contract-r1/5d4cb5a4-8250-425f-a9e2-ec87e9ab1260-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":106,\"equipment\":{\"id\":4478,\"name\":\"eqqty-83e2db62-location-status\",\"inventoryNumber\":\"EQ-2026-2762\",\"kind\":\"UNIT\",\"category\":{\"id\":854,\"name\":\"eqqty-83e2db62\"}},\"storage\":{\"id\":19586,\"name\":\"eqqty-83e2db62-target-loc_1797584463622_T1\"},\"service\":{\"id\":19589,\"name\":\"eqqty-83e2db62-service-A-loc_1797584465581_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-83e2db62\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:08.323174726Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":106,\"equipment\":{\"id\":4478,\"name\":\"eqqty-83e2db62-location-status\",\"inventoryNumber\":\"EQ-2026-2762\",\"kind\":\"UNIT\",\"category\":{\"id\":854,\"name\":\"eqqty-83e2db62\"}},\"storage\":{\"id\":19586,\"name\":\"eqqty-83e2db62-target-loc_1797584463622_T1\"},\"service\":{\"id\":19589,\"name\":\"eqqty-83e2db62-service-A-loc_1797584465581_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-83e2db62\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:08.323175Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T09:01:09.231949072Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "PASS",
      "durationMs": 10252,
      "executedAt": "2026-12-18T11:01:39",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-004] previousRejectionWarningDoesNotBlockResend",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-004 — previous rejection warning permits resend",
          "path": "screenshots/contract-r1/784027d9-45c5-4603-a777-8d8bcc56ac8a-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-004 - final state",
          "path": "screenshots/contract-r1/27a58496-321c-4a86-a3a8-ae40a52af782-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":108,\"equipment\":{\"id\":4482,\"name\":\"eqqty-d79e0359-warnings\",\"inventoryNumber\":\"EQ-2026-2766\",\"kind\":\"UNIT\",\"category\":{\"id\":856,\"name\":\"eqqty-d79e0359\"}},\"storage\":{\"id\":19598,\"name\":\"eqqty-d79e0359-target-loc_1797584487288_T1\"},\"service\":{\"id\":19601,\"name\":\"eqqty-d79e0359-service-A-loc_1797584488747_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-d79e0359\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:30.332717508Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":108,\"equipment\":{\"id\":4482,\"name\":\"eqqty-d79e0359-warnings\",\"inventoryNumber\":\"EQ-2026-2766\",\"kind\":\"UNIT\",\"category\":{\"id\":856,\"name\":\"eqqty-d79e0359\"}},\"storage\":{\"id\":19598,\"name\":\"eqqty-d79e0359-target-loc_1797584487288_T1\"},\"service\":{\"id\":19601,\"name\":\"eqqty-d79e0359-service-A-loc_1797584488747_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-d79e0359\",\"reason\":\"not our responsibility\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:30.332718Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T09:01:30.923672297Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-006",
      "status": "PASS",
      "durationMs": 13100,
      "executedAt": "2026-12-18T11:02:07",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-006] rejectionRequiresReasonAndLocationShowsIt",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-006 — missing rejection reason",
          "path": "screenshots/contract-r1/b7fcdd15-092e-480e-855e-48f8bc420e1b-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 — persisted rejection on location",
          "path": "screenshots/contract-r1/f10207a8-3410-4c90-8fe0-46d6c95cd154-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 - final state",
          "path": "screenshots/contract-r1/136e1860-84d0-4cfd-86fe-46384b22fce7-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":110,\"equipment\":{\"id\":4485,\"name\":\"eqqty-b35a985a-reject-ui\",\"inventoryNumber\":\"EQ-2026-2769\",\"kind\":\"UNIT\",\"category\":{\"id\":858,\"name\":\"eqqty-b35a985a\"}},\"storage\":{\"id\":19610,\"name\":\"eqqty-b35a985a-target-loc_1797584511519_T1\"},\"service\":{\"id\":19613,\"name\":\"eqqty-b35a985a-service-A-loc_1797584513326_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-b35a985a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:01:57.038229076Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 45385,
      "executedAt": "2026-12-18T11:03:07",
      "errorMessage": "[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false",
      "name": "[TC-EQU-SREQ-UI-016] remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-016 — category created and two units without category",
          "path": "screenshots/contract-r1/a1aee093-3bc6-4978-95ec-1c1bb4ef02bb-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote unit is visible in service assets",
          "path": "screenshots/contract-r1/8cc23ca2-9d99-4bb0-b7d0-fbf01ac69183-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — remote detail and available actions",
          "path": "screenshots/contract-r1/cf5f6165-916c-4754-8243-c2a936e3fc7d-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 — actual uncategorized equipment link destination",
          "path": "screenshots/contract-r1/167b0533-1b50-4ef7-8b85-9ece41f93a08-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-016 - failure",
          "path": "screenshots/contract-r1/b56a4e35-7136-45d9-9f6c-33eaf0e98911-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Remote service category UI evidence",
          "content": "{\"uiRequests\":[{\"body\":\"\",\"url\":\"https://dev.cukerochka.sbs/server/api/v1/equipment/grouped?page=0&size=100&name=&states=IN_STOCK&states=ISSUED&states=ASSIGNED&states=IN_REPAIR&states=IN_MODIFICATION&storageIds=19631&nonSeries=false&serviceId=19631&serviceCategoryNotSet=true&sort=name%2CASC%2Cignorecase\",\"method\":\"GET\"}],\"physicalLocationId\":19628,\"ownId\":4490,\"remoteId\":4489,\"ui\":{\"ownVisible\":true,\"remoteVisible\":false,\"remoteDetailEditVisible\":false,\"linkedListUrl\":\"https://dev.cukerochka.sbs/equipment?serviceCategory=none\"},\"before\":{\"4489\":{\"id\":4489,\"name\":\"eqqty-a303ed92-remote-ui-category\",\"modelId\":2592,\"modelName\":\"eqqty-a303ed92-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2773\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19628,\"name\":\"eqqty-a303ed92-target-loc_1797584540103_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]},\"4490\":{\"id\":4490,\"name\":\"eqqty-a303ed92-own-ui-category\",\"modelId\":2593,\"modelName\":\"eqqty-a303ed92-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2774\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]}},\"categoryList\":{\"categories\":[{\"id\":69,\"name\":\"eqqty-a303ed92-remote-ui-classification\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T09:02:52.782125Z\"}],\"withoutCategory\":2},\"categoryId\":69,\"serviceId\":19631,\"afterBeforeAssignment\":{\"4489\":{\"id\":4489,\"name\":\"eqqty-a303ed92-remote-ui-category\",\"modelId\":2592,\"modelName\":\"eqqty-a303ed92-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2773\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19628,\"name\":\"eqqty-a303ed92-target-loc_1797584540103_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]},\"4490\":{\"id\":4490,\"name\":\"eqqty-a303ed92-own-ui-category\",\"modelId\":2593,\"modelName\":\"eqqty-a303ed92-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2774\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]}}}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4489,\"name\":\"eqqty-a303ed92-remote-ui-category\",\"modelId\":2592,\"modelName\":\"eqqty-a303ed92-remote-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2773\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19628,\"name\":\"eqqty-a303ed92-target-loc_1797584540103_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]}"
        },
        {
          "name": "Edit service",
          "content": "{\"id\":4490,\"name\":\"eqqty-a303ed92-own-ui-category\",\"modelId\":2593,\"modelName\":\"eqqty-a303ed92-own-ui-category\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2774\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":861,\"name\":\"eqqty-a303ed92\"},\"status\":\"AVAILABLE\",\"state\":\"IN_STOCK\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"route\":null,\"service\":{\"id\":19631,\"name\":\"eqqty-a303ed92-service-A-loc_1797584541348_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-a303ed92 description\",\"assignments\":[]}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":true,\"equipment.read\":true},\"expectedGranted\":true,\"locationId\":19631,\"actorId\":\"224ebc91-3c78-49e6-9913-cf5de582eb1d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.read\":true,\"location.read\":true},\"expectedGranted\":true,\"locationId\":19628,\"actorId\":\"224ebc91-3c78-49e6-9913-cf5de582eb1d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":19628,\"actorId\":\"224ebc91-3c78-49e6-9913-cf5de582eb1d\"}"
        },
        {
          "name": "Role prerequisites",
          "content": "{\"effective\":{\"equipment.update\":false},\"expectedGranted\":false,\"locationId\":19629,\"actorId\":\"224ebc91-3c78-49e6-9913-cf5de582eb1d\"}"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-010",
      "status": "PASS",
      "durationMs": 27449,
      "executedAt": "2026-12-18T11:03:58",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-010] requestTabsAndBulkDecisionsPreserveIndependentStatuses",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-010 — bulk independent rejection",
          "path": "screenshots/contract-r1/bc7435ea-0cf3-4ede-b4d0-73c22e40a163-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-010 - final state",
          "path": "screenshots/contract-r1/26f38e94-5df0-4eb6-ba9a-278e42e276a7-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":112,\"equipment\":{\"id\":4502,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2786\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:36.920627638Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":113,\"equipment\":{\"id\":4503,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2787\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:37.688364986Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":114,\"equipment\":{\"id\":4504,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2788\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:38.497806994Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":115,\"equipment\":{\"id\":4505,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2789\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:39.328031017Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":116,\"equipment\":{\"id\":4506,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2790\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:40.360797929Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":117,\"equipment\":{\"id\":4507,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2791\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:40.722818726Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":118,\"equipment\":{\"id\":4508,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2792\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:41.189690638Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":116,\"equipment\":{\"id\":4506,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2790\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-cb3d614a\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:40.360798Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T09:03:42.152352352Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false},{\"id\":117,\"equipment\":{\"id\":4507,\"name\":\"eqqty-cb3d614a-request-bulk\",\"inventoryNumber\":\"EQ-2026-2791\",\"kind\":\"UNIT\",\"category\":{\"id\":867,\"name\":\"eqqty-cb3d614a\"}},\"storage\":{\"id\":19664,\"name\":\"eqqty-cb3d614a-target-loc_1797584608163_T1\"},\"service\":{\"id\":19669,\"name\":\"eqqty-cb3d614a-service-A-loc_1797584609824_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-cb3d614a\",\"reason\":\"control rejection\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:03:40.722819Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T09:03:42.164338413Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[108, 109], services=[19601, 19602], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d79e0359, locations=[19597, 19598, 19599, 19600], deleted equipment=[4482], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[102, 103], services=[19553, 19554], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-fafbf814, locations=[19549, 19550, 19551, 19552], deleted equipment=[4468, 4469], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[100, 99, 98], services=[19518, 19519], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d38e7739, locations=[19514, 19515, 19516, 19517], deleted equipment=[4457, 4458, 4459, 4460], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[110], services=[19613, 19614], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b35a985a, locations=[19609, 19610, 19611, 19612], deleted equipment=[4485, 4486], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[101], services=[19535, 19536], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ea27f8d7, locations=[19531, 19532, 19533, 19534], deleted equipment=[4462, 4464], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[104, 105], services=[19565, 19566], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-0b2bf31b, locations=[19561, 19562, 19563, 19564], deleted equipment=[4475, 4474, 4473], retained retired history=[], errors=0"
    },
    {
      "name": "Service category cleanup",
      "content": "service=19505, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[97], services=[19505, 19506], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a20a22b2, locations=[19501, 19502, 19503, 19504], deleted equipment=[4454, 4451, 4452], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[88, 89], services=[19481, 19482], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-49e694e6, locations=[19477, 19478, 19479, 19480], deleted equipment=[4439, 4440], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[106], services=[19589, 19590], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-83e2db62, locations=[19585, 19586, 19587, 19588], deleted equipment=[4478], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19466, 19468], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-bda529f0, locations=[19459, 19460, 19461, 19462], deleted equipment=[4436, 4435, 4434, 4433, 4432], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[112, 113, 114, 115, 116, 117, 118], services=[19669, 19671], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-cb3d614a, locations=[19663, 19664, 19665, 19666], deleted equipment=[4502, 4503, 4504, 4505, 4506, 4507, 4508], retained retired history=[], errors=0"
    },
    {
      "name": "Service category cleanup",
      "content": "service=19631, own categories deleted=1, readback empty=true"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[19631, 19632], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-a303ed92, locations=[19627, 19628, 19629, 19630], deleted equipment=[4489, 4491], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[92, 93, 94], services=[19492, 19494], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-276a6e70, locations=[19485, 19487, 19489, 19490], deleted equipment=[4443, 4444, 4445, 4447], retained retired history=[], errors=0"
    }
  ]
}
```

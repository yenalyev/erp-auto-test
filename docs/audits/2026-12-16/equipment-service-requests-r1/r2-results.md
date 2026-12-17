# Execution evidence

```json
{
  "label": "r2",
  "source": "target\\equipment-service-requests-r2",
  "totals": {
    "ignored": "0",
    "total": "8",
    "passed": "2",
    "failed": "6",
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
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "FAIL",
      "durationMs": 29172,
      "executedAt": "2026-12-16T15:14:46",
      "errorMessage": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Локація не списує marked=false] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 2 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3895, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2243\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2057, \"modelName\"=\"eqqty-de21cdc5-free-retire\", \"name\"=\"eqqty-de21cdc5-free-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"=null, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)\r\n-- failure 3 --\r\n[Локація не списує marked=true] \r\nExpecting actual:\r\n  200\r\nto be in:\r\n  [400, 403]\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:199)\r\n-- failure 4 --\r\n[Відмова не змінює майно] \r\nexpected: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"ISSUED\", \"status\"=\"AVAILABLE\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\n but was: {\"assignments\"=[], \"category\"={\"id\"=576, \"name\"=\"eqqty-de21cdc5\"}, \"currentAssignee\"=null, \"description\"=\"eqqty-de21cdc5 description\", \"hasKitDebt\"=false, \"id\"=3896, \"imagePath\"=null, \"inventoryNumber\"=\"EQ-2026-2244\", \"kind\"=\"UNIT\", \"kit\"=null, \"kitDebtId\"=null, \"kitId\"=null, \"modelId\"=2058, \"modelName\"=\"eqqty-de21cdc5-marked-retire\", \"name\"=\"eqqty-de21cdc5-marked-retire\", \"nonSeries\"=false, \"parameters\"={}, \"provider\"=\"GOVERNMENT\", \"responsiblePerson\"=null, \"route\"=null, \"serialNumber\"=null, \"service\"={\"id\"=17626, \"name\"=\"eqqty-de21cdc5-service-A-loc_1797426855876_T1\"}, \"serviceCategory\"=null, \"state\"=\"RETIRED\", \"status\"=\"RETIRED\", \"storage\"={\"id\"=17623, \"name\"=\"eqqty-de21cdc5-target-loc_1797426854048_T1\"}}\r\nat EquipmentServiceRequestApiTest.locationEditorCannotWriteOffFreeOrMarkedEquipment(EquipmentServiceRequestApiTest.java:200)",
      "name": "[TC-EQU-SREQ-API-010] locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-009",
      "status": "FAIL",
      "durationMs": 38299,
      "executedAt": "2026-12-16T15:15:42",
      "errorMessage": "[Новий запит сповіщає першого користувача служби] \r\nExpected size: 1 but was: 0 in:\r\n[]",
      "name": "[TC-EQU-SREQ-API-009] newRequestNotifiesEveryServiceWorkspaceUser",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": [
        {
          "name": "First workspace user's new-request notifications",
          "content": "[]"
        },
        {
          "name": "Second workspace user's new-request notifications",
          "content": "[]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":16,\"equipment\":{\"id\":3900,\"name\":\"eqqty-81fe3eb9-notification\",\"inventoryNumber\":\"EQ-2026-2248\",\"kind\":\"UNIT\",\"category\":{\"id\":577,\"name\":\"eqqty-81fe3eb9\"}},\"storage\":{\"id\":17629,\"name\":\"eqqty-81fe3eb9-target-loc_1797426902020_T1\"},\"service\":{\"id\":17632,\"name\":\"eqqty-81fe3eb9-service-A-loc_1797426903537_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-81fe3eb9\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:15:26.331311358Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-011",
      "status": "FAIL",
      "durationMs": 29605,
      "executedAt": "2026-12-16T15:16:33",
      "errorMessage": "[{\"errors\":[{\"field\":\"serviceId\",\"messages\":[\"Недостатньо прав для зміни служби майна\"]}]}] \r\nexpected: 200\r\n but was: 400",
      "name": "[TC-EQU-SREQ-API-011] onlyMarkingServiceCanRemoveItsMark",
      "allureStatus": "failed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 28750,
      "executedAt": "2026-12-16T15:17:22",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-006] scopedRolesCannotCrossLocationOrService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "Not allowed"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":17,\"equipment\":{\"id\":3914,\"name\":\"eqqty-e75713ba-allowed\",\"inventoryNumber\":\"EQ-2026-2262\",\"kind\":\"UNIT\",\"category\":{\"id\":583,\"name\":\"eqqty-e75713ba\"}},\"storage\":{\"id\":17657,\"name\":\"eqqty-e75713ba-target-loc_1797427011468_T1\"},\"service\":{\"id\":17660,\"name\":\"eqqty-e75713ba-service-A-loc_1797427012945_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-e75713ba\",\"reason\":null,\"createdBy\":\"autotest-permission-a3b3af8aa89e\",\"createdAt\":\"2026-12-16T13:17:09.166696555Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Decisions",
          "content": "Access Denied"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":17,\"equipment\":{\"id\":3914,\"name\":\"eqqty-e75713ba-allowed\",\"inventoryNumber\":\"EQ-2026-2262\",\"kind\":\"UNIT\",\"category\":{\"id\":583,\"name\":\"eqqty-e75713ba\"}},\"storage\":{\"id\":17657,\"name\":\"eqqty-e75713ba-target-loc_1797427011468_T1\"},\"service\":{\"id\":17660,\"name\":\"eqqty-e75713ba-service-A-loc_1797427012945_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-e75713ba\",\"reason\":null,\"createdBy\":\"autotest-permission-a3b3af8aa89e\",\"createdAt\":\"2026-12-16T13:17:09.166697Z\",\"decidedBy\":\"autotest-permission-ccb5c3b5b48e\",\"decidedAt\":\"2026-12-16T13:17:21.641197088Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "FAIL",
      "durationMs": 36708,
      "executedAt": "2026-12-16T15:18:21",
      "errorMessage": "Помилка тестового confirmation selector; виправлено, повтор — r5.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11461116486442472413\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"service-request-cancel-confirm\\\"]\")\n",
      "name": "[TC-EQU-SREQ-UI-005] cancelledRequestIsReadOnlyWithExplanation",
      "allureStatus": "broken",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-005 - failure",
          "path": "screenshots/r2/207fbdb8-542a-466f-a600-f5a78f08e14d-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":18,\"equipment\":{\"id\":3916,\"name\":\"eqqty-c477721e-cancel-ui\",\"inventoryNumber\":\"EQ-2026-2264\",\"kind\":\"UNIT\",\"category\":{\"id\":584,\"name\":\"eqqty-c477721e\"}},\"storage\":{\"id\":17663,\"name\":\"eqqty-c477721e-target-loc_1797427062399_T1\"},\"service\":{\"id\":17666,\"name\":\"eqqty-c477721e-service-A-loc_1797427064053_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-c477721e\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:17:46.473934608Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 18145,
      "executedAt": "2026-12-16T15:18:53",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-003] freeEquipmentHideRestoreAndClaimThroughUi",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-003 — private not mine",
          "path": "screenshots/r2/0290576c-a4ea-419a-9e48-efb1230d9746-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 — claim confirmation",
          "path": "screenshots/r2/04fb7c51-9567-4a30-87b6-ff01e2ca33c4-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-003 - final state",
          "path": "screenshots/r2/c5bb7364-d98b-49da-adff-f393fa05ff9a-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "FAIL",
      "durationMs": 9288,
      "executedAt": "2026-12-16T15:19:19",
      "errorMessage": "\r\nMultiple Failures (1 failure)\r\n-- failure 1 --\r\n[Категорія поза профілем дає попередження] \r\nExpecting actual:\r\n  \"Редагування виділеного майна\n\nЗміни застосуються до 1 одиницю майна.\n\n1 позиція · 1 од.\n\neqqty-00255188-warnings\n1 од.\nДжерело постачання\nМОУ\n1 од.\nМАРІКЕЙТ\nБГВ\nАРСЕНАЛ\nІнше (волонтери, тощо)\nОсобисте\n\nЗараз у всіх: МОУ\n\nСлужба\neqqty-00255188-service-A-loc_1797427149685_T1\n\neqqty-00255188-service-A-loc_1797427149685_T1 раніше відмовилась від цього майна (1 од.). Запит можна надіслати повторно.\n\nСлужбі «eqqty-00255188-service-A-loc_1797427149685_T1» буде надіслано запит на 1 од. Служба з’явиться в майні після її підтвердження.\n\nКоментар для служби\nСкасувати\nЗберегти\nClose\"\r\nto contain:\r\n  \"не з профілю служби\" \r\nat EquipmentServiceRequestUiTest.previousRejectionAndCategoryWarningsDoNotBlockResend(EquipmentServiceRequestUiTest.java:96)",
      "name": "[TC-EQU-SREQ-UI-004] previousRejectionAndCategoryWarningsDoNotBlockResend",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-004 — rejection and category warnings",
          "path": "screenshots/r2/ab31779e-8a17-4a3d-b9ca-71e65d697152-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-004 - failure",
          "path": "screenshots/r2/cd51e670-0862-4db8-bf9f-f03581ac86f8-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":19,\"equipment\":{\"id\":3919,\"name\":\"eqqty-00255188-warnings\",\"inventoryNumber\":\"EQ-2026-2267\",\"kind\":\"UNIT\",\"category\":{\"id\":586,\"name\":\"eqqty-00255188\"}},\"storage\":{\"id\":17675,\"name\":\"eqqty-00255188-target-loc_1797427148063_T1\"},\"service\":{\"id\":17678,\"name\":\"eqqty-00255188-service-A-loc_1797427149685_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-00255188\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:11.406744918Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":19,\"equipment\":{\"id\":3919,\"name\":\"eqqty-00255188-warnings\",\"inventoryNumber\":\"EQ-2026-2267\",\"kind\":\"UNIT\",\"category\":{\"id\":586,\"name\":\"eqqty-00255188\"}},\"storage\":{\"id\":17675,\"name\":\"eqqty-00255188-target-loc_1797427148063_T1\"},\"service\":{\"id\":17678,\"name\":\"eqqty-00255188-service-A-loc_1797427149685_T1\"},\"status\":\"REJECTED\",\"comment\":\"eqqty-00255188\",\"reason\":\"wrong category\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:11.406745Z\",\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-16T13:19:12.984309560Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-006",
      "status": "FAIL",
      "durationMs": 9455,
      "executedAt": "2026-12-16T15:19:43",
      "errorMessage": "[Порожня причина показує Вкажіть причину відхилення] \r\nExpecting value to be true but was false",
      "name": "[TC-EQU-SREQ-UI-006] rejectionRequiresReasonAndLocationShowsIt",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-006 — missing rejection reason",
          "path": "screenshots/r2/c7bf2162-3ff3-4e01-97d8-71fc4888dbe1-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 — persisted rejection on location",
          "path": "screenshots/r2/e5649453-0349-4726-8272-acdf11cc4750-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-006 - failure",
          "path": "screenshots/r2/6d85e93b-3d46-40da-af89-a34796184886-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":21,\"equipment\":{\"id\":3920,\"name\":\"eqqty-d8398cc2-reject-ui\",\"inventoryNumber\":\"EQ-2026-2268\",\"kind\":\"UNIT\",\"category\":{\"id\":587,\"name\":\"eqqty-d8398cc2\"}},\"storage\":{\"id\":17681,\"name\":\"eqqty-d8398cc2-target-loc_1797427171500_T1\"},\"service\":{\"id\":17684,\"name\":\"eqqty-d8398cc2-service-A-loc_1797427172909_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-d8398cc2\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-16T13:19:34.826193234Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[19, 20], services=[17678, 17679], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-00255188, locations=[17674, 17675, 17676, 17677], deleted equipment=[3919], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[21], services=[17684, 17685], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d8398cc2, locations=[17680, 17681, 17682, 17683], deleted equipment=[3920], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[17], services=[17660, 17661], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-e75713ba, locations=[17656, 17657, 17658, 17659], deleted equipment=[3914, 3915], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17645, 17647], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-100da9ff, locations=[17638, 17639, 17640, 17642], deleted equipment=[3906, 3907], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[18], services=[17666, 17667], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c477721e, locations=[17662, 17663, 17664, 17665], deleted equipment=[3916], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17626, 17627], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-de21cdc5, locations=[17622, 17623, 17624, 17625], deleted equipment=[3896, 3895], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[16], services=[17632, 17633], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-81fe3eb9, locations=[17628, 17629, 17630, 17631], deleted equipment=[3900], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17672, 17673], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-da31a828, locations=[17668, 17669, 17670, 17671], deleted equipment=[3917, 3918], errors=0"
    }
  ]
}
```

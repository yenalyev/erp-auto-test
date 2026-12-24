# tr-user-role-dev-20261218-r2-evidence

```json
{
  "payload": {
    "remoteRunId": "tr-user-role-dev-20261218-r2",
    "suite": "transport-request-role",
    "environment": "dev",
    "runName": "Комірник: заявки на транспорт — tr-user-role-dev-20261218-r2",
    "results": [
      {
        "testCaseId": "TC-TR-ROLE-UI-001",
        "status": "PASS",
        "durationMs": 8328,
        "executedAt": "2026-12-18T10:19:22",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-002",
        "status": "PASS",
        "durationMs": 7521,
        "executedAt": "2026-12-18T10:19:31",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-003",
        "status": "PASS",
        "durationMs": 32621,
        "executedAt": "2026-12-18T10:19:40",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-004",
        "status": "FAIL",
        "durationMs": 35065,
        "executedAt": "2026-12-18T10:20:14",
        "errorMessage": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16472088645336169489\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-my-create\\\"]\")\n\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-005",
        "status": "FAIL",
        "durationMs": 31859,
        "executedAt": "2026-12-18T10:20:50",
        "errorMessage": "\n              Timeout 30000ms exceeded\n            "
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-006",
        "status": "PASS",
        "durationMs": 18924,
        "executedAt": "2026-12-18T10:21:24",
        "errorMessage": null
      }
    ]
  },
  "configuration": [
    {
      "method": "globalSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "baseTestClassSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "arrangeRoles",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "rolePage",
      "status": "PASS",
      "error": null
    },
    {
      "method": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "cleanupRoles",
      "status": "PASS",
      "error": null
    },
    {
      "method": "classTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "method": "globalTeardown",
      "status": "PASS",
      "error": null
    }
  ],
  "attachments": [
    {
      "name": "TC-TR-ROLE-UI-004 - failure",
      "path": "tr-user-role-dev-20261218-r2/ea53c849-fde8-4ab0-b4a7-1a1002b936d9-attachment.png"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-002 — keeper without role",
      "path": "tr-user-role-dev-20261218-r2/ce4a8aef-24f5-4dce-b56e-35dca5275234-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-002 - final state",
      "path": "tr-user-role-dev-20261218-r2/d5a1cb27-b87d-4f5c-a8c5-d57125a92fad-attachment.png"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 403",
      "content": "Access Denied"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-005 — no transport menu",
      "path": "tr-user-role-dev-20261218-r2/f4605c8c-2c3f-4a18-b045-4e519e20d6eb-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-005 - failure",
      "path": "tr-user-role-dev-20261218-r2/5c648958-1e87-41ff-b9c5-3f9f7362c9ec-attachment.png"
    },
    {
      "name": "Transport role catalog",
      "content": "{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"description\":\"Створення заявок на транспорт, перегляд, редагування й скасування власних нових заявок\",\"scopeKind\":\"GLOBAL\",\"system\":true,\"permissionKeys\":[\"logistics-request.create\"],\"permissionCount\":1,\"holdersCount\":1}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"requests\":[],\"resource\":18925,\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\"],\"marker\":\"transport-40a0686f-8\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"requests\":[],\"resource\":18925,\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"3e80682c-c2fa-4971-a569-c9adbf900fa6\"],\"marker\":\"transport-40a0686f-8\"}"
    },
    {
      "name": "LOGISTICS_PALLET_SIZES HTTP 200",
      "content": "[{\"id\":1,\"name\":\"90×120\",\"lengthCm\":120,\"widthCm\":90},{\"id\":2,\"name\":\"110×120\",\"lengthCm\":120,\"widthCm\":110}]"
    },
    {
      "name": "Fixture identifiers",
      "content": "{resource=18925, locations=[19427, 19428, 19429, 19430], marker=transport-40a0686f-8}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7295,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:07.349604Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role cleanup verified",
      "content": "{\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"3e80682c-c2fa-4971-a569-c9adbf900fa6\"],\"requests\":[67,68,69],\"errors\":[]}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_ACCEPT HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:49.120540520Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:49.120541Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_CANCEL HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:49.686337541Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:49.686338Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "Cleanup request 67",
      "content": "{id=67, number=ТР-0067, status=CANCELLED, version=2, fromStorageId=19427, from={name=000-transport-40a0686f-8-from-loc_1797581928081_T1, address=null, addressId=null}, toStorageId=19428, to={name=000-transport-40a0686f-8-to-loc_1797581930983_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=76, position=1, cargoType=PALLET, name=transport-40a0686f-8_1797581933210_T1, resourceId=18925, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-40a0686f-8, declineReason=null, decidedBy=vector, decidedAt=2026-12-18T08:21:49.686338Z, createdBy=autotest-business-unit-owner-f16f804fb4bc, createdAt=2026-12-18T08:19:27.190343Z}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_ACCEPT HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:50.552178273Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:50.552178Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_CANCEL HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:51.143386415Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:51.143386Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "Cleanup request 68",
      "content": "{id=68, number=ТР-0068, status=CANCELLED, version=2, fromStorageId=19427, from={name=000-transport-40a0686f-8-from-loc_1797581928081_T1, address=null, addressId=null}, toStorageId=19428, to={name=000-transport-40a0686f-8-to-loc_1797581930983_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=77, position=1, cargoType=PALLET, name=transport-40a0686f-8_1797581933210_T1, resourceId=18925, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-40a0686f-8, declineReason=null, decidedBy=vector, decidedAt=2026-12-18T08:21:51.143386Z, createdBy=autotest-business-unit-owner-f16f804fb4bc, createdAt=2026-12-18T08:19:43.121823Z}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_ACCEPT HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:51.987300997Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:51.987301Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_CANCEL HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:52.575673255Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:21:52.575673Z\",\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "Cleanup request 69",
      "content": "{id=69, number=ТР-0069, status=CANCELLED, version=2, fromStorageId=19427, from={name=000-transport-40a0686f-8-from-loc_1797581928081_T1, address=null, addressId=null}, toStorageId=19428, to={name=000-transport-40a0686f-8-to-loc_1797581930983_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=78, position=1, cargoType=PALLET, name=transport-40a0686f-8_1797581933210_T1, resourceId=18925, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-40a0686f-8, declineReason=null, decidedBy=vector, decidedAt=2026-12-18T08:21:52.575673Z, createdBy=autotest-business-unit-owner-f16f804fb4bc, createdAt=2026-12-18T08:20:03.662418Z}"
    },
    {
      "name": "Cleanup resource 18925",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19427",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19428",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19429",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19430",
      "content": "active=false"
    },
    {
      "name": "TC-TR-ROLE-UI-001 — keeper with named role",
      "path": "tr-user-role-dev-20261218-r2/53e5c906-ead1-4382-b236-a4a40442a9a9-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-001 - final state",
      "path": "tr-user-role-dev-20261218-r2/7da3b19b-f8ee-4e1c-8905-5b38bae99ab8-attachment.png"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7295,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:07.349604Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"requests\":[67],\"resource\":18925,\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"3e80682c-c2fa-4971-a569-c9adbf900fa6\"],\"marker\":\"transport-40a0686f-8\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[],\"page\":{\"size\":500,\"number\":0,\"totalElements\":0,\"totalPages\":0}}"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343437Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-006 — submit after role revocation",
      "path": "tr-user-role-dev-20261218-r2/5ff71700-ba7b-4b69-9d6b-c9ec57f85532-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-006 - final state",
      "path": "tr-user-role-dev-20261218-r2/d2ee4297-849c-4169-b0d0-a6d8a3b0ba72-attachment.png"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7298,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:21:41.402793Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "TC-TR-ROLE-UI-003 — role revoked",
      "path": "tr-user-role-dev-20261218-r2/c86bac97-3292-4c00-9e3b-3e234954efe9-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-003 - final state",
      "path": "tr-user-role-dev-20261218-r2/366991c9-1fe9-445f-87d7-5ea13f3e45fe-attachment.png"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"requests\":[67,68],\"resource\":18925,\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"3e80682c-c2fa-4971-a569-c9adbf900fa6\"],\"marker\":\"transport-40a0686f-8\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121822869Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 403",
      "content": "Access Denied"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7297,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:58.760157Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7294,\"userId\":\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"username\":\"autotest-business-unit-owner-f16f804fb4bc\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:05.393590Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7296,\"userId\":\"3e80682c-c2fa-4971-a569-c9adbf900fa6\",\"username\":\"autotest-business-unit-owner-4590cd491ea0\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19427,\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:19:15.876662Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"requests\":[67,68,69],\"resource\":18925,\"locations\":[19427,19428,19429,19430],\"actors\":[\"8a8ac9dc-06ce-42b3-9751-aca81feacb49\",\"3e80682c-c2fa-4971-a569-c9adbf900fa6\"],\"marker\":\"transport-40a0686f-8\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418008Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 403",
      "content": "Access Denied"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"},{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":2}],\"palletGroups\":[{\"count\":2,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":600.00000,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":3,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":67,\"number\":\"ТР-0067\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":76,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:27.190343Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":68,\"number\":\"ТР-0068\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":77,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:19:43.121823Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":69,\"number\":\"ТР-0069\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19427,\"from\":{\"name\":\"000-transport-40a0686f-8-from-loc_1797581928081_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19428,\"to\":{\"name\":\"000-transport-40a0686f-8-to-loc_1797581930983_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":78,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-40a0686f-8_1797581933210_T1\",\"resourceId\":18925,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-40a0686f-8\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-f16f804fb4bc\",\"createdAt\":\"2026-12-18T08:20:03.662418Z\"}"
    }
  ]
}
```

# tr-user-role-dev-20261218-r3-evidence

```json
{
  "payload": {
    "remoteRunId": "tr-user-role-dev-20261218-r3",
    "suite": "transport-request-role",
    "environment": "dev",
    "runName": "Комірник: заявки на транспорт — tr-user-role-dev-20261218-r3",
    "results": [
      {
        "testCaseId": "TC-TR-ROLE-UI-004",
        "status": "PASS",
        "durationMs": 14226,
        "executedAt": "2026-12-18T10:24:38",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-005",
        "status": "PASS",
        "durationMs": 8953,
        "executedAt": "2026-12-18T10:24:54",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-ROLE-UI-006",
        "status": "PASS",
        "durationMs": 19022,
        "executedAt": "2026-12-18T10:25:04",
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
      "name": "TC-TR-ROLE-UI-006 — submit after role revocation",
      "path": "tr-user-role-dev-20261218-r3/f5b151af-cad7-46ca-90bb-17d5c6f69a76-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-006 - final state",
      "path": "tr-user-role-dev-20261218-r3/b3f3e063-0aab-43d4-8f3d-f642687293ab-attachment.png"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":1}],\"palletGroups\":[{\"count\":1,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":300.00000,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7299,\"userId\":\"39fd60d7-445d-4219-8773-186832f57e2f\",\"username\":\"autotest-business-unit-owner-cf47dac4cffa\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:21.004978Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7301,\"userId\":\"ab263ba8-0594-49a6-95cd-3647a2a22a3b\",\"username\":\"autotest-business-unit-owner-cab53226e32d\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:32.495892Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":1}],\"palletGroups\":[{\"count\":1,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":300.00000,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7302,\"userId\":\"39fd60d7-445d-4219-8773-186832f57e2f\",\"username\":\"autotest-business-unit-owner-cf47dac4cffa\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:25:21.424236Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7299,\"userId\":\"39fd60d7-445d-4219-8773-186832f57e2f\",\"username\":\"autotest-business-unit-owner-cf47dac4cffa\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:21.004978Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7301,\"userId\":\"ab263ba8-0594-49a6-95cd-3647a2a22a3b\",\"username\":\"autotest-business-unit-owner-cab53226e32d\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:32.495892Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role catalog",
      "content": "{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"description\":\"Створення заявок на транспорт, перегляд, редагування й скасування власних нових заявок\",\"scopeKind\":\"GLOBAL\",\"system\":true,\"permissionKeys\":[\"logistics-request.create\"],\"permissionCount\":1,\"holdersCount\":1}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"resource\":18926,\"requests\":[],\"marker\":\"transport-53c4c5a0-4\",\"actors\":[\"39fd60d7-445d-4219-8773-186832f57e2f\"],\"locations\":[19431,19432,19433,19434]}"
    },
    {
      "name": "Transport role owned manifest",
      "content": "{\"resource\":18926,\"requests\":[],\"marker\":\"transport-53c4c5a0-4\",\"actors\":[\"39fd60d7-445d-4219-8773-186832f57e2f\",\"ab263ba8-0594-49a6-95cd-3647a2a22a3b\"],\"locations\":[19431,19432,19433,19434]}"
    },
    {
      "name": "LOGISTICS_PALLET_SIZES HTTP 200",
      "content": "[{\"id\":1,\"name\":\"90×120\",\"lengthCm\":120,\"widthCm\":90},{\"id\":2,\"name\":\"110×120\",\"lengthCm\":120,\"widthCm\":110}]"
    },
    {
      "name": "Fixture identifiers",
      "content": "{locations=[19431, 19432, 19433, 19434], resource=18926, marker=transport-53c4c5a0-4}"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7300,\"userId\":\"39fd60d7-445d-4219-8773-186832f57e2f\",\"username\":\"autotest-business-unit-owner-cf47dac4cffa\",\"role\":{\"id\":87,\"name\":\"Комірник: заявки на транспорт\",\"notes\":null},\"permissionKey\":null,\"name\":\"Комірник: заявки на транспорт\",\"targetScopeKind\":\"GLOBAL\",\"scopeKind\":\"ALL\",\"storage\":null,\"storageKinds\":null,\"storagePath\":null,\"coveredCount\":null,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:23.329328Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true},{\"id\":7299,\"userId\":\"39fd60d7-445d-4219-8773-186832f57e2f\",\"username\":\"autotest-business-unit-owner-cf47dac4cffa\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:21.004978Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role actor grants",
      "content": "[{\"id\":7301,\"userId\":\"ab263ba8-0594-49a6-95cd-3647a2a22a3b\",\"username\":\"autotest-business-unit-owner-cab53226e32d\",\"role\":{\"id\":3,\"name\":\"Керівник локації\",\"notes\":null},\"permissionKey\":null,\"name\":\"Керівник локації\",\"targetScopeKind\":\"LOCATION\",\"scopeKind\":\"LOCATION\",\"storage\":{\"id\":19431,\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"notes\":null},\"storageKinds\":null,\"storagePath\":\"\",\"coveredCount\":1,\"comment\":\"Automated test fixture\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T08:24:32.495892Z\",\"revokedAt\":null,\"revokedBy\":null,\"active\":true}]"
    },
    {
      "name": "Transport role cleanup verified",
      "content": "{\"errors\":[],\"requests\":[70],\"actors\":[\"39fd60d7-445d-4219-8773-186832f57e2f\",\"ab263ba8-0594-49a6-95cd-3647a2a22a3b\"],\"locations\":[19431,19432,19433,19434]}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "LOGISTICS_ACCEPT HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:25:29.516424792Z\",\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:25:29.516425Z\",\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "LOGISTICS_CANCEL HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:25:30.154834991Z\",\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"CANCELLED\",\"version\":2,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-18T08:25:30.154835Z\",\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "Cleanup request 70",
      "content": "{id=70, number=ТР-0070, status=CANCELLED, version=2, fromStorageId=19431, from={name=000-transport-53c4c5a0-4-from-loc_1797582239946_T1, address=null, addressId=null}, toStorageId=19432, to={name=000-transport-53c4c5a0-4-to-loc_1797582243593_T1, address=null, addressId=null}, loadingDate=2026-12-18, loadingTime=10:30:00, cargo=[{id=79, position=1, cargoType=PALLET, name=transport-53c4c5a0-4_1797582246302_T1, resourceId=18926, weightKg=300.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=300.0, pallets=1, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-18T08:25:30.154835Z, createdBy=autotest-business-unit-owner-cf47dac4cffa, createdAt=2026-12-18T08:24:47.832965Z}"
    },
    {
      "name": "Cleanup resource 18926",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19431",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19432",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19433",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 19434",
      "content": "active=false"
    },
    {
      "name": "TC-TR-ROLE-UI-005 — no transport menu",
      "path": "tr-user-role-dev-20261218-r3/65f615e1-ac61-4859-a508-3e2e980d6b07-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-005 — direct create URL denied",
      "path": "tr-user-role-dev-20261218-r3/6d6cf1cd-fc89-4002-ba8e-a7f60888b4e5-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-005 - final state",
      "path": "tr-user-role-dev-20261218-r3/8b766bfd-15d6-400c-8d3a-a76343f24ce0-attachment.png"
    },
    {
      "name": "LOGISTICS_CREATE HTTP 403",
      "content": "Access Denied"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":1}],\"palletGroups\":[{\"count\":1,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":300.00000,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":1}],\"palletGroups\":[{\"count\":1,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":300.00000,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-004 — valid keeper request",
      "path": "tr-user-role-dev-20261218-r3/e44269ff-56b1-44dd-8f8c-93d06a1685ab-attachment.png"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    },
    {
      "name": "TC-TR-ROLE-UI-004 — saved keeper request",
      "path": "tr-user-role-dev-20261218-r3/13c5db17-0a10-4a7a-a677-1e7fe1819f10-attachment.png"
    },
    {
      "name": "TC-TR-ROLE-UI-004 - final state",
      "path": "tr-user-role-dev-20261218-r3/bcb7c295-cd71-47e7-a9aa-c4b6fb9ab84f-attachment.png"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[],\"page\":{\"size\":500,\"number\":0,\"totalElements\":0,\"totalPages\":0}}"
    },
    {
      "name": "LOGISTICS_LIST HTTP 200",
      "content": "{\"content\":[{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"cargo\":[{\"type\":\"PALLET\",\"quantity\":1}],\"palletGroups\":[{\"count\":1,\"lengthCm\":120,\"widthCm\":90,\"palletWeightKg\":300}],\"weightKg\":300.00000,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\"}],\"page\":{\"size\":500,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":70,\"number\":\"ТР-0070\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":19431,\"from\":{\"name\":\"000-transport-53c4c5a0-4-from-loc_1797582239946_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":19432,\"to\":{\"name\":\"000-transport-53c4c5a0-4-to-loc_1797582243593_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-18\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":79,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-53c4c5a0-4_1797582246302_T1\",\"resourceId\":18926,\"weightKg\":300.00000,\"pallets\":[{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":300.00000,\"pallets\":1,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":null,\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-business-unit-owner-cf47dac4cffa\",\"createdAt\":\"2026-12-18T08:24:47.832965Z\"}"
    }
  ]
}
```

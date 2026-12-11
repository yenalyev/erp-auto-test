# battalion-regression-retest-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "3",
    "passed": "3",
    "failed": "0",
    "skipped": "0"
  },
  "testsByStatus": {
    "PASS": 3
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 32114,
      "startedAt": "2026-11-25T09:50:07 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 27120,
      "startedAt": "2026-11-25T09:51:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 38070,
      "startedAt": "2026-11-25T09:52:27 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "retryCleanup",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:53:06 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperExplicitChildLocationOpensBattalion",
      "status": "PASS",
      "durationMs": 62684,
      "startedAt": "2026-11-25T09:49:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperFullSubtreeOpensBattalion",
      "status": "PASS",
      "durationMs": 36912,
      "startedAt": "2026-11-25T09:50:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperLocationSubtreeOpensBattalion",
      "status": "PASS",
      "durationMs": 43367,
      "startedAt": "2026-11-25T09:51:44 EET",
      "error": null
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperExplicitChildLocationOpensBattalion",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperLocationSubtreeOpensBattalion",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperFullSubtreeOpensBattalion",
      "status": "passed",
      "details": null
    }
  ],
  "screenshots": [
    {
      "name": "TC-BAT-REL-004 — В дорозі",
      "file": "battalion-regression-retest\\screenshots\\b2b118c1-e841-41bf-87a2-5347cc4897c3-attachment.png"
    },
    {
      "name": "TC-BAT-REL-004 — Отримано",
      "file": "battalion-regression-retest\\screenshots\\6bac5c2f-eb54-461c-9bb3-a83063e3a16b-attachment.png"
    },
    {
      "name": "TC-BAT-REL-004 — Видано",
      "file": "battalion-regression-retest\\screenshots\\1033a76e-bf37-4807-929c-926b8ba6c709-attachment.png"
    },
    {
      "name": "TC-BAT-REL-004 - final state",
      "file": "battalion-regression-retest\\screenshots\\d8d81a0d-03ec-4ad7-a051-aa5d9669f1d0-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 — В дорозі",
      "file": "battalion-regression-retest\\screenshots\\12213278-8ff2-48a7-8cfb-4432ac806cfc-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 — Отримано",
      "file": "battalion-regression-retest\\screenshots\\97125034-527f-45fc-a664-a77ae4a6c1e3-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 — Видано",
      "file": "battalion-regression-retest\\screenshots\\d088ec27-750a-436d-8ba7-ecd410bf414e-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 - final state",
      "file": "battalion-regression-retest\\screenshots\\c3980eff-fe1a-4bd4-8f66-77b6b87d64b5-attachment.png"
    },
    {
      "name": "TC-BAT-REL-003 — В дорозі",
      "file": "battalion-regression-retest\\screenshots\\485641c9-5293-4383-af32-a9764be26dbd-attachment.png"
    },
    {
      "name": "TC-BAT-REL-003 — Отримано",
      "file": "battalion-regression-retest\\screenshots\\ed2f9020-f29c-4755-8250-258de5b89733-attachment.png"
    },
    {
      "name": "TC-BAT-REL-003 — Видано",
      "file": "battalion-regression-retest\\screenshots\\64af5d09-8267-4fe6-84b9-3d1c305c703e-attachment.png"
    },
    {
      "name": "TC-BAT-REL-003 - final state",
      "file": "battalion-regression-retest\\screenshots\\f9bd55e7-7483-444f-a80b-0e0598256f93-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27827,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52134,\"amount\":1.0,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:22.251505998Z\",\"updatedAt\":\"2026-11-25T07:49:22.251505998Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27828,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52135,\"amount\":1.0,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:23.231031354Z\",\"updatedAt\":\"2026-11-25T07:49:23.231031354Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27828/resolve?storageId=7819",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27828,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52135,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:49:23.804975368Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:23.231031Z\",\"updatedAt\":\"2026-11-25T07:49:23.814728608Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27829,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52136,\"amount\":1.0,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"recipient\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:24.346917611Z\",\"updatedAt\":\"2026-11-25T07:49:24.346917611Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27829/resolve?storageId=7814",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27829,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52136,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"recipient\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:49:24.859308436Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:24.346918Z\",\"updatedAt\":\"2026-11-25T07:49:24.869879106Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27830,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52137,\"amount\":1.0,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7815,\"name\":\"bat-rel-child-loc_1795592949175_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7814},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.308937730Z\",\"updatedAt\":\"2026-11-25T07:49:25.308937730Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27831,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52138,\"amount\":1.0,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7818,\"name\":\"bat-rel-foreign-loc_1795592950585_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.924707506Z\",\"updatedAt\":\"2026-11-25T07:49:25.924707506Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7814&receiverIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27830,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52137,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7815,\"name\":\"bat-rel-child-loc_1795592949175_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7814},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.308938Z\",\"updatedAt\":\"2026-11-25T07:49:25.308938Z\"},{\"id\":27827,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52134,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:22.251506Z\",\"updatedAt\":\"2026-11-25T07:49:22.251506Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7814&receiverIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27828,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52135,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:49:23.804975Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:23.231031Z\",\"updatedAt\":\"2026-11-25T07:49:23.814729Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27829,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52136,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"recipient\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:49:24.859308Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:24.346918Z\",\"updatedAt\":\"2026-11-25T07:49:24.869879Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7814&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7815&receiverIds=7815&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27830,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52137,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7815,\"name\":\"bat-rel-child-loc_1795592949175_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7814},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.308938Z\",\"updatedAt\":\"2026-11-25T07:49:25.308938Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7815&receiverIds=7815&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=7818&senderIds=7818",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?receiverIds=7818&senderIds=7818",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27837,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52144,\"amount\":1.0,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:53.685830186Z\",\"updatedAt\":\"2026-11-25T07:51:53.685830186Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27838,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52145,\"amount\":1.0,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.149325681Z\",\"updatedAt\":\"2026-11-25T07:51:54.149325681Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27838/resolve?storageId=7839",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27838,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52145,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:54.519772288Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.149326Z\",\"updatedAt\":\"2026-11-25T07:51:54.528321991Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27839,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52146,\"amount\":1.0,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"recipient\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.886488535Z\",\"updatedAt\":\"2026-11-25T07:51:54.886488535Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27839/resolve?storageId=7834",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27839,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52146,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"recipient\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:55.228186926Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.886489Z\",\"updatedAt\":\"2026-11-25T07:51:55.234501838Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27840,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52147,\"amount\":1.0,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7835,\"name\":\"bat-rel-child-loc_1795593104977_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7834},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.625352120Z\",\"updatedAt\":\"2026-11-25T07:51:55.625352120Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27841,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52148,\"amount\":1.0,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7838,\"name\":\"bat-rel-foreign-loc_1795593105950_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.999082058Z\",\"updatedAt\":\"2026-11-25T07:51:55.999082058Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7834&receiverIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27840,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52147,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7835,\"name\":\"bat-rel-child-loc_1795593104977_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7834},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.625352Z\",\"updatedAt\":\"2026-11-25T07:51:55.625352Z\"},{\"id\":27837,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52144,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:53.685830Z\",\"updatedAt\":\"2026-11-25T07:51:53.685830Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7834&receiverIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27838,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52145,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:54.519772Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.149326Z\",\"updatedAt\":\"2026-11-25T07:51:54.528322Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27839,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52146,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"recipient\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:55.228187Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:54.886489Z\",\"updatedAt\":\"2026-11-25T07:51:55.234502Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7834&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7835&receiverIds=7835&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27840,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52147,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7835,\"name\":\"bat-rel-child-loc_1795593104977_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7834},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.625352Z\",\"updatedAt\":\"2026-11-25T07:51:55.625352Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7835&receiverIds=7835&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=7838&senderIds=7838",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?receiverIds=7838&senderIds=7838",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27832,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52139,\"amount\":1.0,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.174168870Z\",\"updatedAt\":\"2026-11-25T07:50:49.174168870Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27833,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52140,\"amount\":1.0,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.536578437Z\",\"updatedAt\":\"2026-11-25T07:50:49.536578437Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27833/resolve?storageId=7832",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27833,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52140,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:49.890987322Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.536578Z\",\"updatedAt\":\"2026-11-25T07:50:49.898316193Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27834,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52141,\"amount\":1.0,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"recipient\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:50.272582351Z\",\"updatedAt\":\"2026-11-25T07:50:50.272582351Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27834/resolve?storageId=7824",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27834,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52141,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"recipient\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:50.637364738Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:50.272582Z\",\"updatedAt\":\"2026-11-25T07:50:50.644630599Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27835,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52142,\"amount\":1.0,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7826,\"name\":\"bat-rel-child-loc_1795593040542_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7824},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.022084258Z\",\"updatedAt\":\"2026-11-25T07:50:51.022084258Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27836,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52143,\"amount\":1.0,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7831,\"name\":\"bat-rel-foreign-loc_1795593041454_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.374833143Z\",\"updatedAt\":\"2026-11-25T07:50:51.374833143Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7824&receiverIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27835,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52142,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7826,\"name\":\"bat-rel-child-loc_1795593040542_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7824},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.022084Z\",\"updatedAt\":\"2026-11-25T07:50:51.022084Z\"},{\"id\":27832,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52139,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.174169Z\",\"updatedAt\":\"2026-11-25T07:50:49.174169Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7824&receiverIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27833,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52140,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:49.890987Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.536578Z\",\"updatedAt\":\"2026-11-25T07:50:49.898316Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27834,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52141,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"recipient\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:50.637365Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:50.272582Z\",\"updatedAt\":\"2026-11-25T07:50:50.644631Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7824&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7826&receiverIds=7826&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27835,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52142,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7826,\"name\":\"bat-rel-child-loc_1795593040542_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7824},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.022084Z\",\"updatedAt\":\"2026-11-25T07:50:51.022084Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7826&receiverIds=7826&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?receiverIds=7831&senderIds=7831",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?receiverIds=7831&senderIds=7831",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27836/resolve?storageId=7832",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27836,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52143,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7831,\"name\":\"bat-rel-foreign-loc_1795593041454_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:17.438191378Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.374833Z\",\"updatedAt\":\"2026-11-25T07:51:17.447025889Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27835/resolve?storageId=7832",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27835,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52142,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7826,\"name\":\"bat-rel-child-loc_1795593040542_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7824},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:17.776241603Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:51.022084Z\",\"updatedAt\":\"2026-11-25T07:51:17.784846974Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27832/resolve?storageId=7832",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27832,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7484,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593042135_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52139,\"amount\":1.00000,\"batchUuid\":\"67a473fe-4c8a-49b1-aaf8-c78a72d42b10\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7824,\"name\":\"bat-rel-root-loc_1795593040265_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7823},\"recipient\":{\"id\":7832,\"name\":\"bat-rel-counterparty-loc_1795593041730_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7823},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:51:18.158796406Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:50:49.174169Z\",\"updatedAt\":\"2026-11-25T07:51:18.165215876Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27841/resolve?storageId=7839",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27841,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52148,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7838,\"name\":\"bat-rel-foreign-loc_1795593105950_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:52:28.423410095Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.999082Z\",\"updatedAt\":\"2026-11-25T07:52:28.429770717Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27840/resolve?storageId=7839",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27840,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52147,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7835,\"name\":\"bat-rel-child-loc_1795593104977_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7834},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:52:28.929757518Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:55.625352Z\",\"updatedAt\":\"2026-11-25T07:52:28.937356490Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27837/resolve?storageId=7839",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27837,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7487,\"imagePath\":null,\"name\":\"bat-rel-resource_1795593106644_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52144,\"amount\":1.00000,\"batchUuid\":\"553b28ce-6366-48a9-8fda-e6534837869c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7834,\"name\":\"bat-rel-root-loc_1795593104695_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7833},\"recipient\":{\"id\":7839,\"name\":\"bat-rel-counterparty-loc_1795593106318_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7833},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:52:29.465520479Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:51:53.685830Z\",\"updatedAt\":\"2026-11-25T07:52:29.473706041Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27831/resolve?storageId=7819",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27831,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52138,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7818,\"name\":\"bat-rel-foreign-loc_1795592950585_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:08.035388600Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.924708Z\",\"updatedAt\":\"2026-11-25T07:50:08.040733461Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27830/resolve?storageId=7819",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27830,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52137,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7815,\"name\":\"bat-rel-child-loc_1795592949175_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7814},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:08.432427359Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:25.308938Z\",\"updatedAt\":\"2026-11-25T07:50:08.440006671Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27827/resolve?storageId=7819",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27827,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7483,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592951468_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52134,\"amount\":1.00000,\"batchUuid\":\"44a83d5d-521c-4844-8dca-725582bd0a01\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7814,\"name\":\"bat-rel-root-loc_1795592947901_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7813},\"recipient\":{\"id\":7819,\"name\":\"bat-rel-counterparty-loc_1795592951036_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7813},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:50:08.866184721Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:49:22.251506Z\",\"updatedAt\":\"2026-11-25T07:50:08.872325872Z\"}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7832,
      "name": "bat-rel-counterparty-loc_1795593041730_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7832"
    },
    {
      "id": 7831,
      "name": "bat-rel-foreign-loc_1795593041454_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7831"
    },
    {
      "id": 7830,
      "name": "bat-rel-point-loc_1795593041196_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7830"
    },
    {
      "id": 7828,
      "name": "bat-rel-crew-loc_1795593040912_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7828"
    },
    {
      "id": 7826,
      "name": "bat-rel-child-loc_1795593040542_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7826"
    },
    {
      "id": 7824,
      "name": "bat-rel-root-loc_1795593040265_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7824"
    },
    {
      "id": 7823,
      "name": "bat-rel-parent-loc_1795593039974_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7823"
    },
    {
      "id": 7484,
      "name": "bat-rel-resource_1795593042135_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7484"
    },
    {
      "id": 7839,
      "name": "bat-rel-counterparty-loc_1795593106318_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7839"
    },
    {
      "id": 7838,
      "name": "bat-rel-foreign-loc_1795593105950_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7838"
    },
    {
      "id": 7837,
      "name": "bat-rel-point-loc_1795593105619_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7837"
    },
    {
      "id": 7836,
      "name": "bat-rel-crew-loc_1795593105299_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7836"
    },
    {
      "id": 7835,
      "name": "bat-rel-child-loc_1795593104977_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7835"
    },
    {
      "id": 7834,
      "name": "bat-rel-root-loc_1795593104695_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7834"
    },
    {
      "id": 7833,
      "name": "bat-rel-parent-loc_1795593104402_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7833"
    },
    {
      "id": 7487,
      "name": "bat-rel-resource_1795593106644_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7487"
    },
    {
      "id": 7819,
      "name": "bat-rel-counterparty-loc_1795592951036_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7819"
    },
    {
      "id": 7818,
      "name": "bat-rel-foreign-loc_1795592950585_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7818"
    },
    {
      "id": 7817,
      "name": "bat-rel-point-loc_1795592950133_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7817"
    },
    {
      "id": 7816,
      "name": "bat-rel-crew-loc_1795592949656_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7816"
    },
    {
      "id": 7815,
      "name": "bat-rel-child-loc_1795592949175_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7815"
    },
    {
      "id": 7814,
      "name": "bat-rel-root-loc_1795592947901_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7814"
    },
    {
      "id": 7813,
      "name": "bat-rel-parent-loc_1795592944839_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7813"
    },
    {
      "id": 7483,
      "name": "bat-rel-resource_1795592951468_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7483"
    }
  ]
}
```

# battalion-regression-r2-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "4",
    "passed": "1",
    "failed": "3",
    "skipped": "0"
  },
  "testsByStatus": {
    "FAIL": 3,
    "PASS": 1
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 29727,
      "startedAt": "2026-11-25T09:41:00 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 28666,
      "startedAt": "2026-11-25T09:42:38 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 36556,
      "startedAt": "2026-11-25T09:43:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 24880,
      "startedAt": "2026-11-25T09:45:45 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "retryCleanup",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:46:10 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperExplicitChildLocationOpensBattalion",
      "status": "FAIL",
      "durationMs": 81820,
      "startedAt": "2026-11-25T09:39:38 EET",
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperFullSubtreeOpensBattalion",
      "status": "FAIL",
      "durationMs": 67943,
      "startedAt": "2026-11-25T09:41:30 EET",
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperLocationOpensBattalion",
      "status": "PASS",
      "durationMs": 43480,
      "startedAt": "2026-11-25T09:43:07 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.BattalionRelocationAccessUiTest",
      "method": "keeperLocationSubtreeOpensBattalion",
      "status": "FAIL",
      "durationMs": 76672,
      "startedAt": "2026-11-25T09:44:28 EET",
      "error": "\n              Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n\n            "
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperLocationOpensBattalion",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperFullSubtreeOpensBattalion",
      "status": "broken",
      "details": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n"
    },
    {
      "name": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperLocationSubtreeOpensBattalion",
      "status": "broken",
      "details": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n"
    },
    {
      "name": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "fullName": "com.erp.tests.ui.BattalionRelocationAccessUiTest.keeperExplicitChildLocationOpensBattalion",
      "status": "broken",
      "details": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7452953417957137197\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(\"В дорозі\").setExact(true))\n"
    }
  ],
  "screenshots": [
    {
      "name": "TC-BAT-REL-001 — В дорозі",
      "file": "battalion-regression-r2\\screenshots\\ac86a0c9-3cba-4cc1-a856-771874a4d98f-attachment.png"
    },
    {
      "name": "TC-BAT-REL-001 — Отримано",
      "file": "battalion-regression-r2\\screenshots\\cb8ff0c3-d512-4801-93e3-c795f0949bc2-attachment.png"
    },
    {
      "name": "TC-BAT-REL-001 — Видано",
      "file": "battalion-regression-r2\\screenshots\\0cd83a75-c939-4927-902c-6d0082903744-attachment.png"
    },
    {
      "name": "TC-BAT-REL-001 - final state",
      "file": "battalion-regression-r2\\screenshots\\a056a4cd-b82e-4744-b568-6f469547f2f1-attachment.png"
    },
    {
      "name": "TC-BAT-REL-003 - failure",
      "file": "battalion-regression-r2\\screenshots\\c93b9451-2552-4833-8511-3c207cadf21d-attachment.png"
    },
    {
      "name": "TC-BAT-REL-002 - failure",
      "file": "battalion-regression-r2\\screenshots\\88819020-3c5b-4c3d-b366-79b58b614fac-attachment.png"
    },
    {
      "name": "TC-BAT-REL-004 - failure",
      "file": "battalion-regression-r2\\screenshots\\418d2a15-0398-426d-9dba-5ce1294875ab-attachment.png"
    }
  ],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27817,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52124,\"amount\":1.0,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:18.868557533Z\",\"updatedAt\":\"2026-11-25T07:43:18.868557533Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27818,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52125,\"amount\":1.0,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:19.325553445Z\",\"updatedAt\":\"2026-11-25T07:43:19.325553445Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27818/resolve?storageId=7799",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27818,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52125,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:19.742424770Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:19.325553Z\",\"updatedAt\":\"2026-11-25T07:43:19.750520903Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27819,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52126,\"amount\":1.0,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"recipient\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:20.140515960Z\",\"updatedAt\":\"2026-11-25T07:43:20.140515960Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27819/resolve?storageId=7794",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27819,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52126,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"recipient\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:20.541358709Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:20.140516Z\",\"updatedAt\":\"2026-11-25T07:43:20.547984304Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27820,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52127,\"amount\":1.0,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7795,\"name\":\"bat-rel-child-loc_1795592588773_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7794},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:20.929995078Z\",\"updatedAt\":\"2026-11-25T07:43:20.929995078Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27821,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52128,\"amount\":1.0,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7798,\"name\":\"bat-rel-foreign-loc_1795592590032_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:21.364695720Z\",\"updatedAt\":\"2026-11-25T07:43:21.364695720Z\"}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7794&receiverIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27817,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-001-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52124,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:18.868558Z\",\"updatedAt\":\"2026-11-25T07:43:18.868558Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7794&receiverIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27818,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52125,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:19.742425Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:19.325553Z\",\"updatedAt\":\"2026-11-25T07:43:19.750521Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27819,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52126,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"recipient\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:20.541359Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:20.140516Z\",\"updatedAt\":\"2026-11-25T07:43:20.547984Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7794&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?senderIds=7795&receiverIds=7795",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?senderIds=7795&receiverIds=7795",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?senderIds=7798&receiverIds=7798",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-001] keeperLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?senderIds=7798&receiverIds=7798",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27812,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52119,\"amount\":1.0,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:40.724197709Z\",\"updatedAt\":\"2026-11-25T07:41:40.724197709Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27813,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52120,\"amount\":1.0,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:41.219581573Z\",\"updatedAt\":\"2026-11-25T07:41:41.219581573Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27813/resolve?storageId=7792",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27813,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52120,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:41.657337333Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:41.219582Z\",\"updatedAt\":\"2026-11-25T07:41:41.663607176Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27814,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52121,\"amount\":1.0,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"recipient\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.053983151Z\",\"updatedAt\":\"2026-11-25T07:41:42.053983151Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27814/resolve?storageId=7787",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27814,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52121,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"recipient\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:42.556408819Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.053983Z\",\"updatedAt\":\"2026-11-25T07:41:42.564364651Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27815,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52122,\"amount\":1.0,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7788,\"name\":\"bat-rel-child-loc_1795592491555_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7787},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.975747023Z\",\"updatedAt\":\"2026-11-25T07:41:42.975747023Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27816,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52123,\"amount\":1.0,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7791,\"name\":\"bat-rel-foreign-loc_1795592492641_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:43.484514356Z\",\"updatedAt\":\"2026-11-25T07:41:43.484514356Z\"}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7787&receiverIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27815,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52122,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7788,\"name\":\"bat-rel-child-loc_1795592491555_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7787},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.975747Z\",\"updatedAt\":\"2026-11-25T07:41:42.975747Z\"},{\"id\":27812,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52119,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:40.724198Z\",\"updatedAt\":\"2026-11-25T07:41:40.724198Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7787&receiverIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27813,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52120,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:41.657337Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:41.219582Z\",\"updatedAt\":\"2026-11-25T07:41:41.663607Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27814,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52121,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"recipient\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:42.556409Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.053983Z\",\"updatedAt\":\"2026-11-25T07:41:42.564365Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7787&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7788&receiverIds=7788&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27815,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52122,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7788,\"name\":\"bat-rel-child-loc_1795592491555_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7787},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.975747Z\",\"updatedAt\":\"2026-11-25T07:41:42.975747Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7788&receiverIds=7788&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?senderIds=7791&receiverIds=7791",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-003] keeperFullSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?senderIds=7791&receiverIds=7791",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27822,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52129,\"amount\":1.0,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.146989393Z\",\"updatedAt\":\"2026-11-25T07:44:43.146989393Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27823,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52130,\"amount\":1.0,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.809887879Z\",\"updatedAt\":\"2026-11-25T07:44:43.809887879Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27823/resolve?storageId=7806",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27823,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52130,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:44:44.458601735Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.809888Z\",\"updatedAt\":\"2026-11-25T07:44:44.465071262Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27824,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52131,\"amount\":1.0,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"recipient\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:44.993348166Z\",\"updatedAt\":\"2026-11-25T07:44:44.993348166Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27824/resolve?storageId=7801",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27824,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52131,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"recipient\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:44:45.549892906Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:44.993348Z\",\"updatedAt\":\"2026-11-25T07:44:45.557004492Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27825,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52132,\"amount\":1.0,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7802,\"name\":\"bat-rel-child-loc_1795592669343_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7801},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.043700191Z\",\"updatedAt\":\"2026-11-25T07:44:46.043700191Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27826,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52133,\"amount\":1.0,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7805,\"name\":\"bat-rel-foreign-loc_1795592671138_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.522728575Z\",\"updatedAt\":\"2026-11-25T07:44:46.522728575Z\"}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7801&receiverIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27825,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52132,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7802,\"name\":\"bat-rel-child-loc_1795592669343_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7801},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.043700Z\",\"updatedAt\":\"2026-11-25T07:44:46.043700Z\"},{\"id\":27822,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52129,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.146989Z\",\"updatedAt\":\"2026-11-25T07:44:43.146989Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7801&receiverIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27823,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52130,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:44:44.458602Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.809888Z\",\"updatedAt\":\"2026-11-25T07:44:44.465071Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27824,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52131,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"recipient\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:44:45.549893Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:44.993348Z\",\"updatedAt\":\"2026-11-25T07:44:45.557004Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7801&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7802&receiverIds=7802&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27825,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52132,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7802,\"name\":\"bat-rel-child-loc_1795592669343_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7801},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.043700Z\",\"updatedAt\":\"2026-11-25T07:44:46.043700Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7802&receiverIds=7802&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?senderIds=7805&receiverIds=7805",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-002] keeperLocationSubtreeOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?senderIds=7805&receiverIds=7805",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27807,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52114,\"amount\":1.0,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:54.685273447Z\",\"updatedAt\":\"2026-11-25T07:39:54.685273447Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27808,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52115,\"amount\":1.0,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:55.369995419Z\",\"updatedAt\":\"2026-11-25T07:39:55.369995419Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27808/resolve?storageId=7785",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27808,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52115,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:39:55.958152047Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:55.369995Z\",\"updatedAt\":\"2026-11-25T07:39:55.966438574Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27809,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52116,\"amount\":1.0,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"recipient\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:56.376352996Z\",\"updatedAt\":\"2026-11-25T07:39:56.376352996Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27809/resolve?storageId=7780",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27809,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52116,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"recipient\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:39:56.993890979Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:56.376353Z\",\"updatedAt\":\"2026-11-25T07:39:57.000628059Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27810,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52117,\"amount\":1.0,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7781,\"name\":\"bat-rel-child-loc_1795592382906_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7780},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.520013469Z\",\"updatedAt\":\"2026-11-25T07:39:57.520013469Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27811,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.0,\"batches\":[{\"id\":52118,\"amount\":1.0,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7784,\"name\":\"bat-rel-foreign-loc_1795592384036_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.937766231Z\",\"updatedAt\":\"2026-11-25T07:39:57.937766231Z\"}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7780&receiverIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27810,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52117,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7781,\"name\":\"bat-rel-child-loc_1795592382906_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7780},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.520013Z\",\"updatedAt\":\"2026-11-25T07:39:57.520013Z\"},{\"id\":27807,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52114,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:54.685273Z\",\"updatedAt\":\"2026-11-25T07:39:54.685273Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7780&receiverIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":2.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27808,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-sent\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52115,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:39:55.958152Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:55.369995Z\",\"updatedAt\":\"2026-11-25T07:39:55.966439Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27809,\"version\":2,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-received\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52116,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"recipient\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:39:56.993891Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:56.376353Z\",\"updatedAt\":\"2026-11-25T07:39:57.000628Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=7780&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=7781&receiverIds=7781&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27810,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52117,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7781,\"name\":\"bat-rel-child-loc_1795592382906_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7780},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.520013Z\",\"updatedAt\":\"2026-11-25T07:39:57.520013Z\"}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?states=CREATED&states=CANCELLED&senderIds=7781&receiverIds=7781&size=100",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"units\":[{\"unit\":\"шт\",\"amount\":1.00000}],\"equipmentCount\":0}"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations?senderIds=7784&receiverIds=7784",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BAT-REL-004] keeperExplicitChildLocationOpensBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/totals?senderIds=7784&receiverIds=7784",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27821/resolve?storageId=7799",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27821,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52128,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7798,\"name\":\"bat-rel-foreign-loc_1795592590032_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:51.987552077Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:21.364696Z\",\"updatedAt\":\"2026-11-25T07:43:51.997808509Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27820/resolve?storageId=7799",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27820,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52127,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7795,\"name\":\"bat-rel-child-loc_1795592588773_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7794},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:52.386709316Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:20.929995Z\",\"updatedAt\":\"2026-11-25T07:43:52.395293280Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27817/resolve?storageId=7799",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27817,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-001-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7479,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592590961_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52124,\"amount\":1.00000,\"batchUuid\":\"0f2de58c-5c75-41a7-b66a-f5323e266232\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7794,\"name\":\"bat-rel-root-loc_1795592588209_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7793},\"recipient\":{\"id\":7799,\"name\":\"bat-rel-counterparty-loc_1795592590581_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7793},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:43:52.769759607Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:43:18.868558Z\",\"updatedAt\":\"2026-11-25T07:43:52.776398851Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27816/resolve?storageId=7792",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27816,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52123,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7791,\"name\":\"bat-rel-foreign-loc_1795592492641_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:42:39.371602615Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:43.484514Z\",\"updatedAt\":\"2026-11-25T07:42:39.379882818Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27815/resolve?storageId=7792",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27815,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52122,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7788,\"name\":\"bat-rel-child-loc_1795592491555_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7787},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:42:39.756710936Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:42.975747Z\",\"updatedAt\":\"2026-11-25T07:42:39.769333154Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27812/resolve?storageId=7792",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27812,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-003-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7478,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592493340_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52119,\"amount\":1.00000,\"batchUuid\":\"daa98cec-c60e-4315-ba6b-f94e457111d2\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7787,\"name\":\"bat-rel-root-loc_1795592491217_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7786},\"recipient\":{\"id\":7792,\"name\":\"bat-rel-counterparty-loc_1795592492999_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7786},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:42:40.196049276Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:41:40.724198Z\",\"updatedAt\":\"2026-11-25T07:42:40.203648439Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27811/resolve?storageId=7785",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27811,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52118,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7784,\"name\":\"bat-rel-foreign-loc_1795592384036_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:01.324179977Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.937766Z\",\"updatedAt\":\"2026-11-25T07:41:01.328917401Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27810/resolve?storageId=7785",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27810,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52117,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7781,\"name\":\"bat-rel-child-loc_1795592382906_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7780},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:01.705657572Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:57.520013Z\",\"updatedAt\":\"2026-11-25T07:41:01.711231575Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27807/resolve?storageId=7785",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27807,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-004-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7477,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592384870_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52114,\"amount\":1.00000,\"batchUuid\":\"07a424b6-cdb2-40eb-888c-2798dca4fa88\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7780,\"name\":\"bat-rel-root-loc_1795592381912_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7779},\"recipient\":{\"id\":7785,\"name\":\"bat-rel-counterparty-loc_1795592384402_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7779},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:41:02.146871070Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:39:54.685273Z\",\"updatedAt\":\"2026-11-25T07:41:02.153702111Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27826/resolve?storageId=7806",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27826,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-foreign\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52133,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7805,\"name\":\"bat-rel-foreign-loc_1795592671138_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:45:45.578669223Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.522729Z\",\"updatedAt\":\"2026-11-25T07:45:45.584734061Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27825/resolve?storageId=7806",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27825,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-child\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52132,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7802,\"name\":\"bat-rel-child-loc_1795592669343_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7801},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:45:46.020035633Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:46.043700Z\",\"updatedAt\":\"2026-11-25T07:45:46.027958209Z\"}"
    },
    {
      "test": "cleanup: cleanupScenario",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27822/resolve?storageId=7806",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27822,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"TC-BAT-REL-002-active\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":7480,\"imagePath\":null,\"name\":\"bat-rel-resource_1795592672143_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":1.00000,\"batches\":[{\"id\":52129,\"amount\":1.00000,\"batchUuid\":\"52b20a3d-56dd-40e1-8a92-e915a56de566\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7801,\"name\":\"bat-rel-root-loc_1795592668806_T3\",\"kind\":\"LOCATION\",\"features\":[\"ORDERS\",\"RELOCATIONS\",\"CREWS\"],\"parentId\":7800},\"recipient\":{\"id\":7806,\"name\":\"bat-rel-counterparty-loc_1795592671652_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7800},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":null,\"locationRequestShort\":null,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:45:46.331943926Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:44:43.146989Z\",\"updatedAt\":\"2026-11-25T07:45:46.339178953Z\"}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7799,
      "name": "bat-rel-counterparty-loc_1795592590581_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7799"
    },
    {
      "id": 7798,
      "name": "bat-rel-foreign-loc_1795592590032_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7798"
    },
    {
      "id": 7797,
      "name": "bat-rel-point-loc_1795592589670_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7797"
    },
    {
      "id": 7796,
      "name": "bat-rel-crew-loc_1795592589129_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7796"
    },
    {
      "id": 7795,
      "name": "bat-rel-child-loc_1795592588773_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7795"
    },
    {
      "id": 7794,
      "name": "bat-rel-root-loc_1795592588209_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7794"
    },
    {
      "id": 7793,
      "name": "bat-rel-parent-loc_1795592587851_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7793"
    },
    {
      "id": 7479,
      "name": "bat-rel-resource_1795592590961_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7479"
    },
    {
      "id": 7792,
      "name": "bat-rel-counterparty-loc_1795592492999_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7792"
    },
    {
      "id": 7791,
      "name": "bat-rel-foreign-loc_1795592492641_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7791"
    },
    {
      "id": 7790,
      "name": "bat-rel-point-loc_1795592492301_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7790"
    },
    {
      "id": 7789,
      "name": "bat-rel-crew-loc_1795592491898_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7789"
    },
    {
      "id": 7788,
      "name": "bat-rel-child-loc_1795592491555_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7788"
    },
    {
      "id": 7787,
      "name": "bat-rel-root-loc_1795592491217_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7787"
    },
    {
      "id": 7786,
      "name": "bat-rel-parent-loc_1795592490818_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7786"
    },
    {
      "id": 7478,
      "name": "bat-rel-resource_1795592493340_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7478"
    },
    {
      "id": 7785,
      "name": "bat-rel-counterparty-loc_1795592384402_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7785"
    },
    {
      "id": 7784,
      "name": "bat-rel-foreign-loc_1795592384036_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7784"
    },
    {
      "id": 7783,
      "name": "bat-rel-point-loc_1795592383680_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7783"
    },
    {
      "id": 7782,
      "name": "bat-rel-crew-loc_1795592383305_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7782"
    },
    {
      "id": 7781,
      "name": "bat-rel-child-loc_1795592382906_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7781"
    },
    {
      "id": 7780,
      "name": "bat-rel-root-loc_1795592381912_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7780"
    },
    {
      "id": 7779,
      "name": "bat-rel-parent-loc_1795592378885_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7779"
    },
    {
      "id": 7477,
      "name": "bat-rel-resource_1795592384870_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7477"
    },
    {
      "id": 7806,
      "name": "bat-rel-counterparty-loc_1795592671652_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7806"
    },
    {
      "id": 7805,
      "name": "bat-rel-foreign-loc_1795592671138_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7805"
    },
    {
      "id": 7804,
      "name": "bat-rel-point-loc_1795592670543_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7804"
    },
    {
      "id": 7803,
      "name": "bat-rel-crew-loc_1795592669940_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7803"
    },
    {
      "id": 7802,
      "name": "bat-rel-child-loc_1795592669343_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7802"
    },
    {
      "id": 7801,
      "name": "bat-rel-root-loc_1795592668806_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7801"
    },
    {
      "id": 7800,
      "name": "bat-rel-parent-loc_1795592668322_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7800"
    },
    {
      "id": 7480,
      "name": "bat-rel-resource_1795592672143_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7480"
    }
  ]
}
```

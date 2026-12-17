# api-final-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "9",
    "passed": "8",
    "failed": "1",
    "skipped": "0"
  },
  "testsByStatus": {
    "PASS": 8,
    "FAIL": 1
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 4902,
      "startedAt": "2026-11-25T09:35:30 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 2446,
      "startedAt": "2026-11-25T09:35:55 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 3705,
      "startedAt": "2026-11-25T09:36:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1247,
      "startedAt": "2026-11-25T09:36:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1208,
      "startedAt": "2026-11-25T09:37:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 2282,
      "startedAt": "2026-11-25T09:37:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1096,
      "startedAt": "2026-11-25T09:38:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-25T09:38:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "closeScenarioRequests",
      "status": "PASS",
      "durationMs": 1,
      "startedAt": "2026-11-25T09:38:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "cleanupScenario",
      "status": "PASS",
      "durationMs": 22970,
      "startedAt": "2026-11-25T09:38:24 EET",
      "error": null
    }
  ],
  "methods": [
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "commentsAndListsPersist",
      "status": "PASS",
      "durationMs": 6122,
      "startedAt": "2026-11-25T09:35:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "concurrentCompatibleRequestsKeepDistinctIds",
      "status": "PASS",
      "durationMs": 19528,
      "startedAt": "2026-11-25T09:35:35 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "concurrentShipmentsCannotOverspendStock",
      "status": "PASS",
      "durationMs": 19700,
      "startedAt": "2026-11-25T09:35:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "creationPermissionIsScoped",
      "status": "PASS",
      "durationMs": 20104,
      "startedAt": "2026-11-25T09:36:21 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "declineNeedsReasonAndResponderPermission",
      "status": "PASS",
      "durationMs": 23378,
      "startedAt": "2026-11-25T09:36:42 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "invalidAndStaleAmountsAreAtomic",
      "status": "FAIL",
      "durationMs": 32464,
      "startedAt": "2026-11-25T09:37:07 EET",
      "error": "\n              \nMultiple Failures (4 failures)\n-- failure 1 --\n[Reject amount 11.0: [{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189032534Z\",\"updatedAt\":\"2026-11-25T07:37:32.189032534Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.0,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191349888Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:128)\n-- failure 2 --\n[No partial save for 11.0] \nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:129)\n-- failure 3 --\n[Revalidate stale stock: [{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467023Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467023Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062376598Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:136)\n-- failure 4 --\nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:137)\n            "
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "shipAndReceiveChangeOnlyParticipantStock",
      "status": "PASS",
      "durationMs": 19285,
      "startedAt": "2026-11-25T09:37:42 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "stockIsVisibleWithoutSupplierInventoryGrant",
      "status": "PASS",
      "durationMs": 17213,
      "startedAt": "2026-11-25T09:38:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest",
      "method": "suppliersAndSourcesStayInBattalion",
      "status": "PASS",
      "durationMs": 4375,
      "startedAt": "2026-11-25T09:38:19 EET",
      "error": null
    }
  ],
  "allureResults": [
    {
      "name": "[TC-BIR-API-001] creationPermissionIsScoped",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.creationPermissionIsScoped",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-003] stockIsVisibleWithoutSupplierInventoryGrant",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.stockIsVisibleWithoutSupplierInventoryGrant",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.concurrentCompatibleRequestsKeepDistinctIds",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.suppliersAndSourcesStayInBattalion",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.shipAndReceiveChangeOnlyParticipantStock",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.declineNeedsReasonAndResponderPermission",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-004] commentsAndListsPersist",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.commentsAndListsPersist",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.concurrentShipmentsCannotOverspendStock",
      "status": "passed",
      "details": null
    },
    {
      "name": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "fullName": "com.erp.tests.functional.relocation.BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic",
      "status": "failed",
      "details": "\r\nMultiple Failures (4 failures)\r\n-- failure 1 --\r\n[Reject amount 11.0: [{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189032534Z\",\"updatedAt\":\"2026-11-25T07:37:32.189032534Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.0,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191349888Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \r\nexpected: 400\r\n but was: 200\r\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:128)\r\n-- failure 2 --\r\n[No partial save for 11.0] \r\nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\r\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L]\r\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:129)\r\n-- failure 3 --\r\n[Revalidate stale stock: [{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467023Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467023Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062376598Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \r\nexpected: 400\r\n but was: 200\r\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:136)\r\n-- failure 4 --\r\nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\r\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L]\r\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:137)"
    }
  ],
  "screenshots": [],
  "concurrencyEvidence": [
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "intervals": "[startNs=585226646510500 endNs=585227070448800 HTTP=200 body=[{\"id\":23,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315079728Z\",\"updatedAt\":\"2026-11-25T07:35:53.315079728Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.0,\"sentAmount\":null}],\"comments\":[{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865092Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}], startNs=585226646554800 endNs=585227073267000 HTTP=200 body=[{\"id\":22,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746337Z\",\"updatedAt\":\"2026-11-25T07:35:53.313746337Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.0,\"sentAmount\":null}],\"comments\":[{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466290Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]]"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "intervals": "[startNs=585248760681100 endNs=585249291967700 HTTP=200 body={\"id\":27804,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"bir-5ab0ef5d\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":164,\"name\":\"bir-5ab0ef5d-category\"},\"id\":7473,\"imagePath\":null,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":7.0,\"batches\":[{\"id\":52112,\"amount\":7.0,\"batchUuid\":\"ccf9501b-5b75-4324-ab6e-8cddcbd2122c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"recipient\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":24,\"locationRequestShort\":false,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:36:15.380361638Z\",\"updatedAt\":\"2026-11-25T07:36:15.380361638Z\"}, startNs=585248760613800 endNs=585249255942000 HTTP=400 body={\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для bir-5ab0ef5d-resource_1795592067374_T3\"]}]}]"
    }
  ],
  "featureHttpEvidence": [
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":5,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":26,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984443559Z\",\"updatedAt\":\"2026-11-25T07:36:25.984443559Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.0,\"sentAmount\":null}],\"comments\":[{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425112Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":26,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:25.984444Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":26,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:25.984444Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-001] creationPermissionIsScoped",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":26,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:25.984444Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":1,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":6,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-003] stockIsVisibleWithoutSupplierInventoryGrant",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/sources?resourceIds=7473&storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"resourceId\":7473,\"unit\":\"шт\",\"requesterAmount\":3.00000,\"sources\":[{\"storageId\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"freeAmount\":10.00000}]}]"
    },
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":23,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315079728Z\",\"updatedAt\":\"2026-11-25T07:35:53.315079728Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.0,\"sentAmount\":null}],\"comments\":[{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865092Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":22,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746337Z\",\"updatedAt\":\"2026-11-25T07:35:53.313746337Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.0,\"sentAmount\":null}],\"comments\":[{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466290Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/23",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":23,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:53.315080Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-008] concurrentCompatibleRequestsKeepDistinctIds",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/22",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":22,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:53.313746Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/suppliers?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":7768,\"name\":\"bir-5ab0ef5d-battalion-loc_1795592059971_T3\"},{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"}]"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/suppliers?storageId=7772",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":7771,\"name\":\"bir-5ab0ef5d-other-battalion-loc_1795592062913_T3\"}]"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/sources?resourceIds=7473&storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"resourceId\":7473,\"unit\":\"шт\",\"requesterAmount\":3.00000,\"sources\":[{\"storageId\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"freeAmount\":10.00000}]}]"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":30,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:59.929348Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":29,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:41.762028Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":28,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:40.602709Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":10,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 400 Bad Request",
      "responseBody": "{\"errors\":[{\"field\":\"requests[1].supplierStorageId\",\"messages\":[\"Локацію-постачальника можна обрати лише в межах групи внутрішніх запитів локації-запитувача\"]}]}"
    },
    {
      "test": "[TC-BIR-API-002] suppliersAndSourcesStayInBattalion",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":30,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:59.929348Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":29,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:41.762028Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":28,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:40.602709Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":10,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":30,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194193545Z\",\"updatedAt\":\"2026-11-25T07:37:58.194193545Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.0,\"sentAmount\":null}],\"comments\":[{\"id\":62,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:58.196865359Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27806,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"bir-5ab0ef5d\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":164,\"name\":\"bir-5ab0ef5d-category\"},\"id\":7473,\"imagePath\":null,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":4.0,\"batches\":[{\"id\":52113,\"amount\":4.0,\"batchUuid\":\"ccf9501b-5b75-4324-ab6e-8cddcbd2122c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"recipient\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":30,\"locationRequestShort\":false,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:37:58.682867933Z\",\"updatedAt\":\"2026-11-25T07:37:58.682867933Z\"}"
    },
    {
      "test": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/30",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":30,\"state\":\"SHIPPED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"CREATED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:58.694517Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[{\"id\":63,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27806\",\"createdAt\":\"2026-11-25T07:37:58.688279Z\",\"unread\":true},{\"id\":62,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:58.196865Z\",\"unread\":false}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27806/resolve?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27806,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"bir-5ab0ef5d\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":164,\"name\":\"bir-5ab0ef5d-category\"},\"id\":7473,\"imagePath\":null,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":4.00000,\"batches\":[{\"id\":52113,\"amount\":4.00000,\"batchUuid\":\"ccf9501b-5b75-4324-ab6e-8cddcbd2122c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"recipient\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":30,\"locationRequestShort\":false,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:37:59.891429875Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:37:58.682868Z\",\"updatedAt\":\"2026-11-25T07:37:59.898970338Z\"}"
    },
    {
      "test": "[TC-BIR-API-007] shipAndReceiveChangeOnlyParticipantStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/30",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":30,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:59.929348Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[{\"id\":64,\"authorName\":\"Система\",\"text\":\"Переміщення №27806 отримано, запит виконано\",\"createdAt\":\"2026-11-25T07:37:59.925634Z\",\"unread\":true},{\"id\":63,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27806\",\"createdAt\":\"2026-11-25T07:37:58.688279Z\",\"unread\":true},{\"id\":62,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:58.196865Z\",\"unread\":false}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":27,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616189Z\",\"updatedAt\":\"2026-11-25T07:37:02.439616189Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.0,\"sentAmount\":null}],\"comments\":[{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233406Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27/decline?storageId=7770",
      "responseStatus": "HTTP/1.1 400 Bad Request",
      "responseBody": "{\"errors\":[{\"field\":\"reason\",\"messages\":[\"Вкажіть причину відхилення\"]}]}"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27/decline?storageId=7770",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27/decline?storageId=7770",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:02.439616Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27/decline?storageId=7770",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":true,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:04.457720825Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":56,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reason\",\"createdAt\":\"2026-11-25T07:37:04.455574862Z\",\"unread\":false},{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-006] declineNeedsReasonAndResponderPermission",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":true,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:04.457721Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":56,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reason\",\"createdAt\":\"2026-11-25T07:37:04.455575Z\",\"unread\":true},{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":false}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784396Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784396Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.0,\"sentAmount\":null}],\"comments\":[{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396173779Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396174Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21/comments",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":41,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reply\",\"createdAt\":\"2026-11-25T07:35:27.505973783Z\",\"unread\":null}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":41,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reply\",\"createdAt\":\"2026-11-25T07:35:27.505974Z\",\"unread\":true},{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396174Z\",\"unread\":false}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=INCOMING&page=0&size=100&storageIds=7770",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=INCOMING&page=0&size=100&storageIds=7770",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-004] commentsAndListsPersist",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21/comments",
      "responseStatus": "HTTP/1.1 403 Forbidden",
      "responseBody": "Access Denied"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":24,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165444Z\",\"updatedAt\":\"2026-11-25T07:36:14.062165444Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":47,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.064479666Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":25,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538051756Z\",\"updatedAt\":\"2026-11-25T07:36:14.538051756Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":48,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.539905927Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/24",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":24,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:14.062165Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":47,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.064480Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27804,\"version\":0,\"type\":\"RESOURCE\",\"state\":\"CREATED\",\"description\":\"bir-5ab0ef5d\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":164,\"name\":\"bir-5ab0ef5d-category\"},\"id\":7473,\"imagePath\":null,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":7.0,\"batches\":[{\"id\":52112,\"amount\":7.0,\"batchUuid\":\"ccf9501b-5b75-4324-ab6e-8cddcbd2122c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"recipient\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":24,\"locationRequestShort\":false,\"date\":\"2026-11-25\",\"receivedAt\":null,\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:36:15.380361638Z\",\"updatedAt\":\"2026-11-25T07:36:15.380361638Z\"}"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false",
      "responseStatus": "HTTP/1.1 400 Bad Request",
      "responseBody": "{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для bir-5ab0ef5d-resource_1795592067374_T3\"]}]}"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/24",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":24,\"state\":\"SHIPPED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"CREATED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:15.405832Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[{\"id\":49,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27804\",\"createdAt\":\"2026-11-25T07:36:15.397696Z\",\"unread\":true},{\"id\":47,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.064480Z\",\"unread\":false}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "[TC-BIR-API-009] concurrentShipmentsCannotOverspendStock",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/25",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":25,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:14.538052Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":48,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.539906Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":7,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 400 Bad Request",
      "responseBody": "{\"errors\":[{\"field\":\"requests[0].lines[0].amount\",\"messages\":[\"Кількість повинна бути більша від нуля\"]}]}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":7,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 400 Bad Request",
      "responseBody": "{\"errors\":[{\"field\":\"requests[0].lines[0].amount\",\"messages\":[\"Кількість повинна бути більша від нуля\"]}]}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":7,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189032534Z\",\"updatedAt\":\"2026-11-25T07:37:32.189032534Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.0,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191349888Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:32.189033Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":1,\"unreadCommentsCount\":1},{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":8,\"totalPages\":1}}"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "POST",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/batch",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "[{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467023Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467023Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062376598Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]"
    },
    {
      "test": "[TC-BIR-API-005] invalidAndStaleAmountsAreAtomic",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests?direction=OUTGOING&page=0&size=100&storageIds=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"content\":[{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":1,\"unreadCommentsCount\":1},{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:32.189033Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":1,\"unreadCommentsCount\":1},{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2},{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":2,\"unreadCommentsCount\":1},{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[],\"commentsCount\":3,\"unreadCommentsCount\":2}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":9,\"totalPages\":1}}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":21,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:26.393784Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":41,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reply\",\"createdAt\":\"2026-11-25T07:35:27.505974Z\",\"unread\":true},{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396174Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925184Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":42,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:32.620269262Z\",\"unread\":false},{\"id\":41,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reply\",\"createdAt\":\"2026-11-25T07:35:27.505974Z\",\"unread\":true},{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396174Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/21",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":21,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:26.393784Z\",\"updatedAt\":\"2026-11-25T07:35:32.621925Z\",\"lines\":[{\"id\":22,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":42,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:32.620269Z\",\"unread\":false},{\"id\":41,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reply\",\"createdAt\":\"2026-11-25T07:35:27.505974Z\",\"unread\":true},{\"id\":40,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:26.396174Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/30",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":30,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:59.929348Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[{\"id\":64,\"authorName\":\"Система\",\"text\":\"Переміщення №27806 отримано, запит виконано\",\"createdAt\":\"2026-11-25T07:37:59.925634Z\",\"unread\":false},{\"id\":63,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27806\",\"createdAt\":\"2026-11-25T07:37:58.688279Z\",\"unread\":true},{\"id\":62,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:58.196865Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/30",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":30,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27806,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:58.194194Z\",\"updatedAt\":\"2026-11-25T07:37:59.929348Z\",\"lines\":[{\"id\":31,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":4.00000,\"sentAmount\":4.00000}],\"comments\":[{\"id\":64,\"authorName\":\"Система\",\"text\":\"Переміщення №27806 отримано, запит виконано\",\"createdAt\":\"2026-11-25T07:37:59.925634Z\",\"unread\":false},{\"id\":63,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27806\",\"createdAt\":\"2026-11-25T07:37:58.688279Z\",\"unread\":true},{\"id\":62,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:58.196865Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":true,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:04.457721Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":56,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reason\",\"createdAt\":\"2026-11-25T07:37:04.455575Z\",\"unread\":true},{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27/close?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506095Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":57,\"authorName\":\"Система\",\"text\":\"Запитувач закрив запит без дозапиту\",\"createdAt\":\"2026-11-25T07:37:06.880654770Z\",\"unread\":false},{\"id\":56,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reason\",\"createdAt\":\"2026-11-25T07:37:04.455575Z\",\"unread\":true},{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/27",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27,\"state\":\"DECLINED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":\"bir-5ab0ef5d-reason\",\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:02.439616Z\",\"updatedAt\":\"2026-11-25T07:37:06.882506Z\",\"lines\":[{\"id\":28,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":57,\"authorName\":\"Система\",\"text\":\"Запитувач закрив запит без дозапиту\",\"createdAt\":\"2026-11-25T07:37:06.880655Z\",\"unread\":false},{\"id\":56,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-reason\",\"createdAt\":\"2026-11-25T07:37:04.455575Z\",\"unread\":true},{\"id\":55,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:02.441233Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/22",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":22,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:53.313746Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/22/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258541816Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[{\"id\":45,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:56.254246792Z\",\"unread\":false},{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/22",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":22,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.313746Z\",\"updatedAt\":\"2026-11-25T07:35:56.258542Z\",\"lines\":[{\"id\":23,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":3.00000,\"sentAmount\":null}],\"comments\":[{\"id\":45,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:56.254247Z\",\"unread\":false},{\"id\":43,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.315466Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/23",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":23,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:53.315080Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/23/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732458Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":46,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:57.498825416Z\",\"unread\":false},{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/23",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":23,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:35:53.315080Z\",\"updatedAt\":\"2026-11-25T07:35:57.500732Z\",\"lines\":[{\"id\":24,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":2.00000,\"sentAmount\":null}],\"comments\":[{\"id\":46,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:35:57.498825Z\",\"unread\":false},{\"id\":44,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:35:53.317865Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/24",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":24,\"state\":\"SHIPPED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"CREATED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:15.405832Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[{\"id\":49,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27804\",\"createdAt\":\"2026-11-25T07:36:15.397696Z\",\"unread\":true},{\"id\":47,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.064480Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/relocations/27804/resolve?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":27804,\"version\":1,\"type\":\"RESOURCE\",\"state\":\"FINISHED\",\"description\":\"bir-5ab0ef5d\",\"invoiceNumber\":null,\"items\":[{\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":164,\"name\":\"bir-5ab0ef5d-category\"},\"id\":7473,\"imagePath\":null,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\",\"nonSeries\":false,\"notes\":null,\"properties\":null,\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":null},\"amount\":7.00000,\"batches\":[{\"id\":52112,\"amount\":7.00000,\"batchUuid\":\"ccf9501b-5b75-4324-ab6e-8cddcbd2122c\",\"batchNumber\":\"Партія невідомого походження\",\"isProduced\":false,\"paidAmount\":null,\"accResourceId\":null}]}],\"equipmentItems\":[],\"sender\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"recipient\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\",\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"parentId\":7768},\"orderId\":null,\"parcelId\":null,\"relocationTaskId\":null,\"relocationTaskOrderId\":null,\"locationRequestId\":24,\"locationRequestShort\":false,\"date\":\"2026-11-25\",\"receivedAt\":\"2026-11-25T07:36:18.442095133Z\",\"canGenerateInvoice\":true,\"hasExternalInvoicePhoto\":null,\"isPaidByCash\":null,\"paidAmount\":null,\"sendingPersonName\":null,\"sendingPersonRank\":null,\"receivingPersonName\":null,\"receivingPersonRank\":null,\"sendName\":null,\"receiveName\":null,\"files\":[],\"createdAt\":\"2026-11-25T07:36:15.380362Z\",\"updatedAt\":\"2026-11-25T07:36:18.450545132Z\"}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/24",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":24,\"state\":\"DONE\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":27804,\"relocationState\":\"FINISHED\",\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.062165Z\",\"updatedAt\":\"2026-11-25T07:36:18.518092Z\",\"lines\":[{\"id\":25,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":7.00000}],\"comments\":[{\"id\":51,\"authorName\":\"Система\",\"text\":\"Переміщення №27804 отримано, запит виконано\",\"createdAt\":\"2026-11-25T07:36:18.512764Z\",\"unread\":false},{\"id\":49,\"authorName\":\"Система\",\"text\":\"Відправлено переміщенням №27804\",\"createdAt\":\"2026-11-25T07:36:15.397696Z\",\"unread\":true},{\"id\":47,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.064480Z\",\"unread\":true}],\"commentsCount\":3,\"unreadCommentsCount\":2}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/25",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":25,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:14.538052Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":48,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.539906Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/25/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494770735Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":52,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:36:20.492427662Z\",\"unread\":false},{\"id\":48,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.539906Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/25",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":25,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:14.538052Z\",\"updatedAt\":\"2026-11-25T07:36:20.494771Z\",\"lines\":[{\"id\":26,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":52,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:36:20.492428Z\",\"unread\":false},{\"id\":48,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:14.539906Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/28",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:32.189033Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191350Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/28/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":28,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:40.602709214Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[{\"id\":60,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:37:40.601055868Z\",\"unread\":false},{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191350Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/28",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":28,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189033Z\",\"updatedAt\":\"2026-11-25T07:37:40.602709Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.00000,\"sentAmount\":null}],\"comments\":[{\"id\":60,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:37:40.601056Z\",\"unread\":false},{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191350Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/29",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062377Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/29/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":29,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:41.762028191Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":61,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:37:41.759861126Z\",\"unread\":false},{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062377Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/29",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":29,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467Z\",\"updatedAt\":\"2026-11-25T07:37:41.762028Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.00000,\"sentAmount\":null}],\"comments\":[{\"id\":61,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:37:41.759861Z\",\"unread\":false},{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062377Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":26,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:25.984444Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425Z\",\"unread\":true}],\"commentsCount\":1,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "PUT",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26/cancel?storageId=7769",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916207Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[{\"id\":54,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:36:42.333620623Z\",\"unread\":false},{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    },
    {
      "test": "cleanup: closeScenarioRequests",
      "method": "GET",
      "uri": "https://dev.cukerochka.sbs/server/api/v1/location-requests/26",
      "responseStatus": "HTTP/1.1 200 OK",
      "responseBody": "{\"id\":26,\"state\":\"CANCELLED\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:36:25.984444Z\",\"updatedAt\":\"2026-11-25T07:36:42.335916Z\",\"lines\":[{\"id\":27,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":1.00000,\"sentAmount\":null}],\"comments\":[{\"id\":54,\"authorName\":\"Система\",\"text\":\"Запит скасовано запитувачем\",\"createdAt\":\"2026-11-25T07:36:42.333621Z\",\"unread\":false},{\"id\":53,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:36:25.987425Z\",\"unread\":true}],\"commentsCount\":2,\"unreadCommentsCount\":1}"
    }
  ],
  "archivedOwnedEntities": [
    {
      "id": 7772,
      "name": "bir-5ab0ef5d-foreign-loc_1795592063490_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7772"
    },
    {
      "id": 7771,
      "name": "bir-5ab0ef5d-other-battalion-loc_1795592062913_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7771"
    },
    {
      "id": 7770,
      "name": "bir-5ab0ef5d-supplier-loc_1795592062219_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7770"
    },
    {
      "id": 7769,
      "name": "bir-5ab0ef5d-requester-loc_1795592061723_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7769"
    },
    {
      "id": 7768,
      "name": "bir-5ab0ef5d-battalion-loc_1795592059971_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7768"
    },
    {
      "id": 7767,
      "name": "bir-5ab0ef5d-parent-loc_1795592024815_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/storages/7767"
    },
    {
      "id": 7473,
      "name": "bir-5ab0ef5d-resource_1795592067374_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7473"
    },
    {
      "id": 7474,
      "name": "bir-5ab0ef5d-control_1795592067773_T3",
      "active": false,
      "uri": "https://dev.cukerochka.sbs/server/api/v1/resources/7474"
    }
  ]
}
```

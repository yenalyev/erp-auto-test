# Фактичні результати та докази

```json
{
  "runId": "resource-invoice-names-dev-20261125-r1",
  "counts": {
    "PASS": 6,
    "FAIL": 2,
    "SKIPPED": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testCaseId": "TC-RES-INAMES-UI-002",
      "status": "PASS",
      "durationMs": 10113,
      "executedAt": "2026-11-25T16:06:32",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-003",
      "status": "FAIL",
      "durationMs": 4709,
      "executedAt": "2026-11-25T16:06:44",
      "errorMessage": "Expecting actual:\n  \"У накладній: Інша Сапфір-rin-8c868a12 Друга, Накладна Сапфір-rin-8c868a12 Перша\"\nto start with:\n  \"У накладній: «\""
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-004",
      "status": "PASS",
      "durationMs": 10560,
      "executedAt": "2026-11-25T16:06:49",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-001",
      "status": "PASS",
      "durationMs": 8878,
      "executedAt": "2026-11-25T16:07:01",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-005",
      "status": "FAIL",
      "durationMs": 20442,
      "executedAt": "2026-11-25T16:07:10",
      "errorMessage": "Multiple Failures (4 failures)\n-- failure 1 --\n[Картка показує Накладна Сапфір-rin-8c868a12 Перша, reload=false] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:134)\n-- failure 2 --\n[Картка показує Інша Сапфір-rin-8c868a12 Друга, reload=false] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:134)\n-- failure 3 --\n[Картка показує Накладна Сапфір-rin-8c868a12 Перша, reload=true] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:134)\n-- failure 4 --\n[Картка показує Інша Сапфір-rin-8c868a12 Друга, reload=true] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:134)"
    },
    {
      "testCaseId": "TC-RES-INAMES-API-003",
      "status": "PASS",
      "durationMs": 7032,
      "executedAt": "2026-11-25T16:05:42",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-001",
      "status": "PASS",
      "durationMs": 6764,
      "executedAt": "2026-11-25T16:05:49",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-002",
      "status": "PASS",
      "durationMs": 5987,
      "executedAt": "2026-11-25T16:05:56",
      "errorMessage": null
    }
  ],
  "allure": [
    {
      "name": "[TC-RES-INAMES-UI-001] namesHaveDottedUnderlineAndCompleteTooltip",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-001] globalSearchReturnsCanonicalAndAccountingMatches",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.globalSearchReturnsCanonicalAndAccountingMatches",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-002] aliasOnlySearchShowsSmallHighlightedSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-002] scopedSearchPreservesVisibilityAndPagination",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.scopedSearchPreservesVisibilityAndPagination",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-003] anonymousCannotReadInvoiceAliases",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.anonymousCannotReadInvoiceAliases",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-003] aliasSubtitleUsesAgreedQuotationFormat",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleUsesAgreedQuotationFormat",
      "status": "failed"
    },
    {
      "name": "[TC-RES-INAMES-UI-004] canonicalNameMatchSuppressesInvoiceSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-005] resourceCardDisplaysInvoiceNamesAfterReload",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "status": "failed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup resource 11910",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11911",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11912",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11913",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 283",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 10102",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10103",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10104",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 11914",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11915",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11916",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11917",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 284",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 10106",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10107",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10108",
      "value": "active=false"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261125-r1\\Owned invoice-name data-0978eb36-e0be-41b4-a9f6-ee529b6d3a97-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11910",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11910-1190f49d-90e3-4719-8373-fe6f47d54df6-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11911",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11911-2682eb3c-7ba5-4817-b34d-49ea3636f45e-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11912",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11912-6147d2cd-3c20-4a10-ac31-e65065eb6252-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11913",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11913-ef4e9d77-0ab6-4aec-aa06-a8c7ebcd3fcf-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup region 283",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup region 283-81abae97-506f-4891-a48f-4cd9408131a1-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10102",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10102-ea789dad-3efe-4913-9f26-8017222175d4-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10103",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10103-3590b9be-de6c-4429-9401-552e423ea6aa-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10104",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10104-34840677-7522-4e51-8328-404afbf3fb17-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 — назви у tooltip",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-001 _ назви у tooltip-bd70d0f2-7be3-48c3-b929-dbdd89a60876-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 - final state",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-001 - final state-0f6a6e9e-9b7f-4591-9c99-f05cbbed04f5-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261125-r1\\Owned invoice-name data-066f45bf-b0d3-400a-97de-fc4e40d6d20a-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11914",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11914-1496a017-f2e0-4ebe-a509-3d0a38843373-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11915",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11915-795bfc0c-ea4b-47a8-a1b5-21e98edbdb70-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11916",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11916-47f4358f-66d3-4160-91fa-d0477a687340-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11917",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup resource 11917-bb35d6aa-77b6-45c3-aa92-e3e73facc522-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup region 284",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup region 284-6545a407-df40-4603-98b2-81a7deb09b0c-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10106",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10106-14eb477d-1ba0-4b43-a7f5-c4cd26f6f722-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10107",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10107-6c76a370-1280-4650-a3b8-f29d7b3ac3bd-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10108",
      "file": "resource-invoice-names-dev-20261125-r1\\Cleanup location 10108-9869edff-ba62-404d-bbbd-59826e291566-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 — пошук за назвою накладної",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-002 _ пошук за назвою накладної-befe6c63-c919-41fa-bfbb-84013afc8ae5-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 - final state",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-002 - final state-22bd85d1-3dd2-4b51-abd5-48641052b131-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleUsesAgreedQuotationFormat",
      "label": "TC-RES-INAMES-UI-003 — формат підпису",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-003 _ формат підпису-1e19da0f-e91f-4e93-a3c8-3a355a832060-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleUsesAgreedQuotationFormat",
      "label": "Actual invoice-match text",
      "file": "resource-invoice-names-dev-20261125-r1\\Actual invoice-match text-f5b968f6-b693-4c08-9d09-9a12c841c5f5-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleUsesAgreedQuotationFormat",
      "label": "TC-RES-INAMES-UI-003 - failure",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-003 - failure-e9ec3a61-8142-486e-9786-c54b5a9debda-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 — збіг у назві без підпису",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-004 _ збіг у назві без підпису-bb86ab8b-4230-45dc-b065-a3ca7277d57f-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 - final state",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-004 - final state-987b5b14-8cbf-4a6d-a35a-0b5d24357168-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка, reload=false",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-005 _ картка_ reload_false-23d5afa8-0dc8-403e-a4b1-8f32a34af8a6-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Resource card text reload=false",
      "file": "resource-invoice-names-dev-20261125-r1\\Resource card text reload_false-97f1d8db-9cba-4321-b72c-9448fe192476-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка, reload=true",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-005 _ картка_ reload_true-2d5fd377-a0c0-4707-800c-167c14d9fdfe-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Resource card text reload=true",
      "file": "resource-invoice-names-dev-20261125-r1\\Resource card text reload_true-59701ee5-e98a-4302-adbf-9022670fa53b-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 - failure",
      "file": "resource-invoice-names-dev-20261125-r1\\TC-RES-INAMES-UI-005 - failure-65b9a38d-7a4b-4a8c-841a-1867b53ec1b6-attachment.png"
    }
  ]
}
```

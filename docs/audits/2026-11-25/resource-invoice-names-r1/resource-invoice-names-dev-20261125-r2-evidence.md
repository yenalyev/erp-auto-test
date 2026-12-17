# Фактичні результати та докази

```json
{
  "runId": "resource-invoice-names-dev-20261125-r2",
  "counts": {
    "PASS": 7,
    "FAIL": 1,
    "SKIPPED": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testCaseId": "TC-RES-INAMES-UI-002",
      "status": "PASS",
      "durationMs": 9502,
      "executedAt": "2026-11-25T16:21:27",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-003",
      "status": "PASS",
      "durationMs": 6997,
      "executedAt": "2026-11-25T16:21:37",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-004",
      "status": "PASS",
      "durationMs": 9087,
      "executedAt": "2026-11-25T16:21:45",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-001",
      "status": "PASS",
      "durationMs": 7367,
      "executedAt": "2026-11-25T16:21:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-005",
      "status": "FAIL",
      "durationMs": 16044,
      "executedAt": "2026-11-25T16:22:02",
      "errorMessage": "Multiple Failures (4 failures)\n-- failure 1 --\n[Картка показує Накладна Сапфір-rin-79bbaa34 Перша, reload=false] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:136)\n-- failure 2 --\n[Картка показує Інша Сапфір-rin-79bbaa34 Друга, reload=false] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:136)\n-- failure 3 --\n[Картка показує Накладна Сапфір-rin-79bbaa34 Перша, reload=true] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:136)\n-- failure 4 --\n[Картка показує Інша Сапфір-rin-79bbaa34 Друга, reload=true] \nExpecting value to be true but was false\nat ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload(ResourceInvoiceNamesUiTest.java:136)"
    },
    {
      "testCaseId": "TC-RES-INAMES-API-003",
      "status": "PASS",
      "durationMs": 4445,
      "executedAt": "2026-11-25T16:20:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-001",
      "status": "PASS",
      "durationMs": 7587,
      "executedAt": "2026-11-25T16:20:40",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-002",
      "status": "PASS",
      "durationMs": 6503,
      "executedAt": "2026-11-25T16:20:47",
      "errorMessage": null
    }
  ],
  "allure": [
    {
      "name": "[TC-RES-INAMES-API-003] anonymousCannotReadInvoiceAliases",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.anonymousCannotReadInvoiceAliases",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-005] resourceCardDisplaysInvoiceNamesAfterReload",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "status": "failed"
    },
    {
      "name": "[TC-RES-INAMES-UI-004] canonicalNameMatchSuppressesInvoiceSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-001] globalSearchReturnsCanonicalAndAccountingMatches",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.globalSearchReturnsCanonicalAndAccountingMatches",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-001] namesHaveDottedUnderlineAndCompleteTooltip",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-002] scopedSearchPreservesVisibilityAndPagination",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.scopedSearchPreservesVisibilityAndPagination",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-003] aliasSubtitleShowsMatchingInvoiceNames",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-002] aliasOnlySearchShowsSmallHighlightedSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "status": "passed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup resource 11925",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11926",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11927",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11928",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 287",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 10139",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10140",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10141",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 11935",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11936",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11937",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 11938",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 288",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 10145",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10146",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 10147",
      "value": "active=false"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка, reload=false",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-005 _ картка_ reload_false-d11b9784-901b-4cf3-b73c-8c0c15a0b702-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Resource card text reload=false",
      "file": "resource-invoice-names-dev-20261125-r2\\Resource card text reload_false-fad5fe73-4fab-4539-99d2-62bea746cfe4-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка, reload=true",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-005 _ картка_ reload_true-28a16120-4619-4aaa-84ce-654a2bff60f4-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Resource card text reload=true",
      "file": "resource-invoice-names-dev-20261125-r2\\Resource card text reload_true-611dd9e3-b677-4dec-bd15-1374f79cc572-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 - failure",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-005 - failure-3c72eb86-8a94-4189-9d77-a83cf056c3f3-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 — збіг у назві без підпису",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-004 _ збіг у назві без підпису-ef17ee7a-d659-4135-9188-10f5d1a2d2b9-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 - final state",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-004 - final state-4945115b-486c-43a5-b256-54fd37010d27-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 — назви у tooltip",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-001 _ назви у tooltip-51b58296-a542-4672-bbb9-c6517a516d42-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 - final state",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-001 - final state-ffdf07e1-3cb5-43bc-8124-992a62a2b87e-attachment.png"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261125-r2\\Owned invoice-name data-e3fdc80b-bbf4-49ad-994d-2ec75382c43e-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11925",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11925-53fb7d61-bf9a-424d-bc1a-fcc5c5cd2f38-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11926",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11926-3dd3f1e7-e1d3-4984-8029-c6ce7ef789d3-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11927",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11927-b33a9a49-617e-40e3-97a8-7986e664d10b-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 11928",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11928-b28e4250-07f5-405c-aa25-fa77fc51574c-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup region 287",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup region 287-15729338-f8fe-402d-b377-94c247e68c1f-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10139",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10139-333d2c71-0afb-4166-8880-f76091fe4655-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10140",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10140-dcac0b4a-cac2-4a5c-89bc-72829f81d9a3-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 10141",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10141-5aa5a670-4bb7-4a16-ac19-bf015430e39a-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 — формат підпису",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-003 _ формат підпису-b7f9101d-7098-4704-8b39-1e45c6998963-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "Actual invoice-match text",
      "file": "resource-invoice-names-dev-20261125-r2\\Actual invoice-match text-1929e2cb-ff01-4a2d-a0e3-38b44ee8ce89-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 - final state",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-003 - final state-e02fcd9d-63f9-4a6c-83b1-e180dba48d00-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261125-r2\\Owned invoice-name data-e0392134-cc0f-4841-a335-70594d178fa4-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11935",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11935-c58c0d3e-b21a-4af6-925c-4b0d5a32f765-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11936",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11936-b31959ef-d82b-4db2-ab35-f67f0b79913b-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11937",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11937-cebd0e17-038f-4c29-bb92-91dbef00c471-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 11938",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup resource 11938-ebacfbd7-d5ba-4f53-b17f-b70ce9a65a15-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup region 288",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup region 288-4517c398-55af-4d5c-ab7c-be01decd6623-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10145",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10145-0152fe24-5897-42f3-9fc8-7c9ee194fcef-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10146",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10146-243e9210-9596-4d35-b109-a295897dd288-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 10147",
      "file": "resource-invoice-names-dev-20261125-r2\\Cleanup location 10147-7d83e5fb-dfc1-4081-86e0-1f2ffc2b053d-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 — пошук за назвою накладної",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-002 _ пошук за назвою накладної-7eb795fb-4ff2-4a96-9b61-3276c4059539-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 - final state",
      "file": "resource-invoice-names-dev-20261125-r2\\TC-RES-INAMES-UI-002 - final state-54dd0fdd-2c6c-4335-b50e-dbb864e6a344-attachment.png"
    }
  ]
}
```

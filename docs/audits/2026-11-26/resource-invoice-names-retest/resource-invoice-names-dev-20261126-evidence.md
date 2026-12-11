# Фактичні результати та докази

```json
{
  "runId": "resource-invoice-names-dev-20261126",
  "counts": {
    "PASS": 8,
    "FAIL": 0,
    "SKIPPED": 0
  },
  "configurationFailures": [],
  "results": [
    {
      "testCaseId": "TC-RES-INAMES-UI-002",
      "status": "PASS",
      "durationMs": 10486,
      "executedAt": "2026-11-26T11:29:16",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-003",
      "status": "PASS",
      "durationMs": 9070,
      "executedAt": "2026-11-26T11:29:29",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-004",
      "status": "PASS",
      "durationMs": 12418,
      "executedAt": "2026-11-26T11:29:39",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-001",
      "status": "PASS",
      "durationMs": 11850,
      "executedAt": "2026-11-26T11:29:54",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-UI-005",
      "status": "PASS",
      "durationMs": 30799,
      "executedAt": "2026-11-26T11:30:07",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-003",
      "status": "PASS",
      "durationMs": 3981,
      "executedAt": "2026-11-26T11:28:17",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-001",
      "status": "PASS",
      "durationMs": 7703,
      "executedAt": "2026-11-26T11:28:21",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-INAMES-API-002",
      "status": "PASS",
      "durationMs": 7183,
      "executedAt": "2026-11-26T11:28:29",
      "errorMessage": null
    }
  ],
  "allure": [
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
      "name": "[TC-RES-INAMES-UI-004] canonicalNameMatchSuppressesInvoiceSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-003] aliasSubtitleShowsMatchingInvoiceNames",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-001] namesHaveDottedUnderlineAndCompleteTooltip",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-005] resourceCardDisplaysInvoiceNamesAfterReload",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-002] aliasOnlySearchShowsSmallHighlightedSubtitle",
      "fullName": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-001] globalSearchReturnsCanonicalAndAccountingMatches",
      "fullName": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest.globalSearchReturnsCanonicalAndAccountingMatches",
      "status": "passed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup resource 13197",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13198",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13199",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13200",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 313",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 11007",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 11008",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 11009",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 13222",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13223",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13224",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 13225",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 314",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 11022",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 11023",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 11024",
      "value": "active=false"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261126/Owned invoice-name data-9aeb8eea-68d3-4331-9b1c-6569717561d9-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 13197",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13197-ce96a102-3471-41a6-9782-29e488fa27d9-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 13198",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13198-b98006d6-8ea1-4560-958d-2069dddb42ea-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 13199",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13199-3ec767f9-7dd2-42bc-898d-7f45c0c8cb15-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 13200",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13200-57202dbd-e0c0-4c89-b82e-bbcaf9ecad4e-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup region 313",
      "file": "resource-invoice-names-dev-20261126/Cleanup region 313-23393502-bb30-4bad-8cb6-61a0f39417c0-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 11007",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11007-719d0b86-211c-4d87-ac8f-1523351c9347-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 11008",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11008-094f6630-068b-4bd9-b526-7882fc6aee0a-attachment.txt"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 11009",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11009-e6cf8f6b-5df1-4a19-9e80-64ef0b56105c-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 — збіг у назві без підпису",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-004 _ збіг у назві без підпису-927fba4f-218d-43c7-878f-ad0dc9fdb2bc-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 - final state",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-004 - final state-28a13998-5951-4f66-8aa8-dfe196201e66-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 — формат підпису",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-003 _ формат підпису-176ac2a9-374f-47fb-be1f-fcceaefb7fe7-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "Actual invoice-match text",
      "file": "resource-invoice-names-dev-20261126/Actual invoice-match text-db896c30-c214-4871-983c-d211dcea8382-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 - final state",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-003 - final state-264b7f29-bb3d-4d8d-92ba-59655f39cadb-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 — назви у tooltip",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-001 _ назви у tooltip-b41e9e2e-e927-45e4-900a-b6eaa165afc1-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 - final state",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-001 - final state-ebc4c30a-251c-4f0b-b350-027a7b1a3f78-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — назви у tooltip перед відкриттям картки",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ назви у tooltip перед відкриттям картки-15efd54c-afab-40ba-ae37-0e6ba895cd42-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка після відкриття",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ картка після відкриття-d40aa34a-30fc-4c49-a854-55e3513f911e-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка після перезавантаження",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ картка після перезавантаження-e9076fc3-b673-4779-9e81-e920f807ef8a-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 - final state",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 - final state-fe1b4175-2e17-4d0e-a83b-367c9a2c6071-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Текст картки після відкриття",
      "file": "resource-invoice-names-dev-20261126/Текст картки після відкриття-10969834-a714-472f-a282-b884ef654b36-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "Текст картки після перезавантаження",
      "file": "resource-invoice-names-dev-20261126/Текст картки після перезавантаження-02d418af-f3ea-4646-8733-c8014fa65c44-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 — пошук за назвою накладної",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-002 _ пошук за назвою накладної-880f4f41-5ac7-4408-9efb-61f48d09f431-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 - final state",
      "file": "resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-002 - final state-9549a403-4b73-4090-8de2-f5674c5965f7-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Owned invoice-name data",
      "file": "resource-invoice-names-dev-20261126/Owned invoice-name data-78d87833-86ac-4c69-aa66-e85594861d3f-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 13222",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13222-79530dd8-b052-4b97-8b30-40af397305f5-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 13223",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13223-cccf3b4f-bff2-449e-9a7b-f35110f63701-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 13224",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13224-bda16d44-c492-45a1-8852-c0b702101a26-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 13225",
      "file": "resource-invoice-names-dev-20261126/Cleanup resource 13225-9786d1d3-20b7-43f8-b5f2-311c138c7ada-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup region 314",
      "file": "resource-invoice-names-dev-20261126/Cleanup region 314-08e39edb-5756-4f23-bc59-2aff62032d10-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 11022",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11022-0dcb3240-c4e3-452f-bd77-d3691eff6f29-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 11023",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11023-a14e2d24-e264-4c8a-b029-44daf524fe61-attachment.txt"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 11024",
      "file": "resource-invoice-names-dev-20261126/Cleanup location 11024-6bfc4783-ab48-40cf-977b-99863234ee32-attachment.txt"
    }
  ]
}
```

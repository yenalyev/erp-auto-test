# evidence

```json
{
  "runId": "res-service-dev-20261214-invoice",
  "invocationCounts": {
    "PASS": 8
  },
  "configurationFailures": [],
  "invocations": [
    {
      "className": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "method": "aliasOnlySearchShowsSmallHighlightedSubtitle",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-UI-002",
      "durationMs": 7619,
      "startedAt": "2026-12-14T13:27:29 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "method": "aliasSubtitleShowsMatchingInvoiceNames",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-UI-003",
      "durationMs": 5944,
      "startedAt": "2026-12-14T13:27:37 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "method": "canonicalNameMatchSuppressesInvoiceSubtitle",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-UI-004",
      "durationMs": 7668,
      "startedAt": "2026-12-14T13:27:43 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "method": "namesHaveDottedUnderlineAndCompleteTooltip",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-UI-001",
      "durationMs": 5681,
      "startedAt": "2026-12-14T13:27:51 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "method": "resourceCardDisplaysInvoiceNamesAfterReload",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-UI-005",
      "durationMs": 11764,
      "startedAt": "2026-12-14T13:27:57 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "method": "anonymousCannotReadInvoiceAliases",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-API-003",
      "durationMs": 2413,
      "startedAt": "2026-12-14T13:26:56 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "method": "globalSearchReturnsCanonicalAndAccountingMatches",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-API-001",
      "durationMs": 4473,
      "startedAt": "2026-12-14T13:26:58 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "method": "scopedSearchPreservesVisibilityAndPagination",
      "status": "PASS",
      "testCaseId": "TC-RES-INAMES-API-002",
      "durationMs": 4522,
      "startedAt": "2026-12-14T13:27:03 EET",
      "errorMessage": ""
    }
  ],
  "allure": [
    {
      "name": "[TC-RES-INAMES-UI-003] aliasSubtitleShowsMatchingInvoiceNames",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-002] aliasOnlySearchShowsSmallHighlightedSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-003] anonymousCannotReadInvoiceAliases",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-005] resourceCardDisplaysInvoiceNamesAfterReload",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-002] scopedSearchPreservesVisibilityAndPagination",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-004] canonicalNameMatchSuppressesInvoiceSubtitle",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-API-001] globalSearchReturnsCanonicalAndAccountingMatches",
      "status": "passed"
    },
    {
      "name": "[TC-RES-INAMES-UI-001] namesHaveDottedUnderlineAndCompleteTooltip",
      "status": "passed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup resource 17991",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17992",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17993",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17994",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 747",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 16260",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16261",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16262",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17981",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17982",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17983",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup resource 17984",
      "value": "active=false; mappings=[]"
    },
    {
      "label": "Cleanup region 746",
      "value": "GET=404"
    },
    {
      "label": "Cleanup location 16257",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16258",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16259",
      "value": "active=false"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 — формат підпису",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-003 _ формат підпису-5be8ea06-bc26-49b7-ab9c-6f5ae0971ad2-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasSubtitleShowsMatchingInvoiceNames",
      "label": "TC-RES-INAMES-UI-003 - final state",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-003 - final state-fdaf8926-7a83-4889-80b6-b9cda6451273-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Owned invoice-name data",
      "file": "res-service-dev-20261214-invoice/Owned invoice-name data-5c0612d0-cd91-4364-9980-669e60f55368-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 17991",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17991-49ffb885-a3ff-40d7-81ae-083408bcd35b-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 17992",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17992-072b8c9d-24dc-491f-8058-51e6a9d44bc8-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 17993",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17993-2a19e039-50a1-4894-abb2-c9fe575f50c4-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup resource 17994",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17994-1992e06e-29e8-4850-b3fe-3ebc446a604f-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup region 747",
      "file": "res-service-dev-20261214-invoice/Cleanup region 747-f02e184b-9c7c-4060-aa2d-501daf065e44-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 16260",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16260-36ae4c14-7ef5-4a05-a2d3-f1b34c7e1088-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 16261",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16261-51fc166b-e796-45a0-8305-1580c8ee65b6-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest",
      "label": "Cleanup location 16262",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16262-559e5775-0678-4c1a-9490-220dbeda3e05-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 — пошук за назвою накладної",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-002 _ пошук за назвою накладної-3c9f30bd-040b-4c3f-9623-e135304c4e15-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.aliasOnlySearchShowsSmallHighlightedSubtitle",
      "label": "TC-RES-INAMES-UI-002 - final state",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-002 - final state-634ad6e0-24f7-4fe4-8d7c-88d3df57b2aa-attachment.png"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Owned invoice-name data",
      "file": "res-service-dev-20261214-invoice/Owned invoice-name data-6b44e80e-7ae1-46f5-acd3-a3b3bf18d5e6-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 17981",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17981-9b24ff40-2444-46e6-b4a9-a0de44ea13d8-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 17982",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17982-39ae05bb-974c-4c71-8100-109379f68717-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 17983",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17983-6b2c8acb-a3af-4597-8f84-a1e42d2ea8d8-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup resource 17984",
      "file": "res-service-dev-20261214-invoice/Cleanup resource 17984-e6ad5fa3-833e-4ecb-bbd3-c468120b8241-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup region 746",
      "file": "res-service-dev-20261214-invoice/Cleanup region 746-aaf099e5-165e-4333-8186-d8b9de0753c7-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 16257",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16257-8ae8b7dd-b558-414d-8edd-25ade4b417c7-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 16258",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16258-4f6e34ce-3f76-4ae1-9602-5c52c3c7ab2f-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest",
      "label": "Cleanup location 16259",
      "file": "res-service-dev-20261214-invoice/Cleanup location 16259-3ef3fe66-4664-41c7-b727-6938c367a7ec-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — назви у tooltip перед відкриттям картки",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-005 _ назви у tooltip перед відкриттям картки-5d55c318-82d8-472a-adfd-fc6505dc2781-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка після відкриття",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-005 _ картка після відкриття-6bdf5959-44e3-4fa8-8163-5dda7d442513-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 — картка після перезавантаження",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-005 _ картка після перезавантаження-eca990fb-c716-4fd3-a319-35fd3e602dc9-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.resourceCardDisplaysInvoiceNamesAfterReload",
      "label": "TC-RES-INAMES-UI-005 - final state",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-005 - final state-5584286e-96ac-4abf-9cc2-762c32741a85-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 — збіг у назві без підпису",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-004 _ збіг у назві без підпису-8f456707-8703-42d6-a349-35a230529d75-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.canonicalNameMatchSuppressesInvoiceSubtitle",
      "label": "TC-RES-INAMES-UI-004 - final state",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-004 - final state-8e38cd97-cf3c-42fc-b645-f1328138f7c7-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 — назви у tooltip",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-001 _ назви у tooltip-135e8715-f956-4bad-bfeb-0db75deda22e-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceInvoiceNamesUiTest.namesHaveDottedUnderlineAndCompleteTooltip",
      "label": "TC-RES-INAMES-UI-001 - final state",
      "file": "res-service-dev-20261214-invoice/TC-RES-INAMES-UI-001 - final state-7a9e9479-a5bd-4cd7-8d58-51ac2d1e4b40-attachment.png"
    }
  ]
}
```

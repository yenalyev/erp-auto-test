# evidence

```json
{
  "runId": "res-service-dev-20261214-r2",
  "invocationCounts": {
    "PASS": 15,
    "FAIL": 1
  },
  "configurationFailures": [],
  "invocations": [
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "anonymousCannotDownloadResourceIds",
      "status": "PASS",
      "testCaseId": "TC-RES-XLS-ID-API-003",
      "durationMs": 960,
      "startedAt": "2026-12-14T13:28:01 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "idIsFirstColumnAndLegacyHeadersArePreserved",
      "status": "PASS",
      "testCaseId": "TC-RES-XLS-ID-API-001",
      "durationMs": 12548,
      "startedAt": "2026-12-14T13:28:02 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "idsMatchResourcesAndDoNotShiftMetadata",
      "status": "FAIL",
      "testCaseId": "TC-RES-XLS-ID-API-002",
      "durationMs": 11866,
      "startedAt": "2026-12-14T13:28:15 EET",
      "errorMessage": "[No duplicated resource ID 6346] \nExpecting value to be true but was false"
    },
    {
      "className": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "method": "adminEditsAndClearsServiceWithReload",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-UI-001",
      "durationMs": 7895,
      "startedAt": "2026-12-14T13:27:37 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "method": "dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-UI-002",
      "durationMs": 9098,
      "startedAt": "2026-12-14T13:27:45 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "changeRequestSnapshotsApplyAndRejectService",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-008",
      "durationMs": 16507,
      "startedAt": "2026-12-14T13:25:45 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "concurrentEditsPersistWholePayload",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-006",
      "durationMs": 2754,
      "startedAt": "2026-12-14T13:26:02 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "createDefaultAndExplicitService",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-001",
      "durationMs": 4197,
      "startedAt": "2026-12-14T13:26:04 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "excelContainsServiceWithoutShiftingLegacyColumns",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-007",
      "durationMs": 17381,
      "startedAt": "2026-12-14T13:26:09 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 2260,
      "startedAt": "2026-12-14T13:26:26 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 2264,
      "startedAt": "2026-12-14T13:26:28 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 2313,
      "startedAt": "2026-12-14T13:26:31 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "readerAndAnonymousCannotEditService",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-004",
      "durationMs": 14286,
      "startedAt": "2026-12-14T13:26:33 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "serviceChangePreservesStockRecipePlanAndProduction",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-009",
      "durationMs": 25295,
      "startedAt": "2026-12-14T13:26:47 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "serviceFilterPreservesVisibilityAndPagination",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-005",
      "durationMs": 5432,
      "startedAt": "2026-12-14T13:27:13 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "updatePreservesMetadataAndLegacyFlows",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-002",
      "durationMs": 5079,
      "startedAt": "2026-12-14T13:27:18 EET",
      "errorMessage": ""
    }
  ],
  "allure": [
    {
      "name": "[TC-RES-SERVICE-UI-002] dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-UI-001] adminEditsAndClearsServiceWithReload",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-002] idsMatchResourcesAndDoNotShiftMetadata",
      "status": "failed"
    },
    {
      "name": "[TC-RES-SERVICE-API-006] concurrentEditsPersistWholePayload",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-001] createDefaultAndExplicitService",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-008] changeRequestSnapshotsApplyAndRejectService",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-007] excelContainsServiceWithoutShiftingLegacyColumns",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-001] idIsFirstColumnAndLegacyHeadersArePreserved",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-004] readerAndAnonymousCannotEditService",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-003] anonymousCannotDownloadResourceIds",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-005] serviceFilterPreservesVisibilityAndPagination",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-009] serviceChangePreservesStockRecipePlanAndProduction",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-002] updatePreservesMetadataAndLegacyFlows",
      "status": "passed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup verified resource 17998",
      "value": "active=false; repeated GET 200"
    },
    {
      "label": "Cleanup verified resource 17999",
      "value": "active=false; repeated GET 200"
    },
    {
      "label": "Multi-output cleanup",
      "value": "marker=tm-mo-ef090e9e, failures=[]"
    },
    {
      "label": "Cleanup resource 17972",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17973",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17974",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17977",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17978",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17980",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17990",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16248",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16249",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16250",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17995",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17996",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17997",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16263",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16264",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16265",
      "value": "active=false"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 — фільтр СЗУ",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-002 _ фільтр СЗУ-b16e5195-1198-4071-bec1-b8db23498776-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 — усі служби без витоку hidden",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-002 _ усі служби без витоку hidden-cd761396-5bd5-4aa4-89d4-b3fa3e9140a4-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 - final state",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-002 - final state-70a33c59-3e3f-4445-abdf-d230b099d09d-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.adminEditsAndClearsServiceWithReload",
      "label": "TC-RES-SERVICE-UI-001 — обрано СЗУ",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-001 _ обрано СЗУ-19c947e6-1cd2-47ee-8601-6e5ab33f1ba1-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.adminEditsAndClearsServiceWithReload",
      "label": "TC-RES-SERVICE-UI-001 — СЗУ після reload",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-001 _ СЗУ після reload-913a56dc-a6bf-4e43-9165-e0b3b2387ed0-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.adminEditsAndClearsServiceWithReload",
      "label": "TC-RES-SERVICE-UI-001 - final state",
      "file": "res-service-dev-20261214-r2/TC-RES-SERVICE-UI-001 - final state-cac05270-75d8-4b2b-8aa9-285829f5775a-attachment.png"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "label": "Cleanup verified resource 17998",
      "file": "res-service-dev-20261214-r2/Cleanup verified resource 17998-b9d9683c-5e80-44b0-9660-087d27028f43-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "label": "Cleanup verified resource 17999",
      "file": "res-service-dev-20261214-r2/Cleanup verified resource 17999-6708f620-c6e1-4651-84b3-c9452d29df9b-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest.idsMatchResourcesAndDoNotShiftMetadata",
      "label": "resources.xlsx",
      "file": "res-service-dev-20261214-r2/resources.xlsx-a138777f-6aac-4f3a-beea-e8c3dd676aa5-attachment.xlsx"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.concurrentEditsPersistWholePayload",
      "label": "Concurrent intervals nanoTime",
      "file": "res-service-dev-20261214-r2/Concurrent intervals nanoTime-6367c36d-9f0c-4244-a78e-d4fc0e57f251-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.excelContainsServiceWithoutShiftingLegacyColumns",
      "label": "service-resources.xlsx",
      "file": "res-service-dev-20261214-r2/service-resources.xlsx-455c007e-ca8c-4595-9ffa-c6172269d715-attachment.xlsx"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest.idIsFirstColumnAndLegacyHeadersArePreserved",
      "label": "resources.xlsx",
      "file": "res-service-dev-20261214-r2/resources.xlsx-fe035984-9d4c-46e6-890e-c6fb2313aaba-attachment.xlsx"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.serviceChangePreservesStockRecipePlanAndProduction",
      "label": "Owned multi-output fixture",
      "file": "res-service-dev-20261214-r2/Owned multi-output fixture-5a64d6c7-b1b0-4372-94b4-fb5b109857a8-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.serviceChangePreservesStockRecipePlanAndProduction",
      "label": "Multi-output cleanup",
      "file": "res-service-dev-20261214-r2/Multi-output cleanup-5de62342-f557-42e4-a3aa-a7df6259c1d2-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Owned service data",
      "file": "res-service-dev-20261214-r2/Owned service data-0ca7facc-d931-48d7-bc6d-72ff0e79d33e-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17972",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17972-772b1c7d-5db5-4167-8471-9a045b0cc8f4-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17973",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17973-80487852-6b23-4d21-af9d-44ffb84a1176-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17974",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17974-f8c4a639-da47-4024-a12f-0357821c3c9c-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17977",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17977-7852db46-7bfb-4562-861e-f13aa72f1086-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17978",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17978-c0a95ae9-43f1-44dd-9110-f1abc3798cd0-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17980",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17980-b9ec694b-10d7-44a1-a070-f0c54406e947-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17990",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17990-29270b9f-305c-4ab2-bc1d-73bf4418aa91-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16248",
      "file": "res-service-dev-20261214-r2/Cleanup location 16248-53e42567-133a-430c-9dfe-a809633905e4-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16249",
      "file": "res-service-dev-20261214-r2/Cleanup location 16249-3a95b973-1be5-4286-a532-d4bb112f8929-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16250",
      "file": "res-service-dev-20261214-r2/Cleanup location 16250-840281ef-1322-4e8a-bae2-7b0255f4533e-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Owned service data",
      "file": "res-service-dev-20261214-r2/Owned service data-76600e1b-0c49-4f54-9457-91493f017557-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17995",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17995-5ae17d62-b7dd-478a-9e7a-c9fb8719948c-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17996",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17996-196dee35-ea5f-48e7-93b6-a0e336047da3-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17997",
      "file": "res-service-dev-20261214-r2/Cleanup resource 17997-444ea1a5-9a73-4a04-9b9e-d45b136f91d6-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16263",
      "file": "res-service-dev-20261214-r2/Cleanup location 16263-5f12df5b-94ff-4081-8215-201a18f87108-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16264",
      "file": "res-service-dev-20261214-r2/Cleanup location 16264-4557b51a-bae7-4f61-a286-984bc0c82530-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16265",
      "file": "res-service-dev-20261214-r2/Cleanup location 16265-8112f85d-2cb0-4f8d-b8ae-1cfdc3702828-attachment.txt.md"
    }
  ]
}
```

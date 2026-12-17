# evidence

```json
{
  "runId": "res-service-dev-20261214-r1",
  "invocationCounts": {
    "PASS": 12,
    "FAIL": 2
  },
  "configurationFailures": [],
  "invocations": [
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "anonymousCannotDownloadResourceIds",
      "status": "PASS",
      "testCaseId": "TC-RES-XLS-ID-API-003",
      "durationMs": 924,
      "startedAt": "2026-12-14T13:22:08 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "idIsFirstColumnAndLegacyHeadersArePreserved",
      "status": "PASS",
      "testCaseId": "TC-RES-XLS-ID-API-001",
      "durationMs": 12663,
      "startedAt": "2026-12-14T13:22:09 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "method": "idsMatchResourcesAndDoNotShiftMetadata",
      "status": "FAIL",
      "testCaseId": "TC-RES-XLS-ID-API-002",
      "durationMs": 13214,
      "startedAt": "2026-12-14T13:22:21 EET",
      "errorMessage": "[No duplicated resource ID 6346] \nExpecting value to be true but was false"
    },
    {
      "className": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "method": "adminEditsAndClearsServiceWithReload",
      "status": "FAIL",
      "testCaseId": "TC-RES-SERVICE-UI-001",
      "durationMs": 32701,
      "startedAt": "2026-12-14T13:21:16 EET",
      "errorMessage": "Timeout 30000ms exceeded"
    },
    {
      "className": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "method": "dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-UI-002",
      "durationMs": 10792,
      "startedAt": "2026-12-14T13:21:48 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "concurrentEditsPersistWholePayload",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-006",
      "durationMs": 2099,
      "startedAt": "2026-12-14T13:20:11 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "createDefaultAndExplicitService",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-001",
      "durationMs": 2994,
      "startedAt": "2026-12-14T13:20:13 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "excelContainsServiceWithoutShiftingLegacyColumns",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-007",
      "durationMs": 15497,
      "startedAt": "2026-12-14T13:20:16 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 1524,
      "startedAt": "2026-12-14T13:20:32 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 1536,
      "startedAt": "2026-12-14T13:20:33 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "invalidServiceCannotMutateResource",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-003",
      "durationMs": 1480,
      "startedAt": "2026-12-14T13:20:35 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "readerAndAnonymousCannotEditService",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-004",
      "durationMs": 11760,
      "startedAt": "2026-12-14T13:20:36 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "serviceFilterPreservesVisibilityAndPagination",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-005",
      "durationMs": 4889,
      "startedAt": "2026-12-14T13:20:48 EET",
      "errorMessage": ""
    },
    {
      "className": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "method": "updatePreservesMetadataAndLegacyFlows",
      "status": "PASS",
      "testCaseId": "TC-RES-SERVICE-API-002",
      "durationMs": 6260,
      "startedAt": "2026-12-14T13:20:53 EET",
      "errorMessage": ""
    }
  ],
  "allure": [
    {
      "name": "[TC-RES-SERVICE-API-004] readerAndAnonymousCannotEditService",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-UI-002] dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-005] serviceFilterPreservesVisibilityAndPagination",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-002] idsMatchResourcesAndDoNotShiftMetadata",
      "status": "failed"
    },
    {
      "name": "[TC-RES-SERVICE-UI-001] adminEditsAndClearsServiceWithReload",
      "status": "broken"
    },
    {
      "name": "[TC-RES-SERVICE-API-006] concurrentEditsPersistWholePayload",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-003] anonymousCannotDownloadResourceIds",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-001] createDefaultAndExplicitService",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-002] updatePreservesMetadataAndLegacyFlows",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-003] invalidServiceCannotMutateResource",
      "status": "passed"
    },
    {
      "name": "[TC-RES-SERVICE-API-007] excelContainsServiceWithoutShiftingLegacyColumns",
      "status": "passed"
    },
    {
      "name": "[TC-RES-XLS-ID-API-001] idIsFirstColumnAndLegacyHeadersArePreserved",
      "status": "passed"
    }
  ],
  "cleanupReadbacks": [
    {
      "label": "Cleanup resource 17967",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17968",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17969",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16245",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16246",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16247",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17959",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17960",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17961",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17962",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17963",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17965",
      "value": "active=false"
    },
    {
      "label": "Cleanup resource 17966",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16242",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16243",
      "value": "active=false"
    },
    {
      "label": "Cleanup location 16244",
      "value": "active=false"
    },
    {
      "label": "Cleanup verified resource 17970",
      "value": "active=false; repeated GET 200"
    },
    {
      "label": "Cleanup verified resource 17971",
      "value": "active=false; repeated GET 200"
    }
  ],
  "evidence": [
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Owned service data",
      "file": "res-service-dev-20261214-r1/Owned service data-150c41dd-c880-4218-a992-01b9e9c0377d-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17967",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17967-a60011d8-caa3-4261-acbe-67534905fad5-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17968",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17968-91346058-77e6-4469-ab06-2c2d4c5e9a56-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup resource 17969",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17969-82d94f52-060f-4c59-a4af-cd530ec954c9-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16245",
      "file": "res-service-dev-20261214-r1/Cleanup location 16245-74403fc6-672c-4403-8b71-714425efd405-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16246",
      "file": "res-service-dev-20261214-r1/Cleanup location 16246-240851c8-c779-47c5-96f2-b79292f00fce-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest",
      "label": "Cleanup location 16247",
      "file": "res-service-dev-20261214-r1/Cleanup location 16247-4bea110c-5038-4fcb-8f33-23cf6cfabe5d-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 — фільтр СЗУ",
      "file": "res-service-dev-20261214-r1/TC-RES-SERVICE-UI-002 _ фільтр СЗУ-789bcf73-22f0-4ba4-a6eb-ee1b97b6e50d-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 — усі служби без витоку hidden",
      "file": "res-service-dev-20261214-r1/TC-RES-SERVICE-UI-002 _ усі служби без витоку hidden-5c4e77c8-3668-4389-8271-e0bd3aedbf86-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "label": "TC-RES-SERVICE-UI-002 - final state",
      "file": "res-service-dev-20261214-r1/TC-RES-SERVICE-UI-002 - final state-188647a8-e516-45c2-b664-890ec16b98b0-attachment.png"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Owned service data",
      "file": "res-service-dev-20261214-r1/Owned service data-87362a48-490e-4db3-80bf-a34599ae15d2-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17959",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17959-72631094-93dd-4a29-9ca7-939816af085a-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17960",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17960-fecd1d57-d5be-423b-bd79-ef9ef518edcb-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17961",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17961-39060b4c-7bdd-45a3-b5fa-7c3698ff5e73-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17962",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17962-3fc8fdaf-bd8a-43e4-b77e-96397c5828fc-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17963",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17963-a258b2aa-a35f-4a43-a3bc-3a284810b2d3-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17965",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17965-0d2404f0-d37f-4492-bf64-5ba631f9b139-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup resource 17966",
      "file": "res-service-dev-20261214-r1/Cleanup resource 17966-565b9b63-64ef-40eb-9d5f-0de2ca9e6f23-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16242",
      "file": "res-service-dev-20261214-r1/Cleanup location 16242-7c3706f0-0a2a-41c1-8e15-4ad0b69ac7f9-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16243",
      "file": "res-service-dev-20261214-r1/Cleanup location 16243-d239ab40-cac9-49f1-801b-ebadfda279e6-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest",
      "label": "Cleanup location 16244",
      "file": "res-service-dev-20261214-r1/Cleanup location 16244-5d413b56-585a-4d0d-a59f-0595b4a485d1-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest.idsMatchResourcesAndDoNotShiftMetadata",
      "label": "resources.xlsx",
      "file": "res-service-dev-20261214-r1/resources.xlsx-52358765-7fcd-4b7e-b0ca-9645c96001b4-attachment.xlsx"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.adminEditsAndClearsServiceWithReload",
      "label": "TC-RES-SERVICE-UI-001 — обрано СЗУ",
      "file": "res-service-dev-20261214-r1/TC-RES-SERVICE-UI-001 _ обрано СЗУ-7ec66af8-54b7-41f6-a262-83592ce026b5-attachment.png"
    },
    {
      "owner": "com.erp.tests.ui.ResourceResponsibleUnitUiTest.adminEditsAndClearsServiceWithReload",
      "label": "TC-RES-SERVICE-UI-001 - failure",
      "file": "res-service-dev-20261214-r1/TC-RES-SERVICE-UI-001 - failure-c211b9b2-09f7-47f9-a2ad-5200fadda16c-attachment.png"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.concurrentEditsPersistWholePayload",
      "label": "Concurrent intervals nanoTime",
      "file": "res-service-dev-20261214-r1/Concurrent intervals nanoTime-f32554e3-3330-46a1-8971-51d7d146b439-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceResponsibleUnitApiTest.excelContainsServiceWithoutShiftingLegacyColumns",
      "label": "service-resources.xlsx",
      "file": "res-service-dev-20261214-r1/service-resources.xlsx-f0fe7f92-f739-40ac-bd55-dd0af8e3407c-attachment.xlsx"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "label": "Cleanup verified resource 17970",
      "file": "res-service-dev-20261214-r1/Cleanup verified resource 17970-7e149092-a0b7-486d-bb43-94389f56c629-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest",
      "label": "Cleanup verified resource 17971",
      "file": "res-service-dev-20261214-r1/Cleanup verified resource 17971-dacdcf7b-0cba-4404-be98-1fadcd83275c-attachment.txt.md"
    },
    {
      "owner": "com.erp.tests.functional.resource.ResourceExcelExportApiTest.idIsFirstColumnAndLegacyHeadersArePreserved",
      "label": "resources.xlsx",
      "file": "res-service-dev-20261214-r1/resources.xlsx-c8711749-2833-4fb9-bc93-158bc7f7e60d-attachment.xlsx"
    }
  ]
}
```

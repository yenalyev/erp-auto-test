# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-head-ui-20261218-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "7",
    "passed": "7",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 7
  },
  "rows": [
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "blankDuplicateRenameAndCancel",
      "status": "PASS",
      "durationMs": 51010,
      "startedAt": "2026-12-18T11:06:33 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-002"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteEmptyCategoryWithoutConfirmation",
      "status": "PASS",
      "durationMs": 27172,
      "startedAt": "2026-12-18T11:07:48 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-005"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteUsedCategoryWithConfirmation",
      "status": "PASS",
      "durationMs": 34545,
      "startedAt": "2026-12-18T11:08:35 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-004"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCategoryValidatesBlankDuplicateAndCancel",
      "status": "PASS",
      "durationMs": 34627,
      "startedAt": "2026-12-18T11:09:30 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-013"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCreateSelectsAndAssignsCategory",
      "status": "PASS",
      "durationMs": 37111,
      "startedAt": "2026-12-18T11:10:34 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-008"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "keepDefaultAndExplicitClear",
      "status": "PASS",
      "durationMs": 46443,
      "startedAt": "2026-12-18T11:11:34 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-007"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "mixedBulkShowsWarningAndChangesOnlyTwo",
      "status": "PASS",
      "durationMs": 33572,
      "startedAt": "2026-12-18T11:12:42 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-006"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 17487,
      "startedAt": "2026-12-18T11:07:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15449,
      "startedAt": "2026-12-18T11:08:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14694,
      "startedAt": "2026-12-18T11:09:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 22460,
      "startedAt": "2026-12-18T11:10:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 18186,
      "startedAt": "2026-12-18T11:11:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 16617,
      "startedAt": "2026-12-18T11:12:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 21161,
      "startedAt": "2026-12-18T11:13:17 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-006 — mixed eligibility before save",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/891f3f2f-c1a0-4807-bb35-d0d441277764-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/6d719e5c-1910-428c-98c6-b718f69253df-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/85914b61-7fb6-4ad2-a864-a6104f549ebe-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/a32a85c8-40b6-402e-84fc-958b71455fae-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/fc9925df-baa1-4119-892d-73e1eec1c846-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/0dbd7535-01f1-42f2-93a1-5996f5376681-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/1710bfa4-5186-4e6e-9875-1ce66b445a7e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/bacb5a58-0045-4147-a2e6-d46b4cdc602f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 — keep while changing provider",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/b4578dd0-6f26-4465-8010-2d386cd7505f-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/9828f284-ee6c-4aee-868c-468a64707857-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/42cf8025-a6f2-40c6-a06e-3f7e4ca7a26a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/e599f13a-111f-42bf-9044-bc318d35c857-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/3a52ba0b-4896-4f88-9222-2c9cadccb86e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/928c1176-4bc3-4b4f-a51a-baaa8a67107d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/f43f0979-8095-4e03-9960-2d124ac6aa6f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/c64eeef1-9b4e-4065-9379-70dbc9d215a2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/9e4bb73f-9a64-4a36-9cd5-d780e1e0eaa9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/4b94a174-6525-4ced-b067-e2cf30e08c89-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/2ae23d65-8d37-49ee-baab-dfd7a0c4bf89-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 — used category confirmation",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/bed62651-01a3-4eef-927a-17524b938079-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/191ebbfe-de10-4587-96b1-518c2f0f124e-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/e97bc11d-1af6-48f7-ac2d-6bc736456598-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/d00aa80c-4813-442c-b497-3a5778169d5a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/7178df12-3c10-4cae-ae12-c97aee4797a8-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/0966b630-c0ed-4455-8cdb-30ef59a031e4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/504b5954-57fd-4c13-aa14-7232eed2ef3e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/03769353-a8c2-4396-a5ee-025c30a5872d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 — inline required name error",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/40947899-3d89-4e8b-952a-a1bd6c7cc50b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/342fffc8-ca6f-4c2b-b210-c03cca6b82fe-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/3a01d3ff-726e-4133-b181-8a6805c3df36-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/edb6fcdb-5a51-40a9-875e-493a41ee4f0b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/f0975377-fb18-404c-bc3a-bd5989b920c7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/cb01e395-2343-4f00-9a6d-3c86d0c9ab22-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 — required name error",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/280953b8-c21d-4ba9-82f5-e1ce478ba7bd-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/2632da03-c423-4714-8413-8ab45e374511-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/ac572d28-b2ed-463d-81f8-f7a543c6b7ff-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/a4a46344-9e6c-4143-97e5-6a2857960dec-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/4352ac3d-cbfc-4557-ae30-1b3e7cde7e6e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/65e09397-70ad-48e9-832b-73caa45e5d25-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/f8177f23-388a-4482-8ef9-ba3431ed202e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 — new inline category selected",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/443f1ab8-2bbd-4671-a59f-a9aae44bcef4-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/d3c55526-70be-4988-9230-84cbfee50ce5-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/648748cf-f417-496d-b49b-f3dbcea5f31d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/af26eaee-cc19-491a-85ef-d17a0ce4aed0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/5f0fca93-cc2c-494e-a4d2-4dedc29f08db-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/450bde99-da5e-4a17-813d-9c8ab371f82e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 — empty category deleted immediately",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/d44cdb3e-8fc9-4729-9bce-230ec76e7192-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/4ecc5a19-eb2a-497e-994e-f031664bdb30-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/32690318-ecac-4139-ae65-fddca727d735-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/4d56700f-ad81-4fbc-b937-ce3afa5e25a6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/3e2b683c-e9d9-4a32-ab7f-c93693b499ba-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/6a773dff-5f76-4d56-8868-5d4377dd5d06-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/52d25102-7f5c-4470-99d1-91170d2dfe01-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/8e9e8501-4b8b-4c38-a109-51288e616429-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/7d5abfff-3d7e-4c56-ba28-2718faf12b1a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/e0e4090b-9d33-4211-81a9-b5f976b1ae90-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/f49cba58-d079-4c1f-ab06-c5b586bf89cd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/59fba402-8903-4af7-be58-bd00843b1bd7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/dd4a1cde-f732-4bce-9f64-246b7d830b64-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/546dc475-4df7-4ae4-8400-2d35e1512f1f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/c551bf2d-5422-404f-a460-ba3e09d4ab17-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/7bfccd70-1805-478d-a442-3fb861e5172c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/46a7f9cc-da7c-4cb3-9f07-b0cb5552252f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/c4809000-b68f-406b-b48d-3ccfbac3dcec-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/b11ec129-308c-4e79-828f-65bcb4afd72e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/30bb4bfc-0500-4134-bd1f-17c909949b4c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/c6591dcb-0083-43c3-8da4-e26cfcfcb98a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/24ce80da-8dbb-40e1-ae7b-e1b3c4d3840c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/526ec19c-3d42-41f4-80d2-bc4aebcb8b01-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/bdf92f2b-afdc-4205-877d-034d7ed421a9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/70b0bcaa-ad6a-4079-b3f3-673ee2f387e9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/04e97091-1736-4398-bd38-89daf3ed0c75-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/fdf290aa-4432-4ee7-abc7-7040e1fd0a32-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/eae0303a-0217-458d-87c2-c18bab1abb39-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/d188a6e6-ca40-45d7-8719-892709afe50b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/49911d45-c2e1-42f6-9f2e-f22f80cb849e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/904a8632-0c58-470e-bf96-8896c821ce94-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/95a50f86-07b7-45a7-be78-255d225300bf-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/300d7309-8dee-406a-84e6-bdec4c1a7742-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/ce66abfc-d2a8-4b12-96d7-2433b8f7b75b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-head-ui-20261218-r1/01f12afc-4184-41bb-83e2-6f2c5e99831e-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

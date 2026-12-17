# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-supplement-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "6",
    "passed": "6",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 6
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory",
      "status": "PASS",
      "durationMs": 6977,
      "startedAt": "2026-12-17T17:01:32 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-009"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCategoryValidatesBlankDuplicateAndCancel",
      "status": "PASS",
      "durationMs": 9281,
      "startedAt": "2026-12-17T17:02:01 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-013"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceBDirectoryShowsOnlyOwnCategories",
      "status": "PASS",
      "durationMs": 13408,
      "startedAt": "2026-12-17T17:02:26 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-014"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "status": "PASS",
      "durationMs": 32817,
      "startedAt": "2026-12-17T16:59:05 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-010"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "status": "PASS",
      "durationMs": 7707,
      "startedAt": "2026-12-17T16:59:57 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-012"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "onlyMarkingServiceCanRemoveItsMark",
      "status": "PASS",
      "durationMs": 46622,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-011"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 17985,
      "startedAt": "2026-12-17T17:01:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11895,
      "startedAt": "2026-12-17T17:02:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14920,
      "startedAt": "2026-12-17T17:02:40 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 16914,
      "startedAt": "2026-12-17T16:59:38 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13698,
      "startedAt": "2026-12-17T17:00:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 18495,
      "startedAt": "2026-12-17T17:01:09 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "Unmark assignment race intervals",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/3d2a995e-c4ee-43e5-9a58-f4fdd505031d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Unmark assignment persisted state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/eb375637-9151-49f1-bd51-c0671cf1fed6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/33209854-4116-404c-a981-db56b974e0b2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/d6c68c59-3c8f-43dc-a79e-e685590088ad-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 — inline required name error",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/d2e6d88f-b5f1-4e79-8e7e-5b0d17600d65-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/f66b9d40-0d96-4281-a1d5-7f403ce420ce-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/9c50678c-6560-4084-bf91-34faa6cbd4b6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-014 — service B isolated category directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/263ba8b8-528b-45ba-b068-077748b2d961-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-014 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/7341b570-d407-420d-a29d-3eef7b4b97e5-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/cb9f87a6-c6db-4f03-b911-0c6494d09537-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/044c6a92-794d-4592-9429-1ce6ea72c697-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/7aa295de-d303-4fb1-8aef-a537625ae07a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/af615671-fbff-465b-881e-8853dd605b0f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/cf61b64d-2a3f-4015-919d-7beeeb0544e7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/63f9967a-04f7-474a-a202-3e53b4409b45-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/c89d2e6d-9716-4512-a7fc-d4aedf61b048-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/396d8bd1-63ea-42b2-baca-d1d2be7d207c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/43aa2c0e-f776-4ceb-88fd-53eb8bb719e6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/7e4f291f-e2cb-446d-ab39-91e491101b56-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/ad7995fe-15cd-441f-b71f-1e2bb2847121-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/345d1989-ff61-4e0b-b4cb-dc0cb5165825-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/0e7df676-94a0-47b1-ae6f-417a8c0b45e6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/6e21642c-972c-4954-bb3c-62a50822ca73-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/d0ae8720-d368-4836-ac46-4b75a5b81c6d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/39500595-937e-4963-b3a0-4efef6bbf620-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/17d425ae-ba4f-4602-bf79-ea36bb4af4bc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/204564db-a5cb-4487-8b21-dc268a749421-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/04f678fb-ece0-4b2c-a67b-d67087dc9fd4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-supplement-r1/275a1082-e39b-4ad4-a93c-7fce24e2ef05-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-service-head-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "2",
    "passed": "2",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 2
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "serviceLocationHeadCanMaintainOwnCategories",
      "status": "PASS",
      "durationMs": 27719,
      "startedAt": "2026-12-17T17:52:47 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-007"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "createSearchAndZeroCount",
      "status": "PASS",
      "durationMs": 20391,
      "startedAt": "2026-12-17T17:53:41 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-001"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 21409,
      "startedAt": "2026-12-17T17:53:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 18942,
      "startedAt": "2026-12-17T17:54:02 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-001 — created zero-count category",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/29ff3af3-432b-45ba-abfb-b60636750b93-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-001 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/2c33c8f6-6e15-4248-aa7e-775df1b2a8bd-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/92723927-20c0-4a1f-9e7c-83f366e1191f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/e1fb6211-db4a-4d8f-81c8-914dd0d31d53-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/82d210ee-e1bd-4898-a531-3bfd9d0e8ea5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/fdecfddd-002d-4ea5-849b-c25a448887d5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/ae8e20df-cd8b-43fb-8365-cfeb90e5dfd3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/70e1cca1-054b-422c-a5d6-fcb1a57987cb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/72d9eb54-5ae8-45dc-a51b-b9ac1c75961f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/34054ecf-bf5a-4916-808f-f969f8479dac-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/3b466020-8a6d-43bd-b112-de26476a3da8-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/737a9fda-d945-48ba-870d-f193fecbbbe1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/fc55c6fe-b78a-4b32-b651-f890d8b7342b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/d08b8739-134b-47a2-bf66-d5d716741cd2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/5410d5d6-43d2-4dbb-86e5-d9d6284fb5bd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/8662dfad-fbd0-448c-8bd7-b5b02ca83386-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/af64e741-7943-45c6-9821-85c424e9b58d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/8517e0fd-4590-4672-ae84-d4c17a627501-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/27d573bb-5e85-429a-b8bf-8c039f6d654f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/491548d9-5e8a-42fc-b73d-02c976b87b38-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/61162285-d691-4547-abdb-79ee3f6c4786-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-head-r1/evidence/cpma-6637-service-head-r1/c0ff9f67-fe60-47d5-a7e0-c5d8d8f1deb4-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

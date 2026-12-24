# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-api-read-contract-20261218-r1",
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
      "method": "foreignServiceHeadCanReadButCannotMutateCategory",
      "status": "PASS",
      "durationMs": 33763,
      "startedAt": "2026-12-18T11:16:20 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-006"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "locationHeadCanReadServiceCategoryDirectory",
      "status": "PASS",
      "durationMs": 23551,
      "startedAt": "2026-12-18T11:17:18 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-005"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 19727,
      "startedAt": "2026-12-18T11:16:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15834,
      "startedAt": "2026-12-18T11:17:41 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "Permitted category directory read",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/d123d5ff-1531-4301-ad7e-3ddeb03a8037-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/3b65a658-40f5-4ba3-b1a9-7c7484a65b55-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/27cfdc52-9e81-4380-9ab7-dfc9ef1eb8c2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Foreign service category access responses",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/58823117-6bde-45d8-afee-0cb53f08ed9d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/af66dccf-692f-4d7d-884e-14e7d43a7b73-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/8fc8faaa-3f59-4b28-bdb8-65845268d05b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/d631439d-0b24-4eb7-98b3-cea22b9779c5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/f921d573-625f-46eb-aae3-7f0de871c639-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/61c2bb99-8987-4ea0-a5bb-e08010f93ac6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/07843b3d-1b10-4cac-9f36-b15670fb6934-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Permitted category directory read",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/44fae332-aee6-4a4b-8403-0e3598c78062-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/c69dee67-31ad-41f3-9903-ccc285ffc147-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/d5ed7350-9cde-457c-80f4-7cfdf7e7f481-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/dfcf4fcb-9988-4e33-833a-f49a964418e2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/91a13f2a-5f1e-4a60-a1c0-242e1360ecf0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/bdeb9241-354b-40b4-b44a-51e28b1333c6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/23026253-0ef9-4141-8a14-10bf98c11435-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/4b8f4568-c7a2-415d-b12b-82b5ac90c339-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/9209327e-3d8b-4ac4-a95a-912b42330a9e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/909fc262-85ef-49c2-b2c6-877c7ca99c1e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/5677f706-016d-47ed-99a8-faa3863428c4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/c44c8a16-5c0c-4722-a05f-f2d85bb15ec0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/4f08b471-6d0c-4609-8997-eed82e8aa0db-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/CPMA-6637-api-read-contract-r1/evidence/cpma-6637-api-read-contract-20261218-r1/ca2efe4d-b1ab-46f0-b819-4c5da8cbcce3-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

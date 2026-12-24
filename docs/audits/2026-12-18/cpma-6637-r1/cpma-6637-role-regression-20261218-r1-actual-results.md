# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-role-regression-20261218-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "4",
    "passed": "4",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 4
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate",
      "status": "PASS",
      "durationMs": 63956,
      "startedAt": "2026-12-18T11:09:42 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-010"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "status": "PASS",
      "durationMs": 116997,
      "startedAt": "2026-12-18T11:05:30 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-010"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "status": "PASS",
      "durationMs": 7418,
      "startedAt": "2026-12-18T11:07:57 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-012"
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "onlyMarkingServiceCanRemoveItsMark",
      "status": "PASS",
      "durationMs": 54571,
      "startedAt": "2026-12-18T11:08:22 EET",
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
      "durationMs": 20886,
      "startedAt": "2026-12-18T11:10:46 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 26875,
      "startedAt": "2026-12-18T11:07:27 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14112,
      "startedAt": "2026-12-18T11:08:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 20814,
      "startedAt": "2026-12-18T11:09:16 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/76a72e6b-820b-470e-8480-63c4a56ea45f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/2021b83f-0939-480f-8141-46c24c72dcfd-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/2044dfca-c2f4-4523-aeb5-3e27998c13e9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Foreign service cannot categorize marked A equipment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/a7c36b60-1f7b-4689-b3d2-9dd2ec6ea2eb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/d75c0c63-f765-44d0-83c4-ab5778d4652f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/49cb5217-fa37-447b-ba0e-0cb693bc7eb7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/305fbc0e-6bae-481b-bf48-0728304de401-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/3afb5205-dc41-4fa9-8bab-f345044d52eb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/e1f1ec6a-b89d-44f1-b7ed-8a45aa4b84bb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/0cf05bd4-7a6a-4d94-bc8b-48b9270ba46b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/b36de23a-35ac-44aa-8fc5-c5a89f899bcb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/32305b19-67ab-4666-9fc0-4ce1f4711ede-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/e62776f9-cc45-4ce6-8a1d-42307de9c42b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/726bddd2-978f-4336-9a67-5bafb7265900-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/1ba07b98-b6a6-4e83-a87a-a53202955f46-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/c62d7bec-5d1f-4c85-9dd5-261377f6d805-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/e160578a-050e-42be-abb9-20d5efd515f6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/64fd8a17-486a-45c9-9b26-b32848e97018-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/fbb17936-22f4-4d24-8aa1-3de8d2604263-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/87587597-7c61-40df-97c5-abe06c8c8fc5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/7753820d-2dd4-4d05-b999-6f6232681a80-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/2715a34d-cf0f-4b1b-8213-c17507fed023-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/ca921bee-efb0-45e9-bdee-8cff85a68532-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/aa8dce70-e646-4aff-b5e1-a1d52774abdd-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/614416db-e83b-491a-8583-75a71f366107-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/49426acb-9ad5-4a10-b8ad-f1189f7b5ee7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/8f0877f0-fa9c-4e2c-8a76-7ace81fb88ef-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/d8f973a6-ca32-4c3a-83d4-7097d27fdfd5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/4f80943d-69b4-4208-a4cc-8803cbf1cbb2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/473c9224-8e89-49a0-9434-521cc596082b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/02f1c812-b30c-48f3-9ece-1b6c38017630-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/7de3f3be-ed2c-4596-8fda-60ce5b6e93a9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/0ff5fd2b-5b85-4f3f-b07b-958eb27a2340-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/7aa1046f-a675-4948-851a-04fee5e47aac-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/86c5a04f-53a7-4bd2-b927-88687cba5587-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/bb28cf77-2f02-4277-8f98-fc457fd60281-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/48da6b84-cab5-4dfc-bc26-6343a2976d1a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/8a648d14-f4c4-44c4-9971-d7b94edb30e2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/bf305922-1ddc-4cfd-bda5-b8801bcfa181-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/3c6acb97-2f93-443a-9866-b2e42841367b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-role-regression-20261218-r1/e84e20f5-78fd-47fa-bd43-8863e8afc6fe-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-bulk-r2",
  "xmlSummary": {
    "ignored": "0",
    "total": "3",
    "passed": "3",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 3
  },
  "rows": [
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCreateSelectsAndAssignsCategory",
      "status": "PASS",
      "durationMs": 14168,
      "startedAt": "2026-12-17T16:59:43 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-008"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "keepDefaultAndExplicitClear",
      "status": "PASS",
      "durationMs": 17282,
      "startedAt": "2026-12-17T17:00:18 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-007"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "mixedBulkShowsWarningAndChangesOnlyTwo",
      "status": "PASS",
      "durationMs": 12878,
      "startedAt": "2026-12-17T17:01:02 EET",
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
      "durationMs": 15939,
      "startedAt": "2026-12-17T16:59:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 22308,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15851,
      "startedAt": "2026-12-17T17:01:16 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-007 — keep while changing provider",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/c5246d6a-b602-4322-8fbe-038acce780bd-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/188701e9-8cbe-4c8d-a906-74d1bcd2da44-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/57aabf85-40dd-4985-83d0-04202d76428f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/358f572e-2801-481b-be2d-0859608418c2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/06374a34-de1c-4ff6-a8fc-2085e143b6df-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/a1c3d357-e9ba-48f1-9650-5d5f7baaecfc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/3228ebc5-9486-4ca6-901f-326d967e8644-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/038e4905-1a5b-4cf5-860c-9bff9a8854b0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 — new inline category selected",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/e8166e58-f0b5-4dad-bdd2-87c2a4a771fa-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/03ba5051-eb9f-45c3-a5cb-5ba0ce25976b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/002a703b-5c3e-4618-b1e3-5b61011c87c9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 — mixed eligibility before save",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/b5abcddf-baa0-44ca-a300-d5f8885f0392-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/7afe2e3d-eb0b-4ab4-a29f-3309e6f6da93-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/5f7f34e0-81d7-4c0d-9b12-3b1b6c693e12-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/36d2c088-633d-41cd-a07f-b8e23c1625a6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/950956a4-fc0c-45ab-98e0-f019d03186bc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/a9ce7d45-f562-4765-9cc5-9d6ee2bef5ad-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/dd6612e1-0807-4242-9552-38d786c108d2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/64a747ce-7e10-4d9b-9e81-417614baf363-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/61d156f9-ca95-435f-821f-f42c6e5e6578-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/d83f1c47-bfe9-4cc5-a249-a38f0e5ea4b9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/aaf96856-2649-4738-878a-6ff63599d600-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/88fb2da9-5d7f-435d-b13a-7ced75406e57-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/a454a3f9-0c87-4643-bdca-bc3f528d175b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/abae5366-abc5-436c-85be-687a5b5619e0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/7efc8765-5aaf-4406-b557-b92a10c68cc4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/10222bb1-5b52-4a0d-a89f-1f7a35753485-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-bulk-r2/ce831a59-3b30-4c7a-81be-9c575c1d36f9-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

# Actual TestNG/Allure results

```json
{
  "runId": "resource-pagination-dev-20261215-r2",
  "environment": "dev",
  "results": [
    {
      "testCaseId": "TC-RES-XLS-ID-API-001",
      "status": "PASS",
      "durationMs": 16589,
      "executedAt": "2026-12-15T17:32:51",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-XLS-ID-API-002",
      "status": "PASS",
      "durationMs": 88556,
      "executedAt": "2026-12-15T17:33:07",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-XLS-ID-UI-001",
      "status": "SKIPPED",
      "durationMs": 90270,
      "executedAt": "2026-12-15T17:34:38",
      "errorMessage": "Full ID comparison blocked: control catalogue changed or was unavailable; UI download, uniqueness and exact active/archived metadata assertions already passed"
    },
    {
      "testCaseId": "TC-RES-XLS-ID-API-003",
      "status": "PASS",
      "durationMs": 1109,
      "executedAt": "2026-12-15T17:32:49",
      "errorMessage": null
    }
  ],
  "workbooks": [
    {
      "testId": "TC-RES-XLS-ID-API-001",
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-API-001-6a1a2414-a702-45c0-9a5e-54d64f27ddec-attachment.xlsx",
      "rows": 17666,
      "uniqueIds": 17666,
      "sortedById": true,
      "duplicate6346": [
        5760
      ],
      "duplicates": {}
    },
    {
      "testId": "TC-RES-XLS-ID-API-002",
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-API-002-b05a3726-764a-4a7b-966f-263a6cb0dbab-attachment.xlsx",
      "rows": 17666,
      "uniqueIds": 17666,
      "sortedById": true,
      "duplicate6346": [
        5760
      ],
      "duplicates": {},
      "controlComparisons": [
        {
          "exactSetEquality": true,
          "missingIds": [],
          "unexpectedIds": []
        },
        {
          "exactSetEquality": true,
          "missingIds": [],
          "unexpectedIds": []
        }
      ]
    },
    {
      "testId": "TC-RES-XLS-ID-UI-001",
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-UI-001-9a1ce05e-5665-45cf-90fe-7f0caa1ed3d5-attachment.xlsx",
      "rows": 17668,
      "uniqueIds": 17668,
      "sortedById": true,
      "duplicate6346": [
        5760
      ],
      "duplicates": {},
      "controlComparisons": [
        {
          "exactSetEquality": true,
          "missingIds": [],
          "unexpectedIds": []
        },
        {
          "exactSetEquality": false,
          "missingIds": [
            18268,
            18269,
            18270
          ],
          "unexpectedIds": []
        }
      ]
    }
  ],
  "controlCatalogues": [
    {
      "testId": "TC-RES-XLS-ID-API-002",
      "count": 17666,
      "unique": 17666,
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-API-002-control-1.md"
    },
    {
      "testId": "TC-RES-XLS-ID-API-002",
      "count": 17666,
      "unique": 17666,
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-API-002-control-2.md"
    },
    {
      "testId": "TC-RES-XLS-ID-UI-001",
      "count": 17668,
      "unique": 17668,
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-UI-001-control-1.md"
    },
    {
      "testId": "TC-RES-XLS-ID-UI-001",
      "count": 17671,
      "unique": 17671,
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\attempt2\\evidence\\TC-RES-XLS-ID-UI-001-control-2.md"
    }
  ],
  "cleanup": [
    {
      "status": "passed",
      "verifiedResourceIds": [
        18264,
        18265
      ]
    },
    {
      "status": "passed",
      "verifiedResourceIds": [
        18266,
        18267
      ]
    }
  ],
  "configurationFailures": [],
  "counts": {
    "PASS": 3,
    "SKIPPED": 1
  }
}
```

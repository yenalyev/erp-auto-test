# Actual TestNG/Allure results

```json
{
  "runId": "resource-pagination-dev-20261215-r1",
  "environment": "dev",
  "results": [
    {
      "testCaseId": "TC-RES-XLS-ID-UI-001",
      "status": "FAIL",
      "durationMs": 36750,
      "executedAt": "2026-12-15T17:27:41",
      "errorMessage": "[Control catalogue count remains stable] \r\nexpected: 17662L\r\n but was: 17664L"
    },
    {
      "testCaseId": "TC-RES-XLS-ID-API-001",
      "status": "PASS",
      "durationMs": 17074,
      "executedAt": "2026-12-15T17:27:11",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-XLS-ID-API-003",
      "status": "PASS",
      "durationMs": 1597,
      "executedAt": "2026-12-15T17:27:10",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-RES-XLS-ID-API-002",
      "status": "FAIL",
      "durationMs": 10544,
      "executedAt": "2026-12-15T17:27:28",
      "errorMessage": "[Control catalogue count remains stable] \r\nexpected: 17659L\r\n but was: 17660L"
    }
  ],
  "workbooks": [
    {
      "testId": "TC-RES-XLS-ID-API-001",
      "file": "docs\\audits\\2026-12-15\\resource-pagination-20261215-r1\\evidence\\TC-RES-XLS-ID-API-001-cc7c226c-8d14-4a97-ad9b-fe685159ac0d-attachment.xlsx",
      "rows": 17659,
      "uniqueIds": 17659,
      "sortedById": true,
      "duplicate6346": [
        5760
      ],
      "duplicates": {}
    }
  ],
  "controlCatalogues": [],
  "cleanup": [
    {
      "status": "passed",
      "verifiedResourceIds": [
        18260,
        18261
      ]
    },
    {
      "status": "passed",
      "verifiedResourceIds": [
        18257,
        18258
      ]
    }
  ],
  "configurationFailures": [],
  "counts": {
    "FAIL": 2,
    "PASS": 2
  }
}
```

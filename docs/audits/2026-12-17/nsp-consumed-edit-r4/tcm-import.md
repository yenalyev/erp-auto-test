# Actual results for TCM import

```json
{
  "remoteRunId": "nsp-consumed-edit-dev-20261217-r4",
  "runName": "nsp-consumed-edit-dev-20261217-r4",
  "environment": "dev",
  "suite": "non-series-stock-options",
  "buildName": "CPMA-6671 dev retest",
  "results": [
    {
      "testCaseId": "TC-NSP-STOCK-API-001",
      "status": "PASS",
      "durationMs": 2458,
      "executedAt": "2026-12-17T12:05:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-005",
      "status": "FAIL",
      "durationMs": 24744,
      "executedAt": "2026-12-17T12:06:34",
      "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --Locator expected to have count: 2\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)\n-- failure 2 --Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)"
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-006",
      "status": "FAIL",
      "durationMs": 10347,
      "executedAt": "2026-12-17T12:06:59",
      "errorMessage": "Locator expected to have count: 0\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\""
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-004",
      "status": "PASS",
      "durationMs": 6613,
      "executedAt": "2026-12-17T12:07:10",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-007",
      "status": "PASS",
      "durationMs": 6979,
      "executedAt": "2026-12-17T12:07:17",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-001",
      "status": "PASS",
      "durationMs": 5453,
      "executedAt": "2026-12-17T12:07:24",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-002",
      "status": "PASS",
      "durationMs": 14316,
      "executedAt": "2026-12-17T12:07:30",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-003",
      "status": "PASS",
      "durationMs": 17915,
      "executedAt": "2026-12-17T12:07:44",
      "errorMessage": null
    }
  ]
}
```

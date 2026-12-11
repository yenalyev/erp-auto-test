# Actual execution r1

```json
{
  "counts": {
    "FAIL": 2,
    "PASS": 1
  },
  "configurationFailures": [],
  "cleanup": "PASS",
  "cleanupEvidence": [
    {
      "name": "Supplier flow cleanup",
      "content": "invoices=[64, 65]; service=15901; errors=0"
    },
    {
      "name": "Cleanup resource 17827",
      "content": "active=false"
    },
    {
      "name": "Cleanup resource 17828",
      "content": "active=false"
    },
    {
      "name": "Cleanup storage 15898",
      "content": "active=false"
    },
    {
      "name": "Cleanup storage 15899",
      "content": "active=false"
    },
    {
      "name": "Cleanup storage 15900",
      "content": "active=false"
    }
  ],
  "results": [
    {
      "testCaseId": "TC-CPMA-1272-UI-001",
      "status": "FAIL",
      "durationMs": 8620,
      "executedAt": "2026-12-11T12:59:09",
      "errorMessage": "Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported."
    },
    {
      "testCaseId": "TC-CPMA-1272-UI-002",
      "status": "FAIL",
      "durationMs": 6518,
      "executedAt": "2026-12-11T12:59:19",
      "errorMessage": "Unexpected RegEx flag, only CASE_INSENSITIVE, DOTALL and MULTILINE are supported."
    },
    {
      "testCaseId": "TC-CPMA-1272-UI-003",
      "status": "PASS",
      "durationMs": 26348,
      "executedAt": "2026-12-11T12:58:41",
      "errorMessage": null
    }
  ]
}
```

# Підтверджений імпорт TCM

```json
{
  "environment": "dev",
  "testCases": 14,
  "counts": {
    "PASS": 9,
    "FAIL": 5,
    "SKIP": 0
  },
  "tcm": [
    {
      "environment": "production",
      "verified": true,
      "runs": [
        {
          "scope": "REQ-FLY-POINT-HISTORY",
          "runId": 550,
          "url": "http://tcm.local/test-runs/550",
          "counts": {
            "PASS": 7,
            "FAIL": 5,
            "SKIP": 0
          }
        },
        {
          "scope": "REQ-CREW-STOCK",
          "runId": 551,
          "url": "http://tcm.local/test-runs/551",
          "counts": {
            "PASS": 2,
            "FAIL": 0,
            "SKIP": 0
          }
        }
      ],
      "all14CaseStatusesVerified": true,
      "counts": {
        "PASS": 9,
        "FAIL": 5
      }
    },
    {
      "environment": "stage",
      "verified": true,
      "runs": [
        {
          "scope": "REQ-FLY-POINT-HISTORY",
          "runId": 248,
          "url": "http://localhost:18100/test-runs/248",
          "counts": {
            "PASS": 9,
            "FAIL": 5,
            "SKIP": 0
          }
        }
      ],
      "all14CaseStatusesVerified": true,
      "counts": {
        "PASS": 9,
        "FAIL": 5
      }
    }
  ],
  "userApproval": "Explicit approval to import results and update all 14 case statuses.",
  "requirementsAndExpectedResultsUnchanged": true
}
```

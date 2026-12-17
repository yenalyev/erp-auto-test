# Production TCM: final read-back

REQ, AC, code links and latest case statuses verified after import. ERP environment: dev.

```json
{
  "endpoint": "http://tcm.lab",
  "projectId": 1,
  "featureDbId": 118,
  "featureId": "REQ-MFG-002-03",
  "criteria": [
    "AC-02",
    "AC-03",
    "AC-04"
  ],
  "cases": [
    {
      "id": 2221,
      "testId": "TC-PROD-ALT-DAY-API-001",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2222,
      "testId": "TC-PROD-ALT-DAY-API-002",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2223,
      "testId": "TC-PROD-ALT-DAY-API-003",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2224,
      "testId": "TC-PROD-ALT-DAY-UI-001",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2225,
      "testId": "TC-PROD-ALT-DAY-UI-002",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2226,
      "testId": "TC-PROD-ALT-DAY-UI-003",
      "acId": "AC-03",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2228,
      "testId": "TC-PROD-ALT-DAY-API-004",
      "acId": "AC-04",
      "automation": true,
      "status": "PASS"
    },
    {
      "id": 2229,
      "testId": "TC-PROD-ALT-DAY-API-005",
      "acId": "AC-04",
      "automation": true,
      "status": "PASS"
    }
  ],
  "verifiedRuns": [
    {
      "id": 215,
      "environment": "dev",
      "status": "COMPLETED",
      "PASS": 2
    },
    {
      "id": 216,
      "environment": "dev",
      "status": "COMPLETED",
      "PASS": 2
    }
  ]
}
```

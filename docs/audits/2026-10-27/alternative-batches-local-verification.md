# Local TCM: final read-back

```json
{
  "endpoint": "http://localhost:18100",
  "featureDbId": 118,
  "cases": [
    {
      "id": 2130,
      "testId": "TC-PROD-ALT-DAY-API-001",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2131,
      "testId": "TC-PROD-ALT-DAY-API-002",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2132,
      "testId": "TC-PROD-ALT-DAY-API-003",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2133,
      "testId": "TC-PROD-ALT-DAY-UI-001",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2134,
      "testId": "TC-PROD-ALT-DAY-UI-002",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2135,
      "testId": "TC-PROD-ALT-DAY-UI-003",
      "acId": "AC-03",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2137,
      "testId": "TC-PROD-ALT-DAY-API-004",
      "acId": "AC-04",
      "automation": true,
      "executionStatus": "PASS"
    },
    {
      "id": 2138,
      "testId": "TC-PROD-ALT-DAY-API-005",
      "acId": "AC-04",
      "automation": true,
      "executionStatus": "PASS"
    }
  ],
  "runs": [
    {
      "id": 273,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-API-001",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-API-002",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-API-003",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-001",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-002",
          "status": "FAIL"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-003",
          "status": "FAIL"
        }
      ]
    },
    {
      "id": 276,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-002",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-003",
          "status": "PASS"
        }
      ]
    },
    {
      "id": 277,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-API-004",
          "status": "PASS"
        },
        {
          "testId": "TC-PROD-ALT-DAY-API-005",
          "status": "PASS"
        }
      ]
    }
  ]
}
```

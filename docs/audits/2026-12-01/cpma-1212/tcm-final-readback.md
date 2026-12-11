# Повторна звірка TCM

~~~json
{
  "production": {
    "endpoint": "http://tcm.local",
    "featureId": 206,
    "runs": [
      {
        "runId": 437,
        "results": {
          "TC-MFG-ADJ-API-001": "PASS",
          "TC-MFG-ADJ-API-002": "PASS",
          "TC-MFG-ADJ-API-003": "PASS",
          "TC-MFG-ADJ-API-004": "FAIL",
          "TC-MFG-ADJ-UI-001": "FAIL"
        }
      },
      {
        "runId": 438,
        "results": {
          "TC-MFG-ADJ-API-001": "PASS",
          "TC-MFG-ADJ-API-002": "PASS",
          "TC-MFG-ADJ-API-004": "PASS"
        }
      },
      {
        "runId": 439,
        "results": {
          "TC-MFG-ADJ-UI-001": "FAIL"
        }
      },
      {
        "runId": 440,
        "results": {
          "TC-MFG-ADJ-UI-001": "PASS"
        }
      }
    ],
    "latest": {
      "TC-MFG-ADJ-API-001": "PASS",
      "TC-MFG-ADJ-API-002": "PASS",
      "TC-MFG-ADJ-API-003": "PASS",
      "TC-MFG-ADJ-API-004": "PASS",
      "TC-MFG-ADJ-UI-001": "PASS"
    }
  },
  "stage": {
    "endpoint": "http://localhost:18100",
    "featureId": 120,
    "runs": [
      {
        "runId": 134,
        "results": {
          "TC-MFG-ADJ-API-001": "PASS",
          "TC-MFG-ADJ-API-002": "PASS",
          "TC-MFG-ADJ-API-003": "PASS",
          "TC-MFG-ADJ-API-004": "FAIL",
          "TC-MFG-ADJ-UI-001": "FAIL"
        }
      },
      {
        "runId": 135,
        "results": {
          "TC-MFG-ADJ-API-001": "PASS",
          "TC-MFG-ADJ-API-002": "PASS",
          "TC-MFG-ADJ-API-004": "PASS"
        }
      },
      {
        "runId": 136,
        "results": {
          "TC-MFG-ADJ-UI-001": "FAIL"
        }
      },
      {
        "runId": 137,
        "results": {
          "TC-MFG-ADJ-UI-001": "PASS"
        }
      }
    ],
    "latest": {
      "TC-MFG-ADJ-API-001": "PASS",
      "TC-MFG-ADJ-API-002": "PASS",
      "TC-MFG-ADJ-API-003": "PASS",
      "TC-MFG-ADJ-API-004": "PASS",
      "TC-MFG-ADJ-UI-001": "PASS"
    }
  }
}
~~~

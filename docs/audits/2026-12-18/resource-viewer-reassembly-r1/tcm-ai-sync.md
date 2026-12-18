# TCM sync readback

```json
{
  "baseUrl": "http://localhost:18100",
  "feature": {
    "created": false,
    "updated": true
  },
  "acceptanceCriteria": {
    "created": [
      "AC-10"
    ],
    "updated": [
      "AC-01",
      "AC-02",
      "AC-03",
      "AC-04",
      "AC-05",
      "AC-06",
      "AC-07",
      "AC-08",
      "AC-09"
    ]
  },
  "testCases": {
    "created": [
      "TC-RVW-DIS-API-012",
      "TC-RVW-DIS-API-013",
      "TC-RVW-DIS-API-014",
      "TC-RVW-DIS-UI-005",
      "TC-RVW-DIS-UI-006"
    ],
    "updated": [
      "TC-RVW-DIS-API-001",
      "TC-RVW-DIS-API-002",
      "TC-RVW-DIS-API-003",
      "TC-RVW-DIS-API-004",
      "TC-RVW-DIS-UI-001",
      "TC-RVW-DIS-API-005",
      "TC-RVW-DIS-API-006",
      "TC-RVW-DIS-API-007",
      "TC-RVW-DIS-UI-002",
      "TC-RVW-DIS-API-008",
      "TC-RVW-DIS-API-009",
      "TC-RVW-DIS-API-010",
      "TC-RVW-DIS-API-011",
      "TC-RVW-DIS-UI-003",
      "TC-RVW-DIS-UI-004"
    ]
  },
  "verification": {
    "featureId": "REQ-RVW-DIS",
    "parentFeatureId": "REQ-RVW",
    "status": "ACTIVE",
    "documentationLength": 6271,
    "documentationSha256": "80501fd03ed1a18717ea33606894ff50a3dc62ee1030820fbcbafc7bc608f70e",
    "sourceDocumentationSha256": "80501fd03ed1a18717ea33606894ff50a3dc62ee1030820fbcbafc7bc608f70e",
    "requiredAcPresent": true,
    "managedAcCount": 10,
    "managedCaseCount": 20,
    "automatedCaseCount": 20,
    "manualCaseCount": 0,
    "allCasesPresent": true,
    "documentationMatchesSource": true,
    "testCases": {
      "TC-RVW-DIS-API-001": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-01",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-001"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-002": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-02",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-002"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-003": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-03",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-003"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-004": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-04",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-004"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-001": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-03",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-001"
        ],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-005": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-05",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-005"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-006": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-05",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-006"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-007": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-06",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-007"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-002": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-05",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-002"
        ],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-008": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-07",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-008"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-009": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-08",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-009"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-010": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-09",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-010"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-011": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-09",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-011"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-003": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-09",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-003"
        ],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-004": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-07",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-004"
        ],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-012": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-10",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-012"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-013": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-10",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-013"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-API-014": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-09",
        "status": "ACTIVE",
        "apiAutomationIds": [
          "TC-RVW-DIS-API-014"
        ],
        "uiAutomationIds": [],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-005": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-10",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-005"
        ],
        "stepCount": 1
      },
      "TC-RVW-DIS-UI-006": {
        "featureId": "REQ-RVW-DIS",
        "acId": "AC-09",
        "status": "ACTIVE",
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-RVW-DIS-UI-006"
        ],
        "stepCount": 1
      }
    }
  }
}
```

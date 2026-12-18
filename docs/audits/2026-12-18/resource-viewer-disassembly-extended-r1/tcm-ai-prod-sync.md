# TCM sync readback

```json
{
  "baseUrl": "http://tcm.local",
  "feature": {
    "created": false,
    "updated": true
  },
  "acceptanceCriteria": {
    "created": [
      "AC-07",
      "AC-08",
      "AC-09"
    ],
    "updated": [
      "AC-01",
      "AC-02",
      "AC-03",
      "AC-04",
      "AC-05",
      "AC-06"
    ]
  },
  "testCases": {
    "created": [
      "TC-RVW-DIS-API-008",
      "TC-RVW-DIS-API-009",
      "TC-RVW-DIS-API-010",
      "TC-RVW-DIS-API-011",
      "TC-RVW-DIS-UI-003",
      "TC-RVW-DIS-UI-004"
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
      "TC-RVW-DIS-UI-002"
    ]
  },
  "verification": {
    "featureId": "REQ-RVW-DIS",
    "parentFeatureId": "REQ-RVW",
    "status": "ACTIVE",
    "documentationLength": 5397,
    "documentationSha256": "196612ae8e7b47ef7862579376646d27c1ef0535bf41c3744f6a037f0f16b801",
    "sourceDocumentationSha256": "9dce9959c27d1be341268c4d9807cfe2ef20ddc2698ee3b01153498cbee84696",
    "requiredAcPresent": true,
    "managedAcCount": 9,
    "managedCaseCount": 15,
    "automatedCaseCount": 15,
    "manualCaseCount": 0,
    "allCasesPresent": true,
    "documentationMatchesSource": false,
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
      }
    }
  }
}
```

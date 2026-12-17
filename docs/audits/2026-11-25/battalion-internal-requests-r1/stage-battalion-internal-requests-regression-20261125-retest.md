# stage-battalion-internal-requests-regression-20261125-retest

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-regression-20261125-retest",
    "runName": "battalion-internal-requests-regression-20261125-retest",
    "environment": "dev",
    "suite": "battalion-relocation-access",
    "featureId": 31,
    "results": [
      {
        "testCaseId": "TC-BAT-REL-002",
        "status": "PASS",
        "durationMs": 43367,
        "executedAt": "2026-11-25T09:51:44",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BAT-REL-003",
        "status": "PASS",
        "durationMs": 36912,
        "executedAt": "2026-11-25T09:50:39",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BAT-REL-004",
        "status": "PASS",
        "durationMs": 62684,
        "executedAt": "2026-11-25T09:49:04",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 467,
      "name": "AUTO battalion-internal-requests-regression-20261125-retest",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 16,
      "testPlanName": "AUTO TP REQ-WMS-006",
      "startedAt": "2026-11-25T07:56:44.741478",
      "completedAt": "2026-11-25T07:56:44.974358",
      "createdAt": "2026-11-25T07:56:44.741938",
      "items": [
        {
          "id": 22493,
          "testId": "TC-BAT-REL-002",
          "title": "Комірник SUBTREE LOCATION відкриває журнал батальйону з екіпажем і точкою",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-002",
          "executedAt": "2026-11-25T09:51:44"
        },
        {
          "id": 22494,
          "testId": "TC-BAT-REL-003",
          "title": "Комірник SUBTREE усіх типів відкриває журнал батальйону",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-003",
          "executedAt": "2026-11-25T09:50:39"
        },
        {
          "id": 22495,
          "testId": "TC-BAT-REL-004",
          "title": "LOCATION на батальйоні та окремий LOCATION на складі дозволяють обидва переміщення",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-004",
          "executedAt": "2026-11-25T09:49:04"
        }
      ]
    },
    "importResponse": {
      "runId": 467,
      "matched": 3,
      "created": 3,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BAT-REL-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BAT-REL-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BAT-REL-004",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```

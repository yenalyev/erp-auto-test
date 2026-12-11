# stage-battalion-internal-requests-regression-20261125-r1

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-regression-20261125-r1",
    "runName": "battalion-internal-requests-regression-20261125-r1",
    "environment": "dev",
    "suite": "battalion-relocation-access",
    "featureId": 31,
    "results": [
      {
        "testCaseId": "TC-BAT-REL-001",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-25T09:33:49",
        "errorMessage": "\n              Connection refused: getsockopt\n            "
      },
      {
        "testCaseId": "TC-BAT-REL-002",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-25T09:34:01",
        "errorMessage": "\n              Connection refused: getsockopt\n            "
      },
      {
        "testCaseId": "TC-BAT-REL-003",
        "status": "SKIPPED",
        "durationMs": 0,
        "executedAt": "2026-11-25T09:33:43",
        "errorMessage": "\n              Connection refused: getsockopt\n            "
      },
      {
        "testCaseId": "TC-BAT-REL-004",
        "status": "FAIL",
        "durationMs": 44474113,
        "executedAt": "2026-11-24T21:12:23",
        "errorMessage": "\n              Connection refused: getsockopt\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 463,
      "name": "AUTO battalion-internal-requests-regression-20261125-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 16,
      "testPlanName": "AUTO TP REQ-WMS-006",
      "startedAt": "2026-11-25T07:47:31.740564",
      "completedAt": "2026-11-25T07:47:32.268357",
      "createdAt": "2026-11-25T07:47:31.740826",
      "items": [
        {
          "id": 22482,
          "testId": "TC-BAT-REL-001",
          "title": "Комірник LOCATION лише на батальйоні не бачить переміщення дочірнього складу",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-001",
          "executedAt": "2026-11-25T09:33:49"
        },
        {
          "id": 22483,
          "testId": "TC-BAT-REL-002",
          "title": "Комірник SUBTREE LOCATION відкриває журнал батальйону з екіпажем і точкою",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-002",
          "executedAt": "2026-11-25T09:34:01"
        },
        {
          "id": 22484,
          "testId": "TC-BAT-REL-003",
          "title": "Комірник SUBTREE усіх типів відкриває журнал батальйону",
          "status": "SKIPPED",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-003",
          "executedAt": "2026-11-25T09:33:43"
        },
        {
          "id": 22485,
          "testId": "TC-BAT-REL-004",
          "title": "LOCATION на батальйоні та окремий LOCATION на складі дозволяють обидва переміщення",
          "status": "FAIL",
          "actualResult": "\n              Connection refused: getsockopt\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BAT-REL-004",
          "executedAt": "2026-11-24T21:12:23"
        }
      ]
    },
    "importResponse": {
      "runId": 463,
      "matched": 4,
      "created": 4,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BAT-REL-001",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BAT-REL-002",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BAT-REL-003",
        "executionStatus": "SKIPPED"
      },
      {
        "testId": "TC-BAT-REL-004",
        "executionStatus": "FAIL"
      }
    ]
  },
  "configurationFailures": [
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              Connection refused: getsockopt\n            "
    },
    {
      "method": "cleanupScenario",
      "status": "FAIL",
      "error": "\n              Connection refused: getsockopt\n            "
    }
  ]
}
```

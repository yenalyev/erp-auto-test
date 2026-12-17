# resource-request-row-dev-20261125-r2-actual-results

```json
{
  "payload": {
    "remoteRunId": "resource-request-row-dev-20261125-r2",
    "environment": "dev",
    "suite": "entity-change-requests",
    "runName": "Клікабельний рядок запиту на ресурси — resource-request-row-dev-20261125-r2",
    "results": [
      {
        "testCaseId": "TC-ECR-RES-UI-003",
        "status": "PASS",
        "durationMs": 84873,
        "executedAt": "2026-11-25T17:44:45",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ECR-RES-UI-002",
        "status": "PASS",
        "durationMs": 47034,
        "executedAt": "2026-11-25T17:47:35",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ECR-RES-UI-004",
        "status": "PASS",
        "durationMs": 11251,
        "executedAt": "2026-11-25T17:49:17",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ECR-RES-UI-001",
        "status": "PASS",
        "durationMs": 32396,
        "executedAt": "2026-11-25T17:43:37",
        "errorMessage": null
      }
    ]
  },
  "instances": [
    {
      "testCaseId": "TC-ECR-RES-UI-003",
      "status": "PASS",
      "durationMs": 26573,
      "executedAt": "2026-11-25T17:44:45",
      "errorMessage": null,
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "params": [
        "\n                CANCELLED\n              "
      ]
    },
    {
      "testCaseId": "TC-ECR-RES-UI-003",
      "status": "PASS",
      "durationMs": 28306,
      "executedAt": "2026-11-25T17:45:40",
      "errorMessage": null,
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "params": [
        "\n                REJECTED\n              "
      ]
    },
    {
      "testCaseId": "TC-ECR-RES-UI-003",
      "status": "PASS",
      "durationMs": 29994,
      "executedAt": "2026-11-25T17:46:37",
      "errorMessage": null,
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "params": [
        "\n                APPLIED\n              "
      ]
    },
    {
      "testCaseId": "TC-ECR-RES-UI-002",
      "status": "PASS",
      "durationMs": 22632,
      "executedAt": "2026-11-25T17:47:35",
      "errorMessage": null,
      "method": "resourceOpenRequestWholeRowOpensDetails",
      "params": [
        "\n                false\n              "
      ]
    },
    {
      "testCaseId": "TC-ECR-RES-UI-002",
      "status": "PASS",
      "durationMs": 24402,
      "executedAt": "2026-11-25T17:48:24",
      "errorMessage": null,
      "method": "resourceOpenRequestWholeRowOpensDetails",
      "params": [
        "\n                true\n              "
      ]
    },
    {
      "testCaseId": "TC-ECR-RES-UI-004",
      "status": "PASS",
      "durationMs": 11251,
      "executedAt": "2026-11-25T17:49:17",
      "errorMessage": null,
      "method": "resourceRowSelectsCorrectRequestAndLinkStillWorks",
      "params": []
    },
    {
      "testCaseId": "TC-ECR-RES-UI-001",
      "status": "PASS",
      "durationMs": 32396,
      "executedAt": "2026-11-25T17:43:37",
      "errorMessage": null,
      "method": "resourceComparisonAndRejection",
      "params": []
    }
  ],
  "configurationFailures": []
}
```

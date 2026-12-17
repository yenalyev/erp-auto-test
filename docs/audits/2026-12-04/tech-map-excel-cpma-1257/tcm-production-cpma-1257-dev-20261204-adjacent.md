# tcm-production-cpma-1257-dev-20261204-adjacent

```json
{
  "payload": {
    "remoteRunId": "cpma-1257-dev-20261204-adjacent",
    "runName": "cpma-1257-dev-20261204-adjacent",
    "environment": "dev",
    "suite": "resource-excel-export",
    "results": [
      {
        "testCaseId": "TC-RES-XLS-ID-API-001",
        "status": "PASS",
        "durationMs": 19793,
        "executedAt": "2026-12-04T14:19:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RES-XLS-ID-API-002",
        "status": "FAIL",
        "durationMs": 12906,
        "executedAt": "2026-12-04T14:19:45",
        "errorMessage": "\n              [No duplicated resource ID 6346] \nExpecting value to be true but was false\n            "
      },
      {
        "testCaseId": "TC-RES-XLS-ID-API-003",
        "status": "PASS",
        "durationMs": 1512,
        "executedAt": "2026-12-04T14:19:24",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RES-XLS-ID-UI-001",
        "status": "FAIL",
        "durationMs": 24211,
        "executedAt": "2026-12-04T14:20:02",
        "errorMessage": "\n              [No duplicated resource ID 6346] \nExpecting value to be true but was false\n            "
      }
    ]
  },
  "verified": {
    "endpoint": "http://tcm.local",
    "run": {
      "id": 471,
      "name": "AUTO cpma-1257-dev-20261204-adjacent",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 61,
      "testPlanName": "AUTO TP REQ-RES-EXPORT-ID",
      "startedAt": "2026-12-04T12:23:27.900729",
      "completedAt": "2026-12-04T12:23:28.109382",
      "createdAt": "2026-12-04T12:23:27.900865",
      "items": [
        {
          "id": 20956,
          "testId": "TC-RES-XLS-ID-API-001",
          "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-001",
          "executedAt": "2026-12-04T14:19:26"
        },
        {
          "id": 20957,
          "testId": "TC-RES-XLS-ID-API-002",
          "title": "ID відповідають ресурсам без зміщення метаданих",
          "status": "FAIL",
          "actualResult": "\n              [No duplicated resource ID 6346] \nExpecting value to be true but was false\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-002",
          "executedAt": "2026-12-04T14:19:45"
        },
        {
          "id": 20958,
          "testId": "TC-RES-XLS-ID-API-003",
          "title": "Неавторизований користувач не завантажує ID",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-API-003",
          "executedAt": "2026-12-04T14:19:24"
        },
        {
          "id": 20959,
          "testId": "TC-RES-XLS-ID-UI-001",
          "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
          "status": "FAIL",
          "actualResult": "\n              [No duplicated resource ID 6346] \nExpecting value to be true but was false\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-XLS-ID-UI-001",
          "executedAt": "2026-12-04T14:20:02"
        }
      ]
    },
    "importResponse": {
      "runId": 471,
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
        "testId": "TC-RES-XLS-ID-API-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-RES-XLS-ID-API-002",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-RES-XLS-ID-API-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-RES-XLS-ID-UI-001",
        "executionStatus": "FAIL"
      }
    ]
  }
}
```

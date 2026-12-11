# prod-order-filters-dev-20261126-r6

```json
{
  "payload": {
    "remoteRunId": "order-filters-dev-20261126-r6",
    "runName": "order-filters-dev-20261126-r6",
    "environment": "dev",
    "suite": "order-filters",
    "results": [
      {
        "testCaseId": "TC-ORD-FLT-API-001",
        "status": "PASS",
        "durationMs": 2430,
        "executedAt": "2026-11-26T10:06:13",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-032",
        "status": "PASS",
        "durationMs": 1514,
        "executedAt": "2026-11-26T10:06:17",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-002",
        "status": "PASS",
        "durationMs": 8728,
        "executedAt": "2026-11-26T10:06:20",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-003",
        "status": "PASS",
        "durationMs": 7023,
        "executedAt": "2026-11-26T10:06:43",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-004",
        "status": "PASS",
        "durationMs": 3774,
        "executedAt": "2026-11-26T10:06:51",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-001",
        "status": "PASS",
        "durationMs": 6815,
        "executedAt": "2026-11-26T10:06:56",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-UI-002",
        "status": "PASS",
        "durationMs": 15926,
        "executedAt": "2026-11-26T10:07:04",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://tcm.local",
    "run": {
      "id": 393,
      "name": "AUTO order-filters-dev-20261126-r6",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 89,
      "testPlanName": "AUTO TP REQ-ORD-FILTERS",
      "startedAt": "2026-11-26T08:20:16.021886",
      "completedAt": "2026-11-26T08:20:16.382484",
      "createdAt": "2026-11-26T08:20:16.022101",
      "items": [
        {
          "id": 20546,
          "testId": "TC-ORD-032",
          "title": "API resourceSearch: точна вибірка і контрольний ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-032",
          "executedAt": "2026-11-26T10:06:17"
        },
        {
          "id": 20547,
          "testId": "TC-ORD-FLT-API-001",
          "title": "Фільтри не розкривають чужий батальйон",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-API-001",
          "executedAt": "2026-11-26T10:06:13"
        },
        {
          "id": 20548,
          "testId": "TC-ORD-FLT-UI-001",
          "title": "Колонка ID відповідає збереженим замовленням",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-001",
          "executedAt": "2026-11-26T10:06:56"
        },
        {
          "id": 20549,
          "testId": "TC-ORD-FLT-UI-002",
          "title": "Вибір батальйону одразу включає дочірні локації",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-002",
          "executedAt": "2026-11-26T10:06:20"
        },
        {
          "id": 20550,
          "testId": "TC-ORD-FLT-UI-003",
          "title": "Отримувачі і текст назви ресурсу працюють разом",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-003",
          "executedAt": "2026-11-26T10:06:43"
        },
        {
          "id": 20551,
          "testId": "TC-ORD-FLT-UI-004",
          "title": "Фільтр позначено погодженою назвою Отримувачі",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-004",
          "executedAt": "2026-11-26T10:06:51"
        },
        {
          "id": 20552,
          "testId": "TC-ORD-UI-002",
          "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-UI-002",
          "executedAt": "2026-11-26T10:07:04"
        }
      ]
    },
    "importResponse": {
      "runId": 393,
      "matched": 7,
      "created": 7,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-ORD-FLT-API-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-032",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-UI-002",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```

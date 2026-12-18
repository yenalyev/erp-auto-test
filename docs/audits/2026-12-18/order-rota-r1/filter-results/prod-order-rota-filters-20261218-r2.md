# prod-order-rota-filters-20261218-r2

```json
{
  "payload": {
    "remoteRunId": "order-rota-filters-20261218-r2",
    "runName": "order-rota-filters-20261218-r2",
    "environment": "dev",
    "suite": "order-filters",
    "results": [
      {
        "testCaseId": "TC-ORD-FLT-API-001",
        "status": "PASS",
        "durationMs": 1871,
        "executedAt": "2026-12-18T09:57:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-032",
        "status": "PASS",
        "durationMs": 1097,
        "executedAt": "2026-12-18T09:57:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-002",
        "status": "PASS",
        "durationMs": 9263,
        "executedAt": "2026-12-18T09:57:36",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-003",
        "status": "PASS",
        "durationMs": 8917,
        "executedAt": "2026-12-18T09:57:47",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-004",
        "status": "PASS",
        "durationMs": 4900,
        "executedAt": "2026-12-18T09:57:57",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-001",
        "status": "PASS",
        "durationMs": 9505,
        "executedAt": "2026-12-18T09:58:03",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-UI-002",
        "status": "PASS",
        "durationMs": 18569,
        "executedAt": "2026-12-18T09:58:14",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://tcm.local",
    "run": {
      "id": 775,
      "name": "AUTO order-rota-filters-20261218-r2",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 89,
      "testPlanName": "AUTO TP REQ-ORD-FILTERS",
      "startedAt": "2026-12-18T08:00:52.480446",
      "completedAt": "2026-12-18T08:00:52.949678",
      "createdAt": "2026-12-18T08:00:52.48058",
      "items": [
        {
          "id": 22743,
          "testId": "TC-ORD-032",
          "title": "API resourceSearch: точна вибірка і контрольний ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-032",
          "executedAt": "2026-12-18T09:57:34"
        },
        {
          "id": 22745,
          "testId": "TC-ORD-FLT-API-001",
          "title": "Фільтри не розкривають чужий батальйон",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-API-001",
          "executedAt": "2026-12-18T09:57:29"
        },
        {
          "id": 22747,
          "testId": "TC-ORD-FLT-UI-001",
          "title": "Колонка ID відповідає збереженим замовленням",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-001",
          "executedAt": "2026-12-18T09:58:03"
        },
        {
          "id": 22749,
          "testId": "TC-ORD-FLT-UI-002",
          "title": "Вибір батальйону одразу включає дочірні локації",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-002",
          "executedAt": "2026-12-18T09:57:36"
        },
        {
          "id": 22751,
          "testId": "TC-ORD-FLT-UI-003",
          "title": "Отримувачі і текст назви ресурсу працюють разом",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-003",
          "executedAt": "2026-12-18T09:57:47"
        },
        {
          "id": 22753,
          "testId": "TC-ORD-FLT-UI-004",
          "title": "Фільтр позначено погодженою назвою Отримувачі",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-004",
          "executedAt": "2026-12-18T09:57:57"
        },
        {
          "id": 22755,
          "testId": "TC-ORD-UI-002",
          "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-UI-002",
          "executedAt": "2026-12-18T09:58:14"
        }
      ]
    },
    "importResponse": {
      "runId": 775,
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

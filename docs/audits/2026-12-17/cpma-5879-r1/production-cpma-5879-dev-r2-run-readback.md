# production-cpma-5879-dev-r2-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 759,
    "name": "AUTO CPMA-5879 — cpma-5879-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 137,
    "testPlanName": "AUTO TP REQ-BAT-FILTER",
    "startedAt": "2026-12-17T15:31:22.729548",
    "completedAt": "2026-12-17T15:31:22.932938",
    "createdAt": "2026-12-17T15:31:22.729644",
    "items": [
      {
        "id": 22670,
        "testId": "TC-BAT-FILTER-API-001",
        "title": "Точні залишки окремої точки та комбінації точок і складу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-001",
        "executedAt": "2026-12-17T17:27:26"
      },
      {
        "id": 22671,
        "testId": "TC-BAT-FILTER-API-002",
        "title": "Чужа точка недоступна, читання не змінює запасів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-002",
        "executedAt": "2026-12-17T17:27:24"
      },
      {
        "id": 22672,
        "testId": "TC-BAT-FILTER-UI-001",
        "title": "Точки вильоту й склад доступні, фільтруються та порівнюються",
        "status": "FAIL",
        "actualResult": "\n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-001",
        "executedAt": "2026-12-17T17:28:10"
      },
      {
        "id": 22673,
        "testId": "TC-BAT-FILTER-UI-002",
        "title": "Прибирання вибору повертає батальйон; чужа точка відсутня",
        "status": "FAIL",
        "actualResult": "\n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-002",
        "executedAt": "2026-12-17T17:28:45"
      }
    ]
  },
  "importResponse": {
    "runId": 759,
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
      "testId": "TC-BAT-FILTER-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-BAT-FILTER-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-BAT-FILTER-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-BAT-FILTER-API-001",
      "executionStatus": "PASS"
    }
  ]
}
```

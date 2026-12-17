# production-cpma-5879-dev-r1-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 758,
    "name": "AUTO CPMA-5879 — cpma-5879-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 137,
    "testPlanName": "AUTO TP REQ-BAT-FILTER",
    "startedAt": "2026-12-17T15:31:07.042565",
    "completedAt": "2026-12-17T15:31:07.271405",
    "createdAt": "2026-12-17T15:31:07.04265",
    "items": [
      {
        "id": 22666,
        "testId": "TC-BAT-FILTER-API-001",
        "title": "Точні залишки окремої точки та комбінації точок і складу",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-001",
        "executedAt": "2026-12-17T17:26:03"
      },
      {
        "id": 22667,
        "testId": "TC-BAT-FILTER-API-002",
        "title": "Чужа точка недоступна, читання не змінює запасів",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-002",
        "executedAt": "2026-12-17T17:26:03"
      },
      {
        "id": 22668,
        "testId": "TC-BAT-FILTER-UI-001",
        "title": "Точки вильоту й склад доступні, фільтруються та порівнюються",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-001",
        "executedAt": "2026-12-17T17:26:05"
      },
      {
        "id": 22669,
        "testId": "TC-BAT-FILTER-UI-002",
        "title": "Прибирання вибору повертає батальйон; чужа точка відсутня",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-002",
        "executedAt": "2026-12-17T17:26:05"
      }
    ]
  },
  "importResponse": {
    "runId": 758,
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
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-BAT-FILTER-UI-002",
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-BAT-FILTER-API-002",
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-BAT-FILTER-API-001",
      "executionStatus": "SKIPPED"
    }
  ]
}
```

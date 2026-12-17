# stage-cpma-5879-dev-r3-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 433,
    "name": "AUTO CPMA-5879 — cpma-5879-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 79,
    "testPlanName": "AUTO TP REQ-BAT-FILTER",
    "startedAt": "2026-12-17T15:34:33.343094",
    "completedAt": "2026-12-17T15:34:33.471063",
    "createdAt": "2026-12-17T15:34:33.3432",
    "items": [
      {
        "id": 18689,
        "testId": "TC-BAT-FILTER-API-001",
        "title": "Точні залишки окремої точки та комбінації точок і складу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-001",
        "executedAt": "2026-12-17T17:32:39"
      },
      {
        "id": 18690,
        "testId": "TC-BAT-FILTER-API-002",
        "title": "Чужа точка недоступна, читання не змінює запасів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-API-002",
        "executedAt": "2026-12-17T17:32:37"
      },
      {
        "id": 18691,
        "testId": "TC-BAT-FILTER-UI-001",
        "title": "Точки вильоту й склад доступні, фільтруються та порівнюються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-001",
        "executedAt": "2026-12-17T17:33:23"
      },
      {
        "id": 18692,
        "testId": "TC-BAT-FILTER-UI-002",
        "title": "Прибирання вибору повертає батальйон; чужа точка відсутня",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-BAT-FILTER-UI-002",
        "executedAt": "2026-12-17T17:33:32"
      }
    ]
  },
  "importResponse": {
    "runId": 433,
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
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-BAT-FILTER-UI-002",
      "executionStatus": "PASS"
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

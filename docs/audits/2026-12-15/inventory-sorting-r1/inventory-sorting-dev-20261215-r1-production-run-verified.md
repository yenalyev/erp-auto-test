# inventory-sorting-dev-20261215-r1-production-run-verified

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 614,
    "name": "AUTO Залишки — dev — inventory-sorting-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 72,
    "testPlanName": "AUTO TP REQ-WMS-007",
    "startedAt": "2026-12-15T13:55:41.591998",
    "completedAt": "2026-12-15T13:55:41.816448",
    "createdAt": "2026-12-15T13:55:41.592132",
    "items": [
      {
        "id": 21911,
        "testId": "TC-INV-SORT-UI-001",
        "title": "Дефолт: нульові та низькі алерти вище; A–Z усередині груп",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-001",
        "executedAt": "2026-12-15T15:50:30"
      },
      {
        "id": 21912,
        "testId": "TC-INV-SORT-UI-002",
        "title": "Кастомний Ресурс ASC/DESC без пріоритету алертів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-002",
        "executedAt": "2026-12-15T15:50:59"
      },
      {
        "id": 21913,
        "testId": "TC-INV-SORT-UI-003",
        "title": "Перший клік Всього: DESC без пріоритету алертів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-003",
        "executedAt": "2026-12-15T15:50:42"
      },
      {
        "id": 21914,
        "testId": "TC-INV-SORT-UI-004",
        "title": "Кастомний Всього ASC/DESC, алерти й пошук",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-004",
        "executedAt": "2026-12-15T15:51:13"
      }
    ]
  },
  "importResponse": {
    "runId": 614,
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
      "testId": "TC-INV-SORT-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-SORT-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-SORT-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-SORT-UI-004",
      "executionStatus": "PASS"
    }
  ]
}
```

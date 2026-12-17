# stage TCM — перевірка прогону

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 159,
    "name": "AUTO CPMA-1261 — Клікабельні рядки обладнання — cpma-1261-dev-20261204-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 33,
    "testPlanName": "AUTO TP REQ-EQU-ROW",
    "startedAt": "2026-12-04T08:03:25.419893",
    "completedAt": "2026-12-04T08:03:26.054159",
    "createdAt": "2026-12-04T08:03:25.420629",
    "items": [
      {
        "id": 17021,
        "testId": "TC-EQU-ROW-UI-001",
        "title": "Окремі рядки відкривають правильні картки",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-001",
        "executedAt": "2026-12-04T09:58:08"
      },
      {
        "id": 17022,
        "testId": "TC-EQU-ROW-UI-002",
        "title": "Груповий рядок і картка вкладеної одиниці",
        "status": "FAIL",
        "actualResult": "Збій підготовки даних до кліку. Відповідь створення одиниці не містила kitSpecifications, якого вимагала схема фікстури.",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-002",
        "executedAt": "2026-12-04T09:57:50"
      },
      {
        "id": 17023,
        "testId": "TC-EQU-ROW-UI-003",
        "title": "Прапорці та кнопка розгортання залишаються незалежними",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-003",
        "executedAt": "2026-12-04T09:57:59"
      }
    ]
  },
  "importResponse": {
    "runId": 159,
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
      "testId": "TC-EQU-ROW-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-EQU-ROW-UI-003",
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-EQU-ROW-UI-001",
      "executionStatus": "SKIPPED"
    }
  ]
}
```

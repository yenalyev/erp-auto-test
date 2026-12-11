# production TCM — перевірка прогону

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 463,
    "name": "AUTO CPMA-1261 — Клікабельні рядки обладнання — cpma-1261-dev-20261204-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 103,
    "testPlanName": "AUTO TP REQ-EQU-ROW",
    "startedAt": "2026-12-04T08:06:29.740372",
    "completedAt": "2026-12-04T08:06:29.943243",
    "createdAt": "2026-12-04T08:06:29.740512",
    "items": [
      {
        "id": 20929,
        "testId": "TC-EQU-ROW-UI-001",
        "title": "Окремі рядки відкривають правильні картки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-001",
        "executedAt": "2026-12-04T10:05:26"
      },
      {
        "id": 20930,
        "testId": "TC-EQU-ROW-UI-002",
        "title": "Груповий рядок і картка вкладеної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-002",
        "executedAt": "2026-12-04T10:04:28"
      },
      {
        "id": 20931,
        "testId": "TC-EQU-ROW-UI-003",
        "title": "Прапорці та кнопка розгортання залишаються незалежними",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-003",
        "executedAt": "2026-12-04T10:05:05"
      },
      {
        "id": 20932,
        "testId": "TC-EQU-ROW-UI-004",
        "title": "Вкладений рядок комплекту відкриває картку зі складом",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-ROW-UI-004",
        "executedAt": "2026-12-04T10:04:50"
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
      "testId": "TC-EQU-ROW-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-EQU-ROW-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-EQU-ROW-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-EQU-ROW-UI-001",
      "executionStatus": "PASS"
    }
  ]
}
```

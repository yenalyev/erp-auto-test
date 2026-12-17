# production-transport-requests-dev-r6-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 726,
    "name": "AUTO Заявки на транспорт — transport-requests-dev-r6",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-17T11:48:12.243614",
    "completedAt": "2026-12-17T11:48:12.368848",
    "createdAt": "2026-12-17T11:48:12.243716",
    "items": [
      {
        "id": 22543,
        "testId": "TC-TR-API-009",
        "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
        "status": "FAIL",
        "actualResult": "\n              [Both independent valid submissions must succeed and reuse one address] \nExpecting actual:\n  [500, 200]\nto contain exactly (and in same order):\n  [200, 200]\nbut some elements were not found:\n  [200]\nand others were not expected:\n  [500]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-009",
        "executedAt": "2026-12-17T13:46:26"
      },
      {
        "id": 22544,
        "testId": "TC-TR-UI-007",
        "title": "Причина відхилення та підтвердження скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-007",
        "executedAt": "2026-12-17T13:46:57"
      }
    ]
  },
  "importResponse": {
    "runId": 726,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-UI-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-009",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```

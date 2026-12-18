# stage-order-rota-dev-20261218-r5

```json
{
  "payload": {
    "remoteRunId": "order-rota-dev-20261218-r5",
    "runName": "order-rota-dev-20261218-r5",
    "environment": "dev",
    "suite": "order-rota",
    "results": [
      {
        "testCaseId": "TC-ORD-ROTA-API-001",
        "status": "PASS",
        "durationMs": 8865,
        "executedAt": "2026-12-18T10:02:47",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-ROTA-API-003",
        "status": "PASS",
        "durationMs": 8943,
        "executedAt": "2026-12-18T10:02:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-ROTA-API-002",
        "status": "PASS",
        "durationMs": 3329,
        "executedAt": "2026-12-18T10:03:09",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-ROTA-API-004",
        "status": "PASS",
        "durationMs": 2723,
        "executedAt": "2026-12-18T10:03:13",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-ROTA-UI-001",
        "status": "PASS",
        "durationMs": 28103,
        "executedAt": "2026-12-18T10:03:17",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-ROTA-UI-002",
        "status": "PASS",
        "durationMs": 21260,
        "executedAt": "2026-12-18T10:03:46",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 449,
      "name": "AUTO order-rota-dev-20261218-r5",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 80,
      "testPlanName": "AUTO TP REQ-ORD-ROTA",
      "startedAt": "2026-12-18T08:07:15.242497",
      "completedAt": "2026-12-18T08:07:15.570728",
      "createdAt": "2026-12-18T08:07:15.24265",
      "items": [
        {
          "id": 18812,
          "testId": "TC-ORD-ROTA-API-001",
          "title": "Усі чотири роти зберігаються для двох батальйонів",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-API-001",
          "executedAt": "2026-12-18T10:02:47"
        },
        {
          "id": 18813,
          "testId": "TC-ORD-ROTA-API-002",
          "title": "Невалідна або відсутня рота не створює замовлень",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-API-002",
          "executedAt": "2026-12-18T10:03:09"
        },
        {
          "id": 18814,
          "testId": "TC-ORD-ROTA-API-003",
          "title": "Зміна роти зберігається, невалідна зміна відхиляється",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-API-003",
          "executedAt": "2026-12-18T10:02:58"
        },
        {
          "id": 18815,
          "testId": "TC-ORD-ROTA-API-004",
          "title": "Валідна рота не обходить права батальйону",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-API-004",
          "executedAt": "2026-12-18T10:03:13"
        },
        {
          "id": 18816,
          "testId": "TC-ORD-ROTA-UI-001",
          "title": "Однаковий обов’язковий перелік рот для двох батальйонів",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-UI-001",
          "executedAt": "2026-12-18T10:03:17"
        },
        {
          "id": 18817,
          "testId": "TC-ORD-ROTA-UI-002",
          "title": "UI створення, зміна роти та повторне відкриття",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-ROTA-UI-002",
          "executedAt": "2026-12-18T10:03:46"
        }
      ]
    },
    "importResponse": {
      "runId": 449,
      "matched": 6,
      "created": 6,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-ORD-ROTA-API-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-ROTA-API-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-ROTA-API-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-ROTA-API-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-ROTA-UI-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-ROTA-UI-002",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```

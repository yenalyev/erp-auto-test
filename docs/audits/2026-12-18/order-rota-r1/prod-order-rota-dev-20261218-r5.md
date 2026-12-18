# prod-order-rota-dev-20261218-r5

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
    "endpoint": "http://tcm.local",
    "run": {
      "id": 777,
      "name": "AUTO order-rota-dev-20261218-r5",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 138,
      "testPlanName": "AUTO TP REQ-ORD-ROTA",
      "startedAt": "2026-12-18T08:05:32.525624",
      "completedAt": "2026-12-18T08:05:33.249847",
      "createdAt": "2026-12-18T08:05:32.525704",
      "items": [
        {
          "id": 22756,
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
          "id": 22757,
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
          "id": 22759,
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
          "id": 22761,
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
          "id": 22763,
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
          "id": 22765,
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
      "runId": 777,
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

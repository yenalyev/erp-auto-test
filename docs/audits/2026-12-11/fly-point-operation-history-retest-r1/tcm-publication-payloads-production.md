# TCM retest evidence

```json
[
  {
    "environment": "production",
    "endpoint": "http://tcm.local",
    "scope": "REQ-FLY-POINT-HISTORY",
    "payload": {
      "remoteRunId": "fp-history-dev-20261211-r1",
      "runName": "Історія операцій точок вильоту — dev — 11.12.2026",
      "environment": "dev",
      "suite": "fly-point-operation-history",
      "results": [
        {
          "testCaseId": "TC-FP-HIST-API-008",
          "status": "FAIL",
          "durationMs": 14146,
          "executedAt": "2026-12-11T11:16:55",
          "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\n-- failure 2 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\nEvidence: docs/audits/2026-12-11/fly-point-operation-history-retest-r1/feature-r1/TC-FP-HIST-API-008.md"
        },
        {
          "testCaseId": "TC-FP-HIST-API-002",
          "status": "FAIL",
          "durationMs": 5142,
          "executedAt": "2026-12-11T11:17:09",
          "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\n-- failure 2 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\nEvidence: docs/audits/2026-12-11/fly-point-operation-history-retest-r1/feature-r1/TC-FP-HIST-API-002.md"
        },
        {
          "testCaseId": "TC-FP-HIST-API-010",
          "status": "PASS",
          "durationMs": 8297,
          "executedAt": "2026-12-11T11:17:14",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-005",
          "status": "PASS",
          "durationMs": 3530,
          "executedAt": "2026-12-11T11:17:23",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-003",
          "status": "PASS",
          "durationMs": 7177,
          "executedAt": "2026-12-11T11:17:26",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-001",
          "status": "PASS",
          "durationMs": 7760,
          "executedAt": "2026-12-11T11:17:33",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-009",
          "status": "PASS",
          "durationMs": 5448,
          "executedAt": "2026-12-11T11:17:41",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-006",
          "status": "PASS",
          "durationMs": 16997,
          "executedAt": "2026-12-11T11:17:47",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-007",
          "status": "PASS",
          "durationMs": 8804,
          "executedAt": "2026-12-11T11:18:04",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-FP-HIST-API-004",
          "status": "FAIL",
          "durationMs": 4591,
          "executedAt": "2026-12-11T11:18:12",
          "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[Залишок після операції 32604] \nexpected: 3\n but was: 13.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:556)\n-- failure 2 --\n[Залишок після операції 32602] \nexpected: 13\n but was: 10.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:556)\nEvidence: docs/audits/2026-12-11/fly-point-operation-history-retest-r1/feature-r1/TC-FP-HIST-API-004.md"
        },
        {
          "testCaseId": "TC-FP-HIST-UI-002",
          "status": "FAIL",
          "durationMs": 7726,
          "executedAt": "2026-12-11T11:19:04",
          "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:304)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:308)\nEvidence: docs/audits/2026-12-11/fly-point-operation-history-retest-r1/feature-r1/TC-FP-HIST-UI-002.md"
        },
        {
          "testCaseId": "TC-FP-HIST-UI-003",
          "status": "FAIL",
          "durationMs": 36777,
          "executedAt": "2026-12-11T11:19:14",
          "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)\n-- failure 2 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)\nEvidence: docs/audits/2026-12-11/fly-point-operation-history-retest-r1/feature-r1/TC-FP-HIST-UI-003.md"
        }
      ]
    }
  },
  {
    "environment": "production",
    "endpoint": "http://tcm.local",
    "scope": "REQ-CREW-STOCK",
    "payload": {
      "remoteRunId": "fp-history-dev-20261211-r1-card",
      "runName": "Історія операцій точок вильоту — dev — 11.12.2026 — картка/залишки",
      "environment": "dev",
      "suite": "fly-point-operation-history",
      "results": [
        {
          "testCaseId": "TC-UI-FLY-POINTS-005",
          "status": "PASS",
          "durationMs": 4259,
          "executedAt": "2026-12-11T11:19:52",
          "errorMessage": null
        },
        {
          "testCaseId": "TC-UI-FLY-POINTS-006",
          "status": "PASS",
          "durationMs": 10025,
          "executedAt": "2026-12-11T11:19:57",
          "errorMessage": null
        }
      ]
    }
  }
]
```

# Фактичні результати TestNG

```json
{
  "environment": "dev",
  "counts": {
    "FAIL": 5,
    "PASS": 9
  },
  "configurationFailures": [],
  "configurationSkips": [],
  "cleanup": [
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "cleanUpHistoryFixtures",
      "status": "PASS",
      "startedAt": "2026-12-11T11:18:17 EET",
      "finishedAt": "2026-12-11T11:18:52 EET",
      "durationMs": 35006,
      "message": ""
    },
    {
      "class": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "cleanupFlyPointsScenario",
      "status": "PASS",
      "startedAt": "2026-12-11T11:20:08 EET",
      "finishedAt": "2026-12-11T11:20:45 EET",
      "durationMs": 37107,
      "message": ""
    }
  ],
  "tests": [
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock",
      "status": "FAIL",
      "startedAt": "2026-12-11T11:16:55 EET",
      "finishedAt": "2026-12-11T11:17:09 EET",
      "durationMs": 14146,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\n-- failure 2 --\nexpected: 13\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)",
      "testId": "TC-FP-HIST-API-008"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder",
      "status": "FAIL",
      "startedAt": "2026-12-11T11:17:09 EET",
      "finishedAt": "2026-12-11T11:17:14 EET",
      "durationMs": 5142,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)\n-- failure 2 --\nexpected: 22\n but was: 17.00000\nat FlyPointOperationHistoryApiTest.assertOperationSequence(FlyPointOperationHistoryApiTest.java:564)",
      "testId": "TC-FP-HIST-API-002"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "completedFlightWriteOffAppearsExactlyOnceInPointHistory",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:14 EET",
      "finishedAt": "2026-12-11T11:17:23 EET",
      "durationMs": 8297,
      "message": "",
      "testId": "TC-FP-HIST-API-010"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:23 EET",
      "finishedAt": "2026-12-11T11:17:26 EET",
      "durationMs": 3530,
      "message": "",
      "testId": "TC-FP-HIST-API-005"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyFiltersResourcePeriodCounterpartySupplierAndType",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:26 EET",
      "finishedAt": "2026-12-11T11:17:33 EET",
      "durationMs": 7177,
      "message": "",
      "testId": "TC-FP-HIST-API-003"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:33 EET",
      "finishedAt": "2026-12-11T11:17:41 EET",
      "durationMs": 7760,
      "message": "",
      "testId": "TC-FP-HIST-API-001"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "incidentAtPointDebitsStockOnceAndCancellationRestoresHistory",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:41 EET",
      "finishedAt": "2026-12-11T11:17:46 EET",
      "durationMs": 5448,
      "message": "",
      "testId": "TC-FP-HIST-API-009"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit",
      "status": "PASS",
      "startedAt": "2026-12-11T11:17:47 EET",
      "finishedAt": "2026-12-11T11:18:04 EET",
      "durationMs": 16997,
      "message": "",
      "testId": "TC-FP-HIST-API-006"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory",
      "status": "PASS",
      "startedAt": "2026-12-11T11:18:04 EET",
      "finishedAt": "2026-12-11T11:18:12 EET",
      "durationMs": 8804,
      "message": "",
      "testId": "TC-FP-HIST-API-007"
    },
    {
      "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock",
      "status": "FAIL",
      "startedAt": "2026-12-11T11:18:12 EET",
      "finishedAt": "2026-12-11T11:18:17 EET",
      "durationMs": 4591,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Залишок після операції 32604] \nexpected: 3\n but was: 13.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:556)\n-- failure 2 --\n[Залишок після операції 32602] \nexpected: 13\n but was: 10.00000\nat FlyPointOperationHistoryApiTest.assertMovement(FlyPointOperationHistoryApiTest.java:556)",
      "testId": "TC-FP-HIST-API-004"
    },
    {
      "class": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "operationHistoryTableExposesRequestedColumnsFiltersAndSort",
      "status": "FAIL",
      "startedAt": "2026-12-11T11:19:04 EET",
      "finishedAt": "2026-12-11T11:19:12 EET",
      "durationMs": 7726,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Колонки операцій] \nExpecting actual:\n  [\"Дата\",\n    \"Ресурс\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nto contain exactly (and in same order):\n  [\"Дата операції\",\n    \"Ресурс\",\n    \"Операція\",\n    \"Кількість по операції\",\n    \"Залишок після операції\"]\nbut some elements were not found:\n  [\"Дата операції\", \"Операція\", \"Кількість по операції\", \"Залишок після операції\"]\nand others were not expected:\n  [\"Дата\",\n    \"Залишок на початок\",\n    \"Надходження\",\n    \"Списання / видача\",\n    \"Залишок на кінець\"]\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:304)\n-- failure 2 --\n[Доступне UI-сортування за операцією] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$operationHistoryTableExposesRequestedColumnsFiltersAndSort$6(FlyPointsUiTest.java:308)",
      "testId": "TC-FP-HIST-UI-002"
    },
    {
      "class": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersAndSortsRealMovementsAndShowsSignedAmounts",
      "status": "FAIL",
      "startedAt": "2026-12-11T11:19:14 EET",
      "finishedAt": "2026-12-11T11:19:51 EET",
      "durationMs": 36777,
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\n[Кнопка сортування «Ресурс»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)\n-- failure 2 --\n[Кнопка сортування «Дата»] \nexpected: 1\n but was: 0\nat FlyPointsUiTest.lambda$historyFiltersAndSortsRealMovementsAndShowsSignedAmounts$15(FlyPointsUiTest.java:403)",
      "testId": "TC-FP-HIST-UI-003"
    },
    {
      "class": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "pointCardOpensDetailWithStocksAsDefaultTab",
      "status": "PASS",
      "startedAt": "2026-12-11T11:19:52 EET",
      "finishedAt": "2026-12-11T11:19:56 EET",
      "durationMs": 4259,
      "message": "",
      "testId": "TC-UI-FLY-POINTS-005"
    },
    {
      "class": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "stocksTabShowsInventoryScopedToFlyPoint",
      "status": "PASS",
      "startedAt": "2026-12-11T11:19:57 EET",
      "finishedAt": "2026-12-11T11:20:07 EET",
      "durationMs": 10025,
      "message": "",
      "testId": "TC-UI-FLY-POINTS-006"
    }
  ],
  "manifest": {
    "environment": "dev",
    "baseUrl": "https://dev.cukerochka.sbs",
    "backendUrl": "https://dev.cukerochka.sbs/server",
    "framework": {
      "gitRevision": "4bbf3d5c0c11fab0fb5d347fb7c4d75117ea7398",
      "sourceSha256": "49c38216019464d509034ac0073813c226f05d39a8e38bca674c21e1a48c0be2",
      "sourceSnapshot": "C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\target\\fp-history-retest-20261211\\source",
      "worktreeChanges": true
    },
    "selected": [
      {
        "testId": "TC-FP-HIST-API-001",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint"
      },
      {
        "testId": "TC-FP-HIST-API-002",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder"
      },
      {
        "testId": "TC-FP-HIST-API-008",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock"
      },
      {
        "testId": "TC-FP-HIST-API-009",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "incidentAtPointDebitsStockOnceAndCancellationRestoresHistory"
      },
      {
        "testId": "TC-FP-HIST-API-010",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "completedFlightWriteOffAppearsExactlyOnceInPointHistory"
      },
      {
        "testId": "TC-FP-HIST-API-003",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "historyFiltersResourcePeriodCounterpartySupplierAndType"
      },
      {
        "testId": "TC-FP-HIST-API-004",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock"
      },
      {
        "testId": "TC-FP-HIST-API-005",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory"
      },
      {
        "testId": "TC-FP-HIST-API-006",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit"
      },
      {
        "testId": "TC-FP-HIST-API-007",
        "class": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
        "method": "lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory"
      },
      {
        "testId": "TC-UI-FLY-POINTS-005",
        "class": "com.erp.tests.ui.FlyPointsUiTest",
        "method": "pointCardOpensDetailWithStocksAsDefaultTab"
      },
      {
        "testId": "TC-UI-FLY-POINTS-006",
        "class": "com.erp.tests.ui.FlyPointsUiTest",
        "method": "stocksTabShowsInventoryScopedToFlyPoint"
      },
      {
        "testId": "TC-FP-HIST-UI-002",
        "class": "com.erp.tests.ui.FlyPointsUiTest",
        "method": "operationHistoryTableExposesRequestedColumnsFiltersAndSort"
      },
      {
        "testId": "TC-FP-HIST-UI-003",
        "class": "com.erp.tests.ui.FlyPointsUiTest",
        "method": "historyFiltersAndSortsRealMovementsAndShowsSignedAmounts"
      }
    ],
    "sut": {
      "tk": {
        "forgejoUrl": "https://forgejo.faita.army/CandyShop/candyshop-backend.git",
        "branch": "codex/planerka",
        "workingHead": "6a68b563ff5365ac38b79e34ad2c56f1e898ae7b",
        "fetchedDevelop": "48977b6f5e98b08b08b4cf519620d2b909bd621e",
        "readRevision": "48977b6f5e98b08b08b4cf519620d2b909bd621e",
        "sourceChanges": 53,
        "checkoutUpdated": false,
        "reason": "Existing unrelated local changes; read fetched revision through Git."
      },
      "tk-ui": {
        "forgejoUrl": "https://forgejo.faita.army/CandyShop/candyshop-frontend.git",
        "branch": "codex/planerka",
        "workingHead": "06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9",
        "fetchedDevelop": "335bff491f56eab2289d298c5027e88ec0e4d332",
        "readRevision": "335bff491f56eab2289d298c5027e88ec0e4d332",
        "sourceChanges": 34,
        "checkoutUpdated": false,
        "reason": "Existing unrelated local changes; read fetched revision through Git."
      }
    }
  }
}
```

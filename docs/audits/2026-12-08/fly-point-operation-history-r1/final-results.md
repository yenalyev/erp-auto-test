# Фінальний результат: API r4 + UI r5

Це 11 останніх виконаних сценаріїв, а не один TestNG XML: API взято з підтримуваного suite r4, чотири UI — з ретесту після виправлення BATALION.

```json
{
  "counts": {
    "FAIL": 4,
    "PASS": 7
  },
  "tests": [
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder",
      "source": "feature-r4",
      "status": "FAIL",
      "durationMs": "11159"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory",
      "source": "feature-r4",
      "status": "PASS",
      "durationMs": "3590"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyFiltersResourcePeriodCounterpartySupplierAndType",
      "source": "feature-r4",
      "status": "PASS",
      "durationMs": "8924"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint",
      "source": "feature-r4",
      "status": "PASS",
      "durationMs": "7371"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit",
      "source": "feature-r4",
      "status": "PASS",
      "durationMs": "11979"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory",
      "source": "feature-r4",
      "status": "PASS",
      "durationMs": "5720"
    },
    {
      "className": "com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest",
      "method": "simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock",
      "source": "feature-r4",
      "status": "FAIL",
      "durationMs": "3230"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "operationHistoryTableExposesRequestedColumnsFiltersAndSort",
      "source": "ui-r5",
      "status": "FAIL",
      "durationMs": "8637"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "historyFiltersAndSortsRealMovementsAndShowsSignedAmounts",
      "source": "ui-r5",
      "status": "FAIL",
      "durationMs": "34486"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "pointCardOpensDetailWithStocksAsDefaultTab",
      "source": "ui-r5",
      "status": "PASS",
      "durationMs": "7548"
    },
    {
      "className": "com.erp.tests.ui.FlyPointsUiTest",
      "method": "stocksTabShowsInventoryScopedToFlyPoint",
      "source": "ui-r5",
      "status": "PASS",
      "durationMs": "8797"
    }
  ]
}
```

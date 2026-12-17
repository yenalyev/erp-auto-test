# Актуальні результати сценаріїв

Окремі фактичні виконання; останній результат кожного методу. Попередній FAIL фікстури збережений у extra-r1.

Фінально: {'FAIL': 5, 'PASS': 9}

- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#backdatedIssueRecalculatesLaterBalancesAndPreservesRecipientStock → **FAIL**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder → **FAIL**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#lowValueWriteOffAppearsOnceAndCancellationRestoresPointHistory → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock → **FAIL**, [джерело](feature-r1-testng.xml).
- com.erp.tests.ui.FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort → **FAIL**, [джерело](feature-r1-testng.xml).
- com.erp.tests.ui.FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts → **FAIL**, [джерело](feature-r1-testng.xml).
- com.erp.tests.ui.FlyPointsUiTest#pointCardOpensDetailWithStocksAsDefaultTab → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.ui.FlyPointsUiTest#stocksTabShowsInventoryScopedToFlyPoint → **PASS**, [джерело](feature-r1-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#completedFlightWriteOffAppearsExactlyOnceInPointHistory → **PASS**, [джерело](flight-r2-testng.xml).
- com.erp.tests.functional.storage.FlyPointOperationHistoryApiTest#incidentAtPointDebitsStockOnceAndCancellationRestoresHistory → **PASS**, [джерело](incident-final-testng.xml).

## Configuration failures і cleanup

- feature-r1: [('cleanUpHistoryFixtures', 'PASS'), ('cleanupFlyPointsScenario', 'PASS')].
- extra-r1: [('cleanUpHistoryFixtures', 'PASS')].
- flight-r2: [('cleanUpHistoryFixtures', 'PASS')].
- framework: [('cleanupAfterMethod', 'PASS'), ('cleanupAfterMethod', 'PASS')].

- incident-final: cleanUpHistoryFixtures PASS, configuration failures відсутні.
- framework-final: 191 PASS / 0 FAIL / 0 SKIP, RegressionSuiteCompletenessTest PASS; configuration failures відсутні.

# TestNG і Allure — карти розкрою та планування

ERP dev — https://dev.cukerochka.sbs. Час прогонів наведено в Europe/Kyiv.

## Набір карт розкрою

TestNG — 7 PASS, 0 FAIL, 0 SKIP. Конфігураційні збої — 0.
Allure — passed=7, failed=0, broken=0, skipped=0.

- **PASS** — `[TC-TM-CUT-API-001] persistsAndVersionsCuttingMapInItsLocation` (16077 мс).
- **PASS** — `[TC-TM-CUT-API-003] rejectsDirectManufacturingWithoutStockChanges` (3558 мс).
- **PASS** — `[TC-TM-CUT-API-002] rejectsMissingAndMultipleInputsAndAlternativeGroups` (2976 мс).
- **PASS** — `[TC-TM-CUT-API-004] operationPersistsOnlyMatchingActiveCuttingPatterns` (12705 мс).
- **PASS** — `[TC-TM-CUT-API-005] solvesSharedCuttingDemandOnceAndExportsBothParts` (20825 мс).
- **PASS** — `[TC-TM-CUT-UI-001] createsFiltersAndReopensCuttingMap` (19629 мс).
- **PASS** — `[TC-TM-CUT-UI-002] selectsCuttingPatternAndEquipmentInOperationWizard` (8799 мс).

## Суміжна регресія

TestNG — 12 PASS, 1 FAIL, 0 SKIP. Конфігураційні збої — 0.
Allure — passed=12, failed=1, broken=0, skipped=0.

- **PASS** — `[TC-TM-ADJ-API-005] globalPlanGeneratesBothOutputsWithOneRawRequirement` (5639 мс).
- **PASS** — `[TC-TM-ADJ-API-003] localPlanSharesRunsAndCreditsBothProducedAmounts` (7045 мс).
- **FAIL** — `[TC-TM-ADJ-API-002] readDeletedProductionReturnsControlledClientError` (5173 мс).

  ```text
  [Видалений запис повертає 4xx. id=17241 storage=14677] 
  Expecting actual:
    500
  to be between:
    [400, 499]
  ```

- **PASS** — `[TC-TM-ADJ-API-007] resourceCalculatorExpandsSecondOutputUsingItsOwnRate` (1642 мс).
- **PASS** — `[TC-TM-ADJ-API-004] singleOutputMapPreservesProductionLifecycle` (8898 мс).
- **PASS** — `[TC-TM-ADJ-API-001] threeOutputsRemainLinkedToTheirResourcesWhenReordered` (1766 мс).
- **PASS** — `[TC-TM-ADJ-API-006] bothProducedBatchesStayDistinctInPendingTransfers` (7769 мс).
- **PASS** — `[TC-TM-ADJ-UI-001] operationHistoryShowsEachOutputAndOneInputDebit` (6937 мс).
- **PASS** — `[TC-TM-ADJ-UI-003] planningResourceShowsFinalMapsThroughSecondOutput` (8234 мс).
- **PASS** — `[TC-TM-ADJ-UI-002] singleOutputFormKeepsSingleBatchAndQuantityField` (9565 мс).
- **PASS** — `[TC-TM-ADJ-UI-004] singleOutputFormWithTwoUnitsPerRunUsesRuns` (9988 мс).
- **PASS** — `[TC-TM-ADJ-UI-005] globalPlanWizardGeneratesBothOutputsFromTheSameMap` (7399 мс).
- **PASS** — `[TC-TM-ADJ-UI-006] productionPlanFormSavesAndEditsBothOutputsIndependently` (6196 мс).

## Framework

TestNG — 191 PASS, 0 FAIL, 0 SKIP. Конфігураційні збої — 0.
Allure — passed=191, failed=0, broken=0, skipped=0.

- **PASS** — `allRunnableErpTestsAreRegisteredInRegressionSuite` (184 мс).

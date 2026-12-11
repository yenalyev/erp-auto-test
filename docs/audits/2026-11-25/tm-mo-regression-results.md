# CPMA-568 | TestNG результати наявної регресії

Кількості нижче — виконання TestNG у межах suite. Повторні прогони та частково спільні класи показані окремо.

## Основна черга

### batch-inspector

15 PASS, 1 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related/batch-inspector/surefire/testng-results.xml).

- `BatchInspectorApiTest.productionBatchExposesDateRangeAndOneTechMap` — тест, `java.lang.RuntimeException`.

### defect-excel-export

Maven завершився з кодом 1. TestNG результатів немає. [Лог](../../../target/tm-mo-related/defect-excel-export/maven.log).

### defects

39 PASS, 18 FAIL, 1 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related/defects/surefire/testng-results.xml).

- `DefectTest.testCreateProductionDefectPartial` — тест, `java.lang.RuntimeException`.
- `DefectTest.testEditProductionDefectReduceAmount` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotDefectProductionBatchInTransit` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotDefectShippedProductionBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testProductionDefectDateWindow` — тест, `java.lang.RuntimeException`.
- `DefectTest.testStorageDefectExplicitProducedBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCancelProductionDefectRestoresProducedBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCreateProductionDefectWholeBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotReduceProductionBelowDefectAmount` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotEditProductionIntoDefectConsumedPortion` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotDefectPartiallyUsedProductionBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testReturnFromUnitDefectConsumesReturnedBatch` — тест, `java.lang.AssertionError`.
- `DefectTest.testCannotCreateProductionDefectOnShippedBatch` — тест, `java.lang.RuntimeException`.
- `DefectTest.testCannotDefectRelocationBatchUsedInNonSeriesProduction` — тест, `java.lang.RuntimeException`.
- `DefectUITest.testUiBlocksDefectOnRelocationBatchUsedInNonSeriesProduction` — тест, `java.lang.RuntimeException`.
- `DefectExcelExportUiTest.exportsChangedAndClearedFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsIntersectionOfAllFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsSingleAndMultipleTypes` — тест, `com.microsoft.playwright.PlaywrightException`.

### framework

157 PASS, 0 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related/framework/testng-results.xml).


### global-plans

Дубль зупинено до підготовки тестів. Результат наведено в прогоні глобальних та локальних планів.

### manual-input-batches

18 PASS, 12 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related/manual-input-batches/surefire/testng-results.xml).

- `ManualInputBatchAccountingUiTest.warehouseDefectPicksUnknownBatchInUiHappyPath` — тест, `java.util.NoSuchElementException`.
- `ManualInputBatchAccountingUiTest.nonSeriesProductionPicksRawBatchInUiHappyPath` — тест, `com.microsoft.playwright.TimeoutError`.
- `ManualInputBatchAccountingApiTest.serialProductionRequiresAndConsumesSelectedRawBatch` — тест, `java.lang.AssertionError`.
- `ManualInputBatchAccountingApiTest.nonSeriesProductionRequiresAndConsumesSelectedRawBatch` — тест, `java.lang.AssertionError`.
- `ManualInputBatchAccountingApiTest.warehouseDefectSelectsOnlyExistingUnknownBatch` — тест, `java.util.NoSuchElementException`.
- `ManualInputBatchAccountingApiTest.mixedManualAndFifoInputsStayAtomic` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.separateManualResourcesCanEachUseTheirOwnBatch` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.staleBatchSelectionCannotOverdraw` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.fifoManualFifoSwitchPreservesEarlierBatchDebits` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.repeatedBatchNumberKeepsStableUuidAndDebitsIt` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.nonSeriesEditMovesDebitToNewBatchOnceAndRejectsInvalidEdit` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.manualBatchKeepsFractionAndRejectsExhaustedSelection` — тест, `org.opentest4j.AssertionFailedError`.

### production

181 PASS, 53 FAIL, 31 SKIP. Збоїв конфігурації: 6. [TestNG](../../../target/tm-mo-related/production/surefire/testng-results.xml).

- `AnalyticsAuditApiTest.productionAnalyticSummary` — тест, `java.lang.AssertionError`.
- `AnalyticsAuditApiTest.orderAnalyticSummary` — тест, `java.lang.AssertionError`.
- `ProductionRawBatchValidationApiTest.amountAndDateEditPreservesRawBatch` — тест, `java.lang.NullPointerException`.
- `ProductionBatchRecipeConsistencyTest.differentTechMapIsRejectedWithoutStockSideEffects` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyTest.differentAlternativeInOneGroupIsRejected` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyTest.differentAlternativesInTwoGroupsAreAllReported` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyTest.differentVersionOfSameMapNamesBothVersions` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyTest.storedBatchNumberCannotBeChangedToOccupiedOrEmptyBatch` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyTest.amountDateAndShiftCanBeEditedWithoutChangingRecipe` — тест, `java.lang.IllegalStateException`.
- `ProductionBatchRecipeConsistencyTest.bulkRequestWithDifferentRecipesIsRejectedAtomically` — тест, `java.lang.AssertionError`.
- `ShiftCrudApiTest.adminCanCreateUpdateDeleteShift` — тест, `java.lang.AssertionError`.
- `ShiftCrudApiTest.outsiderCannotCreateShiftOnOwner1` — тест, `java.lang.AssertionError`.
- `PlanAnalyticsUiTest.planAnalyticsPageShowsMonthAndThreeMonthProductFigures` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUiTest.totalsDoNotAddDifferentMeasurementUnits` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUiTest.supplierOptionsSearchAndRepeatedQueryFilterRows` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUiTest.supplierSurvivesPeriodChangeButNotClearReloadOrReopen` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUiTest.supplierAloneDoesNotRequestRowsAndIsAppliedWhenTargetAppears` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUiTest.defaultCategoryCanBeClearedReplacedAndRestoredOnReopen` — тест, `com.microsoft.playwright.TimeoutError`.
- `OperationHistoryCardsVisibilityUiTest.crewReaderLocationOwnerSeesPermittedCards` — тест, `org.opentest4j.AssertionFailedError`.
- `OperationHistoryCardsVisibilityUiTest.ownerSeesDefectAndProductionCards` — тест, `org.opentest4j.AssertionFailedError`.
- `OperationHistoryUiTest.nspQtyGreaterThanOneUsesTotalInHistory` — тест, `java.lang.RuntimeException`.
- `OperationHistoryUiTest.nspInProgressUsageShownInHistory` — тест, `java.lang.RuntimeException`.
- `OperationHistoryUiTest.nspDoneUsageShownInHistory` — тест, `java.lang.RuntimeException`.
- `OperationHistoryUiTest.nspUsedResourceAppearsInHistoryTable` — тест, `java.lang.RuntimeException`.
- `ProductionEmptyInputsUiTest.blankRequiredFieldsPreventSubmission` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionEmptyInputsUiTest.blankRequiredFieldsPreventSubmission` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionEmptyInputsUiTest.missingRawBatchPreventsSubmission` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionAlternativeBatchUiTest.twoOpenFormsSaveDifferentRecipesConcurrently` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionBatchRecipeConsistencyUiTest.nonEmptyBatchAutofillsAndLocksRecipe` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionBatchRecipeConsistencyUiTest.defaultBatchNumberIncludesSelectedProduct` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyUiTest.changingDateRegeneratesBatchNumber` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionBatchRecipeConsistencyUiTest.changingLocationPreservesManualBatchNumber` — тест, `java.lang.AssertionError`.
- `ProductionBatchRecipeConsistencyUiTest.switchingTechMapsReplacesSuffixWithoutAccumulation` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionBatchRecipeConsistencyUiTest.twoTechMapsOnSameDayPersistSeparateBatches` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionBatchRecipeConsistencyUiTest.singleTechMapAndProductChangeKeepCorrectNumber` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionGroupsUiTest.locationCheckboxPersistsAndGroupIsNotADestination` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByProductUiMatchesApi` — тест, `java.lang.IllegalStateException`.
- `ProductionJournalFilterUITest.filterByStartDateUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByEndDateUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByDateRangeUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByCategoryUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByProductAndDateRangeUiMatchesApi` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionJournalFilterUITest.filterByProductAndCategoryUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionJournalFilterUITest.filterByProductDateRangeAndCategoryUiMatchesApi` — тест, `com.microsoft.playwright.TimeoutError`.
- `CoverageGapUiSmokeTest.employeesTabOpens` — тест, `com.microsoft.playwright.TimeoutError`.
- `CoverageGapUiSmokeTest.pricesTabOpens` — тест, `com.microsoft.playwright.TimeoutError`.
- `CoverageGapUiSmokeTest.equipmentCategoriesTabOpens` — тест, `java.lang.AssertionError`.
- `CoverageGapUiSmokeTest.productionAnalyticsTabOpens` — тест, `java.lang.AssertionError`.
- `CoverageGapUiSmokeTest.dailyReportTabOpens` — тест, `java.lang.AssertionError`.
- `CoverageGapUiSmokeTest.ordersAnalyticsTabOpens` — тест, `com.microsoft.playwright.TimeoutError`.
- `CoverageGapUiSmokeTest.auditLogOpens` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionAnalyticsUiTest.baseTestClassSetup` — конфігурація, `java.lang.RuntimeException`.
- `ProductionRawBatchValidationUiTest.conflictingRawBatchIsRejectedWithoutChangingData` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionRawBatchValidationUiTest.cleanupRecords` — конфігурація, `java.lang.AssertionError`.
- `ProductionRawBatchValidationUiTest.cleanupRecords` — конфігурація, `java.lang.AssertionError`.
- `ProductionRawBatchValidationUiTest.cleanupRecords` — конфігурація, `java.lang.AssertionError`.
- `ProductionRawBatchValidationUiTest.cleanupRecords` — конфігурація, `java.lang.AssertionError`.
- `ProductionRawBatchValidationUiTest.cleanupFixture` — конфігурація, `java.lang.AssertionError`.
- `ProductionUITest.productionJournalPageSmokeTest` — тест, `java.lang.IllegalStateException`.

### technological-maps

81 PASS, 69 FAIL, 17 SKIP. Збоїв конфігурації: 3. [TestNG](../../../target/tm-mo-related/technological-maps/testng-results.xml).

- `TechnologicalMapAlternativeGroupsTest.setupAlternativeGroupsTest` — конфігурація, `javax.net.ssl.SSLHandshakeException`.
- `TechnologicalMapHashtagApiTest.techMapNotesWithoutHashClearsNotes` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagApiTest.tagFilterStatisticsAndCatalog` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagApiTest.spaceInsideTagParsesFirstTokenOnly` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagApiTest.manualTagIsolatesMaps` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagApiTest.multiTagFilterUsesOrSemantics` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagApiTest.cyrillicTagIsFilterable` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCannotDeactivateSoleTechMapWhenProductInActivePlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCannotDeactivateSoleTechMapWhenProductInActivePlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCannotDeactivateSoleTechMapWhenProductInFuturePlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCannotDeactivateSoleTechMapWhenProductInFuturePlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateWhenOtherActiveTechMapExists` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateWhenOtherActiveTechMapExists` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateWhenProductOnlyInPastPlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateWhenProductOnlyInPastPlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateSoleTechMapWhenNoPlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapDeactivationPlanGuardTest.testCanDeactivateSoleTechMapWhenNoPlan` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHierarchyApiTest.setupHierarchyTechMaps` — конфігурація, `com.microsoft.playwright.PlaywrightException`.
- `TechnologicalMapTest.testOwner1CreatesTechMapWhenEditAllowed` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapTest.testOwner1CanCloneTechMapWhenEditAllowed` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapTest.testOwner1CanUpdateTechMapWhenEditAllowed` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapResourceCalculatorApiTest.foreignRootMapNotFoundAndOwnMapIsolated` — тест, `org.opentest4j.AssertionFailedError`.
- `TechnologicalMapResourceCalculatorApiTest.parentStorageCalculatesChildRootMap` — тест, `java.lang.IllegalStateException`.
- `TechnologicalMapResourceCalculatorApiTest.threeLevelExplosionScaledByAmount` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.productExcludedAndSiblingMapIsolated` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.disassembleMapIsNotProducer` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.alternativeGroupUsesDefaultOnly` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.resourceCycleStopsRecursion` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.nonPositiveAmountRejected` — тест, `org.opentest4j.AssertionFailedError`.
- `TechnologicalMapResourceCalculatorApiTest.severalProducersRequireChoice` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.chosenTechMapExpandsBranch` — тест, `java.lang.RuntimeException`.
- `TechnologicalMapResourceCalculatorApiTest.inactiveProducerIsNotExploded` — тест, `java.lang.RuntimeException`.
- `ResourceCalculatorUiTest.summaryTabShowsLeafResources` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapHashtagUITest.editTechMapNotesOnListUi` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagUITest.tagFilterBadgeFiltersList` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapHashtagUITest.spaceInsideTagShowsFirstTokenOnly` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapWorkspaceActionsUiTest.cloneAfterSwitchingToSuggestedLocationPreservesSource` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapWorkspaceActionsUiTest.editAfterSwitchingToSuggestedLocationCreatesNewVersion` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapWorkspaceActionsUiTest.unavailableActionShowsLocationHintAndReturnsToList` — тест, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapWorkspaceActionsUiTest.unavailableActionShowsLocationHintAndReturnsToList` — тест, `java.lang.NoClassDefFoundError`.
- `TechMapGraphUiTest.alternativeGroupColorsMatchLegend` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapGraphUiTest.defaultAlternativeGraphExpandsNestedRecipe` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapGraphUiTest.everyListedMapHasGraphAction` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapGraphUiTest.terminalResourceAndDifferentRootStayIsolated` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapGraphUiTest.versionsGraphShowsRecursiveNodesAndEdges` — тест, `org.opentest4j.AssertionFailedError`.
- `ProductionAlternativeInputsUITest.testDefaultAlternativePreselectedInWizard` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionAlternativeInputsUITest.testSwitchNonDefaultAlternativeAndSubmit` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionAlternativeInputsUITest.testSubmitDisabledWhenAlternativeUnselected` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionAlternativeInputsUITest.testGroupsOnlySwitchNonDefaultEnablesSubmitWhenDefaultStockZero` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProductionAlternativeInputsUITest.testOverlapSwitchNonDefaultClearsPrimaryStockError` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapPdfUiTest.listAttachmentsPopupDownloadsOnlySelectedMapFiles` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapPdfUiTest.qualityDepartmentCanUploadThroughUi` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapPdfUiTest.uploadAndDownloadThroughVersionsScreen` — тест, `org.opentest4j.AssertionFailedError`.
- `TechnologicalMapHierarchyUITest.baseTestClassSetup` — конфігурація, `java.lang.NoClassDefFoundError`.
- `TechnologicalMapAlternativeGroupsUITest.testCreateTechMapWithAlternativeGroupViaUi` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapAlternativeGroupsUITest.testCreateTechMapWithSwitchedDefaultViaUi` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapAlternativeGroupsUITest.testUpdateTechMapSwapsDefaultViaUi` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapAlternativeGroupsUITest.testListShowsInterchangeableColumnForAltGroup` — тест, `java.lang.IllegalStateException`.
- `TechnologicalMapAlternativeGroupsUITest.testCreateRejectsInputInAlternativeGroup` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCukrarniaEditUiTest.cancelHasNoSideEffects` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCukrarniaEditUiTest.invalidAmountKeepsFormAndOriginal` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCukrarniaEditUiTest.ownLocationEditingStillWorks` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCukrarniaEditUiTest.renameWithoutLeavingCukrarnia` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCukrarniaEditUiTest.structuralEditWithoutLeavingCukrarnia` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapSearchUITest.searchTechMapsByAlternativeGroupIngredient` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechnologicalMapSearchUITest.searchTechMapsByAlternativeGroupIngredient` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.
- `TechMapCategoryFilterUiTest.multipleSelectionToggleAndClear` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCategoryFilterUiTest.parentSelectsSubtreeAndChildCanBeRemoved` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCategoryFilterUiTest.searchIntersectionAndEmptyState` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCategoryFilterUiTest.selectionSurvivesReloadNavigationAndResetsPage` — тест, `com.microsoft.playwright.TimeoutError`.
- `TechMapCategoryFilterUiTest.singleCategoryFiltersOutput` — тест, `org.opentest4j.AssertionFailedError`.
- `TechMapCategoryFilterUiTest.singleCategoryFiltersOutput` — тест, `org.opentest4j.AssertionFailedError`.

## Відстеження, склад і плани

### assembly-readiness-techmaps

3 PASS, 7 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related-parallel/assembly-readiness-techmaps/surefire/testng-results.xml).

- `AssemblyReadinessComponentTechMapsApiTest.testActiveProductionProducerMapLinkedOnComponent` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testNoProducerMapsWhenComponentHasNone` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testInactiveProducerMapExcluded` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testDisassembleProducerMapExcluded` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testMultipleProducerMapsReturned` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testApiReturnsProducerMapsFromAllStorages` — тест, `java.lang.AssertionError`.
- `AssemblyReadinessComponentTechMapsApiTest.testProducerLinkedOnlyToMatchingOutputComponent` — тест, `java.lang.AssertionError`.

### commercial-document-required-fields

0 PASS, 0 FAIL, 25 SKIP. Збоїв конфігурації: 6. [TestNG](../../../target/tm-mo-related-parallel/commercial-document-required-fields/surefire/testng-results.xml).

- `CommercialDocumentRequiredFieldsUiTest.prepareLedger` — конфігурація, `org.opentest4j.AssertionFailedError`.
- `CommercialDocumentRequiredFieldsUiTest.openForm` — конфігурація, `com.microsoft.playwright.TimeoutError`.
- `CommercialDocumentRequiredFieldsUiTest.openForm` — конфігурація, `com.microsoft.playwright.TimeoutError`.
- `CommercialDocumentRequiredFieldsUiTest.openForm` — конфігурація, `com.microsoft.playwright.TimeoutError`.
- `CommercialDocumentRequiredFieldsUiTest.openForm` — конфігурація, `com.microsoft.playwright.TimeoutError`.
- `CommercialDocumentRequiredFieldsApiTest.prepareLedger` — конфігурація, `org.opentest4j.AssertionFailedError`.

### plan-analytics-usage-split

11 PASS, 7 FAIL, 3 SKIP. Збоїв конфігурації: 1. [TestNG](../../../target/tm-mo-related-parallel/plan-analytics-usage-split/surefire/testng-results.xml).

- `PlanAnalyticsUiTest.totalsDoNotAddDifferentMeasurementUnits` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUsageSplitApiTest.periodZeroUsageEmptySelectionAndAnonymousAccess` — тест, `org.opentest4j.AssertionFailedError`.
- `PlanAnalyticsUsageSplitApiTest.selectionPaginationAndSortingPreserveSplit` — тест, `org.opentest4j.AssertionFailedError`.
- `PlanAnalyticsExcelExportApiTest.prepareReadOnlySelection` — конфігурація, `org.opentest4j.AssertionFailedError`.
- `PlanAnalyticsExcelExportApiTest.exportMatchesFilteredRows` — тест, `java.lang.RuntimeException`.
- `PlanAnalyticsExcelExportUiTest.downloadedWorkbookMatchesUiFiltersAndAllPages` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsExcelExportUiTest.exportIsUnavailableWithoutSelection` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanAnalyticsUsageSplitUiTest.controlledUsageValuesRenderWithoutMixing` — тест, `com.microsoft.playwright.TimeoutError`.

### plan-needed-resources

33 PASS, 2 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related-parallel/plan-needed-resources/surefire/testng-results.xml).

- `PlanNeededResourcesUiTest.categoryFilterHidesOtherRows` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanNeededResourcesUiTest.includeProducedCheckbox` — тест, `java.lang.AssertionError`.

### resource-viewer

48 PASS, 7 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related-parallel/resource-viewer/surefire/testng-results.xml).

- `ResourceViewerBomApiTest.testBomUsesHierarchyBoundaryRegardlessOfLocationCapabilities` — тест, `java.lang.AssertionError`.
- `ResourceViewerBomApiTest.testMixedProducedAndExternalProductUseIndependentAlgorithms` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.
- `ResourceViewerBomApiTest.testInventoryCreatedProductFallsBackToHistoricalTechMap` — тест, `java.lang.AssertionError`.
- `ResourceViewerBomApiTest.testRecipeCycleDoesNotInfiniteExpand` — тест, `org.opentest4j.AssertionFailedError`.
- `ResourceAutocompleteUiTest.resourceAutocompleteRespectsCategoryFilterOnRelocationViewer` — тест, `com.microsoft.playwright.TimeoutError`.
- `ResourceViewerUiTest.receiverTreeCombinesGroupAndStorage` — тест, `org.opentest4j.AssertionFailedError`.
- `ResourceViewerUiTest.legacyReceiverFiltersMigrateToTree` — тест, `org.opentest4j.AssertionFailedError`.

### unit-analytics

5 PASS, 2 FAIL, 3 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-related-parallel/unit-analytics/surefire/testng-results.xml).

- `UnitAnalyticsUiTest.monthlyTabAllLocationsScopedToOwnerTree` — тест, `java.lang.AssertionError`.
- `UnitAnalyticsUiTest.byResourceTabAllLocationsScopedToOwnerTree` — тест, `java.lang.AssertionError`.

## Ретести виробничих suite

### defect-excel-export

8 PASS, 3 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-retest-suites/defect-excel-export/surefire/testng-results.xml).

- `DefectExcelExportUiTest.exportsChangedAndClearedFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsIntersectionOfAllFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsSingleAndMultipleTypes` — тест, `com.microsoft.playwright.PlaywrightException`.

### defects

51 PASS, 6 FAIL, 1 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-retest-suites/defects/surefire/testng-results.xml).

- `DefectTest.testReturnFromUnitDefectConsumesReturnedBatch` — тест, `java.lang.AssertionError`.
- `DefectTest.testCannotDefectRelocationBatchUsedInNonSeriesProduction` — тест, `java.lang.RuntimeException`.
- `DefectUITest.testUiBlocksDefectOnRelocationBatchUsedInNonSeriesProduction` — тест, `java.lang.RuntimeException`.
- `DefectExcelExportUiTest.exportsChangedAndClearedFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsIntersectionOfAllFilters` — тест, `com.microsoft.playwright.PlaywrightException`.
- `DefectExcelExportUiTest.exportsSingleAndMultipleTypes` — тест, `com.microsoft.playwright.PlaywrightException`.

### manual-input-batches

24 PASS, 6 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-retest-suites/manual-input-batches/surefire/testng-results.xml).

- `ManualInputBatchAccountingUiTest.warehouseDefectPicksUnknownBatchInUiHappyPath` — тест, `java.util.NoSuchElementException`.
- `ManualInputBatchAccountingUiTest.nonSeriesProductionPicksRawBatchInUiHappyPath` — тест, `com.microsoft.playwright.TimeoutError`.
- `ManualInputBatchAccountingApiTest.nonSeriesProductionRequiresAndConsumesSelectedRawBatch` — тест, `java.lang.AssertionError`.
- `ManualInputBatchAccountingApiTest.warehouseDefectSelectsOnlyExistingUnknownBatch` — тест, `java.util.NoSuchElementException`.
- `ManualInputBatchAccountingApiTest.nonSeriesEditMovesDebitToNewBatchOnceAndRejectsInvalidEdit` — тест, `org.opentest4j.AssertionFailedError`.
- `ManualInputBatchAccountingApiTest.manualBatchKeepsFractionAndRejectsExhaustedSelection` — тест, `org.opentest4j.AssertionFailedError`.

## Суміжні виробничі потоки

### framework

159 PASS, 0 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-adjacent-suites/framework/surefire/testng-results.xml).


### inventory-production-stock

11 PASS, 3 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-adjacent-suites/inventory-production-stock/surefire/testng-results.xml).

- `InventoryBatchTechMapApiTest.batchesExposeTechMapAndChooseLatestProductionForAmbiguousBatch` — тест, `java.lang.IllegalStateException`.
- `InventoryBatchTechMapUiTest.batchDialogShowsTechMapColumnLongNameAndDash` — тест, `org.opentest4j.AssertionFailedError`.
- `InventoryStockApiTest.tagFilterTwoTagsUsesOrNotAnd` — тест, `org.opentest4j.AssertionFailedError`.

### non-series-production

64 PASS, 20 FAIL, 10 SKIP. Збоїв конфігурації: 2. [TestNG](../../../target/tm-mo-adjacent-suites/non-series-production/surefire/testng-results.xml).

- `NonSeriesHistoryCommentApiTest.doneDescriptionAppearsOnEveryUsedResource` — тест, `java.lang.AssertionError`.
- `NonSeriesHistoryCommentApiTest.editingAndClearingDescriptionPreservesUsageAndSibling` — тест, `java.lang.AssertionError`.
- `NonSeriesHistoryCommentApiTest.inProgressDescriptionAppearsOnEveryUsedResource` — тест, `java.lang.AssertionError`.
- `NonSeriesResourceFilterApiTest.prepareFilterData` — конфігурація, `java.lang.RuntimeException`.
- `NonSeriesProductionTest.testCreateOneUnitDeductsStockCorrectly` — тест, `org.opentest4j.AssertionFailedError`.
- `NonSeriesProductionTest.testCreateTwoUnitsDeductsStockCorrectly` — тест, `org.opentest4j.AssertionFailedError`.
- `NonSeriesProductionTest.testTotalAmountMatchesFilteredListSum` — тест, `java.lang.RuntimeException`.
- `NonSeriesProductionTest.testDeleteInProgressRestoresStockToWarehouse` — тест, `java.lang.RuntimeException`.
- `NonSeriesProductionTest.testDeleteDoneWithinTwoDaysRestoresStock` — тест, `java.lang.RuntimeException`.
- `NonSeriesProductionTest.testTransitionInProgressToDoneWithZeroStock` — тест, `java.lang.RuntimeException`.
- `NonSeriesProductionTest.testOwnerCannotMutateDoneOlderThanTwoDaysButAdminCan` — тест, `org.opentest4j.AssertionFailedError`.
- `NonSeriesProductionTest.testOwnerCanEditInProgressOlderThanTwoDays` — тест, `org.opentest4j.AssertionFailedError`.
- `NonSeriesAdjacentApiTest.resourceKindFiltersSeparateNonSeriesAndRegularProducts` — тест, `java.lang.AssertionError`.
- `NonSeriesProductionUITest.displayedTotalVolumeMatchesApiWithFilters` — тест, `java.lang.RuntimeException`.
- `NonSeriesProductionUITest.createTwoUnitsWithMajorStockConsumptionAndComplete` — тест, `com.microsoft.playwright.TimeoutError`.
- `NonSeriesProductionUITest.createWithoutResourcesLeavesStockUnchanged` — тест, `com.microsoft.playwright.TimeoutError`.
- `NonSeriesProductionUITest.createAndCompleteNonSeriesProduction` — тест, `com.microsoft.playwright.TimeoutError`.
- `NonSeriesResourceFilterUiTest.prepareFilterData` — конфігурація, `java.lang.RuntimeException`.
- `NonSeriesHistoryCommentUiTest.descriptionSurvivesReloadAndUsedCardFilter` — тест, `java.lang.AssertionError`.
- `NonSeriesHistoryCommentUiTest.emptyAndEditedDoneDescriptionAreRenderedAsText` — тест, `java.lang.AssertionError`.
- `NonSeriesTransferUiTest.editingNonSeriesSendKeepsSelectedRowAcrossKindToggle` — тест, `com.microsoft.playwright.TimeoutError`.
- `NonSeriesTransferUiTest.nonSeriesCheckboxOffersProductAndSendsItsBatch` — тест, `com.microsoft.playwright.TimeoutError`.

### project-production

28 PASS, 5 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-adjacent-suites/project-production/surefire/testng-results.xml).

- `ProjectProductionModificationTest.equipmentCannotBeChangedInExistingModification` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.
- `ProjectProductionModificationTest.categoryAndModelCannotBeChangedInExistingModification` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.
- `ProjectProductionUITest.modificationClassificationAndEquipmentAreReadOnly` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.
- `ProjectProductionHistoryUiTest.resourceUsedByModificationAppearsInHistory` — тест, `com.microsoft.playwright.TimeoutError`.
- `ProjectProductionHistoryUiTest.usedResourceAndProducedEquipmentAppearInHistory` — тест, `org.assertj.core.error.AssertJMultipleFailuresError`.

## Глобальні та локальні плани

### global-plans

94 PASS, 5 FAIL, 5 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-plan-suites/global-plans/surefire/testng-results.xml).

- `GlobalPlanTechMapDeactivationGuardTest.testCanRegenerateSameGlobalPlanAfterStructuralTechMapEdit` — тест, `java.lang.AssertionError`.
- `GlobalPlanGenerationApiTest.testGenerateReplacesExistingPlanForMonth` — тест, `java.lang.AssertionError`.
- `GlobalPlanHistoricalTechMapUiTest.historicalSnapshotThenNewMapWizardSucceeds` — тест, `java.lang.IllegalStateException`.
- `GlobalPlanDeleteUiTest.deleteGlobalPlanFromListKeepsLocationPlans` — тест, `com.microsoft.playwright.TimeoutError`.
- `GlobalPlanPivotUiTest.categoryFilterControlsPivotRows` — тест, `com.microsoft.playwright.TimeoutError`.

### plan-execution-favourites

6 PASS, 0 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-plan-suites/plan-execution-favourites/surefire/testng-results.xml).


### plan-execution-improvement

11 PASS, 3 FAIL, 0 SKIP. Збоїв конфігурації: 0. [TestNG](../../../target/tm-mo-plan-suites/plan-execution-improvement/surefire/testng-results.xml).

- `PlanExecutionImprovementUiTest.categoryMultiselectCombinesWithOtherFilters` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanExecutionImprovementUiTest.exportUsesCurrentVisibleRows` — тест, `com.microsoft.playwright.TimeoutError`.
- `PlanExecutionImprovementUiTest.parentCategoryUsesExactMatchOnExecutionPage` — тест, `com.microsoft.playwright.TimeoutError`.

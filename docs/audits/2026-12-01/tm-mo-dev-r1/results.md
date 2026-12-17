# CPMA-568. Результати TestNG і докази Allure

## `tech-map-multi-output`

30 PASS, 0 FAIL, 0 SKIP. Конфігурація має 0 FAIL і 0 SKIP. [TestNG](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/surefire/testng-results.xml).

Allure teardown містить 30/30 підтверджень прибирання фікстури без помилок. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/).

- `TC-MFG-ADJ-API-001` → `saveAndEditActualScrap` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/48a32db9-7d43-4e1c-a71c-f97bde870e6e-result.json).
- `TC-MFG-ADJ-API-002` → `validateActualScrapAndAcceptZero` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/67c2483c-d714-46d7-af9e-82afe45f6c31-result.json).
- `TC-MFG-ADJ-API-003` → `fixedScrapAndLocationPermissions` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/aa0f977a-1e73-456e-b031-efde0f75e091-result.json).
- `TC-MFG-ADJ-API-004` → `concurrentActualScrapStaysWithItsProduction` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/e858ce56-870b-46f5-ab58-9b172f897451-result.json) · [часові інтервали](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/1f0e5c14-4ca7-494b-8332-025fc141c4d7-attachment.txt) · [часові інтервали](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/8a302edf-338c-4856-8056-eb67e522ba63-attachment.txt).
- `TC-MFG-ADJ-UI-001` → `enterActualScrapInManufacturingForms` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/ce518434-6b80-4b23-8c96-474470fae7d0-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/06eb68d8-fea9-46cb-92aa-03151bb25ef0-attachment.png).
- `TC-TM-MO-API-001` → `persistAndVersionBothOutputs` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/bd05d7bb-b934-4e89-9cfa-712bb2a5f3b3-result.json).
- `TC-TM-MO-API-002` → `rejectCyclesThroughSecondOutput` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/2ce2bf13-16a3-4168-905c-522f19d39c24-result.json).
- `TC-TM-MO-API-003` → `manufactureBothOutputsAndReverseStock` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/2670be16-f713-4fab-9d1f-e817c25a3654-result.json).
- `TC-TM-MO-API-004` → `invalidOutputSetsAreAtomic` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/ca086414-6495-4542-afb5-4cc2376d156a-result.json).
- `TC-TM-MO-API-005` → `concurrentCompatibleProductionKeepsBothOutputs` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/3a66e25e-fa71-47ca-ab44-b99345851057-result.json) · [часові інтервали](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/647aa946-6995-4d79-9021-4fe5282a241b-attachment.txt) · [часові інтервали](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/76229fdb-145a-4c6e-8ae2-1af9b200b840-attachment.txt).
- `TC-TM-MO-API-006` → `foreignLocationWriteIsForbidden` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/42816592-c7f7-4462-ae56-7cdd0bd6ff70-result.json).
- `TC-TM-MO-API-007` → `editRunsKeepsBothBatchIdentities` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/6f429ce8-6510-4206-8aa1-d692e849c118-result.json).
- `TC-TM-MO-API-008` → `defectUsesSelectedOutputBatchOnly` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/f7777bc1-b7e0-4038-b499-ecfa6fc88ae1-result.json).
- `TC-TM-MO-API-009` → `bothOutputsAppearInProductionAnalytics` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/9be87fd1-1d49-4651-b5bf-0974cf92207c-result.json).
- `TC-TM-MO-API-010` → `dailyReportIncludesBothOutputsAndStock` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/08eaa0b2-d1b8-4c5f-ac58-12cd4b194489-result.json).
- `TC-TM-MO-API-011` → `productionWorkbookIncludesBothOutputsAndSingleRawDebit` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/cf16c533-ed6c-46c2-9617-0ecc59b09838-result.json).
- `TC-TM-MO-API-012` → `tenOutputWeightsSurviveReorderAndEdit` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/99476ff5-07f4-4394-939b-e675e06b8e30-result.json).
- `TC-TM-MO-API-013` → `tenthOutputAndSummedWeightValidationAreAtomic` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/198b0593-210d-4c8b-81f4-d3fd135f8619-result.json).
- `TC-TM-MO-API-014` → `manufactureTenWeightedOutputsAndReverseStock` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/8feff2e7-d938-408c-808a-0174a8e3dfe0-result.json).
- `TC-TM-MO-API-015` → `tenOutputWeightBalanceUsesEachQuantity` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/679c6371-9262-462a-b186-12d37c34a910-result.json).
- `TC-TM-MO-API-016` → `tenOutputUnitWeightsAreNotDividedByQuantities` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/20a6eed2-44e6-417b-b371-5e016b8e114d-result.json).
- `TC-TM-MO-UI-001` → `createAndReopenTwoOutputs` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/7e6bb535-3d19-4e85-943c-fb85b4c79660-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/293ad214-bd04-4917-a5a4-716949222b0e-attachment.png).
- `TC-TM-MO-UI-002` → `createProductionWithTwoOutputBatches` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/023cfb78-f266-40db-8a05-13e31b55d1dd-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/c064c4b8-6610-44b7-a7b8-df4dad2ca8ca-attachment.png).
- `TC-TM-MO-UI-003` → `editProductionKeepsBothOutputBatches` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/f5cb6e6e-43f9-49f2-9c68-40bf68e9c192-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/924b10ed-85bd-44f4-8a11-d0a91a217fe4-attachment.png).
- `TC-TM-MO-UI-004` → `createDefectForEachOutputInForm` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/5e7037c7-6bda-468e-95d8-229696fefbd4-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/10ae5f5c-03a9-4cbd-a8b7-736cda61faf1-attachment.png).
- `TC-TM-MO-UI-005` → `analyticsShowsBothProductsAndSingleInput` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/26757461-0eca-4c9d-a8b6-36eef0b40b11-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/43dbbee5-0ba5-45e7-8bfb-fd3b6ebd3868-attachment.png).
- `TC-TM-MO-UI-006` → `downloadMultiOutputWorkbookFromUi` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/4e03bf1d-4a7c-4c01-9c87-d2777d67443a-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/7e294566-d544-4b33-b585-e3b7efab594e-attachment.png).
- `TC-TM-MO-UI-007` → `dailyReportPageShowsBothOutputsAndStock` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/1ef47b83-14d8-470b-8742-97f7ef3dcdac-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/ece91fd1-fb0d-4e72-abb8-42796fde17de-attachment.png).
- `TC-TM-MO-UI-008` → `createAndReopenTenDifferentOutputWeights` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/263302d3-9011-4271-8283-b5df937b007a-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/b8a3645d-6323-4b08-8108-238cf7013f30-attachment.png).
- `TC-TM-MO-UI-009` → `tenOutputFormBalanceUsesPerItemWeightsAndAmounts` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/7280bc62-08d1-440c-b57b-c61a85861c54-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-multi-output/allure/0157d9fd-a1f6-44ec-a94a-342606083185-attachment.png).

## `tech-map-adjacent`

12 PASS, 1 FAIL, 0 SKIP. Конфігурація має 0 FAIL і 0 SKIP. [TestNG](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/surefire/testng-results.xml).

Allure teardown містить 13/13 підтверджень прибирання фікстури без помилок. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/).

- `TC-TM-ADJ-API-001` → `threeOutputsRemainLinkedToTheirResourcesWhenReordered` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/9bc7be7f-bf11-42db-bbb3-f6d66691d802-result.json).
- `TC-TM-ADJ-API-002` → `readDeletedProductionReturnsControlledClientError` → **FAIL**. [Видалений запис повертає 4xx. id=17223 storage=14488] Expecting actual: 500 to be between: [400, 499] [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/ca260c5c-924d-4fc8-81ad-586767525777-result.json).
- `TC-TM-ADJ-API-003` → `localPlanSharesRunsAndCreditsBothProducedAmounts` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/bd2aa99f-5181-48b2-af26-6fba39078b89-result.json).
- `TC-TM-ADJ-API-004` → `singleOutputMapPreservesProductionLifecycle` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/5a054728-1334-429b-8083-358f70cb2cf3-result.json).
- `TC-TM-ADJ-API-005` → `globalPlanGeneratesBothOutputsWithOneRawRequirement` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/057368c0-9ca8-4491-aa6e-2f016987684b-result.json).
- `TC-TM-ADJ-API-006` → `bothProducedBatchesStayDistinctInPendingTransfers` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/f4ea2c54-6fde-4132-aae3-cef95bc1d084-result.json).
- `TC-TM-ADJ-API-007` → `resourceCalculatorExpandsSecondOutputUsingItsOwnRate` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/36593272-9c36-4904-aa07-61a80769c908-result.json).
- `TC-TM-ADJ-UI-001` → `operationHistoryShowsEachOutputAndOneInputDebit` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/021626cf-5b49-4e64-a8fd-cfadb9cee3ac-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/21c73acf-01d9-4df2-ae32-30806cd4bce8-attachment.png).
- `TC-TM-ADJ-UI-002` → `singleOutputFormKeepsSingleBatchAndQuantityField` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/bf156486-c842-4db7-b5ad-ddf872fea54d-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/d777ce94-bdeb-4437-b6a1-f4ffc1b02bee-attachment.png).
- `TC-TM-ADJ-UI-003` → `planningResourceShowsFinalMapsThroughSecondOutput` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/3d5ae9bc-7cf7-4ebe-a838-3854c801521d-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/14127309-b6a1-42d7-b542-6cdeec657ddd-attachment.png).
- `TC-TM-ADJ-UI-004` → `singleOutputFormWithTwoUnitsPerRunUsesRuns` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/dac23e4b-be4f-4cd7-abac-b7d84e5eadf1-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/79a9a67f-7282-4232-8dcd-2dbe4134b442-attachment.png).
- `TC-TM-ADJ-UI-005` → `globalPlanWizardGeneratesBothOutputsFromTheSameMap` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/dffb58e0-c223-4608-aa51-298ee1c175b7-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/859a65fd-c923-435c-a918-5043d9104da2-attachment.png).
- `TC-TM-ADJ-UI-006` → `productionPlanFormSavesAndEditsBothOutputsIndependently` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/dd27b773-2bfc-4810-a70f-b130e71c800b-result.json) · [знімок](../../../../target/tm-mo-dev-20261201-r1/tech-map-adjacent/allure/1dbfefbe-48dc-4a17-8181-f541b07d21a6-attachment.png).

## `cycle-retest`

1 PASS, 0 FAIL, 0 SKIP. Конфігурація має 0 FAIL і 0 SKIP. [TestNG](../../../../target/tm-mo-dev-20261201-r1/cycle-retest/surefire/testng-results.xml).

Allure teardown містить 1/1 підтверджень прибирання фікстури без помилок. [Allure](../../../../target/tm-mo-dev-20261201-r1/cycle-retest/allure/).

- `TC-TM-MO-API-002` → `rejectCyclesThroughSecondOutput` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/cycle-retest/allure/3870140f-ab6f-4243-ab6d-5179811d4c62-result.json).

## `framework-final`

190 PASS, 0 FAIL, 0 SKIP. Конфігурація має 0 FAIL і 0 SKIP. [TestNG](../../../../target/tm-mo-dev-20261201-r1/framework-final/surefire/testng-results.xml).

- `allRunnableErpTestsAreRegisteredInRegressionSuite` → **PASS**. [Allure](../../../../target/tm-mo-dev-20261201-r1/framework-final/allure/3899138c-6918-4401-8ed5-8296ffdbec89-result.json).

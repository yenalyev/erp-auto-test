# cpma-1212-dev-20261201-01

## TestNG

PASSED 28 · FAILED 2 · SKIPPED 0

### Методи

- **PASS** `TC-TM-MO-API-009` `bothOutputsAppearInProductionAnalytics`
- **FAIL** `TC-MFG-ADJ-API-004` `concurrentActualScrapStaysWithItsProduction`

~~~text
Expected size: 2 but was: 1 in:
[17159L]
~~~

- **PASS** `TC-TM-MO-API-005` `concurrentCompatibleProductionKeepsBothOutputs`
- **PASS** `TC-TM-MO-API-010` `dailyReportIncludesBothOutputsAndStock`
- **PASS** `TC-TM-MO-API-008` `defectUsesSelectedOutputBatchOnly`
- **PASS** `TC-TM-MO-API-007` `editRunsKeepsBothBatchIdentities`
- **PASS** `TC-MFG-ADJ-API-003` `fixedScrapAndLocationPermissions`
- **PASS** `TC-TM-MO-API-006` `foreignLocationWriteIsForbidden`
- **PASS** `TC-TM-MO-API-004` `invalidOutputSetsAreAtomic`
- **PASS** `TC-TM-MO-API-003` `manufactureBothOutputsAndReverseStock`
- **PASS** `TC-TM-MO-API-014` `manufactureTenWeightedOutputsAndReverseStock`
- **PASS** `TC-TM-MO-API-001` `persistAndVersionBothOutputs`
- **PASS** `TC-TM-MO-API-011` `productionWorkbookIncludesBothOutputsAndSingleRawDebit`
- **PASS** `TC-TM-MO-API-002` `rejectCyclesThroughSecondOutput`
- **PASS** `TC-MFG-ADJ-API-001` `saveAndEditActualScrap`
- **PASS** `TC-TM-MO-API-016` `tenOutputUnitWeightsAreNotDividedByQuantities`
- **PASS** `TC-TM-MO-API-015` `tenOutputWeightBalanceUsesEachQuantity`
- **PASS** `TC-TM-MO-API-012` `tenOutputWeightsSurviveReorderAndEdit`
- **PASS** `TC-TM-MO-API-013` `tenthOutputAndSummedWeightValidationAreAtomic`
- **PASS** `TC-MFG-ADJ-API-002` `validateActualScrapAndAcceptZero`
- **PASS** `TC-TM-MO-UI-002` `createProductionWithTwoOutputBatches`
- **PASS** `TC-TM-MO-UI-005` `analyticsShowsBothProductsAndSingleInput`
- **PASS** `TC-TM-MO-UI-008` `createAndReopenTenDifferentOutputWeights`
- **PASS** `TC-TM-MO-UI-001` `createAndReopenTwoOutputs`
- **PASS** `TC-TM-MO-UI-004` `createDefectForEachOutputInForm`
- **PASS** `TC-TM-MO-UI-007` `dailyReportPageShowsBothOutputsAndStock`
- **PASS** `TC-TM-MO-UI-006` `downloadMultiOutputWorkbookFromUi`
- **PASS** `TC-TM-MO-UI-003` `editProductionKeepsBothOutputBatches`
- **FAIL** `TC-MFG-ADJ-UI-001` `enterActualScrapInManufacturingForms`

~~~text
Expecting actual:
  400
to be in:
  [200, 204]
~~~

- **PASS** `TC-TM-MO-UI-009` `tenOutputFormBalanceUsesPerItemWeightsAndAmounts`

### Конфігурація та cleanup

TestNG не зафіксував збоїв конфігурації.

## TC-MFG-ADJ-API-001 · Докази

**Збережене виготовлення**

~~~text
{"id":17176,"technologicalMap":{"id":5554,"name":"tm-mo-bd8d6404-pipe-cutting"},"storage":{"id":14280,"name":"tm-mo-bd8d6404-work-loc_1796129747602_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16013,"imagePath":null,"name":"tm-mo-bd8d6404-housing-_1796129751238_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":3.00000,"batchNumber":"tm-mo-bd8d6404-A-actual","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16014,"imagePath":null,"name":"tm-mo-bd8d6404-scrap-_1796129751499_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.18000,"batchNumber":"tm-mo-bd8d6404-B-actual","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16012,"imagePath":null,"name":"tm-mo-bd8d6404-pipe-_1796129750977_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":1.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":1.00000}
~~~

**Збережене виготовлення**

~~~text
{"id":17176,"technologicalMap":{"id":5554,"name":"tm-mo-bd8d6404-pipe-cutting"},"storage":{"id":14280,"name":"tm-mo-bd8d6404-work-loc_1796129747602_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16013,"imagePath":null,"name":"tm-mo-bd8d6404-housing-_1796129751238_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":6.00000,"batchNumber":"tm-mo-bd8d6404-A-actual","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16014,"imagePath":null,"name":"tm-mo-bd8d6404-scrap-_1796129751499_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.18000,"batchNumber":"tm-mo-bd8d6404-B-actual","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16012,"imagePath":null,"name":"tm-mo-bd8d6404-pipe-_1796129750977_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":2.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":2.00000}
~~~

**Збережене виготовлення**

~~~text
{"id":17176,"technologicalMap":{"id":5554,"name":"tm-mo-bd8d6404-pipe-cutting"},"storage":{"id":14280,"name":"tm-mo-bd8d6404-work-loc_1796129747602_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16013,"imagePath":null,"name":"tm-mo-bd8d6404-housing-_1796129751238_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":6.00000,"batchNumber":"tm-mo-bd8d6404-A-actual","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16014,"imagePath":null,"name":"tm-mo-bd8d6404-scrap-_1796129751499_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.32000,"batchNumber":"tm-mo-bd8d6404-B-actual","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16012,"imagePath":null,"name":"tm-mo-bd8d6404-pipe-_1796129750977_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":2.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":2.00000}
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-bd8d6404, failures=[]
~~~

**Owned multi-output fixture**

~~~text
marker=tm-mo-bd8d6404, work=14280, control=14281, resources=[16005, 16007, 16009, 16010, 16011]
~~~

## TC-MFG-ADJ-API-002 · Докази

**Збережене виготовлення**

~~~text
{"id":17184,"technologicalMap":{"id":5570,"name":"tm-mo-99c85929-pipe-cutting"},"storage":{"id":14308,"name":"tm-mo-99c85929-work-loc_1796129856234_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16094,"imagePath":null,"name":"tm-mo-99c85929-housing-_1796129860701_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":3.00000,"batchNumber":"tm-mo-99c85929-A-zero","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16095,"imagePath":null,"name":"tm-mo-99c85929-scrap-_1796129860984_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.00000,"batchNumber":"tm-mo-99c85929-B-zero","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":16093,"imagePath":null,"name":"tm-mo-99c85929-pipe-_1796129860239_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":1.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":1.00000}
~~~

**Owned multi-output fixture**

~~~text
marker=tm-mo-99c85929, work=14308, control=14309, resources=[16086, 16088, 16090, 16091, 16092]
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-99c85929, failures=[]
~~~

## TC-MFG-ADJ-API-003 · Докази

**Збережене виготовлення**

~~~text
{"id":17169,"technologicalMap":{"id":5534,"name":"tm-mo-10638dd3-pipe-cutting"},"storage":{"id":14247,"name":"tm-mo-10638dd3-work-loc_1796129558279_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15954,"imagePath":null,"name":"tm-mo-10638dd3-housing-_1796129562271_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":6.00000,"batchNumber":"tm-mo-10638dd3-A-fixed","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15955,"imagePath":null,"name":"tm-mo-10638dd3-scrap-_1796129562599_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.50000,"batchNumber":"tm-mo-10638dd3-B-fixed","adjustableAmount":false}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15953,"imagePath":null,"name":"tm-mo-10638dd3-pipe-_1796129561951_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":2.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":2.00000}
~~~

**Owned multi-output fixture**

~~~text
marker=tm-mo-10638dd3, work=14247, control=14248, resources=[15948, 15949, 15950, 15951, 15952]
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-10638dd3, failures=[]
~~~

## TC-MFG-ADJ-API-004 · Докази

**Concurrent POST timing**

~~~text
[88102291304200..88102851298000 HTTP 200, 88102291318500..88102894591900 HTTP 409]
~~~

**Збережене виготовлення**

~~~text
{"id":17159,"technologicalMap":{"id":5524,"name":"tm-mo-1bd184ec-pipe-cutting"},"storage":{"id":14227,"name":"tm-mo-1bd184ec-work-loc_1796129419474_T3"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15923,"imagePath":null,"name":"tm-mo-1bd184ec-housing-_1796129425659_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":3.00000,"totalAmount":3.00000,"batchNumber":"tm-mo-1bd184ec-A-race-first","adjustableAmount":false},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15924,"imagePath":null,"name":"tm-mo-1bd184ec-scrap-_1796129426170_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":2,"name":"кілограм","shortName":"кг","active":null},"updatedAt":null},"amount":0.25000,"totalAmount":0.18000,"batchNumber":"tm-mo-1bd184ec-B-race-first","adjustableAmount":true}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":15922,"imagePath":null,"name":"tm-mo-1bd184ec-pipe-_1796129425174_T3","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":7,"name":"метр","shortName":"м","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":1.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-01","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":1.00000}
~~~

**Owned multi-output fixture**

~~~text
marker=tm-mo-1bd184ec, work=14227, control=14228, resources=[15917, 15918, 15919, 15920, 15921]
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-1bd184ec, failures=[]
~~~

## TC-MFG-ADJ-UI-001 · Докази

[CPMA-1212 — підтвердження фактичного виходу брухту](cpma-1212-dev-20261201-01-TC-MFG-ADJ-UI-001-01.png)

[CPMA-1212 — 3 заготовки та 0.18 кг брухту до збереження](cpma-1212-dev-20261201-01-TC-MFG-ADJ-UI-001-03.png)

**Owned multi-output fixture**

~~~text
marker=tm-mo-3943423f, work=14347, control=14348, resources=[16155, 16156, 16157, 16158, 16159]
~~~

**Multi-output cleanup**

~~~text
marker=tm-mo-3943423f, failures=[]
~~~

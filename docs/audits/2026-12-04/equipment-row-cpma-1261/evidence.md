# Докази прогону `cpma-1261-dev-20261204-r2`

TestNG — 8 PASS, 0 FAIL, 0 SKIP. Конфігураційні збої — 0.

## Результати та скриншоти Allure

- `TC-EQU-ROW-UI-004` `kitGroupRowExpandsAndChildStatusCellOpensKitDetails` — PASSED
  - [TC-EQU-ROW-UI-004 — розгорнута група комплекту](screenshots/TC-EQU-ROW-UI-004-1.png)
  - [TC-EQU-ROW-UI-004 — картка комплекту зі складом](screenshots/TC-EQU-ROW-UI-004-2.png)
  - [TC-EQU-ROW-UI-004 - final state](screenshots/TC-EQU-ROW-UI-004-3.png)
- `TC-EQU-ROW-UI-003` `selectionAndExpandControlsKeepTheirOwnActions` — PASSED
  - [TC-EQU-ROW-UI-003 — група розгорнута, картка закрита](screenshots/TC-EQU-ROW-UI-003-1.png)
  - [TC-EQU-ROW-UI-003 - final state](screenshots/TC-EQU-ROW-UI-003-2.png)
- `TC-EQ-AH-UI-001` `unitDialogShowsOneHistoryTable` — PASSED
- `TC-EQ-AH-API-002` `concurrentReturnCreatesOneHistoryEvent` — PASSED
- `TC-EQU-ROW-UI-001` `singleRowsOpenTheirOwnDetailsFromInventoryCells` — PASSED
  - [TC-EQU-ROW-UI-001 — два окремі рядки](screenshots/TC-EQU-ROW-UI-001-1.png)
  - [TC-EQU-ROW-UI-001 — картка INV-9d8c179d-f6ac-44bc-9734-1b476d038683](screenshots/TC-EQU-ROW-UI-001-2.png)
  - [TC-EQU-ROW-UI-001 — картка INV-37bc72e1-958f-406f-bd92-aa0f3b024656](screenshots/TC-EQU-ROW-UI-001-3.png)
  - [TC-EQU-ROW-UI-001 - final state](screenshots/TC-EQU-ROW-UI-001-4.png)
- `TC-EQU-ROW-UI-002` `groupRowTogglesAndChildStatusCellOpensSelectedUnit` — PASSED
  - [TC-EQU-ROW-UI-002 — згорнута група](screenshots/TC-EQU-ROW-UI-002-1.png)
  - [TC-EQU-ROW-UI-002 — розгорнута група з двома одиницями](screenshots/TC-EQU-ROW-UI-002-2.png)
  - [TC-EQU-ROW-UI-002 — картка другої одиниці](screenshots/TC-EQU-ROW-UI-002-3.png)
  - [TC-EQU-ROW-UI-002 - final state](screenshots/TC-EQU-ROW-UI-002-4.png)
- `TC-EQ-AH-UI-002` `operationsEquipmentTabShowsAssignmentAndReturn` — PASSED
- `TC-EQ-AH-API-001` `assignmentAndReturnShareOneHistory` — PASSED

## Перевірка очищення

- `marker=eqcomment-3ca6db67; locations=[14931, 14932, 14933, 14934]; items=[3308, 3309]; historical sends=[]; errors=0`
- `marker=eqcomment-32fef0c1; locations=[14939, 14940, 14941, 14942]; items=[3311]; historical sends=[]; errors=0`
- `id=3315; status=RETIRED`
- `marker=eqcomment-5a0249f2; locations=[14950, 14951, 14952, 14953]; items=[3314]; historical sends=[]; errors=0`
- `marker=eqcomment-4cd20694; locations=[14958, 14959, 14960, 14961]; items=[3319, 3320]; historical sends=[]; errors=0`
- `marker=eqcomment-5af73136; locations=[14943, 14944, 14945, 14946]; items=[3312, 3313]; historical sends=[]; errors=0`
- `marker=eqcomment-9e9c2647; locations=[14954, 14955, 14956, 14957]; items=[3316, 3317, 3318]; historical sends=[]; errors=0`
- `marker=eqcomment-1fc3f56e; locations=[14935, 14936, 14937, 14938]; items=[3310]; historical sends=[]; errors=0`
- `marker=eqcomment-9ee42074; locations=[14927, 14928, 14929, 14930]; items=[3306, 3307]; historical sends=[]; errors=0`
- Перший прогін — `marker=eqcomment-bd184746 item=3303 deleted receipt=32106 model=1595 archived category=398 deleted storage=14900 inactive`
- Перший прогін — `marker=eqcomment-713f3871 item=3304 deleted receipt=32107 model=1596 archived category=400 deleted storage=14908 inactive`
- Перший прогін — `marker=eqcomment-3b3ae575 item=3305 deleted receipt=32108 model=1597 archived category=402 deleted storage=14916 inactive`

## Framework suite

TestNG — 191 PASS, 0 FAIL, 0 SKIP. Конфігураційні збої — 0.

- `EquipmentCreateContractTest#endpointMappingPreservesKitSpecifications` — PASS
- `EquipmentCreateContractTest#groupFixtureReadsUnitsFromTheCreationEnvelope` — PASS
- `EquipmentCreateContractTest#groupFixtureReadsUnitsFromTheCreationEnvelope` — PASS
- `EquipmentCreateContractTest#groupFixtureStillChecksTheRequestedCount` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#rejectsMalformedCreationResponses` — PASS
- `EquipmentCreateContractTest#singleFixtureReadsTheCreatedUnit` — PASS
- `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS

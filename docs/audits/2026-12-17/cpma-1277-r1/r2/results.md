# Фактичні результати CPMA-1277, dev

## feature

TestNG: `{'total': '13', 'passed': '13', 'failed': '0', 'skipped': '0', 'ignored': '0'}`. Configuration FAIL/SKIP: `[]`.

### TC-DIS-001: PASS

createDisassembleAdjustsStock

### TC-DIS-003: PASS

updateDisassembleAdjustsStock

### TC-DIS-002: PASS

deleteDisassembleRestoresInput

### TC-DIS-004: PASS

createDisassembleAddsProducedComponent

### TC-DIS-005: PASS

updateDisassembleRecalculatesBothStocks

### TC-DIS-006: PASS

deleteDisassembleReversesBothStocks

### TC-DIS-007: PASS

disassembleDoesNotChangeAnotherLocationStock

### TC-DIS-COMP-005: PASS

concurrentCompatibleRecordsShareOnlyTheirOwnComponentBatches

### TC-DIS-COMP-006: PASS

concurrentDifferentMapsCannotMixRecipesInComponentBatch

### TC-DIS-COMP-001: PASS

eachComponentHasSeparatePersistedBatchAndExactStock

### TC-DIS-COMP-003: PASS

missingAndCrossResourceBatchNamesAreRejectedAtomically

### TC-DIS-COMP-004: PASS

readerCannotCreateComponentBatches

### TC-DIS-COMP-002: PASS

updateAndDeleteKeepComponentBatchIdentityAndReverseStock

## Cleanup

`[('cleanupIsolatedStorage', 'PASS'), ('cleanup', 'PASS')]`.

## framework

TestNG: `{'total': '193', 'passed': '193', 'failed': '0', 'skipped': '0', 'ignored': '0'}`. Configuration FAIL/SKIP: `[]`.

RegressionSuiteCompletenessTest: `[('allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`.

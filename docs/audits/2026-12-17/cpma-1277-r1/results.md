# Фактичні результати CPMA-1277, dev

## feature

TestNG: `{'total': '6', 'passed': '6', 'failed': '0', 'skipped': '0', 'ignored': '0'}`. Configuration FAIL/SKIP: `[]`.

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

`[('cleanup', 'PASS')]`.

## framework

TestNG: `{'total': '193', 'passed': '193', 'failed': '0', 'skipped': '0', 'ignored': '0'}`. Configuration FAIL/SKIP: `[]`.

RegressionSuiteCompletenessTest: `[('allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`.

# Cleanup verification

All 15 executed ERP cases have a passed tracked cleanup fixture and errors=0. Invoice, model and location GET readback evidence is linked under each case in its execution report.

```json
[
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-024] newModelPersistsAndExistingNameIsReused"
    ],
    "cleanup": "passed",
    "summary": "invoices=[147, 148]; service=16782; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-027] concurrentNewModelNamesRemainUniqueAndIsolated"
    ],
    "cleanup": "passed",
    "summary": "invoices=[136, 137, 138, 140, 139]; service=16754; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-UI-016] cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable"
    ],
    "cleanup": "passed",
    "summary": "invoices=[150, 151]; service=16790; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-025] invalidNewModelRequestsAreAtomic"
    ],
    "cleanup": "passed",
    "summary": "invoices=[143]; service=16766; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-028] newModelNameCannotBypassInvoicePermissions"
    ],
    "cleanup": "passed",
    "summary": "invoices=[145]; service=16774; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-UI-017] editAndIdentifyNewModelsThroughInvoiceUi"
    ],
    "cleanup": "passed",
    "summary": "invoices=[153]; service=16798; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-026] editAndIdentifyCreateNewModelsWithoutChangingSiblings"
    ],
    "cleanup": "passed",
    "summary": "invoices=[141]; service=16761; errors=0"
  },
  {
    "run": "invoice-new-model-dev-20261215-r1",
    "tests": [
      "[TC-SIF-UI-015] newModelCanBeCreatedAndReopenedThroughInvoiceUi"
    ],
    "cleanup": "passed",
    "summary": "invoices=[154]; service=16802; errors=0"
  },
  {
    "run": "invoice-new-model-adjacent-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-001] goodsAndInvoiceAreSavedTogether"
    ],
    "cleanup": "passed",
    "summary": "invoices=[146]; service=16778; errors=0"
  },
  {
    "run": "invoice-new-model-adjacent-dev-20261215-r1",
    "tests": [
      "[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry"
    ],
    "cleanup": "passed",
    "summary": "invoices=[152]; service=16794; errors=0"
  },
  {
    "run": "invoice-new-model-adjacent-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory"
    ],
    "cleanup": "passed",
    "summary": "invoices=[149]; service=16786; errors=0"
  },
  {
    "run": "invoice-new-model-adjacent-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt"
    ],
    "cleanup": "passed",
    "summary": "invoices=[142]; service=16762; errors=0"
  },
  {
    "run": "invoice-new-model-adjacent-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays"
    ],
    "cleanup": "passed",
    "summary": "invoices=[144]; service=16773; errors=0"
  },
  {
    "run": "invoice-new-model-identify-dev-20261215-r1",
    "tests": [
      "[TC-SIF-API-029] identifyCreatesNewModelWithoutChangingControlInvoice"
    ],
    "cleanup": "passed",
    "summary": "invoices=[155, 156]; service=16806; errors=0"
  },
  {
    "run": "invoice-new-model-identify-dev-20261215-r1",
    "tests": [
      "[TC-SIF-UI-018] identifyNewModelThroughInvoiceUi"
    ],
    "cleanup": "passed",
    "summary": "invoices=[157, 158]; service=16810; errors=0"
  }
]
```

# Local TCM read-back: UI-перегони та інспектор

Повторним читанням підтверджено усі 10 ACTIVE автоматизованих кейсів з останнім PASS, відповідні feature/AC/automationIds та прогони dev COMPLETED.

```json
{
  "endpoint": "http://localhost:18100",
  "featureDbId": 118,
  "featureId": "REQ-MFG-002-03",
  "cases": [
    {
      "testId": "TC-PROD-ALT-DAY-API-001",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#differentRecipesAndRepeatOnSameDay; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-002",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#conflictingBulkIsAtomic; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-003",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#foreignLocationIsForbidden; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-001",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#changingAlternativeChangesAutomaticBatch; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-002",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#secondProductionAllowsAnotherAlternative; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-003",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#eitherGroupChangesAutomaticBatch; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-004",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchApiTest#concurrentDifferentRecipesCannotShareBatch; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-005",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchApiTest#concurrentSameRecipeDoesNotLoseStock; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-004",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchUiTest#twoOpenFormsSaveDifferentRecipesConcurrently; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suites production-alternative-batches, production, ui, regression. Дві реальні вкладки, UI-кліки; маршрутизація лише затримує і випускає оригінальні browser POST, без API replay."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-005",
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#batchInspectorSeparatesAlternativeRecipes; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suites production-alternative-batches, production, ui, regression."
    }
  ],
  "runs": [
    {
      "runId": 282,
      "environment": "dev",
      "status": "COMPLETED",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:14:29"
        }
      ]
    },
    {
      "runId": 283,
      "environment": "dev",
      "status": "COMPLETED",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:25:07"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-005",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:23:54"
        }
      ]
    },
    {
      "runId": 284,
      "environment": "dev",
      "status": "COMPLETED",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "PASS",
          "executedAt": "2026-10-27T16:32:04"
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-005",
          "status": "PASS",
          "executedAt": "2026-10-27T16:30:53"
        }
      ]
    }
  ]
}
```

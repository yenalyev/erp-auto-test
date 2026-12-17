# Production TCM read-back: UI-перегони та інспектор

Повторним читанням перевірено ACTIVE, automation=true, правильні automationIds/feature/AC та останній PASS усіх 10 кейсів. Невдалі початкові прогони збережено окремо. Читання прогонів підтвердило dev і COMPLETED.

```json
{
  "endpoint": "http://tcm.lab",
  "featureDbId": 118,
  "featureId": "REQ-MFG-002-03",
  "cases": [
    {
      "testId": "TC-PROD-ALT-DAY-API-001",
      "caseDbId": 2221,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#differentRecipesAndRepeatOnSameDay; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-002",
      "caseDbId": 2222,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#conflictingBulkIsAtomic; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-003",
      "caseDbId": 2223,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchApiTest#foreignLocationIsForbidden; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-004",
      "caseDbId": 2228,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchApiTest#concurrentDifferentRecipesCannotShareBatch; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-API-005",
      "caseDbId": 2229,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchApiTest#concurrentSameRecipeDoesNotLoseStock; src/test/java/com/erp/tests/functional/production/ProductionAlternativeBatchApiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-001",
      "caseDbId": 2224,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#changingAlternativeChangesAutomaticBatch; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-002",
      "caseDbId": 2225,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#secondProductionAllowsAnotherAlternative; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-003",
      "caseDbId": 2226,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#eitherGroupChangesAutomaticBatch; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suite production-alternative-batches, production, regression."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-004",
      "caseDbId": 2230,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-04",
      "description": "ProductionAlternativeBatchUiTest#twoOpenFormsSaveDifferentRecipesConcurrently; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suites production-alternative-batches, production, ui, regression. Дві реальні вкладки, UI-кліки; маршрутизація лише затримує і випускає оригінальні browser POST, без API replay."
    },
    {
      "testId": "TC-PROD-ALT-DAY-UI-005",
      "caseDbId": 2231,
      "status": "ACTIVE",
      "automation": true,
      "executionStatus": "PASS",
      "acId": "AC-03",
      "description": "ProductionAlternativeBatchUiTest#batchInspectorSeparatesAlternativeRecipes; src/test/java/com/erp/tests/ui/ProductionAlternativeBatchUiTest.java; suites production-alternative-batches, production, ui, regression."
    }
  ],
  "runs": [
    {
      "runId": 221,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:14:29",
          "actualResult": "Помилка тестового route gate: Java Pattern.quote передав Java-only Q/E в JavaScript regex, тому POST не були затримані; гонку не підтверджено. Виправлено JS-сумісним шаблоном. Один не відстежений UI-запис та 3 отримання прибрані окремим recovery; read-back PASS."
        }
      ]
    },
    {
      "runId": 222,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:25:07",
          "actualResult": "Помилка підготовки ролі інспектора: керівника локації перенаправлено з /batch-inspector у /production. ADMIN-route окремо підтверджено доступним. У наступному прогоні читання інспектора винесено в окремий ADMIN BrowserContext. Початковий TestNG FAIL збережено."
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-005",
          "status": "FAIL",
          "executedAt": "2026-10-27T16:23:54",
          "actualResult": "Помилка підготовки ролі інспектора: керівника локації перенаправлено з /batch-inspector у /production. ADMIN-route окремо підтверджено доступним. У наступному прогоні читання інспектора винесено в окремий ADMIN BrowserContext. Початковий TestNG FAIL збережено."
        }
      ]
    },
    {
      "runId": 223,
      "status": "COMPLETED",
      "environment": "dev",
      "items": [
        {
          "testId": "TC-PROD-ALT-DAY-UI-004",
          "status": "PASS",
          "executedAt": "2026-10-27T16:32:04",
          "actualResult": null
        },
        {
          "testId": "TC-PROD-ALT-DAY-UI-005",
          "status": "PASS",
          "executedAt": "2026-10-27T16:30:53",
          "actualResult": null
        }
      ]
    }
  ]
}
```

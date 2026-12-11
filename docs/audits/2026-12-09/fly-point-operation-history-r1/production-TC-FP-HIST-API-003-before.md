# production TC-FP-HIST-API-003-before

```json
{
  "id": 2668,
  "testId": "TC-FP-HIST-API-003",
  "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
  "description": "FlyPointOperationHistoryApiTest#historyFiltersResourcePeriodCounterpartySupplierAndType. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Відбори повертають відповідні записи, контрагент працює для отримання та видачі, сортування змінює порядок груп.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-003"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:12",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1138,
  "acId": "AC-03",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести рухи двох ресурсів і перевірити API-відбори, порожні збіги та сортування за ресурсом.",
      "expectedText": "Відбори повертають відповідні записи, контрагент працює для отримання та видачі, сортування змінює порядок груп."
    }
  ],
  "createdAt": "2026-12-07T07:52:02.172011",
  "updatedAt": "2026-12-08T15:33:39.860888"
}
```

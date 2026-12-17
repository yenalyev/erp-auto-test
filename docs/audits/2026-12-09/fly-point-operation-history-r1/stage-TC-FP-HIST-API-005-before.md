# stage TC-FP-HIST-API-005-before

```json
{
  "id": 1524,
  "testId": "TC-FP-HIST-API-005",
  "title": "Одночасна видача понад доступний залишок",
  "description": "FlyPointOperationHistoryApiTest#conflictingIssuesCannotDoubleSpendStockOrDoubleRecordHistory. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-005"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:08",
  "executionStatusComment": null,
  "acceptanceCriterionId": 642,
  "acId": "AC-05",
  "featureDbId": 139,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Зі спільного залишку 10 одночасно видати двічі по 7. Завершити прийняту операцію й перечитати обидві точки.",
      "expectedText": "Прийнято одну видачу. Запаси відправника та отримувача 3 і 7. В історії кожної точки є рівно один рядок цієї видачі."
    }
  ],
  "createdAt": "2026-12-07T07:57:01.762536",
  "updatedAt": "2026-12-08T15:33:46.410014"
}
```

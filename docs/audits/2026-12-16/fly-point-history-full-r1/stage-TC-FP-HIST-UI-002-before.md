# stage TC-FP-HIST-UI-002-before

```json
{
  "id": 1518,
  "testId": "TC-FP-HIST-UI-002",
  "title": "Денні колонки, поля відбору та розгорнута операція",
  "description": "FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsAndFilters. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-FP-HIST-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T13:47:41",
  "executionStatusComment": null,
  "acceptanceCriterionId": 639,
  "acId": "AC-02",
  "featureDbId": 139,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Відкрити історію точки з проведеним надходженням +9 та перевірити денні колонки. Розгорнути день і перевірити надходження, кількість та залишок.",
      "expectedText": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9."
    }
  ],
  "createdAt": "2026-12-07T07:52:40.082574",
  "updatedAt": "2026-12-16T11:49:14.132178"
}
```

# production TC-FP-HIST-UI-002-before

```json
{
  "id": 2664,
  "testId": "TC-FP-HIST-UI-002",
  "title": "Денні колонки, розгорнута операція та сортування за операцією",
  "description": "FlyPointsUiTest#operationHistoryTableExposesRequestedColumnsFiltersAndSort. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9. За AC-03 сортування за операцією доступне, змінює запит і застосовується. Денний формат AC-07 не скасовує сортування.",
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
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:07:28",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1137,
  "acId": "AC-02",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Відкрити історію точки з проведеним надходженням +9 та перевірити денні колонки. Розгорнути день і перевірити надходження, кількість та залишок. Застосувати сортування за операцією.",
      "expectedText": "Денна таблиця містить дату, ресурс, початок, надходження, списання/видачу та кінець. У деталях є надходження +9 із залишком 9. За AC-03 сортування за операцією доступне, змінює запит і застосовується. Денний формат AC-07 не скасовує сортування."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.157934",
  "updatedAt": "2026-12-16T10:14:52.529063"
}
```

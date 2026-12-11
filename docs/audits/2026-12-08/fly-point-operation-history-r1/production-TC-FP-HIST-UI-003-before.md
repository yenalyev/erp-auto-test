# production TC-FP-HIST-UI-003-before

```json
{
  "id": 2665,
  "testId": "TC-FP-HIST-UI-003",
  "title": "Знаки, кольори, сортування, фільтри й залишок у UI",
  "description": "FlyPointsUiTest#historyFiltersAndSortsRealMovementsAndShowsSignedAmounts. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-FP-HIST-UI-003"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-07T09:58:00",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1138,
  "acId": "AC-03",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести надходження та видачу, відкрити історію, змінити шість фільтрів і сортування за датою та ресурсом.",
      "expectedText": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.44933",
  "updatedAt": "2026-12-07T08:00:10.339623"
}
```

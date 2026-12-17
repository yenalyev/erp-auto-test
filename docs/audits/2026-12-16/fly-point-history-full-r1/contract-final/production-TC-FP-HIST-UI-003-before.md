# production TC-FP-HIST-UI-003-before

```json
{
  "id": 2665,
  "testId": "TC-FP-HIST-UI-003",
  "title": "Знаки, кольори, фільтри, початковий порядок і залишок у UI",
  "description": "FlyPointsUiTest#historyFiltersRealMovementsAndShowsSignedAmounts. docs/REQ-FLY-POINT-HISTORY.md",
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
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T13:47:05",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1138,
  "acId": "AC-03",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести надходження та видачу, відкрити історію, змінити шість фільтрів, скинути їх; перевірити початковий порядок від найновішої дати.",
      "expectedText": "Надходження +11 зелене, видача −3 червона, залишок 8. Фільтри впливають на видимі рухи, скидання відновлює таблицю."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.44933",
  "updatedAt": "2026-12-16T11:49:09.066112"
}
```

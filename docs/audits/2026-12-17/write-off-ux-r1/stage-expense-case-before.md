```json
{
  "id": 1565,
  "testId": "TC-EXP-UI-004",
  "title": "UI-фільтри, підсумки, Excel та пошук опису МШП",
  "description": "ExpenseWriteOffUiTest#descriptionFiltersAndExcel; suite expense-write-off. docs/REQ-WMS-EXPENSE.md. користувач окремо підтвердив як вимогу: на вкладці «Списання МШП» має бути доступний пошук за описом списання. Відсутність цього поля в поточній реалізації не скасовує вимогу. Зв'язок: AC-07 → TC-EXP-UI-004; поточний результат — FAIL.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. Власні локації A/B, постачальник і ресурси; ADMIN для підготовки. Cleanup лише власних ID.",
  "testData": null,
  "expectedResult": "Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній області локацій. Підсумки: кількість списань, позицій сировини, людино-годин. Excel містить саме відфільтровані дані. На вкладці «Списання МШП» обов'язково доступний пошук за описом списання; користувач окремо підтвердив цю вимогу 07.12.2026.",
  "tags": "expense-write-off,dev",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EXP-UI-004"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T10:10:13",
  "executionStatusComment": null,
  "acceptanceCriterionId": 661,
  "acId": "AC-07",
  "featureDbId": 141,
  "featureId": "REQ-WMS-EXPENSE",
  "featureTitle": "Списання витрат",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати два власні записи з різними описами.",
      "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
    },
    {
      "stepOrder": 2,
      "actionText": "У реальному журналі ввести опис і назву ресурсу; перевірити рядки й підсумки.",
      "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
    },
    {
      "stepOrder": 3,
      "actionText": "Натиснути Excel, прочитати браузерне завантаження; звірити точні клітинки й виключення іншого опису.",
      "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
    },
    {
      "stepOrder": 4,
      "actionText": "Скинути фільтри; перейти на МШП і перевірити наявність пошуку за описом.",
      "expectedText": "Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній області локацій. Підсумки: кількість списань, позицій сировини, людино-годин. Excel містить саме відфільтровані дані. Пошук за описом також є на МШП."
    }
  ],
  "createdAt": "2026-12-07T10:39:25.634021",
  "updatedAt": "2026-12-16T08:12:36.660358"
}
```

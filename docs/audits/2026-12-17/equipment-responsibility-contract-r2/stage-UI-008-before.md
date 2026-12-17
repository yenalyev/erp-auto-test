# TCM evidence

```json
{
  "id": 1946,
  "testId": "TC-EQU-RESP-UI-008",
  "title": "Змішана bulk-вибірка показує попередження X/Y і змінює лише дозволене майно",
  "description": "Запланована Java автоматизація: mixedBulkWarningAndEligibleSave. Поточна вітрина не дає такого bulk-flow. Користувач уточнив: форма відсіює сторонні ID. Очікується реалізація UI. План Java: EquipmentResponsibilityUiTest.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "DRAFT",
  "testType": "UI",
  "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
  "testData": null,
  "expectedResult": "Над кнопками Відповідального буде змінено для 1 з 2 одиниць; своє майно змінене, стороннє незмінне.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": "Поточна вітрина не дає такого bulk-flow. Користувач уточнив: форма відсіює сторонні ID. Очікується реалізація UI. План Java: EquipmentResponsibilityUiTest.",
  "automation": false,
  "apiAutomationIds": [],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 826,
  "acId": "AC-01",
  "featureDbId": 166,
  "featureId": "REQ-EQU-RESP",
  "featureTitle": "Відповідальний та тимчасове використання майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Служба обирає своє позначене і стороннє майно; відкриває Редагувати вибране; встановлює особу і зберігає; повторні GET обох одиниць.",
      "expectedText": "Над кнопками Відповідального буде змінено для 1 з 2 одиниць; своє майно змінене, стороннє незмінне."
    }
  ],
  "createdAt": "2026-12-17T11:37:50.885173",
  "updatedAt": "2026-12-17T11:47:00.11534"
}
```

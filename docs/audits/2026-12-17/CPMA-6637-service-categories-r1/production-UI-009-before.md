# CPMA-6637 TCM evidence

```json
{
  "id": 3050,
  "testId": "TC-EQU-SCAT-UI-009",
  "title": "Колонка та комбіновані фільтри категорії у вітрині ADMIN",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-14; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceAssetsColumnAndCombinedCategoryFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Колонка та комбіновані фільтри категорії у вітрині ADMIN",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-009"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:02:36",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1341,
  "acId": "AC-14",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати serviceAssetsColumnAndCombinedCategoryFilters",
      "expectedText": "Колонка та комбіновані фільтри категорії у вітрині ADMIN"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.922817",
  "updatedAt": "2026-12-17T15:05:10.905566"
}
```

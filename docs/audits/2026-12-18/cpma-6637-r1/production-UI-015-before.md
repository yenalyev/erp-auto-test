# CPMA-6637 TCM evidence

```json
{
  "id": 3089,
  "testId": "TC-EQU-SCAT-UI-015",
  "title": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-14; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#administratorSeesServiceCategoryColumnAndFilters. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN у workspace власної динамічної служби A з категоризованим і некатегоризованим позначеним майном; жодних фіксованих location ID.",
  "testData": null,
  "expectedResult": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-015"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:04:43",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1341,
  "acId": "AC-14",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати administratorSeesServiceCategoryColumnAndFilters",
      "expectedText": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-18T08:55:51.462354",
  "updatedAt": "2026-12-18T09:15:37.489456"
}
```

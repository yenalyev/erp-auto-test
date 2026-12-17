# CPMA-6637 TCM evidence

```json
{
  "id": 3046,
  "testId": "TC-EQU-SCAT-UI-007",
  "title": "Не змінювати та явне очищення категорій через UI",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-08; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#keepDefaultAndExplicitClear. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Не змінювати та явне очищення категорій через UI",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-007"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:00:18",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1335,
  "acId": "AC-08",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати keepDefaultAndExplicitClear",
      "expectedText": "Не змінювати та явне очищення категорій через UI"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.304842",
  "updatedAt": "2026-12-17T15:18:30.828464"
}
```

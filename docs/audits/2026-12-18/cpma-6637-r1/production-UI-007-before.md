# CPMA-6637 TCM evidence

```json
{
  "id": 3046,
  "testId": "TC-EQU-SCAT-UI-007",
  "title": "Не змінювати та явне очищення категорій через UI",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-08; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#keepDefaultAndExplicitClear. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. Штатний Керівник локації лише на власній динамічній службі A, без ручних permission keys. ADMIN готує дані та читає persisted контроль; усі перевірювані UI дії виконує керівник служби. Role/grants/effective збережені.",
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
  "executionStatusAt": "2026-12-18T11:11:34",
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
  "updatedAt": "2026-12-18T09:14:12.588629"
}
```

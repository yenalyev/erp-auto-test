# CPMA-6637 TCM evidence

```json
{
  "id": 3031,
  "testId": "TC-EQU-SCAT-API-001",
  "title": "Обов’язкова назва, унікальність у службі та незалежність A/B",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-03; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Обов’язкова назва, унікальність у службі та незалежність A/B",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:02:51",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1330,
  "acId": "AC-03",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices",
      "expectedText": "Обов’язкова назва, унікальність у службі та незалежність A/B"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:58.920559",
  "updatedAt": "2026-12-18T09:15:36.406869"
}
```

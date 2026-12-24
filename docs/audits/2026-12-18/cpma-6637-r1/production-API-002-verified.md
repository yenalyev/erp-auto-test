# CPMA-6637 TCM evidence

```json
{
  "id": 3033,
  "testId": "TC-EQU-SCAT-API-002",
  "title": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#renameAndDeleteKeepMarkAndNeighboringEquipment. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T11:03:08",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1331,
  "acId": "AC-04",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати renameAndDeleteKeepMarkAndNeighboringEquipment",
      "expectedText": "Перейменування/видалення зберігає позначку й інші бізнес-поля"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.016292",
  "updatedAt": "2026-12-18T09:19:46.516324"
}
```

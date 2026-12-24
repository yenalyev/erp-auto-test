# CPMA-6637 TCM evidence

```json
{
  "id": 3058,
  "testId": "TC-EQU-SCAT-API-009",
  "title": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті. Scope 18.12.2026 за явним уточненням користувача: роль служби — тільки штатний Керівник локації на службі; інші співробітники поза scope. ADMIN окремо перевіряється UI-015 за AC-14.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-009"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-18T10:59:20",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1339,
  "acId": "AC-12",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory",
      "expectedText": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:55:21.119864",
  "updatedAt": "2026-12-18T09:19:47.895061"
}
```

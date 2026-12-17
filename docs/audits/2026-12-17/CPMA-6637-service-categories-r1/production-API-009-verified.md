# CPMA-6637 TCM evidence

```json
{
  "id": 3058,
  "testId": "TC-EQU-SCAT-API-009",
  "title": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-12; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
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
  "executionStatusAt": "2026-12-17T17:01:32",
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
  "updatedAt": "2026-12-17T15:18:29.112908"
}
```

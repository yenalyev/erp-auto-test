# CPMA-6637 TCM evidence

```json
{
  "id": 3037,
  "testId": "TC-EQU-SCAT-API-007",
  "title": "Звичайний співробітник служби підтримує власні категорії",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java#serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Звичайний співробітник служби підтримує власні категорії",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQU-SCAT-API-007"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:55:17",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1328,
  "acId": "AC-01",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate",
      "expectedText": "Звичайний співробітник служби підтримує власні категорії"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:49:59.734967",
  "updatedAt": "2026-12-17T15:18:28.160109"
}
```

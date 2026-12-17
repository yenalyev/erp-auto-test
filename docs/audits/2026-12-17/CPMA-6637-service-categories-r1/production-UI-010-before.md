# CPMA-6637 TCM evidence

```json
{
  "id": 3047,
  "testId": "TC-EQU-SCAT-UI-010",
  "title": "Кількість у довіднику веде на відфільтровану вітрину",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-11; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#countLinkOpensServiceAssetsFilteredByCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Кількість у довіднику веде на відфільтровану вітрину",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-010"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:56:31",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1338,
  "acId": "AC-11",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати countLinkOpensServiceAssetsFilteredByCategory",
      "expectedText": "Кількість у довіднику веде на відфільтровану вітрину"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.891218",
  "updatedAt": "2026-12-17T15:05:10.952824"
}
```

# CPMA-6637 TCM evidence

```json
{
  "id": 3060,
  "testId": "TC-EQU-SCAT-UI-014",
  "title": "Довідник служби Б у UI не показує категорії А",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#serviceBDirectoryShowsOnlyOwnCategories. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Довідник служби Б у UI не показує категорії А",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-014"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:02:26",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1340,
  "acId": "AC-13",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати serviceBDirectoryShowsOnlyOwnCategories",
      "expectedText": "Довідник служби Б у UI не показує категорії А"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:55:23.847216",
  "updatedAt": "2026-12-17T15:18:31.821347"
}
```

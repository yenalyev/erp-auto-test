# CPMA-6637 TCM evidence

```json
{
  "id": 3040,
  "testId": "TC-EQU-SCAT-UI-001",
  "title": "UI створення, пошук, нульова кількість та повторне читання",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-01; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#createSearchAndZeroCount. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "UI створення, пошук, нульова кількість та повторне читання",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-001"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:56:55",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1328,
  "acId": "AC-01",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати createSearchAndZeroCount",
      "expectedText": "UI створення, пошук, нульова кількість та повторне читання"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:00.449238",
  "updatedAt": "2026-12-17T15:18:29.059136"
}
```

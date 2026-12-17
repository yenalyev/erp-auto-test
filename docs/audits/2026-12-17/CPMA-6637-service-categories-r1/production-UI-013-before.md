# CPMA-6637 TCM evidence

```json
{
  "id": 3059,
  "testId": "TC-EQU-SCAT-UI-013",
  "title": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-10; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#inlineCategoryValidatesBlankDuplicateAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-013"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:02:01",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1337,
  "acId": "AC-10",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати inlineCategoryValidatesBlankDuplicateAndCancel",
      "expectedText": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:55:23.822592",
  "updatedAt": "2026-12-17T15:05:59.439225"
}
```

# CPMA-6637 TCM evidence

```json
{
  "id": 3039,
  "testId": "TC-EQU-SCAT-UI-002",
  "title": "UI порожня/дубльована назва, inline помилка та скасування",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-02; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#blankDuplicateRenameAndCancel. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "UI порожня/дубльована назва, inline помилка та скасування",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:56:09",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1329,
  "acId": "AC-02",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати blankDuplicateRenameAndCancel",
      "expectedText": "UI порожня/дубльована назва, inline помилка та скасування"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:00.449259",
  "updatedAt": "2026-12-17T15:18:29.054304"
}
```

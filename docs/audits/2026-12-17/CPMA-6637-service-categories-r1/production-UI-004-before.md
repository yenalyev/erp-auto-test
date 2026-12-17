# CPMA-6637 TCM evidence

```json
{
  "id": 3042,
  "testId": "TC-EQU-SCAT-UI-004",
  "title": "Видалення використаної категорії з підтвердженням і скасуванням",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-05; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteUsedCategoryWithConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Видалення використаної категорії з підтвердженням і скасуванням",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-004"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:03:37",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1332,
  "acId": "AC-05",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати deleteUsedCategoryWithConfirmation",
      "expectedText": "Видалення використаної категорії з підтвердженням і скасуванням"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:00.546523",
  "updatedAt": "2026-12-17T15:12:54.302468"
}
```

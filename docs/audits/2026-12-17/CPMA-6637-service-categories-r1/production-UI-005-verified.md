# CPMA-6637 TCM evidence

```json
{
  "id": 3043,
  "testId": "TC-EQU-SCAT-UI-005",
  "title": "Порожня категорія видаляється без підтвердження",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-06; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#deleteEmptyCategoryWithoutConfirmation. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Порожня категорія видаляється без підтвердження",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-005"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T16:57:16",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1333,
  "acId": "AC-06",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати deleteEmptyCategoryWithoutConfirmation",
      "expectedText": "Порожня категорія видаляється без підтвердження"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.222954",
  "updatedAt": "2026-12-17T15:18:30.020548"
}
```

# CPMA-6637 TCM evidence

```json
{
  "id": 3049,
  "testId": "TC-EQU-SCAT-UI-012",
  "title": "UI керівника локації приховує внутрішні категорії служби",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-13; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#locationEditorCannotSeePrivateServiceCategory. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "UI керівника локації приховує внутрішні категорії служби",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-012"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:00:35",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1340,
  "acId": "AC-13",
  "featureDbId": 239,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати locationEditorCannotSeePrivateServiceCategory",
      "expectedText": "UI керівника локації приховує внутрішні категорії служби"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:01.919002",
  "updatedAt": "2026-12-17T15:05:11.070538"
}
```

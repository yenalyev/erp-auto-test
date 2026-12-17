# CPMA-6637 TCM evidence

```json
{
  "id": 1974,
  "testId": "TC-EQU-SCAT-UI-003",
  "title": "Перейменування через UI оновлює бейдж на майні служби",
  "description": "CPMA-6637; REQ-EQU-SCAT/AC-04; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#renameAppearsOnServiceAsset. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
  "testData": null,
  "expectedResult": "Перейменування через UI оновлює бейдж на майні служби",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SCAT-UI-003"
  ],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T17:02:07",
  "executionStatusComment": null,
  "acceptanceCriterionId": 866,
  "acId": "AC-04",
  "featureDbId": 169,
  "featureId": "REQ-EQU-SCAT",
  "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Підготувати ізольовані дані та виконати renameAppearsOnServiceAsset",
      "expectedText": "Перейменування через UI оновлює бейдж на майні служби"
    },
    {
      "stepOrder": 2,
      "actionText": "Перевірити повторні GET, контроль та cleanup.",
      "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
    }
  ],
  "createdAt": "2026-12-17T14:50:47.158867",
  "updatedAt": "2026-12-17T15:05:00.643911"
}
```

# TCM evidence

```json
{
  "id": 3057,
  "testId": "TC-EQS-UI-002",
  "title": "UI колонки Локація: напрямок у дорозі та отримувач після приймання",
  "description": "REQ-EQU-STATE/AC-04; src/test/java/com/erp/tests/ui/EquipmentStateUiTest.java#transitLocationShowsRouteThenRecipient. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "UI колонки Локація: напрямок у дорозі та отримувач після приймання",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQS-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1346,
  "acId": "AC-04",
  "featureDbId": 240,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати transitLocationShowsRouteThenRecipient",
      "expectedText": "UI колонки Локація: напрямок у дорозі та отримувач після приймання"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:52:35.955884",
  "updatedAt": "2026-12-17T14:57:47.301701"
}
```

# TCM evidence

```json
{
  "id": 1990,
  "testId": "TC-EQS-UI-001",
  "title": "UI показує нові стани та фільтрує майно після reload",
  "description": "REQ-EQU-STATE/AC-01; src/test/java/com/erp/tests/ui/EquipmentStateUiTest.java#stateLabelsAndFiltersPersist. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "UI показує нові стани та фільтрує майно після reload",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQS-UI-001"
  ],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 878,
  "acId": "AC-01",
  "featureDbId": 170,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати stateLabelsAndFiltersPersist",
      "expectedText": "UI показує нові стани та фільтрує майно після reload"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:53:38.902152",
  "updatedAt": "2026-12-17T14:58:58.33331"
}
```

# TCM evidence

```json
{
  "id": 3053,
  "testId": "TC-EQS-API-003",
  "title": "Єдиний стан комплекту; виймання дозволяє окремий ремонт складової",
  "description": "REQ-EQU-STATE/AC-03; src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java#kitRepairRequiresTakingPartOut. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "Єдиний стан комплекту; виймання дозволяє окремий ремонт складової",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQS-API-003"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1345,
  "acId": "AC-03",
  "featureDbId": 240,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати kitRepairRequiresTakingPartOut",
      "expectedText": "Єдиний стан комплекту; виймання дозволяє окремий ремонт складової"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:52:34.564848",
  "updatedAt": "2026-12-17T14:57:45.721007"
}
```

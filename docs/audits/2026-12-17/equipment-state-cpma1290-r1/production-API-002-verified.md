# TCM evidence

```json
{
  "id": 3052,
  "testId": "TC-EQS-API-002",
  "title": "Ремонт, списання й відновлення на службі та на локації",
  "description": "REQ-EQU-STATE/AC-02; src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java#repairRetireAndRestoreKeepPlace. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "Ремонт, списання й відновлення на службі та на локації",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQS-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1344,
  "acId": "AC-02",
  "featureDbId": 240,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати repairRetireAndRestoreKeepPlace",
      "expectedText": "Ремонт, списання й відновлення на службі та на локації"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:52:34.220747",
  "updatedAt": "2026-12-17T14:57:45.283532"
}
```

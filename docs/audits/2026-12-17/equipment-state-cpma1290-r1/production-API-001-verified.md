# TCM evidence

```json
{
  "id": 3051,
  "testId": "TC-EQS-API-001",
  "title": "На складі → В дорозі → Видано; точні фільтри й незмінний контроль",
  "description": "REQ-EQU-STATE/AC-01; src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java#stockTransitReceiptAndIssuedFilters. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "На складі → В дорозі → Видано; точні фільтри й незмінний контроль",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQS-API-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1343,
  "acId": "AC-01",
  "featureDbId": 240,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати stockTransitReceiptAndIssuedFilters",
      "expectedText": "На складі → В дорозі → Видано; точні фільтри й незмінний контроль"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:52:33.868716",
  "updatedAt": "2026-12-17T14:57:44.882811"
}
```

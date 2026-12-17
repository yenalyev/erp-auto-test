# TCM evidence

```json
{
  "id": 1989,
  "testId": "TC-EQS-API-005",
  "title": "Одночасний ремонт комплекту та включеної складової зберігає єдиний стан",
  "description": "REQ-EQU-STATE/AC-05; src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java#concurrentKitAndPartRepairStayUniform. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "Одночасний ремонт комплекту та включеної складової зберігає єдиний стан",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQS-API-005"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 882,
  "acId": "AC-05",
  "featureDbId": 170,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати concurrentKitAndPartRepairStayUniform",
      "expectedText": "Одночасний ремонт комплекту та включеної складової зберігає єдиний стан"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:53:32.588955",
  "updatedAt": "2026-12-17T14:58:51.648202"
}
```

# TCM evidence

```json
{
  "id": 3054,
  "testId": "TC-EQS-API-004",
  "title": "Неавторизована зміна стану відхилена без побічних змін",
  "description": "REQ-EQU-STATE/AC-05; src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java#anonymousCannotChangeState. Погоджений контракт CPMA-1290. Java автоматизація реалізована.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": "ERP dev; ADMIN arrange; лише власні динамічні локації, служба та майно; tracked cleanup.",
  "testData": null,
  "expectedResult": "Неавторизована зміна стану відхилена без побічних змін",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQS-API-004"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1347,
  "acId": "AC-05",
  "featureDbId": 240,
  "featureId": "REQ-EQU-STATE",
  "featureTitle": "Стани майна служби — CPMA-1290",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити ізольовані дані та виконати anonymousCannotChangeState",
      "expectedText": "Неавторизована зміна стану відхилена без побічних змін"
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені сутності та контроль; виконати cleanup.",
      "expectedText": "Контроль незмінний; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-17T14:52:34.918574",
  "updatedAt": "2026-12-17T14:57:46.127289"
}
```

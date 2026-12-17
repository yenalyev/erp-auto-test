# production TC-FP-HIST-API-001-before

```json
{
  "id": 2666,
  "testId": "TC-FP-HIST-API-001",
  "title": "Надходження, видача, надзвичайна подія та інвентаризація в історії точки",
  "description": "FlyPointOperationHistoryApiTest#historyIncludesIncomingIssueIncidentAndInventoryAtSelectedPoint. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-001"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:21",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1137,
  "acId": "AC-02",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести отримання 20, видати 6, оформити повну втрату 3 під час окремої видачі та зменшити запас до 10 інвентаризацією. Перечитати обидві точки.",
      "expectedText": "Є чотири рухи +20, −6, −3, −1 із залишками 20, 14, 11, 10 та окрема подія втрати NONE на 3 із залишком 11. Усього п’ять рядків, totalOut=10. Втрата не списує запас повторно. Сусідня точка має лише прийняті 6. Погоджено користувачем 08.12.2026: як зараз реалізовано."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.682587",
  "updatedAt": "2026-12-08T15:33:39.773967"
}
```

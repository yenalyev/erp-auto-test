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
  "expectedResult": "Є окремі записи рухів +20, −6, −3, −1 із залишками 20, 14, 11, 10. Сусідня точка має лише прийняті 6.",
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
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-07T09:57:00",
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
      "expectedText": "Є окремі записи рухів +20, −6, −3, −1 із залишками 20, 14, 11, 10. Сусідня точка має лише прийняті 6."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.682587",
  "updatedAt": "2026-12-07T08:00:10.031673"
}
```

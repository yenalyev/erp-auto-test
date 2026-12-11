# stage TC-FP-HIST-API-004-before

```json
{
  "id": 1523,
  "testId": "TC-FP-HIST-API-004",
  "title": "Паралельні отримання зі спільним ресурсом і різними датами",
  "description": "FlyPointOperationHistoryApiTest#simultaneousReceiptsKeepOneHistoryRowPerMovementAndPreserveStock. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Є три окремі записи, залишки 3, 13, 18 за датами, підсумковий запас 18, історія контрольної точки без змін.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-004"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:46",
  "executionStatusComment": null,
  "acceptanceCriterionId": 642,
  "acId": "AC-05",
  "featureDbId": 139,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "До +10 у D−1 одночасно додати +3 у D−2 та +5 у D. Підтвердити перекриття клієнтських викликів.",
      "expectedText": "Є три окремі записи, залишки 3, 13, 18 за датами, підсумковий запас 18, історія контрольної точки без змін."
    }
  ],
  "createdAt": "2026-12-07T07:53:11.212657",
  "updatedAt": "2026-12-08T15:33:46.314869"
}
```

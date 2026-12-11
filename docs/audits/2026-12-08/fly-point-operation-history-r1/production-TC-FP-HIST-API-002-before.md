# production TC-FP-HIST-API-002-before

```json
{
  "id": 2667,
  "testId": "TC-FP-HIST-API-002",
  "title": "Надходження заднім числом перераховує наступні залишки",
  "description": "FlyPointOperationHistoryApiTest#backdatedReceiptRecalculatesLaterBalancesInOperationDateOrder. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-002"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "FAIL",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-07T09:56:42",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1139,
  "acId": "AC-04",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Провести +10 у D−2, +7 у D, перечитати історію, додати +5 у D−1 і повторити читання з фільтром та без нього.",
      "expectedText": "У порядку D−2, D−1, D залишки 10, 15, 22. Відбір D залишає запис із залишком 22. Підсумковий запас 22, контрольна точка без змін."
    }
  ],
  "createdAt": "2026-12-07T07:52:01.919295",
  "updatedAt": "2026-12-07T08:00:10.067521"
}
```

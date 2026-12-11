# production TC-FP-HIST-API-006-before

```json
{
  "id": 2671,
  "testId": "TC-FP-HIST-API-006",
  "title": "Ізоляція історії за правами локацій",
  "description": "FlyPointOperationHistoryApiTest#keeperCanReadOwnedPointHistoryAndIsDeniedOnAnotherUnit. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-006"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-08T17:25:28",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1141,
  "acId": "AC-06",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Комірником свого підрозділу запросити історію власної точки, потім точки іншого підрозділу з рухом того самого ресурсу.",
      "expectedText": "Власна точка повертає лише свій рядок. Запит сторонньої точки повертає 403."
    }
  ],
  "createdAt": "2026-12-07T07:55:52.78303",
  "updatedAt": "2026-12-08T15:33:39.990226"
}
```

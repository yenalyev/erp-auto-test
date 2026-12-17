# TCM evidence

```json
{
  "id": 1996,
  "testId": "TC-EQRH-API-003",
  "title": "Неавторизоване повернення відхиляється",
  "description": "Автотест: EquipmentRestoreHistoryApiTest#anonymousRestoreCannotMutate. Списати власну одиницю; ANONYMOUS надіслати AVAILABLE; прочитати стан та обидві історії. src/test/java/com/erp/tests/functional/equipment/EquipmentRestoreHistoryApiTest.java",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "SECURITY",
  "preconditions": "dev ERP; ADMIN; власні динамічні локації та обладнання; cleanup з GET.",
  "testData": null,
  "expectedResult": "401/403, статус RETIRED і обидві історії незмінні.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-EQRH-API-003"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 885,
  "acId": "AC-03",
  "featureDbId": 171,
  "featureId": "REQ-EQU-RESTORE-HISTORY",
  "featureTitle": "Повернення обладнання зі списання — історія операцій",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Списати власну одиницю; ANONYMOUS надіслати AVAILABLE; прочитати стан та обидві історії.",
      "expectedText": "401/403, статус RETIRED і обидві історії незмінні."
    }
  ],
  "createdAt": "2026-12-17T15:10:15.385777",
  "updatedAt": "2026-12-17T15:10:15.403187"
}
```

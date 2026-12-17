# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 375,
    "matched": 1,
    "created": 0,
    "updated": 1,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 375,
    "name": "AUTO equipment-return-race-dev-20261217-r1 / REQ-OPER-HIST",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 18,
    "testPlanName": "AUTO TP REQ-OPER-HIST",
    "startedAt": "2026-12-17T09:44:52.286208",
    "completedAt": "2026-12-17T09:54:24.050773",
    "createdAt": "2026-12-17T09:44:52.286398",
    "items": [
      {
        "id": 18399,
        "testId": "TC-EQ-AH-API-003",
        "title": "Історія закріплень доступна лише в межах прав на локацію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-003",
        "executedAt": "2026-12-17T11:41:56"
      }
    ]
  },
  "cases": [
    {
      "id": 1821,
      "testId": "TC-EQ-AH-API-003",
      "title": "Історія закріплень доступна лише в межах прав на локацію",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentHistoryRespectsLocationAccess. Власний reader, дві незалежні fixture локації; прямі запити через ApiExecutor.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "SECURITY",
      "preconditions": "ERP dev; ADMIN створює дві незалежні fixture і reader з equipment.read/location.read тільки на source. Cleanup: actor disabled, усі власні локації archived з повторними GET.",
      "testData": null,
      "expectedResult": "Reader з equipment.read тільки на source бачить її ADDED/ASSIGNED/RETURNED без подій ізольованої локації; прямі assignment writes повертають 403. Anonymous reads повертають 401/403. Стан та обидві історії незмінні.",
      "tags": "equipment,assignment-history,access,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:41:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 534,
      "acId": "AC-21",
      "featureDbId": 37,
      "featureId": "REQ-OPER-HIST",
      "featureTitle": "Історія операцій",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити закріплення/повернення в доступній та ізольованій локаціях; надати reader read тільки на першу.",
          "expectedText": "Ефективні права підтверджені."
        },
        {
          "stepOrder": 2,
          "actionText": "Reader GET історії без parentStorageId та GET власної одиниці; спроби POST assignment і PUT return; anonymous GET обох endpoint.",
          "expectedText": "Тільки доступна історія; writes 403; anonymous 401/403."
        },
        {
          "stepOrder": 3,
          "actionText": "ADMIN повторно читає обидві одиниці й історії після відмов.",
          "expectedText": "Точна незмінність snapshot обох локацій."
        }
      ],
      "createdAt": "2026-12-16T08:57:53.71956",
      "updatedAt": "2026-12-17T09:44:52.336518"
    }
  ]
}
```

# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 324,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 324,
    "name": "AUTO equipment-assignment-access-dev-20261216-r2 / REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-16T09:06:45.316667",
    "completedAt": "2026-12-16T09:06:45.356065",
    "createdAt": "2026-12-16T09:06:45.316786",
    "items": [
      {
        "id": 18078,
        "testId": "TC-EQ-AH-API-001",
        "title": "Закріплення і повернення утворюють спільну історію обладнання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-API-001",
        "executedAt": "2026-12-16T10:59:19"
      }
    ]
  },
  "cases": [
    {
      "id": 1322,
      "testId": "TC-EQ-AH-API-001",
      "title": "Закріплення і повернення утворюють спільну історію обладнання",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#assignmentAndReturnShareOneHistory\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentAndReturnShareOneHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T10:59:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 532,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві одиниці, локації та співробітника. Зберегти початкову історію.",
          "expectedText": "Є початковий запис «Додано»."
        },
        {
          "stepOrder": 2,
          "actionText": "Закріпити і повернути одиницю з різними примітками. Після кожної дії перечитати обидві історії.",
          "expectedText": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені."
        }
      ],
      "createdAt": "2026-11-30T15:42:15.238548",
      "updatedAt": "2026-12-16T09:06:45.360828"
    }
  ],
  "readbackVerified": true
}
```

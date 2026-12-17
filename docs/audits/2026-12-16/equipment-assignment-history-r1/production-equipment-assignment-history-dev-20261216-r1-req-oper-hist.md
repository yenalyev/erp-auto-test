# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 645,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 645,
    "name": "AUTO equipment-assignment-history-dev-20261216-r1 / REQ-OPER-HIST",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 53,
    "testPlanName": "AUTO TP REQ-OPER-HIST",
    "startedAt": "2026-12-16T09:06:36.001103",
    "completedAt": "2026-12-16T09:06:36.07809",
    "createdAt": "2026-12-16T09:06:36.001273",
    "items": [
      {
        "id": 22064,
        "testId": "TC-EQ-AH-UI-002",
        "title": "Вкладка «Обладнання» показує закріплення та повернення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-UI-002",
        "executedAt": "2026-12-16T10:51:37"
      }
    ]
  },
  "cases": [
    {
      "id": 2578,
      "testId": "TC-EQ-AH-UI-002",
      "title": "Вкладка «Обладнання» показує закріплення та повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#operationsEquipmentTabShowsAssignmentAndReturn\n\nAutomation source: src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#operationsEquipmentTabShowsAssignmentAndReturn",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "У таблиці є «Додано», по одному «Закріплено» і «Повернено» з інвентарним номером одиниці, співробітником та збереженими примітками.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQ-AH-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T10:51:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1082,
      "acId": "AC-21",
      "featureDbId": 37,
      "featureId": "REQ-OPER-HIST",
      "featureTitle": "Історія операцій",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати закріплення й повернення одиниці та відкрити «Історія операцій» → «Обладнання» для тієї ж локації й дати.",
          "expectedText": "У таблиці є «Додано», по одному «Закріплено» і «Повернено» з інвентарним номером одиниці, співробітником та збереженими примітками."
        }
      ],
      "createdAt": "2026-11-30T15:40:11.967924",
      "updatedAt": "2026-12-16T09:06:36.087803"
    }
  ],
  "readbackVerified": true
}
```

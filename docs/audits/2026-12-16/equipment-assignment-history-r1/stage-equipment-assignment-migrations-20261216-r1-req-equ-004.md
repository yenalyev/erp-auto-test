# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 326,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 326,
    "name": "AUTO equipment-assignment-migrations-20261216-r1 / REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "windows-runner",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-16T09:07:02.178637",
    "completedAt": "2026-12-16T09:07:02.235835",
    "createdAt": "2026-12-16T09:07:02.178703",
    "items": [
      {
        "id": 18080,
        "testId": "TC-EQ-AH-MIG-001",
        "title": "V228 переносить кожне старе закріплення та повернення без дублів",
        "status": "BLOCKED",
        "actualResult": "[test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nFile C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\scripts\\test-equipment-assignment-backfill.ps1 cannot be loaded because \r\nrunning scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.c\r\nom/fwlink/?LinkID=135170.\r\n    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException\r\n    + FullyQualifiedErrorId : UnauthorizedAccess\r\n] \r\nexpected: 0\r\n but was: 1",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-MIG-001",
        "executedAt": "2026-12-16T11:02:19"
      },
      {
        "id": 18081,
        "testId": "TC-EQ-AH-MIG-002",
        "title": "V249 видаляє legacy таблицю без зміни єдиної історії",
        "status": "BLOCKED",
        "actualResult": "[test-equipment-assignment-drop.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nFile C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\scripts\\test-equipment-assignment-drop.ps1 cannot be loaded because runn\r\ning scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.com/f\r\nwlink/?LinkID=135170.\r\n    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException\r\n    + FullyQualifiedErrorId : UnauthorizedAccess\r\n] \r\nexpected: 0\r\n but was: 1",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-MIG-002",
        "executedAt": "2026-12-16T11:02:20"
      }
    ]
  },
  "cases": [
    {
      "id": 1326,
      "testId": "TC-EQ-AH-MIG-001",
      "title": "V228 переносить кожне старе закріплення та повернення без дублів",
      "description": "CPMA-1235. scripts/test-equipment-assignment-backfill.ps1\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#backfillPreservesEveryAssignmentExactlyOnce; scripts/test-equipment-assignment-backfill.ps1 -Revision <backend-SHA>",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Тимчасовий PostgreSQL 17 із синтетичними даними, доступ до Git-ревізії V228.",
      "testData": null,
      "expectedResult": "Кожна подія присутня рівно один раз із датою, співробітником і приміткою. Контрольне додавання збережено.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-MIG-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "BLOCKED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:02:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 533,
      "acId": "AC-07",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити у тимчасовому PostgreSQL старі закріплення, частково заповнену історію та контрольне додавання.",
          "expectedText": "Є одиниця з двома закріпленнями з інтервалом 6 секунд та одним записом «Закріплено»."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати оригінальну V228 двічі та порівняти точну множину записів після кожного запуску.",
          "expectedText": "Кожна подія присутня рівно один раз із датою, співробітником і приміткою. Контрольне додавання збережено."
        }
      ],
      "createdAt": "2026-11-30T15:42:40.265275",
      "updatedAt": "2026-12-16T09:07:02.21539"
    },
    {
      "id": 1820,
      "testId": "TC-EQ-AH-MIG-002",
      "title": "V249 видаляє legacy таблицю без зміни єдиної історії",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#dropPreservesUnifiedHistoryAndSiblings; scripts/test-equipment-assignment-drop.ps1 -Revision <backend-SHA>. Перевіряє DROP окремо від повноти V228; production rollout не відтворюється.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "REGRESSION",
      "preconditions": "Тимчасовий PostgreSQL 17.0, без мережі й volumes; синтетичний fixture; оригінальні V228 та V249 із явно вказаної ревізії. Контейнер --rm. Production prerequisite перевіряється окремо.",
      "testData": null,
      "expectedResult": "Після V249 таблиця equipment_assignment відсутня; усі рядки єдиної історії, обладнання та співробітників точно дорівнюють snapshot перед DROP. Повтор V249 безпечний.",
      "tags": "equipment,assignment-history,migration,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-MIG-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "BLOCKED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:02:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 787,
      "acId": "AC-08",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити синтетичну legacy БД, застосувати V228, зберегти фактичну історію та сусідні дані.",
          "expectedText": "Snapshot відображає фактичні дані; повноту backfill оцінює окремий TC-EQ-AH-MIG-001."
        },
        {
          "stepOrder": 2,
          "actionText": "Застосувати V249 двічі й після кожного запуску порівняти повні набори рядків.",
          "expectedText": "Старої таблиці немає, snapshot не змінено, обидва виклики успішні."
        }
      ],
      "createdAt": "2026-12-16T08:55:47.314218",
      "updatedAt": "2026-12-16T09:07:02.239427"
    }
  ],
  "readbackVerified": true
}
```

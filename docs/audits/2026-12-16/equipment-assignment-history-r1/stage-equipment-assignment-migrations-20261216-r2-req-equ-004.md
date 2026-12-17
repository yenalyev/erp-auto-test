# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 327,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 327,
    "name": "AUTO equipment-assignment-migrations-20261216-r2 / REQ-EQU-004",
    "status": "COMPLETED",
    "environment": "isolated-postgresql-17",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 10,
    "testPlanName": "AUTO TP REQ-EQU-004",
    "startedAt": "2026-12-16T09:07:12.626855",
    "completedAt": "2026-12-16T09:07:12.69057",
    "createdAt": "2026-12-16T09:07:12.627135",
    "items": [
      {
        "id": 18082,
        "testId": "TC-EQ-AH-MIG-001",
        "title": "V228 переносить кожне старе закріплення та повернення без дублів",
        "status": "FAIL",
        "actualResult": "[test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE INDEX\nCREATE TABLE\nSET\nINSERT 0 2\nINSERT 0 1\nINSERT 0 3\nINSERT 0 5\nINSERT 0 5\nCREATE VIEW\nCREATE VIEW\nBEGIN\nUPDATE 0\nSELECT 5\nSELECT 4\nSELECT 5\nSELECT 3\nINSERT 0 1\nINSERT 0 3\nUPDATE 4\nUPDATE 0\nUPDATE 9\nUPDATE 0\nCOMMIT\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b\n missing     |            2 |         102 | 2026-01-01 10:00:00+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n surplus     |            1 |         102 | 2026-01-01 08:00:03+00 | ASSIGNED  | Note B  | actor-b\n surplus     |            2 |         102 | 2026-01-01 09:00:03+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\nSELECT 8\nBEGIN\nUPDATE 0\nSELECT 5\nSELECT 8\nSELECT 5\nSELECT 3\nINSERT 0 0\nINSERT 0 0\nUPDATE 0\nUPDATE 0\nUPDATE 0\nUPDATE 0\nCOMMIT\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b\n missing     |            2 |         102 | 2026-01-01 10:00:00+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n surplus     |            1 |         102 | 2026-01-01 08:00:03+00 | ASSIGNED  | Note B  | actor-b\n surplus     |            2 |         102 | 2026-01-01 09:00:03+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\nERROR:  CPMA-1235 migration did not preserve history exactly once\nCONTEXT:  PL/pgSQL function inline_code_block line 9 at RAISE\n] \r\nexpected: 0\r\n but was: 3",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-MIG-001",
        "executedAt": "2026-12-16T11:04:47"
      },
      {
        "id": 18083,
        "testId": "TC-EQ-AH-MIG-002",
        "title": "V249 видаляє legacy таблицю без зміни єдиної історії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQ-AH-MIG-002",
        "executedAt": "2026-12-16T11:04:53"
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:04:47",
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
      "updatedAt": "2026-12-16T09:07:12.668762"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T11:04:53",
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
      "updatedAt": "2026-12-16T09:07:12.693721"
    }
  ],
  "readbackVerified": true
}
```

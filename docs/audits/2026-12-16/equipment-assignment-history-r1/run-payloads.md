# Actual automated run payloads

```json
[
  {
    "featureBusinessId": "REQ-EQU-004",
    "remoteRunId": "equipment-assignment-history-dev-20261216-r1-req-equ-004",
    "runName": "equipment-assignment-history-dev-20261216-r1 / REQ-EQU-004",
    "environment": "dev",
    "suite": "equipment-history",
    "buildName": "backend-ref-c81ebdd; dev-deployment-sha-unverified",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-API-001",
        "status": "PASS",
        "durationMs": 8551,
        "executedAt": "2026-12-16T10:50:55",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-EQ-AH-API-002",
        "status": "FAIL",
        "durationMs": 7085,
        "executedAt": "2026-12-16T10:51:16",
        "errorMessage": "\r\nMultiple Failures (3 failures)\r\n-- failure 1 --\r\nExpected size: 1 but was: 2 in:\r\n[\"eqcomment-e0b638b2 A\", \"eqcomment-e0b638b2 B\"]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:105)\r\n-- failure 2 --\r\nExpected size: 3 but was: 4 in:\r\n[EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.676Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 A),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:19.674Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=RETURNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 повернуто від eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 B),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:18.740Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ASSIGNED, message=Основний засіб eqcomment-e0b638b2 concurrent-return інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4 закріплено за eqcomment-e0b638b2-employee, invoiceNumber=null, invoiceDownloadUrl=null, comment=eqcomment-e0b638b2 видано),\r\n    EquipmentHistoryResponse(dateTime=2026-12-16T08:51:16.958Z, equipment=SimpleEntityResponse(id=3857, name=eqcomment-e0b638b2 concurrent-return, notes=null), storage=SimpleEntityResponse(id=17041, name=eqcomment-e0b638b2-source-loc_1797411075118_T3, notes=null), operation=ADDED, message=Додано основний засіб eqcomment-e0b638b2 concurrent-return, інв.номер INV-1c03a369-b4a7-433a-9f3c-aeb9ef970de4, invoiceNumber=null, invoiceDownloadUrl=null, comment=null)]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:106)\r\n-- failure 3 --\r\nExpecting actual:\r\n  [\"RETURNED\", \"RETURNED\"]\r\nto contain exactly (and in same order):\r\n  [\"RETURNED\"]\r\nbut some elements were not expected:\r\n  [\"RETURNED\"]\r\nat EquipmentAssignmentHistoryApiTest.concurrentReturnCreatesOneHistoryEvent(EquipmentAssignmentHistoryApiTest.java:107)"
      },
      {
        "testCaseId": "TC-EQ-AH-UI-001",
        "status": "PASS",
        "durationMs": 7822,
        "executedAt": "2026-12-16T10:51:51",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-OPER-HIST",
    "remoteRunId": "equipment-assignment-history-dev-20261216-r1-req-oper-hist",
    "runName": "equipment-assignment-history-dev-20261216-r1 / REQ-OPER-HIST",
    "environment": "dev",
    "suite": "equipment-history",
    "buildName": "backend-ref-c81ebdd; dev-deployment-sha-unverified",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-UI-002",
        "status": "PASS",
        "durationMs": 4107,
        "executedAt": "2026-12-16T10:51:37",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-004",
    "remoteRunId": "equipment-assignment-access-dev-20261216-r2-req-equ-004",
    "runName": "equipment-assignment-access-dev-20261216-r2 / REQ-EQU-004",
    "environment": "dev",
    "suite": "equipment-history",
    "buildName": "backend-ref-c81ebdd; dev-deployment-sha-unverified",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-API-001",
        "status": "PASS",
        "durationMs": 8284,
        "executedAt": "2026-12-16T10:59:19",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-OPER-HIST",
    "remoteRunId": "equipment-assignment-access-dev-20261216-r2-req-oper-hist",
    "runName": "equipment-assignment-access-dev-20261216-r2 / REQ-OPER-HIST",
    "environment": "dev",
    "suite": "equipment-history",
    "buildName": "backend-ref-c81ebdd; dev-deployment-sha-unverified",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-API-003",
        "status": "PASS",
        "durationMs": 25207,
        "executedAt": "2026-12-16T10:59:40",
        "errorMessage": null
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-004",
    "remoteRunId": "equipment-assignment-migrations-20261216-r1-req-equ-004",
    "runName": "equipment-assignment-migrations-20261216-r1 / REQ-EQU-004",
    "environment": "windows-runner",
    "suite": "equipment-assignment-migrations",
    "buildName": "backend-c81ebdd",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-MIG-001",
        "status": "BLOCKED",
        "durationMs": 938,
        "executedAt": "2026-12-16T11:02:19",
        "errorMessage": "[test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nFile C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\scripts\\test-equipment-assignment-backfill.ps1 cannot be loaded because \r\nrunning scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.c\r\nom/fwlink/?LinkID=135170.\r\n    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException\r\n    + FullyQualifiedErrorId : UnauthorizedAccess\r\n] \r\nexpected: 0\r\n but was: 1"
      },
      {
        "testCaseId": "TC-EQ-AH-MIG-002",
        "status": "BLOCKED",
        "durationMs": 525,
        "executedAt": "2026-12-16T11:02:20",
        "errorMessage": "[test-equipment-assignment-drop.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nFile C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\scripts\\test-equipment-assignment-drop.ps1 cannot be loaded because runn\r\ning scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.com/f\r\nwlink/?LinkID=135170.\r\n    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException\r\n    + FullyQualifiedErrorId : UnauthorizedAccess\r\n] \r\nexpected: 0\r\n but was: 1"
      }
    ]
  },
  {
    "featureBusinessId": "REQ-EQU-004",
    "remoteRunId": "equipment-assignment-migrations-20261216-r2-req-equ-004",
    "runName": "equipment-assignment-migrations-20261216-r2 / REQ-EQU-004",
    "environment": "isolated-postgresql-17",
    "suite": "equipment-assignment-migrations",
    "buildName": "backend-c81ebdd",
    "results": [
      {
        "testCaseId": "TC-EQ-AH-MIG-001",
        "status": "FAIL",
        "durationMs": 6471,
        "executedAt": "2026-12-16T11:04:47",
        "errorMessage": "[test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d\r\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE TABLE\nCREATE INDEX\nCREATE TABLE\nSET\nINSERT 0 2\nINSERT 0 1\nINSERT 0 3\nINSERT 0 5\nINSERT 0 5\nCREATE VIEW\nCREATE VIEW\nBEGIN\nUPDATE 0\nSELECT 5\nSELECT 4\nSELECT 5\nSELECT 3\nINSERT 0 1\nINSERT 0 3\nUPDATE 4\nUPDATE 0\nUPDATE 9\nUPDATE 0\nCOMMIT\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b\n missing     |            2 |         102 | 2026-01-01 10:00:00+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n surplus     |            1 |         102 | 2026-01-01 08:00:03+00 | ASSIGNED  | Note B  | actor-b\n surplus     |            2 |         102 | 2026-01-01 09:00:03+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\nSELECT 8\nBEGIN\nUPDATE 0\nSELECT 5\nSELECT 8\nSELECT 5\nSELECT 3\nINSERT 0 0\nINSERT 0 0\nUPDATE 0\nUPDATE 0\nUPDATE 0\nUPDATE 0\nCOMMIT\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n missing     |            1 |         102 | 2026-01-01 08:00:06+00 | ASSIGNED  | Note B  | actor-b\n missing     |            2 |         102 | 2026-01-01 10:00:00+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\n discrepancy | equipment_id | assignee_id |       date_time        | operation | comment | created_by \n-------------+--------------+-------------+------------------------+-----------+---------+------------\n surplus     |            1 |         102 | 2026-01-01 08:00:03+00 | ASSIGNED  | Note B  | actor-b\n surplus     |            2 |         102 | 2026-01-01 09:00:03+00 | ASSIGNED  | Note D  | actor-b\n(2 rows)\n\nERROR:  CPMA-1235 migration did not preserve history exactly once\nCONTEXT:  PL/pgSQL function inline_code_block line 9 at RAISE\n] \r\nexpected: 0\r\n but was: 3"
      },
      {
        "testCaseId": "TC-EQ-AH-MIG-002",
        "status": "PASS",
        "durationMs": 6262,
        "executedAt": "2026-12-16T11:04:53",
        "errorMessage": null
      }
    ]
  }
]
```

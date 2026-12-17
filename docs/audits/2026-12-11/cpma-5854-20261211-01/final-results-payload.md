# final actual results

```json
{
  "projectId": 1,
  "runName": "CPMA-5854 final dev 20261211",
  "environment": "dev",
  "suite": "equipment-bulk-edit",
  "buildName": "Maven",
  "remoteRunId": "cpma-5854-dev-20261211-03-final",
  "importSource": "RUNNER_FALLBACK",
  "results": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 13256,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:28:51"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 8145,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:29:18"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 8144,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:29:38"
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 30221,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:29:57"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "PASS",
      "durationMs": 14610,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:30:43"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "FAIL",
      "durationMs": 28135,
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Довга назва й кількість залишаються всередині модалки] \r\nExpecting actual:\r\n  1428.0625\r\nto be less than or equal to:\r\n  864.0 \r\nat EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:69)\r\n-- failure 2 --\r\n[Бейджі залишаються всередині модалки] \r\nExpecting actual:\r\n  1441.0625\r\nto be less than or equal to:\r\n  864.0 \r\nat EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:72)",
      "executedAt": "2026-12-11T17:31:10"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "FAIL",
      "durationMs": 8945,
      "errorMessage": "\r\nexpected: \"page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CDESC%2Cignorecase\"\r\n but was: \"page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CASC%2Cignorecase\"",
      "executedAt": "2026-12-11T17:31:56"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "PASS",
      "durationMs": 13839,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:32:17"
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 7527,
      "errorMessage": null,
      "executedAt": "2026-12-11T17:32:44"
    }
  ]
}
```

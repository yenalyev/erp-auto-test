# production-cpma-5854-dev-20261211-03-final-results

```json
{
  "importResult": {
    "runId": 566,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 566,
    "name": "AUTO CPMA-5854 final dev 20261211",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-11T15:35:15.887763",
    "completedAt": "2026-12-11T15:35:16.341096",
    "createdAt": "2026-12-11T15:35:15.887875",
    "items": [
      {
        "id": 21581,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-11T17:28:51"
      },
      {
        "id": 21582,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-11T17:29:38"
      },
      {
        "id": 21583,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-11T17:29:57"
      },
      {
        "id": 21584,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-11T17:29:18"
      },
      {
        "id": 21585,
        "testId": "TC-EQU-BULK-UI-001",
        "title": "Одиниці, згорнутий список, ellipsis і прокрутка",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Довга назва й кількість залишаються всередині модалки] \r\nExpecting actual:\r\n  1428.0625\r\nto be less than or equal to:\r\n  864.0 \r\nat EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:69)\r\n-- failure 2 --\r\n[Бейджі залишаються всередині модалки] \r\nExpecting actual:\r\n  1441.0625\r\nto be less than or equal to:\r\n  864.0 \r\nat EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:72)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-001",
        "executedAt": "2026-12-11T17:31:10"
      },
      {
        "id": 21586,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-002",
        "executedAt": "2026-12-11T17:30:43"
      },
      {
        "id": 21587,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела, збереження, фільтри й сортування",
        "status": "FAIL",
        "actualResult": "\r\nexpected: \"page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CDESC%2Cignorecase\"\r\n but was: \"page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CASC%2Cignorecase\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-11T17:31:56"
      },
      {
        "id": 21588,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-004",
        "executedAt": "2026-12-11T17:32:44"
      },
      {
        "id": 21589,
        "testId": "TC-EQU-BULK-UI-005",
        "title": "Читач не бачить масове редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-005",
        "executedAt": "2026-12-11T17:32:17"
      }
    ]
  }
}
```

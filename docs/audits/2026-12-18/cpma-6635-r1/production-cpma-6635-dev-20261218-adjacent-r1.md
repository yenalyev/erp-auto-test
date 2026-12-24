# CPMA-6635 evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 798,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 798,
    "name": "AUTO Equipment service requests / adjacent-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-18T09:25:25.198645",
    "completedAt": "2026-12-18T09:25:25.611223",
    "createdAt": "2026-12-18T09:25:25.198747",
    "items": [
      {
        "id": 22946,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-18T11:12:51"
      },
      {
        "id": 22947,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-18T11:13:52"
      },
      {
        "id": 22948,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-18T11:14:50"
      },
      {
        "id": 22949,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-18T11:13:24"
      },
      {
        "id": 22950,
        "testId": "TC-EQU-BULK-UI-001",
        "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-001",
        "executedAt": "2026-12-18T11:16:28"
      },
      {
        "id": 22951,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "FAIL",
        "actualResult": "ЗАСТАРІЛИЙ ТЕСТОВИЙ ДОВІДНИК: очікував 5 radio, але погоджена 16.12 REQ-EQU-PERSONAL додала шосте Особисте. Це не дефект CPMA-6635. Assert оновлено до всіх 6 опцій із перевіркою одноосібного вибору кожної; повтор adjacent-r2.\nLocator expected to have count: 5\nReceived: 6\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").locator(\"[role=radio]\")\n    9 × locator resolved to 6 elements\n      - unexpected value \"6\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-002",
        "executedAt": "2026-12-18T11:15:24"
      },
      {
        "id": 22952,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела: збереження фільтрів і Назва DESC після масового редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-18T11:17:07"
      },
      {
        "id": 22953,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-004",
        "executedAt": "2026-12-18T11:18:10"
      },
      {
        "id": 22954,
        "testId": "TC-EQU-BULK-UI-005",
        "title": "Читач не бачить масове редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-005",
        "executedAt": "2026-12-18T11:17:46"
      }
    ]
  },
  "readbackVerified": true
}
```

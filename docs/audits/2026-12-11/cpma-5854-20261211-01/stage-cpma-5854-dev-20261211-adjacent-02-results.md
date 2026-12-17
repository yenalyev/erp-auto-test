# stage-cpma-5854-dev-20261211-adjacent-02-results

```json
{
  "importResult": {
    "runId": 266,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 266,
    "name": "AUTO CPMA-5854 adjacent retest: stale endpoint wait",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 60,
    "testPlanName": "AUTO TP REQ-EQU-002",
    "startedAt": "2026-12-11T15:47:01.240325",
    "completedAt": "2026-12-11T15:47:01.503234",
    "createdAt": "2026-12-11T15:47:01.240494",
    "items": [
      {
        "id": 17738,
        "testId": "TC-EQU-QTY-API-001",
        "title": "Задані три одиниці з унікальними номерами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-001",
        "executedAt": "2026-12-11T17:38:49"
      },
      {
        "id": 17739,
        "testId": "TC-EQU-QTY-API-002",
        "title": "Відхилення невалідної кількості без часткового запису",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-002",
        "executedAt": "2026-12-11T17:38:58"
      },
      {
        "id": 17740,
        "testId": "TC-EQU-QTY-API-003",
        "title": "Унікальність інвентарних номерів при одночасному створенні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-003",
        "executedAt": "2026-12-11T17:38:54"
      },
      {
        "id": 17741,
        "testId": "TC-EQU-QTY-UI-001",
        "title": "Початковий стан і розміщення поля «Кількість»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-001",
        "executedAt": "2026-12-11T17:39:21"
      },
      {
        "id": 17742,
        "testId": "TC-EQU-QTY-UI-002",
        "title": "Тултіп інфозначка біля поля «Кількість»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-002",
        "executedAt": "2026-12-11T17:40:05"
      },
      {
        "id": 17743,
        "testId": "TC-EQU-QTY-UI-003",
        "title": "Доступність кількості та мінімум 1",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-003",
        "executedAt": "2026-12-11T17:39:24"
      },
      {
        "id": 17744,
        "testId": "TC-EQU-QTY-UI-004",
        "title": "Три одиниці та одна серійна позиція в одному отриманні",
        "status": "FAIL",
        "actualResult": "Test wait used legacy /equipment endpoint; actual UI receipt /equipment/receipts succeeded; cleanup passed. Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-004",
        "executedAt": "2026-12-11T17:39:30"
      }
    ]
  }
}
```

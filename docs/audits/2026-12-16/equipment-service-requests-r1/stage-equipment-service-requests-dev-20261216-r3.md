# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 349,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 349,
    "name": "AUTO Equipment service requests / r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:31:55.664827",
    "completedAt": "2026-12-16T13:31:55.735653",
    "createdAt": "2026-12-16T13:31:55.664909",
    "items": [
      {
        "id": 18305,
        "testId": "TC-EQU-SREQ-API-012",
        "title": "Позначене майно входить у лічильники й фільтри служби",
        "status": "FAIL",
        "actualResult": "Помилка тесту: query search у assets підтримує інвентарний/серійний номер; прибрано зайвий пошук за назвою в сценарії location filter. Повтор — r5.\n\r\nExpecting actual:\r\n  []\r\nto contain exactly (and in same order):\r\n  [3924L]\r\nbut could not find the following elements:\r\n  [3924L]\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-012",
        "executedAt": "2026-12-16T15:20:17"
      },
      {
        "id": 18306,
        "testId": "TC-EQU-SREQ-API-013",
        "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-013",
        "executedAt": "2026-12-16T15:19:53"
      }
    ]
  },
  "readbackVerified": true
}
```

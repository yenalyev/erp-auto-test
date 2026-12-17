# stage-relocation-quick-fill-dev-r3-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 383,
    "name": "AUTO Видача: швидке наповнення total партії — relocation-quick-fill-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 71,
    "testPlanName": "AUTO TP REQ-WMS-001-01-03",
    "startedAt": "2026-12-17T10:42:45.331314",
    "completedAt": "2026-12-17T10:42:45.799125",
    "createdAt": "2026-12-17T10:42:45.331502",
    "items": [
      {
        "id": 18440,
        "testId": "TC-REL-QF-API-001",
        "title": "Конкурентна видача максимуму не списує партію двічі",
        "status": "FAIL",
        "actualResult": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:45)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-001",
        "executedAt": "2026-12-17T12:39:35"
      },
      {
        "id": 18441,
        "testId": "TC-REL-QF-API-002",
        "title": "Сумісні конкурентні видачі зберігаються без втрати змін",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-002",
        "executedAt": "2026-12-17T12:39:39"
      },
      {
        "id": 18442,
        "testId": "TC-REL-QF-API-003",
        "title": "Права видачі обмежені власними динамічними локаціями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-003",
        "executedAt": "2026-12-17T12:39:43"
      },
      {
        "id": 18443,
        "testId": "TC-REL-QF-UI-001",
        "title": "Максимум партії: точність, повторний клік та ізоляція поля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-001",
        "executedAt": "2026-12-17T12:38:10"
      },
      {
        "id": 18444,
        "testId": "TC-REL-QF-UI-002",
        "title": "Наступна партія заповнює лише попередні порожні поля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-002",
        "executedAt": "2026-12-17T12:38:21"
      },
      {
        "id": 18445,
        "testId": "TC-REL-QF-UI-003",
        "title": "Згортання, зняття вибору та перевищення залишку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-003",
        "executedAt": "2026-12-17T12:38:31"
      },
      {
        "id": 18446,
        "testId": "TC-REL-QF-UI-004",
        "title": "Реальна видача зберігає вибрані партії і точні залишки",
        "status": "FAIL",
        "actualResult": "Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-004",
        "executedAt": "2026-12-17T12:38:39"
      }
    ]
  },
  "importResponse": {
    "runId": 383,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-REL-QF-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-REL-QF-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-REL-QF-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-REL-QF-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-REL-QF-API-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-REL-QF-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-REL-QF-API-003",
      "executionStatus": "PASS"
    }
  ]
}
```

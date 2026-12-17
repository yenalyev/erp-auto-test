# production-relocation-quick-fill-dev-r2-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 708,
    "name": "AUTO Видача: швидке наповнення total партії — relocation-quick-fill-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 131,
    "testPlanName": "AUTO TP REQ-WMS-001-01-03",
    "startedAt": "2026-12-17T10:36:13.629159",
    "completedAt": "2026-12-17T10:36:13.997865",
    "createdAt": "2026-12-17T10:36:13.629343",
    "items": [
      {
        "id": 22402,
        "testId": "TC-REL-QF-API-001",
        "title": "Конкурентна видача максимуму не списує партію двічі",
        "status": "FAIL",
        "actualResult": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  500\nto be in:\n  [400, 409, 412]\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:41)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-001",
        "executedAt": "2026-12-17T12:34:11"
      },
      {
        "id": 22403,
        "testId": "TC-REL-QF-API-002",
        "title": "Сумісні конкурентні видачі зберігаються без втрати змін",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-002",
        "executedAt": "2026-12-17T12:34:12"
      },
      {
        "id": 22404,
        "testId": "TC-REL-QF-API-003",
        "title": "Права видачі обмежені власними динамічними локаціями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-003",
        "executedAt": "2026-12-17T12:34:17"
      },
      {
        "id": 22405,
        "testId": "TC-REL-QF-UI-001",
        "title": "Максимум партії: точність, повторний клік та ізоляція поля",
        "status": "FAIL",
        "actualResult": "Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-001",
        "executedAt": "2026-12-17T12:31:22"
      },
      {
        "id": 22406,
        "testId": "TC-REL-QF-UI-002",
        "title": "Наступна партія заповнює лише попередні порожні поля",
        "status": "FAIL",
        "actualResult": "Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-002",
        "executedAt": "2026-12-17T12:31:58"
      },
      {
        "id": 22407,
        "testId": "TC-REL-QF-UI-003",
        "title": "Згортання, зняття вибору та перевищення залишку",
        "status": "FAIL",
        "actualResult": "Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-003",
        "executedAt": "2026-12-17T12:32:34"
      },
      {
        "id": 22408,
        "testId": "TC-REL-QF-UI-004",
        "title": "Реальна видача зберігає вибрані партії і точні залишки",
        "status": "FAIL",
        "actualResult": "Timeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-UI-004",
        "executedAt": "2026-12-17T12:33:10"
      }
    ]
  },
  "importResponse": {
    "runId": 708,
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
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-REL-QF-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-REL-QF-UI-003",
      "executionStatus": "FAIL"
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

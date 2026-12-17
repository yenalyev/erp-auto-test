# production-relocation-max-concurrency-dev-r1-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 744,
    "name": "AUTO Видача: швидке наповнення total партії — relocation-max-concurrency-dev-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 131,
    "testPlanName": "AUTO TP REQ-WMS-001-01-03",
    "startedAt": "2026-12-17T14:32:13.257169",
    "completedAt": "2026-12-17T14:32:13.435179",
    "createdAt": "2026-12-17T14:32:13.257272",
    "items": [
      {
        "id": 22606,
        "testId": "TC-REL-QF-API-001",
        "title": "Конкурентна видача максимуму не списує партію двічі",
        "status": "FAIL",
        "actualResult": "[List check single element] (1 failure)\n-- failure 1 --\nExpecting actual:\n  \"{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для receipt-24b4701c-product_1797517763636_T1\"]}]}\"\nto contain pattern:\n  \"(?iu)(залишк|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)\"\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$3(RelocationBatchQuickFillApiTest.java:66)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-001",
        "executedAt": "2026-12-17T16:29:51"
      },
      {
        "id": 22607,
        "testId": "TC-REL-QF-API-002",
        "title": "Сумісні конкурентні видачі зберігаються без втрати змін",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-002",
        "executedAt": "2026-12-17T16:29:55"
      },
      {
        "id": 22608,
        "testId": "TC-REL-QF-API-003",
        "title": "Права видачі обмежені власними динамічними локаціями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-QF-API-003",
        "executedAt": "2026-12-17T16:29:59"
      }
    ]
  },
  "importResponse": {
    "runId": 744,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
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

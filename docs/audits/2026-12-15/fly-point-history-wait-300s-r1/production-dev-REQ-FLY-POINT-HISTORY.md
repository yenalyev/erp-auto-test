# production dev-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 602,
    "name": "AUTO Історія операцій точки — dev — fp-wait300-dev-20261215-r1-dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 110,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-15T10:11:55.222439",
    "completedAt": "2026-12-15T10:11:55.331476",
    "createdAt": "2026-12-15T10:11:55.222585",
    "items": [
      {
        "id": 21835,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "FAIL",
        "actualResult": "History balances did not converge within 300 seconds; expected={32968=13, 32971=18, 32970=3}; lastResponse={\"content\":[{\"date\":\"2026-12-15\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":5.0,\"totalOut\":0,\"balanceStart\":13.0,\"balanceEnd\":18.0,\"operations\":[{\"id\":286100,\"dateTime\":\"2026-12-14T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32971,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":5.0,\"direction\":\"IN\",\"balanceAfter\":18.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-14\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":10.0,\"totalOut\":0,\"balanceStart\":3.0,\"balanceEnd\":13.0,\"operations\":[{\"id\":286094,\"dateTime\":\"2026-12-13T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32968,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":10.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-13\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"totalIn\":3.0,\"totalOut\":0,\"balanceStart\":null,\"balanceEnd\":3.0,\"operations\":[{\"id\":286098,\"dateTime\":\"2026-12-12T22:00:00Z\",\"resource\":{\"id\":18093,\"name\":\"fp-history-race-_1797329059932_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32970,\"otherStorage\":{\"id\":16660,\"name\":\"fp-history-supplier--loc_1797329059110_T1\"},\"amount\":3.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":3,\"totalPages\":1}}",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-15T12:04:19"
      }
    ]
  },
  "importResponse": {
    "runId": 602,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "FAIL"
    }
  ]
}
```

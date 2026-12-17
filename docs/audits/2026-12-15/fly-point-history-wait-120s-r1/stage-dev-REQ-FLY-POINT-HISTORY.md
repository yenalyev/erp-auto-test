# stage dev-REQ-FLY-POINT-HISTORY

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 279,
    "name": "AUTO Історія операцій точки — dev — fp-wait120-dev-20261215-r1-dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 44,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-15T10:10:45.133512",
    "completedAt": "2026-12-15T10:10:45.303061",
    "createdAt": "2026-12-15T10:10:45.133906",
    "items": [
      {
        "id": 17843,
        "testId": "TC-FP-HIST-API-002",
        "title": "Надходження заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-002",
        "executedAt": "2026-12-15T11:56:06"
      },
      {
        "id": 17844,
        "testId": "TC-FP-HIST-API-004",
        "title": "Паралельні отримання зі спільним ресурсом і різними датами",
        "status": "FAIL",
        "actualResult": "History balances did not converge within 120 seconds; expected={32963=3, 32964=18, 32961=13}; lastResponse={\"content\":[{\"date\":\"2026-12-15\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":5.0,\"totalOut\":0,\"balanceStart\":13.0,\"balanceEnd\":18.0,\"operations\":[{\"id\":286074,\"dateTime\":\"2026-12-14T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32964,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":5.0,\"direction\":\"IN\",\"balanceAfter\":18.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-14\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":10.0,\"totalOut\":0,\"balanceStart\":3.0,\"balanceEnd\":13.0,\"operations\":[{\"id\":286068,\"dateTime\":\"2026-12-13T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32961,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":10.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]},{\"date\":\"2026-12-13\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"totalIn\":3.0,\"totalOut\":0,\"balanceStart\":null,\"balanceEnd\":3.0,\"operations\":[{\"id\":286072,\"dateTime\":\"2026-12-12T22:00:00Z\",\"resource\":{\"id\":18091,\"name\":\"fp-history-race-_1797328684381_T1\"},\"unit\":\"шт\",\"operation\":\"ADDED\",\"operationSource\":\"RELOCATION\",\"operationId\":32963,\"otherStorage\":{\"id\":16644,\"name\":\"fp-history-supplier--loc_1797328548776_T1\"},\"amount\":3.0,\"direction\":\"IN\",\"balanceAfter\":13.0,\"comment\":\"erp-auto-test external receive\"}]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":3,\"totalPages\":1}}",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-004",
        "executedAt": "2026-12-15T11:58:04"
      },
      {
        "id": 17845,
        "testId": "TC-FP-HIST-API-008",
        "title": "Видача заднім числом перераховує наступні залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-008",
        "executedAt": "2026-12-15T11:55:49"
      },
      {
        "id": 17846,
        "testId": "TC-FP-HIST-API-011",
        "title": "Денні залишки: формула 15+20−7=28 і перенесення на наступний день",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-011",
        "executedAt": "2026-12-15T11:57:04"
      },
      {
        "id": 17847,
        "testId": "TC-FP-HIST-UI-004",
        "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-004",
        "executedAt": "2026-12-15T12:00:35"
      }
    ]
  },
  "importResponse": {
    "runId": 279,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-FP-HIST-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-011",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-FP-HIST-API-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-FP-HIST-UI-004",
      "executionStatus": "PASS"
    }
  ]
}
```

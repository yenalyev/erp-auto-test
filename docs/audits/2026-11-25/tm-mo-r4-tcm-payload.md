# CPMA-568 | Результати dev для імпорту в TCM

Дані звірено з TestNG r4. У payload є лише ідентифікатори кейсів, статуси й тривалість тестів.

```json
{
  "remoteRunId": "tm-mo-20261125-r4",
  "runName": "CPMA-568: two equal outputs",
  "environment": "dev",
  "suite": "tech-map-multi-output",
  "destinations": [
    {
      "url": "http://tcm.local",
      "projectId": 1,
      "featureId": 202
    },
    {
      "url": "http://localhost:18100",
      "projectId": 1,
      "featureId": 200
    }
  ],
  "results": [
    {
      "testCaseId": "TC-TM-MO-API-005",
      "status": "PASS",
      "durationMs": 26072
    },
    {
      "testCaseId": "TC-TM-MO-API-006",
      "status": "PASS",
      "durationMs": 15564
    },
    {
      "testCaseId": "TC-TM-MO-API-004",
      "status": "PASS",
      "durationMs": 13704
    },
    {
      "testCaseId": "TC-TM-MO-API-003",
      "status": "PASS",
      "durationMs": 7108
    },
    {
      "testCaseId": "TC-TM-MO-API-001",
      "status": "PASS",
      "durationMs": 2505
    },
    {
      "testCaseId": "TC-TM-MO-API-002",
      "status": "PASS",
      "durationMs": 3444
    },
    {
      "testCaseId": "TC-TM-MO-UI-001",
      "status": "PASS",
      "durationMs": 12927
    }
  ]
}
```

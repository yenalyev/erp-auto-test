# transport-requests-dev-r6-actual-results

```json
{
  "payload": {
    "remoteRunId": "transport-requests-dev-r6",
    "environment": "dev",
    "suite": "transport-requests",
    "runName": "Заявки на транспорт — transport-requests-dev-r6",
    "results": [
      {
        "testCaseId": "TC-TR-UI-007",
        "status": "PASS",
        "durationMs": 20684,
        "executedAt": "2026-12-17T13:46:57",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-API-009",
        "status": "FAIL",
        "durationMs": 6363,
        "executedAt": "2026-12-17T13:46:26",
        "errorMessage": "\n              [Both independent valid submissions must succeed and reuse one address] \nExpecting actual:\n  [500, 200]\nto contain exactly (and in same order):\n  [200, 200]\nbut some elements were not found:\n  [200]\nand others were not expected:\n  [500]\n\n            "
      }
    ]
  },
  "configurationFailures": []
}
```

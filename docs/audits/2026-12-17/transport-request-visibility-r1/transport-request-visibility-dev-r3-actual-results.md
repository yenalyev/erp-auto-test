# transport-request-visibility-dev-r3-actual-results

```json
{
  "payload": {
    "remoteRunId": "transport-request-visibility-dev-r3",
    "environment": "dev",
    "suite": "transport-request-visibility",
    "runName": "Видимість логістичних селекторів — transport-request-visibility-dev-r3",
    "results": [
      {
        "testCaseId": "TC-TR-VIS-API-007",
        "status": "PASS",
        "durationMs": 8185,
        "executedAt": "2026-12-17T15:59:25",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-TR-VIS-UI-003",
        "status": "FAIL",
        "durationMs": 9631,
        "executedAt": "2026-12-17T16:00:25",
        "errorMessage": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-18729']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            "
      },
      {
        "testCaseId": "TC-TR-VIS-UI-004",
        "status": "FAIL",
        "durationMs": 7378,
        "executedAt": "2026-12-17T16:00:36",
        "errorMessage": "\n              [Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false\n            "
      }
    ]
  },
  "configurationFailures": []
}
```

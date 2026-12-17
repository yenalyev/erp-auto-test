# cpma-5879-dev-r2

```json
{
  "run": "cpma-5879-dev-r2",
  "tests": [
    {
      "className": "com.erp.tests.ui.BattalionLocationFilterUiTest",
      "method": "flyPointsCanBeSelectedAndComparedWithWarehouse",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "34235",
      "startedAt": "2026-12-17T17:28:10 EET",
      "message": "\n              Timeout 30000ms exceeded\n            "
    },
    {
      "className": "com.erp.tests.ui.BattalionLocationFilterUiTest",
      "method": "removingSelectionRestoresBattalionAndOutsiderIsAbsent",
      "configuration": false,
      "status": "FAIL",
      "durationMs": "32836",
      "startedAt": "2026-12-17T17:28:45 EET",
      "message": "\n              Timeout 30000ms exceeded\n            "
    },
    {
      "className": "com.erp.tests.functional.inventory.BattalionLocationFilterApiTest",
      "method": "outsiderPointIsDeniedAndStocksAreUnchanged",
      "configuration": false,
      "status": "PASS",
      "durationMs": "1909",
      "startedAt": "2026-12-17T17:27:24 EET",
      "message": null
    },
    {
      "className": "com.erp.tests.functional.inventory.BattalionLocationFilterApiTest",
      "method": "singleAndCombinedLocationsHaveExactIsolatedStock",
      "configuration": false,
      "status": "PASS",
      "durationMs": "2465",
      "startedAt": "2026-12-17T17:27:26 EET",
      "message": null
    }
  ],
  "totals": {
    "PASS": 2,
    "FAIL": 2,
    "SKIP": 0
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.ui.BattalionLocationFilterUiTest",
      "method": "cleanupFilter",
      "configuration": true,
      "status": "PASS",
      "durationMs": "19179",
      "startedAt": "2026-12-17T17:29:18 EET",
      "message": null
    },
    {
      "className": "com.erp.tests.functional.inventory.BattalionLocationFilterApiTest",
      "method": "cleanupFilter",
      "configuration": true,
      "status": "PASS",
      "durationMs": "18958",
      "startedAt": "2026-12-17T17:27:28 EET",
      "message": null
    }
  ]
}
```

# Cleanup r3

Fixture cleanup і globalTeardown PASS; configuration failures 0. Виріб видалено, рядки прибрано, 4 локації та 5 ресурсів архівовано з повторним GET active=false.

```json
{
  "results": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "configurationFailures": 0,
  "cleanup": [
    {
      "is-config": "true",
      "signature": "cleanupOptionsData()[pri:0, instance:com.erp.tests.ui.NonSeriesStockOptionsUiTest@3bb87d36]",
      "started-at": "2026-12-17T11:19:11 EET",
      "name": "cleanupOptionsData",
      "finished-at": "2026-12-17T11:19:41 EET",
      "duration-ms": "30377",
      "status": "PASS"
    },
    {
      "is-config": "true",
      "signature": "globalTeardown()[pri:0, instance:com.erp.tests.ui.NonSeriesStockOptionsUiTest@3bb87d36]",
      "started-at": "2026-12-17T11:19:41 EET",
      "name": "globalTeardown",
      "finished-at": "2026-12-17T11:19:41 EET",
      "duration-ms": "130",
      "status": "PASS"
    }
  ],
  "archivedLocations": [
    "18044",
    "18045",
    "18046",
    "18047"
  ],
  "archivedResources": [
    "18603",
    "18604",
    "18605",
    "18606",
    "18607"
  ],
  "deletedProductions": [
    "1909"
  ]
}
```

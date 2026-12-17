# Cleanup

Обидві fixture cleanup-конфігурації та globalTeardown: PASS.
Обнулено і видалено власні складські рядки, перевірено порожній inventory;
8 локацій і 10 ресурсів архівовано з повторним GET active=false.
Власний виріб 1905 видалений у finally.

```json
{
  "configurationFailures": 0,
  "cleanup": [
    {
      "is-config": "true",
      "signature": "cleanupStockData()[pri:0, instance:com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest@2da81754]",
      "started-at": "2026-12-17T10:52:57 EET",
      "name": "cleanupStockData",
      "finished-at": "2026-12-17T10:53:30 EET",
      "duration-ms": "32373",
      "status": "PASS"
    },
    {
      "is-config": "true",
      "signature": "globalTeardown()[pri:0, instance:com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest@2da81754]",
      "started-at": "2026-12-17T10:56:03 EET",
      "name": "globalTeardown",
      "finished-at": "2026-12-17T10:56:03 EET",
      "duration-ms": "126",
      "status": "PASS"
    },
    {
      "is-config": "true",
      "signature": "cleanupOptionsData()[pri:0, instance:com.erp.tests.ui.NonSeriesStockOptionsUiTest@7f4596d0]",
      "started-at": "2026-12-17T10:55:32 EET",
      "name": "cleanupOptionsData",
      "finished-at": "2026-12-17T10:56:03 EET",
      "duration-ms": "30781",
      "status": "PASS"
    }
  ],
  "archivedLocations": [
    "18028",
    "18029",
    "18030",
    "18031",
    "18032",
    "18033",
    "18034",
    "18035"
  ],
  "archivedResources": [
    "18583",
    "18584",
    "18585",
    "18586",
    "18587",
    "18588",
    "18589",
    "18590",
    "18591",
    "18592"
  ]
}
```

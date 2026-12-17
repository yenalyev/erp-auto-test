# Cleanup r2

Обидві fixture cleanup-конфігурації PASS. Усі власні виробництва видалено. Складські рядки обнулено й прибрано; 8 локацій і 10 ресурсів архівовано, GET active=false перевірено.

GlobalTeardown FAIL: NoClassDefFoundError TestArtifactCleanup через паралельну перекомпіляцію target/classes. Наступні Maven-запуски виконуються послідовно; це окремий технічний збій, а не продуктовий дефект або провал cleanup даних.

```json
{
  "results": {
    "ignored": "0",
    "total": "7",
    "passed": "5",
    "failed": "2",
    "skipped": "0"
  },
  "configurationFailures": [
    {
      "is-config": "true",
      "signature": "globalTeardown()[pri:0, instance:com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest@7a2fce12]",
      "started-at": "2026-12-17T11:17:24 EET",
      "name": "globalTeardown",
      "finished-at": "2026-12-17T11:17:24 EET",
      "duration-ms": "4",
      "status": "FAIL"
    }
  ],
  "fixtureCleanup": [
    {
      "is-config": "true",
      "signature": "cleanupStockData()[pri:0, instance:com.erp.tests.functional.non_series_production.NonSeriesStockOptionsApiTest@7a2fce12]",
      "started-at": "2026-12-17T11:14:30 EET",
      "name": "cleanupStockData",
      "finished-at": "2026-12-17T11:15:03 EET",
      "duration-ms": "33197",
      "status": "PASS"
    },
    {
      "is-config": "true",
      "signature": "cleanupOptionsData()[pri:0, instance:com.erp.tests.ui.NonSeriesStockOptionsUiTest@41bfa9e9]",
      "started-at": "2026-12-17T11:16:53 EET",
      "name": "cleanupOptionsData",
      "finished-at": "2026-12-17T11:17:24 EET",
      "duration-ms": "30987",
      "status": "PASS"
    }
  ],
  "archivedLocations": [
    "18036",
    "18037",
    "18038",
    "18039",
    "18040",
    "18041",
    "18042",
    "18043"
  ],
  "archivedResources": [
    "18593",
    "18594",
    "18595",
    "18596",
    "18597",
    "18598",
    "18599",
    "18600",
    "18601",
    "18602"
  ],
  "deletedProductions": [
    "1906",
    "1907",
    "1908"
  ]
}
```

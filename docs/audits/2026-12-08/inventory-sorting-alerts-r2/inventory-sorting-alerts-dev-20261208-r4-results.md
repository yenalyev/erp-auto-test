# inventory-sorting-alerts-dev-20261208-r4-results

```json
{
  "importPayload": {
    "remoteRunId": "inventory-sorting-alerts-dev-20261208-r4",
    "environment": "dev",
    "suite": "inventory-sorting",
    "runName": "Залишки — dev — inventory-sorting-alerts-dev-20261208-r4",
    "results": [
      {
        "testCaseId": "TC-INV-SORT-UI-001",
        "status": "PASS",
        "durationMs": 12539,
        "executedAt": "2026-12-08T16:52:14",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-INV-SORT-UI-003",
        "status": "FAIL",
        "durationMs": 12669,
        "executedAt": "2026-12-08T16:52:29",
        "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=15770&searchTerm=&page=0&size=100&sort=total,asc&showZeroStock=false\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:75)\n-- failure 2 --\nExpecting actual:\n  [0.0, 0.0, 2.5, 4.0, 10.0, 100.0]\nto contain exactly (and in same order):\n  [100.0, 10.0, 4.0, 2.5, 0.0, 0.0]\nbut there were differences at these indexes:\n  - element at index 0: expected \"100.0\" but was \"0.0\"\n  - element at index 1: expected \"10.0\" but was \"0.0\"\n  - element at index 2: expected \"4.0\" but was \"2.5\"\n  - element at index 3: expected \"2.5\" but was \"4.0\"\n  - element at index 4: expected \"0.0\" but was \"10.0\"\n  - element at index 5: expected \"0.0\" but was \"100.0\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:76)"
      },
      {
        "testCaseId": "TC-INV-SORT-UI-002",
        "status": "PASS",
        "durationMs": 14723,
        "executedAt": "2026-12-08T16:52:43",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-INV-SORT-UI-004",
        "status": "PASS",
        "durationMs": 17437,
        "executedAt": "2026-12-08T16:53:00",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```

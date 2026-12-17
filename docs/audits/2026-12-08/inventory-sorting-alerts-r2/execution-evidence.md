# Фактичні результати

```json
{
  "counts": {
    "ignored": "0",
    "total": "4",
    "passed": "3",
    "failed": "1",
    "skipped": "0"
  },
  "methods": [
    {
      "name": "defaultResourceAscending",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "firstTotalClickDescending",
      "status": "FAIL",
      "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=15770&searchTerm=&page=0&size=100&sort=total,asc&showZeroStock=false\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:75)\n-- failure 2 --\nExpecting actual:\n  [0.0, 0.0, 2.5, 4.0, 10.0, 100.0]\nto contain exactly (and in same order):\n  [100.0, 10.0, 4.0, 2.5, 0.0, 0.0]\nbut there were differences at these indexes:\n  - element at index 0: expected \"100.0\" but was \"0.0\"\n  - element at index 1: expected \"10.0\" but was \"0.0\"\n  - element at index 2: expected \"4.0\" but was \"2.5\"\n  - element at index 3: expected \"2.5\" but was \"4.0\"\n  - element at index 4: expected \"0.0\" but was \"10.0\"\n  - element at index 5: expected \"0.0\" but was \"100.0\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:76)"
    },
    {
      "name": "resourceBothDirections",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "totalBothDirectionsAndSearch",
      "status": "PASS",
      "message": ""
    }
  ],
  "configurations": [
    {
      "name": "globalSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "baseTestClassSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "prepareSorting",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testSetup",
      "status": "PASS",
      "error": null
    },
    {
      "name": "uiTestTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "testTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "cleanupSorting",
      "status": "PASS",
      "error": null
    },
    {
      "name": "classTeardown",
      "status": "PASS",
      "error": null
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "error": null
    }
  ]
}
```

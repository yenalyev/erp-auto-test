# inventory-sorting-dev-20261208-r3-results

```json
{
  "importPayload": {
    "remoteRunId": "inventory-sorting-dev-20261208-r3",
    "environment": "dev",
    "suite": "inventory-sorting",
    "runName": "Залишки — dev — inventory-sorting-dev-20261208-r3",
    "results": [
      {
        "testCaseId": "TC-INV-SORT-UI-001",
        "status": "FAIL",
        "durationMs": 5274,
        "executedAt": "2026-12-08T14:53:41",
        "errorMessage": "Expecting actual:\n  [\"Z-sort-2d505563-_1796734415870_T1\",\n    \"A-sort-2d505563-_1796734413463_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\"]\nto contain exactly (and in same order):\n  [\"A-sort-2d505563-_1796734413463_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"A-sort-2d505563-_1796734413463_T1\" but was \"Z-sort-2d505563-_1796734415870_T1\"\n  - element at index 1: expected \"M-sort-2d505563-_1796734414793_T1\" but was \"A-sort-2d505563-_1796734413463_T1\"\n  - element at index 2: expected \"Z-sort-2d505563-_1796734415870_T1\" but was \"M-sort-2d505563-_1796734414793_T1\""
      },
      {
        "testCaseId": "TC-INV-SORT-UI-003",
        "status": "FAIL",
        "durationMs": 9232,
        "executedAt": "2026-12-08T14:53:47",
        "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=15766&searchTerm=&page=0&size=100&sort=total,asc&showZeroStock=false\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:70)\n-- failure 2 --\nExpecting actual:\n  [\"A-sort-2d505563-_1796734413463_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\"]\nto contain exactly (and in same order):\n  [\"M-sort-2d505563-_1796734414793_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\",\n    \"A-sort-2d505563-_1796734413463_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"M-sort-2d505563-_1796734414793_T1\" but was \"A-sort-2d505563-_1796734413463_T1\"\n  - element at index 2: expected \"A-sort-2d505563-_1796734413463_T1\" but was \"M-sort-2d505563-_1796734414793_T1\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:71)"
      },
      {
        "testCaseId": "TC-INV-SORT-UI-002",
        "status": "PASS",
        "durationMs": 7944,
        "executedAt": "2026-12-08T14:53:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-INV-SORT-UI-004",
        "status": "PASS",
        "durationMs": 11668,
        "executedAt": "2026-12-08T14:54:07",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```

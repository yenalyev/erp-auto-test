# inventory-sorting-dev-20261208-r2-results

```json
{
  "importPayload": {
    "remoteRunId": "inventory-sorting-dev-20261208-r2",
    "environment": "dev",
    "suite": "inventory-sorting",
    "runName": "Залишки — dev — inventory-sorting-dev-20261208-r2",
    "results": [
      {
        "testCaseId": "TC-INV-SORT-UI-001",
        "status": "FAIL",
        "durationMs": 5547,
        "executedAt": "2026-12-08T14:50:24",
        "errorMessage": "Expecting actual:\n  [\"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"Z-sort-ff04224f-_1796734219727_T1\"\n  - element at index 1: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"Z-sort-ff04224f-_1796734219727_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\""
      },
      {
        "testCaseId": "TC-INV-SORT-UI-003",
        "status": "FAIL",
        "durationMs": 10549,
        "executedAt": "2026-12-08T14:50:31",
        "errorMessage": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory/unreconciled?storageIds=15744\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:70)\n-- failure 2 --\nExpecting actual:\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:71)"
      },
      {
        "testCaseId": "TC-INV-SORT-UI-002",
        "status": "PASS",
        "durationMs": 9363,
        "executedAt": "2026-12-08T14:50:43",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-INV-SORT-UI-004",
        "status": "PASS",
        "durationMs": 12067,
        "executedAt": "2026-12-08T14:50:53",
        "errorMessage": null
      }
    ]
  },
  "configurationFailures": []
}
```

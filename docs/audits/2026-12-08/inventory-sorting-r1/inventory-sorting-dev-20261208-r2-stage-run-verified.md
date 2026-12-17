# inventory-sorting-dev-20261208-r2-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 234,
    "name": "AUTO Залишки — dev — inventory-sorting-dev-20261208-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 56,
    "testPlanName": "AUTO TP REQ-WMS-007",
    "startedAt": "2026-12-08T12:52:26.047507",
    "completedAt": "2026-12-08T12:52:26.275197",
    "createdAt": "2026-12-08T12:52:26.047792",
    "items": [
      {
        "id": 17513,
        "testId": "TC-INV-SORT-UI-001",
        "title": "Початковий порядок Ресурс A–Z, включно з попередженням",
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  [\"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"Z-sort-ff04224f-_1796734219727_T1\"\n  - element at index 1: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"Z-sort-ff04224f-_1796734219727_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-001",
        "executedAt": "2026-12-08T14:50:24"
      },
      {
        "id": 17514,
        "testId": "TC-INV-SORT-UI-002",
        "title": "Ресурс: обидва напрямки сортування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-002",
        "executedAt": "2026-12-08T14:50:43"
      },
      {
        "id": 17515,
        "testId": "TC-INV-SORT-UI-003",
        "title": "Всього: перший клік задає DESC",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory/unreconciled?storageIds=15744\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:70)\n-- failure 2 --\nExpecting actual:\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:71)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-003",
        "executedAt": "2026-12-08T14:50:31"
      },
      {
        "id": 17516,
        "testId": "TC-INV-SORT-UI-004",
        "title": "Всього: числове ASC/DESC і пошук",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-004",
        "executedAt": "2026-12-08T14:50:53"
      }
    ]
  },
  "importResponse": {
    "runId": 234,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-INV-SORT-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-INV-SORT-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-INV-SORT-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-SORT-UI-004",
      "executionStatus": "PASS"
    }
  ]
}
```

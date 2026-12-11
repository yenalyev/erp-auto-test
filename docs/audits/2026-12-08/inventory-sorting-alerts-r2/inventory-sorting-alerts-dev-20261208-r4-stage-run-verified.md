# inventory-sorting-alerts-dev-20261208-r4-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 237,
    "name": "AUTO Залишки — dev — inventory-sorting-alerts-dev-20261208-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 56,
    "testPlanName": "AUTO TP REQ-WMS-007",
    "startedAt": "2026-12-08T14:54:58.701542",
    "completedAt": "2026-12-08T14:54:59.068995",
    "createdAt": "2026-12-08T14:54:58.703327",
    "items": [
      {
        "id": 17525,
        "testId": "TC-INV-SORT-UI-001",
        "title": "Дефолт: нульові та низькі алерти вище; A–Z усередині груп",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-001",
        "executedAt": "2026-12-08T16:52:14"
      },
      {
        "id": 17526,
        "testId": "TC-INV-SORT-UI-002",
        "title": "Кастомний Ресурс ASC/DESC без пріоритету алертів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-002",
        "executedAt": "2026-12-08T16:52:43"
      },
      {
        "id": 17527,
        "testId": "TC-INV-SORT-UI-003",
        "title": "Перший клік Всього: DESC без пріоритету алертів",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=15770&searchTerm=&page=0&size=100&sort=total,asc&showZeroStock=false\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:75)\n-- failure 2 --\nExpecting actual:\n  [0.0, 0.0, 2.5, 4.0, 10.0, 100.0]\nto contain exactly (and in same order):\n  [100.0, 10.0, 4.0, 2.5, 0.0, 0.0]\nbut there were differences at these indexes:\n  - element at index 0: expected \"100.0\" but was \"0.0\"\n  - element at index 1: expected \"10.0\" but was \"0.0\"\n  - element at index 2: expected \"4.0\" but was \"2.5\"\n  - element at index 3: expected \"2.5\" but was \"4.0\"\n  - element at index 4: expected \"0.0\" but was \"10.0\"\n  - element at index 5: expected \"0.0\" but was \"100.0\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:76)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-003",
        "executedAt": "2026-12-08T16:52:29"
      },
      {
        "id": 17528,
        "testId": "TC-INV-SORT-UI-004",
        "title": "Кастомний Всього ASC/DESC, алерти й пошук",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-SORT-UI-004",
        "executedAt": "2026-12-08T16:53:00"
      }
    ]
  },
  "importResponse": {
    "runId": 237,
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
      "executionStatus": "PASS"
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

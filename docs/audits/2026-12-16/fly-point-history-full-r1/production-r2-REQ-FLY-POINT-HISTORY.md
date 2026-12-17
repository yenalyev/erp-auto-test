# Verified historical diagnostic run

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 667,
    "name": "AUTO Історія операцій точки — dev — fp-history-filter-dev-20261216-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 110,
    "testPlanName": "AUTO TP REQ-FLY-POINT-HISTORY",
    "startedAt": "2026-12-16T12:46:52.373831",
    "completedAt": "2026-12-16T12:46:52.473123",
    "createdAt": "2026-12-16T12:46:52.37394",
    "items": [
      {
        "id": 22234,
        "testId": "TC-FP-HIST-API-003",
        "title": "Відбір ресурсу, контрагента, періоду, категорії, постачальника й типу",
        "status": "FAIL",
        "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  [33350L, 33349L, 33351L]\nto contain exactly in any order:\n  [33349L, 33350L]\nbut the following elements were unexpected:\n  [33351L]\nat FlyPointOperationHistoryApiTest.lambda$historyFiltersResourcePeriodCounterpartySupplierAndType$5(FlyPointOperationHistoryApiTest.java:466)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-API-003",
        "executedAt": "2026-12-16T14:29:40"
      },
      {
        "id": 22235,
        "testId": "TC-FP-HIST-UI-003",
        "title": "Знаки, кольори, фільтри, початковий порядок і залишок у UI",
        "status": "FAIL",
        "actualResult": "Locator expected to have count: 2\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='fly-point-history-row-']:not([data-testid$='-toggle'])\")\n    2 × locator resolved to 0 elements\n      - unexpected value \"0\"\n    7 × locator resolved to 3 elements\n      - unexpected value \"3\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-FP-HIST-UI-003",
        "executedAt": "2026-12-16T14:30:19"
      }
    ]
  },
  "verified": true,
  "currentCaseStatus": "PASS",
  "reason": "Historical FAIL preserved; newer execution is PASS and remains current",
  "newerExecution": {
    "id": 22229,
    "testId": "TC-FP-HIST-UI-003",
    "title": "Знаки, кольори, фільтри, початковий порядок і залишок у UI",
    "status": "PASS",
    "actualResult": null,
    "comment": null,
    "defectId": null,
    "automationTestId": "TC-FP-HIST-UI-003",
    "executedAt": "2026-12-16T14:33:18"
  }
}
```

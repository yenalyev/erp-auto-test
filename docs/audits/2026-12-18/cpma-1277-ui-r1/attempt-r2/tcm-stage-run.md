# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 442,
    "name": "AUTO CPMA-1277 UI — cpma-1277-ui-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-18T07:34:03.497898",
    "completedAt": "2026-12-18T07:34:03.614052",
    "createdAt": "2026-12-18T07:34:03.498614",
    "items": [
      {
        "id": 18736,
        "testId": "TC-DIS-COMP-UI-001",
        "title": "UI: кожна складова розбору отримує окрему збережену партію",
        "status": "FAIL",
        "actualResult": "UI SYNCHRONIZATION: amount was entered before tech-map output rows finished rendering. At amount=2.5, totals were still 0.5/1.5; separate automatic batch numbers were visible. Save was not reached. r3 waits for the loaded output rows before mutating the amount; assertions are unchanged. Original failure:\nLocator expected to have value: 1.25\nReceived: 0.5\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"resource-usage-row-18796-total\\\"]\")\n    9 × locator resolved to <input step=\"any\" required=\"\" value=\"0.5\" min=\"0.00001\" type=\"number\" data-slot=\"input\" data-testid=\"resource-usage-row-18796-total\" class=\"min-w-0 h-8 px-2.5 py-1 outline-none rounded-[4px] border border-input bg-transparent md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 aria-invalid:ring-[3px] aria-invalid:border-destructive dark:bg-input/30 dark:aria-invalid:ring-destructive/40 dark:aria-invalid:border-destructive/50 dark:disabled…/>\n      - unexpected value \"0.5\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-001",
        "executedAt": "2026-12-18T09:31:10"
      }
    ]
  },
  "cases": [
    {
      "id": 2013,
      "testId": "TC-DIS-COMP-UI-001",
      "title": "UI: кожна складова розбору отримує окрему збережену партію",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    }
  ]
}
```

# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 681,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 681,
    "name": "AUTO Equipment service requests / r6",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:33:06.404825",
    "completedAt": "2026-12-16T13:33:06.4861",
    "createdAt": "2026-12-16T13:33:06.404936",
    "items": [
      {
        "id": 22303,
        "testId": "TC-EQU-SREQ-UI-007",
        "title": "Позначене майно зберігає напис статусу «На локації»",
        "status": "FAIL",
        "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(\"eqqty-5cb0703a-location-status\")).first().getByText(\"На локації\", new Locator.GetByTextOptions().setExact(true))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-007",
        "executedAt": "2026-12-16T15:31:29"
      }
    ]
  },
  "readbackVerified": true
}
```

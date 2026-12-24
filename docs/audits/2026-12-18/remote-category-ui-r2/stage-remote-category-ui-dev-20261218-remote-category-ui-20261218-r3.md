# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 483,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 483,
    "name": "AUTO Equipment service requests / remote-category-ui-20261218-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T11:07:11.574479",
    "completedAt": "2026-12-18T11:07:11.612986",
    "createdAt": "2026-12-18T11:07:11.574568",
    "items": [
      {
        "id": 19019,
        "testId": "TC-EQU-SREQ-UI-016",
        "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
        "status": "FAIL",
        "actualResult": "UI count does not navigate to selectable service equipment. Category/save/reopen after remote UI save not reached. See Remote category navigation readback and screenshots.\nPage URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-016",
        "executedAt": "2026-12-18T13:05:24"
      }
    ]
  },
  "readbackVerified": true
}
```

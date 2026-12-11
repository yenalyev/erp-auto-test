# location-region-archive-dev-r2-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 453,
    "name": "AUTO Регіони та архівування локацій — dev — location-region-archive-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 102,
    "testPlanName": "AUTO TP REQ-LOC-REGION-ARCHIVE",
    "startedAt": "2026-11-24T14:31:47.554081",
    "completedAt": "2026-11-24T14:31:47.916994",
    "createdAt": "2026-11-24T14:31:47.554282",
    "items": [
      {
        "id": 22405,
        "testId": "TC-LRA-API-006",
        "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-006",
        "executedAt": "2026-11-24T16:27:26"
      },
      {
        "id": 22406,
        "testId": "TC-LRA-API-009",
        "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  []\nto contain exactly in any order:\n  [155L, 156L]\nbut could not find the following elements:\n  [155L, 156L]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-API-009",
        "executedAt": "2026-11-24T16:28:19"
      },
      {
        "id": 22407,
        "testId": "TC-LRA-UI-001",
        "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-001",
        "executedAt": "2026-11-24T16:28:24"
      },
      {
        "id": 22408,
        "testId": "TC-LRA-UI-002",
        "title": "точний порожній стан",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-002",
        "executedAt": "2026-11-24T16:28:39"
      },
      {
        "id": 22409,
        "testId": "TC-LRA-UI-006",
        "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-006",
        "executedAt": "2026-11-24T16:28:52"
      },
      {
        "id": 22410,
        "testId": "TC-LRA-UI-007",
        "title": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
        "status": "FAIL",
        "actualResult": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-164-link\\\"]\")\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LRA-UI-007",
        "executedAt": "2026-11-24T16:29:20"
      }
    ]
  },
  "importResponse": {
    "runId": 453,
    "matched": 6,
    "created": 6,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-LRA-API-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-UI-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-LRA-API-009",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-LRA-UI-007",
      "executionStatus": "FAIL"
    }
  ]
}
```

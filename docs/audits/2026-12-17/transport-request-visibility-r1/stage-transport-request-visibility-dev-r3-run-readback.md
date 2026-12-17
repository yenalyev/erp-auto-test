# stage-transport-request-visibility-dev-r3-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 403,
    "name": "AUTO Видимість логістичних селекторів — transport-request-visibility-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 73,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-17T14:01:38.162606",
    "completedAt": "2026-12-17T14:01:38.369929",
    "createdAt": "2026-12-17T14:01:38.162891",
    "items": [
      {
        "id": 18576,
        "testId": "TC-TR-VIS-API-007",
        "title": "повторне читання дерева, пошуку локацій і вантажу не створює заявок і не змінює власні та контрольні залишки.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-007",
        "executedAt": "2026-12-17T15:59:25"
      },
      {
        "id": 18577,
        "testId": "TC-TR-VIS-UI-003",
        "title": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-testid^='logistics-cargo-'][data-testid$='-option-18729']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-003",
        "executedAt": "2026-12-17T16:00:25"
      },
      {
        "id": 18578,
        "testId": "TC-TR-VIS-UI-004",
        "title": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
        "status": "FAIL",
        "actualResult": "\n              [Revoked resource must disappear from cargo suggestions] \nExpecting value to be true but was false\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-004",
        "executedAt": "2026-12-17T16:00:36"
      }
    ]
  },
  "importResponse": {
    "runId": 403,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-VIS-API-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-004",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```

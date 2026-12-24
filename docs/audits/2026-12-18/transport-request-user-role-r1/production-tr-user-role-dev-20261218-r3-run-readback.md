# production-tr-user-role-dev-20261218-r3-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 785,
    "name": "AUTO Комірник: заявки на транспорт — tr-user-role-dev-20261218-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-18T08:26:23.623431",
    "completedAt": "2026-12-18T08:26:23.815042",
    "createdAt": "2026-12-18T08:26:23.623552",
    "items": [
      {
        "id": 22834,
        "testId": "TC-TR-ROLE-UI-004",
        "title": "Комірник із роллю надсилає заявку через реальний UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-004",
        "executedAt": "2026-12-18T10:24:38"
      },
      {
        "id": 22835,
        "testId": "TC-TR-ROLE-UI-005",
        "title": "Без ролі UI і прямий URL не дозволяють створення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-005",
        "executedAt": "2026-12-18T10:24:54"
      },
      {
        "id": 22836,
        "testId": "TC-TR-ROLE-UI-006",
        "title": "Відкликання ролі блокує submit уже відкритої форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-006",
        "executedAt": "2026-12-18T10:25:04"
      }
    ]
  },
  "importResponse": {
    "runId": 785,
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
      "testId": "TC-TR-ROLE-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-006",
      "executionStatus": "PASS"
    }
  ],
  "verified": true
}
```

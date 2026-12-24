# production-tr-user-role-dev-20261218-r1-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 783,
    "name": "AUTO Комірник: заявки на транспорт — tr-user-role-dev-20261218-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-18T08:19:39.99846",
    "completedAt": "2026-12-18T08:19:40.350055",
    "createdAt": "2026-12-18T08:19:39.998592",
    "items": [
      {
        "id": 22822,
        "testId": "TC-TR-ROLE-UI-001",
        "title": "Названа роль комірника дозволяє створення через API",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-001",
        "executedAt": "2026-12-18T10:15:23"
      },
      {
        "id": 22823,
        "testId": "TC-TR-ROLE-UI-002",
        "title": "Без ролі валідний POST заявки відхилено",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-002",
        "executedAt": "2026-12-18T10:15:56"
      },
      {
        "id": 22824,
        "testId": "TC-TR-ROLE-UI-003",
        "title": "Відкликання та повернення користувацької ролі контролюють API",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-003",
        "executedAt": "2026-12-18T10:16:30"
      },
      {
        "id": 22825,
        "testId": "TC-TR-ROLE-UI-004",
        "title": "Комірник із роллю надсилає заявку через реальний UI",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-004",
        "executedAt": "2026-12-18T10:17:16"
      },
      {
        "id": 22826,
        "testId": "TC-TR-ROLE-UI-005",
        "title": "Без ролі UI і прямий URL не дозволяють створення",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-005",
        "executedAt": "2026-12-18T10:17:51"
      },
      {
        "id": 22827,
        "testId": "TC-TR-ROLE-UI-006",
        "title": "Відкликання ролі блокує submit уже відкритої форми",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have text: 000-transport-1c30fdcf-0-from-loc_1797581680627_T1\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 30000ms\n  - waiting for locator(\"[data-sidebar='sidebar']\").getByRole(AriaRole.COMBOBOX).first()\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-006",
        "executedAt": "2026-12-18T10:18:24"
      }
    ]
  },
  "importResponse": {
    "runId": 783,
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
      "testId": "TC-TR-ROLE-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-ROLE-UI-006",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```

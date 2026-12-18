# stage-tr-role-dev-20261218-r2-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 445,
    "name": "AUTO Окрема роль Замовлення транспорту — tr-role-dev-20261218-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 73,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-18T07:57:15.801898",
    "completedAt": "2026-12-18T07:57:16.403696",
    "createdAt": "2026-12-18T07:57:15.802125",
    "items": [
      {
        "id": 18744,
        "testId": "TC-TR-ROLE-UI-001",
        "title": "Нова роль зберігається без RELOCATIONS",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(\"Замовлення транспорту\").setExact(true))\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-001",
        "executedAt": "2026-12-18T09:56:08"
      },
      {
        "id": 18745,
        "testId": "TC-TR-ROLE-UI-002",
        "title": "Лише RELOCATIONS не показує Мої заявки на транспорт",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-sidebar='sidebar'] a[href='/logistics/my-requests']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-002",
        "executedAt": "2026-12-18T09:56:23"
      },
      {
        "id": 18746,
        "testId": "TC-TR-ROLE-UI-003",
        "title": "Без обох ролей обидва пункти приховано",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-003",
        "executedAt": "2026-12-18T09:56:34"
      },
      {
        "id": 18747,
        "testId": "TC-TR-ROLE-UI-004",
        "title": "Лише нова роль відкриває журнал власних заявок",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-004",
        "executedAt": "2026-12-18T09:56:42"
      },
      {
        "id": 18748,
        "testId": "TC-TR-ROLE-UI-005",
        "title": "Обидві ролі показують незалежні пункти меню",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-005",
        "executedAt": "2026-12-18T09:56:42"
      },
      {
        "id": 18749,
        "testId": "TC-TR-ROLE-UI-006",
        "title": "Перемикання локації та відкликання нової ролі ізольовані",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-ROLE-UI-006",
        "executedAt": "2026-12-18T09:56:42"
      }
    ]
  },
  "importResponse": {
    "runId": 445,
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
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-ROLE-UI-004",
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-TR-ROLE-UI-005",
      "executionStatus": "SKIPPED"
    },
    {
      "testId": "TC-TR-ROLE-UI-006",
      "executionStatus": "SKIPPED"
    }
  ],
  "verified": true
}
```

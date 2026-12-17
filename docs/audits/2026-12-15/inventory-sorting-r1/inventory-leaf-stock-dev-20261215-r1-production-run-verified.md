# inventory-leaf-stock-dev-20261215-r1-production-run-verified

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 615,
    "name": "AUTO Залишки — dev — inventory-leaf-stock-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 72,
    "testPlanName": "AUTO TP REQ-WMS-007",
    "startedAt": "2026-12-15T13:55:55.494659",
    "completedAt": "2026-12-15T13:55:55.744752",
    "createdAt": "2026-12-15T13:55:55.494754",
    "items": [
      {
        "id": 21915,
        "testId": "TC-INV-LEAF-UI-001",
        "title": "Додатний залишок leaf та партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-LEAF-UI-001",
        "executedAt": "2026-12-15T15:53:32"
      },
      {
        "id": 21916,
        "testId": "TC-INV-LEAF-UI-002",
        "title": "Нульовий залишок leaf після пошуку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-LEAF-UI-002",
        "executedAt": "2026-12-15T15:54:22"
      },
      {
        "id": 21917,
        "testId": "TC-INV-LEAF-UI-003",
        "title": "Порожня дитина зберігає колонки батьківської локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-LEAF-UI-003",
        "executedAt": "2026-12-15T15:52:50"
      },
      {
        "id": 21918,
        "testId": "TC-INV-LEAF-UI-004",
        "title": "Дочірній запас і перехід після архівації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-INV-LEAF-UI-004",
        "executedAt": "2026-12-15T15:53:53"
      }
    ]
  },
  "importResponse": {
    "runId": 615,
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
      "testId": "TC-INV-LEAF-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-LEAF-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-LEAF-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-INV-LEAF-UI-002",
      "executionStatus": "PASS"
    }
  ]
}
```

# production-transport-requests-dev-r5-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 725,
    "name": "AUTO Заявки на транспорт — transport-requests-dev-r5",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 133,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-17T11:44:20.00518",
    "completedAt": "2026-12-17T11:44:20.666724",
    "createdAt": "2026-12-17T11:44:20.005282",
    "items": [
      {
        "id": 22530,
        "testId": "TC-TR-API-001",
        "title": "500 г × 600 = 300 кг; збереження та ізоляція складу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-001",
        "executedAt": "2026-12-17T13:40:22"
      },
      {
        "id": 22531,
        "testId": "TC-TR-API-005",
        "title": "Адреси без дублів та незмінність знімка після зміни довідників",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-005",
        "executedAt": "2026-12-17T13:40:15"
      },
      {
        "id": 22532,
        "testId": "TC-TR-API-009",
        "title": "Конкурентні сумісні заявки: унікальні номери та ізоляція",
        "status": "FAIL",
        "actualResult": "\n              org.opentest4j.AssertionFailedError: [Something went wrong] \nexpected: 200\n but was: 500\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-API-009",
        "executedAt": "2026-12-17T13:40:26"
      },
      {
        "id": 22533,
        "testId": "TC-TR-UI-002",
        "title": "UI розрахунок, ручна вага, reset та збереження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-002",
        "executedAt": "2026-12-17T13:42:22"
      },
      {
        "id": 22534,
        "testId": "TC-TR-UI-003",
        "title": "Текстові місця й вантаж, збереження та формат дат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-003",
        "executedAt": "2026-12-17T13:42:36"
      },
      {
        "id": 22535,
        "testId": "TC-TR-UI-004",
        "title": "Адреса внутрішньої незмінна, зовнішня зберігається та підставляється",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-004",
        "executedAt": "2026-12-17T13:41:24"
      },
      {
        "id": 22536,
        "testId": "TC-TR-UI-005",
        "title": "Журнал, деталі, групування та планшет 744 px",
        "status": "FAIL",
        "actualResult": "\n              [logistics-filter-from] \nExpecting actual:\n  32.0\nto be greater than or equal to:\n  44.0\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-005",
        "executedAt": "2026-12-17T13:41:55"
      },
      {
        "id": 22537,
        "testId": "TC-TR-UI-006",
        "title": "Конфлікт версії пропонує оновлену заявку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-006",
        "executedAt": "2026-12-17T13:42:30"
      },
      {
        "id": 22538,
        "testId": "TC-TR-UI-007",
        "title": "Причина відхилення та підтвердження скасування",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-007",
        "executedAt": "2026-12-17T13:40:58"
      },
      {
        "id": 22539,
        "testId": "TC-TR-UI-008",
        "title": "Діалог габаритів палет і довгоміру зберігає точні розміри",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-008",
        "executedAt": "2026-12-17T13:41:13"
      },
      {
        "id": 22540,
        "testId": "TC-TR-UI-009",
        "title": "Додавання, редагування та прибирання кількох адрес у UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-009",
        "executedAt": "2026-12-17T13:42:11"
      },
      {
        "id": 22541,
        "testId": "TC-TR-UI-010",
        "title": "Фільтри всіх полів журналу та лічильники вкладок у UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-010",
        "executedAt": "2026-12-17T13:41:47"
      },
      {
        "id": 22542,
        "testId": "TC-TR-UI-011",
        "title": "Фільтр знаходить чинну локацію поза першими 100 записами",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-filter-from-option-18584\\\"]\")\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-UI-011",
        "executedAt": "2026-12-17T13:41:37"
      }
    ]
  },
  "importResponse": {
    "runId": 725,
    "matched": 13,
    "created": 13,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-UI-007",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-011",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-010",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-UI-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-API-009",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```

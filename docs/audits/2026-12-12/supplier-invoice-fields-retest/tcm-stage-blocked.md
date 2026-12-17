# Stage TCM — синхронізацію заблоковано

Endpoint: http://localhost:18100, project 1. Первинний GET визначень повернув connection refused (WinError 10061); повтор поза sandbox повернув ту саму помилку. Записи не прочитано й не змінено, прогони не імпортовано. Потрібен доступний сервіс на погодженій адресі.

Після відновлення виконати `sync_tcm_supplier_invoice_fields.py --environment stage --audit-dir docs/audits/2026-12-12/supplier-invoice-fields-retest`, потім імпортувати обидва наведені фактичні прогони з їхніми стабільними remoteRunId. Результати ERP dev; історію 2026-12-11 зберегти.

Визначення контракту: [REQ/AC](../../../REQ-SUPPLIER-INVOICE-FLOW.md), кейси та автоматизація — `SPECS` у `scripts/sync_tcm_supplier_invoice_fields.py`. Поточний stage DB ID не підтверджено.

## Підготовлені фактичні результати

```json
[
  {
    "projectId": 1,
    "remoteRunId": "supplier-invoice-fields-dev-20261212-r1",
    "runName": "supplier-invoice-fields-dev-20261212-r1",
    "environment": "dev",
    "suite": "supplier-invoices",
    "results": [
      {
        "testCaseId": "TC-SIF-UI-010",
        "status": "PASS",
        "durationMs": 20322,
        "executedAt": "2026-12-12T13:49:22",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-020",
        "status": "PASS",
        "durationMs": 24344,
        "executedAt": "2026-12-12T13:46:51",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-017",
        "status": "FAIL",
        "durationMs": 5769,
        "executedAt": "2026-12-12T13:48:17",
        "errorMessage": "[manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5"
      },
      {
        "testCaseId": "TC-SIF-UI-009",
        "status": "FAIL",
        "durationMs": 14290,
        "executedAt": "2026-12-12T13:49:54",
        "errorMessage": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\""
      },
      {
        "testCaseId": "TC-SIF-API-018",
        "status": "PASS",
        "durationMs": 5633,
        "executedAt": "2026-12-12T13:47:53",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-016",
        "status": "PASS",
        "durationMs": 6023,
        "executedAt": "2026-12-12T13:47:33",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-019",
        "status": "PASS",
        "durationMs": 3803,
        "executedAt": "2026-12-12T13:48:37",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-UI-011",
        "status": "PASS",
        "durationMs": 19926,
        "executedAt": "2026-12-12T13:48:52",
        "errorMessage": null
      }
    ]
  },
  {
    "projectId": 1,
    "remoteRunId": "supplier-invoice-fields-adjacent-dev-20261212-r1",
    "runName": "supplier-invoice-fields-adjacent-dev-20261212-r1",
    "environment": "dev",
    "suite": "supplier-invoices",
    "results": [
      {
        "testCaseId": "TC-SIF-API-001",
        "status": "PASS",
        "durationMs": 3173,
        "executedAt": "2026-12-12T13:50:47",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-008",
        "status": "PASS",
        "durationMs": 12163,
        "executedAt": "2026-12-12T13:49:53",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-UI-001",
        "status": "PASS",
        "durationMs": 13086,
        "executedAt": "2026-12-12T13:51:24",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-007",
        "status": "PASS",
        "durationMs": 6275,
        "executedAt": "2026-12-12T13:51:06",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-SIF-API-003",
        "status": "PASS",
        "durationMs": 4869,
        "executedAt": "2026-12-12T13:50:24",
        "errorMessage": null
      }
    ]
  }
]
```

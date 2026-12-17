# Фактичні результати для TCM

```json
{
  "remoteRunId": "suite-e31341c9-e0cd-413e-b901-950270f7672c",
  "environment": "dev",
  "runName": "CPMA-6666 — ненульові залишки створення та регресія редагування — 2026-12-17 r1",
  "suite": "non-series-stock-options",
  "results": [
    {
      "testCaseId": "TC-NSP-STOCK-UI-004",
      "status": "FAIL",
      "durationMs": 65560,
      "executedAt": "2026-12-17T10:53:51",
      "errorMessage": "Після повної витрати 3 одиниць сировини поле ресурсу порожнє, доступно=3 відсутнє. Правка опису та повторний GET не виконані. Combobox для ресурсу «nsp-stock-dcb3883c-positive_1797497612895_T3» не знайдено у блоці «Використана сировина на одиницю» протягом 30000 мс Доказ: docs/audits/2026-12-17/nsp-stock-options-r1/evidence.md"
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-001",
      "status": "PASS",
      "durationMs": 5287,
      "executedAt": "2026-12-17T10:54:56",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-002",
      "status": "PASS",
      "durationMs": 14001,
      "executedAt": "2026-12-17T10:55:02",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-API-001",
      "status": "PASS",
      "durationMs": 2397,
      "executedAt": "2026-12-17T10:52:55",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-003",
      "status": "PASS",
      "durationMs": 16271,
      "executedAt": "2026-12-17T10:55:16",
      "errorMessage": null
    }
  ]
}
```

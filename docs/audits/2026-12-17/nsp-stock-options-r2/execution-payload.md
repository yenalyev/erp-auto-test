# Фактичні результати r2

Окремо від 7 тестів: globalTeardown FAIL через NoClassDefFoundError під час паралельної перекомпіляції. Cleanup даних fixture PASS.

```json
{
  "remoteRunId": "suite-ba3d17d4-cf8b-4d70-8550-440bc8018dce",
  "environment": "dev",
  "runName": "NSP edit stock contract r2 — 5 PASS / 2 FAIL; configuration failure globalTeardown",
  "suite": "non-series-stock-options",
  "results": [
    {
      "testCaseId": "TC-NSP-STOCK-UI-004",
      "status": "FAIL",
      "durationMs": 4805,
      "executedAt": "2026-12-17T11:16:13",
      "errorMessage": "Продуктовий дефект: на редагуванні один із двох збережених ресурсів (витрачено 3, поточний 0) має порожнє поле; інший ресурс із додатним залишком видимий. Зміна опису й save не досягнуті. Multiple Failures (1 failure)\r\n-- failure 1 --\r\n[Збережена сировина «nsp-stock-afab1414-positive_1797498906126_T3»: назва й витрата 3.0; фактичні рядки {=3.0, nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт=0.125}] \r\nExpecting any element of:\r\n  [\"\"=3.0,\r\n    \"nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт\"=0.125]\r\nto satisfy the given assertions requirements but none did:\r\n\r\n\"\"=3.0\r\nerror: java.lang.AssertionError: \r\nExpecting actual:\r\n  \"\"\r\nto start with:\r\n  \"nsp-stock-afab1414-positive_1797498906126_T3 - доступно:\"\r\n\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$2(NonSeriesProductionFormPage.java:232)\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$1(NonSeriesProductionFormPage.java:231)\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$0(NonSeriesProductionFormPage."
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-001",
      "status": "PASS",
      "durationMs": 5090,
      "executedAt": "2026-12-17T11:16:18",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-006",
      "status": "PASS",
      "durationMs": 6021,
      "executedAt": "2026-12-17T11:16:07",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-003",
      "status": "PASS",
      "durationMs": 16520,
      "executedAt": "2026-12-17T11:16:36",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-002",
      "status": "PASS",
      "durationMs": 13267,
      "executedAt": "2026-12-17T11:16:23",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-API-001",
      "status": "PASS",
      "durationMs": 2456,
      "executedAt": "2026-12-17T11:14:27",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-NSP-STOCK-UI-005",
      "status": "FAIL",
      "durationMs": 42370,
      "executedAt": "2026-12-17T11:15:24",
      "errorMessage": "Помилка автотесту: таймаут локатора вибору ресурсу після успішних перевірок списку й пошуку. Локатор виправлено; збереження та повторний GET перевіряються окремим прогоном r3. Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server"
    }
  ]
}
```

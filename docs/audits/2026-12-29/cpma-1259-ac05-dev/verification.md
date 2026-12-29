# Звірка TestNG та Allure · 29 грудня 2026

Джерела у target\cpma-1259-ac05-20261229 для кожного прогону — surefire-reports/testng-results.xml та allure-results/*-result.json. Для ERP додатково звірено tcm-results.jsonl.

## framework

TestNG 195 PASS · 0 FAIL · 0 SKIP. Allure 195 passed. Успішні конфігураційні кроки — 15.

| Метод | TestNG | Allure | UUID |
| --- | --- | --- | --- |
| allRunnableErpTestsAreRegisteredInRegressionSuite | PASS | passed | 47d0e5d1-fdf0-47a5-b642-deacde9c172f |
| uiSuiteMatchesUiClassesInRegression | PASS | passed | 0a358cdd-97b4-4284-92ad-4ed0237c6793 |

## r1

TestNG 4 PASS · 0 FAIL · 0 SKIP. Allure 4 passed. Успішні конфігураційні кроки — 23.

| Метод | TestNG | Allure | UUID |
| --- | --- | --- | --- |
| concurrentLatePartsPreserveAgreedKit | PASS | passed | 4f3cd7d4-37a5-44a9-a2c8-6fd48c2bf759 |
| kitUsesReceivedTemplateVersionAndClosesAfterLatePart | PASS | passed | 8d54eb1b-6ad4-4705-86ec-0167ff3459da |
| kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart | PASS | passed | 65979b5e-36b9-4297-aa58-362d4b64e99b |
| kitCompositionPopupReturnsAndLatePartClosesInvoice | PASS | passed | 2213e729-1279-45b5-a8d2-599b3ef2830b |

### Конфігураційні кроки очищення

| Метод | Стан | Початок | Завершення |
| --- | --- | --- | --- |
| cleanupFlow | PASS | 2026-12-29T12:16:49 EET | 2026-12-29T12:17:09 EET |
| cleanupInvoiceFlow | PASS | 2026-12-29T12:14:45 EET | 2026-12-29T12:15:10 EET |
| cleanupInvoiceFlow | PASS | 2026-12-29T12:15:26 EET | 2026-12-29T12:15:57 EET |
| cleanupInvoiceFlow | PASS | 2026-12-29T12:16:15 EET | 2026-12-29T12:16:34 EET |

### Дані для імпорту у TCM

```json
{
  "projectId": 1,
  "remoteRunId": "cpma-1259-ac05-dev-20261229-r1",
  "environment": "dev",
  "suite": "supplier-invoices",
  "runName": "CPMA-1259 · AC-05 · Комплекти з накладною · dev · r1",
  "buildName": "cpma-1259-ac05-dev-20261229-r1",
  "results": [
    {
      "testCaseId": "TC-SIF-API-031",
      "status": "PASS",
      "durationMs": 15046,
      "errorMessage": null,
      "executedAt": "2026-12-29T12:14:45.867327"
    },
    {
      "testCaseId": "TC-SIF-API-011",
      "status": "PASS",
      "durationMs": 8511,
      "errorMessage": null,
      "executedAt": "2026-12-29T12:15:26.609033300"
    },
    {
      "testCaseId": "TC-SIF-API-012",
      "status": "PASS",
      "durationMs": 9372,
      "errorMessage": null,
      "executedAt": "2026-12-29T12:16:15.210196700"
    },
    {
      "testCaseId": "TC-SIF-UI-008",
      "status": "PASS",
      "durationMs": 14468,
      "errorMessage": null,
      "executedAt": "2026-12-29T12:16:49.756828800"
    }
  ]
}
```

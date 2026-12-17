# Перевірки framework та cleanup

## Framework

- [invoice-edit-framework](../../../../target/invoice-edit-framework/testng-results.xml): 191 PASS / 0 FAIL / 0 SKIP.
  RegressionSuiteCompletenessTest: PASS.
- [invoice-edit-framework-final](../../../../target/invoice-edit-framework-final/testng-results.xml): 191 PASS / 0 FAIL / 0 SKIP.
  RegressionSuiteCompletenessTest: PASS.

## Cleanup

GENERATED залишено за чинним fixture на власних архівованих локаціях; DRAFT та receipt видалено. Кожна архівація в archiveOwnedEmptyStorage перевіряє повторним GET active=false. Нижче — конфігураційні результати afterClass; configuration failure відсутні.

### r1

- com.erp.tests.ui.ManualInvoiceUiTest: PASS (2026-12-11T15:55:21 EET — 2026-12-11T15:55:35 EET).
- com.erp.tests.functional.invoice.ManualInvoiceApiTest: PASS (2026-12-11T15:53:49 EET — 2026-12-11T15:54:03 EET).
- GENERATED retained: 12.

```text
id=7215 in owned storage id=15919 for archival
id=7216 in owned storage id=15919 for archival
id=7217 in owned storage id=15919 for archival
id=7218 in owned storage id=15919 for archival
id=7219 in owned storage id=15919 for archival
id=7223 in owned storage id=15919 for archival
id=7225 in owned storage id=15919 for archival
id=7226 in owned storage id=15919 for archival
id=7227 in owned storage id=15919 for archival
id=7230 in owned storage id=15919 for archival
id=7237 in owned storage id=15923 for archival
id=7238 in owned storage id=15923 for archival
```

### r2

- com.erp.tests.functional.invoice.ManualInvoiceApiTest: PASS (2026-12-11T15:58:26 EET — 2026-12-11T15:58:37 EET).
- GENERATED retained: 3.

```text
id=7246 in owned storage id=15927 for archival
id=7248 in owned storage id=15927 for archival
id=7249 in owned storage id=15927 for archival
```

### r3

- com.erp.tests.functional.invoice.ManualInvoiceApiTest: PASS (2026-12-11T16:00:42 EET — 2026-12-11T16:00:48 EET).
- GENERATED retained: 1.

```text
id=7251 in owned storage id=15932 for archival
```

## Конкурентні запити

TC-MAN-INV-API-011 PASS; інтервали обох пар PUT та PDF наведено у [results-r1.md](results-r1.md). Перевірено позитивне перекриття клієнтських HTTP. Перекриття транзакцій БД не доведено.

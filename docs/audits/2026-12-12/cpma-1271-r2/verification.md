# Перевірка прогону та cleanup

- Основний suite: 7 PASS / 0 FAIL / 0 SKIP; configuration failures 0.
- Framework: 191 PASS / 0 FAIL / 0 SKIP; RegressionSuiteCompletenessTest PASS.
- Maven основного та framework прогонів: BUILD SUCCESS.

## Власні дані та cleanup

- API: marker=iex-8acb0c52; source=16206; control=16207; receipts=[32745, 32747, 32749]; units=[3545, 3546, 3547]. Cleanup invoice export: errors=[]. Equipment comments cleanup: marker=eqcomment-90f27282; locations=[16205, 16206, 16207, 16208]; items=[3545, 3546, 3547]; historical sends=[]; errors=0.
- UI: marker=iex-b4971adc; source=16210; control=16211; receipts=[32751, 32753, 32755]; units=[3548, 3549, 3550]. Cleanup invoice export: errors=[]. Equipment comments cleanup: marker=eqcomment-f3fa69c9; locations=[16209, 16210, 16211, 16212]; items=[3548, 3549, 3550, 3551]; historical sends=[]; errors=0.

Обидві cleanupInvoiceExport конфігурації PASS. Equipment GET після видалення = 404, ресурс архівовано з GET active=false; для всіх восьми динамічних локацій повторний GET active=false. UI-одиниця 3551 також відстежена й прибрана. HTTP-запити та cleanup assertions виконані на dev; suite sweep вимкнено. Докази в Allure-вкладеннях, збережених колектором поряд зі звітом.

## Суміжна регресія

4 PASS / 0 FAIL / 0 SKIP; configuration failures 0, cleanup PASS. Власні запаси прибрані; вибір партій вимкнений; ресурси та локації архівовані, повторний GET локацій active=false. Завершені переміщення збережені як історія ERP. Allure-докази та TestNG XML збережені в cpma-1271-adjacent-dev-20261212-r2.

Обидва індекси доказів перевірені: усі посилання на локальні XLSX/PNG існують. Основний індекс: 14 XLSX-вкладень, 11 PNG; суміжний: 6 XLSX. Python py_compile sync/collector — PASS.

# Докази прогону 2026-12-04

## Playwright на dev

- TestNG — 3 PASS, 0 FAIL, 0 SKIP. Усі 14 конфігураційних методів завершилися зі статусом PASS.
- `TC-ANL-UI-007` · `statisticsShowsCorrectNonSeriesExpenseSum` · TestNG **PASS** · Allure **passed** · 3308 мс.
- `TC-ANL-UI-009` · `statisticsProductionTypeTabsFilterAndExportExcel` · TestNG **PASS** · Allure **passed** · 6046 мс.
- `TC-ANL-UI-015` · `excelWorkbookKeepsAllSheetsWithUnchangedEffectiveFilters` · TestNG **PASS** · Allure **passed** · 5266 мс.

## Framework

- TestNG — 191 PASS, 0 FAIL, 0 SKIP.
- `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**.

## Очищення

- `cleanupProductionAnalyticsFixture` — **PASS**.
- `classTeardown` — **PASS**.
- `globalTeardown` — **PASS**.
- `GET /server/api/v1/storages/15035` — `HTTP 200`, `active=false`.
- `GET /server/api/v1/storages/15036` — `HTTP 200`, `active=false`.
- `GET /server/api/v1/storages/15037` — `HTTP 200`, `active=false`.
- `GET /server/api/v1/storages/15038` — `HTTP 200`, `active=false`.
- `GET /server/api/v1/storages/15039` — `HTTP 200`, `active=false`.

## Звірка TCM

- production · проєкт 1 · `REQ-ANL-PRODUCTION` 124 · `AC-05` 588 · `TC-ANL-UI-009` 1449.
- production · `environment=dev` · `TC-ANL-UI-007` PASS, `TC-ANL-UI-009` PASS. [Прогін 475](http://tcm.local/test-runs/475)
- production · `environment=dev` · `TC-ANL-UI-015` PASS. [Прогін 476](http://tcm.local/test-runs/476)
- stage · проєкт 1 · `REQ-ANL-PRODUCTION` 134 · `AC-05` 619 · `TC-ANL-UI-009` 1493.
- stage · `environment=dev` · `TC-ANL-UI-007` PASS, `TC-ANL-UI-009` PASS. [Прогін 172](http://localhost:18100/test-runs/172)
- stage · `environment=dev` · `TC-ANL-UI-015` PASS. [Прогін 173](http://localhost:18100/test-runs/173)

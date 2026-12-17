# CPMA-1256 — Локації в журналі списань МШП

04.12.2026, Europe/Kyiv. ERP dev — `https://dev.cukerochka.sbs`, фактичний backend — `https://dev.cukerochka.sbs/server`. Chromium, підтримуваний suite `low-value-write-off-export`.

## Результат dev

**11 PASS, 0 FAIL, 0 SKIP, 0 помилок конфігурації.** У журналі немає випадайки «Локації». Робочий простір керує записами журналу та вмістом Excel. Дефектів у перевірених сценаріях не виявлено. [TestNG](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/testng-results.xml) · [Результати й індекс доказів](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-results.json)

Цільовий ретест `TC-MSHP-UI-010` — **1 PASS, 0 FAIL, 0 SKIP, 0 помилок конфігурації**. Відсутність випадайки підтверджено в окремій локації та в режимі «Всі локації». Після очищення журнал отримав HTTP 200 на запит зі скинутим пошуком і далі показував записи B. [TestNG ретесту](mshp-workspace-20261204-journal-retest/testng-results.xml) · [Всі локації](mshp-workspace-20261204-journal-retest/journal-02.png) · [Після очищення](mshp-workspace-20261204-journal-retest/journal-03.png)

## Покриття

- **REQ-MSHP AC-07 → TC-MSHP-UI-010 → `LowValueWriteOffTest#journalLocationAndPeriodFilters` → PASS.** У журналі немає дублюючого контролу. «Всі локації» повертають обидва тестові списання. У A і B по черзі видно лише відповідний запис. Пошук і період працюють у B. «Очистити» зберігає зроблений вибір робочого простору. [Початковий стан журналу](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/TC-MSHP-UI-010-0.png) · [Журнал після очищення](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/TC-MSHP-UI-010-1.png)
- **REQ-MSHP AC-07 → TC-MSHP-API-007 → `LowValueWriteOffTest#journalFiltersAndPagination` → PASS.** Точні ID у пошуку, запитах з однією та двома локаціями і діапазоном дат. Дві сторінки за розміру 1 повернули кожен запис один раз. API-фільтр `storageIds` далі підтримує кілька ID.
- **REQ-MSHP AC-06 → TC-MSHP-API-008 → `LowValueWriteOffTest#journalRbac` → PASS.** Бухгалтер читає список і деталі. Актор без потрібного права отримує 403, залишок контрольного ресурсу збережено.
- **REQ-MSHP-EXCEL AC-02 → TC-MSHP-XLSX-UI-002/003/004/005/006 → `LowValueWriteOffExportUiTest#exportsResourceSearch`, `#exportsCategoriesAndLocations`, `#exportsPeriod`, `#exportsCombinedAndResetFilters`, `#exportsEmptySearch` → 5 PASS.** Реальні XLSX звірено з точними операціями та ресурсами. Перевірено всі локації, A, B, контрольну категорію, включні межі періоду, пошук, перетин і очищення фільтрів. [XLSX усіх локацій](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/TC-MSHP-XLSX-UI-003-10.xlsx) · [XLSX локації A](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/TC-MSHP-XLSX-UI-003-14.xlsx) · [XLSX локації B](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/TC-MSHP-XLSX-UI-003-18.xlsx)
- **REQ-MSHP-EXCEL AC-01 → TC-MSHP-XLSX-UI-001 → `LowValueWriteOffExportUiTest#exportsCurrentHistory` → PASS.** Файл містить точні дані, включно з дробовими кількостями, окремою причиною і примітками. Повторний GET підтвердив, що експорт зберіг операції та залишки A і B.
- **REQ-MSHP-EXCEL AC-03 → TC-MSHP-XLSX-UI-007/008 → `LowValueWriteOffExportUiTest#exportsAllPages`, `#enforcesHistoryReadPermission` → 2 PASS.** Файл із другої сторінки містить усі 26 операцій і 27 рядків ресурсів. Бухгалтер завантажує дозволену вибірку. Актор без доступу отримує 403 через маршрут і API.

Тестові A і B створено динамічно з окремими записами. Перевірки стосуються вибору робочого простору, журналу та читання в Excel. Конкурентне списання, створення та редагування операцій як функції входять до окремих вимог. Ця зміна не додає конкурентних записів або зміни залишків, тож окремий сценарій перегонів поза scope.

## Cleanup

TestNG підтвердив `cleanupExportData` і `cleanup` зі статусом PASS. Повторні API-запити в cleanup підтвердили видалення власних списань, відсутність залишків і архівацію тестових локацій та ресурсів. Категорії видалено й перевірено у довіднику, тимчасових акторів деактивовано й перевірено повторним GET. В обох фінальних маніфестах черги списань та надходжень порожні. [Маніфест експорту](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/low-value-write-off-owned-mshp-5f2cbaf5.json) · [Маніфест журналу](mshp-workspace-20261204-dev-01/mshp-workspace-20261204-dev-01-evidence/low-value-write-off-owned-mshp-c18f45e4.json)

Cleanup ретесту також PASS, черги списань та надходжень порожні. [Маніфест ретесту](mshp-workspace-20261204-journal-retest/low-value-write-off-owned-mshp-c27f42a2.json)

## Перевірки тестового коду

Фінальний suite `framework` — **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG framework](framework-testng.xml)

## Ревізії ERP

- **Backend `tk`** — Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch пройшов. Прочитано отриманий `forgejo/develop` `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`. Локальний `develop` відстає на 354 коміти без власних комітів. У робочому дереві є незакомічені зміни, тому checkout залишився на поточній гілці.
- **Frontend `tk-ui`** — Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch відхилено через автентифікацію, тому свіжість frontend-коду Forgejo не підтверджена. Прочитано локальний `forgejo/develop` `9390b9f4db05f3ad992803f8c26b8bc8c4973f87`, коміт CPMA-1256. Локальний `develop` відстає від цього ref на 452 коміти без власних комітів. Checkout має незакомічені зміни. Висновок щодо dev базується на фактичних UI, API та XLSX перевірках.

## TCM

- **Stage** — погоджений `http://localhost:18100`, проєкт 1. Відсутні записи МШП відновлено за наявними бізнес-ID. Звірено вимоги, 5 релевантних AC, 11 автоматизованих кейсів і статуси двох прогонів. [REQ-MSHP](http://localhost:18100/features/129) · [REQ-MSHP-EXCEL](http://localhost:18100/features/130) · [UI-010](http://localhost:18100/test-cases/1470) · [XLSX-UI-003](http://localhost:18100/test-cases/1473) · [XLSX-UI-005](http://localhost:18100/test-cases/1475) · [Прогін журналу](http://localhost:18100/test-runs/164) · [Прогін Excel](http://localhost:18100/test-runs/165) · [Звірка прогонів](tcm-stage-runs.json)
- **Production** — погоджений `http://tcm.local`, проєкт 1. Звірено зміни в AC-07 і AC-02, текстах вимог та трьох кейсах зі збереженням їхніх ID. Звірено статуси обох прогонів. [REQ-MSHP](http://tcm.local/features/180) · [REQ-MSHP-EXCEL](http://tcm.local/features/186) · [UI-010](http://tcm.local/test-cases/2148) · [XLSX-UI-003](http://tcm.local/test-cases/2244) · [XLSX-UI-005](http://tcm.local/test-cases/2246) · [Прогін журналу](http://tcm.local/test-runs/466) · [Прогін Excel](http://tcm.local/test-runs/467) · [Звірка вимог і кейсів](tcm-production-readback.json) · [Звірка прогонів](tcm-production-runs.json)
- **Цільовий ретест** — 1 PASS у кожному TCM, `environment=dev`. [Stage 166](http://localhost:18100/test-runs/166) · [Production 468](http://tcm.local/test-runs/468) · [Звірка stage](tcm-stage-retest.json) · [Звірка production](tcm-production-retest.json)

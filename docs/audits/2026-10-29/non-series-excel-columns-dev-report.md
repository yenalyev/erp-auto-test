# Несерійне виробництво — кількості й опис у Excel

Дата: 29.10.2026, Europe/Kyiv. ERP: `https://dev.cukerochka.sbs`,
API: `https://dev.cukerochka.sbs/server`. Ідентифікатор: `nsp-excel-columns-20261029`.
Вимога: [REQ-NSP-EXCEL](../../REQ-NSP-EXCEL.md), доповнення AC-08–AC-10.

## Scope і контракт

Перейменування старої «Кількість» на «Кількість на од.»; нова числова «Кількість»
дорівнює нормі матеріалу × об'єму свого виробу; «Опис» містить опис виробництва.
Новий порядок колонок не є предметом перевірки. Порожній опис очікується порожнім.
Зачеплена регресія: фільтри, порожня вибірка, всі сторінки, межі локацій,
сусідні поля та незмінність виробничих записів і залишків.
Користувач явно погодив вилучення статусу 29.10.2026; поточний файл має десять
колонок, регресія не вимагає фільтра або колонки статусу.
Нові правила RBAC і продуктивність великих файлів поза scope.
Перегони не потрібні: GET експорту лише читає дані, не резервує залишки й не генерує
унікальні бізнес-номери; stock preparation не є зміною цієї фічі.

## Код SUT

`git fetch origin` успішний для обох репозиторіїв. Оновлення checkout заблоковано
наявними локальними змінами; stash/reset/перемикання гілки не виконувалися.

- `tk`: гілка `codex/planerka`, прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`,
  `origin/develop=f77f09c9888d0d1e12d22f52bf8f90b22bc9d3d4`; локальна develop
  випереджає/відстає від remote на 0/14 комітів.
- `tk-ui`: гілка `codex/planerka`, прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`,
  `origin/develop=89b17bb131ee24e541f16bdce28b14fba76e9e3c`; локальна develop
  випереджає/відстає на 0/13 комітів.

Свіжість checkout не підтверджена. Після fetch додатково прочитані саме файли
`origin/develop` за вказаними remote SHA через `git show`, без перемикання dirty checkout.
Вони вже містять newProduct, три нові Excel-колонки й вилучення статусу.
Локальний
`NonSeriesProductionExportFacade` формує старі дев'ять колонок.
UI викликає GET export з поточними бізнес-фільтрами й завантажує blob.
Код SUT не змінювався. Висновок про dev робиться за виконанням, а не checkout.

## Плановане покриття до запуску

- AC-08 → TC-NSP-XLSX-API-008 → `exportsPerUnitQuantityColumn`: заплановано.
- AC-09 → TC-NSP-XLSX-API-009 → `exportsCalculatedTotalQuantity`: заплановано;
  1.25 × 3.5 = 4.375, об'єм 1, три матеріали, без сировини.
- AC-10 → TC-NSP-XLSX-API-010 → `exportsDescriptionsIncludingEmptyValues`:
  заплановано; різні описи, українські символи, <>&, лапки, newline, null/empty.
- AC-08/09/10 → TC-NSP-XLSX-UI-005 → `downloadsQuantityAndDescriptionColumns`:
  заплановано; реальна кнопка, download, скріншот, аналіз XLSX.
- AC-01–07 → попередні 7 API та 4 UI методи `NonSeriesExcelExport*Test`:
  запланована суміжна регресія з оновленим контрактом 11 колонок.

## Виконання

Підтримуваний suite `non-series-excel-export`, `env=dev`, Java 21, Playwright Chrome.
DB/SSH та глобальний orphan sweep вимкнено; tracked cleanup залишається активним.
Автопублікацію вимкнено для адресного імпорту фактичних результатів до обох TCM.
Класи вже зареєстровані у `regression`, `non-series-production`, API `functional`, UI `ui`.

Позитивні перевірки: **10 API PASS + 5 UI PASS** в окремих збережених виконаннях.
Незалежний негативний сценарій `TC-NSP-XLSX-API-011` — **FAIL** через POST із
`description=null` → HTTP 500. Експорт null-опису не досягнуто.
Актуальний `framework` після всіх Java-змін: **145 PASS / 0 FAIL / 0 SKIP**,
включно з `RegressionSuiteCompletenessTest` та 7 перевірками Excel-верифікатора.
Операції cleanup і синхронізація результатів перевіряються окремо нижче.

## Історія підготовки

1. Перший dev-запуск: 0 PASS / 0 business FAIL / 15 SKIP, дві configuration failures.
   Старий payload product більше не приймається: HTTP 400 вимагає newProduct/productResourceId.
   Фікстуру виправлено за свіжим UI-контрактом origin/develop.
2. Повтор: 0 PASS / 0 business FAIL / 15 SKIP, дві configuration failures.
   Створення запису з description=null повернуло HTTP 500 `Something went wrong`.
   Записи з непорожнім та порожнім рядком опису перед цим створено успішно.
   Поточний UI завжди передає рядок. Для незалежних перевірок null замінено порожнім
   рядком; це не доводить експорт legacy-null. Ця частина AC-10 залишається неперевіреною.
   Збережено окремий прогін та докази. Пізніше додано й один раз виконано незалежний
   API-011 із цим очікуванням, щоб дефект залишався автоматичною FAIL-регресією.
3. Framework: sandbox-спроба зависла й зупинена. Повтор поза sandbox: 144 PASS / 1 FAIL,
   без SKIP. Єдиний failure — `NonSeriesAdjacentApiTest` ще не був зареєстрований
   у regression під час перевірки; клас додано паралельною роботою в спільному workspace,
   зараз він уже зареєстрований. Після завершення Java-змін framework дав 145/145 PASS.
4. API виконання дало 10 PASS. Під час cleanup сервіс dev повернув 502/503;
   UI-вхід став недоступним. Прогін зупинено, 5 ще не виконаних UI кейсів позначені
   BLOCKED за Allure-фактами, повного фінального TestNG XML у перерваного запуску немає.
5. Перший UI-ретест: 0 PASS / 5 FAIL через старий індекс комірки продукту. Розмітку
   перевірено за origin/develop і скріншотом; Page Object тепер шукає заголовок Продукт
   та його прямий текст без дочірньої назви партії.
6. Другий UI-ретест: 2 PASS / 3 FAIL. Запитаний Excel download і друга сторінка PASS;
   календар потребував кнопки Застосувати, empty state не містив таблиці.
   Виправлені лише тести: використано існуючий AppliedDateRangePickerComponent,
   для порожнього результату перевіряється повідомлення та відсутність рядків.
7. Фінальний UI-ретест: усі 5 методів PASS, файли й скріншоти збережені в Allure.

## Фактична трасованість AC

- AC-01 → API-001/002/004/005 + UI-001 → PASS: поточні назва, матеріал, дати,
  включні межі та кирилиця/регістр. Статус вилучено за явною відповіддю користувача.
- AC-02 → API-005 + UI-002 → PASS: AND фільтрів, усі матеріали виробу збережені.
- AC-03 → API-006 + UI-002 → PASS: змінені/очищені умови й наступні файли.
- AC-04 → API-006 + UI-003 → PASS: файл із десятьма заголовками без даних.
- AC-05 → API-007 + UI-004 → PASS: export усіх сторінок, 26 виробів із другої UI-сторінки.
- AC-06 → API-001/003 + усі UI export → PASS: десять актуальних колонок без статусу,
  типи чисел, сусідні поля, рядки матеріалів, виріб без сировини.
- AC-07 → API-007 + UI-004 → PASS: основна/контрольна/обидві локації;
  незмінні записи й залишки до/після експорту.
- AC-08 → API-008 `exportsPerUnitQuantityColumn` + UI-005 → PASS:
  «Кількість на од.» і норми 1.25 / 0.125 / 2.5.
- AC-09 → API-009 `exportsCalculatedTotalQuantity` + UI-005 → PASS:
  1.25 × 3.5 = 4.375; об'єм 1; три матеріали; відсутня сировина.
- AC-10 → API-010 `exportsDescriptionsIncludingEmptyValues` + UI-005 → PASS
  для тексту, Unicode, <>&, лапок, newline та empty string.
  API-011 `createsNullDescriptionAndExportsBlank` → FAIL на create HTTP 500;
  безпосередній експорт null-опису заблокований цим дефектом. AC-10 повністю не PASS.

Усі TC мають префікс `TC-NSP-XLSX-`; методи API — у
[NonSeriesExcelExportApiTest](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesExcelExportApiTest.java),
UI — у [NonSeriesExcelExportUiTest](../../../src/test/java/com/erp/tests/ui/NonSeriesExcelExportUiTest.java).

## Дефект — null-опис повертає HTTP 500

Передумови: dev ERP, ADMIN, власна production-локація, доступні одиниця та категорія.

1. POST `/api/v1/non-series-production` із валідним `newProduct`, amount=1,
   workerQty=2, поточними start/end, storageId власної локації,
   resourceUsageList=[] і description=null.
2. Очікується збереження nullable опису й можливість експорту з порожньою коміркою.

Actual: HTTP 500, `Something went wrong`. Дата останнього відтворення — 29.10.2026.
Порівняльні сценарії з empty string успішні. `NonSeriesProduction.description`
nullable у entity; DTO й валідатор не забороняють null. Точну серверну причину без
логів dev не встановлено. Вплив: API-клієнт без опису не може створити запис;
повноту AC-10 для null не підтверджено. Продуктовий код не виправлявся.

## Докази й cleanup

- [Завантажений через UI Excel](non-series-excel-columns-ui.xlsx),
  [ключовий скріншот](non-series-excel-columns-ui.png).
- [10 API PASS — факти з Allure та 27 XLSX](nsp-excel-columns-dev-final-20261029-results.json).
- [5 UI PASS — TestNG, 9 XLSX і 14 скріншотів](nsp-excel-columns-ui-verified-20261029-results.json),
  [TestNG XML](nsp-excel-columns-ui-verified-20261029-testng.xml).
- [Null 1 FAIL — TestNG](nsp-excel-columns-null-20261029-results.json),
  [XML з відповіддю HTTP 500](nsp-excel-columns-null-20261029-testng.xml).
- [Framework 145 PASS](non-series-excel-columns-framework-final.xml).
- Всі докази й сирі логи окремих спроб: `target/nsp-excel-columns-*20261029/`;
  reporter копіює лише XLSX, скріншоти та фактичні результати, не cookies/секрети.

Cleanup завершено для фінального UI і null-прогону: configuration failures=0;
власні виробництва й отримання видалено, складські рядки прибрано, продукти й
сировину архівовано з повторним GET. Для UI перевірено active=false локацій
6442–6445, для null — 6458–6461.
Попередні невдалі UI-прогони й null-підготовки також завершили штатний tracked cleanup.
Початкові ресурси з нульовими складськими рядками та перерваний через 503 cleanup
відновлено після доступності dev за точними ID/іменами успішних відповідей:
[8 локацій + 6 ресурсів першої спроби](non-series-excel-columns-initial-cleanup.md),
[4 локації + 11 ресурсів API-прогону](non-series-excel-columns-final-cleanup.md).
Окремий read-only контроль [ресурсів null-сценарію](non-series-excel-columns-null-cleanup.md)
перевіряє відсутність активного продукту після HTTP 500.

## TCM і завершення

Production endpoint `http://tcm.lab`, local `http://localhost:18100`, project=1.
MCP tcm-ai налаштований на 8100 і не використовувався для local; для local застосовано
AI API 18100, а для імпорту після HTTP 405 — підтримуваний `/api/autotest/runs` із
локальним autotest token. Production import виконаний через MCP tcm-ai-prod.

- Production: [API — run 282](http://tcm.lab/test-runs/282),
  [фінальний UI — run 291](http://tcm.lab/test-runs/291),
  [null FAIL — run 290](http://tcm.lab/test-runs/290).
- Local: [API — run 345](http://localhost:18100/test-runs/345),
  [UI — run 349](http://localhost:18100/test-runs/349),
  [null — run 348](http://localhost:18100/test-runs/348).
- Історія: prod 280/281 (15 SKIP), 285 (5 FAIL локатора), 286 (2 PASS/3 FAIL helpers);
  local відповідно 343/344, 346, 347. Старі результати не перезаписані.
- Приклади прив'язаних кейсів: [prod API-008](http://tcm.lab/test-cases/by-test-id/TC-NSP-XLSX-API-008),
  [prod UI-005](http://tcm.lab/test-cases/by-test-id/TC-NSP-XLSX-UI-005),
  [prod API-011](http://tcm.lab/test-cases/by-test-id/TC-NSP-XLSX-API-011);
  [local API-008](http://localhost:18100/test-cases/by-test-id/TC-NSP-XLSX-API-008),
  [local UI-005](http://localhost:18100/test-cases/by-test-id/TC-NSP-XLSX-UI-005),
  [local API-011](http://localhost:18100/test-cases/by-test-id/TC-NSP-XLSX-API-011).
- Оновлені вимоги й AC: [production REQ-NSP-EXCEL](http://tcm.lab/features/154/detail),
  [local REQ-NSP-EXCEL](http://localhost:18100/features/154/detail).
- Повторне читання production підтвердило однакову документацію, усі 10 AC,
  16 ACTIVE автоматизованих кейсів та останні статуси **15 PASS / 1 FAIL**:
  [перевірка каталогу](non-series-excel-columns-prod-verification.json),
  [усі збережені production-прогони](non-series-excel-columns-prod-runs-final.json).
  Local перевірка збережена в [каталозі local](non-series-excel-columns-local-catalog.json);
  імпорти мають matched=усім переданим кейсам, unmatched=[] та outOfScope=[].

Збережено 36 Excel-файлів фінального позитивного покриття: 27 API та 9 UI.
Останні статуси 16 різних TC звірені з фактичними Allure/TestNG результатами,
а не підсумовані з невдалими історичними спробами.

Статус роботи агента: **завершено з виявленим дефектом** після перевірки cleanup і TCM.
Стан продукту: позитивні сценарії трьох змін PASS; повний AC-10 не PASS через
створення з null. Експорт null після успішного збереження лишається невиконаним;
його ретестувати після виправлення create. Повна ERP-регресія та нова RBAC-матриця
не входили до scope й не запускалися.

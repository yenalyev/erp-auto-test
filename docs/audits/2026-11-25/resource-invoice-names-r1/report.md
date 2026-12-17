# Назви ресурсів з накладних — dev, 2026-11-25

> Оновлення контракту: користувач визнав підпис без лапок нормою.
> Дефект щодо лапок скасовано; актуальним залишається дефект картки.
> Цей документ зберігає початкову перевірку та її фактичні результати.
> Поточний статус — [у звіті за уточненим контрактом](accepted-contract-r2-report.md).

Статус роботи: завершено з виявленими дефектами. Стан продукту: фіча
не пройшла приймання — відсутні назви в картці та лапки у підписі.
Основний прогін: **6 PASS / 2 FAIL / 0 SKIP**, configuration failures: 0.
Суміжна регресія: **3 PASS**. Framework: **159 PASS**, включно з
`RegressionSuiteCompletenessTest`.
Середовище: `https://dev.cukerochka.sbs`, API
`https://dev.cukerochka.sbs/server`. Дата й час звіту: Europe/Kyiv.

## Контракт і scope

[Вимога](../../../REQ-RES-INVOICE-NAMES.md). Пункт 3 уточнено користувачем:
картка, відкрита через олівець — `/resources/update/:id`.
Виконано 3 API + 5 UI сценаріїв, суміжну регресію сортування каталогу
та framework suite з `RegressionSuiteCompletenessTest`.
Оцінка перегонів: читання не змінює залишки, резерви чи спільні номери;
окремий конкурентний сценарій для цієї фічі не потрібний.
Повна ERP-регресія й повна матриця бізнес-ролей не запускалися.

## Ревізії SUT

Для обох виконано `git fetch forgejo` з точного remote URL. `origin` GitLab
не використовувався як джерело. Файли продукту не змінювалися.

- Backend: <https://forgejo.faita.army/CandyShop/candyshop-backend.git>.
  Робоча гілка `codex/planerka`, HEAD
  `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; дерево має 102 змінені/нові
  записи. Fetch успішний, отримано й фактично прочитано `forgejo/develop`
  `0763440acbf03bcb6bc988c830c1de65ef1b353d`. Локальна develop
  `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, порівняння з remote: 0/239.
  Оновлення checkout пропущено через сторонні зміни; читання через
  `git show`/`git grep forgejo/develop`.
- Frontend: <https://forgejo.faita.army/CandyShop/candyshop-frontend.git>.
  Робоча гілка `codex/planerka`, HEAD
  `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; дерево має 78 змінених/нових
  записів. Fetch успішний, отримано й фактично прочитано `forgejo/develop`
  `bf9fb27929b4c219e6ebb5f7818340334e7b4dd6`. Локальна develop
  `3d7bbc089eb320b8918e7a43f79492023f13a836`, порівняння з remote: 0/330.
  Оновлення checkout пропущено через сторонні зміни; читання через Git.

Ці SHA — прочитаний код, не підтвердження розгорнутої ревізії dev.
Backend `ResourceFacade.getPage` додає ACCOUNTING JSON; пошук реалізований
у `ResourceSpecifications` і native `ResourceRepository.getPageByFiltersAndAccess`.
Frontend `ResourcesListPage` використовує `highlightText`, tooltip і
`invoiceMatchText`; маршрут картки — `ResourceUpdatePage`/`ResourceForm`.

## AC → TC → метод → результат і доказ

Усі заплановані сценарії виконано. [Фактичний TestNG](resource-invoice-names-dev-20261125-r1-testng-results.xml),
[Allure-статуси, cleanup та індекс доказів](resource-invoice-names-dev-20261125-r1-evidence.md).

- AC-01 → `TC-RES-INAMES-UI-001` → `namesHaveDottedUnderlineAndCompleteTooltip`
  → **PASS**: computed underline/dotted/3px, hover з обома назвами,
  FLIGHT виключений, ресурс без назв без trigger. API-001 додатково
  підтвердив JSON array назв. UI-001 screenshots у індексі доказів.
- AC-02 → `TC-RES-INAMES-API-001/002` →
  `globalSearchReturnsCanonicalAndAccountingMatches`,
  `scopedSearchPreservesVisibilityAndPagination`; UI-002/004 → **PASS**.
  Перевірено canonical name, ACCOUNTING aliases, нижній/верхній регістр,
  два aliases без дубля ресурсу, native scoped query, size=1 і наступну
  порожню сторінку, відсутній збіг і очищення поля реальними UI-діями.
- AC-03 → `TC-RES-INAMES-UI-002/003/004` →
  `aliasOnlySearchShowsSmallHighlightedSubtitle`,
  `aliasSubtitleUsesAgreedQuotationFormat`,
  `canonicalNameMatchSuppressesInvoiceSubtitle` → UI-002/004 **PASS**,
  UI-003 **FAIL**. Дрібний текст, обидва збіги, колір mark як у назві та
  умова приховування працюють; узгоджені лапки `«…»` відсутні.
  [Скріншот підпису](<resource-invoice-names-dev-20261125-r1/TC-RES-INAMES-UI-003 _ формат підпису-1e19da0f-e91f-4e93-a3c8-3a355a832060-attachment.png>).
- AC-04 → `TC-RES-INAMES-UI-005` →
  `resourceCardDisplaysInvoiceNamesAfterReload` → **FAIL**.
  Клік олівця відкриває правильний ресурс 11914. Обидві ACCOUNTING назви
  невидимі одразу та після reload; чотири незалежні невдалі перевірки.
  Сусідня картка без назв не містить чужих aliases.
  [Картка після reload](<resource-invoice-names-dev-20261125-r1/TC-RES-INAMES-UI-005 _ картка_ reload_true-2d5fd377-a0c0-4707-800c-167c14d9fdfe-attachment.png>).
- AC-05 → `TC-RES-INAMES-API-002/003` →
  `scopedSearchPreservesVisibilityAndPagination`,
  `anonymousCannotReadInvoiceAliases`; snapshot readback усіх сценаріїв
  → **PASS**: недоступний ресурс 11913/11917 відсутній у scoped content/count,
  контрольна локація порожня, anonymous отримав 401/403 без назв.
  Каталог і ACCOUNTING mappings сусідів незмінні після читання.

Підсумок AC: AC-01/02/05 PASS; AC-03 FAIL на форматі (основна логіка PASS);
AC-04 FAIL. Невиконаних сценаріїв обраного scope немає. Порядок aliases
не перевірявся, бо не заданий контрактом. Ролі крім ADMIN/anonymous і повна
ERP-регресія поза scope, а не оголошені PASS.

## Виявлені дефекти

1. **Картка ресурсу не показує назви з накладних** (вплив: основний AC-04).
   На dev для ресурсу `rin-8c868a12 Каталог_1795615578978_T3` список і tooltip
   мають `Накладна Сапфір-rin-8c868a12 Перша` та
   `Інша Сапфір-rin-8c868a12 Друга`, картка через олівець — жодної.
   Reload не змінює результат. Скріншоти й текст картки збережено.
   Прочитаний код `ResourceForm/useResourceForm` не має відображення цих
   назв, `ResourceFacade.getById` не додає ACCOUNTING JSON на відміну від
   списку. Це пояснення коду, а висновок про dev спирається на UI-прогін.
2. **Підпис збігу в накладній не містить лапок з вимоги** (вплив: формат AC-03).
   Очікувано `У накладній: «…»`; фактично `У накладній: Інша Сапфір-rin-8c868a12 Друга, Накладна Сапфір-rin-8c868a12 Перша`.
   Пошук і підсвічування працюють. Це окремий форматний дефект.

Продуктовий код не виправлявся. Assert очікуваної поведінки залишено;
FAIL не прихований skip/manual або послабленням перевірок.

## Перевірки тестового коду та регресії

- Початкова повна компіляція успішна. Після останнього доповнення cleanup
  основний код повторно скомпільовано, але загальний testCompile заблокував
  сторонній `OperationHistoryTabsAccessUiTest`: відсутній
  `OperationHistoryTabsPage.summaryCard(String)` (10 помилок). Цей код
  не змінювався. Цільові класи фічі й сортування успішно скомпільовано
  `javac` з поточними основними класами і classpath Maven.
  [Повна історія компіляції](compilation.md).
- [Framework](framework-results.md): 159 PASS, 0 FAIL/SKIP/configuration failures;
  повнота `regression.xml` PASS. Перший запуск мав 0 виконаних тестів через
  відсутні bytecode двох framework-тестів після перерваної компіляції.
  Їх докомпільовано, результати повторного запуску збережено окремо.
- [Суміжний TestNG](adjacent-testng-results.xml): 3 PASS, 0 FAIL/SKIP/configuration
  failures. `ResourceModifiedSortApiTest` перевірив ASC/DESC у глобальному й
  scoped списках, пагінацію, порожній пошук; `ResourceModifiedSortUiTest`
  перевірив реальні кліки ASC/DESC/reset і відсутність 5xx.
- Нові класи включено у `regression.xml`, API — `functional.xml`, UI —
  `ui.xml`; окремий підтримуваний domain suite `resource-invoice-names.xml`.
  `git diff --check` для змінених наявних файлів успішний.

Виконання: `mvn -o surefire:test -Denv=dev -Dsuite=resource-invoice-names`,
`-Dsuite=framework`, `-Dsuite=resource-modified-sort` з окремими каталогами
результатів. Зовнішню автопублікацію listeners вимкнено
`-Dtcm.enabled=false -Dgoogle.sheets.enabled=false`; результати імпортовані
після перевірки XML. `-Dsuite.artifact.sweep=false` зберігає cleanup лише
за точними власними ID. Артефакти збірки після виконання перенесені у
`target/resource-invoice-names-dev-20261125-r1`.

## Cleanup

**Підтверджено.** Для основної фічі: 10 власних mappings видалено,
8 ресурсів 11910–11917 і 6 локацій 10102/10103/10104/10106/10107/10108
архівовано, області 283/284 видалено. 16 readback attachments підтвердили
`mappings=[]`, `active=false`, `region GET=404`; configuration failures немає.

Суміжна регресія: 6 ресурсів 11918–11923 та локації 10110/10113 архівовані,
області 285/286 відсутні. Legacy `resolveParentUnit` додатково створив
runtime-локацію 10109, яку fixture не прибрала при вимкненому suite sweep.
Її точні ID/ім'я відновлено з власної відповіді створення, архівовано та
перечитано через API. [11 фінальних перевірок cleanup](adjacent-cleanup.md),
[маніфест власності](adjacent-owned-manifest.json). Сторонні локації, у тому
числі бізнес-батьківська локація runtime parent, не змінювалися.

## TCM

Прочитано поточні записи обох середовищ. Релевантного REQ/TC назв накладних
не знайдено; `REQ-RES-002` покриває CRUD/фото, тому фіча має окремий
`REQ-RES-INVOICE-NAMES` зі стабільними 8 TC й 5 AC.
Фактичні MCP endpoints за config: `tcm-ai` → localhost:8100,
`tcm-ai-prod` → tcm.lab. Застосовано AI API правильних endpoints:
production `http://tcm.local`, stage `http://localhost:18100`, project 1.
В обох середовищах збережено й перечитано 5 AC, 8 ACTIVE автоматизованих
кейсів, їхні тексти, кроки, expectedResult, automation links та зв'язки.
Результати імпортовано після перевірки TestNG; статуси всіх кейсів і
збережених run items збігаються, unmatched/outOfScope немає.

- Production: [REQ і 8 кейсів](http://tcm.local/projects/1?feature=204),
  [фіча: прогін 379](http://tcm.local/test-runs/379),
  [регресія: прогін 380](http://tcm.local/test-runs/380).
- Stage: [REQ і 8 кейсів](http://localhost:18100/projects/1?feature=201),
  [фіча: прогін 472](http://localhost:18100/test-runs/472),
  [регресія: прогін 473](http://localhost:18100/test-runs/473).

[Production вимоги/кейси на момент r1](tcm-production-contract-r1-records.md),
[stage вимоги/кейси на момент r1](tcm-stage-contract-r1-records.md),
[production результат readback](resource-invoice-names-dev-20261125-r1-tcm-production-run.json),
[stage результат readback](resource-invoice-names-dev-20261125-r1-tcm-stage-run.json).

## Тестові активи

- [API-тести](../../../../src/test/java/com/erp/tests/functional/resource/ResourceInvoiceNamesApiTest.java).
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java).
- [Fixture](../../../../src/main/java/com/erp/fixtures/ResourceInvoiceNamesFixture.java).
- [Синхронізація TCM](../../../../scripts/sync_tcm_resource_invoice_names.py).
- [Збирання фактичних результатів](../../../../scripts/collect_resource_invoice_names_results.py).
- [Докази UI й cleanup](resource-invoice-names-dev-20261125-r1-evidence.md):
  11 скріншотів і 16 основних cleanup readbacks. Два дефектні екрани
  додатково візуально переглянуто агентом.

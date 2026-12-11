# Вага виробів — звіт dev, 2026-11-23

Статус роботи агента: погоджений обсяг виконано. Стан продукту в перевірених сценаріях: PASS; дефектів не виявлено. Усі 5 AC мають фактичні API/UI докази. Це не висновок щодо непогоджених граничних правил, перелічених нижче.

## Середовище та контракт

- ERP: `https://dev.cukerochka.sbs`; API: `https://dev.cukerochka.sbs/server`. Перед запуском GET users/me повернув 401 без сесії; тести виконано з браузерною OAuth-сесією ADMIN.
- [Погоджена вимога](../../../REQ-RES-WEIGHT.md): остання техкарта виробництва **із вагою** для output. Новіші порожні карти пропускаються; fallback — точна властивість `Вага, г`. Це останнє явне уточнення користувача.
- Формат з техкарти: `1490 г`; перевірений приклад `(1480+1500)/2`, output amount=1. На залишках вага одиниці не множиться на кількість 3.

## Результати та докази

- Фіча `product-weight-dev-20261123-r1`: **8 PASS / 0 FAIL / 0 SKIP**, 0 configuration failures; 5 API + 3 UI. [TestNG](product-weight-dev-20261123-r1/testng-results.xml), [підсумок з посиланнями на кожний Allure результат](product-weight-dev-20261123-r1-results.json).
- Суміжний підтримуваний suite `resource-excel-export`: **4 PASS / 0 FAIL / 0 SKIP**, 0 configuration failures. Перевірено реальний XLSX, точні ID/старі колонки й властивості, активний/архівний ресурс, відмову неавторизованому та UI download. [TestNG](resource-excel-adjacent/testng-results.xml), [результати](resource-excel-adjacent-run-payload.json).
- Остаточний `framework`: **156 PASS / 0 FAIL / 0 SKIP**, 0 configuration failures. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG](framework-final/testng-results.xml), [підсумок](framework-final/summary.json). Початковий framework також мав 156 PASS; фінальний повтор виконано після останньої зміни payload fixture.
- Скіл `test-feature` перевірено через `quick_validate.py`: `Skill is valid!`. Залежність валідатора PyYAML встановлено лише в `target/skill-validation-deps`.
- Усі 9 UI PNG збережені разом із Allure HTTP-запитами/відповідями. Ключові скріншоти Ресурсів і Залишків переглянуто візуально; вага читабельна, одиниці коректні.

[Ресурси: 1490 г](product-weight-dev-20261123-r1/allure-results/ac36c360-d185-4fa2-bead-691ff7f8cced-attachment.png); [Залишки: 1490 г та кількість 3](product-weight-dev-20261123-r1/allure-results/f97f3819-4cf6-447a-a969-ab05ace7a74b-attachment.png)

## AC → TC → метод → фактичний результат

### AC-01 — видима вага на Залишках

- `TC-RES-WEIGHT-UI-001` → `techMapWeightIsVisibleInResourcesAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/c3ea8f6d-6682-4560-b7ae-fc42320b8cbc-result.json).
- `TC-RES-WEIGHT-UI-002` → `propertyFallbackAndMissingWeightRenderCorrectly` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/f355a1e1-b8cd-4a9c-9162-3c158722b9d3-result.json).
- `TC-RES-WEIGHT-UI-003` → `newerWeightlessMapKeepsEarlierWeightOnBothPages` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/bb6ed183-43fe-4348-85c4-05940083fe08-result.json).
- `TC-RES-WEIGHT-API-001` → `averageAndPriorityAreConsistentAcrossCatalogAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/55cc4e09-6d83-4e66-86f6-feed89f726f7-result.json).
- `TC-RES-WEIGHT-API-003` → `newerMapWithoutWeightDoesNotHideEarlierWeightedMap` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/56c2c9ca-db7b-48a7-b681-335c1b43dfc9-result.json).
- `TC-RES-WEIGHT-API-004` → `propertyFallbackWorksWithoutMapAndWithWeightlessMap` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/69b36a32-b0f7-4b39-a8bf-070c6f09447c-result.json).

### AC-02 — рядок Вага у Властивостях

- `TC-RES-WEIGHT-UI-001` → `techMapWeightIsVisibleInResourcesAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/c3ea8f6d-6682-4560-b7ae-fc42320b8cbc-result.json).
- `TC-RES-WEIGHT-UI-003` → `newerWeightlessMapKeepsEarlierWeightOnBothPages` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/bb6ed183-43fe-4348-85c4-05940083fe08-result.json).

### AC-03 — остання карта із вагою

- `TC-RES-WEIGHT-API-002` → `latestWeightedProductionMapWins` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/0b3187b7-44e3-486e-9bbd-f96c7f2b14b2-result.json).
- `TC-RES-WEIGHT-API-003` → `newerMapWithoutWeightDoesNotHideEarlierWeightedMap` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/56c2c9ca-db7b-48a7-b681-335c1b43dfc9-result.json).
- `TC-RES-WEIGHT-UI-003` → `newerWeightlessMapKeepsEarlierWeightOnBothPages` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/bb6ed183-43fe-4348-85c4-05940083fe08-result.json).

### AC-04 — пріоритет, fallback та відсутнє значення

- `TC-RES-WEIGHT-API-001` → `averageAndPriorityAreConsistentAcrossCatalogAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/55cc4e09-6d83-4e66-86f6-feed89f726f7-result.json).
- `TC-RES-WEIGHT-API-004` → `propertyFallbackWorksWithoutMapAndWithWeightlessMap` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/69b36a32-b0f7-4b39-a8bf-070c6f09447c-result.json).
- `TC-RES-WEIGHT-API-005` → `missingWeightStaysAbsent` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/1adf3f4d-eedd-4c38-a38d-d1bbd2236e66-result.json).
- `TC-RES-WEIGHT-UI-002` → `propertyFallbackAndMissingWeightRenderCorrectly` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/f355a1e1-b8cd-4a9c-9162-3c158722b9d3-result.json).

### AC-05 — середнє min/max і формат 1490 г

- `TC-RES-WEIGHT-API-001` → `averageAndPriorityAreConsistentAcrossCatalogAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/55cc4e09-6d83-4e66-86f6-feed89f726f7-result.json).
- `TC-RES-WEIGHT-UI-001` → `techMapWeightIsVisibleInResourcesAndInventory` → **PASS**; [Allure результат](product-weight-dev-20261123-r1/allure-results/c3ea8f6d-6682-4560-b7ae-fc42320b8cbc-result.json).

## Cleanup та ізоляція

- У всіх 8 сценаріях cleanup PASS. Перечитано **24 ресурси та 24 власні локації**: кожна має `active=false`; 48 окремих Allure attachments `Cleanup verified ...`.
- Перед архівацією обнулено власні запаси; усі 11 створених техкарт деактивовано успішними DELETE. AfterSuite не знайшов незавершених зареєстрованих локацій чи регіонів.
- У тестах GET перевірено незмінність каталогових атрибутів ресурсів, кількостей product=3/sibling=5/input=7 та порожньої контрольної локації. Створення карт очікувано змінює зв’язки output/input; їх виключено лише з порівняння незмінних каталогових атрибутів.
- Суміжна регресія: 2 cleanup PASS, GET підтвердив архівацію ще 4 власних ресурсів. Сторонніх даних не видаляли.
- Фіча лише відображає значення; конкурентного запису запасів чи спільного лічильника немає. Окремий race-сценарій не потрібний; inventory mutations використовувались лише для ізольованої підготовки й очищення.

## Джерело коду та оновлення скіла

- `test-feature` тепер отримує backend/frontend з Forgejo за точними URL, перевіряє фактичний remote, чистоту дерева та локальні коміти. За зміненого дерева читає отриманий ref через git show/git grep. Git remote URL у робочих checkout не змінено.
- Production TCM у скілі, правилі середовищ та default/dev/staging properties: `http://tcm.local`; stage TCM: `http://localhost:18100`. MCP конектори на старих адресах не використовувались для мутацій; синхронізацію виконано через AI API потрібних endpoint.

- `tk`: [https://forgejo.faita.army/CandyShop/candyshop-backend.git](https://forgejo.faita.army/CandyShop/candyshop-backend.git); fetch Forgejo успішний; прочитано `forgejo/develop` **`69334a39fd514a81b4cc443394b4dd8292bb3542`**. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, змінених/нових шляхів 102; checkout/ff не виконували через незбережені зміни. Порівняння local develop...Forgejo develop: `0	213` (local-only/remote-only).
- `tk-ui`: [https://forgejo.faita.army/CandyShop/candyshop-frontend.git](https://forgejo.faita.army/CandyShop/candyshop-frontend.git); fetch Forgejo успішний; прочитано `forgejo/develop` **`b2b927371cde9e5d7baaed06fc5ee5d45898362a`**. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, змінених/нових шляхів 78; checkout/ff не виконували через незбережені зміни. Порівняння local develop...Forgejo develop: `0	307` (local-only/remote-only).

GitLab origin/develop був отриманий на початку за старою процедурою, але після уточнення користувача джерелом контракту є Forgejo. [Фактичні ревізії](revisions.json). Локальна ревізія не доводить точний SHA розгортання; dev-поведінку підтверджено окремими HTTP/UI доказами.

## TCM — збережені вимоги, кейси та прогони

### Production

- [REQ-RES-WEIGHT, 5 AC](http://tcm.local/projects/1?feature=194).
- Кейси: [TC-RES-WEIGHT-API-001](http://tcm.local/test-cases/2379), [TC-RES-WEIGHT-API-002](http://tcm.local/test-cases/2380), [TC-RES-WEIGHT-API-003](http://tcm.local/test-cases/2381), [TC-RES-WEIGHT-API-004](http://tcm.local/test-cases/2382), [TC-RES-WEIGHT-API-005](http://tcm.local/test-cases/2383), [TC-RES-WEIGHT-UI-001](http://tcm.local/test-cases/2384), [TC-RES-WEIGHT-UI-002](http://tcm.local/test-cases/2385), [TC-RES-WEIGHT-UI-003](http://tcm.local/test-cases/2386).
- [Прогін 336: 8 PASS, ERP dev](http://tcm.local/test-runs/336). Match=8, unmatched/out-of-scope=0. Вимога, документація, тексти AC, поля/зв’язки та automation=true кейсів, усі результати й кінцеві executionStatus звірені повторними GET.
- [Readback вимоги/кейсів](tcm-production-records.json), [readback прогону](product-weight-dev-20261123-r1-tcm-production-run.json).

### Stage

- [REQ-RES-WEIGHT, 5 AC](http://localhost:18100/projects/1?feature=192).
- Кейси: [TC-RES-WEIGHT-API-001](http://localhost:18100/test-cases/2328), [TC-RES-WEIGHT-API-002](http://localhost:18100/test-cases/2329), [TC-RES-WEIGHT-API-003](http://localhost:18100/test-cases/2330), [TC-RES-WEIGHT-API-004](http://localhost:18100/test-cases/2331), [TC-RES-WEIGHT-API-005](http://localhost:18100/test-cases/2332), [TC-RES-WEIGHT-UI-001](http://localhost:18100/test-cases/2333), [TC-RES-WEIGHT-UI-002](http://localhost:18100/test-cases/2334), [TC-RES-WEIGHT-UI-003](http://localhost:18100/test-cases/2335).
- [Прогін 423: 8 PASS, ERP dev](http://localhost:18100/test-runs/423). Match=8, unmatched/out-of-scope=0. Вимога, документація, тексти AC, поля/зв’язки та automation=true кейсів, усі результати й кінцеві executionStatus звірені повторними GET.
- [Readback вимоги/кейсів](tcm-stage-records.json), [readback прогону](product-weight-dev-20261123-r1-tcm-stage-run.json).

- Production: суміжну регресію також синхронізовано до чинної REQ-RES-EXPORT-ID — [прогін 337, 4 PASS](http://tcm.local/test-runs/337); [readback](product-weight-resource-excel-dev-20261123-r1-tcm-production-run.json).
- Stage: суміжну регресію також синхронізовано до чинної REQ-RES-EXPORT-ID — [прогін 424, 4 PASS](http://localhost:18100/test-runs/424); [readback](product-weight-resource-excel-dev-20261123-r1-tcm-stage-run.json).

## Межі перевірки

Не перевіряли непогоджені правила округлення, одну заповнену межу, output amount≠1, архівовані карти, DISASSEMBLE та вибір ваги між локаціями. Нових прав у запиті немає; розширену RBAC-матрицю та повну ERP-регресію не запускали. Усі сценарії цього прогону виконано ADMIN на динамічно створених локаціях. У межах погоджених 5 AC невиконаних сценаріїв і блокувань немає.

## Код та відтворення

- [API-тести](../../../../src/test/java/com/erp/tests/functional/resource/ProductWeightApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/ProductWeightUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/ProductWeightFixture.java), [page object](../../../../src/main/java/com/erp/pages/ProductWeightPage.java).
- Підтримуваний runner: `mvn test -Denv=dev -Dsuite=product-weight`. Обидва runnable класи додано також у regression і domain/UI suites.
- Синхронізація TCM: `scripts/sync_tcm_product_weight.py`; збереження результатів: `scripts/collect_product_weight_results.py`. Remote run ID сталий для повторної публікації саме цього виконання.

# Ретест фільтра «Отримувачі» — dev

Очікування змінено за явним уточненням користувача 26.11.2026: назва **«Отримувачі»** прийнятна. Контракт вибору батальйону та включення нащадків збережено. Попередній [r4](../order-filters-r4/report.md) залишається історичним.

**Ретест завершено: 7 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. Окремий прогін `order-filters-dev-20261126-r6` підтвердив погоджену назву та суміжну регресію. Попередній дефект назви закрито в межах уточненого контракту. [TestNG XML](surefire-reports/testng-results.xml), [Allure і скріншоти](allure-summary.md), [журнал](execution-log.md).

ERP frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; JDBC/SSH, глобальний sweep і автоматичну публікацію listeners вимкнено. Ізольовані власні локації, ресурси, замовлення та scoped керівник; cleanup з повторними GET.

## Актуальність SUT

Fetch Forgejo обох SUT успішний. Backend: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, `forgejo/develop` і прочитана ревізія `0763440acbf03bcb6bc988c830c1de65ef1b353d`; локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, порівняння 0 локальних / 239 віддалених комітів. Frontend: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, отримано й прочитано `65da4dc14c5919ae3c37509d867201c6170a92cc`; локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`, порівняння 0 / 334. У frontend `OrderListPage.tsx` тепер `placeholder="Отримувачі"`.

Робочі дерева залишились на `codex/planerka`: backend HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, frontend HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Через сторонні локальні зміни checkout не перемикали й не оновлювали; читання через `git show forgejo/develop`. GitLab origin не використовувався як джерело свіжого коду. Продуктові файли не змінювались.

## AC → TC → метод → фактичний результат

- **AC-01 — PASS** → TC-ORD-FLT-UI-001 → `OrderFiltersTest#idColumnMatchesPersistedOrders`: ID до/після фільтрації. [Доказ](idColumnMatchesPersistedOrders-1.png).
- **AC-02 — PASS** → TC-ORD-UI-002 → `OrderFiltersTest#resourceTextSearchAndReset`: текстовий пошук, no-match, reset. [Доказ](resourceTextSearchAndReset-1.png).
- **AC-02 — PASS** → TC-ORD-032 → `OrderFiltersTest#apiResourceSearchReturnsExactOrders`: точні API ID і контрольний ресурс. [TestNG](surefire-reports/testng-results.xml).
- **AC-03 — PASS** → TC-ORD-FLT-UI-002 → `OrderFiltersTest#battalionAutomaticallyIncludesDescendants`: два дочірні вузли та онук, інший батальйон виключено; перевірено реальний UI-запит storageIds. [Доказ](battalionAutomaticallyIncludesDescendants-0.png).
- **AC-03 — PASS** → TC-ORD-FLT-UI-003 → `OrderFiltersTest#customerAndResourceFiltersIntersect`: спільна робота фільтрів і збереження отримувача після no-match. [Доказ](customerAndResourceFiltersIntersect-0.png).
- **AC-03 — PASS** → TC-ORD-FLT-UI-004 → `OrderFiltersTest#customerFilterHasRequestedName`: точна видима назва «Отримувачі». [Доказ](customerFilterHasRequestedName-0.png).
- **AC-04 — PASS** → TC-ORD-FLT-API-001 → `OrderFiltersTest#apiFiltersCannotExposeForeignBattalion`: межі прав на динамічних локаціях. [TestNG](surefire-reports/testng-results.xml).

Фільтрація виконує читання; ризику перегонів залишків/резервів немає. Повна ERP-регресія не потрібна для зміни підпису; суміжна регресія входить у сім сценаріїв вище.

## Перевірка тестового коду

Остаточний framework suite: **160 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [XML](framework-testng-results.xml). `git diff --check` для змінених тестових активів не виявив проблем.

Використано підтримуваний suite `order-filters`, а потім `framework` на актуальному build `target/order-filters-framework-20261125-r1`; окремі Allure-каталоги та скопійовані XML зберігають історію. Стабільні REQ/AC/TC ID та реєстрацію в domain/UI/regression suites збережено.

## Cleanup

`cleanupFilters` — **PASS**: шість власних замовлень скасовано, створеного scoped користувача вимкнено, два ресурси й шість локацій архівовано. Кожний результат перевірено повторним GET; configuration failures відсутні. Скасовані замовлення зберігаються як штатна історія. Cleanup першого ретесту також PASS.

## Історія ретесту

Проміжний `order-filters-dev-20261126-r5`: 6 PASS / 1 FAIL / 0 SKIP, cleanup PASS. Назва вже була видима, проте тест додатково вимагав повної рівності accessible name, якої погоджений контракт не містить. Це помилка тесту, а не новий дефект продукту. Локатор виправлено на точний видимий текст всередині відповідного combobox; очікування «Отримувачі» збережено. Після виправлення повторено весь набір: r6 7/7 PASS. [Проміжний XML](attempt-r5/surefire-reports/testng-results.xml), [production 392](http://tcm.local/test-runs/392), [stage 486](http://localhost:18100/test-runs/486).

## Production TCM: відновлення доступу

Спочатку `http://tcm.local` не резолвився (`getaddrinfo failed`); stage та ERP dev були доступні. За явним запитом користувача відновлено доступ: виконано документовану CLI-команду OpenZiti `refresh` для вже підключеного профілю `prod`, отримано Success=true / Code=0. Після цього tcm.local резолвився й відповідав. Перевірено правильне середовище: наявна вимога 205 / REQ-ORD-FILTERS та історичний прогін 389 із сімома результатами ERP dev. Первинну причину тимчасового DNS-збою окремо не доведено.

## TCM — синхронізацію завершено

В обох TCM оновлено наявні вимогу, AC та сім кейсів за явним уточненням користувача. Прогони збережено окремо; повторний GET підтвердив environment=dev, усі сім PASS, зв’язки та поточні executionStatus кейсів. Unmatched / out-of-scope немає. Автоматизація всіх семи кейсів увімкнена.

- Production: [вимога й AC 205](http://tcm.local/features/205), [кейси](http://tcm.local/test-cases/by-test-id/TC-ORD-FLT-UI-004), [фінальний прогін 393](http://tcm.local/test-runs/393), [readback контракту](prod-contract-readback.md), [readback результатів](prod-order-filters-dev-20261126-r6.md).
- Stage: [вимога й AC 202](http://localhost:18100/features/202), [кейси](http://localhost:18100/test-cases/by-test-id/TC-ORD-FLT-UI-004), [фінальний прогін 487](http://localhost:18100/test-runs/487), [readback контракту](stage-contract-readback.md), [readback результатів](stage-order-filters-dev-20261126-r6.md).

Невиконаних дій у погодженому scope та блокувань немає. Статус роботи агента — **завершено**. Стан продукту — **виправлення підтверджено на ERP dev**, усі чотири релевантні AC пройдено в описаному обсязі. Повна ERP-регресія та production ERP не запускались.

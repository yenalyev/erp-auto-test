# Залишки — сортування «Ресурс» і «Всього»

Дата: 2026-12-08, Europe/Kyiv. Середовище ERP: **dev**, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

## Уточнення користувача після прогону — попередня оцінка замінена

Користувач погодив: **«при дефолтному сортування - так, при кастомному - ні»**. Алерти мають пріоритет лише у дефолті; кастомне сортування застосовується до всього списку. Висновок **INV-SORT-01 відкликано як помилковий**: початкове підняття алерту є правильною поведінкою.

Наведені нижче статуси зберігаються як історичні результати попередньої версії тестів. Факт `total,asc` при першому кліку зберігається. Актуальні контракт, повторна перевірка та висновки: [ретест з алертами](../inventory-sorting-alerts-r2/report.md).

Попередній fixture містив «менше норми», але не нульовий ресурс з алертом; у ретесті додано обидва стани та сортування усередині груп. Старий розділ «Підсумок» нижче не є актуальною оцінкою продукту.

## Підсумок

Статус роботи агента: **завершено в погодженому scope, виявлено дефекти**. Стан продукту: **два порушення вимог**, фіча не готова за всіма AC.

- Фінальний прогін `inventory-sorting-dev-20261208-r3`: **2 PASS / 2 FAIL / 0 SKIP**, configuration failures — 0.
- Суміжний `inventory-leaf-dev-20261208-r1`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0.
- Фінальний `framework`: **191 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
- Cleanup фінальних і попередніх ERP-прогонів — PASS; повторні GET підтвердили архівацію власних локацій і ресурсів. Цільові й контрольні залишки перевірялися до cleanup.
- Вимоги, кейси й історія виконань синхронізовані в production і stage TCM; кінцеві записи звірено повторним GET.

## Покриття AC → TC → автотест → результат

Контракт: [REQ-WMS-007-sorting.md](../../../REQ-WMS-007-sorting.md).

- **AC-14**, сортування обох колонок → **TC-INV-SORT-UI-002** → `InventorySortingUiTest#resourceBothDirections` → **PASS**. Реальні кліки заголовка, точні порядки A/M/Z і Z/M/A. [ASC](TC-INV-SORT-UI-002-1.png), [запит](TC-INV-SORT-UI-002-request-3.md).
- **AC-14**, числове сортування й суміжна фільтрація → **TC-INV-SORT-UI-004** → `InventorySortingUiTest#totalBothDirectionsAndSearch` → **PASS**. Перевірено ASC 2.5/10/100, DESC 100/10/2.5, пошук M=100 і повернення повного DESC після очищення пошуку; контрольний склад незмінний. [Доказ](TC-INV-SORT-UI-004-1.png), [запит](TC-INV-SORT-UI-004-request-5.md).
- **AC-15**, початково «Ресурс» A–Z → **TC-INV-SORT-UI-001** → `InventorySortingUiTest#defaultResourceAscending` → **FAIL**, дефект INV-SORT-01. [Початковий екран](TC-INV-SORT-UI-001-0.png).
- **AC-16**, перший клік «Всього» DESC → **TC-INV-SORT-UI-003** → `InventorySortingUiTest#firstTotalClickDescending` → **FAIL**, дефект INV-SORT-02. [Екран](TC-INV-SORT-UI-003-0.png), [фактичний запит і відповідь](TC-INV-SORT-UI-003-request-2.md).

Усі три AC перевірено в описаному scope; один AC пройшов, два не пройшли. Наявність FAIL не приховано зміною очікувань.

## INV-SORT-01 — початковий порядок враховує попередження замість A–Z

Вплив: користувач не отримує обумовлений початковий порядок ресурсів. Рівень: Major.

Кроки:

1. Як ADMIN підготувати окрему локацію з ресурсами A=2.5, M=100, Z=10; для Z встановити поріг 20.
2. Відкрити «Залишки» цієї локації без кліків сортування.

Очікування: A → M → Z незалежно від індикатора низького залишку.

Фактично: **Z → A → M**; ресурс Z із бейджем «менше норми» піднятий угору. На фінальному прогоні target=15766, control=15767; ресурси A=17750, M=17751, Z=17752. Дані після перевірки очищені.

Докази: [скріншот](TC-INV-SORT-UI-001-0.png), [фактичний FAIL TestNG](inventory-sorting-dev-20261208-r3-testng.xml).

## INV-SORT-02 — перший клік «Всього» застосовує ASC

Вплив: перше сортування кількості показує найменші залишки замість найбільших. Рівень: Major.

Кроки:

1. Відкрити ту саму ізольовану локацію у свіжій сторінці.
2. Натиснути «Всього» рівно один раз.

Очікування: `sort=total,desc`, порядок **100 → 10 → 2.5**.

Фактично: `sort=total,asc`, порядок **2.5 → 10 → 100**. Перевірено і реальний мережевий запит, і видимі рядки таблиці.

Докази: [скріншот](TC-INV-SORT-UI-003-0.png), [запит і відповідь](TC-INV-SORT-UI-003-request-2.md), [FAIL TestNG](inventory-sorting-dev-20261208-r3-testng.xml).

## Автотести та виконання

- [InventorySortingUiTest.java](../../../../src/test/java/com/erp/tests/ui/InventorySortingUiTest.java) — чотири runnable UI-сценарії, стабільні TestCaseId, Allure-кроки й скріншоти.
- [InventorySortingFixture.java](../../../../src/main/java/com/erp/fixtures/InventorySortingFixture.java) — динамічні root/target/control/supplier, три ресурси, власне сповіщення; target=2.5/100/10, control Z=99; cleanup продовжується після окремої помилки й агрегує збій.
- [UnitManagementPage.java](../../../../src/main/java/com/erp/pages/UnitManagementPage.java) — одноразовий клік заголовка з очікуванням саме GET списку, читання назв за поточним заголовком колонки.
- [inventory-sorting.xml](../../../../src/test/resources/suites/inventory-sorting.xml); клас включено також в `ui.xml` та `regression.xml`.
- [Підтримуваний runner](../../../../scripts/run_inventory_sorting_dev.ps1), [TCM sync/publish](../../../../scripts/sync_tcm_inventory_sorting.py).

Використано Java 21, Chrome, ADMIN; JDBC/SSH, масовий orphan sweep і автоматичну зовнішню публікацію listener вимкнено. Результати опубліковано окремо після перевірки TestNG. Облікові дані в новий код і звіт не додавалися.

Повторний запуск: `scripts/run_inventory_sorting_dev.ps1 -RunId <новий-унікальний-id>`; суміжна регресія — `-Suite inventory-leaf-stock`; framework — `-Suite framework`.

## Історія спроб

- Sorting r1: 0 PASS / 4 FAIL — власна помилка локатора: назва ресурсу є `div`, а не посиланням. Виправлено; це не чотири дефекти продукту. Cleanup PASS.
- Sorting r2: 2 PASS / 2 FAIL. Виявлено надто широкий matcher мережевого запиту, який міг перехопити фоновий `/unreconciled`; звужено до точного endpoint списку. Cleanup PASS.
- Sorting r3: фінальна оцінка **2 PASS / 2 FAIL** з правильним endpoint і точним порядком рядків. Незмінні продуктові дефекти повторно не проганялися після встановлення фінальної причини.
- Початковий framework у sandbox не зміг відкрити loopback HTTP-сервери (`Unable to establish loopback connection`), завис і був зупинений. Результат не зараховано як PASS. Наступні framework-прогони поза sandbox успішні; останній перевірив остаточні скомпільовані класи.

Усі підсумки, cleanup/configuration statuses та повідомлення збоїв: [execution-evidence.md](execution-evidence.md). Нативні фінальні докази: [sorting TestNG](inventory-sorting-dev-20261208-r3-testng.xml), [leaf TestNG](inventory-leaf-dev-20261208-r1-testng.xml), [framework TestNG](inventory-sorting-framework-20261208-final-testng.xml). Вихідні Allure JSON/PNG збережені в `target/<run-id>/allure-results`.

## Cleanup та ізоляція

Тести створювали лише власні root/target/control/supplier і ресурси з унікальним маркером. Перед змінами даних fixture явно задає supplier ID; нові сценарії не використовують OWNER_1 або конфігураційні ID локацій.

Для кожного sorting-прогону `cleanupSorting` завершився PASS: власне сповіщення видалено й відсутність перевірено GET; усі засіяні залишки прибрано й перевірено як нуль; усі власні локації та ресурси деактивовані з повторним GET `active=false`. Для чотирьох leaf-сценаріїв `cleanupLeafStock` — PASS; перевірка архівації є в чинній fixture. Невідомі/сторонні дані не видалялися. Історичні складські документи не переписувалися.

## Обсяг та межі

Перевірено ADMIN і конкретну leaf-локацію; додатково пройшли сценарії додатного/нульового залишку, партій, порожньої дитини, суми parent+child та переходу parent→leaf після архівації дитини. Race condition не застосовується: сортування є читанням, запас не змінює.

Повна ERP-регресія, окрема рольова матриця, «Всі локації», UI-пагінація на великому наборі, порядок однакових назв/сум і повна локалізована абетка не перевірялися цим прогоном. Це не підстави заявляти повну перевірку всіх варіантів сторінки.

Історична `REQ-ALERT/AC-03` і `AlertStockHighlightUiTest#alertedRowsPinnedAboveNameSort` очікують підняття попереджень над алфавітом. Нова явна вимога користувача від 2026-12-08 задає A–Z і є джерелом очікування цієї фічі; старий alert-сценарій не виконувався й не використовувався для виправдання поточного дефекту. Legacy API без явного sort має окремий контракт; його default цим завданням не змінювався. Історичні записи збережено.

## Ревізії SUT

Forgejo fetch успішний для backend і frontend. Обидва checkout залишилися на `codex/planerka` зі сторонніми змінами, тому оновлення робочих дерев не виконувалося. Читано **отримані** refs через `git show` / `git grep`:

- Backend: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`; HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; отриманий і прочитаний develop `0684b95b6710939be94cd771be1fcbb7647b52c5`.
- Frontend: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`; HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; отриманий і прочитаний develop `ff3ad3d83f5bda8444093d1e165156086002e093`.

Код пояснює default sort=null/пріоритет weight і перший ASC, але висновок про дефекти спирається на фактичне виконання dev. Ревізія розгорнутого dev окремо не підтверджена. [Повні докази fetch/ref і фрагменти контракту](sut-revisions.md).

## TCM

Фіча: [production REQ-WMS-007](http://tcm.local/features/62), [stage REQ-WMS-007](http://localhost:18100/features/62). Додано AC-14–16 і TC-INV-SORT-UI-001–004; `automation=true`, посилання на методи та AC перевірено. Stage доповнено наявними AC-13/leaf-кейсами для публікації суміжної регресії.

- Кейси сортування: production [001](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-004); stage [001](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-004).
- Фінальне сортування r3: [production run 534](http://tcm.local/test-runs/534), [stage run 236](http://localhost:18100/test-runs/236).
- Суміжна leaf-регресія: [production run 533](http://tcm.local/test-runs/533), [stage run 235](http://localhost:18100/test-runs/235).
- Попередні r1/r2 збережено окремо: production 531/532, stage 233/234. Статуси цих запусків не переписані.

Докази GET: [production контракт](production-contract-verified.md), [stage контракт](stage-contract-verified.md), [production фінальний прогін](inventory-sorting-dev-20261208-r3-production-run-verified.md), [stage фінальний прогін](inventory-sorting-dev-20261208-r3-stage-run-verified.md), [остаточна перевірка AC/кейсів/статусів обох TCM](tcm-final-readback.md).

Конектори містили застарілі адреси `tcm.lab`/`:8100`; використовувалися погоджені AI API `tcm.local`/`:18100`. Production destination додатково явно підтверджений користувачем у чаті після автоматичного блокування. Публікацію leaf спочатку заблокував auto-review через назву скрипта; локальна перевірка payload довела suite=inventory-leaf-stock і лише TC-INV-LEAF-UI-001–004, після чого публікація дозволена й перевірена. Незавершених блокувань немає.


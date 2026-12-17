# Залишки — сортування, dev, 2026-12-15, r1

**Статус роботи агента: завершено. Стан продукту у перевіреному scope: PASS, дефектів не виявлено.** ERP endpoint: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Production ERP не тестується. Усі три погоджені AC перевірені; cleanup і синхронізація обох TCM завершені та підтверджені повторним читанням.

Повторний виклик використовує наявні `InventorySortingUiTest`, fixture, підтримуваний suite `inventory-sorting` і стабільні TC ID; дублікати тестів не створюються. Історичні прогони 2026-12-08 збережено.

## Контракт і фактичне покриття

| AC | TC → метод InventorySortingUiTest | План / результат |
|---|---|---|
| AC-14: сортування Ресурс і Всього | TC-INV-SORT-UI-002 → resourceBothDirections; TC-INV-SORT-UI-004 → totalBothDirectionsAndSearch | **PASS / PASS**: назви ASC/DESC; числові 0/0/2.5/4/10/100; пошук і очищення; target/control незмінні |
| AC-15: дефолт Ресурс A–Z | TC-INV-SORT-UI-001 → defaultResourceAscending | **PASS**: B/Y/N/Z/A/M і відповідні бейджі. Користувач 2026-12-15 підтвердив: нульові → нижче норми → звичайні; A–Z усередині груп |
| AC-16: перший клік Всього DESC | TC-INV-SORT-UI-003 → firstTotalClickDescending | **PASS**: рівно один UI клік, запит total,desc і видимі 100/10/4/2.5/0/0 |

Докази всіх трьох AC: [TestNG](inventory-sorting-dev-20261215-r1-testng.xml), [UI скріншоти, sort запити й cleanup readback](inventory-sorting-dev-20261215-r1-evidence.md). [Перший клік Всього](inventory-sorting-dev-20261215-r1/ade2e9fd-c060-4dd5-beec-c8d18929952e-attachment.png).

Основний прогін `inventory-sorting-dev-20261215-r1`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. Раніше виявлений дефект INV-SORT-02 (перший клік Всього ASC) на dev більше не відтворюється. Продуктовий стан у перевіреному scope — PASS.

`cleanupSorting` — **PASS**. Повторним GET підтверджено архівацію власних локацій 16729/16730/16731/16732; видалення алертів, обнулення створених залишків і архівація шести ресурсів перевірені fixture. Контрольні залишки до cleanup не змінювались.

## Суміжна регресія та перевірка тестових активів

- `inventory-leaf-stock-dev-20261215-r1`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. Відображення однієї кількості на листовій локації, деталі партії, нуль після пошуку, батьківська локація з порожньою дочірньою, сума target+child і повернення до листа після архівації. Усі чотири `cleanupLeafStock` — **PASS**. [TestNG](inventory-leaf-stock-dev-20261215-r1-testng.xml), [докази](inventory-leaf-stock-dev-20261215-r1-evidence.md).
- `inventory-sorting-framework-20261215-r1`: **192 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [Підсумок](framework-summary.md), [TestNG](framework-testng.xml).

Разом ERP UI: **8 PASS / 0 FAIL / 0 SKIP**. Повну ERP регресію не запускали: зміни продукту не вносяться, наявні тести фічі повторно використано, суміжна область перевірена окремим підтримуваним suite.

Тестові активи: [автотести](../../../../src/test/java/com/erp/tests/ui/InventorySortingUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InventorySortingFixture.java), [suite](../../../../src/test/resources/suites/inventory-sorting.xml), [runner](../../../../scripts/run_inventory_sorting_dev.ps1), [збір доказів](../../../../scripts/report_inventory_sorting.py). Java сценарії вже покривають погоджені вимоги; дублікати не додавались. Додано збереження Markdown доказів поточного й наступних прогонів.

`InventorySortingUiTest` уже зареєстрований у `ui.xml` та `regression.xml`.

Дані: ADMIN; ізольовані root/target/control/supplier і шість ресурсів; власні алерти; marker прогону. Перевірено нулі, дробове число, 10 проти 100, рівні нулі без непогодженого tie-breaker, незмінність контрольної локації. Cleanup видалив власні алерти/залишки, архівував локації та ресурси з повторним GET.

Ризик перегонів відсутній у предметі фічі: сортування виконує GET і не змінює залишки. Конкурентні складські мутації, повна рольова матриця, експорт, усі локації та міжсторінковий порядок не входять до цих трьох вимог.

## Актуальність коду SUT

Обидва fetch Forgejo успішні. Checkout не оновлювався: гілка `codex/planerka`, незбережені сторонні зміни в обох репозиторіях. Прочитано `forgejo/develop` через `git show` / `git grep`, продуктові файли не редагуються.

| Репозиторій / джерело | HEAD робочої гілки codex/planerka | Локальний develop | Отримана й прочитана ревізія forgejo/develop |
|---|---|---|---|
| Backend https://forgejo.faita.army/CandyShop/candyshop-backend.git | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a | c81ebdd93f574d3ef46a4e7b40e164648de0fa8d |
| Frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 3d7bbc089eb320b8918e7a43f79492023f13a836 | edca5f01d3c5f39cca6722cb7b4ddf1ddb938681 |

Локальні develop відстають відповідно на 464/571 комітів; локальних комітів поза Forgejo develop — 0/0. Frontend ref містить `descFirst = field !== 'name'`; це свідчить про реалізацію DESC першого кліку в коді, але стан розгортання підтверджується тільки фактичним UI прогоном.

## TCM

Фактичні MCP адреси застарілі (`localhost:8100`, `tcm.lab`), тому використано AI API погоджених endpoint: production http://tcm.local, stage http://localhost:18100, project 1. До змін прочитано REQ-WMS-007 і кейси; [production](production-preflight.md), [stage](stage-preflight.md). Користувач підтвердив чинний контракт AC-15; оновлення виконується без зміни погодженої поведінки.

Оновлено існуючі AC-14–16 і TC-INV-SORT-UI-001–004, збережено ID, automation і зв'язки. Узгоджені REQ-ALERT/AC-03 та TC-UI-ALERT-002 підтримані без зміни legacy API очікувань. Збережені поля вимог і кейсів перевірено GET: [production](production-contract-verified.md), [stage](stage-contract-verified.md); алерти: [production](production-alert-default-verified.md), [stage](stage-alert-default-verified.md).

| TCM | Вимоги й кейси | Сортування: 4 PASS | Суміжна регресія: 4 PASS |
|---|---|---|---|
| Production | [REQ-WMS-007](http://tcm.local/features/62); [001](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://tcm.local/test-cases/by-test-id/TC-INV-SORT-UI-004) | [Прогін 614](http://tcm.local/test-runs/614) | [Прогін 615](http://tcm.local/test-runs/615) |
| Stage | [REQ-WMS-007](http://localhost:18100/features/62); [001](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-001), [002](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-002), [003](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-003), [004](http://localhost:18100/test-cases/by-test-id/TC-INV-SORT-UI-004) | [Прогін 292](http://localhost:18100/test-runs/292) | [Прогін 293](http://localhost:18100/test-runs/293) |

Фактичні `environment=dev`, результати й актуальні executionStatus кейсів звірено GET: сортування [production](inventory-sorting-dev-20261215-r1-production-run-verified.md), [stage](inventory-sorting-dev-20261215-r1-stage-run-verified.md); суміжна регресія [production](inventory-leaf-stock-dev-20261215-r1-production-run-verified.md), [stage](inventory-leaf-stock-dev-20261215-r1-stage-run-verified.md). Історичні прогони не змінювалися. Невиконаних AC, блокувань cleanup або TCM немає; межі регресії наведено вище.

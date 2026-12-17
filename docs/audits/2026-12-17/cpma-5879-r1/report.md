# CPMA-5879 — фільтр точок вильоту, прогін r1

Дата: 2026-12-17, Europe/Kyiv. Роботу завершено. Продукт: функціональні перевірки CPMA-5879 на dev пройшли, дефектів у перевіреному scope не виявлено.
ERP: dev, frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server` (перевірено конфігурацію runner).

## Контракт та фактичне покриття

[Вимоги](../../../REQ-BAT-FILTER.md). Джерело — наданий опис CPMA-5879.

До запуску всі рядки були позначені як заплановані; нижче результати фінального `cpma-5879-dev-r3`.

| AC | TC → автотест/метод | Результат та доказ |
|---|---|---|
| AC-01 | TC-BAT-FILTER-UI-001 → BattalionLocationFilterUiTest.flyPointsCanBeSelectedAndComparedWithWarehouse | PASS: дві точки та склад у реальному списку. [Скріншот](cpma-5879-dev-r3/503fb46c-a4ac-4b31-a2cf-509df3dc923a-attachment.png) |
| AC-02 | TC-BAT-FILTER-API-001 → BattalionLocationFilterApiTest.singleAndCombinedLocationsHaveExactIsolatedStock; TC-BAT-FILTER-UI-001 | PASS: точні 7 та 13 окремо; UI пошук БЧ поєднаний із вибором точки. [API](cpma-5879-dev-r3/evidence.md), [UI 7](cpma-5879-dev-r3/89135e94-5af7-408b-97f6-d95478b1138d-attachment.png) |
| AC-03 | TC-BAT-FILTER-API-001; TC-BAT-FILTER-UI-001; TC-BAT-FILTER-UI-002 → BattalionLocationFilterUiTest.removingSelectionRestoresBattalionAndOutsiderIsAbsent | PASS: точні 7+13+11=31, значення кожної колонки; очищення повернуло попередній вигляд і суму батальйону. [Порівняння](cpma-5879-dev-r3/7943430a-1654-40a7-8e6c-27eb89dac957-attachment.png), [очищення](cpma-5879-dev-r3/fddc693e-745e-4dcc-8ecf-191248db2273-attachment.png) |
| AC-04 | TC-BAT-FILTER-API-002 → BattalionLocationFilterApiTest.outsiderPointIsDeniedAndStocksAreUnchanged; обидва UI | PASS: чужа точка дала 403, її немає в опціях; stock 7/13/11/97 незмінний після читання. [Відмова](cpma-5879-dev-r3/524bec91-b308-43e5-b672-8c946012e956-attachment.txt.md), [фактичні результати](cpma-5879-dev-r3/results.md) |

Fixtures створюють root, батальйон, дві точки вильоту, склад та контрольну чужу точку, унікальний ресурс і окремого користувача. ADMIN виконує arrange/cleanup, actor має SUBTREE grant лише на власний батальйон. Фіксовані ID локацій та OWNER_1 не використовуються. Cleanup: прибрати власні запаси, деактивувати actor, архівувати локації/ресурс, повторний GET.

Перегони не застосовуються: зміна стосується read-only фільтра без мутації запасів. Експорт, вкладені екіпажі та повна ERP-регресія поза scope наданої зміни.

## Актуальність продуктового коду

Обидва `git fetch forgejo` успішні після надання sandbox-доступу до Git metadata. Checkout не оновлювався: робочі дерева містять сторонні зміни, які збережено. Локальна `develop` не має комітів поза Forgejo develop, але відстає на 484 / 586 комітів. Контракт прочитано через `git show forgejo/develop`.

| Репозиторій / Forgejo URL | Робоча гілка і HEAD | Отриманий та фактично прочитаний SHA |
|---|---|---|
| backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka; 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | fdc3e7fe52d4e33c501d031e115560d4700c7bc0 |
| frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka; 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 2a98f1857cf2a63ef5ccb789ae09b5f440a0e4c8 |

Frontend `InventoryPage.tsx`: `getMyUnitsTree([FLY_POINT, CREW])`; `crewNodeOptions` додаються до `locationOptions`; `filteredLocationIds` йдуть у `GET /storages/inventory?locations=...`. `StorageMultiSelect` використовує реальний ComboboxMultiple. Backend StorageController дозволяє дерево `names/my-units?view=tree&kinds=...`; inventory API викликається через існуючий ApiEndpointDefinition. Код не є доказом deployment.

## Прогони, докази та TCM

| Запуск | PASS / FAIL / SKIP | Configuration failures | Висновок |
|---|---|---|---|
| [dev-r1](cpma-5879-dev-r1/results.md) | 0 / 0 / 4 | 2 | Sandbox DNS: ERR_NAME_NOT_RESOLVED під час ADMIN login. Дані не створено. |
| [dev-r2](cpma-5879-dev-r2/results.md) | 2 / 2 / 0 | 0 | API PASS. UI timeout після Escape, що скидав вибір combobox. Помилка тестової взаємодії; історію збережено. |
| [dev-r3, фінальний](cpma-5879-dev-r3/results.md) | **4 / 0 / 0** | **0** | Закриття popup кліком поза контролом, фактичні response та проміжні скріншоти. Ті самі бізнес-asserts пройшли без змін SUT. |
| [Суміжна регресія](cpma-5879-adjacent-r1/results.md) | **2 / 0 / 0** | **0** | InventoryLeafStockUiTest: zeroLeafDoesNotDuplicateQuantity; parentBreakdownThenArchivedChildReturnsToLeaf. |
| [Framework final](cpma-5879-framework-final/results.md) | **193 / 0 / 0** | **0** | RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite — PASS; повтор після останніх змін Java. |

Maintained suite: [battalion-stock-filter.xml](../../../../src/test/resources/suites/battalion-stock-filter.xml). Додано реєстрацію API/UI класів у regression, inventory та UI у відповідних розділах. Окремий suite не містить одноразового набору: це повторно виконуваний доменний runner фільтра батальйону.

Запуск: `scripts/run_battalion_filter_dev.ps1 -RunId <unique-id>`; runner використовує Java 21, env=dev, без JDBC/SSH, без глобального sweep і зовнішньої автопублікації. Framework — `-Suite framework`; для суміжної діагностики використано підтримуваний `-Dtest` з двома методами існуючого InventoryLeafStockUiTest. Публікація фактичних TestNG результатів виконана окремим скриптом, тому відсутність suite listeners у `-Dtest` врахована.

Тести: [API](../../../../src/test/java/com/erp/tests/functional/inventory/BattalionLocationFilterApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/BattalionLocationFilterUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/BattalionLocationFilterFixture.java), [page object](../../../../src/main/java/com/erp/pages/BattalionLocationFilterPage.java). [SHA-256 виконаних джерел](source-manifest.md). `git diff --check` для змінених suite файлів — PASS.

## Cleanup

Cleanup обох класів dev-r2 та dev-r3 — PASS. У фінальному прогоні прибрано запаси та архівовано всі 12 створених локацій (19074–19085); кожну перевірено повторним GET `active=false`. Обидва ресурси деактивовані з GET-перевіркою; обох actor деактивовано, активних grants не залишилось. У суміжній регресії обидва cleanupLeafStock — PASS, включно з повторним GET архівації. Жодних сторонніх даних не видалено. [Докази архівації](cpma-5879-dev-r3/evidence.md).

## TCM

Вимоги й 4 AC, 4 активні кейси з automation=true та точними API/UI automation IDs синхронізовані. Усі три прогони фічі та суміжний прогін опубліковано окремо; історію збережено. ERP environment у результатах — `dev` в обох TCM.

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| Вимога, AC, кейси | [REQ-BAT-FILTER / 241](http://tcm.local/features/241) | [REQ-BAT-FILTER / 172](http://localhost:18100/features/172) |
| API-001 | [TC-BAT-FILTER-API-001](http://tcm.local/test-cases/3062) | [TC-BAT-FILTER-API-001](http://localhost:18100/test-cases/1998) |
| API-002 | [TC-BAT-FILTER-API-002](http://tcm.local/test-cases/3063) | [TC-BAT-FILTER-API-002](http://localhost:18100/test-cases/1999) |
| UI-001 | [TC-BAT-FILTER-UI-001](http://tcm.local/test-cases/3064) | [TC-BAT-FILTER-UI-001](http://localhost:18100/test-cases/2000) |
| UI-002 | [TC-BAT-FILTER-UI-002](http://tcm.local/test-cases/3065) | [TC-BAT-FILTER-UI-002](http://localhost:18100/test-cases/2001) |
| dev-r1: DNS / SKIP | [758](http://tcm.local/test-runs/758) | [430](http://localhost:18100/test-runs/430) |
| dev-r2: 2 PASS / 2 FAIL | [759](http://tcm.local/test-runs/759) | [431](http://localhost:18100/test-runs/431) |
| **dev-r3: 4 PASS** | [761](http://tcm.local/test-runs/761) | [433](http://localhost:18100/test-runs/433) |
| Суміжна: 2 PASS | [760](http://tcm.local/test-runs/760) | [432](http://localhost:18100/test-runs/432) |

Остаточний незалежний readback перевірив текст документа/AC, статуси чотирьох кейсів і всі результати історичних та фінального прогонів: [production](production-final-readback.md), [stage](stage-final-readback.md). Несинхронізованих записів і поточних блокувань немає. Framework-тести не є бізнес-кейсами ERP та не публікувалися як результати CPMA-5879.

Початковий пошук обох TCM: [production](production-discovery.md), [stage](stage-discovery.md). Файли `*-blocked.md` містять історичну невдалу спробу GET списку features (405), обхід виконано через підтримуваний пошук test-cases; це не поточне блокування.

## Межі висновку

Усі 4 релевантні AC виконано й підтверджено API/UI доказами. Повну ERP-регресію, production ERP, експорт, вкладені екіпажі й адаптивність на планшетах не перевіряли: вони не входили в scope наданої зміни. Висновок стосується перевіреного dev та описаного контракту.

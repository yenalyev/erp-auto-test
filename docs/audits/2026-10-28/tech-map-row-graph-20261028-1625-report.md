# Повторна перевірка кнопки графа в рядку техкарти

Дата: 28.10.2026, Europe/Kyiv. ERP: dev — https://dev.cukerochka.sbs; backend — https://dev.cukerochka.sbs/server. Джерело очікувань: поточний запит користувача та REQ-MFG-GRAPH / AC-01. Очікування не змінено під реалізацію.

Статус роботи агента: **виконано**. Стан продукту в заявленому сценарії: **PASS, дефект відсутньої кнопки не відтворюється**. Новий прогін: **3 PASS / 0 FAIL / 0 SKIP**; framework: **142 PASS / 0 FAIL / 0 SKIP**. Configuration failures/skips в обох прогонах: 0. Повна перевірка всіх AC вимоги цим висновком не заявляється.

## План покриття до запуску

- AC-01 → TC-TM-GRAPH-UI-001 → `everyListedMapHasGraphAction`: заплановано. Власна локація → пошук за повною назвою → кнопка рядка → граф вибраної карти → закриття. Root, проміжна, незалежна та групова карти. Перелік дій і скріншоти до assert; повторний GET карт і версій навіть після FAIL.
- AC-02, суміжна регресія → TC-TM-GRAPH-UI-002 → `versionsGraphShowsRecursiveNodesAndEdges`: заплановано. Чотири вузли, три ребра, повторне відкриття, незмінність карт.
- AC-02, суміжна регресія → TC-TM-GRAPH-UI-003 → `terminalResourceAndDifferentRootStayIsolated`: заплановано. Сировина-листок, інша карта, відсутність змішування графів.
- Повна перевірка API/RBAC та складу альтернативних груп не входить у вузький повтор дефекту кнопки. Старі результати не видаються за нове виконання. Конкурентний сценарій не потрібний: операція лише читає дані.
- ADMIN готує динамічні parent/main/control локації, карти та ресурси з маркером. Cleanup лише власних ID; архівація локацій перевіряється GET. Suite orphan sweep вимкнений. Паролі й токени не включаються в докази.

## Ревізії SUT

- Backend `tk`: гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево dirty. Fetch успішний; origin/develop і прочитана ревізія `bb936cf155d61cd68143f5e51fb732df80fc1106`. Локальна develop: 0 локальних / 10 remote-комітів. Checkout/merge не виконані через dirty tree.
- Frontend `tk-ui`: гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево dirty. Fetch невдалий: HTTP 401 / expected flush after ref listing. Доступний origin/develop і прочитана ревізія `a48aebb80dc6ddc43eec4af05474542a254949e5`; свіжість remote не підтверджена. Локальна develop: 0 локальних / 11 remote-комітів. Checkout/merge не виконані.

Читання через `git show origin/develop`: `TechnologicalMapsTable` уже містить `TechMapGraphDialog techMap={techmap} iconOnly` для PRODUCTION; кнопка має title «Показати як граф» і `tech-map-graph-open-{id}`. Controller chain вимагає право `tech-map-list.read`. Ці факти не доводять стан розгортання dev. Продуктовий код не змінювався.

## Результати

- **AC-01 → TC-TM-GRAPH-UI-001 → `everyListedMapHasGraphAction` → PASS.** На вибраній динамічній локації виконано пошук за повною назвою root, middle, sibling, grouped. У кожному рядку видима кнопка з title «Показати як граф»; реальний клік відкрив модальний граф із точною назвою вибраної карти та вузлами. Закриття працює. Повторний GET усіх п’яти карт і їхніх версій підтвердив незмінність. [Рядок root](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-1.png), [дії рядка](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-2-actions.md), [відкритий граф](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-3.png).
- **AC-02, суміжна регресія → TC-TM-GRAPH-UI-002 → `versionsGraphShowsRecursiveNodesAndEdges` → PASS.** Точний набір A/B/C/raw, 3 точні ребра, закриття й повторне відкриття, карти та версії не змінені. [Скріншот](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-002-1.png).
- **AC-02, суміжна регресія → TC-TM-GRAPH-UI-003 → `terminalResourceAndDifferentRootStayIsolated` → PASS.** Для карти C — два вузли й одне ребро; для незалежної карти — власні два вузли й одне ребро. Перемикання не змішує графи, повторний GET підтвердив незмінність. [Скріншот незалежної карти](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-003-2.png).

Деталі, тривалість, усі скріншоти, дії рядків, configuration та cleanup: [результати нового прогону](tech-map-row-graph-20261028-1625-results.md), [TestNG XML UI](tech-map-row-graph-20261028-1625-evidence/testng-results.xml). Два ключові скріншоти (рядок і граф) також переглянуто візуально.

`framework`: 142 PASS, зокрема `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`. Клас уже зареєстрований у regression, ui та tech-map-graph suites; новий клас не створювався. [Framework XML](tech-map-row-graph-20261028-1625-framework-results.xml).

AC-01 підтверджено для активних PRODUCTION-карт у конкретній локації під ADMIN, desktop 1280×720. Архівні карти, DISASSEMBLE, усі локації, мобільний вигляд та окремі ролі не перевірялись цим повтором. API/RBAC, повний склад альтернативних груп AC-02 і паралельно доданий AC-03 про оформлення вузлів залишаються поза цим запитом; попередні/паралельні результати не включено до трьох PASS. Нових продуктових дефектів у виконаному scope не виявлено.

## Зміни автотесту й виконання

Розширено існуючий TC-TM-GRAPH-UI-001: повна назва в UI-пошуку для кожної карти, стабільний testid кнопки в конкретному рядку, скріншоти до assert і після відкриття, текстовий перелік дій рядка, Allure-кроки. `finally` перевіряє незмінність даних навіть при FAIL. Assert очікуваної кнопки збережено; історія версій його не замінює.

Початкова компіляція виявила власну помилку тесту — неоднозначний `button::click` у перевантаженому Allure.step. Виправлено на void lambda; початкова спроба не виконувала ERP-тести й не публікувала прогін. Після виправлення компіляція та всі заплановані перевірки успішні.

Java 21, Maven, Chrome. Для вузького повтору використано дозволений runner `-Dtest` без нового suite XML:

```powershell
mvn test -Denv=dev '-Dtest=TechMapGraphUiTest#everyListedMapHasGraphAction+versionsGraphShowsRecursiveNodesAndEdges+terminalResourceAndDifferentRootStayIsolated' -Duse.database=false -Dframework.browser.channel=chrome -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false -Dtest.output.directory=target/tm-row-graph-1625 -Dallure.results.directory=target/tm-row-graph-1625/allure-results
mvn surefire:test -Denv=dev -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dtest.output.directory=target/tm-row-graph-1625 -Dallure.results.directory=target/tm-row-graph-framework-1625/allure-results
```

UI XML і скріншоти скопійовані до audit до повторного використання reports-каталогу для framework. Публікація виконана після перевірки фактичних результатів; listener-публікацію вимкнено, щоб уникнути дубля. ERP production не тестувалось.

## Cleanup

Маркер даних: `tm-graph-0a589854`. `cleanupGraph` та `globalTeardown` — PASS; у вкладених cleanup-кроках Allure немає FAIL/broken. Архівовано 5 власних карт (2901–2905), 8 ресурсів (6372–6379), 3 локації (5717–5719). Повторний GET списків не повертає активних карт за унікальними назвами; GET кожної локації перевіряє active=false. Suite очистив власні runtime identities; сторонні артефакти не зачіпалися, orphan sweep вимкнено. [Деталі cleanup](tech-map-row-graph-20261028-1625-results.md).

## Синхронізація TCM

Оновлено існуючу вимогу та кейс без дублів. До й після зміни прочитані записи; чинні AC й паралельні зміни збережено. UI-001 лишився ACTIVE, automation=true, зв’язок з AC-01 та uiAutomationIds незмінний. Після імпорту три статуси звірено GET; environment=dev.

- Production TCM: [вимога REQ-MFG-GRAPH](http://tcm.lab/projects/1?feature=188), кейси [UI-001](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-001), [UI-002](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-002), [UI-003](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-003); [новий прогін 260](http://tcm.lab/test-runs/260). 3 matched, 0 unmatched/outOfScope, всі PASS. Повторний GET кейсів підтвердив executionStatus=PASS.
- Local TCM: [вимога REQ-MFG-GRAPH](http://localhost:18100/projects/1?feature=183), кейси [UI-001](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-001), [UI-002](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-002), [UI-003](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-003); [новий прогін 321](http://localhost:18100/test-runs/321). 3 matched, 0 unmatched/outOfScope, всі PASS, звірено GET. [Журнал local TCM](tech-map-row-graph-20261028-1625-local-tcm.md).

RemoteRunId обох імпортів: `tech-map-row-graph-dev-20261028-1625`; історичні прогони збережено. Local AI import повернув HTTP 405. Автоматична перевірка спочатку відхилила читання токена з сусіднього `tcm/.env`; після окремого явного дозволу користувача прочитано лише TCM_AUTOTEST_TOKEN та виконано підтримуваний local `/api/autotest/runs`. Секрет не виводився. Незавершених блокувань немає.

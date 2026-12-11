# Граф техкарт: рамка альтернативних груп — dev, 28.10.2026

Вимога користувача: елемент альтернативної групи має рамку indigo-600 (`#4f39f6`). Доповнення до [REQ-MFG-GRAPH](../../../REQ-MFG-GRAPH.md), AC-03. Прогін `tech-map-indigo-dev-20261028-01`.

## Середовище та джерела

ERP dev: UI `https://dev.cukerochka.sbs`; API `https://dev.cukerochka.sbs/server`. Перед запуском звірено `dev.properties`, конфігурацію runner та endpoint у BaseTest. Production ERP не тестується.

- tk: checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; після успішного fetch `origin/develop` = `bb936cf155d61cd68143f5e51fb732df80fc1106`. Локальна develop відстає на 10 комітів, власних комітів поза remote немає. Робоче дерево має зміни, тому checkout/merge не виконано.
- tk-ui: checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; після успішного fetch `origin/develop` = `a48aebb80dc6ddc43eec4af05474542a254949e5`. Локальна develop відстає на 11 комітів, власних комітів поза remote немає. Робоче дерево має зміни, тому checkout/merge не виконано.
- Актуальні файли графа прочитані через `git show origin/develop:...`: `TechMapGraphCanvas.tsx`, `techMapGraph.ts`. У цій ревізії альтернативні input отримують `isAlternative=true` і `border-indigo-600`; це доказ коду, а не розгортання на dev.

Продуктовий код не змінювався. Наявні зміни інших робіт збережені.

## Покриття до запуску

- AC-03 → TC-TM-GRAPH-UI-005 → `TechMapGraphUiTest.alternativeGroupElementsHaveIndigoBorder` → заплановано. Default та non-default елементи, фактичний колір усіх чотирьох сторін, видима ненульова solid рамка, звичайні input/output, інша карта, повторне відкриття, GET незмінності.
- Суміжна регресія AC-01 → UI-001 → кнопка графа у рядку; AC-02 → API-001…004, UI-002…004 → рекурсивне дерево, незалежна карта, листок, альтернативна гілка, RBAC та ізоляція локацій. Заплановано підтримуваним suite `tech-map-graph`.
- Framework suite та `RegressionSuiteCompletenessTest` → заплановано після зміни тестів.

Нормалізація кольору: `getComputedStyle` → canvas sRGB RGBA. Так Tailwind OKLCH та hex порівнюються за однаковим відображеним кольором без перевірки назви CSS-класу. Очікуване RGBA: `[79, 57, 246, 255]`.

Перегони не потрібні: зміна є візуальним оформленням read-only графа; залишки, нумерація, резервування та спільне редагування не зачіпаються.

## Дані, запуск та cleanup

Наявний `TechMapGraphFixture` створює власні parent/main/control локації ADMIN, 8 ресурсів і 5 карт з унікальним маркером. API prepare не замінює UI-перевірки: граф відкривається реальними кліками історії версій. `@AfterClass(alwaysRun=true)` архівує карти й ресурси, архівує локації і повторним GET перевіряє `active=false`. Suite sweep вимкнений; сторонні дані не очищаються.

Java 21; `mvn test -Denv=dev -Dsuite=tech-map-graph -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`. TCM-публікація виконується окремо за реальними результатами.

Перша спроба завершилась на testCompile через неоднозначне посилання `button::click` в паралельно редагованому UI-001. На момент повтору в поточному файлі вже була явна lambda `() -> { button.click(); }`. ERP-тести в цій спробі не виконувались; TCM-прогін для неї не створюється. Лог збережено у `target/tm-indigo-dev-20261028-01/compile-attempt-1.log`.

## TCM до запуску

Production endpoint перевірено в конфігурації MCP: `http://tcm.lab`, project 1. [Вимога](http://tcm.lab/projects/1?feature=188): AC-03 DB id 939; [кейс](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-005) DB id 2277, automation=true. Документація, AC та кейс перевірені повторними GET.

Local endpoint: `http://localhost:18100`, project 1; MCP `tcm-ai` налаштований на 8100 і для локальної синхронізації не використовувався. [Вимога](http://localhost:18100/projects/1?feature=183): AC-03 DB id 899; [кейс](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-005) DB id 2186. Поля, automation=true та зв’язок перевірені повторним GET; [readback](tech-map-indigo-local-tcm.json).

## Фактичні результати

Основний прогін: **7 PASS / 2 FAIL / 0 SKIP**. Configuration failures/skips: **0**. Обидва `cleanupGraph` — **PASS**. [TestNG XML](tech-map-indigo-dev-20261028-01/testng-results.xml), [результати та скріншоти](tech-map-indigo-dev-20261028-01-results.md), [фактичний payload](tech-map-indigo-dev-20261028-01-run.json).

- **AC-03 → TC-TM-GRAPH-UI-005 → `alternativeGroupElementsHaveIndigoBorder` → PASS.** Усі чотири сторони рамок default B та non-default: `oklch(0.511 0.262 276.966)` → sRGB `[79,57,246,255]`, тобто `#4f39f6`; товщина 1px, стиль solid. Звичайні input/output та незалежна карта: `[209,213,220,255]`. Повторне відкриття зберігає кольори, GET п’яти карт та їх версій підтверджує незмінність. [Кольори всіх сторін](tech-map-indigo-dev-20261028-01/borders.md), [перший граф](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-1.png), [незалежна карта](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-2.png), [повторне відкриття](tech-map-indigo-dev-20261028-01/TC-TM-GRAPH-UI-005-3.png).
- AC-01 → TC-TM-GRAPH-UI-001 → `everyListedMapHasGraphAction` → PASS: пошук чотирьох власних карт, граф кожної через кнопку рядка та відповідний заголовок.
- AC-02 → API-001 → `recursiveChainExcludesUnrelatedMaps` → PASS: звичайна рекурсія й незалежна карта; API-003 → `actorWithoutReadPermissionIsForbidden` → PASS; API-004 → `scopedReaderCannotReadForeignRecipe` → PASS: права та ізоляція динамічних локацій.
- AC-02 → UI-002 → `versionsGraphShowsRecursiveNodesAndEdges` → PASS: точні вузли/ребра та повторне відкриття; UI-003 → `terminalResourceAndDifferentRootStayIsolated` → PASS: листок та інший корінь.
- AC-02 → API-002 → `defaultAlternativeExpandsItsRecipe` → FAIL: chain містить лише grouped=2910 замість також B=2907 та C=2906. UI-004 → `defaultAlternativeGraphExpandsNestedRecipe` → FAIL: видно 4 вузли без вкладених C і raw.

Для UI-004 перший запуск містив застарілий assert загального числа 5 (до відображення non-default вузла). Його виправлено на 6 вузлів / 5 ребер із явним non-default вузлом та ребром; очікування рекурсивного розгортання не послаблене. Підтвердження дефекту спирається також на незалежний FAIL API-002 та видимий склад графа. Цільовий повтор UI-004 виконується окремим прогоном `tech-map-indigo-dev-20261028-02`; початковий результат збережений.

## Суміжний дефект

Назва: граф не розгортає техкарту default елемента альтернативної групи.

1. Створити карти C→raw і B→C.
2. У кореневу карту додати fixed raw та групу B(default) / інша альтернатива(non-default).
3. Відкрити граф цієї карти або викликати GET `/{id}/chain` через зареєстрований TECH_MAP_CHAIN.

Expected: B розгортається в C→raw; 6 вузлів з окремими копіями raw та 5 ребер, chain містить рецепти B і C.

Actual: chain повертає лише кореневу карту; UI показує корінь, fixed raw, B та non-default альтернативу (4 вузли). B виглядає як листок, хоча має рецепт. Вплив: неповний склад виробу на графі. Докази — FAIL API-002, UI-004 та збережені скріншоти. Вимога до кольору рамки при цьому виконується.

Ймовірна причина за `origin/develop` backend `bb936cf...`: anchor рекурсивного SQL у `TechnologicalMapRepository.getTechMapIdentifiersChainById` читає тільки `input_resource_usage` кореня. Альтернативні групи додані в recursive частині, проте група самого кореня не стає початковою гілкою обходу. Локальний код не доводить SHA розгортання dev. SUT не змінено; зовнішній issue не створювався.

## Cleanup і TCM після основного прогону

Обидва fixture cleanup hooks PASS: карти відсутні у повторному запиті активних, для локацій GET підтвердив `active=false`; ресурси архівовані успішними API-відповідями. У цьому виконанні створено й прибрано 10 карт, 16 ресурсів та 6 локацій двох fixtures; тестові користувачі та grants API-сценаріїв також прибрані. Фіксовані бізнес-локації не використовувались; сторонні дані не змінювались.

- Production TCM: [REQ/AC](http://tcm.lab/projects/1?feature=188), [TC-UI-005](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-005), [прогін 261](http://tcm.lab/test-runs/261). 9 matched, 0 unmatched/outOfScope; повторний GET підтвердив environment=dev і всі 9 фактичних статусів.
- Local TCM: [REQ/AC](http://localhost:18100/projects/1?feature=183), [TC-UI-005](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-005), [прогін 322](http://localhost:18100/test-runs/322). Усі 9 статусів звірені повторним GET; [readback](tech-map-indigo-dev-20261028-01-local-readback.json). Для старого local TCM використано підтримуваний autotest writer після HTTP 405 AI import.
- Уточнено існуючий UI-004 в обох TCM: 6 вузлів / 5 ребер із non-default альтернативою; automation=true, зв’язок AC-02 збережений, поля перевірені GET. Історичні результати не переписані.

Тести зареєстровані в `tech-map-graph`, `technological-maps`, `ui` та `regression`. Повна ERP-регресія не запускалась: scope — оформлення графа й його суміжні сценарії, зміни stock/бізнес-операцій відсутні.

## Окремий повтор після уточнення UI-004

`tech-map-indigo-dev-20261028-02`: **0 PASS / 1 FAIL / 0 SKIP**, configuration failures/skips **0**, cleanup **PASS**. Очікується 6 вузлів, отримано 4. [Результат і скріншоти](tech-map-indigo-dev-20261028-02-results.md), [TestNG XML](tech-map-indigo-dev-20261028-02/testng-results.xml). Повтор прибрав власні 5 карт, 8 ресурсів і 3 локації; GET локацій підтвердив архівацію. Дефект підтверджено після виправлення помилки підрахунку автотесту, повторення припинено.

TCM повтору: [production run 263](http://tcm.lab/test-runs/263), [local run 324](http://localhost:18100/test-runs/324). У кожному 1 matched, 0 unmatched/outOfScope; статус FAIL та environment=dev перевірені повторними GET. [Local readback](tech-map-indigo-dev-20261028-02-local-readback.json).

## Фінальна перевірка тестового коду

Фактичний фінальний результат framework: **142 PASS / 0 FAIL / 0 SKIP**, configuration failures/skips **0**, `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [Збережений TestNG XML](tech-map-indigo-framework-results.xml). Maven exit 0, BUILD SUCCESS. `git diff --check` для зміненого tracked REQ та синтаксична перевірка скрипта синхронізації — без помилок.

Статус роботи агента: **виконано, виявлено суміжний продуктовий дефект**. Стан продукту: новий AC-03 — PASS, AC-01 — PASS на цьому наборі чотирьох активних карт, AC-02 — частково PASS / FAIL через альтернативну рекурсію. Повна перевірка всіх можливих типів/версій/циклів техкарт не заявляється; непогоджені правила лишаються за межами scope. Фінальний агрегат останніх результатів дев’яти унікальних кейсів: **7 PASS / 2 FAIL / 0 SKIP**; це агрегат, а не окремий вигаданий прогін. Незавершених перевірок погодженого scope, cleanup чи синхронізації немає.

Перший framework-процес у sandbox не завершив перевірки й був зупинений; він не вважається PASS. Далі загальний testCompile обох runner зупинився через паралельно змінений `BatchInspectorAccessTest` — `BatchInspectorPage.openFromNavigation()` на момент компіляції ще не існував. Метод додано паралельною роботою; сторонній код цим завданням не редагувався. Без повторного втручання в чужі джерела актуальні `TechMapGraphPage`, `TechMapGraphUiTest` та `BatchInspectorPage` успішно скомпільовані Java 21, потім окремо скомпільовано весь набір класів підтримуваного framework suite. Виконання — `mvn surefire:test` з тим самим maintained suite/runner та конфігурацією. Результати незавершених компіляцій не публікувались як ERP-прогони.

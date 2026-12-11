# Техкарти — граф/дерево: перевірка dev 28.10.2026

Статус роботи агента: виконано погоджений scope, виявлено два продуктові дефекти. Стан продукту: AC-01 FAIL, AC-02 частково PASS / FAIL. ERP endpoint: https://dev.cukerochka.sbs/server; UI https://dev.cukerochka.sbs. ERP production не тестувалось.

## Джерела та ревізії

Обидва fetch origin успішні. Робочі дерева dirty на codex/planerka; checkout і merge не виконувались. Локальна develop не має власних комітів поза origin/develop, але відстає на 4 коміти tk та 5 tk-ui. Основні джерела прочитані через git show origin/develop; інші робочі зміни не читалися як контракт фічі.

- tk HEAD: 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; прочитаний origin/develop: f3373f71b0e795650452a341cc601c98ff33bb7b.
- tk-ui HEAD: 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; прочитаний origin/develop: 53642b685a849816b00c1b8539847cea1fc3da09.

Фактичне розгортання dev перевіряється тестами; SHA remote не є доказом SHA deployment.

## Фактичне покриття AC → TC → метод → результат і доказ

- AC-01 → TC-TM-GRAPH-UI-001 → `TechMapGraphUiTest.everyListedMapHasGraphAction` → **FAIL у повторі 02**: у видимому рядку root відсутня кнопка графа. Клік відкриття й решта рядків заблоковані цією відсутністю. [Доказ та XML повтору](tech-map-graph-dev-20261028-02-results.md).
- AC-02 → TC-TM-GRAPH-API-001 → `TechMapGraphApiTest.recursiveChainExcludesUnrelatedMaps` → **PASS**: точні ID й повні DTO A,B,C; незалежна карта відсутня; повторний GET карт і версій без змін. [Результат](tech-map-graph-dev-20261028-01-results.md).
- AC-02 → TC-TM-GRAPH-API-002 → `TechMapGraphApiTest.defaultAlternativeExpandsItsRecipe` → **FAIL**: chain містить тільки grouped=2869, немає default-вкладених B=2866 та C=2865. [Помилка assert](tech-map-graph-dev-20261028-01-results.md).
- AC-02, регресія прав → TC-TM-GRAPH-API-003/004 → `actorWithoutReadPermissionIsForbidden` / `scopedReaderCannotReadForeignRecipe` → **PASS / PASS**: без read — 403 без складу карти; LOCATION-read на динамічній main-локації повертає лише root і B, без карти C контрольної локації. Повторний GET даних без змін.
- AC-02 → TC-TM-GRAPH-UI-002 → `TechMapGraphUiTest.versionsGraphShowsRecursiveNodesAndEdges` → **PASS**: 4 точні вузли, 3 точні ребра, повторне відкриття та незмінність даних. [Скріншот](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-002-1.png).
- AC-02 → TC-TM-GRAPH-UI-003 → `TechMapGraphUiTest.terminalResourceAndDifferentRootStayIsolated` → **PASS**: два вузли й одне ребро для C та незалежної карти, графи не змішуються; карти й версії без змін. [Скріншот іншого кореня](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-003-2.png).
- AC-02 → TC-TM-GRAPH-UI-004 → `TechMapGraphUiTest.defaultAlternativeGraphExpandsNestedRecipe` → **FAIL**: 3 вузли замість 5; B помилково лишається листком. [Скріншот](tech-map-graph-dev-20261028-01/TC-TM-GRAPH-UI-004-1.png).

Вкладені карти, сировина-листок, незалежна карта, повторне відкриття та незмінність версій — суміжна регресія. Повна ERP-регресія не потрібна для додавання цих тестів. Не закріплені новими assert: вибір кількох альтернативних рецептів, архівні версії, розбирання, цикли; правила таких випадків не надано. Конкурентний сценарій не потрібний: фіча лише читає дані.

## TCM

Production: http://tcm.lab, project 1, REQ-MFG-GRAPH DB id 188. Local: http://localhost:18100; MCP local налаштований на 8100, тому використовується прямий AI API 18100. Перед змінами та після них перевіряються збережені записи. Виконання ERP production не проводиться.

## Виконання та історія

- Suite `tech-map-graph`, execution 01: **5 PASS / 3 FAIL / 0 SKIP**, configuration failures/skips **0**. Один із трьох FAIL — помилка автотесту UI-001: Playwright не підтримує Java regex flag UNICODE_CASE. Її виправлено, результат не видається за продуктовий дефект. [Усі результати та скріншоти](tech-map-graph-dev-20261028-01-results.md), [машинний payload фактичного прогону](tech-map-graph-dev-20261028-01-run.json).
- Окремий повтор UI-001 після виправлення regex, execution 02: **0 PASS / 1 FAIL / 0 SKIP**, configuration failures/skips **0**. Тепер падає assert видимості відсутньої кнопки. [Результат](tech-map-graph-dev-20261028-02-results.md), [payload](tech-map-graph-dev-20261028-02-run.json).
- Останній підтверджений результат для восьми різних кейсів: **5 PASS / 3 FAIL / 0 SKIP**. Два FAIL стосуються одного дефекту альтернативної групи на API та UI, ще один — входу зі списку. Це агрегат двох виконань, а не вигаданий третій прогін.
- `framework` після останньої зміни: **142 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG XML](tech-map-graph-framework-final-results.xml). Попередній framework також мав 142 PASS; його [XML збережено](tech-map-graph-framework-results.xml).

Повтор незмінних продуктових дефектів не виконувався. SUT не змінювався. Тести не вимкнені, очікування не послаблені. Пряме відкриття історії версій для AC-02 не замінює заблокований flow AC-01 зі списку.

## Спостереження щодо дефектів

1. На сторінці `/technological-maps` у рядку немає кнопки графа. На dev кнопка доступна лише в історії версій. Вплив: користувач не може виконати заявлений пункт 1. Повтор 02 доводить відсутність кнопки; джерело `tk-ui` origin/develop також розміщує `TechMapGraphDialog` лише в `TechnologicalMapVersionsViewPage`, без нього в `TechnologicalMapsTable`.
2. Рекурсія chain ігнорує default ресурси альтернативних груп. Для grouped з фіксованою raw і default B, де B→C→raw, API повертає лише grouped. UI показує grouped, raw і B, без C та вкладеної raw. Очікується також розгортання техкарти B. Вплив: дерево неповне, складова з наявним рецептом виглядає сировиною. Причина у прочитаному remote-коді: recursive SQL `TechnologicalMapRepository.getTechMapIdentifiersChainById` спирається на `input_resource_usage`; ефективні входи альтернативних груп не обходяться. Це висновок за кодом, узгоджений із фактичними API/UI результатами.

Повний текст баг-тікетів надано в чаті; зовнішні issues не створювались.

## Cleanup та синхронізація

Усі три `cleanupGraph` — PASS; у вкладених Allure-кроках немає непрохідних cleanup-операцій. Повторний GET локацій підтвердив active=false, повторні GET списків — відсутність активних карт за унікальними назвами. Прибрано лише власні 9 локацій, 15 карт, 24 ресурси та два користувачі з grants. [Деталі cleanup](tech-map-graph-cleanup.md).

Production TCM: [вимога REQ-MFG-GRAPH](http://tcm.lab/projects/1?feature=188), [прогін 245](http://tcm.lab/test-runs/245), [повтор 247](http://tcm.lab/test-runs/247). [Кейси, перевірка полів і статусів](tech-map-graph-production-tcm.md).

Local TCM: [вимога REQ-MFG-GRAPH](http://localhost:18100/projects/1?feature=183); [прогін 307](http://localhost:18100/test-runs/307), [повтор 308](http://localhost:18100/test-runs/308). [Журнал синхронізації та посилання на кейси](tech-map-graph-local-tcm.md). AI endpoint імпорту в старій local-версії повертає 405; використано її підтримуваний `/api/autotest/runs`. Перший виклик writer повернув 500 `TestPlan not found: 75`: порожній AUTO-план ще не матеріалізував linked cases. Після завантаження feature suite імпорт того самого remoteRunId успішний; історичні прогони не замінювались. Усі 8 статусів першого виконання й 1 статус повтору звірені GET; синхронізацію завершено.

## Відтворення запусків

Java 21 (`corretto-21.0.9`), Maven, системний Chrome. Для suite використано `-Denv=dev -Dsuite=tech-map-graph -Duse.database=false -Dframework.browser.channel=chrome -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false -Dtest.output.directory=target/tm-graph-dev -Dallure.results.directory=target/tm-graph-dev/allure-results`. Публікація виконана після перевірки TestNG XML через TCM API, без дублюючого listener-імпорту.

Повтор: `-Dtest=TechMapGraphUiTest#everyListedMapHasGraphAction`, окремий Allure каталог `target/tm-graph-retest/allure-results`. Framework: підтримуваний `framework` suite через Maven `surefire:test` на щойно скомпільованих класах. XML і скріншоти кожного виконання скопійовані до audit до перевикористання build-каталогу.

# Ретест альтернативної рекурсії та оформлення графа — 29.10.2026

ERP dev: UI https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server.
Перед запуском звірено фактичні `dev.properties` та endpoint у логах запитів. Production ERP не тестувався.

## Висновок

**Основний дефект не закрито:** default B відображається й має `*`, проте його активний рецепт B←C←R не розгортається.
API-002 повернув лише кореневу карту 2933 замість набору 2933, 2930, 2929.
UI-004 через список → пошук → історія версій → граф показав 4 вузли/3 ребра: P, прямий R, B(default), X.
C та вкладений R відсутні. Це продуктовий дефект рекурсії, незалежний від оформлення.

Фінальний агрегат останніх результатів дев’яти унікальних кейсів: **7 PASS / 2 FAIL / 0 SKIP**.
Це агрегат кількох виконань, а не вигаданий окремий прогін. Framework: **145 PASS / 0 FAIL / 0 SKIP**.

## Контракт та зміни очікувань

Погоджена рекурсія: P має fixed R і групу B(default)/X; B виготовляється з C, C — з R.
Попередній UI-004 вже очікував обидві альтернативи й 6 вузлів/5 ребер. Користувач доручив обрати спосіб відображення;
рекомендовано зберегти обидві альтернативи. Гілка без окремого X має 5 вузлів/4 ребра.
Висновок про дефект спирається на відсутність C/R у DOM і рецептів B/C в API, а не лише числовий assert.

Автоматична перевірка відхилила зміну production AC-02 до формулювання «6 вузлів» як непогоджену.
Обхід не виконувався: AC-02 та числовий expectedResult існуючого UI-004 збережені без змін.
Оновлено тільки навігацію/докази UI-004, точний API-сценарій і документацію ретесту.

Користувач надав [приклад Анлакі-2(C4)](graph-expected-reference.png) та явно відповів «Очікуваний вигляд після фіксу».
Це новіша домовленість щодо AC-03: різні кольори груп і відповідність рамок легенді замість єдиного indigo-600.
AC-03 та існуючий UI-005 оновлено в обох TCM. У тесті окрема карта з двома групами; це не змінює набір UI-004.

## Код SUT і свіжість

- tk: checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  після успішного fetch `origin/develop=f77f09c9888d0d1e12d22f52bf8f90b22bc9d3d4`;
  локальна develop: 0 власних / 14 відсутніх комітів. Дерево має сторонні зміни; checkout/merge заборонені процедурою й не виконувались.
- tk-ui: checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  після fetch `origin/develop=89b17bb131ee24e541f16bdce28b14fba76e9e3c`;
  локальна develop: 0 власних / 13 відсутніх комітів. Дерево має сторонні зміни; checkout/merge не виконувались.

Актуальний код графа читався через `git show origin/develop:...` без зміни SUT.
Прочитані backend `TechnologicalMapRepository.java` та frontend `version-view/techMapGraph.ts`, `TechMapGraphCanvas.tsx`,
`components/TechnologicalMapsTable.tsx`. SHA розгортання dev не встановлений.
Імовірна причина: anchor recursive SQL читає лише fixed input кореня; групи враховані лише в recursive частині.
Тому B із групи кореня не починає рекурсивний обхід. Локальна ревізія не доводить розгортання.

## План і фактичне покриття

До запуску заплановано повний підтримуваний `tech-map-graph`, суміжні звичайні дерева/права/ізоляцію та framework.
Після уточнення прикладом додано окремий цільовий UI-005, не повторюючи незмінний дефект рекурсії.

- AC-01 → TC-TM-GRAPH-UI-001 → `TechMapGraphUiTest.everyListedMapHasGraphAction` → PASS: граф кнопкою рядка для чотирьох власних карт.
- AC-02 → API-001 → `recursiveChainExcludesUnrelatedMaps` → PASS: звичайна рекурсія, точні карти, незалежна карта виключена.
- AC-02 → API-002 → `defaultAlternativeExpandsItsRecipe` → FAIL: відсутні B/C; `finally` підтвердив незмінність рецептів/версій.
- AC-02 → API-003 → `actorWithoutReadPermissionIsForbidden` → PASS: 403 без витоку назви.
- AC-02 → API-004 → `scopedReaderCannotReadForeignRecipe` → PASS: ізоляція динамічних main/control локацій.
- AC-02 → UI-002 → `versionsGraphShowsRecursiveNodesAndEdges` → PASS: точні вузли/ребра звичайного дерева та повторне відкриття.
- AC-02 → UI-003 → `terminalResourceAndDifferentRootStayIsolated` → PASS: сировинний листок і незалежний корінь.
- AC-02 → UI-004 → `defaultAlternativeGraphExpandsNestedRecipe` → FAIL: реальний початковий user flow пройдено, DOM містить тільки 4 вузли/3 ребра.
- AC-03 → UI-005 → `alternativeGroupColorsMatchLegend` → PASS: дві групи мають різні непрозорі кольори, усі сторони рамок збігаються з легендою,
  default `*` присутня лише на default елементах; звичайна карта та повторне відкриття PASS, GET незмінності PASS.

Докази кожного тесту: [основний прогін](tech-map-alternative-20261029-01-results.md),
[структура дефектного графа/API](tech-map-alternative-20261029-01/structure.md),
[оновлений UI-005](tech-map-alternative-20261029-03-results.md),
[кольори та легенда](tech-map-alternative-20261029-03/structure.md).

Неперевірені/виключені зі scope: велика реальна карта зі скріншота, кілька активних рецептів одного ресурсу,
цикли, архівні версії, розбирання та ще не реалізовані інтерфейсні покращення.
Нове бізнес-правило вибору між кількома рецептами не вигадувалось. Повна ERP-регресія не потрібна для змін цього тестового scope.
Перегони не потрібні: граф виконує читання, не змінює залишки/резервування/номери або спільний стан.

## Виконання та помилки тестів

- `tech-map-alternative-20261029-01`: **6 PASS / 3 FAIL / 0 SKIP**, configuration issues 0, два cleanupGraph PASS.
  API/UI альтернативна рекурсія — продуктові FAIL. UI-005 — власна помилка точного порівняння label через нову `*`.
- `tech-map-alternative-20261029-02`: **0 PASS / 1 FAIL / 0 SKIP**, configuration issues 0, cleanup PASS.
  Спроба підтримати `*` через Java `Pattern.quote` не працює у JS regex Playwright; це помилка тесту.
  Виправлено: точний текст resource label читається з text nodes, окрема span з `*` перевіряється самостійно.
  [Історичний результат](tech-map-alternative-20261029-02-results.md) збережений, а не переписаний на PASS.
- `tech-map-alternative-20261029-03`: **1 PASS / 0 FAIL / 0 SKIP**, configuration issues 0, cleanup PASS.
  Оформлення перевірено за новішим явно підтвердженим зразком користувача.
- Framework: **145 PASS**, включно з `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`;
  [TestNG XML](tech-map-alternative-framework-results.xml). Діагностика очікуваних негативних schema-тестів не є failure.

Початкова sandbox-спроба не дійшла до ERP через заборону запису Maven resolver cache.
Повторний запуск з доступом до кешу успішно виконав suite; вигаданий ERP-прогін для спроби компіляції не створювався.
Основний запуск — `mvn test -Denv=dev -Dsuite=tech-map-graph -Duse.database=false -Dssh.enabled=false
-Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`.
Окремі UI-повтори — `-Dtest=TechMapGraphUiTest#method`; ці повтори не мають suite listeners, результати опубліковані окремо.
Після повної Maven-компіляції фінальні три змінені класи скомпільовані Java 21 проти того самого build;
окремий UI-005 і framework виконані `mvn surefire:test` з тією самою конфігурацією та підтримуваними suite.

## Cleanup

Усі чотири fixture cleanup hooks PASS (два в основному прогоні, по одному в кожному повторі).
Карти відсутні у повторних GET активних; усі власні ресурси й локації мають `active=false` за повторним GET.
Основний прогін: 10 карт / 16 ресурсів / 6 локацій; повтор 02: 5 / 8 / 3; palette 03: 6 / 9 / 3.
Grants і тестові користувачі API-сценаріїв прибрані. Suite sweep вимкнений; чужі сутності не очищались.

## TCM

Production: [REQ/AC](http://tcm.lab/projects/1?feature=188),
[API-002](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-API-002),
[UI-004](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-004),
[UI-005](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-005).
[Run 302](http://tcm.lab/test-runs/302) — 9 статусів;
[run 303](http://tcm.lab/test-runs/303) — історичний FAIL тесту;
[run 304](http://tcm.lab/test-runs/304) — фінальний PASS UI-005.
Усі результати environment=dev, 0 unmatched/outOfScope; перевірені GET, [readback](tech-map-alternative-production-readback.json).

Local: [REQ/AC](http://localhost:18100/projects/1?feature=183),
[API-002](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-API-002),
[UI-004](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-004),
[UI-005](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-005).
Вимогу, оновлений AC-03 і три кейси перевірено повторним GET; MCP local налаштований на 8100,
тому використано прямий дозволений AI API 18100. Результати local — див. фінальний запис синхронізації нижче.

Статус роботи агента: ретест виконано, виявлено продуктовий дефект; остаточний стан синхронізації local наведено нижче.
Стан продукту: AC-01 PASS на підготовлених картах, AC-02 FAIL альтернативної рекурсії, AC-03 PASS у межах двох груп.

Фінальна синхронізація local завершена: [run 363](http://localhost:18100/test-runs/363) — 9 статусів,
[run 364](http://localhost:18100/test-runs/364) — історичний FAIL тесту,
[run 365](http://localhost:18100/test-runs/365) — фінальний PASS UI-005.
Усі три прогони environment=dev, 0 unmatched/outOfScope; кількість і кожен статус перевірені повторним GET.
[Local readback](tech-map-alternative-local-readback.json), [production definitions readback](tech-map-alternative-production-definitions.json).
Старий local AI import повернув HTTP 405; використано підтримуваний autotest writer з local token без його виводу.
**Роботу агента завершено; cleanup і синхронізацію обох TCM підтверджено. Продуктовий дефект рекурсії залишається.**

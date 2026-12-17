# CPMA-1237 — граф техкарти з багатьма продуктами

1 грудня 2026 року, Europe/Kyiv. ERP dev `https://dev.cukerochka.sbs`, API `/server/api/v1`. Повний `tech-map-graph` виконав 12 тестів · **11 PASS, 1 FAIL, 0 SKIP**. Окремий прогін із перевіркою перекриття легендою · **0 PASS, 1 FAIL, 0 SKIP**. Останні результати 12 різних кейсів · **10 PASS, 2 FAIL, 0 SKIP**. Тестування завершено. Склад графа підтверджено, виявлено два дефекти відображення. [Вимога](../../../REQ-MFG-GRAPH.md) · [Повний suite](evidence.md) · [Повторна перевірка](evidence-layout.md).

## Покриття критеріїв

- **AC-01 · PASS** · `TC-TM-GRAPH-UI-001`, `everyListedMapHasGraphAction`. Кнопка відкрила граф вибраного рядка для чотирьох карт. `TC-TM-GRAPH-UI-006` додатково підтвердив відкриття з рядка багатовихідної карти.
- **AC-02 · PASS** · `TC-TM-GRAPH-API-001` / `recursiveChainExcludesUnrelatedMaps`, `API-002` / `defaultAlternativeExpandsItsRecipe`, `UI-002` / `versionsGraphShowsRecursiveNodesAndEdges`, `UI-003` / `terminalResourceAndDifferentRootStayIsolated`, `UI-004` / `defaultAlternativeGraphExpandsNestedRecipe`. Прямі й альтернативні гілки розгорнулися до листків. Незалежна карта не домішувалась. `API-003` / `actorWithoutReadPermissionIsForbidden` підтвердив 403, `API-004` / `scopedReaderCannotReadForeignRecipe` підтвердив обмеження рецептів доступними локаціями.
- **AC-03 · FAIL** · `TC-TM-GRAPH-UI-005`, `alternativeGroupColorsMatchLegend`. Дві групи мають різні кольори й позначки default. Легенда показує загальні позначення без назв і кольорів окремих груп. Порівняння рамок із легендою зупинилось на першій відсутній назві. [Вигляд легенди](TC-TM-GRAPH-UI-005-01.png).
- **AC-04 · API та структура графа PASS** · `TC-TM-GRAPH-API-005`, `multiOutputChainPreservesBothOutputsAndRecipe`, звірив HTTP-відповідь із трьома збереженими картами та нормами 2 і 3. `TC-TM-GRAPH-UI-006`, `listedMultiOutputGraphShowsSharedRecipe`, підтвердив 8 вузлів і 6 ребер, повторне відкриття та незалежну карту. Початковий `TC-TM-GRAPH-UI-007`, `versionsGraphShowsAllTenOutputs`, підтвердив 16 вузлів, 22 ребра й окремі норми 2–11. Спільний вхід і група представлені один раз і з’єднані з кожним виходом. [Граф із двома виробами](TC-TM-GRAPH-UI-006-01.png) · [Граф із десятьма виробами](TC-TM-GRAPH-UI-007-01.png).
- **AC-04 · Читабельність FAIL** · повторний `TC-TM-GRAPH-UI-007` пройшов перевірки структури та норм. У початковому масштабі легенда перекрила назву одного з десяти виробів. Координати елементів і скріншот після перевірки графа підтвердили перекриття. [Доказ повторного прогону](evidence-layout.md) · [Скріншот](TC-TM-GRAPH-UI-007-layout.png).

Десять виробів обрано як тестовий набір. Верхню межу кількості виходів і продуктивність графа не вимірювали. Перегляд викликає GET і не змінює спільний стан. Повторний GET карт і версій підтвердив незмінність. Конкурентний сценарій для цього перегляду не потрібний.

## Framework та очищення

Фінальний `framework` · **190 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` пройшов. Наявні класи графа входять у `tech-map-graph`, `technological-maps`, `regression`, а UI-клас також у `ui`. Обидва dev-прогони завершилися без конфігураційних збоїв. Фікстура перевірила архівацію створених карт, ресурсів і локацій через повторні GET, відкликала grants та деактивувала тестових користувачів API-прогону. [Основний cleanup](evidence.md#очищення) · [Cleanup повторного прогону](evidence-layout.md#очищення).

## TCM

- Production · [REQ-MFG-GRAPH](http://tcm.local/features/188) · [Suite 441](http://tcm.local/test-runs/441) · [Повторна перевірка 442](http://tcm.local/test-runs/442) · [Звірка критеріїв і кейсів](tcm-production-contract.md).
- Stage · [REQ-MFG-GRAPH](http://localhost:18100/features/121) · [Suite 138](http://localhost:18100/test-runs/138) · [Повторна перевірка 139](http://localhost:18100/test-runs/139) · [Звірка критеріїв і кейсів](tcm-stage-contract.md). Вимоги графа у stage не було. Відновлено її під чинною батьківською вимогою з тими самими бізнес-ID критеріїв і кейсів.

Для обох TCM повторний GET підтвердив AC-04, три нові автокейси, початкові результати всіх 12 кейсів та окремий FAIL перевірки перекриття.

## Ревізії Forgejo

- Backend · робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch `forgejo` успішний. Отримано й прочитано через `git show` і `git grep` `forgejo/develop` на `26db326f64b8d02fdbe38f78d5eef4246dc2dacb`. Локальна `develop` позаду на 338 комітів. Checkout містив 102 локальні записи в `git status --porcelain`, тому перемикання та fast-forward пропущено. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git).
- Frontend · робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch `forgejo` успішний. Отримано й прочитано `forgejo/develop` на `2f749e98fe73d62104ca848c7ecb1d352b9ccdb3` і зміну CPMA-1237 `92e85553888fdb135fede73937327c2376c2abc3`. Локальна `develop` позаду на 431 коміт. Checkout містив 78 локальних записів, тому перемикання та fast-forward пропущено. Вебсторінка PR потребувала входу. Зміну прочитано з історії Forgejo, а поведінку окремо перевірено на dev. [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) · [PR 43](https://forgejo.faita.army/CandyShop/candyshop-frontend/pulls/43).

# CPMA-1261 — Клікабельні рядки обладнання

Дата прогону — 4 грудня 2026, Europe/Kyiv. ERP dev — `https://dev.cukerochka.sbs`, API — `https://dev.cukerochka.sbs/server`. Браузер — Chrome через Playwright. Вимога й методи — [REQ-EQU-ROW](../../../REQ-EQU-ROW.md).

Клік по звичайній клітинці у списку замовлень відкриває вибране замовлення, а прапорець обробляється окремо. Для обладнання груповий рядок має власну дію розгортання. Контракт охоплює одиницю, групу одиниць, вкладену одиницю, комплект та незалежність вкладених контролів. Для тестів використано чинний доступ адміністратора до власних динамічних локацій. Матриця прав і конкурентні зміни обладнання не входили до прогону, оскільки CPMA-1261 змінює локальну взаємодію з таблицею.

## Джерела контракту

- Frontend Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Fetch успішний. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Через локальні зміни checkout збережено. Отримано й прочитано `forgejo/develop` `9390b9f4db05f3ad992803f8c26b8bc8c4973f87`. Локальна `develop` відставала на 452 коміти та не мала власних комітів відносно Forgejo. Зміна CPMA-1261 — `f834b862a570760babb6d0be9f14c94cb713bee2`.
- Backend Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Fetch успішний. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Через локальні зміни checkout збережено. Отримано й прочитано `forgejo/develop` `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`. Локальна `develop` відставала на 354 коміти та не мала власних комітів відносно Forgejo. Прочитано контракт доступу, отримання груп, читання картки та створення й розкомплектування комплекту.
- Dev віддавав `/assets/index-sVx-HJKY.js` з маркерами рядків груп і вкладених одиниць. Фактичну поведінку оцінено окремо за результатами Playwright.

## Початковий прогін `cpma-1261-dev-20261204-r1`

Для CPMA-1261 — 0 PASS, 1 FAIL і 2 SKIP. Четвертий сценарій ще не входив у цей прогін. `TC-EQU-ROW-UI-002` зупинився до UI-кліку, оскільки після успішного створення одиниці dev не повернув `kitSpecifications`, якого вимагала схема фікстури. Два наступні сценарії пропущено після конфігураційного збою під час очищення. Суміжний набір історії також зупинився на цьому контракті підготовки. Усього в TestNG — 3 падіння тестових методів, 4 пропуски й 3 падіння методів cleanup.

Підготовку змінено так, щоб вона читала лише створену одиницю, потрібну для цих сценаріїв. Окрема перевірка схеми відповіді створення збережена в `EquipmentCreateContractTest`. Фікстура відстежує одиницю до пошуку документа отримання й перевіряє видалення повторним GET.

Очищення після першого прогону відновлено за записами успішних POST. Видалено одиниці `3303`, `3304`, `3305` та їхні отримання `32106`, `32107`, `32108`. Архівовано моделі `1595`, `1596`, `1597` з нульовою кількістю. Категорії `398`, `400`, `402` видалено. Повторні GET підтвердили 404 для одиниць і категорій та неактивність вихідних локацій `14900`, `14908`, `14916`.

Історію першого прогону перевірено в обох TCM. [Production, прогін 462](http://tcm.local/test-runs/462), [stage, прогін 159](http://localhost:18100/test-runs/159).

## Повторний прогін `cpma-1261-dev-20261204-r2`

TestNG виконав suite `equipment` 4 грудня з 10:02:22 до 10:05:49 за Києвом. Групи запуску — `equipment-row-click` та `equipment-assignment-history`. **8 PASS, 0 FAIL, 0 SKIP**, без конфігураційних збоїв. Всі 4 критерії CPMA-1261 підтверджено на dev. Суміжний прогін історії обладнання також дав 4 PASS. Дефектів CPMA-1261 в цих сценаріях не виявлено.

- **AC-01 → TC-EQU-ROW-UI-001 → `singleRowsOpenTheirOwnDetailsFromInventoryCells` → PASS.** Кожна з двох клітинок відкрила картку з власним інвентарним номером. Повторні GET показали незмінні записи та історію. [Доказ картки](screenshots/TC-EQU-ROW-UI-001-2.png).
- **AC-02 → TC-EQU-ROW-UI-002 → `groupRowTogglesAndChildStatusCellOpensSelectedUnit` → PASS.** Кліки по назві розгорнули, згорнули та повторно розгорнули групу. Клітинка статусу відкрила картку другої одиниці. [Доказ групи](screenshots/TC-EQU-ROW-UI-002-2.png), [доказ картки](screenshots/TC-EQU-ROW-UI-002-3.png).
- **AC-03 → TC-EQU-ROW-UI-003 → `selectionAndExpandControlsKeepTheirOwnActions` → PASS.** Прапорці перемикали вибір, а штатна кнопка розгорнула групу. Картка залишалась закритою. [Доказ](screenshots/TC-EQU-ROW-UI-003-1.png).
- **AC-04 → TC-EQU-ROW-UI-004 → `kitGroupRowExpandsAndChildStatusCellOpensKitDetails` → PASS.** Клік розгорнув групу з одним комплектом. Клітинка статусу відкрила картку з його номером і складовою. [Доказ картки](screenshots/TC-EQU-ROW-UI-004-2.png).

Для всіх восьми сценаріїв cleanup відпрацював без помилок. GET підтвердили видалення окремих одиниць, архівування моделей із нульовою кількістю та неактивність локацій. Комплект `3315` розкомплектовано. GET підтвердив стан `RETIRED`, який зберігає історію. [Докази прогону й очищення](evidence.md).

## Framework suite

**191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` підтвердив, що всі виконувані ERP-класи зареєстровано в `regression.xml`. `EquipmentCreateContractTest` пройшов усі 14 виконань. [Докази перевірок](evidence.md#framework-suite).

## Синхронізація TCM

В обох TCM повторно прочитано вимогу, 4 критерії, 4 кейси, їхні зв’язки з автотестами та фінальні статуси PASS. Виконання прив’язані до ERP dev.

- Production TCM — [вимога](http://tcm.local/projects/1?feature=209), [TC-001](http://tcm.local/test-cases/2636), [TC-002](http://tcm.local/test-cases/2637), [TC-003](http://tcm.local/test-cases/2638), [TC-004](http://tcm.local/test-cases/2639), [прогін 463](http://tcm.local/test-runs/463). [Доказ синхронізації прогону](production-cpma-1261-dev-20261204-r2-tcm-run.md).
- Stage TCM — [вимога](http://localhost:18100/projects/1?feature=128), [TC-001](http://localhost:18100/test-cases/1464), [TC-002](http://localhost:18100/test-cases/1465), [TC-003](http://localhost:18100/test-cases/1466), [TC-004](http://localhost:18100/test-cases/1467), [прогін 160](http://localhost:18100/test-runs/160). [Доказ синхронізації прогону](stage-cpma-1261-dev-20261204-r2-tcm-run.md).

Суміжні результати збережено під чинними вимогами історії. Для `REQ-EQU-004` підтверджено 3 PASS у кожному TCM. Для `REQ-OPER-HIST` підтверджено 1 PASS у кожному TCM. [Production, прогони 464](http://tcm.local/test-runs/464) і [465](http://tcm.local/test-runs/465). [Stage, прогони 162](http://localhost:18100/test-runs/162) і [163](http://localhost:18100/test-runs/163).

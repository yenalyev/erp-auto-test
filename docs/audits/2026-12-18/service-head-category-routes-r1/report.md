# Повторна перевірка маршрутів під штатним керівником служби

ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Europe/Kyiv: 18.12.2026. Запит: повторити під правильними credentials/роллю та звузити баг-тікет UI-016 до переходу з «Не вказано».

## Правильні рольові передумови

Обидва методи використовують `serviceLocationHead`: свіжий ізольований користувач, штатна роль «Керівник локації» з областю лише створена служба A. Це бізнес-роль **керівник служби**. Assert перевіряє рівно один role grant, permissionKey=null; ручні grants не додаються. Effective equipment.read/update на A=true, equipment.update L1/L2=false перевіряються до UI. Куки цього користувача інжектуються в UI; ADMIN застосовується лише для arrange/readback/cleanup. Облікові паролі не зберігаються в доказах чи звіті.

Попередній UI-016 використовував окремі permissions, тому його старі результати не оголошуються перевіркою цієї штатної ролі. Цей новий прогін є окремим виконанням. UI-017 теж повторно запускається, а не переносить старий PASS.

| AC → TC → метод | План до завершення |
|---|---|
| REQ-EQU-SREQ / AC-10 → UI-016 → remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate | Лише дві позначені A remote на L1/L2, stock A=[]; UI створити категорію, assets містить обидві; count «Не вказано: 2» має відкрити відповідний список |
| AC-10 → UI-017 → serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets | Прямо assets → рядок remote → меню → Редагувати → Категорія служби → save → GET/reopen; інші поля й other/B/free незмінні |
| Cleanup | Fixture видалення своїх категорій/майна/receipts, деактивація користувачів і GET архівації локацій, sweep=false |
| Framework | framework suite після зміни UI-016, RegressionSuiteCompletenessTest |

Дані ізольовані й локації динамічні, OWNER_1/config location ID не застосовуються. Конкурентні зміни та повна ERP-регресія не входять у цей повтор двох маршрутів. Неперевірені після count-блокера кроки не є PASS.

## Джерело контракту та код

Backend Forgejo https://forgejo.faita.army/CandyShop/candyshop-backend.git; frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Fetch обох відхилено: incorrect/expired Forgejo credentials. **Свіжість коду не підтверджена**; це окремо від успішності ERP credentials та UI-прогону.

Робочі дерева мають локальні зміни (102/78 entries), checkout не перемикали. Backend codex/planerka HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; наявний forgejo/develop 5822b4c7f6594e23210e2164324aa00fb9118998 (local develop own=0, behind=491). Frontend codex/planerka HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; наявний forgejo/develop 41d25c31f4c184c614a2d65963ed42423e9506d6 (own=0, behind=590). Ці refs прочитані у попередньому прямому ретесті; новий висновок спирається на deployed UI. SUT не змінений.

## Виконання

Новий run service-head-category-routes-20261218-r1, методи UI-016/UI-017. Результати, role/grants, скриншоти та TCM readback додаються після завершення. Попередні [remote-only](../remote-only-service-r1/report.md) і [direct assets](../direct-service-assets-category-r1/report.md) прогони збережені.

Перший повтор під штатною роллю: UI-016 **FAIL** на assert URL — після count лишається /equipment-categories; UI-017 **FAIL/Allure broken** на очікуванні equipment-form-submit після закриття форми. Другий результат класифіковано як незавершений тестовий flow: GET після вибору категорії не був виконаний, тому це не доказ відмови категоризації. Усі configuration failures=0, cleanup/globalTeardown PASS.

UI-017 доповнено фіксацією browser mutation method/url/status/body та GET. Якщо форма вже закрилася після вибору, тест не очікує відсутню кнопку, а обов'язково перевіряє збереження категорії через GET, незмінність контрольних одиниць і reopen. Зникнення форми саме по собі не дає PASS. Окремий діагностичний повтор: service-head-direct-category-20261218-r2; історія першого timeout не змінюється.

UI-016 r1: A=20103, remote=4675, otherRemote=4676; marker eqqty-6f747eeb. Рівно один штатний role grant LOCATION на A, permissionKey=null. [Role/grants та effective permissions](role-readback.md), [count після кліку](screenshots/service-head-category-routes-20261218-r1/0388acf9-c6fc-4d6a-9155-f5ad141a216f-attachment.png), [results і cleanup r1](service-head-category-routes-20261218-r1-results.md).

## Фінальний висновок під штатною роллю

**UI-016 FAIL, UI-017 PASS**. Останні результати двох кейсів: **1 PASS / 1 FAIL / 0 SKIP**. Історія цього повтору містить 1 PASS / 2 FAIL / 0 SKIP, із яких один FAIL — технічний timeout UI-017 r1, збережений окремо та не класифікований продуктовим дефектом.

UI-016 відтворюється під керівником служби: count «Не вказано: 2 одиниці» не відкриває список, URL залишається /equipment-categories. GET перед/після кліку незмінні. Обсяг баг-тікета звужений до переходу з count; категоризація через усі UI-маршрути не оголошується заблокованою. [Навігація/GET](service-head-category-routes-20261218-r1-remote-category-navigation-readback.md).

UI-017 r2 **PASS**: керівник служби A=20115 відкрив remote=4683 через «Майно служби», меню картки → «Редагувати» → «Категорія служби». Browser PUT /equipment/4683 повернув 200; GET serviceCategory.id=115, повторно відкрита форма показала ту саму категорію. Фізичні поля та інша remote/B/free незмінні. Категорія вибрана й збережена реальними UI-діями, API assign з тесту відсутній. [Browser mutation та GET](service-head-direct-category-20261218-r2-direct-assets-save-readback.md), [форма після повторного відкриття](screenshots/service-head-direct-category-20261218-r2/16b81c66-72b0-4c58-a497-a3ea5c6efee3-attachment.png), [results r2](service-head-direct-category-20261218-r2-results.md).

Role readback містить окремі облікові записи кожного виконання (A=20103/20109/20115), по одному штатному role grant без ручних permission keys; effective права перевірені. Отже, поточні FAIL/PASS перевірено саме під бізнес-роллю **керівник служби**, а не перенесено з ADMIN чи попередніх custom-permission actors.

Cleanup обох r1 методів, r2 та globalTeardown **PASS**, configuration failures=0, fixture errors=0; власні категорії видалені з порожнім GET, власні receipts/майно прибрані, користувачі деактивовані, моделі та локації архівовані з GET readback, retained retired history=[]. Сторонні дані не очищалися. Framework після фінальної зміни: **193 PASS / 0 FAIL / 0 SKIP**, completeness PASS — [summary](service-head-category-routes-framework-20261218-r2-summary.md), [XML](service-head-category-routes-framework-20261218-r2/testng-results.xml). Початковий framework теж 193 PASS. git diff --check PASS; [SHA256](source-hashes.md).

Статус роботи агента: **погоджений повтор виконано**, баг-тікет UI-016 оновлюється в чаті. Статус продукту: непрацюючий count-перехід; прямий маршрут працює для керівника служби. Поля після успішного count-переходу, фільтрація B/unmarked у його списку та повне покриття AC-10 не заявляються.

## TCM

UI-016 збережений під тим самим ID зі звуженим title/steps/expected щодо count та штатною роллю; UI-017 definitions незмінні. [Production definitions](production-definitions-verified.md), [stage definitions](stage-definitions-verified.md). Вимоги: [production REQ 230](http://tcm.local/features/230), [stage REQ 160](http://localhost:18100/features/160). Кейси: UI-016 [production 2961](http://tcm.local/test-cases/2961) / [stage 1895](http://localhost:18100/test-cases/1895); UI-017 [production 3110](http://tcm.local/test-cases/3110) / [stage 2055](http://localhost:18100/test-cases/2055). Історичні результати не переписуються; нові r1/r2 мають власні remoteRunId.

Синхронізація **завершена в обох TCM**, з повторним GET усіх статусів та перевіркою незмінності історичних прогонів:

| Виконання | Production | Stage |
|---|---|---|
| r1: UI-016 FAIL, UI-017 technical timeout | [817](http://tcm.local/test-runs/817) | [489](http://localhost:18100/test-runs/489) |
| r2: UI-017 PASS | [818](http://tcm.local/test-runs/818) | [490](http://localhost:18100/test-runs/490) |

Останні статуси UI-016=FAIL/UI-017=PASS: [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). Історія production 815/816 та stage 487/488 незмінна: [production](production-history-preserved.md), [stage](stage-history-preserved.md).

Код: [UI tests](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java), [sync/collector](../../../../scripts/verify_service_head_routes.py).

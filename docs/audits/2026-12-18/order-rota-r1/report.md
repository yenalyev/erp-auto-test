# Обов'язкова рота замовлення батальйону — 18.12.2026

## Scope і контракт

ERP **dev**: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server` (перевірено конфігурацію перед запуском).
Джерело очікувань — запит користувача: обов'язкова «Рота», однакові роти 1–4 для всіх батальйонів.
[REQ/AC та сценарії](../../../REQ-ORD-ROTA.md).

Реалізація передає `rota` як «Рота 1»…«Рота 4». Перевірки використовують реальні `storageId`, `rota`, `needBy`, `lines[{resourceId,quantity}]`.
Власний parent, два батальйони A/B, ресурс та scoped актор A створюються через ADMIN; фіксовані ID локацій і OWNER_1 не використовуються.
Конкурентний сценарій не потрібен: вибір роти не змінює спільні лічильники, резерви чи залишки.
Історичні замовлення без роти й правила merge різних рот не визначені запитом; їхня бізнес-поведінка не вигадується.

## Джерела коду

| SUT | Forgejo URL | Checkout гілка / HEAD | Отриманий і прочитаний develop SHA | Fetch / оновлення |
|---|---|---|---|---|
| Backend | [CandyShop backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `1fa6154832c65495bfa6e598225488bc08f5fbcc` | fetch forgejo успішний після sandbox escalation; дерево dirty, checkout не змінювався; develop 0 локальних / 485 віддалених комітів |
| Frontend | [CandyShop frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `4b2dbcc4712361db80da59e513691b5a934f024f` | fetch forgejo успішний після sandbox escalation; дерево dirty, checkout не змінювався; develop 0 локальних / 587 віддалених комітів |

Читання через `git show` / `git grep forgejo/develop`: backend `OrderValidator`, `OrderFacade`, request/response, міграція V272; frontend `orders.ts`, `OrderCreateDialog`, `OrderRotaSelect`, `OrderDetailDialog`.
Продуктовий код не редагувався. Свіжість refs підтверджена fetch; локальна ревізія не є доказом розгортання.

## Зміни тестових активів

- DTO request/response підтримують `rota`; фабрики валідних замовлень передають «Рота 1».
- Негативні наявні CRUD payload отримали валідну роту, щоб помилка роти не маскувала валідацію рядків.
- Наявний helper UI E2E явно вибирає «Рота 1» перед створенням; повний логістичний E2E у цьому прогоні не запускався. Сам вибір та UI submit перевірено TC-ORD-ROTA-UI-002.
- Schema підтримує чотири значення й null для історичних записів згідно з міграцією (це не дозвіл створювати нові записи без роти).
- `OrderRotaFixture`, `OrderRotaPage`, `OrderRotaTest`; реєстрація `orders`, `ui`, `regression`, підтримуваний suite `order-rota`.

## Трасування AC → TC → виконання

| AC | TC / метод OrderRotaTest | Фактичний результат і доказ |
|---|---|---|
| AC-01 | TC-ORD-ROTA-UI-001 / sameRequiredOptionsForBothBattalions | PASS: точний перелік чотирьох рот на A/B, початкове порожнє поле; [r5](order-rota-dev-20261218-r5-summary.md), [UI докази](screenshots.md) |
| AC-02 | TC-ORD-ROTA-API-001 / allFourRotasPersistForBothBattalions; TC-ORD-ROTA-UI-002 / uiCreateEditAndReopen | PASS: API 4×2 створення, повторний GET роти/локації/рядків та незмінний sibling; UI створення з ротою 3; [r5](order-rota-dev-20261218-r5-summary.md) |
| AC-03 | TC-ORD-ROTA-API-002 / invalidCreateDoesNotCreateOrders; TC-ORD-ROTA-UI-001 | PASS: omitted/null/empty/blank/0/5/free text → 400, точний незмінний список; UI заповнений без роти не надсилає POST, показує помилку; [r5](order-rota-dev-20261218-r5-summary.md), [валідація](TC-ORD-ROTA-UI-001-1.png) |
| AC-04 | TC-ORD-ROTA-API-003 / editPersistsAndRejectsInvalidRota; TC-ORD-ROTA-UI-002 | PASS: валідна зміна 1→4 та GET, null/empty/blank/5 → 400 без зміни GET-знімка, sibling незмінний; UI 3→4 та повторне відкриття; [r5](order-rota-dev-20261218-r5-summary.md), [картка роти 4](TC-ORD-ROTA-UI-002-3.png) |
| AC-05 | TC-ORD-ROTA-API-004 / rotaDoesNotBypassBattalionPermissions | PASS: scoped актор створює A, create/update B → 403, список і GET B незмінні; [r5](order-rota-dev-20261218-r5-summary.md) |

## Прогони

- `order-rota-dev-20261218-r1`: зупинено на compile main, до TestNG. Незалежна помилка `TransportLocationRoleFixture.java:31`: зайвий `@Override`. Файл змінюється паралельно, агент його не редагував. У поточній версії помилку усунуто; це підстава для r2. Фактичних PASS/FAIL/SKIP немає.
- `order-rota-dev-20261218-r2`: testCompile FAIL через власний виклик неіснуючого Playwright Response.json(). Виправлено на читання response text; TestNG ще не виконувався.
- `order-rota-dev-20261218-r3`: **0 PASS / 0 FAIL / 6 SKIP**, prepareRota configuration FAIL: sandbox DNS `ERR_NAME_NOT_RESOLVED` до першого створення локації. Даних не створено; [доказ](order-rota-dev-20261218-r3-summary.md).
- `order-rota-dev-20261218-r4`: **1 PASS / 5 FAIL / 0 SKIP**, configuration failures 0, cleanupRota PASS. Діагностичні помилки тестів: порівняння POST-відповіді із GET відрізнялося лише unreadCommentsCount null/0; Escape закривав parent dialog після перегляду рот. Виправлено GET→GET snapshot та явний вибір у відкритому popup, без послаблення бізнес-assert; [доказ](order-rota-dev-20261218-r4-summary.md).
- `order-rota-dev-20261218-r5`: **6 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; cleanupRota PASS; [фактичні результати](order-rota-dev-20261218-r5-summary.md), [TestNG XML](../../../../target/order-rota-dev-20261218-r5/surefire-reports/testng-results.xml), [Allure results](../../../../target/order-rota-dev-20261218-r5/allure-results), [9 UI скріншотів](screenshots.md).
- Суміжна регресія `order-filters`: sandbox r1 — 7 SKIP через ту саму DNS-причину, без даних; мережевий r2 — **7 PASS / 0 FAIL / 0 SKIP**, configuration failures 0, cleanupFilters PASS; [доказ](order-rota-filters-20261218-r2-summary.md). Покриває створення через оновлену фабрику, ID, пошук/reset, вкладені отримувачі й scoped RBAC.
- `framework` r1/r2/r3: кожен **193 PASS / 0 FAIL / 0 SKIP**. Фінальний r3 виконано після останніх змін тестового коду; configuration failures 0, RegressionSuiteCompletenessTest PASS; [доказ](order-rota-framework-20261218-r3-summary.md).

Автоматична публікація runner вимкнена; результати імпортовано окремо з фактичного TestNG XML із stable remoteRunId. Suite sweep вимкнений, cleanup лише власних ID. Прогони до TestNG не публікувалися як результати фічі.

## TCM

Фактичні MCP endpoints у config застарілі (`tcm.lab`, `localhost:8100`), тому використано AI API production `http://tcm.local` і stage `http://localhost:18100`, project 1, окремі токени без виводу.
Пошук «Рота»/`rota` не знайшов наявних кейсів. Вимога розміщена під загальним REQ-ORD; 5 AC, 6 ACTIVE кейсів, automation=true, точні API/UI automation IDs і документація підтверджені readback:

- Production: [REQ-ORD-ROTA](http://tcm.local/features/242), TC DB 3075–3080; [вимоги й кейси](prod-contract-readback.md). Фінальний [прогін 777](http://tcm.local/test-runs/777), **6 PASS**, unmatched/outOfScope порожні; [readback](prod-order-rota-dev-20261218-r5.md).
- Stage: [REQ-ORD-ROTA](http://localhost:18100/features/173), TC DB 2021–2026; [вимоги й кейси](stage-contract-readback.md). Фінальний [прогін 449](http://localhost:18100/test-runs/449), **6 PASS**, unmatched/outOfScope порожні; [readback](stage-order-rota-dev-20261218-r5.md).
- Історію збережено: r3 SKIP — [production 773](http://tcm.local/test-runs/773), [stage 446](http://localhost:18100/test-runs/446); r4 діагностичні FAIL — [production 776](http://tcm.local/test-runs/776), [stage 447](http://localhost:18100/test-runs/447). Фінальні статуси шести кейсів повторно прочитано як PASS.
- Суміжна регресія: [production прогін 775](http://tcm.local/test-runs/775), 7 PASS; [readback](filter-results/prod-order-rota-filters-20261218-r2.md). Stage спочатку не мав REQ-ORD-FILTERS/батька REQ-ORD-FULFILL. Автоматична перевірка відхилила перенесення батьківської production-документації без окремої згоди; користувач явно погодив [точний payload та scope](stage-regression-approval.md). Після погодження збережено контейнер, [REQ-ORD-FILTERS stage 175](http://localhost:18100/features/175), 7 кейсів та [прогін stage 451](http://localhost:18100/test-runs/451), **7 PASS**. [Контракт readback](filter-results/stage-contract-readback.md), [результати readback](filter-results/stage-order-rota-filters-20261218-r2.md).

Початкові stage errors збережено як історію; вони не є дефектами ERP.

## Cleanup та підсумок

Cleanup фінального прогону: 14 власних замовлень скасовано; створений актор вимкнений, ресурс і три локації заархівовані. Повторні GET/assert у cleanupRota пройшли. Cleanup діагностичного r4 і суміжної регресії також PASS; сторонні дані не видалялися.

Продукт: усі 5 погоджених AC пройшли, дефектів у перевіреному scope не виявлено. Повна ERP-регресія, повний логістичний E2E, legacy-міграція та merge різних рот цим прогоном не підтверджуються.

Робота агента: **завершено**. Тести, перевірки фреймворку, докази, cleanup, вимоги/кейси/прогони фічі та суміжної регресії в обох TCM підтверджені. Незавершених блокувань немає.

Прямі посилання на кейси фічі:

| TC | Production TCM | Stage TCM |
|---|---|---|
| TC-ORD-ROTA-API-001 | [3075](http://tcm.local/test-cases/3075) | [2021](http://localhost:18100/test-cases/2021) |
| TC-ORD-ROTA-API-002 | [3076](http://tcm.local/test-cases/3076) | [2022](http://localhost:18100/test-cases/2022) |
| TC-ORD-ROTA-API-003 | [3077](http://tcm.local/test-cases/3077) | [2023](http://localhost:18100/test-cases/2023) |
| TC-ORD-ROTA-API-004 | [3078](http://tcm.local/test-cases/3078) | [2024](http://localhost:18100/test-cases/2024) |
| TC-ORD-ROTA-UI-001 | [3079](http://tcm.local/test-cases/3079) | [2025](http://localhost:18100/test-cases/2025) |
| TC-ORD-ROTA-UI-002 | [3080](http://tcm.local/test-cases/3080) | [2026](http://localhost:18100/test-cases/2026) |

# Виконання плану по групуючій локації — dev

Дата: 07.12.2026, Europe/Kyiv. Ідентифікатор роботи: `grouping-plan-execution-01`.

Останнє уточнення користувача: **«Електроніка — тестуй поки тут»**.
Остаточний scope: AC-01 і суміжна регресія AC-03. AC-02 («Неметали»)
відкладено користувачем; він не входить до критерію завершення цієї роботи.

**Статус роботи агента: завершено в уточненому scope. Стан перевіреної
функціональності «Електроніка»: PASS.** Фінальний прогін: 4 PASS / 0 FAIL /
0 SKIP, configuration failures: 0. Framework: 191 PASS / 0 FAIL / 0 SKIP.
Продуктових дефектів у погодженому scope не підтверджено. Усі початкові
невдалі виконання збережено в історії; вони не змінюють погоджені очікування.

## Scope і контракт

Джерело очікувань — запит користувача: показувати «Виконання плану»,
коли у бічній панелі вибрано «Електроніка» або «Неметали».
[Вимога й покриття](../../../REQ-PLAN-EXECUTION-GROUP.md).

ERP dev: `https://dev.cukerochka.sbs`; API: `https://dev.cukerochka.sbs/server`.
Endpoint підтверджено конфігурацією прогону та фактичними HTTP-запитами.
Production ERP не тестували. Обидва TCM містять результати ERP dev.

Виконувані перевірки:

- Ізольований аналог «Електроніки»: батьківська локація з порожніми `features` і дочірньою виробничою локацією.
- Фактична «Електроніка»: точна назва, ID 3215 знайдено API, дані лише читаються.
- Реальний UI-вибір workspace → «Виробничі плани» → вкладка «Виконання плану».
- Контроль виробничої локації та перемикання production → Електроніка → production.
- Контроль локації без виробничих ознак, незмінність власних локацій після навігації.
- Cleanup власного дерева, із повторним GET кожного ID після архівації.

Перегони не потрібні: фіча лише читає дані й змінює навігаційний стан браузера.
Нова матриця прав, розрахунок сум групи, експорт і редагування планів поза
новим бізнес-scope. Перевірка використовує ADMIN із чинними правами;
видимість для інших ролей не заявлена перевіреною.

## Актуальність продуктових джерел

Backend:

- Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, гілка джерела `develop`.
- Робоче дерево: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево зі сторонніми змінами.
- `git fetch forgejo`: успішно; отриманий і фактично прочитаний SHA `c12a56ac49fbd85848b2363940b9f88311f5f27e`.
- Локальна `develop...forgejo/develop`: 0 локальних / 398 віддалених комітів.
- Checkout/merge не виконували через незбережені зміни. Читання через `git show` / `git grep forgejo/develop`.

Frontend:

- Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, гілка джерела `develop`.
- Робоче дерево: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево зі сторонніми змінами.
- `git fetch forgejo`: успішно; отриманий і фактично прочитаний SHA `cc99b0c837f8aa4b1951fc807b28a3d8f6234bb5`.
- Локальна `develop...forgejo/develop`: 0 локальних / 503 віддалені коміти.
- Checkout/merge не виконували через незбережені зміни. Читання через `git show` / `git grep forgejo/develop`.

GitLab `origin` не використовували як джерело актуального коду.
Фактичний SHA розгорнутого dev не підтверджено; локальний код не є доказом deployment.

## Поведінка реалізації та виправлення тестових припущень

Frontend `src/components/layout/sidebarItems.ts`: пункт `/plan-execution`
має `requiresFeature: [LocationFeature.PRODUCE]`. Водночас
`StorageContext.tsx` використовує `withEffectiveFeatures` і збагачує
порожні ознаки батьківських локацій ознаками дерева. Тому порожні
`features` фактичної «Електроніки» не приховують вкладку: це підтверджено
реальним UI та HTTP 200 у dev-04.

Початковий тестовий аналог помилково мав `PRODUCTION_GROUP` — окрему
ознаку маршрутизації, несумісну з власним `PRODUCE`. Непорожні ознаки
не отримують такого збагачення у `StorageContext`. Початкові FAIL цього
аналога не є доказом дефекту погодженої фічі. Fixture виправлено на
батьківську локацію з порожніми ознаками та виробничими дітьми; assert
видимості й очікування HTTP 200 збережені. Додатковий assert на
`PRODUCTION_GROUP` для фактичної назви також прибрано як непогоджену
передумову. Продуктовий код не редагували.

## Автоматизація

- [Тести](../../../../src/test/java/com/erp/tests/ui/GroupingPlanExecutionUiTest.java).
- [Fixture](../../../../src/main/java/com/erp/fixtures/GroupingPlanExecutionFixture.java).
- [Page Object](../../../../src/main/java/com/erp/pages/GroupingPlanExecutionPage.java).
- [Підтримуваний suite](../../../../src/test/resources/suites/plan-execution-grouping.xml), реєстрація також у `ui.xml` та `regression.xml`.
- [Runner](../../../../scripts/run_grouping_plan_execution_dev.ps1).
- [Збір доказів](../../../../scripts/report_grouping_plan_execution.py).
- [Синхронізація TCM](../../../../scripts/sync_tcm_grouping_plan_execution.py).

Модель `LocationFeature` доповнена серверним значенням `SERVICE`:
інакше чинний `/storages/names` не десеріалізувався. Очікування фічі не змінені.

## Історія виконань

1. `grouping-plan-execution-dev-20261207-01`: 0 PASS / 0 FAIL / 6 SKIP;
   8 configuration failures. Sandbox не мав доступу до браузерного кешу
   та DNS. Створення першої локації не відбулося. У TCM — BLOCKED, без
   продуктових висновків. [Фактичні результати](grouping-plan-execution-dev-20261207-01-results.json).
2. `grouping-plan-execution-dev-20261207-02`: 1 PASS / 5 FAIL / 0 SKIP,
   configuration failures: 0. Три FAIL — відсутня вкладка на помилково змодельованій `PRODUCTION_GROUP`;
   два FAIL — помилка тестової моделі, що не знала `SERVICE`.
   Cleanup усіх шести власних локацій підтверджено. Тестову помилку
   виправлено перед наступним виконанням. [Результати й lifecycle](grouping-plan-execution-dev-20261207-02-results.json).
3. `dev-03`: 1 PASS / 5 FAIL / 0 SKIP; configuration failures: 0.
   Три FAIL — та сама помилкова фікстура, один — непогоджений assert
   ознаки фактичної «Електроніки», один — відсутні активні «Неметали».
   Cleanup підтверджено. [Результати](grouping-plan-execution-dev-20261207-03-results.json).
4. `dev-04`: 2 PASS / 4 FAIL / 0 SKIP; configuration failures: 0.
   **Фактична «Електроніка» PASS**, контрольна листова локація PASS;
   три FAIL початкового аналога та блокування відсутніх «Неметалів».
   Cleanup підтверджено. [Результати](grouping-plan-execution-dev-20261207-04-results.json).
5. Остаточний `dev-05`: тільки група `plan-execution-electronics`,
   **4 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0.
   [Фактичні результати](grouping-plan-execution-dev-20261207-05-results.json),
   [TestNG XML](grouping-plan-execution-dev-20261207-05/testng-results.xml).

Framework: sandbox-виконання `framework-01` зупинено через зависання
локальних HTTP-перевірок у мережевих обмеженнях. Повтор поза sandbox
`framework-02`: **191 PASS / 0 FAIL / 0 SKIP**, включно з
`RegressionSuiteCompletenessTest`.
[TestNG XML](framework-02-testng-results.xml).
`framework-03` і `framework-04` також по 191 PASS / 0 FAIL / 0 SKIP.
Фінальний `framework-05`: **191 PASS / 0 FAIL / 0 SKIP**,
`RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.
[Фінальний TestNG XML](framework-05-testng-results.xml).
Повна ERP-регресія не запускалась: scope — видимість, навігація та
перемикання локацій; розрахунки й продуктові зміни не виконувались.

## AC → TC → метод → фактичний результат

Остаточна трасованість (`grouping-plan-execution-dev-20261207-05`):

- AC-01 → TC-PLAN-GROUP-UI-001 → `electronicsGroupShowsExecution`: **PASS**. Динамічний аналог без власних ознак із виробничою дитиною; вкладка видима й execution HTTP 200 для його ID.
- AC-01 → TC-PLAN-GROUP-UI-003 → `deployedElectronicsShowsExecution`: **PASS**. Реальний вибір фактичної «Електроніки», вкладка видима, `/plan-execution`, execution HTTP 200 для storageId=3215. [Скріншот](grouping-plan-execution-dev-20261207-05/6cf87b95-132a-46d7-9e76-cb53a6f1fbdf-attachment.png), [HTTP-доказ](grouping-plan-execution-dev-20261207-05/0c43e6fc-06a8-4d13-918b-5757d98538b9-attachment.txt).
- AC-03 → TC-PLAN-GROUP-UI-005 → `switchingProductionAndGroupsKeepsNavigation`: **PASS**. production → батьківська Електроніка → production, кожного разу вкладка, маршрут і HTTP 200 для вибраного ID.
- AC-03 → TC-PLAN-GROUP-UI-006 → `nonProducingControlHidesExecution`: **PASS**. На контрольній листовій локації без виробництва вкладка відсутня.
- AC-02 → TC-PLAN-GROUP-UI-002/004 → `nonmetalsGroupShowsExecution` / `deployedNonmetalsShowsExecution`: **поза поточним scope за уточненням користувача**. Початкова вимога й історія збережені; фактичної активної назви на dev не знайдено, результат фічі для «Неметалів» не визначено.

## Cleanup і докази

У фінальному прогоні створено 6 ізольованих локацій. Після кожного з
чотирьох тестів повторними GET перевірено незмінність назв, ознак,
батьків і active=true. Після класу діти архівовані перед батьками;
повторні GET усіх шести ID підтвердили **active=false**.
[Cleanup-доказ](grouping-plan-execution-dev-20261207-05/6d0f2bc6-a052-4b6b-ac68-e6dfdad83f3f-attachment.txt).
Фактична «Електроніка» не додавалася до списку власних артефактів,
не змінювалася й не архівувалася. Cleanup попередніх фактичних прогонів
також підтверджено; sandbox-прогін не створив локацій.

## TCM

MCP-конектори в конфігурації вказують на старі `http://tcm.lab` та
`http://localhost:8100`. Використано AI API безпосередньо за належними
адресами, окремими токенами; токени не збережено в артефактах.
Пошук до створення: [production](prod-search.json), [stage](stage-search.json).
Кейсів групуючих локацій не знайдено. Інші кейси виконання плану збережено.

- Production: [REQ](http://tcm.local/features/217), [TC-001](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-001), [TC-002](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-002), [TC-003](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-003), [TC-004](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-004), [TC-005](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-005), [TC-006](http://tcm.local/test-cases/by-test-id/TC-PLAN-GROUP-UI-006).
- Stage: [REQ](http://localhost:18100/features/147), [TC-001](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-001), [TC-002](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-002), [TC-003](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-003), [TC-004](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-004), [TC-005](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-005), [TC-006](http://localhost:18100/test-cases/by-test-id/TC-PLAN-GROUP-UI-006).

Збереження трьох AC, шести ACTIVE кейсів, зв'язків і `automation=true`
перевірено повторними GET: [production](prod-sync.json), [stage](stage-sync.json).
Фінальний прогін `dev-05` з середовищем **dev** збережено окремо від історії:

- Production: [прогін 514](http://tcm.local/test-runs/514) — 4 PASS; [збережений прогін і GET](prod-grouping-plan-execution-dev-20261207-05-run.json).
- Stage: [прогін 216](http://localhost:18100/test-runs/216) — 4 PASS; [збережений прогін і GET](stage-grouping-plan-execution-dev-20261207-05-run.json).

Чотири automation ID, environment і кожний результат перевірено повторним
GET прогону. Повторна публікація використовує той самий `remoteRunId`,
тому не створює дубля. AC-02 і його кейси збережено як відкладений scope;
історичний FAIL TC-002 від попередньої невірної фікстури не є висновком
про стан «Неметалів». Цей кейс із виправленою фікстурою у фінальному
прогоні не виконувався.

Після імпорту окремо перечитано вимоги й кожний із чотирьох кейсів:
документація збігається, AC-зв'язки й automation ID правильні,
`automation=true`, `executionStatus=PASS` в обох TCM.
[Production — фінальний readback](prod-final-readback.json),
[stage — фінальний readback](stage-final-readback.json).

# LOCATION P — ізоляція ресурсної історії, dev

Дата: 29.10.2026, Europe/Kyiv. **Роботу агента завершено в погодженому scope. Продукт: початковий дефект на поточному dev не відтворено.**

Фінальний прогін `history-location-dev-20261029-03`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0, cleanup — PASS. Framework `history-location-framework-20261029-03`: **145 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`.

Збережено [TestNG ERP](history-location-dev-20261029-03-testng.xml), [результати й cleanup](history-location-dev-20261029-03-results.json), [індекс доказів Allure](history-location-dev-20261029-03-evidence.md), [TestNG framework](history-location-framework-20261029-03-testng.xml) та [framework summary](framework-final-summary.json).

ERP endpoint: `https://dev.cukerochka.sbs/server`; UI: `https://dev.cukerochka.sbs`.
Production TCM означає лише сховище тестових вимог і результатів; ERP тестується на dev.

## Покриття та результати

- `REQ-OPER-HIST-TABS / AC-09 → TC-HIST-TABS-UI-020 → OperationHistoryTabsAccessUiTest#parentLocationGrantDoesNotLeakUngrantedChildren`: **PASS**. Рівно п’ять LOCATION P grants без ролей, effective P=true/A/B/C=false. Порожня P: JSON, таблиця й картка без A/B. Прямі A/B і P+A: 403. Після власного отримання P=7: лише P=7, без дітей. ADMIN є позитивним контролем 2 отримань A/B по 3. [Фактичні запити/відповіді](final-location-observations.json), скріншоти нижче.
- `AC-09 → TC-HIST-TABS-UI-019 → subtreeGrantsIncludeChildrenButExcludeForeignLocation`: **PASS**. SUBTREE P дозволяє A/B і виключає C, API та реальні UI workspace transitions. Докази: TestNG 019 і відповідний розділ індексу Allure.
- `AC-10 → TC-HIST-TABS-UI-021 → parentLocationExcelExportDoesNotLeakUngrantedChildren`: **PASS**. LOCATION P Excel зберігає P=7, виключає дітей, перевіряються реальні XLSX API/UI. Докази: TestNG 021, XLSX і розібрані рядки у вкладеннях Allure.
- `AC-11 → TC-HIST-TABS-UI-022 → parentSubtreeExcelExportMatchesHistoryIncludingDescendants`: **PASS**. SUBTREE export P відповідає JSON/UI та явному P/A/B/D, C виключена. Докази: TestNG 022, спільний JSON порівняння та три XLSX у вкладеннях Allure.
- Інші AC табів і equipment export поза scope цього ретесту; їхні попередні результати не замінюються новим PASS.

Гілка AC-09 про прямі ALL-grants (TC018) у цьому ретесті не запускалася: предмет запиту — LOCATION на батькові, близька регресія — SUBTREE й ресурсний Excel. Повна ERP-регресія не запускалася. Неперевірених пунктів основного LOCATION-сценарію немає; це не твердження про повне покриття всього REQ.

## Фактичне відтворення основного сценарію

Власні динамічні P=`6585`, A=`6586`, B=`6587`, стороння C=`6588`. ADMIN бачить через P рівно 2 дочірні отримання: 3+3. Під окремим користувачем без ролей і з рівно п’ятьма LOCATION P grants:

1. `GET resource-operation-history?storageIds=6585&from=2026-10-29&to=2026-10-30` → **200**, `operationHistoryList=[]`, `totalAddedResources=[]`. [JSON](history-location-dev-20261029-03-evidence/30d29ba0-4b94-4702-8f74-196c6fd43b42-attachment.json).
2. Таблиця порожня, картка «Отримано» показує «Немає операцій». [Скріншот порожньої P](history-location-dev-20261029-03-evidence/28251308-8c22-4e2f-bbec-97e67fe4220b-attachment.png).
3. Прямі `storageIds=6586`, `6587` і змішаний `6585,6586` → **403**. Відсутність дозволів на A/B/C підтверджена для кожного з п’яти permission keys.
4. Після власного отримання P=7 запит P → **200**, рівно 1 власна операція і один отриманий ресурс з amount=7; A/B/C виключені. [JSON](history-location-dev-20261029-03-evidence/3da99601-bbbf-4b82-84c0-256b99904c31-attachment.json), [скріншот P=7](history-location-dev-20261029-03-evidence/adcb56b9-269d-48d6-9276-5c5070904f35-attachment.png). UI має рівно один рядок власного ресурсу, одну позицію в картці та значення 7.

Підстав для нового продуктового баг-тікета в перевіреному scope немає. Історичний дефект і проміжні технічні збої збережені окремо нижче.

Перегони не є ризиком цього дефекту: предмет — read-only авторизація й агрегація історії. Підготовка отримань послідовна; інваріант конкурентної зміни залишків не змінюється.

## Ревізії SUT

- `tk`: гілка `codex/planerka`, прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; fetch origin успішний, `origin/develop=b5aa68e3d9407377750db914e78c6d7af2141a2a`, локальна develop відстає на 16 комітів, власних комітів develop немає. Checkout/merge пропущені через локальні tracked та untracked зміни. Свіжість прочитаного коду не підтверджена.
- `tk-ui`: гілка `codex/planerka`, прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; fetch origin не пройшов — неможливо під’єднатися до gitlab.com:443. Збережений `origin/develop=89b17bb131ee24e541f16bdce28b14fba76e9e3c`; робоче дерево має локальні зміни. Checkout/merge не виконано. Свіжість remote і локального коду не підтверджена.
- Продуктові файли не редагувалися. Локальна ревізія не доводить ревізію dev deployment.

## Технічні докази реалізації

У старому dirty checkout `StatisticsController#search` перевіряє права на `request.storageIds`, після чого `ResourceOperationHistoryFacade#search` додає `storageService.getAllChildren(storageIds)` до тих самих ID для рядків і обох агрегацій. У цій ревізії facade немає фільтрації expanded IDs за effective permissions. Це пояснює історичну реалізацію; висновок про поточний dev ґрунтується на фактичному прогоні, а не цьому checkout.

Після успішного fetch додатково прочитано **без checkout** файли зі свіжої backend-ревізії `b5aa68e3d9407377750db914e78c6d7af2141a2a` через `git show`. Там `ResourceOperationHistoryFacade#search` уже використовує `securityFacade.augmentStoragesWithHierarchy(request.getStorageIds(), INVENTORY_HISTORY_READ)`. `SecurityFacade` розширює ієрархію та залишає лише `scope.all() || scope.storageIds().contains(locationId)`. У git history facade є коміт `bee70e71` — `CPMA-1067: get history of operations within granted storages`. Отже, старий dirty checkout і поточний отриманий develop мають різну реалізацію. Dev runtime перевіряється окремо; точний SHA deployment не встановлювався.

UI надсилає `storageIds`, `from`, `to`, опціонально пошук/категорії; `Отримано` відображає `totalAddedResources`. Дати передаються як у клієнті; endpoint береться з `ApiEndpointDefinition`.

## Виконання, cleanup та TCM

Фінальні записи: [production run 300](http://tcm.lab/test-runs/300), [local run 361](http://localhost:18100/test-runs/361). Обидва **COMPLETED**, environment=`dev`, рівно 4 PASS, matched=4, unmatched/outOfScope порожні. Після імпорту повторно прочитано прогони й кейси; TC020 має PASS, automation=true та незмінний UI automation ID. Докази: [prod readback](history-location-dev-20261029-03-prod-readback.json), [local run readback](history-location-dev-20261029-03-local-run.json), [local final readback](final-local-readback.json).

Вимоги/AC: [production feature 183](http://tcm.lab/projects/1?feature=183), [local feature 178](http://localhost:18100/projects/1?feature=178). Оновлений кейс: [production TC020](http://tcm.lab/test-cases/2187), [local TC020](http://localhost:18100/test-cases/2096). Однакову документацію й AC-09 перевірено в обох TCM; нових дублів REQ/AC/TC не створено, історичні прогони не змінені.

**Cleanup фінального прогону підтверджено:** `cleanupAccessData=PASS`, `globalTeardown=PASS`, configuration failures немає. Вимкнені лише створені користувачі, їхні active grants порожні; власні незалежні отримання видалені, складські рядки прибрані, ресурси й локації inactive за повторним GET. Cleanup обох fixtures відпрацьовує й після FAIL. Suite orphan sweep вимкнений, сторонні дані не прибиралися.

Зміни: розширено існуючий TC020 ізольованими даними, порожньою P та P=7; додано селектор ресурсної картки, адресний TCM/evidence script і TC020 до підтримуваного resource suite. Runnable клас уже був у regression/ui. Очікування доступу не послаблено. Python scripts пройшли `py_compile`.

## Історія виконань і технічних виправлень

Підтримуваний `operation-history-resource-export` включає 019–022; клас уже зареєстрований у `ui` та `regression`. Framework suite включає `RegressionSuiteCompletenessTest`.

Перші sandbox-прогони збережені окремо:

- `history-location-dev-20261029-01`: **0 PASS / 0 FAIL / 4 SKIP**, configuration failure `baseTestClassSetup`: browser `ERR_NAME_NOT_RESOLVED` для dev login. До створення даних не дійшло, teardown/cleanup PASS. Це інфраструктурне блокування, не перевірка дефекту.
- `history-location-framework-20261029-01`: **128 PASS / 0 FAIL / 17 SKIP**, 2 configuration failures локальних HTTP servers: `Unable to establish loopback connection`. `RegressionSuiteCompletenessTest` PASS. Повторення з дозволеним loopback потрібне для 17 невиконаних перевірок.
- ERP SKIP синхронізовані та перечитані: [prod run 296](http://tcm.lab/test-runs/296), [local run 357](http://localhost:18100/test-runs/357), обидва COMPLETED/dev і рівно 4 SKIPPED. Причина та фактичний TestNG збережені в `history-location-dev-20261029-01-results.json` і `history-location-dev-20261029-01-testng.xml`.
- Повторні прогони `history-location-dev-20261029-02` та `history-location-framework-20261029-02` запущені з мережевим доступом; результати очікуються.

Прогін 02 завершено:

- Framework: **145 PASS / 0 FAIL / 0 SKIP**, configuration failures відсутні; `RegressionSuiteCompletenessTest` PASS. TestNG і summary збережені.
- ERP: **3 PASS / 1 FAIL / 0 SKIP**, configuration failures відсутні, `cleanupAccessData` і `globalTeardown` PASS. 019/021/022 PASS. 020 зупинився через помилку тестового `Network` listener: Chromium видалив тіло попередньої відповіді при reload (`Network.getResponseBody: No resource with given identifier found`). Це помилка тесту, не доказ витоку. До reload API/таблиця/картка P були порожні; screenshot і JSON збережено.
- Listener тепер відписується до навігації; бізнес-assert ізоляції не послаблено. Додано точний UI assert 7 одиниць у власній картці P. Повторюються підтримуваний ERP suite та framework у нових каталогах 03; результати 02 не перезаписуються.
- Історичні результати 02 синхронізовано: [prod run 298](http://tcm.lab/test-runs/298), [local run 359](http://localhost:18100/test-runs/359), COMPLETED/dev, 3 PASS і 1 FAIL із причиною Playwright.
- Перша build-спроба 03 виявила помилку області видимості локальної змінної `history` після винесення reload за межі listener. Виправлено в тесті; до виконання ERP/framework тестів ця спроба не дійшла, TCM-прогін для неї не вигадувався. Build logs збережено як `dev-03-compilation-failure.log` і `framework-03-compilation-failure.log`; повторний build використовує той самий run ID, оскільки тестового виконання ще не було.

Prod TCM `http://tcm.lab`, project 1: знайдені наявні feature DB 183, AC-09 DB 893, TC020 DB 2187; AC і кейс уточнені без створення дублів. Local TCM використовує явний `http://localhost:18100`, оскільки MCP tcm-ai налаштований на інший порт 8100.

Вимоги, AC-09, кейс і документацію в обох TCM повторно прочитано; automation=true та стабільний UI automation ID збережені. Local: feature DB 178, AC DB 853, case DB 2096. Докази: `prod-requirements-readback.json`, `local-readback.json`, `local-sync.json`.

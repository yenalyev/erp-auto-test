# Глобальні плани — покращення: dev, 28.10.2026

> **Уточнення очікувань від 28.10.2026:** користувач скасував очікування фактичної аналітики за майбутні дати. Для майбутніх планів очікується останній завершений місяць від дати перегляду: на 28.10.2026 — вересень 2026. Висновок GP-PREV-001 нижче **відкликано як помилку попередніх очікувань**, а не підтверджений дефект продукту. Старі результати r1–r3 збережені як історія попереднього контракту; новий прогін і висновок наведено у [звіті корекції](gp-improvements-expectations-correction.md).

Історичний прогін `gp-improvements-20261028-r3` за попередніми очікуваннями: **3 PASS / 2 FAIL / 0 SKIP**, configuration/cleanup failures **0**. Обидва календарні FAIL спричинені скасованим очікуванням фактичних даних за майбутні місяці та не підтверджують дефект продукту. Framework того виконання: **142 PASS / 0 FAIL / 0 SKIP**.

Нижче збережено фактичні докази попередніх запусків для відтворюваності. Первинний висновок «виявлено календарний дефект» відкликано. Поточний контракт, ретест і оцінка продукту наведені у [звіті корекції](gp-improvements-expectations-correction.md). Основний API/UI-flow пункту 4 у r3 пройшов; межі покриття наведено нижче.

## Середовище й ревізії

- ERP UI `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`: адреси підтверджені конфігурацією та реальними запитами. Production ERP не тестувався.
- Контракт: [REQ-GP-IMPROVEMENTS](../../REQ-GP-IMPROVEMENTS.md). Закреслені пункти 1–2 виключені з нових AC за запитом користувача.
- `tk`: checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; успішний fetch, `origin/develop=914e2653ed026e9c3df76b76a6435b14d7c7ab27`. Локальна develop позаду на 5 комітів, без власних комітів поза remote. Дерево не чисте, тому checkout/merge не виконувалися. Контракт прочитано також безпосередньо з fetched origin/develop.
- `tk-ui`: checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; успішний fetch, `origin/develop=53642b685a849816b00c1b8539847cea1fc3da09`. Локальна develop позаду на 5 комітів, без власних комітів поза remote. Дерево не чисте, checkout/merge не виконувалися. Нові UI-дії та календарний розрахунок прочитано з fetched origin/develop.
- Код продукту не редагувався, наявні зміни користувача збережені. SHA розгорнутого dev окремо не ідентифікований; висновки спираються на реальні UI/API відповіді.

## AC → TC → автотест → результат і доказ

- `REQ-GLOBAL-PLAN / AC-GP-18 → TC-GP-PREV-UI-001 → GlobalPlanImprovementsUiTest#octoberPlanViewLoadsSeptemberOfPlanYear`: **FAIL**. Для 10/2028 очікувався 01–30.09.2028, фактичний GET містить 01–30.09.2026. ID виробу правильний; три нульові метрики відповідають фактичній відповіді. [HTTP](gp-improvements-20261028-r3-evidence/TC-GP-PREV-UI-001-request-1.md), [скріншот](gp-improvements-20261028-r3-evidence/TC-GP-PREV-UI-001-0.png).
- `REQ-GLOBAL-PLAN / AC-GP-18 → TC-GP-PREV-UI-002 → GlobalPlanImprovementsUiTest#januaryPlanViewLoadsDecemberOfPreviousYear`: **FAIL**. Для 01/2028 очікувався 01–31.12.2027, отримано 01–30.09.2026. [HTTP](gp-improvements-20261028-r3-evidence/TC-GP-PREV-UI-002-request-1.md), [скріншот](gp-improvements-20261028-r3-evidence/TC-GP-PREV-UI-002-0.png).
- `REQ-PLN-002 / AC-02, вибір продукції → TC-PLN-SELECT-API-001 → PlanProductSelectionApiTest#oneMultipleAndClearedSelectionRecalculateWithoutChangingPlans`: **PASS**. Усі → A → A+B → усі → C: спільна потреба **46→20→32→46→14**, окремий компонент B=20 лише з B. Джерела A+B не містять C. Два плани після повторного GET незмінні; контрольна локація має свою потребу 200. [TestNG](gp-improvements-20261028-r3-evidence/testng-results.xml).
- `REQ-PLN-002 / AC-02 та право читання → TC-PLN-SELECT-API-002 → PlanProductSelectionApiTest#nonProductSelectionIsEmptyAndLocationPermissionIsRequired`: **PASS**. Сировина як вибраний виріб дає порожню потребу. Створений користувач має права лише на контрольну локацію: там HTTP 200/потреба 200, на основній HTTP 403; ADMIN знову отримує A=20. Плани незмінні. [TestNG](gp-improvements-20261028-r3-evidence/testng-results.xml).
- `REQ-PLN-002 / AC-02, вибір продукції → TC-PLN-SELECT-UI-001 → GlobalPlanImprovementsUiTest#userSelectsOneThenMultipleProductsAndResetsCalculation`: **PASS**. Реальні чекбокс A у Виконанні → потреби для обраних → додати B у мультивиборі → Скинути. UI **20→32→46**; другий компонент 20 лише з B. POST містить A, потім A+B. [POST A](gp-improvements-20261028-r3-evidence/TC-PLN-SELECT-UI-001-request-0.md), [POST A+B](gp-improvements-20261028-r3-evidence/TC-PLN-SELECT-UI-001-request-2.md), [A+B](gp-improvements-20261028-r3-evidence/TC-PLN-SELECT-UI-001-3.png), [скидання](gp-improvements-20261028-r3-evidence/TC-PLN-SELECT-UI-001-4.png).

## Історичний висновок GP-PREV-001 — відкликано

**Перегляд глобального плану показує аналітику за попередній місяць поточної дати замість періоду плану.**

Кроки: на dev відкрити `/global-plans/{id}/view` для плану 10/2028; переглянути аналітику та фактичний GET `analytics/plan/rows`. Повторити для 01/2028.

Expected: вересень 2028 і грудень 2027 відповідно. Actual на 28.10.2026: обидва запити містять `fromDate=2026-09-01&toDate=2026-09-30`. Вплив: користувач бачить історію іншого періоду й може спиратися на неї під час планування.

Прочитаний frontend-код `tk-ui/src/pages/global-plans/useGlobalPlanWizard.ts:147`, `monthsBack(insightsMonths)` без month/year плану, відповідає уточненому користувачем правилу для майбутніх планів. Попередні assertions очікували майбутні фактичні періоди помилково; вони замінені на останній завершений місяць від дати перегляду. SUT не змінювався, зовнішні issues не створювалися.

## Прогони та тестовий код

- `r1`: 2 PASS / 3 FAIL / 0 SKIP і 2 configuration failures перевірки cleanup. Помилка тесту: пошук нового архівованого ресурсу лише на першій сторінці з 500 записів без фільтра. DELETE були успішними; точний GET пізніше підтвердив архівацію. UI-сценарій також натискав Escape після вибору B і отримав скидання/таймаут. У наступних прогонах основний flow закриває popup кліком поза полем; семантика Escape не оголошувалася погодженим AC або окремим доведеним дефектом.
- `r2`: 3 PASS / 2 FAIL / 0 SKIP, configuration failures 0. Після цього рольовий сценарій прив’язано до вже створеної контрольної локації, без додаткової runtime-локації.
- **r3**: фінальний код, 3 PASS / 2 FAIL / 0 SKIP, configuration failures 0. [Результати](gp-improvements-20261028-r3-results.json), [TestNG](gp-improvements-20261028-r3-evidence/testng-results.xml).
- Перший framework у sandbox перервано після встановлення причини `Unable to establish loopback connection`: локальні HTTP-сервери тестів не могли працювати. Дозволений повтор — 142 PASS. Після остаточної зміни рольового тесту виконано фінальний framework r3: **142 PASS**, `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Framework TestNG](gp-improvements-framework-testng.xml).
- Python scripts пройшли `py_compile`; `git diff --check` для змінених suites пройдено. Нові класи включені до regression і відповідних domain/UI suites.
- Runner: `scripts/run_global_plan_improvements_dev.ps1 -RunId gp-improvements-20261028-r3`; framework — той самий runner з `-Suite framework` і власним RunId. Окремі каталоги build/Allure/TestNG збережені. TCM/Sheets listeners вимкнено, результати синхронізовано явно.

## Cleanup

r3: 6 власних локацій, 10 ресурсів, 6 техкарт, 4 локальні плани, 2 глобальні плани, 1 користувач. Обидва cleanup hooks — PASS. Глобальні плани після DELETE повертають 404; локальні плани видалені; архівація техкарт підтверджена успішними відповідями; ресурси знайдені у неактивному списку з точним фільтром назви; кожна локація повернула GET 200/active=false; користувач — GET enabled=false.

Для r1/r2 точково архівовано порожні runtime-локації OWNER_2 **5690 і 5704**, підтверджені успішними POST і журналами створення акторів. Перевірено назви, нульові залишки, після архівації active=false. Також повторно прочитано 10 ресурсів і 6 основних локацій r1. [Cleanup readback](gp-improvements-r1-cleanup-readback.md). Невідомі сторонні дані не видалялися.

Автоматична перевірка відхилила ввімкнення загального cleanup sweep як надто широкий крок. Він залишився вимкненим. Виконано вужчу альтернативу: точні підтверджені артефакти попередніх прогонів; фінальний актор використовує контрольну локацію тесту.

## Межі висновку

- Не перевірено первинні ненульові історичні записи виготовлення/видачі/використання. Для ізольованого виробу відповідь порожня: відображення нулів звірене, календарний запит дав FAIL. Це не доказ правильності всіх історичних сум.
- Вибір виробів перевірено за нульових stock і produced. Комбінації вибору з ненульовими залишками та вже виготовленим не перезапускалися. PASS не поширюється на весь великий AC-02.
- Пункти 1–2, повний експорт, інші legacy AC, всі ролі та повна ERP-регресія не перезапускалися. Зачеплена регресія: усі/невибрані вироби, контрольна локація, права, скидання, перехід місяця й року.
- Race-тест для нових AC не потрібен: це читання показників і потреб без зміни запасів, резервування, нумерації або спільного збереженого плану.

## TCM

Визначення й документація оновлені; додано AC-GP-18 без зміни старих AC; 5 кейсів automation=true зі стабільними ID, зв’язками AC та методами. Поля й фінальні результати перевіряються readback. Tokens у звіт не потрапляли. ERP environment усіх прогонів — dev.

- Production вимоги: [REQ-GLOBAL-PLAN](http://tcm.lab/projects/1?feature=68), [REQ-PLN-002](http://tcm.lab/projects/1?feature=107). Local: [REQ-GLOBAL-PLAN](http://localhost:18100/projects/1?feature=68), [REQ-PLN-002](http://localhost:18100/projects/1?feature=107).
- Production кейси: [TC-GP-PREV-UI-001](http://tcm.lab/test-cases/by-test-id/TC-GP-PREV-UI-001), [TC-GP-PREV-UI-002](http://tcm.lab/test-cases/by-test-id/TC-GP-PREV-UI-002), [TC-PLN-SELECT-API-001](http://tcm.lab/test-cases/by-test-id/TC-PLN-SELECT-API-001), [TC-PLN-SELECT-API-002](http://tcm.lab/test-cases/by-test-id/TC-PLN-SELECT-API-002), [TC-PLN-SELECT-UI-001](http://tcm.lab/test-cases/by-test-id/TC-PLN-SELECT-UI-001). DB ID 2272–2276.
- Local кейси: [TC-GP-PREV-UI-001](http://localhost:18100/test-cases/by-test-id/TC-GP-PREV-UI-001), [TC-GP-PREV-UI-002](http://localhost:18100/test-cases/by-test-id/TC-GP-PREV-UI-002), [TC-PLN-SELECT-API-001](http://localhost:18100/test-cases/by-test-id/TC-PLN-SELECT-API-001), [TC-PLN-SELECT-API-002](http://localhost:18100/test-cases/by-test-id/TC-PLN-SELECT-API-002), [TC-PLN-SELECT-UI-001](http://localhost:18100/test-cases/by-test-id/TC-PLN-SELECT-UI-001). DB ID 2181–2185.
- Production r1: [251](http://tcm.lab/test-runs/251), [252](http://tcm.lab/test-runs/252); r2: [253](http://tcm.lab/test-runs/253), [254](http://tcm.lab/test-runs/254). Історію збережено.
- **Production r3**: [258 — 2 FAIL минулого періоду](http://tcm.lab/test-runs/258), [259 — 3 PASS вибору виробів](http://tcm.lab/test-runs/259).
- Local r1: [311](http://localhost:18100/test-runs/311), [312](http://localhost:18100/test-runs/312); r2: [313](http://localhost:18100/test-runs/313), [314](http://localhost:18100/test-runs/314). **Local r3**: [319 — 2 FAIL](http://localhost:18100/test-runs/319), [320 — 3 PASS](http://localhost:18100/test-runs/320). Усі результати й latest статуси п’яти кейсів перевірені повторним GET в обох TCM.
- MCP tcm-ai фактично адресує порт 8100, тому local синхронізовано явно через API http://localhost:18100. Production використовує лише tcm-ai-prod.
- Payload: `gp-improvements-tcm-payload.json`; definitions/readback: `gp-improvements-tcm-local-sync.json`, `gp-improvements-tcm-prod-sync.json`; кожний прогін має окремий `*-results.json` і `*-tcm-local-runs.json`. Стабільні remoteRunId запобігають дублюванню того самого виконання.


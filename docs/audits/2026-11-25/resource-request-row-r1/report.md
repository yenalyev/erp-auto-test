# Запити на ресурси — клікабельний рядок

Дата: 25.11.2026, Europe/Kyiv. ERP: [dev](https://dev.cukerochka.sbs/resource-requests).
Scope: лише правка «весь рядок клікабельний — відкриває перегляд» у списку запитів на ресурси.
Статус роботи агента: **завершено в погодженому scope**. Статус продукту в scope AC-11: **PASS**, дефектів не виявлено. Браузерний прогін, cleanup та синхронізацію двох TCM підтверджено.

## Контракт та реалізація тестів

- [Вимога і план покриття](../../../REQ-RESOURCE-REQUEST-ROW.md); батьківська REQ-ENTITY-CHANGE, додатковий AC-11.
- [Автотест](../../../../src/test/java/com/erp/tests/ui/ResourceRequestRowUiTest.java), [Page Object](../../../../src/main/java/com/erp/pages/ResourceRequestListPage.java).
- Виконуваний клас доданий до підтримуваного `entity-change-requests.xml` та `regression.xml`.
- Група `resource-request-row` об’єднує нові тести та чинний `EntityChangeRequestUiTest#resourceComparisonAndRejection`.
- Реальні кліки Playwright: вміст усіх 7/8 комірок, padding першої комірки, комірки ресурсу та останньої. Після кожного кліку перевіряються GET саме потрібного ID, URL та вміст перегляду; виконується повернення до списку.
- До/після навігації порівнюються повні API snapshots запиту та ресурсу; контрольний ресурс залишається незмінним.

## Результати й докази

Прогін: `resource-request-row-dev-20261125-r2`: **7 PASS, 0 FAIL, 0 SKIP**, configuration failures/skips **0**. З них 6 виконань нового покриття AC-11 та 1 суміжна UI-регресія.
Allure: **7 passed**, 72 скріншоти. Звірено TestNG/Allure й наявність кожного PNG; один перегляд CANCELLED додатково візуально перевірено: правильний №28, статус, власна локація та запропоновані зміни.
Framework suite: **159 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` — **PASS**.

- AC-11 → **TC-ECR-RES-UI-002** → `resourceOpenRequestWholeRowOpensDetails(false/true)` → **2 PASS**. CREATE/UPDATE, усі 7 комірок і три позиції padding, правильний ID та незмінність даних.
- AC-11 → **TC-ECR-RES-UI-003** → `resourceClosedRequestWholeRowOpensDetails(CANCELLED/REJECTED/APPLIED)` → **3 PASS**. Усі 8 комірок, включно з рішенням, три позиції padding, правильний ID та незмінність даних.
- AC-11 → **TC-ECR-RES-UI-004** → `resourceRowSelectsCorrectRequestAndLinkStillWorks` → **1 PASS**. Два сусідні запити CREATE/UPDATE; три переходи поза посиланням, окремий перехід через посилання назви; snapshots обох запитів незмінні.
- Суміжна регресія → **TC-ECR-RES-UI-001** → `resourceComparisonAndRejection` → **1 PASS**. Порівняння, причина відмови, повторний GET і незмінність сусіднього ресурсу.

Разом нові тести виконали **57 переходів через рядок/посилання**. Це покриття AC-11 для перевірених типів, статусів та desktop/ADMIN; повне покриття батьківської REQ-ENTITY-CHANGE не заявляється.

[Індекс сценаріїв, скріншотів та cleanup](evidence-index.md), [TestNG UI](resource-request-row-dev-20261125-r2/surefire-reports/testng-results.xml), [TestNG framework](framework/surefire-reports/testng-results.xml), [фактичні результати для TCM](resource-request-row-dev-20261125-r2-actual-results.md).

## Підготовка та збірка

Обидва Forgejo fetch успішні. Робочі дерева SUT брудні, тому checkout/merge не виконувалися; продуктові файли не редагувалися. URL, гілки, SHA та фактично прочитані ревізії — [source-revisions.md](source-revisions.md).

Перший загальний `mvn test` зупинився до тестів: `OrderFiltersTest` іншої одночасної роботи посилався на ще не скомпільовані `OrderFiltersFixture` / `OrderFiltersPage`. Їхні файли з’явилися після початку main compilation. Цей запуск не є FAIL продукту і не публікувався як тестовий прогін.

Main-класи зібрано Maven; для незалежного виконання явно скомпільовано актуальні базові класи, новий UI-тест, поточну UI/API domain-групу і всі класи підтримуваного framework suite через `javac --release 21` із dependency classpath цього проєкту. Проміжні помилки пошуку test listener та implicit Lombok processing усунені явним sourcepath/списком базових класів; кінцеві компіляції — exit 0. Тестові asserts не змінювалися заради PASS.

Обидва фактичні запуски виконано через `mvn surefire:test` з підтримуваними suite XML; одноразові XML не створювалися. UI: `-Denv=dev -Dsuite=entity-change-requests -Dgroups=resource-request-row -Dtcm.enabled=false -Duse.database=false -Dsuite.artifact.sweep=false`; framework: `-Dsuite=framework -Dtcm.enabled=false`. Reports та Allure направлено у відокремлені директорії цього аудиту. Listener публікації вимкнений для подальшого контрольованого імпорту фактичних результатів у два TCM.

У поточному прогоні частина Allure step placeholders не розгортається через відсутність `-parameters` у першій цільовій компіляції. Точні ID/індекси комірок є в явних назвах скріншотів та тестових параметрах; asserts виконуються. Page Object додатково зібрано з `-parameters` у main output для наступних запусків.

## Межі покриття

Перегони не потрібні: предмет правки — read-only навігація, яка не змінює спільний бізнес-стан. Підготовка фінальних статусів виконується послідовно через API лише для власних даних.
Роль прогону — ADMIN. Зміни дозволів не заявлені; повна матриця RBAC, mobile, keyboard navigation та AC-01…10 батьківської фічі не є предметом цього вузького прогону.

## Cleanup

`EntityChangeRequestFixture` створює власні батьківську і дочірню локації та каталог під ADMIN, без конфігураційних ID локацій. `@AfterMethod(alwaysRun=true)` скасовує власні NEW-запити, архівує власні ресурси й локації та перевіряє результат повторним GET. Усі **7 cleanup — PASS**; teardown suite — PASS. Для 7 сценаріїв створено та прибрано 14 власних локацій і 14 власних ресурсів; усі власні запити завершені або скасовані. Загальний sweep вимкнено, щоб cleanup обмежувався даними цього прогону.

## TCM

AC-11 та три runnable кейси TC-ECR-RES-UI-002…004 синхронізовано й перевірено повторним GET:

- Production: [вимога та AC](http://tcm.local/projects/1?feature=196); [TC-002](http://tcm.local/test-cases/2550), [TC-003](http://tcm.local/test-cases/2551), [TC-004](http://tcm.local/test-cases/2552); [readback](production-contract-readback.md).
- Stage: [вимога та AC](http://localhost:18100/projects/1?feature=193); [TC-002](http://localhost:18100/test-cases/2480), [TC-003](http://localhost:18100/test-cases/2481), [TC-004](http://localhost:18100/test-cases/2482); [readback](stage-contract-readback.md).

Фактичні результати імпортовано в окремі нові прогони; історію попередніх перевірок збережено:

- Production: [прогін 386](http://tcm.local/test-runs/386), [readback прогону і статусів кейсів](resource-request-row-dev-20261125-r2-production-run-readback.md).
- Stage: [прогін 479](http://localhost:18100/test-runs/479), [readback прогону і статусів кейсів](resource-request-row-dev-20261125-r2-stage-run-readback.md).

У кожному прогоні **4/4 TCM-кейси PASS**, що агрегують **7/7 фактичних UI-виконань**. `environment=dev`, unmatched/out-of-scope=0; прогін і executionStatus кожного кейса повторно прочитано й звірено. Чинні AC-01…10 та історичні результати інших кейсів не переписувалися.

Початкові `production-blocked.md` / `stage-blocked.md` описують лише першу мережеву спробу всередині sandbox. Доступ після дозволеного повтору успішний; ці записи не є чинним блокуванням.

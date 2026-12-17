# Різна вага техкарти з багатьма виходами

26.11.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. [Контракт і покриття](../../../TECH-MAP-MULTI-OUTPUT-WEIGHT.md).

## Уточнення користувача

Межі виходу задають вагу однієї штуки. Для 3 шт по 600–660 г сумарний діапазон 1800–1980 г, середня вага одиниці 630 г. При множині виходів кількість кожного враховується окремо. Округлення дробової ваги одиниці, одна заповнена межа, змішані порожні межі не визначені й не оголошуються перевіреними.

## Ревізії джерел

- Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево містить сторонні зміни. `git fetch forgejo` успішний; отримано `forgejo/develop` = `0763440acbf03bcb6bc988c830c1de65ef1b353d`. Локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, локальних комітів поза Forgejo develop — 0. Через брудне дерево checkout/merge не виконувалися; прочитано отриманий ref через `git show` / `git grep`.
- Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево містить сторонні зміни. `git fetch forgejo` успішний; отримано `forgejo/develop` = `65da4dc14c5919ae3c37509d867201c6170a92cc`. Локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`, локальних комітів поза Forgejo develop — 0. Checkout/merge не виконувалися; прочитано отриманий ref.

SHA коду джерел не підтверджує SHA dev deployment; висновки про dev спираються на фактичні API/UI результати.

## Перевірки тестового коду

Повний `mvn -o test -Denv=dev -Dsuite=framework` заблокований п'ятьма помилками компіляції в сторонньому `ProductionBatchRecipeConsistencyUiTest` (`outputId`, `waitForIndexedBatch`, `saveProduction`). Його код не змінювався. [Лог](framework.log).

Усі main-класи скомпілювалися. Для виконання скопійовано їх до `target/multi-output-weight-r1/build/classes`; явно скомпільовано всі класи підтримуваного `framework.xml`, базові класи тестів та обидва класи фічі з Lombok до ізольованого `test-classes`. Вибіркова компіляція успішна. [javac](selected-javac.log).

Знайдено й виправлено дефект тестового helper `DtoMapper`: snapshot редагування втрачав `weightSpec` входів, виходів та альтернатив. Поля тепер копіюються незалежними об'єктами; додано framework-перевірку збереження snapshot. SUT не змінювався.

Підтримувані `framework` і `tech-map-multi-output` запущено через `mvn -o surefire:test` з ізольованими класами. Для фічі вимкнено JDBC/SSH, спільний sweep та listener-публікацію; результати синхронізуються окремо. Нових runnable класів немає; обидва наявні класи включені в domain та master regression suites.

## Фактичні результати

Основний прогін `multi-output-weight-dev-20261126-r1`: **25 тестів, 21 PASS, 4 FAIL, 0 SKIP, 0 configuration failures**. API: 14 PASS / 2 FAIL. UI: 7 PASS / 2 FAIL. Три падіння (`API-015`, `API-016`, `UI-009`) підтверджують два дефекти продукту. `UI-004` перервано `SSLHandshakeException: Remote host terminated the handshake` під час контрольного GET inventory (`TechMapMultiOutputUiTest:269`), до нового списання.

Окремий одноразовий ретест `multi-output-weight-dev-20261126-ui004-r2`: **1 PASS, 0 FAIL, 0 SKIP, 0 configuration failures**, cleanup успішний. Підсумок за 25 унікальними сценаріями після ретесту: **22 PASS, 3 FAIL**. Початковий FAIL не стирався й не підмінявся. [Ретест](ui004-retest-results.md), [XML](ui004-retest-testng-results.xml), [лог](ui004-retest.log).

Фінальна перевірка framework: **160 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest` і snapshot ваги PASS. Перша перевірка нового snapshot-тесту виявила відсутній Java time module у локальному ObjectMapper; виправлено реєстрацією module, повторний весь framework suite зелений.

[Фактичні результати фічі](feature-results.md), [TestNG XML](feature-testng-results.xml), [framework](framework-results.md), [framework XML](framework-testng-results.xml).

## Покриття критеріїв

- AC-13 → API-012, UI-008 → PASS: десять різних дробових меж, збереження/GET, перестановка, редагування та форма.
- AC-14 → API-013, UI-008 → PASS для норм 1: точні границі та відхилення на 0.01 г, помилка десятого рядка, POST/PUT, незмінність стану після відмови. Для норм понад 1 правило порушено в AC-16.
- AC-15 → API-014 → PASS: три запуски, десять окремих партій і UUID, по три одиниці кожного ресурсу, raw −3, відновлення запасів після DELETE; власна вага кожного ресурсу в каталозі та двох inventory endpoints.
- AC-16 та REQ-RES-WEIGHT AC-06 → API-015, API-016, UI-009 → FAIL: вага однієї штуки та норми понад 1.
- Суміжна регресія базових AC-01–07, AC-09–11 виконана у підтримуваному suite; одиничне TLS-падіння UI-004 винесено в ретест. Конкурентний кейс API-005 PASS для двох виходів (сумісні та конфліктні запити), клієнтське перекриття зафіксовано. Перекриття транзакцій БД та конкуренція саме десяти виходів не доведені.
- AC-08 (плани, відстеження, переміщення) та AC-12 (одновихідна регресія) не входили до цього фокусу різної ваги й не перезапускалися. Повна ERP-регресія не запускалася. Не перевірені норми 0/дробові понад наявну базову валідацію, понад 10 виходів, округлення дробового середнього та змішані порожні межі.

## Cleanup

Усі **25** fixture cleanup основного прогону та **1** cleanup ретесту завершилися з `failures=[]`; усі configuration methods PASS. Виробництво та отримання видалені; власні карти, ресурси й локації деактивовані з повторними GET. Масовий sweep був вимкнений; сторонні ID не прибиралися. [Перевірка](cleanup.md).

## Дефект 1: баланс ваги не враховує кількість виходів

Вплив: валідна техкарта з кількома виробами кожного виходу не зберігається. API-015 відтворив на dev.

1. Створити десять вихідних ресурсів, задати норми 1..10.
2. Для виходу i задати min=`100*i+0.25`, max=`100*i+1.75` г на одну штуку.
3. Задати вагу входу 38555 г та зберегти PRODUCTION карту.

Expected: HTTP 200; сумарні межі з урахуванням норм 38513.75–38596.25 г, вхід усередині діапазону.

Actual: HTTP 400. Сервер порівнює 38555 г з максимальною вагою 5517.5 г — сумою меж без множення норм.

Причина в отриманому backend коді: `TechnologicalMapValidator.validateInputWeightWithinOutputLimits` підсумовує `minWeight/maxWeight` без `amount`. Frontend `validateWeightWithinLimits` і `computeWeightTotals` застосовують таку саму формулу.

UI-009 також FAIL: на карті з десятьма виходами по 3 шт і межами 600–660 г на штуку вхід 18900 г викликає повідомлення «Вага всіх компонентів вийшла за межі допуску ваги готового виробу на: +12300 г». Expected: помилки немає, оскільки 18900 належить 18000–19800 г. [Скриншот](screenshots/7fe2c477-03d0-46e2-bfeb-f7f5679d688a-attachment.png), [усі ключові екрани](screenshots.md).

## Дефект 2: вага одиниці помилково ділиться на норму виходу

Вплив: вага виробу в каталозі занижена у стільки разів, скільки одиниць задано нормою. API-016 відтворив дев'ять неправильних значень з десяти.

1. Створити десять виходів з нормами i=1..10 та межами `10*i`–`1000*i` г на одну штуку.
2. Вхід 5000 г належить правильному діапазону 3850–385000 г, а також помилковому діапазону 550–55000 г. Це дає змогу зберегти валідну карту та перевірити каталог незалежно від дефекту 1.
3. GET resources з `includeFields=productWeight` для власних ресурсів.

Expected: середні ваги одиниці 505, 1010, 1515, …, 5050 г.

Actual: для всіх десяти ресурсів повертається 505 г. Виходи з нормами 2..10 помилкові.

Причина в отриманому backend коді: `ProductWeight.fromTechMap` ділить середнє min/max на `outputAmount`. Для погодженої ваги однієї штуки таке ділення зайве. На dev це підтверджено каталогом; окреме повторення цих норм у двох inventory endpoints не виконувалося. При нормі 1 обидва inventory endpoints перевірено API-014.

[HTTP запит, відповідь та значення каталогу](defect-evidence.md). Регресійні assert лишаються FAIL на чинній реалізації; продукт не виправлявся.

## TCM

На початку production TCM мав DNS-збій, пізніше доступ відновився. Остаточно вимоги, AC, сім нових кейсів і обидва фактичні прогони синхронізовано та перевірено повторним GET у **production і stage**. Старі MCP endpoints `tcm.lab` та `localhost:8100` не використовувалися; застосовано AI API погоджених адрес.

### production

[REQ-MFG-MULTI-OUTPUT](http://tcm.local/projects/1?feature=202) · [REQ-RES-WEIGHT](http://tcm.local/projects/1?feature=194).

Кейси: [TC-TM-MO-API-012](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-012), [TC-TM-MO-API-013](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-013), [TC-TM-MO-API-014](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-014), [TC-TM-MO-API-015](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-015), [TC-TM-MO-API-016](http://tcm.local/test-cases/by-test-id/TC-TM-MO-API-016), [TC-TM-MO-UI-008](http://tcm.local/test-cases/by-test-id/TC-TM-MO-UI-008), [TC-TM-MO-UI-009](http://tcm.local/test-cases/by-test-id/TC-TM-MO-UI-009).

[Основний прогін 390](http://tcm.local/test-runs/390): 21 PASS, 4 FAIL. [Ретест 391](http://tcm.local/test-runs/391): UI-004 PASS. Усі 25 основних результатів зіставлено; unmatched/outOfScope порожні. Середовище результатів — ERP dev.

### stage

[REQ-MFG-MULTI-OUTPUT](http://localhost:18100/projects/1?feature=200) · [REQ-RES-WEIGHT](http://localhost:18100/projects/1?feature=192).

Кейси: [TC-TM-MO-API-012](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-012), [TC-TM-MO-API-013](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-013), [TC-TM-MO-API-014](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-014), [TC-TM-MO-API-015](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-015), [TC-TM-MO-API-016](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-API-016), [TC-TM-MO-UI-008](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-UI-008), [TC-TM-MO-UI-009](http://localhost:18100/test-cases/by-test-id/TC-TM-MO-UI-009).

[Основний прогін 488](http://localhost:18100/test-runs/488): 21 PASS, 4 FAIL. [Ретест 489](http://localhost:18100/test-runs/489): UI-004 PASS. Усі 25 основних результатів зіставлено; unmatched/outOfScope порожні. Середовище результатів — ERP dev.

[Readback основного прогону](tcm-run.md) · [readback ретесту](tcm-retest.md) · [історія початкового readback](tcm-before.md).

## Статус роботи й продукту

Роботу агента в погодженому фокусі завершено: 7 нових автотестів, 25 сценаріїв та одноразовий TLS-ретест, докази, 160 перевірок framework, cleanup і обидва TCM підтверджено. Стан продукту: **виявлено два дефекти ваги**, AC-16 / REQ-RES-WEIGHT AC-06 не виконані. Правильні FAIL збережені. SUT не змінювався; зовнішні баг-issues не створювалися. Межі неперевіреного наведені в покритті.

# Виробництво — колонка «Локація»: перевірка dev

Дата: 2026-10-28, Europe/Kyiv. Фінальний прогін: `production-location-column-20261028-04`, завершено 14:51 Europe/Kyiv.
Контракт: [REQ-MFG-LOCATION](../../REQ-MFG-LOCATION.md), три пункти запиту користувача.

## Середовище й підготовка

Перевірені конфігураційні адреси: frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`.
ERP production не тестується. Авторизація ADMIN через чинний PlaywrightSessionProvider; Chrome, ізольований BrowserContext.
Нові fixture та UI-клас не використовують OWNER_1, конфігураційні/фіксовані ID робочих, контрольних чи батьківських локацій.

Оновлення SUT за процедурою скіла:

- `tk`: гілка `codex/planerka`; прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; після успішного `git fetch origin` SHA `origin/develop` — `914e2653ed026e9c3df76b76a6435b14d7c7ab27`. Порівняння локальної develop з remote: 0 локальних / 5 remote комітів. Checkout/merge не виконано через численні попередні зміни й untracked файли. Свіжість локального checkout не підтверджена.
- `tk-ui`: гілка `codex/planerka`; прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; після успішного fetch SHA `origin/develop` — `53642b685a849816b00c1b8539847cea1fc3da09`. Develop: 0 локальних / 5 remote комітів. Checkout/merge не виконано через попередні зміни й untracked файли. Свіжість локального checkout не підтверджена.

Прочитаний `ProductionsTable.tsx` містить legacy-заголовок та умову `isAllLocations`, а `PRODUCTION_COLUMNS` — лише shift/notes. Це свідчення локальної реалізації; висновок щодо dev робиться тільки з виконання UI.

## Фактичне покриття AC

До виконання всі три AC були заплановані в цьому звіті. Фінальні результати звірено з TestNG та Allure:

- **AC-01 → TC-PROD-LOC-UI-001 → `ProductionLocationColumnUiTest#locationHeaderAndCellsUseAgreedName` → PASS.** Один точний заголовок «Локація», стара назва відсутня; обидві клітинки дорівнюють storage.name. Повторний GET обох записів незмінний. [Скріншот](production-location-column-final-evidence/all-locations.png).
- **AC-02 → TC-PROD-LOC-UI-002 → `locationRemainsVisibleAcrossSidebarScopes` → PASS.** Реальні UI-переходи all → parent → A → B → all; колонка видима на кожному кроці, у parent/all обидва власні записи, у A/B лише свій. Правильні клітинки та повторний GET. [Parent](production-location-column-final-evidence/parent-location.png), [child](production-location-column-final-evidence/child-location.png).
- **AC-03 → TC-PROD-LOC-UI-003 → `userCanHideAndRestoreLocation` → 3 PASS: all/parent/child.** Меню містить «Локація»; hide/show працює, інші колонки й власні рядки збережені. Явний вибір переживає reload та зміну sidebar; після навігації продукт повторно фільтрується за маркером, збереження продуктового фільтра не вимагається. Повторний GET записів незмінний. [Приховано](production-location-column-final-evidence/location-hidden.png), [повернуто після reload](production-location-column-final-evidence/location-restored.png).
- **Суміжна регресія → TC-PROD-LOC-UI-004 → `otherColumnTogglePreservesRowsAndLocation` → PASS.** Перемикання «Примітки» змінює лише цю колонку; локація, інші заголовки, точні власні рядки та обидва API-записи незмінні.

Усі **3/3 AC перевірені в зазначеному scope**. Фінальні результати: **6 PASS / 0 FAIL / 0 SKIP**, configuration failures — **0**. TCM агрегує три інвокації TC-003 в один кейс, тому в кожному фінальному TCM-прогоні **4 PASS-кейси**.

Ризику перегонів у перевірюваній дії немає: відображення колонки є локальною настройкою. Повна ERP-регресія та API RBAC не запускались: фіча не змінює дозволи чи бізнес-операції. Перевірено ADMIN. Empty state без таблиці, експорт, журнал розбору, мобільний redesign та інші ролі поза погодженим scope; PASS не поширюється на них.

## Перевірки тестового коду

Новий клас зареєстрований у підтримуваних `production-location-columns`, `production`, `ui`, `regression` suites.
Фінальний код скомпільовано Java 21. Framework suite на тому самому скомпільованому коді: **142 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.

[Фінальний TestNG](production-location-column-final-testng.xml), [framework TestNG](production-location-column-framework-testng.xml), [усі шість інвокацій](production-location-column-final-invocations.json), [payload фінального TCM-прогону](production-location-column-final-results.json), [Allure JSON та PNG](production-location-column-final-evidence/).

Команда фічі: `mvn test -Denv=dev -Dsuite=production-location-columns -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`. Кожна спроба має окремі Allure-артефакти. Встановлений test.output.directory ізольовує build. TCM listener вимкнений; публікація виконана після перевірки фактичних результатів.

Framework: `mvn surefire:test -Dsuite=framework -Dtest.output.directory=target/production-location-framework-network -Dtcm.enabled=false -Dgoogle.sheets.enabled=false` — свіжі classes/test-classes скопійовані з фінального build без зміни байткоду; фаза compile вже виконана фічевим запуском.

## Історія діагностики

- Спроба 01: **0 PASS, 0 product FAIL, 6 SKIP**, один configuration failure до створення fixture — DNS у мережевому sandbox. Повтор поза sandbox підтвердив доступ до dev. [TestNG/Allure](production-location-column-attempt01/).
- Спроба 02: **6 broken UI-інвокацій**, один cleanup configuration failure. Причина UI — надто точний accessible-name selector sortable-заголовка. Селектор виправлений; це помилка автотесту, не доведений дефект ERP. [Інвокації](production-location-column-attempt02-invocations.json), [TestNG/Allure](production-location-column-attempt02/).
- Спроба 03: **2 PASS, 4 broken UI-інвокації**, один cleanup configuration failure. Parent без PRODUCE спричиняв штатний перехід на доступну сторінку; product search скидається при reload. Виправлено fixture parent та повторне застосування продуктового фільтра. [Інвокації](production-location-column-attempt03-invocations.json), [TestNG/Allure](production-location-column-attempt03/).
- Спроба 04: перед виконанням виправлено compile-помилку перевірки archived tech map через відсутнє поле DTO; архівація тепер перевіряється активним списком техкарт. Фінальне виконання — **6 PASS**, cleanup PASS.
- Перший framework-запуск у sandbox не завершився після помилок loopback: збережено 22 passed, 17 skipped і 2 broken configuration results; зупинено лише ідентифіковане дерево власного runner. Повтор поза sandbox завершено **142 PASS**. Початковий незавершений запуск не вважається успішним.

Незмінні продуктові збої для зеленого результату не повторювались. Умови й очікування трьох AC збережені. Дефектів продукту в перевіреному scope не виявлено; попередні невдалі результати не приховано.

## Cleanup

Фінальна fixture: marker `prod-loc-358f76d1`, parent **5708**, A/B **5709/5710**, production **16241/16242**, ресурси **6359/6360/6361**.

Cleanup hook — **PASS**: видалені обидва записи, техкарта відсутня в активному списку; власні складські рядки видалені з `removed=true`, включно з нульовими. Parent/A/B та всі три ресурси архівовані, повторний GET підтверджує `active=false`. Доказ — Allure container `cleanupColumnData`, fixture cleanup attachment `errors=0` і final TestNG.

У спробах 02/03 обнулення stock залишило нульові StorageItem-рядки, що блокували архівацію шести ресурсів. Це виправлено в fixture через наявний `ProductionAlternativeBatchFixture.removeOwnedStockRows`. Власні залишки попередніх спроб прибрано окремим recovery за [маніфестом](production-location-column-cleanup-manifest.json); [результат SUCCESS](production-location-column-cleanup-recovered.json) підтверджує видалення рядків та архівацію всіх шести ресурсів, локації залишились архівованими. Recovery перевіряв точні IDs локацій, маркери та склад ресурсів; сторонні дані не змінювались.

Завершені seed-передачі й історія inventory збережені на архівованих локаціях за API-політикою. Незавершеного cleanup немає.

## TCM — збережено та перевірено

Production endpoint `http://tcm.lab`, project 1, через `tcm-ai-prod`:

- [REQ/3 AC та 4 кейси](http://tcm.lab/projects/1?feature=189).
- Кейси: [001](http://tcm.lab/test-cases/2268), [002](http://tcm.lab/test-cases/2269), [003](http://tcm.lab/test-cases/2270), [004](http://tcm.lab/test-cases/2271).
- Фінальний [прогін 257](http://tcm.lab/test-runs/257): **4 PASS**, environment=dev. Історія: [249 — DNS](http://tcm.lab/test-runs/249), [255 — selector](http://tcm.lab/test-runs/255), [256 — fixture/filter](http://tcm.lab/test-runs/256).
- [Повторне читання вимоги, AC, полів/зв'язків кейсів, усіх чотирьох прогонів і кінцевих PASS-статусів](production-location-column-tcm-prod-final.json). Документація дорівнює локальному REQ-файлу; stable IDs збережено.

Local endpoint `http://localhost:18100`, project 1, прямий AI API:

- [REQ/3 AC та 4 кейси](http://localhost:18100/projects/1?feature=184).
- Кейси: [001](http://localhost:18100/test-cases/2177), [002](http://localhost:18100/test-cases/2178), [003](http://localhost:18100/test-cases/2179), [004](http://localhost:18100/test-cases/2180).
- Фінальний [прогін 318](http://localhost:18100/test-runs/318): **4 PASS**, environment=dev. Історія спроб: [315](http://localhost:18100/test-runs/315), [316](http://localhost:18100/test-runs/316), [317](http://localhost:18100/test-runs/317).
- [Sync і повторне читання](production-location-column-tcm-local-sync.json): документація, поля/зв'язки кейсів, кінцеві executionStatus та всі результати фінального прогону звірені.

MCP `tcm-ai` налаштований на 8100, тому для local не використовувався. Local AI import повертав 405 — застосовано підтримуваний `/api/autotest/suites/features/{id}` preflight та `/api/autotest/runs`, з тими самими remoteRunId для ідемпотентності. Статуси попередніх спроб передані фактично; причини збережені у payload та назвах діагностичних прогонів. ERP-середовище у всіх TCM-записах — dev, незалежно від endpoint TCM.

## Висновок

**Роботу агента завершено. Стан продукту: PASS за 3/3 запитаними AC у перевіреному dev scope.** Тестові активи й REQ оновлені, докази збережені, cleanup підтверджений, production/local TCM синхронізовані. Продуктовий код не редагувався.

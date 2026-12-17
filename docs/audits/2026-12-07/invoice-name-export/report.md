# Експорт назв з накладних в Excel — перевірка dev

Дата: 2026-12-07, Europe/Kyiv. Роботу агента завершено з виявленим дефектом; фінальні статуси кейсів: **5 PASS / 2 FAIL / 0 SKIP**. Cleanup та синхронізація production/stage TCM підтверджені. Фіча не проходить AC-01 у попартійному режимі.

## Контракт і покриття

Джерело очікувань — три вимоги користувача. [REQ/AC і трасування](../../../REQ-INVNAME-EXPORT.md).
Автотести: [API](../../../../src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InvoiceNameExportFixture.java), [suite](../../../../src/test/resources/suites/invoice-name-export.xml).

- AC-01: API-001, UI-001, UI-002 — обидві сторінки експорту переміщень, звичайний та попартійний режими, Unicode і порожня назва.
- AC-02: UI-004 — підпис форми, реальне введення, submit, GET і XLSX після reload.
- AC-03: API-002, UI-003 — колонка майна, точна відповідність інвентарному номеру, порожнє значення.
- AC-04: API-003 — контрольна локація без даних, anonymous 401/403, повторні GET вихідних даних.

Немає зміни спільного алгоритму залишків, резервувань або нумерації; race-тест для додавання колонки/підпису не потрібний. Фікстура отримань працює послідовно. Повну ERP-регресію не запитано; суміжний scope — експорт переміщень та його колонок, партій/техкарт.

## ERP-середовище

Фактичні URL, перевірені runner: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Автентифікація ADMIN через реальний браузерний Keycloak flow. Production ERP не тестувався.

Власні динамічні root/source/control/supplier, ресурс iex-*, ACCOUNTING mappings, категорія та одиниці майна. Існуючі unit/category ресурсу лише читаються. Нові тести не використовують OWNER_1 або конфігураційні ID локацій. Suite sweep вимкнений; cleanup обмежений ID цього виконання.

## Актуальність SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`; remote `forgejo`; fetch успішний. Checkout: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево брудне. Отримано і прочитано `forgejo/develop` SHA `0a76e08268795e67959efb1ece9a9823dc7f9775`; локальна develop позаду на 397 комітів, локальних комітів поза Forgejo develop — 0. Checkout не оновлювався через незбережені зміни. Фінальний контракт прочитано через `git show`/`git grep` отриманого ref.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`; remote `forgejo`; fetch успішний. Checkout: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево брудне. Отримано і прочитано `forgejo/develop` SHA `05385dceef91f13fcd0cb275173bde3bcb0509ce`; локальна develop позаду на 502 коміти, локальних комітів поза Forgejo develop — 0. Checkout не оновлювався через незбережені зміни.

Читання отриманої ревізії не доводить її розгортання. Поведінку dev підтверджують фактичні HTTP/UI/XLSX докази.

## Історія підготовки

- r1: 0 PASS / 0 FAIL / 7 SKIP; дві помилки arrange через очікування 200 замість коректного 201 створення майна. Cleanup двох одиниць не міг виконатись через реєстрацію ID після assert; виправлено. [Точкове відновлення cleanup](recovery-cleanup.md): обидва отримання видалено, equipment GET 404, моделі архівовано, категорії видалено, локації active=false.
- r2: 0 PASS / 0 FAIL / 7 SKIP; помилкова перевірка accResourceId у journal JSON, який його не експонує. Це помилка тесту, не продукту. Cleanup конфігурацій PASS.
- r3: 0 PASS / 0 FAIL / 7 SKIP; старий скомпільований getInt(totalElements) замість page.totalElements. Виправлено фільтр на receiverIds і readback структури сторінки. Cleanup PASS.
- r4: діагностичний прогін; підготовка майна через legacy POST /equipment не відтворювала актуальний UI. Виправлено на multipart POST /equipment/receipts з items[].accResourceId. Результати r4 не використовуються для висновку про майно.
- r5: 4 PASS / 3 FAIL / 0 SKIP, configuration failures 0. API-001 та UI-002 відтворили дефект попартійного експорту. API-002, API-003, UI-001, UI-003 — PASS. UI-004 мав помилкову роль locator джерела постачання (button замість radio); це помилка тесту, не продукту.
- r6, окремий ретест UI-004: 1 PASS / 0 FAIL / 0 SKIP, configuration failures 0. Новий підпис, введення, UI submit через актуальний receipt endpoint та назва в XLSX після reload підтверджені. Цей результат замінює лише поточний статус UI-004, історія r5 збережена.

Остаточний результат кожного з 7 кейсів: 5 PASS / 2 FAIL / 0 SKIP. [Основний прогін і докази](invoice-name-export-dev-20261207-r5-evidence.md), [ретест форми й докази](invoice-name-export-ui-receipt-20261207-r6-evidence.md). Історичні прогони не підсумовуються як унікальні кейси.

Історичні виконання зберігаються окремо, без переписування результатів.

## Виявлений дефект

**Назва:** попартійний експорт переміщень без назви в накладній повертає HTTP 500.

Кроки:

1. Отримати ресурс із назвою в накладній та інший рядок/отримання без неї.
2. Відкрити Видати/Отримати → Отримано, обрати свою локацію й період.
3. Виконати попартійний експорт; альтернативно на Експорт даних → Переміщення увімкнути «Включити партії та техкарти» й експортувати.

Expected: HTTP 200, завантажений XLSX із колонкою «Назва в накладній»; для рядка без назви — порожня клітинка.

Actual: обидва API повертають HTTP 500 при include_batches=true, файл не завантажується. У UI глобального експорту завантаження завершується помилкою; TestNG UI-002 = FAIL, Allure = broken через очікування download. API-001 незалежно фіксує обидва HTTP 500. Звичайний режим на обох endpoint передає А/Б/порожнє значення правильно.

Доказ r5: `GET /api/v1/relocations/export?receiverIds=15386&type=RESOURCE&include_batches=true` і `GET /api/v1/export-analytics/export-relocation?start=2026-12-07&end=2026-12-07&include_batches=true`. Структуровані назви кроків, FAIL та XLSX звичайного режиму збережені в [доказах r5](invoice-name-export-dev-20261207-r5-evidence.md). Дані після перевірки прибрані.

Ймовірна причина в отриманому backend develop: `ExcelExportService.accountingName` викликає `Objects.requireNonNullElse(batch.getAccResourceId(), item.getAccResourceId())`; коли обидва значення null, Java кидає NullPointerException. Серверний stacktrace не отримувався; висновок про причину спирається на код і відтворену відповідь, а не на production-лог.

Вплив: набори з отриманнями без назви, включно зі старими даними, блокують попартійний експорт. Продуктовий код не змінювався; assert очікуваного HTTP 200 збережено.

## TCM

Фактична конфігурація конекторів вказувала на `http://tcm.lab` та `http://localhost:8100`; тому використано прямий AI API потрібних адрес.

- Production: [REQ і кейси](http://tcm.local/projects/1?feature=216), project 1; 4 AC, 7 автоматизованих кейсів. [Readback](tcm-production-records.md).
- Stage: [REQ і кейси](http://localhost:18100/projects/1?feature=145), project 1; 4 AC, 7 автоматизованих кейсів. [Readback](tcm-stage-records.md).
- Попереднє виключення експорту в REQ-EDIT_REL-008/AC-05 та очікування TC-REL-ACC-019 узгоджено з явним контрактом 2026-12-07; решта вимоги збережена.

Фінальні збережені результати й зв’язки всіх 7 кейсів повторно прочитані: [production](tcm-production-final-readback.md), [stage](tcm-stage-final-readback.md), у кожному 5 PASS / 2 FAIL / 0 SKIP.

- Production: [основний r5](http://tcm.local/test-runs/507), [успішний ретест UI-004](http://tcm.local/test-runs/508), [суміжна регресія](http://tcm.local/test-runs/509).
- Stage: [основний r5](http://localhost:18100/test-runs/209), [успішний ретест UI-004](http://localhost:18100/test-runs/210), [суміжна регресія](http://localhost:18100/test-runs/211).
- Суміжна [REQ-REL-COL production](http://tcm.local/projects/1?feature=176) синхронізована з відновленою [stage-копією](http://localhost:18100/projects/1?feature=146): 6 AC та 9 наявних runnable кейсів. Очікування колонок оновлені на 21/23 відповідно до нової назви; результати опубліковані лише для фактично виконаних 4 кейсів. [Production readback](adjacent-tcm-production-records.md), [stage readback](adjacent-tcm-stage-records.md). Повторний імпорт production виконався в той самий run 509 без дубля.

## Підсумок виконання

- AC-01 — частково PASS: обидва звичайні XLSX містять правильну колонку й точні назви/порожнє значення; UI-001 PASS. Попартійний режим — FAIL на обох API та UI-002; вміст попартійного файлу неможливо перевірити через 500/відсутність файлу.
- AC-02 — PASS, UI-004 у ретесті r6: підпис «Назва в накладній», відсутність старого підпису, реальне введення і збереження, GET та XLSX після reload.
- AC-03 — PASS, API-002 + UI-003: дві різні назви та порожнє значення відповідають своїм інвентарним номерам.
- AC-04 — PASS, API-003: порожній контрольний scope, anonymous 401/403; повторні GET партій та контрольних одиниць не виявили змін. Повна рольова RBAC-матриця не входила до цього scope.

Суміжна регресія: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures 0: TC-REL-COL-API-001, 002, 005, 006. Перевірені точні колонки, kind отримувача, повна звірка обох вкладок без дублів і включний період/наступний день. Групові JDBC-кейси та широка UI/ERP-регресія не запускалися: групові правила не змінювались. [Докази](invoice-name-export-adjacent-20261207-evidence.md).

Framework після останнього виправлення UI: **191 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. `RegressionSuiteCompletenessTest` — PASS. [Фінальний TestNG XML](framework-confirm-testng-results.xml). Попередній sandbox-запуск завис на локальному HTTP; перезапуск під час перекомпіляції отримав 49 ClassNotFound; обидва ці технічні запуски не є результатом фінального коду. Повтор на завершених class-файлах повністю PASS.

Cleanup фінальних r5/r6 і суміжного прогону: PASS, configuration failures 0. Фікстура підтвердила видалення власних отримань та equipment GET 404, архівацію ресурсів/локацій повторним GET, видалення mappings/співробітників/категорій і архівацію порожніх моделей. У r5 та r6 `Cleanup invoice export: errors=[]`, `Equipment comments cleanup: errors=0`. Завершені переміщення суміжної фікстури залишені як історія ERP; їхні запаси видалені, попартійний вибір вимкнений, ресурси та локації архівовані. [Відновлення r1](recovery-cleanup.md) також завершене.

Результат продукту: фіча має дефект попартійного експорту; повністю прийняти AC-01 не можна. Результат роботи агента: функціональний scope, суміжні перевірки, framework, cleanup та синхронізація обох TCM завершені. До ретесту після продуктового виправлення непідтвердженим залишається вміст попартійного XLSX для отримань без назви — файл зараз не формується.

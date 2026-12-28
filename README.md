ERP API Test Automation Framework

**Історія операцій — таби «Ресурси», «Обладнання»**:
[документація, 12 AC та 23 UI-кейси](docs/REQ-OPER-HIST-TABS.md).
Набір `operation-history-tabs`, також у `ui` та `regression`.
Запуск dev: `./scripts/run_operation_history_tabs_dev.ps1`.
27.10.2026: [dev — 19 PASS / 1 FAIL, framework — 112 PASS; cleanup перевірено](docs/audits/2026-10-27/history-tabs-access-dev-report.md).
Виявлено витік ресурсної історії дочірніх локацій через LOCATION-грант лише на батька; активний регресійний кейс `TC-HIST-TABS-UI-020`.
TCM: [prod](http://tcm.lab/projects/1?feature=183), [stage](http://localhost:18100/projects/1?feature=178).
Dev-результати опубліковано й перевірено в обох TCM: прогони **177/238**.
Excel-регресія `TC-HIST-TABS-UI-021`: [PASS, витік через XLSX не відтворено](docs/audits/2026-10-27/history-export-dev-report.md); окремі прогони **178/239**.
SUBTREE-експорт батька `TC-HIST-TABS-UI-022`: [FAIL — Excel 1 операція / 7 замість таблиці 4 / 24](docs/audits/2026-10-27/history-export-subtree-dev-report.md). Повтор LOCATION 021 — PASS; прогони **180/241**, framework — 112 PASS.
SUBTREE «Обладнання» `TC-HIST-TABS-UI-023`: [PASS — історія P/A/B/D повна; Excel на цьому табі недоступний](docs/audits/2026-10-27/history-equipment-export-dev-report.md). Вміст XLSX обладнання не перевірений. Excel-набір: 2 PASS / 1 FAIL (відомий ресурсний 022), TCM **199/260**, framework — 112 PASS.

**Локація адміна → «Від кого» / «Кому» у журналі переміщень**:
[вимога та 5 UI-кейсів / 10 виконань](docs/REQ-REL-SIDEBAR.md).
Набір `relocation-sidebar-location`: початкове перенесення, зміна A→B, всі локації,
ручний вибір та reload. Реальні сайдбар, запити й контрольні передачі A→B→C→A.
Запуск: `mvn test -Denv=dev -Dsuite=relocation-sidebar-location -Duse.database=false -Dssh.enabled=false -Dframework.browser.channel=chrome`.
27.10.2026: [dev — 10 PASS, framework — 105 PASS; cleanup успішний](docs/audits/2026-10-27/relocation-sidebar-dev-report.md).
Повтор dev 09:45–09:47 за Києвом — 10 PASS, cleanup PASS.
TCM: [prod](http://tcm.lab/projects/1?feature=181), [dev](http://localhost:18100/projects/1?feature=176); актуальні прогони 172/233.

**Списання ресурсів — МШП**: [контракт, 8 AC та 22 API/UI кейси](docs/REQ-MSHP-resource-write-off.md).
Набір `low-value-write-off`: 39 виконань, ознака ресурсу, фільтр, валідація й атомарність,
точні залишки/партії, Історія операцій, журнал, дві ролі та комбіновані фільтри.
Запуск dev: `powershell -ExecutionPolicy Bypass -File scripts/run_low_value_write_off_dev.ps1`.
Клас входить також до `inventory`, `ui`, `regression`; дані ізольовані, JDBC/SSH не потрібні.
TCM: [prod](http://tcm.lab/projects/1?feature=180), [stage](http://localhost:18100/projects/1?feature=175).
[Результати dev](docs/audits/2026-10-26/low-value-write-off-dev-report.md).
26.10.2026 погоджено поточний UI: повна підказка у редагуванні необов’язкова; фільтр МШП реалізовано select.
Повторний dev-прогін: **32 PASS / 0 FAIL / 0 SKIP**, BUILD SUCCESS; cleanup успішний.
Погоджені документація й кейси та результати синхронізовані в prod/stage TCM, прогони **169/230** (19 PASS кейсів).
Попередні прогони **168/229** (30 PASS / 2 FAIL виконань за початковими очікуваннями) збережені в історії.
Регресія ручного [BUG-MSHP-EDIT-FIFO](docs/BUG-MSHP-EDIT-FIFO.md): окремий набір `low-value-write-off-edit`.
Dev: **4 PASS / 3 FAIL / 0 SKIP**, cleanup успішний — валідні 4/6/10 блокуються у FIFO UI, API та попартійний UI проходять.
[Звіт регресії](docs/audits/2026-10-26/low-value-write-off-edit-dev-report.md). Повний новий набір із 39 виконань цим окремим прогоном не запускався.

**Інвентаризація для адміна — «Всі локації»**: [вимоги, 3 AC та 8 API/UI кейсів](docs/REQ-INV-ADMIN.md).
Ролі: Адміністратор і Адміністратор: перегляд; реальний сайдбар, повна пагінація запитів,
незалежні/дочірні локації та повернення глобального списку після перемикання.
Dev: `powershell -ExecutionPolicy Bypass -File scripts/run_inventory_admin_dev.ps1`.
TCM: [prod](http://tcm.lab/projects/1?feature=179), [stage](http://localhost:18100/projects/1?feature=174).
[Фактичний результат dev](docs/audits/2026-10-27/inventory-admin-dev-report.md).
27.10.2026: історичний прогін 7 PASS / 1 FAIL — глобальний розділ і повний список доступні обом ролям.
Погоджена вимога: таблиця адміністратора залишається глобальною також після вибору конкретної локації;
попередній FAIL очікував локальний фільтр і не означає дефект за новим контрактом. UI-005 ще потребує оновлення автоматизації.
Cleanup перевірено, framework 112 PASS. Результати dev опубліковано в TCM prod/stage, прогони 175/236.

**Архівація моделі обладнання**: [вимоги, 4 AC і 13 API/UI кейсів](docs/REQ-EQU-ARCHIVE.md).
Перевіряються залишки, активне переміщення, повторна валідація під час підтвердження,
фільтр статусу та виключення архіву з автокомпліту. 14 виконань на ізольованих даних.
Dev: `powershell -ExecutionPolicy Bypass -File scripts/run_equipment_model_archive_dev.ps1`.
Окремий набір `equipment-model-archive`; класи також у `equipment`, `functional`, `ui`, `regression`.
TCM: [prod](http://tcm.lab/projects/1?feature=177), [stage](http://localhost:18100/projects/1?feature=172);
`REQ-EQU-DICT` → `REQ-EQU-ARCHIVE`; [фактичний звіт dev](docs/audits/2026-10-22/equipment-model-archive-dev-report.md).
22.10.2026 після відновлення dev: 14 PASS / 0 FAIL / 0 SKIP, BUILD SUCCESS; регресія довідника раніше — 13 PASS.
Cleanup після 503 завершено: 6 одиниць видалено, моделі й локації архівовано, категорію видалено.
Нові dev-результати імпортовано й перевірено в TCM prod/stage: прогони 163/224.

**Експорт даних → Переміщення — колонки та регресія дублів**:
[контракт, 6 AC та 8 API/UI кейсів](docs/REQ-REL-COL.md).
Dev: `powershell -File scripts/run_relocation_export_columns_dev.ps1`.
Набір `relocation-export-columns`: порядок 20 колонок, три kind, матриця 4 групи × 3 kind,
повна пагінація Видано/Отримано та фактичний UI download. Погоджені групи — ПМ без Цукрарня / СБС без ПМ / Цукрарня / Інші;
JDBC лише читає конфігурацію. Класи додані також до `relocations`, `ui`, `regression`.
TCM: [prod](http://tcm.lab/projects/1?feature=176), [stage](http://localhost:18100/projects/1?feature=171).
22.10.2026 після погодження назв: [dev — 8 PASS / 0 FAIL / 0 SKIP; cleanup успішний](docs/audits/2026-10-22/relocation-export-columns-dev-report.md).

**Видано/Отримано — повернення зі збереженими фільтрами після редагування**:
[вимоги, 6 AC та 6 UI-кейсів / 12 виконань](docs/REQ-REL-EDIT-RETURN.md).
Dev: `scripts/run_relocation_edit_return_dev.ps1` або `-Dsuite=relocation-edit-return-filters`.
Клас входить також у `relocations`, `ui` та `regression`; TCM `REQ-WMS-006` → `REQ-REL-EDIT-RETURN`.
[Dev 22.10.2026: підсумок 12 PASS / 0 FAIL / 0 SKIP після повторної перевірки; cleanup завершено](docs/audits/2026-10-21/relocation-edit-return-dev-report.md).

**Виробництво — порожні inputs**: [вимоги, 4 AC і 9 API/UI кейсів](docs/REQ-PROD-EMPTY.md).
Ролі: Керівник локації; Керівник локації + Екіпажі: облік.
Dev: `mvn test -Denv=dev -Dsuite=production-empty-inputs -Duse.database=false -Dssh.enabled=false -Dframework.browser.channel=chrome`.
30 виконань; негативні запити, атомарність, точні залишки, реальний UI та регресія редагування.
21.10.2026: [dev — 24 PASS / 6 FAIL / 0 SKIP; 2 дефекти валідації](docs/audits/2026-10-21/production-empty-inputs-dev-report.md).
TCM: [prod](http://tcm.lab/projects/1?feature=173), [stage](http://localhost:18100/projects/1?feature=168), документація й 9 кейсів; прогони 150/212.

**Інвентаризація — експорт в Excel**: [контракт, 3 AC та 7 API/UI автотестів](docs/REQ-INV-EXPORT.md).
Набір `inventory-process-export`, staging: `mvn test -Denv=staging -Dsuite=inventory-process-export -Duse.database=false -Dssh.enabled=false -Dframework.browser.channel=chrome`.
Перевіряються всі 14 колонок, автори/коментарі, дати Kyiv, дробові дельти, merged regions,
фільтри, повнота вибірки та справжнє завантаження через кнопку Excel.
Dev: той самий runner `scripts/run_inventory_process_export_staging.ps1 -Environment dev`.
Прогони 21.10.2026: [dev — 7 PASS / 0 FAIL / 0 SKIP; дані після 503 очищені](docs/audits/2026-10-21/inventory-process-export-dev-recheck-report.md),
[staging — 7 FAIL, endpoint експорту повертає 404](docs/audits/2026-10-21/inventory-process-export-staging-report.md).

**Інвентаризація → Закриті — фільтр по назві ресурсу**:
[вимоги, 3 АС та 9 API/UI-кейсів](docs/REQ-INV-NAME.md), TCM `REQ-WMS-003` → `REQ-INV-NAME`.
Запуск dev: `mvn test -Denv=dev -Dsuite=inventory-name-filter -Duse.database=false -Dssh.enabled=false`.
Перевіряються точні ресурси всередині розбіжностей, пошук/скидання та актуальний Excel.

Документообіг переміщень → **Новий комерційний документ — обов'язкові поля**:
[вимоги, 6 АС і 8 API/UI кейсів](docs/REQ-CD-REQ.md), TCM `REQ-DOCFLOW` → `REQ-CD-REQ`.
`mvn test -Denv=dev -Dsuite=commercial-document-required-fields -Duse.database=false -Dssh.enabled=false`.
21 API-перевірка та 4 UI-сценарії: видимі `*`, номер/дата/надходження/файл,
сума й назва кожного ресурсу, пробіли, нульова сума, необов'язкові поля,
скасування та повторне відкриття збереженого документа. Ізольовані дані й cleanup;
класи також включені до `relocations`, `ui` (UI-клас) та `regression`.

Валідація попартійної сировини в готовій партії: [вимоги](docs/REQ-PROD-RAW-BATCH.md),
[13 API та 4 UI тест-кейси](docs/PRODUCTION_RAW_BATCH_TEST_CASES.md).
Погоджена поведінка UI від 20.10.2026 — [документація v2](docs/PRODUCTION_RAW_BATCH_VALIDATION.md): POST із конфліктною партією допускається, сервер відхиляє його без зміни даних.
Запуск на dev: `-Dsuite=production-raw-batch-validation`; ізольована збірка — `scripts/run_production_raw_batch_dev.ps1`.
 
Data-Driven фреймворк для автоматизації тестування REST API, з фокусом на перевірці безпеки (RBAC) та контрактному тестуванні (Contract Testing).

Фільтр «Постачальник» на **Видати/Отримати**: [вимоги](docs/REQ-REL-SUPPLIER.md),
[12 API/UI кейсів, 39 виконань](docs/RELOCATION_SUPPLIER_FILTERS_TEST_CASES.md).
Запуск на dev: `mvn test -Denv=dev -Dsuite=relocation-supplier-filters`.

Видимість передач між точками вильоту для складу-ініціатора та його батьківських локацій:
[вимоги та 11 API/UI сценаріїв](docs/REQ-FPV-fly-point-relocation-visibility.md),
набір `-Dsuite=fly-point-relocation-visibility`.

PDF-вкладення техкарт: [вимоги](docs/REQ-MFG-PDF.md),
[25 API/UI кейсів](docs/TECH_MAP_PDF_TEST_CASES.md). Запуск `-Dsuite=tech-map-pdf` на `dev`.

Сортування ресурсів за «Змінено»: [вимоги, тест-кейси та запуск](docs/REQ-RES-SORT.md).
Окремий набір API/UI — `-Dsuite=resource-modified-sort`.

Редагування техкарт під Цукрарнею: [вимоги, 6 AC та 11 API/UI кейсів](docs/REQ-MFG-CUK-EDIT.md).
Запуск на dev: `-Dsuite=tech-map-cukrarnia-edit`; 13 виконань із перевіркою версій, початкових локацій, прав і cleanup.
Після виправлення GET/PUT контракту: **13/13 PASS** на dev, framework **112/112 PASS** — [звіт](docs/audits/2026-10-27/cukrarnia-contract-review/tm-cuk-dev-report.md).

Фільтр техкарт «Категорія виробу»: [вимоги та 12 API/UI кейсів](docs/REQ-MFG-CATEGORY-FILTER.md).
Запуск на dev: `mvn test -Denv=dev -Dsuite=tech-map-category-filter -Duse.database=false -Dframework.browser.channel=chrome`; для стейджу — `-Denv=staging`.

Технологічний стек
Java 21
RestAssured — API клієнт.
TestNG — Test runner & Data Providers.
Allure Report — Детальна звітність.
Jackson — Серіалізація JSON/YAML.
Lombok — Зменшення бойлерплейту.


🏗 Архітектура: Key Concepts
Фреймворк побудований на принципі "Single Source of Truth" (Єдине джерело правди) 
та відокремленні тестових даних від логіки виконання.

1. ApiEndpointDefinition (Single Source of Truth)
   Всі метадані ендпоінтів зберігаються в одному Enum (ApiEndpointDefinition). 
Це включає:

- URL шлях та HTTP метод.
- Типи запитів та відповідей (Class objects).
- Шляхи до JSON-схем для валідації.
- Вимоги до наявності тіла запиту (Body) або параметрів шляху (Path Params).

2. RBAC Matrix (Data-Driven Testing)
   Тести доступу генеруються динамічно на основі файлу конфігурації 
src/test/resources/rbac-policy.yml.

Не потрібно писати окремий метод для кожного тесту.
Матриця автоматично створює позитивні (ALLOWED) та негативні 
(DENIED) сценарії для кожної ролі.

3. RequestBodyFactory (Strategy Pattern)
   Генерація тестових даних реалізована через патерн "Стратегія". 
Фабрика приймає ApiEndpointDefinition і автоматично підбирає потрібний білдер 
для створення валідного або невалідного тіла запиту.

4. Smart Validation & Reporting
   Contract Testing: Автоматична валідація JSON-схеми відповіді (якщо вказана в ApiEndpointDefinition).

Fallback Validation: Якщо схеми немає, застосовується базова евристична перевірка.

Allure: Звіти містять повну інформацію:

Request/Response body & headers.

Порівняння "Expected Schema vs Actual JSON".

Причини пропущених тестів (Skipped reasons).

🚀 Як додати новий тест
Опишіть ендпоінт: Додайте новий запис в ApiEndpointDefinition (вкажіть шлях, метод, DTO класи та схему).

Налаштуйте доступ: Додайте правило в rbac-policy.yml (хто має доступ, хто ні).

Додайте дані (Optional): Якщо це POST/PUT запит, зареєструйте стратегію генерації тіла в RequestBodyFactory.

Матриця генерується в `RbacAccessMatrixTest`, але наразі цей клас виключений із регулярних suite. Зміна YAML сама по собі не додає перевірку до регресії.

📦 Запуск тестів
За замовчуванням запускається `smoke` на `dev` — перевірки входу та Bot Internal API SLA:

```bash
mvn clean test
```

Bot Internal API SLA вимірює час до повного читання відповіді з урахуванням розпакування gzip. Стандартний поріг становить 30 с. Для відповіді діє окремий ліміт `bot.api.max.response.bytes`, за замовчуванням 64 МіБ після розпакування. `TC-BOT-002` перевіряє JSON-масив складів, `TC-BOT-003` перевіряє сторінку переміщень із масивом `content` і метаданими `page`. Allure фіксує час, HTTP-статус, розпакований розмір та кількість записів. Повне тіло додається до звіту для відповідей розміром до 64 КіБ.

Повний підтримуваний набір API/UI-регресії:

```bash
mvn clean test -Denv=dev -Dsuite=regression
```

Історична підказка про недоступну карту й перехід на відповідну локацію описана в
[REQ-MFG-WORKSPACE-ACTIONS](docs/REQ-MFG-WORKSPACE-ACTIONS.md); нове редагування під Цукрарнею — у [REQ-MFG-CUK-EDIT](docs/REQ-MFG-CUK-EDIT.md).
Перевірки входять до наборів `technological-maps`, `ui` та `regression`.

Тематичні набори обираються через `-Dsuite=<назва XML без розширення>`:

**Експорт даних → Залишки — «Тип локації» та «Приналежність»:** `-Dsuite=remainder-export-columns`.
3 API-кейси та UI-завантаження перевіряють заголовки, рядки трьох kind, матрицю 3 × 4,
повторний експорт після зміни parent з ПМ до СБС. Перетин груп не потрібен.
Прийняті підписи: `ПМ без Цукрарня`, `СБС без ПМ`, `Цукрарня`, `Інші`.
Повна матриця на dev запускається через прямий JDBC: `-Duse.database=true -Dssh.enabled=false`.
Налаштований hostname БД доступний через чинний VPN; SSH-тунель для цього запуску не потрібен.
БД лише читає налаштування груп; без БД цей кейс явно SKIP. Дані створюються на власних
локаціях і прибираються після тесту. Наявні smoke експорту та перевірка доступу збережені.
TCM: `REQ-REM-COL`, `TC-REM-COL-API-001..003`, `TC-REM-COL-UI-001`.

**Експорт даних → Залишки — вибір дати:** [вимоги та 10 API/UI кейсів](docs/REQ-REM-DATE.md),
`-Dsuite=remainder-export-date`. Дата за замовчуванням за вимогою — `2026-09-01`;
історичний XLSX запитується через `atDate`. Для перевірки точних історичних кількостей
і включних меж інтервалів: `-Duse.database=true -Dssh.enabled=false` (лише читання БД).
Без БД цей кейс явно SKIP. У поточному фронтенді початкове порожнє поле суперечить вимозі.

**Звіт для Шефа — тільки завершені переміщення (адмін):** `-Dsuite=for-boss-report`.
Перевірки точних сум у п'яти API-представленнях, на екрані та в Excel для одного/двох місяців;
`CANCELLED`, `CREATED`, `RETURNED`, `LOST` не враховуються. Класи входять до `regression`.
Регресія Excel «не враховуються розхідники»: два ресурси різних категорій з кількостями
7.25 і 11.5 перевіряються в `stuffAmount`, на екрані, у рядку «Розхідники» та в «Сумарно» XLSX.
За один/два місяці внесок розхідників — 18.75/150, підсумок інших виробів — 23.75/190;
постачальники «МОУ» та «Інші» не додаються до розхідників.

Підказка класифікації при внесенні обладнання: [план](docs/REQ-EQU-HINT.md),
[кейси](docs/EQUIPMENT_KIND_HINT_TEST_CASES.md); запуск `-Dsuite=equipment-kind-hint`.

Довідник «Обладнання»: [вимоги й тест-план](docs/REQ-EQU-DICT.md),
[13 автоматизованих кейсів](docs/EQUIPMENT_DICTIONARY_TEST_CASES.md); запуск `-Dsuite=equipment-dictionary`.

Вимоги й API/UI-покриття експорту **Аналітика → Для плану → Експорт в Excel** описані в
[REQ-PLAN-ANL-EXCEL](docs/REQ-PLAN-ANL-EXCEL.md).
Початковий вибір категорії «Боєприпас», очищення та повторне відкриття описані в
[контракті початкової категорії](docs/REQ-PLAN-ANL-DEFAULT-CATEGORY.md).

Експорт **Несерійне виробництво → Excel** за активними фільтрами: [фіча, 7 АС і 11 автокейсів](docs/REQ-NSP-EXCEL.md).
API/UI-класи `NonSeriesExcelExportApiTest` і `NonSeriesExcelExportUiTest` входять до `non-series-production` та `regression`.

Фільтри **В дорозі / Видано / Отримано / Втрачено**: [вимоги](docs/REQ-REL-FILTERS.md),
[17 API/UI тест-кейсів](docs/RELOCATION_FILTERS_TEST_CASES.md). Набір `-Dsuite=relocation-filters`
перевіряє точний склад змішаного вантажу, Excel та повторну фільтрацію після зміни parent локації,
назви й категорії ресурсу; класи також включені до `relocations` і `regression`.

Підказки редагування техкарт за дозволом `global-plan::update`: [вимоги](docs/REQ-GP-HINT.md),
[тест-план і 10 автокейсів](docs/GLOBAL_PLAN_TECH_MAP_HINTS_TEST_PLAN.md).
Окремий набір — `-Dsuite=global-plan-tech-map-hints`.

```bash
mvn test -Denv=dev -Dsuite=inventory
mvn test -Denv=dev -Dsuite=inventory-process
mvn test -Denv=dev -Dsuite=crew-inventory-access
mvn test -Denv=dev -Dsuite=relocations
mvn test -Denv=dev -Dsuite=ui
```

Фактичний процес інвентаризації на dev та відповідні API/UI тест кейси описані в [INVENTORY_PROCESS_TEST_PLAN](docs/INVENTORY_PROCESS_TEST_PLAN.md).

**403 при проведенні інвентаризації з ролями «Екіпажі: облік» та «Керівник локації»:**
[правила доступу та 7 API/UI сценаріїв](docs/CREW_INVENTORY_ACCESS_TEST_PLAN.md).
Ізольований dev-прогін: `scripts/run_crew_inventory_access_dev.ps1`; TCM `REQ-CREW-INVENTORY`, AC-25/26.
[Прогін 21.10.2026: 5 PASS, 2 FAIL; prod TCM run 149, stage TCM run 211](docs/audits/2026-10-21/crew-inventory-access-dev-report.md).

**Залишки (/inventory) → Експорт в Excel:** [контракт і автоматизовані сценарії](docs/INVENTORY_EXCEL_EXPORT_TEST_PLAN.md).
`-Dsuite=inventory-excel-export` перевіряє точні рядки обох аркушів, дробові кількості,
ненульову бронь, фільтри, порожню вибірку, повторний UI-експорт та ізоляцію чужих локацій.

Інвентаризація під час паралельної видачі: [контракт фікса та API/UI сценарії](docs/REQ-WMS-003-concurrent-issue.md).
Запуск: `-Dsuite=inventory-concurrent-issue`.

Для разового запуску класу або методу використовуйте `-Dtest`, без створення нового XML:

```bash
mvn test -Denv=dev -Dtest=InventoryStockApiTest
mvn test -Denv=dev "-Dtest=InventoryStockApiTest#exportExcelWithAndWithoutZeroStock"
```

`-Dtest` перевизначає вибір suite; listeners із suite XML у такому запуску не підключаються. Для TCM/Google Sheets використовуйте підтримувану suite.

Для будь-якого запуску проти ізольованої локальної ERP фікстури можуть видаляти дані з її тестової БД,
зокрема звільняти будь-який потрібний місяць від глобальних планів. Це діє для окремо піднятої локальної ERP
та для воркерів паралельного runner. Фреймворк перевіряє профіль, адреси ERP, Keycloak і PostgreSQL та стан SSH.
Для окремо піднятого стеку можна використовувати `-Denv=local -Duse.docker=false` з адресами своїх сервісів.

Контейнерний запуск збирається як immutable image і не потребує bind mount вихідного коду:

```bash
docker build -t erp-auto-test:local .
docker run --rm erp-auto-test:local test -Denv=dev -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false
```

`SSH_ENABLED`, `TCM_BASE_URL` і `TCM_API_TOKEN` можна передавати як environment variables;
явні Maven `-D...` мають вищий пріоритет. Поточні tracked test resources містять
environment-specific конфігурацію, тому локальний image вважайте чутливим і не
публікуйте в registry, доки credentials не винесені в runtime secrets і не змінені.

TCM endpoints у налаштуваннях проєкту:

- production і посилання з Allure: `https://tcm.lab`;
- локальні скрипти імпорту/адміністрування: `http://localhost:18100`;
- `TCM_BASE_URL` або `-Dtcm.base.url=...` перевизначає endpoint для конкретного запуску.

У [каталозі suite](src/test/resources/suites/) залишені основні й тематичні набори. Тимчасові `next-*`, `*-verify`, `*-rerun*`, набори конкретних прогонів, `ui-dev` та порожні `dev-test`/`rbac` видалено. Історія доступна в Git. Новий постійний XML додавайте для окремого повторюваного набору перевірок. Запуск без жодного тесту завершується помилкою.

Генерація звіту Allure:

```bash
mvn allure:serve
```

Перевірки самого фреймворку — локальні файли та HTTP-сервери `127.0.0.1`, без ERP, БД і браузерного входу:

```bash
mvn test -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false
```

Набір `framework` перевіряє ізоляцію TCM-результатів, HTTP-діагностику та тайм-аути JSON/multipart. Він виконується послідовно, оскільки тести тимчасово змінюють системну конфігурацію й відновлюють її після завершення.

TCM outbox створюється для конкретного `remoteRunId`: без ID від runner кожна suite отримує новий UUID. Значення `-Dtcm.remote.run.id=...` зберігається. `-Dtcm.results.file=...` підтримується; runner повинен виділяти окремий шлях для кожного прогону. Кожному результату в JSONL передує службовий рядок із `remoteRunId`; listener читає лише результати поточного прогону. Runner пропускає службові рядки без `testCaseId`, тому формат результату для TCM не змінюється. Старі записи без ID listener автоматично не імпортує. Файл `tcm-import.ok` також містить `remoteRunId`.

Автоматичні HTTP-вкладення Allure, HTTP-логи та `RequestDiagnostics` маскують cookies, заголовки авторизації й відомі поля секретів у діагностичній копії. Запити, відповіді та їхня валідація використовують оригінальні значення. Для власних текстових вкладень із такими даними використовуйте `HttpSecretRedactor.redact(...)`.

📂 Структура проекту
src/main/java/com/erp/api/endpoints — Визначення API (Enum).

src/main/java/com/erp/data — Фабрики даних та завантажувачі YAML.

src/main/java/com/erp/models — DTO (POJO) класи.

src/main/java/com/erp/validators — Валідатори схем.

src/test/resources/schemas — JSON-схеми для контрактів.

src/test/resources/rbac-policy.yml — Матриця доступу.

### Cleanup та SKIP

- Усі успішні `STORAGE_POST_CREATE` / `STORAGE_REGION_POST_CREATE` / `ORDER_POST_CREATE` через `ApiExecutor` реєструють ID у `SessionClient` цього suite. Класи suite ділять реєстр; новий suite отримує новий реєстр. Імена, префікси та результати GET не підтверджують володіння даними.
- Cleanup складів, регіонів, prefix purge та очищення visibility/grants обмежені зареєстрованими об’єктами. Перед suite масового очищення немає. Після suite повторюється очищення залишків за ID, без сканування каталогу; невдалі спроби зберігаються для повтору. Успішні DELETE та unarchive оновлюють чергу.
- Дані попередніх JVM або створені в обхід `ApiExecutor` автоматично не видаляються. Відновлення після аварійного завершення потребує окремого механізму з доказом володіння. `-Dsuite.artifact.sweep=false` вимикає фінальний повтор; `-Dstaging.cleanup=false` залишає автоматично керовані артефакти на staging для діагностики.
- Очищення бронювань скасовує лише замовлення поточного suite; чужі `IN_PROGRESS` не змінюються, навіть на спільному складі.
- Fight/FAITA: `-Dfight.integration.enabled=false` / `-Dfaita.integration.enabled=false` явно дозволяють SKIP відповідних сценаріїв. Типове значення — `true`; HTTP 403/404/5xx, HTML замість JSON або помилка мережі є failure, а не визначенням «інтеграції немає».
- Ввімкнена БД повинна пройти pre-flight; помилка SSH/JDBC зриває setup. Якщо БД вимкнена, DB-only сценарії можуть бути SKIP. Відсутність необхідних довідникових даних залишається поясненим SKIP. Помилки підготовки запасів і відсутність UI-елементів, які перевіряє сценарій замовлення, є failure. TestNG може позначати залежні тести як SKIP після configuration failure; сам configuration failure робить Maven-запуск невдалим.
- RBAC-матриця відкладена до появи бізнес-вимог; її правила не змінювалися.

Локальні перевірки ізоляції cleanup і класифікації передумов входять у `mvn test -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`.

Цей suite також перевіряє збереження UUID партій, відмову на помилкових відповідях залишків і числові стовпці Excel. Браузерні контракти Page Object запускаються окремо: `mvn test -Dsuite=framework-browser -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`. Вони використовують локальний Chromium і підміняють усі запити, без ERP та авторизації. Для встановленого Chrome додайте `-Dframework.browser.channel=chrome`.

### Користувачі й локації тестового прогону

Єдиний налаштований тестовий обліковий запис ERP — ADMIN
Для локального профілю пароль ADMIN можна задати як `user.admin.password` в ігнорованому файлі `.env`.
(`user.admin.username`, `user.admin.password`). Під час прогону він через API створює
локації та тимчасових користувачів. `RuntimeIdentityFixture` і `RuntimeTestData`
готують потрібних спільних акторів та локації для поточного прогону. Для незалежних
перевірок доступу фікстура сценарію створює власні сутності й задає гранти на їхні ID.

У тесті використовуйте імена й облікові дані створених користувачів та ID із відповідей
API. У передумовах і `@Description` називайте роль актора, його локацію та область гранту.
Наприклад, для перевірки ізоляції створіть два склади й двох керівників. Кожному
керівнику надайте доступ до його складу. Для тестів, які залежать від бізнес-кореня
Цукрарні або доступності замовлень, читайте налаштування через `GET /app-config`
під час прогону й створюйте тестові локації в потрібному піддереві.
Сценарій `TC-ORD-052` перевіряє поведінку без налаштованого кореня доступності.
Для нього потрібна окрема ізольована ERP з JDBC та явним допуском
`-Dorder.availability.isolated-erp=true -Duse.database=true`.

Очищення обробляє зареєстровані ID тестових сутностей. Фікстура відкликає гранти
та деактивує тимчасових користувачів. Локації архівуються після прибирання залежних
даних відповідно до правил suite. Для створення паролів потрібен Playwright.
Локальні перевірки `-Dsuite=framework` працюють із синтетичними відповідями.

## Runtime credentials and release image

Для dev і staging передавайте ERP_KEYCLOAK_CLIENT_SECRET, ERP_ADMIN_PASSWORD, ERP_DB_PASSWORD, ERP_SSH_PASSWORD та за потреби ERP_DEFAULT_PASSWORD. TCM_API_TOKEN потрібен старому listener. Файловий адаптер працює без нього. Вищий пріоритет мають системні властивості, потім змінні середовища, далі файл .env профілю. Для локальної розробки доступні .runtime-secrets/dev.properties, staging.properties і local.properties з тими самими ключами. Обмежте доступ власником. Не передавайте паролі через аргументи Maven.

Перед публікацією змініть раніше закомічені секрети Keycloak, адміністратора, SSH, БД і TCMS. Перевірте окремо обидва профілі, відкличте старі ключі, перевірте журнали доступу й попередні образи та кеші. Видалення значень із робочого дерева залишає історію Git без змін.

Після ротації й перевірки чистої ревізії запустіть Python 3.12+ та Docker Buildx з підтримкою OCI export.

    python scripts/check_image_inputs.py
    python scripts/build_release_image.py registry.example/qa/erp

У target/<git-sha>/ з’являться tests.tar і release.json. Скрипт не публікує образ. Для перенесення збережіть digest OCI та перевірте його в реєстрі. Встановлюйте image, revision і executionVersion з одного release.json. Ідентифікатор локального Docker image не замінює digest маніфесту.

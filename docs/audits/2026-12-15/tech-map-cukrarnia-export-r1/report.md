# Техкарти — Цукрарня — порожній Excel

15.12.2026, Europe/Kyiv. Перевірено ERP [dev](https://dev.cukerochka.sbs), фактичний backend `https://dev.cukerochka.sbs/server`, роль ADMIN. Production ERP не тестувався. Контракт: опис користувача та чинна [REQ-MFG-XLSX-TECH-MAPS](../../../REQ-MFG-XLSX-TECH-MAPS.md). Продуктовий код не змінювався.

## Висновок

**Початковий дефект на поточному dev не відтворено.** Справжню локацію знайдено за назвою у каталозі: `2151`, назва має початковий пробіл — ` Цукрарня`. Через бічну панель вибрано цю локацію, залишено стандартні «Активні / Виробництво» без текстових фільтрів, натиснуто «Експорт в Excel».

- Запит списку та запит експорту містять `storageIds=2151`, `isActive=true`, `type=PRODUCTION`.
- API прочитано повністю: 14 сторінок, **1320 карт**. XLSX: **1320 унікальних ID карт, 5617 рядків складових, 235086 байтів**.
- Пропущених або сторонніх ID немає. Аркуш `Тех_карти` має дев'ять очікуваних заголовків. URL і вибрана локація незмінні; повторне читання всього списку підтвердило незмінність даних.
- [Стислий доказ](cukrarnia-read-only-r5/summary.md) · [повні ID й параметри](cukrarnia-read-only-r5/evidence.md) · [оригінальний XLSX](cukrarnia-read-only-r5/cukrarnia.xlsx) · [скріншот перед експортом](cukrarnia-read-only-r5/before-export.png).

Окрема read-only діагностика не створювала даних і не змінювала налаштувань наявної Цукрарні. Вона звіряє повний набір ID; точні значення кожної складової всіх 1320 бізнесових карт окремо не звірялися. Точний склад, кількості, типи, статуси та альтернативи перевірено на ізольованих даних suite.

## Автотести та покриття

Розширено наявні тести без створення дубльованих TC: fixture тепер має `parent → branch → work` та окрему контрольну гілку. Батьківська локація не має власних карт. Перевірка експорту спочатку виконується без додаткових фільтрів, потім за назвою та продуктом. UI реально вибирає батьківську локацію в sidebar; після завантаження перевіряються workspace та URL. При повторному відкритті списку вибір робочої локації більше не залежить від порядку методів.

- [Fixture](../../../../src/main/java/com/erp/fixtures/TechMapExcelFixture.java).
- [API-тести](../../../../src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java).
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java).
- [Read-only діагностика справжньої локації](../../../../scripts/DiagnoseTechMapExport.java).

| AC | TC → метод | Фактичний результат / доказ |
| --- | --- | --- |
| AC-01, завантаження з Техкарт | UI-001 → `techMapsButtonDownloadsFilteredWorkbook`; UI-002 → `parentLocationDownloadsVisibleChildTechMap`; UI-004 → `archivedGroupDownloadsOnlyLatestVersionAfterUiEdit` | PASS: реальні UI-завантаження, скріншоти та XLSX у [dev-r2/results.md](dev-r2/results.md) |
| AC-02, фільтри та порожній відбір | API-001 → `exportsExactRowsForFiltersAndEmptyResult`; UI-001 | PASS: назва, продукт, сировина, категорія, тег, тип, статус; відсутні збіги дають лише заголовки |
| AC-02, ієрархія й початковий дефект | API-002 → `parentLocationExportsSameMatchesAsList`; UI-002 | PASS: дві карти внучатої локації без текстових фільтрів, одна карта після фільтра; контрольна гілка відсутня; [точні запити і рядки](dev-r2/results.md). Додатково справжня Цукрарня — [1320/1320 ID](cukrarnia-read-only-r5/summary.md) |
| AC-02, права | API-003 → `scopedReaderCanExportOwnLocationOnly` | PASS: точний XLSX своєї динамічної локації, 403 без attachment для чужої локації та глобального експорту без права |
| AC-02, актуальна версія групи | API-004 → `exportsOnlyLatestVersionOfArchivedGroup`; UI-004 | PASS за погодженим 14.12 контрактом: до архівації актуальної версії архів порожній; після архівації — лише її ID та вихід 4, історія зберігає обидві версії |
| AC-03, спільний формат двох експортів | UI-003 → `dataExportUsesSameWorkbookContract` | PASS: однакові рядки спільної карти у двох реальних завантаженнях |
| AC-04, структура й склад | API-001/004, UI-001/003/004 → `TechMapExcelAssertions#rows/assertRows` | PASS на власних даних: дев'ять колонок, три типи, обидва статуси, альтернативи, дробові кількості, кілька виходів, точна кратність рядків |

У таблиці скорочення `API-NNN` / `UI-NNN` означають `TC-TM-XLSX-API-NNN` / `TC-TM-XLSX-UI-NNN`. Усі класи присутні в `regression.xml`, `technological-maps.xml`, UI-клас також у `ui.xml`.

Не перевірялися початкове середовище та роль автора повідомлення, якщо вони відрізняються від dev/ADMIN; довільні комбінації всіх фільтрів; точний склад кожної історичної бізнесової карти. Масова вибірка понад 500 карт перевірена read-only діагностикою. Для експорту окремий конкурентний сценарій не додавався: операція читає рецепти, не змінює залишків, резервувань чи спільних лічильників.

## Фактичні запуски

- `tech-map-excel-export`, остаточний **dev-r2: 8 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. [TestNG, XLSX, скріншоти, cleanup](dev-r2/results.md). Ідентифікатор `tech-map-cukrarnia-export-dev-20261215-r2`.
- Початковий **dev-r1: 8 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. Збережено окремо; цей прогін ще не містив посиленого сценарію без текстових фільтрів. [Результати](dev-r1/results.md).
- Остаточний **framework-r2: 191 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [TestNG XML](framework-r2/surefire-reports/testng-results.xml) · [Maven log](framework-r2/maven.log). Попередній framework також мав 191 PASS, збережений у `framework/`.
- Суміжний `resource-excel-export`: **3 PASS / 1 FAIL / 0 SKIP**, configuration failures 0. [Результати](adjacent/results.md) · [аналіз повторних ID](adjacent/duplicates.md).

Основні ключі запуску: `-Denv=dev -Dsuite=tech-map-excel-export -Dtcm.enabled=false -Dtcm.outbox.only=true -Dsuite.artifact.sweep=false`; окремі каталоги Surefire та Allure. Listener створив окремі outbox у штатному тимчасовому каталозі; переданий `tcm.results.dir` ним не використовується. Фактичні outbox збережено як [dev-r2/listener-outbox.md](dev-r2/listener-outbox.md) та [adjacent/listener-outbox.md](adjacent/listener-outbox.md); усі статуси звірено з payload і TestNG. Опублікованим прогонам надано сталі ідентифікатори, відповідність первинним listener UUID записана в цих файлах. Для framework використано підтримуваний suite `framework`, для суміжного — `resource-excel-export`. Одноразові suite XML не створювалися. Результати сформовано з фактичного TestNG XML; компіляція не зараховувалася як PASS.

Під час підготовки read-only скрипта виправлено власні помилки: точний пошук не враховував пробіл у назві; відсутнє кореневе поле `totalPages`; очікування могло перехопити відповідь попереднього workspace. Каталоги `cukrarnia-read-only`, `-r2`, `-r4` збережено як діагностичні спроби, а не продуктові FAIL. `-r3` вже мав 1320/1320 ID; фінальний `-r5` додатково зберіг точні list/export запити до потрібного workspace.

## Окремий дефект суміжної регресії

**Ресурси — глобальний Excel містить повторні ID.**

Кроки: dev, ADMIN → «Експорт даних» → «Ресурси (Довідник)» → «Експорт в Excel» → перевірити унікальність колонки «Ідентифікатор».

Expected: один рядок на ресурс, усі ID унікальні. Actual: файл UI має 17518 рядків даних, 17047 унікальних ID, **471 повторний ID**. Наприклад, ресурс `6346` повторено в рядках Excel **3822 та 5760**. Це порушує контракт експорту ресурсів і може спотворювати підрахунки в Excel.

`TC-RES-XLS-ID-UI-001` → `ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn` — FAIL. [Оригінальний XLSX](adjacent/allure-results/faf0795a-f821-432e-9b28-aa839b55e9d8-attachment.xlsx) · [TestNG та UI-докази](adjacent/results.md). В одному іншому збереженому API-файлі також є 471 повторний ID; API-001 перевіряє лише заголовки й тому коректно має PASS. Файл API-002, що перевіряє унікальність, не містить дублів і має PASS. Неоднакові файли не підмінялися одним результатом.

У доступному backend `ExportDbFacade#createSheetResources` використовує сторінкове читання без явного `Sort` у `PageRequest`. Це можлива причина нестабільності, а не доведена причина на розгорнутому dev; свіжість backend fetch не підтверджена. Продуктовий код і бізнесові assert не змінювалися, незмінний збій повторно не запускався. Зовнішній баг-тікет не створювався.

## Cleanup

Обидва `cleanupExportData` основних прогонів — PASS, вкладення fixture мають `errors=[]`. Карти, ресурси, власні категорії, динамічні локації й читач очищені штатною fixture: архівація перевірена GET, власна категорія видалена з перевіркою відсутності, сесію динамічної ролі відновлено. Обидва `cleanupExportResources` суміжної регресії — PASS. Suite sweep вимкнено; сторонні ID не очищалися. Справжня Цукрарня використовувалася лише для читання.

## Код Forgejo

Обидва remotes перевірені за точними URL, GitLab `origin` не використовувався. Робочі дерева не чисті, тому checkout/merge не виконувалися; локальні зміни й коміти збережено. Прочитано Git-об'єкти `forgejo/develop`, не змінені робочі файли.

| Репозиторій | Робоча гілка / HEAD | Ref для читання / fetch |
| --- | --- | --- |
| [Backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, 102 змінені/нові шляхи | Fetch із `forgejo` після дозволу завершився помилкою автентифікації. Прочитано наявний `forgejo/develop` **`25a41c0cfa534a7bdb401910d7c49c8ff8c92573`**; це не підтверджений сьогодні отриманий SHA. Локальна `develop` `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`: 0 унікальних / 460 відсутніх комітів відносно наявного ref. **Свіжість не підтверджена.** |
| [Frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, 78 змінені/нові шляхи | Fetch успішний. Отримано і прочитано `forgejo/develop` **`01281d414d9293bfe46fb7c00d84322896fa9e80`**. Локальна `develop` `3d7bbc089eb320b8918e7a43f79492023f13a836`: 0 унікальних / 570 відсутніх комітів. Checkout не оновлювався через зміни. |

Початкові sandbox fetch не могли відкрити `.git/FETCH_HEAD`; повторні fetch виконувалися з дозволеним доступом. Прочитано backend `TechnologicalMapExportService`, `TechnologicalMapFacade#augmentWithHierarchy`, `ExportDbFacade#createSheetResources`; frontend `useTechnologicalMapsList`, `StorageContext`. Локальний код не є доказом розгортання; продуктовий висновок вище спирається на фактичні dev-запити та файли.

## TCM та завершення

Синхронізація виконується через AI API саме `http://tcm.local` і `http://localhost:18100`, project 1: MCP налаштовані на старі `tcm.lab` / `localhost:8100` і для цих змін не використовуються. До запису прочитані наявна вимога, 4 AC і 8 кейсів у кожному TCM; preview збережено окремо. Стабільні REQ/AC/TC ID збережено, дублікати не створюються. Контракт не переписано під фактичний стан продукту.

В обох TCM оновлено і повторно прочитано вимогу, 4 AC та 8 автоматизованих кейсів: документація та поля кейсів відповідають джерелам. Основний і суміжний прогони імпортовано з фактичним `environment=dev`; перевірено run items та executionStatus кожного кейса, `matched=8` / `matched=4`, порожні `unmatched` / `outOfScope`, `readbackVerified=true`. Історичні прогони не переписувалися.

| TCM | Вимога та кейси | Основний прогін: 8 PASS | Суміжний: 3 PASS / 1 FAIL |
| --- | --- | --- | --- |
| Production | [REQ та 8 TC](http://tcm.local/features/211), [API-002](http://tcm.local/test-cases/2644), [UI-002](http://tcm.local/test-cases/2647); [read-back визначень](tcm-production-definitions.md) | [603](http://tcm.local/test-runs/603), [read-back](tech-map-cukrarnia-export-dev-20261215-r2-tcm-production-run.json) | [604](http://tcm.local/test-runs/604), [read-back](tech-map-cukrarnia-export-adjacent-dev-20261215-r1-tcm-production-run.json) |
| Stage | [REQ та 8 TC](http://localhost:18100/features/133), [API-002](http://localhost:18100/test-cases/1487), [UI-002](http://localhost:18100/test-cases/1490); [read-back визначень](tcm-stage-definitions.md) | [281](http://localhost:18100/test-runs/281), [read-back](tech-map-cukrarnia-export-dev-20261215-r2-tcm-stage-run.json) | [282](http://localhost:18100/test-runs/282), [read-back](tech-map-cukrarnia-export-adjacent-dev-20261215-r1-tcm-stage-run.json) |

**Роботу агента завершено в описаному scope:** автотести, початковий user flow, суміжна регресія, framework, докази, cleanup, вимоги/кейси/результати й read-back обох TCM підтверджені. **Стан продукту:** початковий дефект порожнього експорту техкарт на dev/ADMIN не відтворено; виявлено окремий дефект у ресурсному експорті. Висновок не поширюється на невідомі середовище, роль або фільтри початкового повідомлення. Окреме обмеження аналізу коду — backend fetch із Forgejo не вдався через автентифікацію, його свіжість не підтверджена.

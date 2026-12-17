# Техкарти — Excel-експорт, 15.12.2026

ERP **dev**: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Фактичні адреси підтверджені логом запуску й API/UI-запитами. Production ERP не тестувалася.

Стан продукту в перевіреному scope: **8 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. Дефектів не виявлено. Перевірено чотири AC: кнопку й реальні завантаження, відповідність фільтрам, спільний контракт двох сторінок, аркуш і всі дев'ять колонок. Повна ERP-регресія та навантажувальний експорт понад 500 карт не запускалися. Свіжість коду Forgejo не підтверджена через помилку авторизації; відповідність dev конкретному SHA не встановлена.

## Зміни тестів і виконання

Розширено наявні [API-тести](../../../../src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java): окремі порожні результати за продуктом, категорією та хештегом на додаток до назви й сировини. Розширено [UI-тести](../../../../src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java): після успішного завантаження змінити назву реальним UI-фільтром, повторно завантажити файл лише із заголовками й перевірити незмінність URL фільтрів. Стабільні TC ID збережені; дублікати класів або кейсів не створювалися.

Перший прогін до цих доповнень: [r1 — 8 PASS](../tech-map-excel-20261215-r1/results.md). Після зміни тестів виконано окремий повний feature-прогін **r2 — 8 PASS** із власним remoteRunId. Історія r1 збережена. [Фактичні результати, screenshots і XLSX](results.md), [TestNG XML](surefire-reports/testng-results.xml), [Maven log](maven.log), [TCM payload](tcm-import.json).

Підтримуваний suite: `tech-map-excel-export`. Обидва класи наявні в `regression.xml` і `technological-maps.xml`, UI-клас також у `ui.xml`. Суміжна регресія в цьому suite охоплює ієрархію workspace, права читача, ізоляцію чужої гілки, редагування/архівацію групи версій та глобальний експорт із «Експорту даних».

Команда: `mvn -o test -Denv=dev -Dsuite=tech-map-excel-export -Duse.database=false -Dtcm.enabled=false -Dtcm.outbox.only=true -Dtcm.remote.run.id=tech-map-excel-20261215-r2 -Dsuite.artifact.sweep=false`, JDK 21, окремі каталоги TestNG/Allure. Після компіляції запущено локальний `framework` через `mvn -o surefire:test -Denv=dev -Dsuite=framework -Dtcm.enabled=false`: **191 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` **PASS** — [доказ](framework-results.md).

## AC → TC → автотест → результат і доказ

Очікування визначає [REQ-MFG-XLSX-TECH-MAPS](../../../REQ-MFG-XLSX-TECH-MAPS.md) за поточним запитом і попереднім документованим уточненням 14.12.2026 щодо актуальної версії групи. Код ERP використано як доказ реалізації, не як джерело зміни бізнес-очікувань.

| AC | TC / метод | Фактичний результат і доказ |
|---|---|---|
| AC-01: кнопка експорту | TC-TM-XLSX-UI-001 / `techMapsButtonDownloadsFilteredWorkbook`; UI-004 / `archivedGroupDownloadsOnlyLatestVersionAfterUiEdit` | **PASS**. Кнопка активна, завантаження справжні. [UI](allure-results/afe6ef49-4b35-4f4f-96a5-42632797e83d-attachment.png), [файл](allure-results/3c3012b4-280c-4fcb-a70d-0d4c668ddc96-attachment.xlsx). |
| AC-02: активні фільтри, тип і статус | TC-TM-XLSX-API-001 / `exportsExactRowsForFiltersAndEmptyResult`; UI-001 | **PASS**. Назва, продукт, сировина, категорія, хештег; активне виготовлення з альтернативами, архівний розбір, активний розкрій; окремі порожні фільтри. [UI без збігів](allure-results/eb818730-70e3-47e6-9cf0-d6ea37647ea1-attachment.png), [XLSX лише із заголовками](allure-results/0511c061-8e14-45ac-a470-b0c737cfba70-attachment.xlsx), [усі точні рядки та запити](results.md). |
| AC-02: локації та доступ | TC-TM-XLSX-API-002 / `parentLocationExportsSameMatchesAsList`; UI-002 / `parentLocationDownloadsVisibleChildTechMap`; API-003 / `scopedReaderCanExportOwnLocationOnly` | **PASS**. Список і Excel батьківської локації містять дочірню карту; чужа гілка відсутня. Створений читач експортує власну локацію, чужа локація та глобальний експорт без права — 403 без attachment. [UI workspace](allure-results/c4b007ed-a9b5-4bda-9bf4-08f2572df30a-attachment.png), [TestNG та GET докази](results.md). |
| AC-02: актуальна версія | TC-TM-XLSX-API-004 / `exportsOnlyLatestVersionOfArchivedGroup`; UI-004 | **PASS**. Зміна виходу 2→4 збережена через API та реальну UI-форму; поки актуальна версія активна, архів порожній. Після архівації — один актуальний ID у списку й складові цього ID в Excel, статус Архівна, вхід 1.5, вихід 4. Старі рецепти збережені GET історії; сусідні карти незмінні. [UI](allure-results/e0207e01-4865-473c-bb49-919adbf644d0-attachment.png), [архівний файл](allure-results/9f0ac881-1190-4502-bf82-9bc0d2c78aa8-attachment.xlsx). |
| AC-03: єдиний експорт двох сторінок | TC-TM-XLSX-UI-003 / `dataExportUsesSameWorkbookContract` | **PASS**. Завантажено два файли через UI, рядки спільної карти однакові, глобальний файл містить усі власні карти трьох типів і обох статусів. [Сторінка Експорту даних](allure-results/60558d3e-2b7b-4230-97ed-6a2882336ab4-attachment.png), [фільтрований файл](allure-results/439cb21b-d74f-4615-9831-8ef49f997ddc-attachment.xlsx), [глобальний файл](allure-results/2b68892e-0847-43c1-86a2-c1aa001cf1b3-attachment.xlsx). У прочитаному коді обидва endpoints викликають спільний `TechnologicalMapExportService.export`. |
| AC-04: аркуш і дев'ять колонок | TC-TM-XLSX-API-001/004, UI-001/003/004 / `TechMapExcelAssertions.rows/assertRows` | **PASS**. Єдиний аркуш Тех_карти; точний порядок ID, Назва, Тип, Статус, Ресурс, Од. виміру, Кількість, Вхід/Вихід, Група альтернатив. Перевірено реальні ID/назви/одиниці, три українські назви типів, обидва статуси, 1.5/0.25/0.75/2/3/4, обидва напрями, дві альтернативи з назвою групи та порожні групи звичайних складових. [Прочитані значення та оригінали файлів](results.md). |

Для кожного релевантного AC виконано зазначені сценарії. Понадсерверна пагінація, навантаження й усі можливі комбінації фільтрів не покриті цим прогоном; PASS не поширюється на них. Експорт не змінює залишки або спільні лічильники, тому окремий конкурентний сценарій не потрібен.

## Cleanup

Обидва `cleanupExportData` — **PASS**, помилки конфігурації відсутні. API-маркер `tm-xlsx-499010f7`, UI-маркер `tm-xlsx-48bf778e`. Карти/ресурси/локації створені динамічно, читач створений для власної локації. Архівацію підтверджено повторними GET; категорії видалені з перевіркою відсутності, тестовий користувач деактивований, тимчасова рольова сесія відновлена. Статичні ID локацій і OWNER_1 не використовуються. Підсумки: [API cleanup errors=[]](allure-results/86fc8708-3e7a-46c3-a4ca-28e2a6e9d696-attachment.txt), [UI cleanup errors=[]](allure-results/e08d23f9-0e7d-4c17-9a15-57f97a2a6fa7-attachment.txt).

## Актуальність SUT

| Forgejo URL | Робоча гілка / HEAD | Локальна develop | Наявний і прочитаний `forgejo/develop` | Результат |
|---|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `921edc24925b650872b91610d01e6d524d0b0042` | Fetch: Credentials are incorrect or have expired; нового SHA немає. Робоче дерево змінене, checkout не оновлювався. |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `a103504ed0ad519709e6a89f930ec3e9a89bf30d` | Fetch: Credentials are incorrect or have expired; нового SHA немає. Робоче дерево змінене, checkout не оновлювався. |

Порівняння локальної develop з кешованим ref: backend 0/458, frontend 0/569 локальних/віддалених комітів. Прочитано `ExportDbController`, `TechnologicalMapExportService`, frontend `useTechnologicalMapsList`, `exportAnalytics`, кнопку `TechnologicalMapsListPage` через `git show`/`git grep`. Однаковий сервіс, поля фільтра й формат підтверджені в прочитаній ревізії; продуктового коду не змінено. Свіжість і deploy SHA не підтверджені.

## TCM і завершення

Використано AI API production `http://tcm.local` і stage `http://localhost:18100`, project 1. MCP фактично налаштовані на `tcm.lab`/`localhost:8100`, тому для цих змін не використовувалися. Токени не додані у звіт або код.

Stage: [вимога](http://localhost:18100/features/133), [кейс API-001](http://localhost:18100/test-cases/by-test-id/TC-TM-XLSX-API-001), [кейс UI-001](http://localhost:18100/test-cases/by-test-id/TC-TM-XLSX-UI-001), усі 8 кейсів, 4 AC й документація оновлені та звірені GET — [readback](tcm-stage-definitions.md). Відсутній раніше UI-004 створено зі стабільним TC ID. Перший [прогін 274](http://localhost:18100/test-runs/274), розширений [прогін 275](http://localhost:18100/test-runs/275); обидва environment dev, кожен 8 PASS, matched=8. [Readback r1](../tech-map-excel-20261215-r1/tech-map-excel-20261215-r1-tcm-stage-run.json), [readback r2](tech-map-excel-20261215-r2-tcm-stage-run.json).

Production: [вимога](http://tcm.local/features/211), [кейс API-001](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-API-001), [кейс UI-001](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-UI-001); 4 AC, документація й усі 8 кейсів оновлені та звірені GET — [readback](tcm-production-definitions.md). Перший [прогін 596](http://tcm.local/test-runs/596), розширений [прогін 597](http://tcm.local/test-runs/597); обидва environment dev, кожен 8 PASS, matched=8, unmatched=[]; результати й актуальні статуси кейсів перевірені GET — [r1](../tech-map-excel-20261215-r1/tech-map-excel-20261215-r1-tcm-production-run.json), [r2](tech-map-excel-20261215-r2-tcm-production-run.json). Історичні прогони не переписувалися.

Перший тривалий процес синхронізації зупинено після перевірки його власного PID; ті самі записи повторно синхронізовано ідемпотентно з кешуванням системного DNS лише в поточному процесі, без зміни endpoint чи системної конфігурації. Фінальний readback підтверджує повне збереження; незавершених змін TCM немає.

**Статус роботи агента: виконано в погодженому scope.** Тести розширено, обидва feature-прогони й framework перевірені, докази збережені, cleanup та синхронізацію обох TCM підтверджено. **Стан продукту: PASS у перевіреному scope на dev; дефектів не виявлено.** Актуальність Forgejo-коду лишається непідтвердженою; для її підтвердження потрібні чинні Forgejo credentials. Твердження про повну ERP-регресію, навантаження або відповідність dev найновішому commit не робиться.

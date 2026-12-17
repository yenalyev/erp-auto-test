# Техкарти: один рядок для групи архівних версій

Дата: 14.12.2026, Europe/Kyiv. ERP **dev**: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Endpoint підтверджено логом BaseTest та фактичними запитами. Production ERP не тестувалася.

## Змінений бізнес-контракт

Користувач повідомив: «тепер версії архівних техкарт не відображаються окремо, вони відображаються одним рядком за аналогією до активних техкарт».

Підтверджена зміна: архівні версії не мають утворювати окремі рядки списку. Вимога відповідності Excel відфільтрованому списку зберігається. Один рядок списку не означає один фізичний рядок Excel: аркуш `Тех_карти` за AC-04 містить окремі рядки складових представницької версії.

Користувач явно підтвердив: **якщо найновіша версія активна, група відсутня в «Архівних»**. Після архівації найновішої версії один архівний рядок представляє її; XLSX містить її ID й склад. Для виходу 2 → 4 це актуальний ID та вихід 4. Попередній ID та рецепт 2 зберігаються в історії, без окремого рядка списку чи експорту.

Результати 12.12.2026 і TCM-прогони [577](http://tcm.local/test-runs/577), [578](http://tcm.local/test-runs/578) належать попередньому контракту. Їх збережено без змін. Новий контракт перевірено окремим прогоном.

## AC → TC → метод → фактичний результат

| AC | TC / метод | Перевірка | Результат |
|---|---|---|---|
| AC-02, AC-04 | TC-TM-XLSX-API-004 / exportsOnlyLatestVersionOfArchivedGroup | Рецепт 2 → 4; один активний рядок та порожній архів до архівації; один архівний рядок актуальної версії та порожній активний відбір після архівації; точні XLSX, обидва рецепти в історії | PASS |
| AC-01, AC-02, AC-04 | TC-TM-XLSX-UI-004 / archivedGroupDownloadsOnlyLatestVersionAfterUiEdit | Реальні редагування, збереження, архівація через меню, перемикання статусів та три завантаження; скріншоти й точний склад XLSX | PASS |
| AC-02, AC-04 | TC-TM-XLSX-API-001 / exportsExactRowsForFiltersAndEmptyResult | Назва, продукт, сировина, категорія, хештег, тип, статус, альтернативи, дробові кількості та порожній результат | PASS |
| AC-02 | TC-TM-XLSX-API-002 / parentLocationExportsSameMatchesAsList | Однакова область батьківської локації у списку та Excel, стороння гілка виключена | PASS |
| AC-02 | TC-TM-XLSX-API-003 / scopedReaderCanExportOwnLocationOnly | Власний XLSX 200; стороння локація й глобальний експорт без права — 403 без attachment | PASS |
| AC-01, AC-02, AC-04 | TC-TM-XLSX-UI-001 / techMapsButtonDownloadsFilteredWorkbook | Справжні UI-фільтри й завантаження; точні рядки та незмінність GET | PASS |
| AC-02 | TC-TM-XLSX-UI-002 / parentLocationDownloadsVisibleChildTechMap | Вибір батьківського workspace та експорт видимої дочірньої карти | PASS |
| AC-03, AC-04 | TC-TM-XLSX-UI-003 / dataExportUsesSameWorkbookContract | Завантаження зі списку й «Експорту даних», однакові рядки спільної карти, власні контрольні карти у глобальному файлі | PASS |

До запуску ці перевірки були позначені запланованими; таблиця вище містить фактичні результати. Підсумок AC-01…04 — **PASS у перевіреному scope**. [Статуси методів, конфігурацій, import payload та повний індекс доказів](tech-map-grouped-archive-dev-20261214-01-results.md).

Динамічно створено 8 локацій, 10 ресурсів, 14 записів техкарт (дві групи мають по дві версії), 2 категорії та одного читача. Підготовка — ADMIN; рольова перевірка — створений читач із доступом лише до власної локації. Обидва tracked cleanup-хуки **PASS**, `errors=[]`: карти/ресурси/локації деактивовані та звірені GET, власні категорії видалені, читач деактивований. Історичні записи рецептів залишені архівними за контрактом API. Дані інших прогонів не змінювалися.

Експорт читає дані; конкурентне редагування та зміни залишків не входять у предмет цієї зміни. Окремий тест перегонів для відбору й експорту не потрібен. Повна ERP-регресія та всі комбінації ролей поза зазначеним scope не запускалися.

## Докази групування й Excel

API: стара версія **6112**, актуальна **6113**, група `a429effa-2cc6-4d37-ac38-9bfa74ca7e8c`; після архівації `visibleIds=[6113]`. UI: актуальна версія **6120**. В обох сценаріях до архівації група відсутня в архівному списку й Excel, після архівації один рядок списку та два рядки складових Excel: вхід **1.5**, вихід **4**, статус **«Архівна»**. Старі ID не експортуються; рецепти 2 і 4 збережені повторними GET.

- [UI: порожній архів, поки актуальна версія активна](tech-map-grouped-archive-dev-20261214-01-evidence/202461e3-ac5e-4bfe-af99-2289d981e997-attachment.png).
- [UI: один архівний рядок групи](tech-map-grouped-archive-dev-20261214-01-evidence/6465bb45-2d92-4793-9093-369ecb24bfd7-attachment.png).
- [UI: XLSX без архівної групи до архівації, 0 рядків](tech-map-grouped-archive-dev-20261214-01-evidence/b09a54ed-8363-4d6c-b08f-75dc2eb9a98c-attachment.xlsx).
- [UI: XLSX актуальної архівної версії, 2 рядки складових](tech-map-grouped-archive-dev-20261214-01-evidence/3165f9bf-6465-4dfe-953c-843e2f6dcb53-attachment.xlsx), [прочитані значення](tech-map-grouped-archive-dev-20261214-01-evidence/7665049b-702a-4173-8a2d-fc0f6c6c6410-attachment.txt).
- [UI: фактичний запит експорту з незмінними фільтрами](tech-map-grouped-archive-dev-20261214-01-evidence/41a07f2a-c744-4333-be59-92b1f3048731-attachment.txt).

## Актуальність прочитаного SUT

| Репозиторій | Робоча гілка / HEAD | Локальна develop | Отриманий і прочитаний Forgejo develop | Результат |
|---|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `981ddcfed605f6f3e02e71ec7e7c062f5ce3c9f6` | fetch успішний; 102 змінених/невідстежуваних записів, checkout не оновлювався |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `4f35925a4a2d23f66a0fc48c043fb4dc3ea8301f` | fetch успішний; 78 змінених/невідстежуваних записів, checkout не оновлювався |

`git log forgejo/develop..develop` порожній для обох репозиторіїв. Читання виконано через `git show` / `git grep forgejo/develop`; продуктові файли й робочі гілки не змінювалися. Відповідність розгорнутого dev отриманому коміту ще не підтверджена.

Прочитаний `TechnologicalMapSpecifications#getByParameters` виключає версію, якщо в групі є новіша, незалежно від її статусу. `TechnologicalMapExportService#writeSheet` викликає цей самий відбір; frontend передає спільні фільтри до списку та експорту. Бізнес-очікування визначає явна відповідь користувача, а код є доказом реалізації.

## Виконання й перевірки тестового коду

Прогін `tech-map-grouped-archive-dev-20261214-01`, підтримуваний suite `tech-map-excel-export`: **8 PASS / 0 FAIL / 0 SKIP**, **0 configuration failures**. Час тестів 146.8 с. Після відповіді користувача AC-02 і два наявні кейси оновлені зі збереженням стабільних ID; зміна asserts обґрунтована новим погодженим контрактом. Тести не вимикалися, повторів для отримання зеленого результату не було.

Framework: **191 PASS / 0 FAIL / 0 SKIP**, configuration failures 0; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` **PASS** — [доказ](framework-results.md). Обидва класи вже включені в `regression.xml`, `technological-maps.xml`, UI-клас також у `ui.xml`.

Команди: `mvn test -Denv=dev -Dsuite=tech-map-excel-export -Dtcm.enabled=false -Dsuite.artifact.sweep=false` та `mvn test -Denv=dev -Dsuite=framework -Dtcm.enabled=false`, із відокремленими каталогами TestNG/Allure. Tracked cleanup увімкнений; suite sweep вимкнений. Результати імпортовано явно після перевірки фактичного виконання.

Змінені активи: [вимога](../../../../docs/REQ-MFG-XLSX-TECH-MAPS.md), [API-тест](../../../../src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java), [UI-тест](../../../../src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/TechMapExcelFixture.java), [page object](../../../../src/main/java/com/erp/pages/TechnologicalMapsListPage.java), [синхронізація TCM](../../../../scripts/sync_tcm_tech_map_excel.py). SUT не редагувався.

## TCM

Production TCM `http://tcm.local`, project 1: [вимога REQ-MFG-XLSX-TECH-MAPS](http://tcm.local/features/211), 4 AC та 8 автоматизованих кейсів збережені й перевірені GET — [readback](tcm-production-definitions.md). Змінені [TC-TM-XLSX-API-004](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-API-004) та [TC-TM-XLSX-UI-004](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-UI-004) мають ті самі стабільні ID. [Стан перед оновленням](tcm-production-preview.md).

Новий [прогін №579](http://tcm.local/test-runs/579), `remoteRunId=tech-map-grouped-archive-dev-20261214-01`, environment **dev**, усі 8 результатів зіставлені, `8 PASS / 0 FAIL / 0 SKIP`. Повторними GET звірено прогін і актуальні статуси всіх кейсів — [імпорт та readback](tech-map-grouped-archive-dev-20261214-01-tcm-production-run.md). Прогони 577/578 не змінювалися.

MCP-адреси залишаються застарілими (`tcm.lab`, `localhost:8100`), тому використано правильний AI API. Stage `http://localhost:18100` знову відхиляє з'єднання (`WinError 10061`); stage-визначення та результати **не синхронізовані**. [Причина, підготовлені активи та процедура повторного запису](tcm-stage-blocker.md).

## Підсумок

Стан продукту: **PASS нового погодженого контракту в перевіреному scope на dev**; дефектів у цьому прогоні не виявлено. Відсутність старої версії у списку/Excel за наявності активної актуальної версії тепер є очікуваною поведінкою. Старі FAIL не переоцінювалися заднім числом.

Стан роботи агента: **частково виконано** лише через недоступний stage TCM. Реалізація тестів, API/UI-ретест і суміжна регресія експорту, framework, cleanup, докази та production TCM завершені. Для завершення повного циклу потрібен доступний stage AI API та синхронізація визначень і фактичного прогону з readback.

# CPMA-6637: категорії служби — ERP dev, 18.12.2026

**Фіча: 20 PASS / 5 FAIL / 0 SKIP серед 25 унікальних автокейсів. Суміжна регресія: 3 PASS. Фінальний framework: 193 PASS / 0 FAIL / 0 SKIP, включно з RegressionSuiteCompletenessTest. Configuration failures=0. Cleanup 38/38 PASS.**

Роботу агента завершено з доведеними дефектами. Стан продукту — FAIL: 11 AC пройшли, 4 AC не прийняті. Фіча не вважається повністю працездатною. Залежні кроки комбінування фільтрів і перевірки значення категорії у файлі не виконані після доведених відмов, перелік нижче.

Середовище: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Preflight `/api/v1/users/me` без сесії → 401; фактичні endpoints додатково зафіксовані runner. Production ERP не використовувався. Дата Europe/Kyiv.

## Контракт, роль та актуальність коду

Очікування взято з повторно наданого опису CPMA-6637 та явних уточнень користувача. Останнє уточнення: **«розглядаємо тільки Керівник локації»**. Позитивний рольовий scope — штатний Керівник локації, призначений лише на власну динамічну службу A. Негативний — така сама роль лише на B або звичайній фізичній локації, без доступу до A. Інші співробітники виключені користувачем; це не пропуск невідомої ролі. ADMIN окремо виконує AC-14 та готує/читає контрольні дані.

Керівники для CPMA-6637 створені без вручну доданих permission keys; збережено role definition, рівно один LOCATION grant та effective permissions. Фізична target, батьківська/контрольна локації та A/B створені fixtures. Суміжні SREQ-сценарії збережені у власному історичному scope: вони використовують чинні scoped permission-передумови і не є додатковим доказом ролі категоризатора.

Останнє явне погодження в цьому чаті: **«200 дозволене; перевірити заборону чужих змін»**. Читання чужого довідника через API не є дефектом; початкові два FAIL з очікуванням 403/404 залишено в історії старого контракту. Поточний AC-13 перевіряє точне читання 200, заборону чужого create/rename/delete/assign та підміни ID, незмінність даних і приховування чужих категорій у власному UI.

[План, усі Forgejo URL/SHA, читання remote develop та первинна матриця](plan.md). Backend fetch/read SHA `1fa6154832c65495bfa6e598225488bc08f5fbcc`; frontend `4b2dbcc4712361db80da59e513691b5a934f024f`. Обидва fetch успішні. Dirty checkout на `codex/planerka` не змінювався; код прочитано через git show/grep remote ref. Свіжий код не доводить його розгортання на dev. Додатковий Claude artifact недоступний, його вміст не вигадувався.

## Реальні виконання та походження ролей

| Прогін | PASS / FAIL / SKIP | Cleanup | Призначення |
|---|---|---|---|
| [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) | 18 / 7 / 0 | 25 PASS | Підтримуваний service-categories suite, 25 кейсів. Build створений до уточнення ролі: UI-002/004/005/006/007/008/013 виконані ADMIN, API-010 — зі scoped permission actor. Їхні рольові результати замінено наступними виконаннями; історію збережено. |
| [cpma-6637-role-regression-20261218-r1](cpma-6637-role-regression-20261218-r1-actual-results.md) | 4 / 0 / 0 | 4 PASS | API-010 під штатними керівниками A/B без ручних прав + 3 суміжні SREQ API сценарії. |
| [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) | 7 / 0 / 0 | 7 PASS | Повторення семи змінених UI-сценаріїв саме під штатним керівником служби. |
| [cpma-6637-api-read-contract-20261218-r1](cpma-6637-api-read-contract-20261218-r1-actual-results.md) | 2 / 0 / 0 | 2 PASS | Паралельний прогін у спільному workspace (11:17:59 EET): API-005/006 за погодженим контрактом 200 read / forbidden mutations. Повторно незалежно прочитані TestNG/Allure, role/grants та cleanup; дубльовані ERP-запити не запускались. |

Фінальний framework після зміни API-005/006: [193 PASS](cpma-6637-api-read-contract-framework-20261218-r1-actual-results.md), завершився 11:18:20 EET; незалежно перевірено збережені TestNG/Allure результати паралельного прогону. Попередні build також мали [193 PASS](cpma-6637-framework-20261218-r2-actual-results.md). Сім UI повторів і API-010 виконано після зміни ролей; незмінні дефектні сценарії повторно не запускались. `javap` підтвердив, що serviceLogin фінального build викликає headLogin. Нові класи не додавались; обидва наявні класи включені до regression/equipment/ui/domain suites.

Основний запуск використовує підтримуваний suite. Одноразові доперевірки використовують дозволений `-Dtest`, без suite listeners; їхні фактичні результати вручну синхронізовані AI API. Одноразові XML не створювались. Чотири файли TestNG містять 38 ERP-виконань (повторення збережені): 31 PASS / 7 FAIL; оцінка 25 унікальних кейсів використовує останню відповідну рольову перевірку та останній погоджений контракт. Два історичні API FAIL не включені до поточних п’яти FAIL.

## AC → TC → результат і доказ

Префікс TC `TC-EQU-SCAT-`. Точний метод, результат і файл виконання кожного TC наведено в наступній таблиці; рядок AC посилається на ці самі TC.

| AC | TC | Підсумок |
|---|---|---|
| AC-01 | API-007, UI-001 | **PASS**  |
| AC-02 | API-001, API-008, UI-002 | **PASS**  |
| AC-03 | API-001 | **PASS**  |
| AC-04 | API-002, UI-003 | **FAIL** API rename/delete PASS; бейдж вітрини FAIL. |
| AC-05 | API-002, UI-004 | **PASS**  |
| AC-06 | UI-005 | **PASS**  |
| AC-07 | API-003, API-010, UI-006 | **PASS**  |
| AC-08 | UI-007 | **PASS**  |
| AC-09 | API-003, UI-007 | **PASS**  |
| AC-10 | UI-008, UI-013 | **PASS**  |
| AC-11 | UI-009, UI-010, UI-015 | **FAIL** Колонка/фільтр і count drilldown FAIL; вибір категорії/без категорії, комбінація з пошуком і звірка filtered count заблоковані відсутніми controls. |
| AC-12 | API-004, API-009 | **PASS**  |
| AC-13 | API-005, API-006, UI-012, UI-014 | **PASS** API read 200 PASS за останнім погодженням; чужі мутації заборонено, незмінні дані; UI ізоляція PASS. |
| AC-14 | UI-015 | **FAIL** ADMIN: відсутні обидва controls. |
| AC-15 | UI-011 | **FAIL** Завантаження й читання XLSX виконані; немає заголовка, тому значення категорії відповідного інвентарного номера далі не перевірено. |

| TC | Автотест / метод | Останній результат і доказ |
|---|---|---|
| TC-EQU-SCAT-API-001 | [ServiceCategoryApiTest.namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-002 | [ServiceCategoryApiTest.renameAndDeleteKeepMarkAndNeighboringEquipment](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-003 | [ServiceCategoryApiTest.mixedAssignAndClearOnlyTouchMarkedUnits](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-004 | [ServiceCategoryApiTest.unmarkAndRemarkNeverRestoreCategory](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-005 | [ServiceCategoryApiTest.locationHeadCanReadServiceCategoryDirectory](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-api-read-contract-20261218-r1](cpma-6637-api-read-contract-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-006 | [ServiceCategoryApiTest.foreignServiceHeadCanReadButCannotMutateCategory](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-api-read-contract-20261218-r1](cpma-6637-api-read-contract-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-007 | [ServiceCategoryApiTest.serviceLocationHeadCanMaintainOwnCategories](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-008 | [ServiceCategoryApiTest.concurrentUniqueNamesStayUniqueAndDistinctNamesPersist](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-009 | [ServiceCategoryApiTest.concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-API-010 | [ServiceCategoryApiTest.markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java) | **PASS** — [cpma-6637-role-regression-20261218-r1](cpma-6637-role-regression-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-001 | [ServiceCategoryUiTest.createSearchAndZeroCount](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-002 | [ServiceCategoryUiTest.blankDuplicateRenameAndCancel](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-003 | [ServiceCategoryUiTest.renameAppearsOnServiceAsset](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **FAIL** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-004 | [ServiceCategoryUiTest.deleteUsedCategoryWithConfirmation](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-005 | [ServiceCategoryUiTest.deleteEmptyCategoryWithoutConfirmation](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-006 | [ServiceCategoryUiTest.mixedBulkShowsWarningAndChangesOnlyTwo](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-007 | [ServiceCategoryUiTest.keepDefaultAndExplicitClear](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-008 | [ServiceCategoryUiTest.inlineCreateSelectsAndAssignsCategory](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-009 | [ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **FAIL** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-010 | [ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **FAIL** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-011 | [ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **FAIL** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-012 | [ServiceCategoryUiTest.locationEditorCannotSeePrivateServiceCategory](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-013 | [ServiceCategoryUiTest.inlineCategoryValidatesBlankDuplicateAndCancel](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-head-ui-20261218-r1](cpma-6637-head-ui-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-014 | [ServiceCategoryUiTest.serviceBDirectoryShowsOnlyOwnCategories](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **PASS** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |
| TC-EQU-SCAT-UI-015 | [ServiceCategoryUiTest.administratorSeesServiceCategoryColumnAndFilters](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java) | **FAIL** — [cpma-6637-dev-20261218-r1](cpma-6637-dev-20261218-r1-actual-results.md) |

## Погоджений API доступ — не дефект

### Читання 200 та заборона чужих мутацій

Кроки: створити категорію A; призначити штатного керівника лише на B або звичайну фізичну локацію; GET `/services/{A}/categories`. Expected за останнім погодженням: 200 із точними категоріями A, без зміни даних. Actual: PASS для обох акторів. Чужі create/rename/delete/assign та чужий ID у власному path відхилено 403/404; контрольні категорії й обладнання незмінні. AC-13; API-005/006 PASS. Попередній висновок про API-витік відкликано.

[Foreign service category access responses](evidence/cpma-6637-api-read-contract-20261218-r1/58823117-6bde-45d8-afee-0cb53f08ed9d-attachment.json)

[Permitted category directory read](evidence/cpma-6637-api-read-contract-20261218-r1/d123d5ff-1531-4301-ad7e-3ddeb03a8037-attachment.json)

## Дефекти

### 1. Вітрина не показує категорію, бейдж і фільтр

Кроки: категоризувати позначене віддалене майно A; керівник A перейменовує категорію через UI й відкриває вітрину; окремо відкрити її ADMIN. Expected: новий бейдж, колонка після загальної категорії, категорійний фільтр. Actual: GET має нову назву, але рядок її не показує; колонка й фільтр мають count=0 в обох ролей. Вплив: неможливо побачити/відфільтрувати внутрішню розмітку. AC-04/11/14; UI-003/009/015, major.

[TC-EQU-SCAT-UI-015 — actual service assets columns and filters](evidence/cpma-6637-dev-20261218-r1/ed436db0-0c04-4a2b-b1be-ce2722b67dfb-attachment.png)

[Service category columns and filters](evidence/cpma-6637-dev-20261218-r1/b5436730-c7d4-4079-a2fb-834f2f6339d2-attachment.json)

### 2. Excel не містить категорію служби

Кроки: керівник A відкриває вітрину з категоризованим майном → Експорт в Excel → прочитати реально завантажений XLSX. Expected: колонка «Категорія служби» та правильна категорія в рядку інвентарного номера. Actual: серед 13 заголовків колонки немає; download і POI parsing успішні. Вплив: внутрішня розмітка губиться у звіті. AC-15; UI-011, major.

[CPMA-6637 downloaded Excel](evidence/cpma-6637-dev-20261218-r1/dbef191b-a46f-4cd1-9299-2b88812f583b-attachment.xlsx)

[Workbook headers](evidence/cpma-6637-dev-20261218-r1/110c4bb8-cabd-4600-ae8f-823e1410cb3d-attachment.txt)

### 3. Count відкриває фізичний список замість вітрини

Кроки: категорія A має count=1 для віддаленої позначеної одиниці; керівник A натискає число у довіднику. Expected: `/equipment/service/assets` з категорійним фільтром і цією одиницею. Actual: `/equipment?serviceCategory={id}`, після завантаження remoteVisible=false. Категорія й майно за повторним GET не змінюються. Вплив: перехід не знаходить позначене майно поза фізичною локацією служби. AC-11; UI-010, major.

[Category count drilldown](evidence/cpma-6637-dev-20261218-r1/247d3cf4-a4e1-42cd-90bd-b7dac568795a-attachment.json)

[TC-EQU-SCAT-UI-010 — count drilldown destination](evidence/cpma-6637-dev-20261218-r1/0ea7a352-4d08-4af9-8b05-615484860dac-attachment.png)

## Cleanup, регресія та межі доказів

Усі 38 per-method cleanup hooks — PASS; configuration failures відсутні, включно з suite teardown. Повторні GET підтвердили видалення власних категорій/майна/отримань, архівовані моделі й динамічні локації, деактивованих акторів. Suite-wide orphan sweep вимкнено; сторонні дані не прибирались. Повні cleanup attachment manifests у чотирьох actual-results.md. Три SREQ регресійні методи — PASS; повна ERP-регресія не запускалась за обмеженим ризиком зміни тестових активів.

Race перевірки API-008/009 — PASS: barrier, прогріта авторизація, перекриття HTTP інтервалів, контрольоване відхилення дубля, збереження різних назв, unmark не відновлює service/category; GET та незмінний сусідній стан. Перекриття клієнтських інтервалів не доводить перекриття транзакцій БД.

Новий API-010 підтвердив категоризацію remote-майна штатним керівником A без equipment.update фізичної target, відмову чужій категорії B, пропуск майна A керівником B та незмінні контрольні бізнес-поля. Старе припущення про заборону CRUD для керівника служби не відновлюється: API-007 та UI-001 PASS.

## TCM: збережене та повторно перевірене

TCM зберігає результати **ERP dev**. Production endpoint `http://tcm.local`, stage `http://localhost:18100`, project 1. Застарілі MCP endpoints не використовувались. Оновлено REQ, 15 AC, 25 ACTIVE automated кейсів з кодом та передумовами; UI-009 прив’язаний до AC-11, незалежний ADMIN UI-015 — до AC-14. Три SREQ результати імпортовано окремо до їхньої вихідної вимоги. Історичні прогони збережені.

### production

[REQ / 15 AC](http://tcm.local/features/239); [readback 28 кейсів і 5 прогонів](production-final-sync-verified.md).

- [cpma-6637-dev-20261218-r1](http://tcm.local/test-runs/789)
- [cpma-6637-role-regression-20261218-r1](http://tcm.local/test-runs/786)
- [cpma-6637-head-ui-20261218-r1](http://tcm.local/test-runs/788)
- [cpma-6637-api-read-contract-20261218-r1](http://tcm.local/test-runs/790)
- [cpma-6637-role-regression-20261218-r1-regression](http://tcm.local/test-runs/787)

Кейси CPMA-6637: [TC-EQU-SCAT-API-008](http://tcm.local/test-cases/3038), [TC-EQU-SCAT-API-009](http://tcm.local/test-cases/3058), [TC-EQU-SCAT-API-006](http://tcm.local/test-cases/3036), [TC-EQU-SCAT-API-005](http://tcm.local/test-cases/3035), [TC-EQU-SCAT-API-010](http://tcm.local/test-cases/3061), [TC-EQU-SCAT-API-003](http://tcm.local/test-cases/3034), [TC-EQU-SCAT-API-001](http://tcm.local/test-cases/3031), [TC-EQU-SCAT-API-002](http://tcm.local/test-cases/3033), [TC-EQU-SCAT-API-007](http://tcm.local/test-cases/3037), [TC-EQU-SCAT-API-004](http://tcm.local/test-cases/3032), [TC-EQU-SCAT-UI-015](http://tcm.local/test-cases/3089), [TC-EQU-SCAT-UI-002](http://tcm.local/test-cases/3039), [TC-EQU-SCAT-UI-010](http://tcm.local/test-cases/3047), [TC-EQU-SCAT-UI-001](http://tcm.local/test-cases/3040), [TC-EQU-SCAT-UI-005](http://tcm.local/test-cases/3043), [TC-EQU-SCAT-UI-004](http://tcm.local/test-cases/3042), [TC-EQU-SCAT-UI-011](http://tcm.local/test-cases/3048), [TC-EQU-SCAT-UI-013](http://tcm.local/test-cases/3059), [TC-EQU-SCAT-UI-008](http://tcm.local/test-cases/3045), [TC-EQU-SCAT-UI-007](http://tcm.local/test-cases/3046), [TC-EQU-SCAT-UI-012](http://tcm.local/test-cases/3049), [TC-EQU-SCAT-UI-006](http://tcm.local/test-cases/3044), [TC-EQU-SCAT-UI-003](http://tcm.local/test-cases/3041), [TC-EQU-SCAT-UI-009](http://tcm.local/test-cases/3050), [TC-EQU-SCAT-UI-014](http://tcm.local/test-cases/3060).

### stage

[REQ / 15 AC](http://localhost:18100/features/169); [readback 28 кейсів і 5 прогонів](stage-final-sync-verified.md).

- [cpma-6637-dev-20261218-r1](http://localhost:18100/test-runs/461)
- [cpma-6637-role-regression-20261218-r1](http://localhost:18100/test-runs/458)
- [cpma-6637-head-ui-20261218-r1](http://localhost:18100/test-runs/460)
- [cpma-6637-api-read-contract-20261218-r1](http://localhost:18100/test-runs/462)
- [cpma-6637-role-regression-20261218-r1-regression](http://localhost:18100/test-runs/459)

Кейси CPMA-6637: [TC-EQU-SCAT-API-008](http://localhost:18100/test-cases/1972), [TC-EQU-SCAT-API-009](http://localhost:18100/test-cases/1992), [TC-EQU-SCAT-API-006](http://localhost:18100/test-cases/1970), [TC-EQU-SCAT-API-005](http://localhost:18100/test-cases/1969), [TC-EQU-SCAT-API-010](http://localhost:18100/test-cases/1997), [TC-EQU-SCAT-API-003](http://localhost:18100/test-cases/1965), [TC-EQU-SCAT-API-001](http://localhost:18100/test-cases/1966), [TC-EQU-SCAT-API-002](http://localhost:18100/test-cases/1968), [TC-EQU-SCAT-API-007](http://localhost:18100/test-cases/1971), [TC-EQU-SCAT-API-004](http://localhost:18100/test-cases/1967), [TC-EQU-SCAT-UI-015](http://localhost:18100/test-cases/2034), [TC-EQU-SCAT-UI-002](http://localhost:18100/test-cases/1976), [TC-EQU-SCAT-UI-010](http://localhost:18100/test-cases/1983), [TC-EQU-SCAT-UI-001](http://localhost:18100/test-cases/1973), [TC-EQU-SCAT-UI-005](http://localhost:18100/test-cases/1977), [TC-EQU-SCAT-UI-004](http://localhost:18100/test-cases/1975), [TC-EQU-SCAT-UI-011](http://localhost:18100/test-cases/1982), [TC-EQU-SCAT-UI-013](http://localhost:18100/test-cases/1993), [TC-EQU-SCAT-UI-008](http://localhost:18100/test-cases/1980), [TC-EQU-SCAT-UI-007](http://localhost:18100/test-cases/1979), [TC-EQU-SCAT-UI-012](http://localhost:18100/test-cases/1984), [TC-EQU-SCAT-UI-006](http://localhost:18100/test-cases/1978), [TC-EQU-SCAT-UI-003](http://localhost:18100/test-cases/1974), [TC-EQU-SCAT-UI-009](http://localhost:18100/test-cases/1981), [TC-EQU-SCAT-UI-014](http://localhost:18100/test-cases/1994).

SUT не редагувався; зовнішні bug issues не створювалися. Незмінні дефектні сценарії не повторювалися заради зеленого результату.

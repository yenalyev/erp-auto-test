# «Обладнання» → «Майно» — dev, 07.12.2026

## Висновок

Фінальний прогін `equipment-rename-dev-20261207-04`: **14 PASS / 2 FAIL / 0 SKIP**, configuration failures **0**. Нові кейси: 6 PASS / 2 FAIL; суміжна підказка: 8 PASS. За [REQ-EQU-NAME](../../REQ-EQU-NAME.md): **5 AC PASS / 2 AC FAIL**, невиконаних AC у переліченому scope немає.

**Робота агента завершена з виявленими дефектами. Стан продукту: перейменування неповне.** Два активні тести правильно залишаються FAIL. Продуктовий код не змінювався. Cleanup і синхронізація обох TCM підтверджені. Це не підтверджує перейменування всіх інших поверхонь продукту.

## Контракт, scope і середовище

Очікування — прямий запит користувача від 07.12.2026. Облік `/equipment` називається «Майно»; пов'язані системні назви використовують новий термін. Технічні ключі, маршрути та дані зберігаються.

ERP UI: https://dev.cukerochka.sbs. Фактичний API, підтверджений запитами: https://dev.cukerochka.sbs/server/api/v1. Production ERP не тестувався.

Перевірено меню, список, створення/скасування, підказку, категорії, моделі, історію, діалоги закріплення/передавання/повернення, вміст XLSX історії та користувацькі назви API-каталогу прав. Нові UI-тести працюють через ADMIN на власних локаціях; суміжна підказка — через ADMIN та динамічного PRIMARY_LOCATION_OWNER.

Поза scope: виробниче обладнання `/planning/equipment` як інша сутність; введені назви та історичні коментарі. Категорія «Виробниче обладнання» є даними довідника й не перейменовується автоматично. Повна RBAC-матриця, усі інші експорти, audit-підписи, валідаційні помилки й решта форм службового майна повністю не охоплені. Залишки терміна в їхньому кешованому коді — підозри, а не додаткові доведені дефекти dev.

Перегони не потрібні: зміна системних назв не змінює спільний стан, нумерацію, залишки або резервування.

## AC → TC → автотест → результат

UI: [EquipmentTerminologyUiTest](../../../src/test/java/com/erp/tests/ui/EquipmentTerminologyUiTest.java). API: [EquipmentTerminologyApiTest](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentTerminologyApiTest.java). Усі UI-тести мають скріншоти; [manifest доказів](equipment-rename-dev-20261207-04-evidence/manifest.json).

- AC-01 → TC-EQU-NAME-UI-001 → `sidebarAndListUsePropertyNameAndKeepRoute`: **PASS**. Натискання «Майно» у меню відкриває `/equipment`; вкладка «Майно», дія «Додати майно».
- AC-02 → TC-EQU-NAME-UI-002 → `createFormAdviceAndCancellationUsePropertyName`: **PASS**. «Нове майно», повна підказка, дві позиції та реальне скасування без бізнес-записів.
- AC-03 → TC-EQU-NAME-UI-003 → `categoriesTabUsesPropertyName`: **PASS**; TC-EQU-NAME-UI-004 → `resourceDictionaryPropertyTabKeepsModelRoute`: **PASS**. Переходи до `/equipment-categories` і `/equipment-models`.
- AC-04 → TC-EQU-NAME-UI-005 → `operationHistoryUsesPropertyTabAndPreservesData`: **PASS**. На вкладці «Майно» є власне отримання.
- AC-05 → TC-EQU-NAME-UI-006 → `assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving`: **PASS**. Усі три діалоги мають нові назви; скасування працює, дані збережені.
- AC-06 → TC-EQU-NAME-UI-007 → `historyExportUsesPropertyColumnAndPreservesOwnRecord`: **FAIL**. Власний запис є в реальному XLSX; системний заголовок залишився «Обладнання».
- AC-07 → TC-EQU-NAME-API-001 → `accessCatalogUsesPropertyNameForEquipmentPermissions`: **FAIL**. Каталог містить старі module/name/description для прав обліку майна.

[TestNG summary](equipment-rename-dev-20261207-04-summary.json) містить фактичні методи, час і config-статуси. [Import payload](equipment-rename-dev-20261207-04-import.json) містить результати й причини FAIL. Allure та TestNG збігаються: 14 passed, 2 failed, немає broken/skipped.

## Дефект 1 — старий заголовок у XLSX історії майна

Кроки: ADMIN обирає власну локацію → «Історія операцій» → «Майно» → «Експорт» → відкриває завантажений XLSX.

Expected: системна колонка «Майно», записи збережені.

Actual: друга колонка — «Обладнання»; власне отримання наявне. Вплив: непослідовна термінологія у документах; втрати даних не виявлено.

Доказ: [фактичний XLSX](equipment-rename-dev-20261207-04-evidence/TC-EQU-NAME-UI-007-02.xlsx), TC-EQU-NAME-UI-007 FAIL. Кешований backend `EquipmentHistoryExportService` задає `.addHeader("Обладнання", 35)`.

## Дефект 2 — старі назви в каталозі прав

Кроки: ADMIN виконує `GET /server/api/v1/access/catalog` → вибирає ключі `equipment.*` та `equipment-category.*`.

Expected: module=«Майно», name/description використовують новий термін; технічні ключі збережені.

Actual: module=«Обладнання»; наприклад, `equipment.read`: name=«Переглядати обладнання», description=«Сторінка «Обладнання»». Вплив: стара назва в джерелі каталогу прав; обхід прав не перевірявся й не стверджується.

Доказ: [фактичний каталог](equipment-rename-dev-20261207-04-evidence/TC-EQU-NAME-API-001-01.md), TC-EQU-NAME-API-001 FAIL. Кешований backend: `PermissionCatalog.M_EQUIPMENT` та визначення відповідних прав.

## Автотести та суміжна регресія

- Підтримуваний suite `equipment-terminology`: 7 нових UI + 1 новий API + 8 наявних `EquipmentKindHintUiTest`. Обидва нові класи включено до `regression` і `equipment`, UI-клас — також до `ui`.
- Остаточний framework suite: **191 PASS / 0 FAIL / 0 SKIP**, config failures 0. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` PASS. [Summary](equipment-rename-framework-20261207-04-summary.json).
- Локальні DOM-контракти `PageObjectContractTest`: **27 PASS / 0 FAIL / 0 SKIP**. [Summary](equipment-rename-pageobjects-20261207-01-summary.json).
- Оновлено спільні UI-назви, селектор скасування та очікування запиту лише за зміни пошуку. Тестовий DTO має provider, fixture передає VOLUNTEER за контрактом реальної форми.
- Повна ERP-регресія та збереження двох одиниць TC-UI-EQ-002 не запускалися. Тому ширший AC-04 REQ-EQU-HINT щодо збереження не оголошується повністю ретестованим: тут підтверджені читабельність і скасування.

## Історія виконань

Початкові компіляційні спроби не виконували тести й не зараховані як FAIL ERP.

- `...-01`: 7 PASS / 1 FAIL / 6 SKIP; setup failure через відсутній provider; наявний тест скасування шукав старий LINK. Cleanup PASS.
- `...-02`: 8 PASS / 1 FAIL / 5 SKIP; незмінний пошук помилково чекав запит, telemetry analytics/page-view помилково зараховувалася до бізнес-записів і спричинила config failure. Cleanup PASS.
- `...-03`: 12 PASS / 2 FAIL / 0 SKIP; подвійний Escape не закрив батьківську картку, а scan включав option із даними категорії. Обидві помилки автотесту виправлено. Cleanup PASS.
- `...-04`: 14 PASS / 2 FAIL / 0 SKIP; config failures 0. Два FAIL — доведені продуктові дефекти. Подальші незмінні повтори не виконувалися.

Для кожної фактичної спроби збережено окремі summary/import і TCM-прогони. Ранні FAIL/SKIP позначені `TEST_AUTOMATION_ERROR`, фінальний прогін містить продуктові дефекти. Повторний імпорт фінального remoteRunId не створив дубль.

## Ізоляція та cleanup

`EquipmentCommentFixture` створила власні root/source/target/supplier, категорію, співробітника й три одиниці з маркером `eqcomment-c0de932a`: основні 3342/3343 та контрольну 3344. Нові тести не використовують OWNER_1 або фіксовані локації.

Після кожного UI-сценарію повні GET-snapshot усіх трьох одиниць незмінні; бізнес-запитів запису немає. Telemetry переглядів не є зміною бізнес-даних. `cleanupOwnedWorkspace` PASS: одиниці списані, моделі архівовані, власні категорія/співробітник прибрані, локації архівовані й повторно прочитані з active=false. Невідомі дані не видалялися. Suite teardown PASS; config failures немає.

## Актуальність SUT

Fetch Forgejo не пройшов через автентифікацію; **свіжість коду не підтверджена**. Обидва дерева мали сторонні зміни й залишені без змін. Локальні develop не мають власних комітів відносно кешованих Forgejo ref (backend 0/390, frontend 0/497), checkout не оновлювався.

- Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Новий SHA не отримано. Кешований і фактично прочитаний `forgejo/develop`: `d500957702f88c62ecb43fce12e7dceef644abf3`.
- Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Новий SHA не отримано. Кешований і фактично прочитаний `forgejo/develop`: `c77c841877311e6c279a0a268de9383c8d90e887`.
- [Запис ревізій](equipment-rename-source-revisions-20261207-01.json). Висновок про dev ґрунтується на виконанні, а не лише на локальному коді.

## TCM

Початкове блокування автоматичної перевірки усунуте явним підтвердженням користувача: production/stage адреси — ті самі його TCM-сервіси, наявні токени дозволені. Секрети не зберігалися в артефактах.

- Production: [REQ-EQU-NAME, 7 AC і 8 кейсів](http://tcm.local/features/215), [фінальний прогін фічі: 6 PASS / 2 FAIL](http://tcm.local/test-runs/495); [оновлена підказка](http://tcm.local/features/165), [8 PASS підказки](http://tcm.local/test-runs/502).
- Stage: [REQ-EQU-NAME, 7 AC і 8 кейсів](http://localhost:18100/features/143), [фінальний прогін фічі: 6 PASS / 2 FAIL](http://localhost:18100/test-runs/197); [синхронізована підказка](http://localhost:18100/features/144), [8 PASS підказки](http://localhost:18100/test-runs/204).

В обох TCM перевірено документацію, AC, automation links і всі 16 фінальних статусів кейсів. Історія: по 8 окремих записів (4 фактичні спроби × 2 feature scopes); незмінні remoteRunId забезпечують ідемпотентність. REQ-EQU-HINT зберігає також історичний DRAFT бізнес-уточнення класифікації; він не активувався й не отримував вигаданого результату.

Readback: [production — історія](equipment-rename-tcm-prod-all-runs.json), [production — кейси](equipment-rename-tcm-prod-final-cases.json), [stage — історія](equipment-rename-tcm-stage-all-runs.json), [stage — кейси](equipment-rename-tcm-stage-final-cases.json). Тести фічі й результати прив'язані до ERP dev, незалежно від середовища TCM.

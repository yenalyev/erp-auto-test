# CPMA-5854 — Масове редагування майна

Прогін: cpma-5854-20261211-01, 11.12.2026, Europe/Kyiv. ERP: **dev**, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

## Статус

Повний suite CPMA-5854: **7 PASS / 2 FAIL / 0 SKIP**, configuration failures — **0**. Обидва FAIL підтверджують дефекти продукту. Додатковий ретест сортування після завершення reload і перевірки GET — **1 FAIL / 0 SKIP**, конфігураційних збоїв немає. Framework — **191 PASS / 0 FAIL / 0 SKIP**; `RegressionSuiteCompletenessTest` PASS.

Остаточна суміжна регресія кількості: **9 PASS / 0 FAIL / 0 SKIP**, configuration failures — **0**. Попередні 2/7 та 8/1 стосувалися застарілої підготовки тестів; історія збережена окремо. Продукт має **два підтверджені дефекти CPMA-5854**; їх не виправляли й не приховували зміною очікувань.

**Роботу агента завершено: виявлено дефекти.** Погоджений scope виконано, докази й історія збережені, cleanup підтверджено, вимоги/кейси/фактичні результати синхронізовані й повторно прочитані в обох TCM. Повністю справною фічу не оголошуємо.

## Підтверджені дефекти

### Довга назва розтягує вміст за межі модалки

- Кроки: створити модель із назвою приблизно 120 символів, вибрати її разом з іншими позиціями, відкрити «Редагувати вибране». Перевірено 10 позицій / 11 одиниць у viewport 1280×720.
- Expected: довга назва обрізана з … усередині рядка; кількість праворуч, бейджі й кнопки залишаються в модалці.
- Actual: права межа модалки **864 px**, рядка **1428.0625 px**, radiogroup **1441.0625 px**. Сам CSS `text-overflow: ellipsis` присутній, але не забезпечує потрібної геометрії. Частина вмісту виходить за межі вікна.
- Вплив: довгі назви погіршують доступність лічильників, джерел і дій редагування. Асерт очікуваних меж збережено як FAIL; SUT не виправлявся.
- Докази: [згорнута модалка](final-evidence/e8d0a18d-e0d2-4e07-a6d9-0aadf1806e8e-attachment.png), [розгорнута модалка](final-evidence/9df25d7c-8f2d-4418-ae24-f247c9df34b5-attachment.png), [вимірювання](final-evidence/989afb92-98d7-4e15-86c8-8e861b43e8a0-attachment.txt.md).

### Після масового збереження скидається сортування

- Кроки: вибрати дві моделі / три одиниці різних джерел, застосувати пошук і «Назва DESC», змінити джерело на «Інше (волонтери, тощо)», зберегти.
- Expected: reload зберігає `sort=name,DESC,ignorecase`, усі фільтри та очищає вибір.
- Actual: PUT успішний, toast показаний, вибір знятий, пошук і статуси лишаються; reload використовує **`sort=name,ASC,ignorecase`**. Повтор підтвердив те саме після повного завершення завантаження таблиці.
- Повторні GET перед FAIL підтвердили VOLUNTEER у всіх трьох вибраних одиниць, незмінність інших бізнес-полів і контрольної одиниці. Вплив: після збереження користувач втрачає обраний порядок.
- Докази: [стан після завершеного reload](sort-confirm-evidence/648c3e69-6196-47d9-9992-604cf8933a68-attachment.png), [точні query та результат](sort-confirm-results-payload.md), [TestNG](sort-confirm-evidence/testng-results.xml.md).

## Контракт і межі

[Погоджені REQ/AC](../../../REQ-EQU-BULK-EDIT.md). Код продукту не змінювався. Тести створюють лише марковані одиниці, отримання, моделі, категорії, акторів і динамічні локації; cleanup використовує tracked fixtures і повторний GET. Suite sweep сторонніх залишків вимкнено.

UI error handling перевіряється контрольованою HTTP 500 без передавання запиту на сервер. Це не доказ rollback транзакції сервера. Серверні відмови з валідною сусідньою одиницею перевіряються окремо прямим API. При timeout після відправлення запиту гарантію «жодну не змінено» без повторного GET не робимо.

Конкурентне редагування є релевантним ризиком атомарності. Два запити запускаються через barrier після прогрівання авторизації. Перевіряється HTTP-перекриття, єдине фінальне джерело та незмінність контрольних даних; перекриття транзакцій БД цим не доводиться.

## Актуальність коду

- Backend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, branch отримання `develop`. Fetch успішний після надання sandbox-доступу. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Отримана і фактично прочитана ревізія `7fec9a7bb71f158c308aa087775209f2a8eb5c1c`. Локальний develop відстає на 441 коміт, локальних комітів поза Forgejo develop немає. Checkout не оновлювався через брудне робоче дерево; читання через `git show/grep forgejo/develop`.
- Frontend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, branch отримання `develop`. Fetch успішний. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Отримана і фактично прочитана ревізія `c1b860b758028852da11ae7037596b1ad192cab6`. Локальний develop відстає на 548 комітів, локальних комітів поза Forgejo develop немає. Checkout не оновлювався через брудне робоче дерево; читання через `git show/grep forgejo/develop`.

Свіжий код не доводить його розгортання на dev.

## Трасування AC → TC → метод → результат

- **AC-01 — PASS підперевірок.** TC-EQU-BULK-UI-001 `groupedCountCollapsedListScrollAndReopen`: N=11, олівець, контур, позиція праворуч перевірені до незалежного layout FAIL. UI-002 `commonProviderPrefillAndDirtyState`: поріг однієї одиниці. UI-005 `readerCannotSeeBulkEditAction` PASS; API-003 `scopedPermissionsRejectEntireMixedSelection` PASS для LOCATION, 400 з інвентарним номером забороненої одиниці та 403 читачеві.
- **AC-02 — FAIL.** UI-001: summary 10 позицій / 11 од., 3 видимі рядки, «Ще 7 позицій…», розгортання, max-height ≤197 px, реальна прокрутка й повторне відкриття згорнутим — пройдено. UI-002 PASS для 1 та рівно 3 позицій. Довга назва й бейджі виходять за межі модалки, тому повний AC не виконано. [TestNG](final-evidence/testng-results.xml.md).
- **AC-03 — PASS підперевірок.** UI-002 PASS: спільне МОУ, темний бейдж, ✓, лічильник, один radio та dirty state. UI-003: різні джерела, 2+1 одиниці, жодного початкового вибору, правильна підказка, Save disabled до зміни — пройдено до незалежного sort FAIL. [Скрін різних джерел](sort-confirm-evidence/8d09b466-94f0-4e33-a958-314cdbd85ea0-attachment.png).
- **AC-04 — FAIL частини сортування; збереження та ізоляція PASS.** API-001 `changesOnlyProviderForEverySelectedUnit` PASS: повторний GET усіх вибраних, контроль на своїй і окремій локації, повторний no-op PUT і один ID. UI-003 `mixedProvidersSaveAndPreserveFiltersAndSort`: PUT/toast/очищення вибору PASS; у цільовому ретесті GET та ізоляція PASS, query зберігає фільтри, але скидає DESC → ASC. [Повтор](sort-confirm-results-payload.md).
- **AC-05 — PASS у виконаних типах відмов.** API-002 `invalidRequestChangesNoUnits`: 400 для невалідного/відсутнього джерела та порожнього вибору, 404 для невідомого ID з валідною сусідньою одиницею; snapshots незмінні. API-003 — атомарна відмова змішаного доступу. UI-004 `rejectedSaveKeepsDialogSelectionAndSupportsRetry` PASS: контрольована HTTP 500, inline помилка, збереження вибору, незмінні GET до повтору, реальний успішний retry. Штучний збій БД після частини записів не ін'єктувався; UI interception не є доказом такого rollback.
- **AC-06 — PASS.** API-004 `concurrentBatchesPreserveAtomicProvider`: однакові та різні джерела одного набору, barrier, виміряне HTTP-перекриття, єдине фінальне джерело успішного запиту, контроль незмінний. Перекриття транзакцій БД не доведено.

Початкові чотири чекбокси користувача: згортання/прокрутка — перевірено; спільні/різні джерела — перевірено; зміна лише джерела всіх вибраних — перевірено; атомарність відхилених запитів — перевірено для вказаних негативних сценаріїв. Додаткові обов'язкові вимоги опису (довга назва в межах модалки та збереження сортування) мають доведені дефекти.

## Запуски

- Компіляція: `mvn test-compile -DskipTests -Denv=dev` — BUILD SUCCESS після виправлення власного імпорту `GrantScopeKind`.
- Фіча: підтримуваний `equipment-bulk-edit`, `use.database=false`, `tcm.outbox.only=true`, `tcm.enabled=false`, `google.sheets.enabled=false`, `suite.artifact.sweep=false`. Історія: [01 — 5 PASS/4 FAIL тестової підготовки](initial-results-payload.md), [02 — 8 PASS/1 FAIL селектора](retest-results-payload.md), [03 — 7 PASS/2 FAIL продукту](final-results-payload.md). У 03 додано перевірку фактичних меж, яку візуальні докази виявили відсутньою у 02. Неповний старий PASS не використовується як доказ виконання геометрії.
- Цільовий ретест UI-003 через підтримувану діагностику `-Dtest=EquipmentBulkEditUiTest#mixedProvidersSaveAndPreserveFiltersAndSort`: окремий [04 — 1 FAIL](sort-confirm-results-payload.md), після завершення reload й успішних GET ізоляції. Listeners suite не завантажуються; результат опубліковано явно.
- Framework після остаточних змін тестового коду: `framework` suite — 191 PASS; [TestNG](framework-complete-evidence/testng-results.xml.md), `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` PASS. Негативні schema/cleanup повідомлення в логах framework є очікуваними сценаріями mock-тестів; ERP configuration failures — 0.
- Суміжна регресія `equipment-quantity`: [початкові 2 PASS/7 FAIL](adjacent-initial-results-payload.md) через відсутнє provider; [другі 8 PASS/1 FAIL](adjacent-retest-results-payload.md) через очікування старого endpoint. Виправлено тільки валідну підготовку GOVERNMENT/МОУ та очікування фактичного UI `POST /equipment/receipts`. Очікування кількості, мінімуму, унікальних номерів та ізоляції не змінені.
- Остаточний `equipment-quantity` — [9 PASS / 0 FAIL / 0 SKIP](adjacent-verified-results-payload.md), [TestNG і конфігурація](adjacent-verified-evidence/testng-results.xml.md). Усі три параметри невалідної кількості, конкурентна генерація номерів, мінімум UI та змішане отримання з трьох копій і однієї серійної одиниці пройшли.
- Окрема спроба старту Maven була відхилена парсером PowerShell (`Unknown lifecycle phase .database=false`), жодних тестів або даних у ній не створено. Наступний запуск використовує коректно quoted `-D` аргументи.

## TCM

Production `http://tcm.local`, stage `http://localhost:18100`, project 1. Конектори налаштовані на інші адреси (`tcm.lab`, `localhost:8100`), тому використовується AI API саме погоджених адрес із відповідними токенами без їх виведення. Пошук за `5854`, `масове редагування`, `TC-EQU-BULK` не знайшов існуючих кейсів; створення/оновлення виконується зі стабільними ID та readback. Неперевірені PASS не публікуються.

- [Production: REQ/6 AC/9 кейсів](http://tcm.local/features/221); [stage: REQ/6 AC/9 кейсів](http://localhost:18100/features/153). `automation=true`, стабільні TC ID, зв'язки й збережені поля перевірено GET: [production](production-definitions.md), [stage](stage-definitions.md).
- Фіча 01: production [564](http://tcm.local/test-runs/564), stage [261](http://localhost:18100/test-runs/261). Фіча 02: production [565](http://tcm.local/test-runs/565), stage [262](http://localhost:18100/test-runs/262).
- Фінальний повний прогін 03: production [566](http://tcm.local/test-runs/566), stage [263](http://localhost:18100/test-runs/263) — **7 PASS/2 FAIL**; усі 9 статусів звірено GET.
- Цільове підтвердження сортування 04: production [567](http://tcm.local/test-runs/567), stage [264](http://localhost:18100/test-runs/264) — тільки один фактично виконаний FAIL; повний прогін не переписано.
- Суміжні AC-04–06 та 7 кейсів REQ-EQU-002 синхронізовано з production у stage, де вони були відсутні. Бізнес-очікування скопійовані без змін; уточнена тільки валідна передумова джерела МОУ. [Readback 14 записів](adjacent-definitions.md). Три варіанти параметризованого API-кейсу агрегуються за найгіршим статусом, тому 9 TestNG-виконань відповідають 7 TCM-кейсам.
- Історія суміжної регресії: production [568](http://tcm.local/test-runs/568) / [569](http://tcm.local/test-runs/569); stage [265](http://localhost:18100/test-runs/265) / [266](http://localhost:18100/test-runs/266). Фінальний PASS-прогін: production [570](http://tcm.local/test-runs/570), stage [267](http://localhost:18100/test-runs/267) — **7 PASS у TCM = 9 PASS TestNG**, readback усіх статусів підтверджено. [Production readback](production-cpma-5854-dev-20261211-adjacent-03-verified-results.md), [stage readback](stage-cpma-5854-dev-20261211-adjacent-03-verified-results.md).

## Cleanup

У всіх завершених ERP-прогонах configuration failures — 0, зокрема cleanup навіть після FAIL. Власні отримання й одиниці видалені (повторний GET 404), моделі ARCHIVED з нульовою кількістю, категорії видалені, динамічні локації архівовані з GET `active=false`, актори деактивовані з GET `enabled=false`. Приклади й повні IDs — attachments `Equipment quantity cleanup` у каталогах доказів; жодного глобального sweep чи видалення невідомих даних.

Звірено cleanup-докази: повний фінальний suite — 9 attachments з `errors=0`, цільовий повтор — 1 з `errors=0`, суміжний фінальний suite — 2 з `errors=0`. Скан доказів не знайшов маркерів облікових секретів. Синхронізація останнього суміжного прогону завершена й перевірена GET.

## Змінені активи та scope

- [API тести](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentBulkEditApiTest.java), [UI тести](../../../../src/test/java/com/erp/tests/ui/EquipmentBulkEditUiTest.java), [ізольована fixture](../../../../src/main/java/com/erp/fixtures/EquipmentBulkEditFixture.java), [Page Object модалки](../../../../src/main/java/com/erp/pages/EquipmentBulkEditDialog.java).
- Endpoint SSOT і явна стратегія payload; підтримуваний [suite equipment-bulk-edit](../../../../src/test/resources/suites/equipment-bulk-edit.xml), реєстрація в `equipment`, `ui`, `regression`.
- Суміжні тестові адаптери: `EquipmentQuantityFixture`, `EquipmentCreatePage.selectProvider`, `EquipmentQuantityUiTest`; актуалізовано тільки валідну підготовку й фактичний endpoint.
- [Відтворювана синхронізація TCM](../../../../scripts/sync_tcm_equipment_bulk_edit.py). Усі текстові докази збережено як Markdown, зображення — PNG; історичні прогони не переписані.
- Повну ERP-регресію не запускали: scope — масове редагування та зачеплена кількість/групування, без змін SUT. Внутрішній збій БД, усі варіанти статусів майна та всі можливі довідникові джерела окремими payload не перебиралися. Ці межі не приховують підтверджені FAIL і не є заявою про повну відсутність інших дефектів.

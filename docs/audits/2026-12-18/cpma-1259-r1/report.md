# CPMA-1259 — документообіг накладних — dev — 2026-12-18

Роботу завершено з виявленими дефектами. **Актуальні стани 50 кейсів: 48 PASS / 2 FAIL / 0 SKIP.** Продукт не відповідає AC-02 та AC-05; повну готовність фічі не підтверджено. Подальші кроки двох сценаріїв заблоковано доведеними продуктовими дефектами.

## Контракт і середовище

Джерело — повний текст Jira CPMA-1259, повторно наданий користувачем 2026-12-18 (reporter vector, створено 2026-12-03). Сім критеріїв та інтерфейс зіставлено зі стабільними AC-01…08 у [вимогах](../../../REQ-SUPPLIER-INVOICE-FLOW.md); чинні AC-09…12 перевірено як суміжну регресію. Код і фактичну відповідь ERP не використовували для послаблення бізнес-очікувань.

ERP frontend: `https://dev.cukerochka.sbs`, backend: `https://dev.cukerochka.sbs/server`. До запуску frontend повернув 200, неавторизований GET `/api/v1/users/me` — 401. Sandbox не дозволяв DNS та запис кешу Maven; повторні запуски поза sandbox підтвердили доступ. Production ERP не тестувалося. Розгорнуту ревізію dev не підтверджено.

Позитивні сценарії виконувалися як ADMIN; негативні — anonymous та створений користувач з правами лише на власну динамічну локацію. Перевірено ізоляцію постачальників, документів, сусідніх ресурсів та запасів. Повну матрицю всіх бізнес-ролей не заявляємо.

## Виконання та перевірка тестового коду

| Прогін | Фактичні TestNG результати | Configuration failures | Cleanup |
|---|---|---|---|
| [r1: повний supplier-invoices](cpma-1259-dev-20261218-r1-evidence.md) | 47 PASS / 3 FAIL / 0 SKIP: два продуктові, один технічний | 0 | 50 PASS |
| [r2: три посилені preview-кейси](cpma-1259-dev-20261218-r2-evidence.md) | 2 PASS / 1 FAIL / 0 SKIP: помилка нового DatePicker assert | 0 | 3 PASS |
| [r3: Excel обладнання після виправлення assert](cpma-1259-dev-20261218-r3-evidence.md) | 1 PASS / 0 FAIL / 0 SKIP | 0 | 1 PASS |
| Актуальні 50 TC за останнім виконанням | **48 PASS / 2 продуктові FAIL / 0 SKIP** | 0 | **54 із 54 hooks PASS** |

Технічний FAIL r1 (`TC-SIF-UI-002`) — `NoClassDefFoundError: InvoiceImportPage`: паралельна перекомпіляція агентом тимчасово прибрала клас з загального `target`. У r2 використано окрему копію скомпільованих класів; кейс пройшов із додатковими перевірками номера та дати. FAIL r2 (`TC-SIF-UI-004`) — `hasValue` було помилково застосовано до кнопки DatePicker. Виправлено на перевірку видимого `dd.MM.yyyy`; r3 PASS. Обидві помилки агента та їх початкові FAIL збережені у звітах і TCM.

Після остаточної зміни Java виконано framework suite: 192 PASS / 1 FAIL. Єдиний FAIL — перевірка повноти встигла побачити паралельно створений `TransportRequestRoleTest` до його реєстрації іншою роботою. Реєстрацію вже оновлено; окремий повтор `RegressionSuiteCompletenessTest` дав 1 PASS. **Для фінального коду підтверджено всі 193 перевірки**; [історія та фінальний доказ](framework-final.md). Початковий [framework suite](framework.md) також мав 193 PASS. Транспортні файли цим завданням не змінювалися.

Використано чинний suite `supplier-invoices`; r2 — група `supplier-invoice-preview`, r3 — `supplier-invoice-equipment-preview`. Повтори виконано через `mvn surefire:test` з окремими перевіреними скомпільованими каталогами, без тимчасових suite XML. Listener зберігав outbox; публікація TCM виконувалася після звірки TestNG/Allure. Повну ERP-регресію не запускали: змінено лише тестові активи документообігу; усі суміжні AC-09…12 включено в основний suite. Python-скрипти пройшли `py_compile`, змінені активи — `git diff --check`.

Версії тестів: [r1 SHA-256](r1-test-source-hashes.md), [r2 SHA-256](r2-test-source-hashes.md), [фінальний код r3 SHA-256](final-test-source-hashes.md). Сильніші UI-assert виконано саме в r2/r3; їх наявність у фінальному файлі не приписується r1.

## Покриття базових AC

Усі ID нижче мають префікс `TC-SIF-`. [Повна таблиця 50 кейсів AC → TC → метод → результат → доказ](coverage.md).

| AC | TC та ключові методи | Фактичний висновок |
|---|---|---|
| AC-01: товар і документ разом | API-001 `goodsAndInvoiceAreSavedTogether`, API-010 `equipmentSerialAndAccountingNamePersistWithInvoice`; UI-002 `excelPreviewAndReceiveSaveInvoiceTogether`, UI-004 `equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation` | PASS: реальні Excel uploads, preview, номер/дата, кількості, serial, бухгалтерські назви, повторні GET документа й покриття. Фінальні UI — r2/r3. |
| AC-02: товар перший | API-002/004/009/013/014/015/030; UI-006 `controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview` | **FAIL API-015**: неоднозначну одиницю вибрано автоматично. Інші перевірки PASS, включно з датонезалежним дублем, loaded preview, serial, конкурентністю та новим `supplierScopesDuplicateNumbersCandidatesAndMatches`. |
| AC-03: документ перший | API-003 `draftIsReadBackAndCoversReceiptsOnDifferentDays`; UI-001 `draftCreatedThroughUiReopensFromRegistry`, UI-005 `receivingFromInvoicePrefillsOnlyOutstandingQuantity` | PASS: чернетка, реєстр, залишок 5 після 3/8, та сама накладна, різні дні. |
| AC-04: розбіжності | API-005 `unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability`; API-029 / UI-018 — незалежна ідентифікація моделі | PASS: оригінальна назва, NEEDS_IDENTIFICATION, 2/4 з обох сторін, unlink повертає available=4, MATCH_REMOVED в історії. |
| AC-05: комплекти | API-011 `kitUsesReceivedTemplateVersionAndClosesAfterLatePart`, API-012 `kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart`; UI-008 `kitCompositionPopupReturnsAndLatePartClosesInvoice` | **FAIL API-012**: неповний комплект без шаблону відхилено. Шаблон v1 після створення v2, пізня складова того самого комплекту, попапи/повернення та закриття — PASS. |
| AC-06: окреме закриття | API-002/003/006, API-011, UI-008 | PASS у виконаних гілках: надходження COVERED, накладна ENTERED до повного покриття/комплектації; передчасне закриття відхиляється. Гілка комплекту без шаблону частково заблокована API-012. |
| AC-07: виправлення | API-007 `reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory`, API-005; UI-003 `reopenedCardSupportsAddingAndRemovingPositions` | PASS: додавання/видалення, звільнено тільки 2, збережено matched=3 іншого рядка, причина та історія дій. |
| AC-08: інтерфейс | UI-001/006/007/008; API-008 — права | PASS у виконаному scope: чотири статуси, причина уваги, дія кожного власного рядка, попапи та повернення. Переглянуто скріншоти реєстру й комплекту. |

Невиконані подальші кроки через дефекти: API-015 не дійшов до ручного вибору другої одиниці; API-012 не дійшов до приймання пізньої складової, перевірки погодженого складу після цього та закриття комплекту без шаблону. Ці кроки залишені в runnable автотестах; очікування не послаблено, тести не вимкнено.

Суміжні AC-09…12: поля рядка, ручна сума з/без ціни, нова модель/ідентифікація/права, конфлікти редагування та адаптивність — PASS у запущених кейсах. Попередній дефект редагування UNKNOWN → нова модель не повторився (API-026 та UI-017 PASS).

## Продуктові розбіжності та докази

1. **AC-02: неоднозначне обладнання зіставляється без підтвердження.** `TC-SIF-API-015`: прийнято дві одиниці однієї моделі (4403, 4404); документ на одну без serial/inventory створено з надходження 34069. Очікувалося matched=0 / ENTERED до вибору користувача. Отримано matched=1 / CLOSED, equipmentId=4403. Вплив — документ може прив'язатися до неправильної одиниці й передчасно закритися. [Прийняті одиниці](cpma-1259-dev-20261218-r1/53578b9d-52e6-4f65-a4e3-3ef2a46a739d-attachment.md), [накладна 253 до cleanup](cpma-1259-dev-20261218-r1/79a6fb50-3e03-432b-9424-300d290e39b8-attachment.md).
2. **AC-05: не приймається погоджений неповний комплект без шаблону.** `TC-SIF-API-012`: KEEP без specificationId, погоджені дві складові, одна received=false. Очікувалося успішне приймання та відкрита накладна до пізнішого доукомплектування. Отримано HTTP 400, поле `kits[0].kits[0].parts[1].received`. Вплив — заблоковано передбачений AC сценарій часткового надходження без шаблону. [Відповідь API](cpma-1259-dev-20261218-r1/f62039b6-6b63-44a2-aa39-c4f88b714438-attachment.md).

Це висновки за виконанням на dev; тікети в зовнішніх issue-трекерах не створювалися, SUT не виправлявся.

## Перегони, ізоляція та cleanup

Обов'язкові перегони пройдено: конфліктні 4+4 на спільному залишку 5 та сумісні 2+3 (API-009), одночасний supplier+number (API-013), конфліктні/незалежні редагування (API-020), спільна/різна назва нової моделі (API-027). Клієнти прогріті, payload зі спільного snapshot, barrier, повторні GET та контроль запасів. HTTP overlap API-009: 893.1856 / 537.2894 ms, API-013: 785.7283 ms, API-027: 440.1234 / 477.7548 ms. Це доводить перекриття клієнтських запитів, не транзакцій БД.

Усі локації сценаріїв, включно з додатковим постачальником API-030 та батьківськими, створено динамічно. Фіксовані storage ID та OWNER_1 не додавалися. Global sweep вимкнено (`suite.artifact.sweep=false`), cleanup обмежено власними tracked ID/маркерами. Після кожного виконання перевірено скасування/видалення документів і надходжень, архівацію довідників/локацій та повторні GET. **54 cleanup hooks PASS, configuration failures 0.** Скасовані накладні з власними маркерами залишаються як історія; це очікувана поведінка cleanup, не активні незавершені дані.

## Зміни тестових активів

- API-030: різні постачальники можуть мати один номер; кандидати/пропозиції не містять чужого надходження; прямий чужий match відхиляється без змін; валідний match покриває тільки своє надходження. Нова `InvoiceImportFixture.createSupplier()` використовує чинне tracking/cleanup.
- Застарілий `FUND` замінено на чинний `VOLUNTEER` у підготовці обладнання та UI-виборі. Бізнес-assert збережені.
- UI-002/004 перевіряють номер і дату Excel, UI-006 — фактично завантажений вміст preview і правильне посилання. Нових runnable класів немає; обидва чинні класи залишаються в supplier-invoices та regression.xml.
- Додано колектор результатів/доказів у Markdown; TCM sync підтримує окремий audit-каталог, збереження додаткових AC та readback після імпорту.

## Код SUT та свіжість

| SUT | Forgejo URL | Checkout / HEAD на старті | Отриманий і фактично прочитаний ref | Fetch / оновлення |
|---|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | forgejo/develop, `1fa6154832c65495bfa6e598225488bc08f5fbcc` | Fetch успішний. Локальна develop: 0 власних / 485 відсутніх комітів. Checkout не оновлено: брудне дерево. |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | forgejo/develop, `4b2dbcc4712361db80da59e513691b5a934f024f` | Fetch успішний. Локальна develop: 0 власних / 587 відсутніх комітів. Checkout не оновлено: брудне дерево. |

Читання через git show / git grep отриманого ref: EquipmentReceiptRequest, EquipmentValidator, EquipmentProvider, SupplierInvoiceMatchRequest, SupplierInvoiceMatchingService, SupplierInvoiceAutoMatcher; useEquipmentCreate, ProviderPicker, DatePicker, SupplierInvoiceFormDialog, InvoicePreviewDialog та компоненти Excel-приймання. Код підтримує VOLUNTEER і обов'язковий provider. Локальні зміни не скидались, stash/reset/переписування історії не виконувались; продуктові файли не редагувалися. Отриманий SHA не вважається доказом розгорнутої версії.

## TCM: збережене й повторно прочитане

Project 1. Використано точні AI API endpoint, оскільки MCP налаштовані на застарілі адреси. У кожному середовищі збережено 12 AC, 50 кейсів, Jira-зв’язок базових кейсів із CPMA-1259 та всі попередні прогони. Оновлено 24 базові кейси, з них API-030 новий; три preview-кейси додатково уточнено. Решту суміжних кейсів збережено. Фінальний readback усіх 50 статусів: 48 PASS / 2 FAIL у кожному TCM; документація збігається з локальною, історичний AC-11 не змінено.

| TCM | Вимоги й кейси | Окремі прогони | Повторне читання |
|---|---|---|---|
| Production | [REQ / AC / TC](http://tcm.local/projects/1?feature=219), [новий TC](http://tcm.local/test-cases/by-test-id/TC-SIF-API-030) | [r1 №778](http://tcm.local/test-runs/778) · [r2 №780](http://tcm.local/test-runs/780) · [r3 №781](http://tcm.local/test-runs/781) | [50 статусів](tcm-production-final.md), [визначення](tcm-production-definitions.md), [preview-кейси](tcm-production-preview-cases.md) |
| Stage | [REQ / AC / TC](http://localhost:18100/projects/1?feature=149), [новий TC](http://localhost:18100/test-cases/by-test-id/TC-SIF-API-030) | [r1 №448](http://localhost:18100/test-runs/448) · [r2 №450](http://localhost:18100/test-runs/450) · [r3 №453](http://localhost:18100/test-runs/453) | [50 статусів](tcm-stage-final.md), [визначення](tcm-stage-definitions.md), [preview-кейси](tcm-stage-preview-cases.md) |

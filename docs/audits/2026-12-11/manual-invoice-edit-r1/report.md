# Редагування накладних — dev, 2026-12-11

Scope: `/relocation-invoices`, REQ-REL-MANUAL-INVOICE. Користувач підтвердив обидва статуси (DRAFT/GENERATED), незмінний номер і оновлення обох PDF.

## Джерела контракту

- Запит користувача й уточнення 2026-12-11; наявні AC-01…08 з REQ-REL-MANUAL-INVOICE; доповнення AC-09…12 у [вимозі](../../../REQ-REL-MANUAL-INVOICE.md).
- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, гілка checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch не вдався: credentials incorrect/expired. Доступний `forgejo/develop` і фактично прочитана ревізія `e0ed89f984c3005af2e25e75f5ce85c4adeb91fd`; свіжість backend **не підтверджено**. До fetch локальна develop відставала на 439 комітів, локальних комітів поза remote — 0. Дерево брудне, checkout не змінювався.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, гілка checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний, отриманий і фактично прочитаний `forgejo/develop` — `c1b860b758028852da11ae7037596b1ad192cab6`. Локальна develop має 0 комітів поза отриманим ref і відстає на 548. Дерево брудне, checkout не змінювався; читання через git show/grep.
- Прочитано `RelocationInvoiceController`, `RelocationInvoiceValidator`, `ManualRelocationInvoiceFacade`, `useRelocationInvoiceForm`, `RelocationInvoiceFormPage` та `RelocationInvoiceListPage`. Реальний клієнт надсилає повний PUT `{storageId,date,issuedBy,returnRequired,returnDate,returnResponsible,items:[{resourceId,amount}]}`. Для GENERATED збереження не викликає повторний POST generate.
- ERP: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; звірено з dev.properties перед запуском. Production ERP не тестується.
- MCP TCM фактично спрямовані на старі адреси `localhost:8100` і `tcm.lab`. Використовується прямий AI API: production `http://tcm.local`, stage `http://localhost:18100`, project 1, окремі токени без виводу.

## Фактичне покриття

- AC-09 → TC-MAN-INV-UI-006 → `ManualInvoiceUiTest.generatedInvoiceCanBeEditedAndCancelledWithoutChangingNumber`: GENERATED із журналу, скасування, збереження, reload; **PASS, r1**.
- AC-09 → TC-MAN-INV-UI-007 → `draftEditReplacesAndAddsResourcesWithoutCreatingAnotherInvoice`: DRAFT, заміна/додавання рядків, reload, той самий id; **PASS, r1**.
- AC-10 → TC-MAN-INV-API-007 → `ManualInvoiceApiTest.generatedEditKeepsNumberAndRegeneratesBothDocuments`: дати/особи/ресурс/кількість, обидва PDF й повторний GET; **PASS, r3**.
- AC-10 → TC-MAN-INV-API-008 → `generatedEditRemovesAndRecreatesReturnDocument`: off/on повернення та PDF 404/200; **PASS, r2**.
- AC-11 → TC-MAN-INV-API-009 → `invalidEditsPreserveSnapshotDocumentsAndSibling`: шість негативних payload, незмінний snapshot/PDF/сусід/запаси, рівно запас; **PASS, r2**.
- AC-11 → TC-MAN-INV-API-010 → `editingCannotCrossAssignedLocationScope`: власний update, підміна чужого id/storageId; **PASS, r2**.
- AC-12 → TC-MAN-INV-API-011 → `concurrentEditsKeepOneCompleteSnapshotAndMatchingDocuments`: два прогріті запити через barrier, фактичні інтервали HTTP, різні id та один id, цілісність GET/PDF; **PASS, r1**.
- Суміжні AC-01…08 → наявні TC-MAN-INV-API-001…006 і UI-001…005 через підтримуваний suite `manual-invoice`; **PASS, r1**.

Race risk: одночасні повні PUT можуть змішати snapshot, залишити застарілі PDF чи дублювати рядки. Перевірка обов'язкова. Інваріант — цілісний результат одного успішного запиту без зміни номера/запасу; API version protocol не задано. Перекриття клієнтських HTTP не доводить перекриття транзакцій БД.

## Дані й cleanup

Наявний ManualInvoiceFixture створює власні root/issuing/control/supplier й ресурси; API має 2 ресурси, UI — 4. Тестових OWNER_1 чи конфігураційних location id немає. Seed через ADMIN; actor створюється з правами на власну локацію. AfterClass виконується alwaysRun; видаляє власні DRAFT і receipt, архівує власні локації у порядку children → parent, перевіряє active=false через GET. GENERATED за чинним fixture зберігається на власній архівованій локації.

## Межі

Повна ERP-регресія, ін'єкція збоїв PDF/file storage, повна матриця ролей і навмисне перекриття транзакцій БД не входять у scope. Окремі UI-варіанти видалення рядка, скасування DRAFT і зміни дати через календар не виконувалися: видалення/дата покриті API, скасування — GENERATED. Це не оцінка повної матриці фічі.


## Фактичні прогони та оцінка

- **r1, підтримуваний manual-invoice:** 18 тестів, **14 PASS / 4 FAIL / 0 SKIP**, configuration failures = 0. FAIL: API-007/008/009 — порівняння BigDecimal враховувало scale після PUT проти GET; API-010 — arrange на контрольній локації без увімкненої функції. Це помилки нових тестів, виправлені без змін очікуваної поведінки. Усі 7 UI, конкурентне редагування й суміжна регресія пройшли. [Результати й докази r1](results-r1.md).
- **r2, чотири зачеплені API:** **3 PASS / 1 FAIL / 0 SKIP**, configuration failures = 0. API-007 дійшов до PDF: реальна дата правильно надрукована як `«10» грудня 2026 року`, тест помилково очікував `10.12.2026`. Виправлено assert формату, точна дата перевіряється й надалі. [Результати й PDF r2](results-r2.md).
- **r3, API-007:** **1 PASS / 0 FAIL / 0 SKIP**, configuration failures = 0. Звірено нові дату видачі/повернення, осіб, ресурс і кількість у GET та PDF, незмінність номера/sibling/запасу. [Результат і PDF r3](results-r3.md).
- **Підсумок за останнім виконанням кожного TC: 18 PASS / 0 FAIL / 0 SKIP — 11 API та 7 UI.** Це результати трьох окремих прогонів, не один вигаданий зелений прогін.
- **Framework:** до і після виправлень по **191 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest` PASS, обидва класи вже зареєстровані у regression і підтримуваних domain/UI suites. [Framework і cleanup](verification.md).
- Тести: [ManualInvoiceApiTest](../../../../src/test/java/com/erp/tests/functional/invoice/ManualInvoiceApiTest.java), [ManualInvoiceUiTest](../../../../src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java). Додано п'ять API й два UI сценарії, helper збереження форми та створення окремої enabled локації для ізоляції.

## Суміжні AC-01…08

- AC-01 → API-001, UI-001 → PASS r1: опційні особи, збереження й очищення через UI/PUT/GET.
- AC-02 → API-004, UI-002 → PASS r1; API-009 → PASS r2: перевищення/рівно запас; перевірки незмінності власного й контрольного запасу в усіх нових сценаріях.
- AC-03 → API-005, UI-004 → PASS r1; API-008 → PASS r2: догенерація й редагування повернення.
- AC-04 → UI-003 → PASS r1: копіювання/скасування без мутації джерела.
- AC-05 → API-005, UI-004 → PASS r1; API-007/008 → PASS r3/r2: A4, вміст PDF та зміна документів після редагування.
- AC-06 → API-002, UI-005 → PASS r1: журнал, фільтри, сортування й розгортання ресурсів.
- AC-07 → API-006 → PASS r1: конкурентні унікальні номери й повторне generate.
- AC-08 → API-003 → PASS r1, API-010 → PASS r2: дозволена локація, заборона чужого scope/id; повна матриця ролей поза scope.

У кожному пункті скорочення API/UI означає префікс `TC-MAN-INV-`. Метод, статус, докази та скріншоти наведено в results відповідного прогону. Клієнтські інтервали конкурентного редагування наведено в API-011 у results-r1.md.

## Cleanup

`cleanupInvoiceStock` PASS: два класи r1, один r2, один r3; configuration failures = 0. Власні DRAFT/receipt видалено; локації архівовано з перевіркою GET active=false; тестових actor деактивовано. За чинною політикою fixture 16 GENERATED збережено на власних архівованих локаціях (12 r1 + 3 r2 + 1 r3). Перелік id й джерела перевірки — [verification.md](verification.md). Сторонні дані та sweep не використовувалися.

## TCM

Погоджені endpoints production `http://tcm.local` і stage `http://localhost:18100`, project 1. Оновлено документацію наявної вимоги, додано AC-09…12 та сім кейсів з automation=true й посиланнями на реальні методи. Попередні AC, кейси та parent збережено. Історія прогонів не перезаписана; початкові FAIL містять пояснення TEST DEFECT.

- [Production REQ/AC/TC](http://tcm.local/features/212/detail): [r1 — 556](http://tcm.local/test-runs/556), [r2 — 557](http://tcm.local/test-runs/557), [r3 — 558](http://tcm.local/test-runs/558).
- [Stage REQ/AC/TC](http://localhost:18100/features/136/detail): [r1 — 253](http://localhost:18100/test-runs/253), [r2 — 254](http://localhost:18100/test-runs/254), [r3 — 255](http://localhost:18100/test-runs/255).
- [Production definitions readback](tcm-production-definitions.md), [stage definitions readback](tcm-stage-definitions.md); окремий readback кожного прогону збережений поруч. Дані прогонів прив'язані саме до ERP dev.
- Фінальна перевірка: [production](tcm-production-final-verification.md), [stage](tcm-stage-final-verification.md) — документація, тексти нових AC, зв'язки TC та останні фактичні статуси всіх 18 кейсів.

## Висновок

Статус роботи агента: **виконано погоджений ризик-орієнтований scope**. Стан продукту: **перевірений scope PASS, доведених дефектів не виявлено**. Нові AC-09…12 мають фактичні результати й докази; окремі невиконані UI-варіанти та межі перелічено вище. Повна ERP-регресія не запускалася. Свіжість backend коду не підтверджена через відмову Forgejo auth, але оцінка поведінки базується на реальному dev-прогоні. Продуктовий код не редагувався.


## Подальше UI-дотестування

2026-12-11 окремим запитом користувача виконано раніше відсутні UI-варіанти: видалення рядка, скасування DRAFT і зміна дати календарем. Три нові кейси мають PASS за останніми виконаннями; попередні результати цього звіту залишаються історичними. [Окремий звіт, докази та нові TCM-прогони](../manual-invoice-edit-ui-followup-r1/report.md).

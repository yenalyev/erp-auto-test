# Додаткові UI-сценарії редагування накладних — 2026-12-11

Предмет: три раніше неперевірені UI-варіанти, явно запитані користувачем. Середовище успадковано: ERP dev, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server` (звірено з dev.properties). Контракт — REQ-REL-MANUAL-INVOICE, AC-09; попередні домовленості не змінюються.

## Видалення рядка

AC-09 → TC-MAN-INV-UI-008 → `ManualInvoiceUiTest.deletingInvoiceRowPersistsOnlyRemainingResources`: DRAFT і GENERATED, видалити середній із трьох рядків кнопкою, зберегти, GET/reload/edit, точна незмінність двох сусідніх рядків, id/статусу/номера; видалити решту й перевірити блокування Save. **PASS, ui5**. [Результат, скріншоти та повторний GET](results-ui5.md).

## Скасування редагування чернетки

AC-09 → TC-MAN-INV-UI-009 → `cancellingDraftEditDiscardsAllUnsavedChanges`: змінити видавця, кількість, повернення, видалити рядок; Cancel → журнал/reload/edit; повна рівність початковому snapshot, нуль browser POST/PUT/PATCH/DELETE накладних. **PASS, ui5**. [Результат, скріншоти та повторний GET](results-ui5.md).

## Зміна дати через календар

AC-09 → TC-MAN-INV-UI-010 → `calendarEditsPersistIssueAndReturnDates`: DRAFT і GENERATED, обрати день попереднього місяця через dropdown та day button; перевірити типову дату повернення; змінити її окремим календарем; PUT містить точні ISO дати, GET/reload/edit їх підтверджує. **PASS, ui4**. [Календар, обрані дати й повторне відкриття](results-ui4.md).

## Джерела й актуальність коду

- Backend: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote forgejo, fetch успішний; отриманий і фактично прочитаний develop `7fec9a7bb71f158c308aa087775209f2a8eb5c1c`. Checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево брудне (102 записи); локальна develop 0 комітів поза remote, відстає на 441. Checkout не змінювався.
- Frontend: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote forgejo, fetch успішний; отримана й прочитана develop `c1b860b758028852da11ae7037596b1ad192cab6`. Checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево брудне (78 записів); локальна develop 0 комітів поза remote, відстає на 548. Checkout не змінювався. Прочитано DatePicker, Calendar та RelocationInvoiceFormPage через git show; жодного редагування SUT.
- UI: кнопка `relocation-invoice-form-row-{key}-remove`, дата/return-date відкривають реальний popover Calendar; dropdowns month/year, day button із data-day. Збереження — повний клієнтський PUT, не POST нового документа.
- MCP TCM мають старі адреси; прямий AI API на погоджених production `http://tcm.local` і stage `http://localhost:18100`, project 1. Прочитано існуючу вимогу й 18 кейсів; UI-008…010 відсутні.

## Дані, регресія, cleanup та ризики

Наявний ManualInvoiceFixture створює власні root/issuing/control/supplier локації й 4 ресурси через ADMIN. Кожен сценарій звіряє сусідню накладну, id журналу та незмінні запаси issuing/control. AfterClass alwaysRun видаляє DRAFT/receipt, архівує власні локації з GET active=false; GENERATED лишаються на власних архівованих локаціях за чинною політикою fixture.

Підтримуваний suite manual-invoice включає нові методи без нового runnable класу; класи вже в regression, relocations та ui. Виконано суміжний manual-invoice і framework з RegressionSuiteCompletenessTest. Нового конкурентного сценарію не потрібно: ці UI-дії послідовні, не змінюють запаси/нумерацію; наявний конкурентний API-011 входить до суміжного suite. Повна ERP-регресія не потрібна для цього доповнення.

Історичний [попередній звіт](../manual-invoice-edit-r1/report.md) зберігає попередні результати; новий прогін і докази записуються окремо.


## Фактичні прогони

- **ui4, підтримуваний manual-invoice:** 21 тест, **19 PASS / 2 FAIL / 0 SKIP**, configuration failures = 0. Новий календарний UI-010 і всі 18 попередніх API/UI сценаріїв пройшли, включно з конкурентним редагуванням API-011.
- Обидва FAIL — помилка нового helper: regex контейнера рядка також вибирав його дочірні поля (12 елементів замість 3). Під час цього прогону селектор виправлено на точний `^relocation-invoice-form-row-\d+$`, але JVM уже завантажила початкову версію. Assert очікуваної кількості рядків не змінювався. Це тестовий дефект, не дефект ERP.
- **ui5, окремий ретест UI-008/009:** **2 PASS / 0 FAIL / 0 SKIP**, configuration failures = 0. Видалення рядка виконано для обох статусів; Cancel DRAFT підтвердив початковий повний snapshot, відсутність нових id і **0 запитів мутації** (`[]` у доказах).
- **Підсумок за останнім виконанням кожного TC: 21 PASS / 0 FAIL / 0 SKIP**, з них три запитані нові UI-кейси PASS (п'ять варіантів: delete × DRAFT/GENERATED, calendar × DRAFT/GENERATED, cancel DRAFT). Це два окремі фактичні прогони, історія початкових FAIL збережена.
- **Framework після виправлення helper:** **191 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest` PASS. Після цього Java-код не змінювався.

Результати та скріншоти: [ui4](results-ui4.md), [ui5](results-ui5.md). Тестовий код: [ManualInvoiceUiTest](../../../../src/test/java/com/erp/tests/ui/ManualInvoiceUiTest.java), календар і видалення: [ManualInvoicePage](../../../../src/main/java/com/erp/pages/ManualInvoicePage.java). [Framework, cleanup, raw TestNG, команди й SHA-256 джерел](verification.md).

## Cleanup

`cleanupInvoiceStock` PASS для обох класів ui4 та UI-класу ui5; configuration failures = 0. Власні DRAFT/receipt видалено; локації архівовано з повторним GET active=false. Згенеровані документи залишено на власних архівованих локаціях за чинною політикою fixture. Точні id й кількість — [verification.md](verification.md). Сторонні дані не змінювалися; sweep вимкнений.

## TCM

Оновлено документацію існуючої REQ-REL-MANUAL-INVOICE (покриття AC-09), додано UI-008…010 з automation=true, коректними UI automation IDs і методами. Чинні AC/parent/попередні кейси збережені. Після запису прочитано визначення, кожен прогін та останні статуси всіх 21 кейсу. Початкові FAIL містять причину TEST DEFECT; новий ретест не переписує історичний прогін.

- [Production вимога, AC та кейси](http://tcm.local/features/212/detail): [ui4 — 559](http://tcm.local/test-runs/559), [ui5 — 560](http://tcm.local/test-runs/560). [Definitions readback](tcm-production-definitions.md), [фінальна перевірка](tcm-production-final-ui4-ui5.md).
- [Stage вимога, AC та кейси](http://localhost:18100/features/136/detail): [ui4 — 256](http://localhost:18100/test-runs/256), [ui5 — 257](http://localhost:18100/test-runs/257). [Definitions readback](tcm-stage-definitions.md), [фінальна перевірка](tcm-stage-final-ui4-ui5.md).

Усі прогони прив'язані до ERP dev незалежно від середовища TCM.

## Підсумок scope

Статус роботи агента: **виконано**. Стан продукту: **усі три запитані UI-сценарії PASS; доведених дефектів ERP не виявлено**. Раніше зазначені прогалини AC-09 закриті реальними UI-діями та повторним читанням. Повна ERP-регресія, ін'єкція збоїв сховища/PDF й повна рольова матриця залишаються поза цим додатковим scope. Відмінність між перекриттям HTTP та транзакціями БД з попереднього конкурентного тесту зберігається.

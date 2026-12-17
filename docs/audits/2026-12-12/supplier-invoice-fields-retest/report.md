# Поля накладної — ретест dev, 2026-12-12

Запит: повторно перевірити п'ять полів `/supplier-invoices`; можливе виправлення попереднього дефекту. Погоджений контракт збережено у [REQ-SUPPLIER-INVOICE-FLOW](../../../REQ-SUPPLIER-INVOICE-FLOW.md): сума вводиться вручну (AC-10), код, документарна одиниця, сорт і ціна необов'язкові (AC-09). Попередня історія: [2026-12-11](../../2026-12-11/supplier-invoice-fields/report.md).

ERP: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; endpoint звірено з dev.properties до запуску. Розгорнутий SHA невідомий. SUT не редагується. Власні динамічні локації/ресурси, ADMIN для arrange; cleanup після кожного методу з GET. Загальний sweep вимкнений.

## Покриття AC — фактичний результат

Початковий план зафіксовано до запуску; нижче замінено планові статуси фактичними. Докази кожного методу: [feature r1](supplier-invoice-fields-dev-20261212-r1-evidence.md).

| AC | TC | Автотест/метод | Результат |
|---|---|---|---|
| AC-09 | TC-SIF-API-016 | SupplierInvoiceFlowApiTest.documentFieldsAndDecimalPricePersistWithoutChangingCatalogue | PASS: початкові нулі, Unicode, десяткова ціна; контрольний рядок, каталог, запаси |
| AC-10 | TC-SIF-API-017 | SupplierInvoiceFlowApiTest.manualSumIsPersistedInsteadOfRecalculated | FAIL: передано 99.99, GET повернув 20.5; контроль незмінний |
| AC-09 | TC-SIF-API-018 | SupplierInvoiceFlowApiTest.editingDocumentFieldsPreservesMatchedReceiptAndSibling | PASS: реквізити оновлені, match/covered/stock/sibling незмінні |
| AC-09 | TC-SIF-API-019 | SupplierInvoiceFlowApiTest.optionalDocumentFieldsAndZeroPriceRemainValid | PASS: необов'язкові поля та нульова ціна |
| AC-09 | TC-SIF-API-020 | SupplierInvoiceFlowApiTest.concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices | PASS: один успіх і 409; незалежні правки обидві успішні |
| AC-10 | TC-SIF-UI-009 | SupplierInvoiceFlowUiTest.manualSumCanBeEnteredAndSurvivesSaveAndReopen | FAIL: editable sum відсутня; наступні save/reopen кроки не досягнуті |
| AC-09 | TC-SIF-UI-010 | SupplierInvoiceFlowUiTest.documentFieldsRenderAndCanBeEditedThroughPositionsDialog | PASS: картка, реальне редагування реквізитів, reload, GET |
| AC-09 | TC-SIF-UI-011 | SupplierInvoiceFlowUiTest.blankOptionalDocumentFieldsCanBeSavedThroughUi | PASS: створення з порожніми реквізитами, GET і картка |

Близька регресія: API-001 (приймання з документом), API-003 (чернетка та кілька днів), API-007 (редагування позицій і звільнення кількості), API-008 (права), UI-001 (створення й відкриття з реєстру). Перегони редагування потрібні через спільний version snapshot; API-020 перевіряє конфліктні й незалежні правки з HTTP overlap. Нові текстові реквізити самі по собі не змінюють залишків чи нумерацію.

## Свіжість коду

Обидва checkout мають локальні зміни, гілка `codex/planerka`; перемикання й оновлення робочих файлів не виконувались. Fetch Forgejo 2026-12-12 відхилений сервером для обох репозиторіїв: credentials incorrect or expired. Свіжість коду не підтверджена.

| Репозиторій / Forgejo URL | HEAD робочого дерева | Прочитаний наявний forgejo/develop | develop локальні/віддалені коміти |
|---|---|---|---|
| Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 7fec9a7bb71f158c308aa087775209f2a8eb5c1c | 0 / 441 |
| Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | c1b860b758028852da11ae7037596b1ad192cab6 | 0 / 548 |

Новий SHA не отримано. Через `git grep forgejo/develop` прочитано DTO/entity суми та InvoiceLineFields. Наявний backend ref обчислює sum; frontend ref показує div. Висновок щодо виправлення зроблено за фактичним dev-прогоном, незалежно від цих застарілих ref.

## Підсумок виконання та межі

Фіча: **6 PASS / 2 FAIL / 0 SKIP**, configuration failures **0**. Суміжна регресія: **5 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. Framework: **191 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest` — [підсумок](framework.md). Обидва feature-класи вже зареєстровані в supplier-invoices/regression, UI також у ui.xml.

Суміжне покриття — [окремий прогін і докази](supplier-invoice-fields-adjacent-dev-20261212-r1-evidence.md):

| AC | TC | Метод | Результат |
|---|---|---|---|
| AC-01 | TC-SIF-API-001 | goodsAndInvoiceAreSavedTogether | PASS: атомарне приймання та накладна, покриття й stock |
| AC-03 | TC-SIF-API-003 | draftIsReadBackAndCoversReceiptsOnDifferentDays | PASS: чернетка й покриття за різні дні |
| AC-07 | TC-SIF-API-007 | reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory | PASS: звільнення тільки видаленого рядка, історія |
| AC-08 | TC-SIF-API-008 | anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt | PASS: anonymous і власний scoped actor; документ незмінний |
| AC-03 | TC-SIF-UI-001 | draftCreatedThroughUiReopensFromRegistry | PASS: реальна форма, збереження, відкриття з реєстру |

Код, одиниця, сорт та ціна перевірені; повний AC-09 залежить також від дефектної ручної суми. AC-10 не виконаний. У UI не досягнуті введення суми, зміна кількості/ціни після вводу та ручний save/reopen. Повна ERP-регресія, повний lifecycle AC-01..08 і Excel-імпорт/експорт реквізитів не входять до цього ретесту. Клієнтський HTTP overlap не доводить перекриття транзакцій БД.

## Дефект не виправлено: ручна сума недоступна та перераховується

Кроки: `/supplier-invoices` → нова накладна → постачальник і служба → невідома позиція → кількість `2`, ціна `10.25` → спробувати ввести суму `99.99`.

Expected: сума доступна для введення й зберігає `99.99`, незалежно від добутку кількості та ціни.

Actual UI: відображено текст `20,50`, редагованого поля немає. [Скріншот перед assert](supplier-invoice-fields-dev-20261212-r1/0f56a2dd-5244-4491-ae1b-fc68e3bfacee-attachment.png). Actual API: multipart `amount=2`, `unitPrice=10.25`, `sum=99.99`; після створення [повторний GET](supplier-invoice-fields-dev-20261212-r1/821e8292-bee5-48db-865a-9a28873e1391-attachment.md) повертає `20.5`. Вплив: неможливо перенести фактичну суму документа, відмінну від арифметичного добутку. Обидва FAIL — той самий дефект на API/UI; SUT не змінювався, очікування й assert не послаблювалися.

## Cleanup

Фіча — **8/8**, суміжний прогін — **5/5** after-method cleanup PASS, у кожному `Supplier flow cleanup` — `errors=0`; configuration failures відсутні. Архівація локацій/ресурсів перевірена повторними GET. Чернетки видалені, внесені накладні скасовані з matched=0 і залишені як історія; власні надходження прибрані, stock обнулений, рольовий actor деактивований. Сторонні дані не видалялися; sweep відключений.

Докази: [feature cleanup та перегони](supplier-invoice-fields-dev-20261212-r1-cleanup.md), [adjacent cleanup](supplier-invoice-fields-adjacent-dev-20261212-r1-cleanup.md).

## Відтворення й зміни тестових активів

Існуючих восьми сценаріїв достатньо для ретесту; нові Java-тести й дублікати TC не створювалися. У [колектор](../../../../scripts/collect_supplier_invoice_fields.py) та [TCM sync](../../../../scripts/sync_tcm_supplier_invoice_fields.py) додано `--audit-dir`, щоб зберегти історію 2026-12-11. Обидва CLI перевірені й використані; `mvn test-compile -DskipTests` успішний. Початковий sandbox запуск Maven не мав доступу до кешу .m2; після дозволеного запуску компіляція пройшла, ERP-перевірки до неї не виконувалися.

Тести: [API](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java), [Page Object](../../../../src/main/java/com/erp/pages/SupplierInvoiceFlowPage.java).

Після компіляції запускали `mvn surefire:test -Denv=dev -Dsuite=supplier-invoices -Dgroups=supplier-invoice-fields -Dtcm.enabled=false -Dsuite.artifact.sweep=false` з окремими `surefire.reportsDirectory=target/sif-20261212-r1-surefire` та `allure.results.directory=target/sif-20261212-r1-allure`. Framework — підтримуваний `-Dsuite=framework`. Суміжні п'ять методів — одноразовий `-Dtest` без тимчасового XML; він не завантажує suite listeners, тому результати збираються з Allure/TestNG і публікуються явно.

## TCM

Production `http://tcm.local`, stage `http://localhost:18100`, project 1. Перевірена конфігурація MCP досі містить `tcm.lab` / `localhost:8100`; тому використано AI API за явними погодженими адресами. Токени не виводилися.

Production: [REQ/AC/TC](http://tcm.local/features/219/detail), стабільні ID збережені. AC-09/10 та вісім ACTIVE автоматизованих кейсів оновлено й перевірено повторними GET — [визначення](tcm-production-definitions.md). [Прогін фічі 573](http://tcm.local/test-runs/573): 6 PASS / 2 FAIL, усі 8 зіставлені, unmatched/outOfScope немає, environment=dev; [повторне читання прогону й кейсів](supplier-invoice-fields-dev-20261212-r1-tcm-production-run.md). [Суміжний прогін 574](http://tcm.local/test-runs/574): 5 PASS, усі 5 зіставлені, unmatched/outOfScope немає, environment=dev; [повторне читання прогону й кейсів](supplier-invoice-fields-adjacent-dev-20261212-r1-tcm-production-run.md). Попередні прогони не змінювалися. [Фінальна звірка всіх 13 статусів](tcm-final-verification.md).

Stage: connection refused (WinError 10061) до `localhost:18100`, у тому числі поза sandbox. Поточні визначення не прочитані й не оновлені, фактичні результати не опубліковані. Використання іншого endpoint не підміняє погоджений stage. [Збережені фактичні payload і процедура продовження](tcm-stage-blocked.md). Після відновлення stage потрібно синхронізувати AC/TC та обидва результати й підтвердити повторними GET.

**Статус роботи агента: частково виконано через недоступний stage TCM.** Усі ERP-перевірки, framework і cleanup завершено. **Стан продукту: ручну суму на dev не виправлено, AC-10 FAIL; повне приймання фічі не підтверджене.** Умова завершення повного циклу — доступний `http://localhost:18100`, синхронізація визначень і двох прогонів та перевірка їхнього збереження.

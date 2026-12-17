# Нові поля накладної — dev, 2026-12-11

## Контракт і scope

Остання явна вимога користувача: **сума вводиться вручну**. Приклад перевірки: кількість 2, ціна 10.25, вручну введена сума 99.99. Автоматична заміна на 20.50 суперечить AC-10. Код, одиниця документа, сорт і ціна необов'язкові. Округлення, гранична сума та обов'язковість суми не уточнені й не перевіряються як погоджені AC.

ERP: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не використовується. TCM: production `http://tcm.local`, stage `http://localhost:18100`, project 1. MCP фактично спрямовано на старі `tcm.lab`/`localhost:8100`, тому використовуємо явні AI API з відповідними токенами без їх виведення.

## Походження коду SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`; checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; отримано й прочитано `forgejo/develop` SHA `7fec9a7bb71f158c308aa087775209f2a8eb5c1c`. Fetch успішний після вимкнення інтерактивного credential prompt; локальна develop має 0 власних / 441 віддалений коміт. Checkout має локальні зміни (102 записи status), тому його не перемикали й не оновлювали.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`; checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; fetch відхилений сервером: credentials incorrect or expired. Прочитано наявний `forgejo/develop` SHA `c1b860b758028852da11ae7037596b1ad192cab6`; локальна develop 0 власних / 548 віддалених комітів. Checkout має локальні зміни (78 записів status); свіжість frontend **не підтверджена**.
- Фактичний deployed SHA dev невідомий. Код пояснює реалізацію; поведінку dev встановлюють тільки виконані перевірки.
- Backend `SupplierInvoiceLineRequest` не містить sum, entity рахує unitPrice × amount; frontend `InvoiceLineFields` показує sum у div. Це початкові докази можливої розбіжності, не підміна результатів запуску.

## Покриття — фактичні результати

- AC-09 → TC-SIF-API-016 → `documentFieldsAndDecimalPricePersistWithoutChangingCatalogue`: **PASS r1**; GET коду з нулями/Unicode/ціни, контрольного рядка, каталогу й запасів. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- AC-09 → TC-SIF-API-018 → `editingDocumentFieldsPreservesMatchedReceiptAndSibling`: **PASS r1**; реальний positions payload, точні matches, covered, stock, контрольна накладна. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- AC-09 → TC-SIF-API-019 → `optionalDocumentFieldsAndZeroPriceRemainValid`: **PASS r1**; відсутні необов'язкові поля та нульова ціна. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- AC-09 → TC-SIF-API-020 → `concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices`: **PASS r1**; конфліктні й сумісні concurrent edits, barrier, прогріті сесії, HTTP overlap. [Виміряні запити](supplier-invoice-fields-dev-20261211-r1-cleanup.md). Перекриття клієнтських HTTP не доводить одночасність транзакцій БД.
- AC-09 → TC-SIF-UI-010 → `documentFieldsRenderAndCanBeEditedThroughPositionsDialog`: **PASS r2**, у r1 FAIL через локатор; колонки картки, reopen, реальне редагування реквізитів і reload. Доказ: [r2](supplier-invoice-fields-dev-20261211-r2-evidence.md).
- AC-09 → TC-SIF-UI-011 → `blankOptionalDocumentFieldsCanBeSavedThroughUi`: **PASS r1**; створення із порожніми реквізитами через форму. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- AC-10 → TC-SIF-API-017 → `manualSumIsPersistedInsteadOfRecalculated`: **FAIL r1, дефект ERP**; multipart sum=99.99 та повторний GET повертає 20.5 для 2×10.25. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- AC-10 → TC-SIF-UI-009 → `manualSumCanBeEnteredAndSurvivesSaveAndReopen`: **FAIL r1, той самий дефект ERP**; editable sum відсутня. Введення, зміна кількості/ціни, save та повторне відкриття ручної суми не досягнуті. Доказ: [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).

Існуючі AC-01..08 — суміжна регресія вибраних сценаріїв; повний повтор документообігу не заявляється. Race потрібний для редагування спільного snapshot накладної. Для додаткових текстових полів немає нової генерації номерів чи зміни запасів.

## Тестовий код і безпека даних

Доповнено існуючі `SupplierInvoiceFlowApiTest`, `SupplierInvoiceFlowUiTest` і Page Object. Обидва класи вже входять до `supplier-invoices.xml` та `regression.xml`, UI-клас також у `ui.xml`. Дані динамічні через існуючі fixtures: власні parent/supplier/recipient/service, ресурси й документи з маркером IP. ADMIN для arrange. Cleanup after method з повторними GET; чернетки видаляються, внесені документи скасовуються як історія, власні залишки повертаються до нуля, ресурси й локації архівуються. Сторонні дані не видаляються. Sweep відключений для цього прогону.

Початкову помилку компіляції власних assert (generic JsonPath get + overload AssertJ) виправлено явним типом Object/String. Це помилка тестового коду, не дефект ERP.

## Результати

Остаточні результати фічі за останнім виконанням кожного з восьми кейсів: **6 PASS / 2 FAIL / 0 SKIP**. Configuration failures у r1 та r2: **0**. Обидва чинні FAIL — один доведений дефект ручної суми, описаний нижче.

Framework suite після остаточних змін: **191 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Збережений підсумок і методи](framework-final.md). Компіляція `mvn test-compile -DskipTests` успішна; після неї ретест, суміжний прогін та фінальний framework виконано через `mvn surefire:test` із відповідними підтримуваними `-Dtest` / `-Dsuite`, без повторної компіляції спільного workspace.

Перший feature-прогін: **5 PASS / 3 FAIL / 0 SKIP**, configuration failures **0**. Два FAIL доводять дефект ручної суми (API-017, UI-009); UI-010 — помилка точного accessible-name локатора, хоча скріншот показує колонку. Виправлено локатор у межах таблиці; результат ретесту зберігається окремо. Історія первинного FAIL лишається в TCM із позначкою TEST ERROR.

- [Фактичні результати r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).
- [Cleanup і конкурентні запити r1](supplier-invoice-fields-dev-20261211-r1-cleanup.md): усі вісім after-method cleanup пройшли, кожен підсумок `errors=0`, архівація перевірена GET. Configuration failures відсутні.
- Повторна компіляція перед суміжною регресією виявила відсутній import `GrantScopeKind` у сторонньому `EquipmentBulkEditFixture`, який з'явився під час роботи. Додано тільки import наявного enum. Це збій складання тестів, а не дефект ERP. До відновлення компіляції ERP-сценарії тієї спроби не виконувалися, вигаданий TCM-прогін не створювався.

## Дефект: ручна сума недоступна та не зберігається

Середовище: dev. Вимога: REQ-SUPPLIER-INVOICE-FLOW / AC-10. Вплив: неможливо перенести фактичну суму з документа, якщо вона відрізняється від арифметичного добутку. Продуктовий код не змінювався.

Кроки UI:

1. Відкрити `/supplier-invoices` → нова накладна, вибрати власного постачальника та службу.
2. Додати позицію, ввести кількість `2` і ціну `10.25`.
3. Спробувати ввести суму `99.99`.

Expected: поле суми доступне для ручного введення; після save/reopen збережено саме `99.99`.

Actual: показано текстове обчислене значення `20,50`; input/textarea/contenteditable для суми відсутній. TC-SIF-UI-009 FAIL до збереження, тому наступні UI-кроки введення, зміни кількості/ціни, збереження й повторного відкриття **не виконані**.

Незалежне відтворення API: multipart create з `lines[0].amount=2`, `unitPrice=10.25`, `sum=99.99` прийнято. Повторний GET накладної повернув `sum=20.5`; TC-SIF-API-017 FAIL, контрольна накладна/каталог/запаси незмінні. Зафіксовано один дефект на двох шарах.

Докази: [UI перед введенням суми](supplier-invoice-fields-dev-20261211-r1/6c944237-61a2-4447-b9b6-2d5b0333baf2-attachment.png) та GET/create вкладення API-017 у [r1](supplier-invoice-fields-dev-20261211-r1-evidence.md).

## Суміжна регресія та межі висновку

**5 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. [Результати суміжного прогону](supplier-invoice-fields-adjacent-dev-20261211-r2-evidence.md):

- AC-01 → TC-SIF-API-001 → `goodsAndInvoiceAreSavedTogether`: PASS; приймання та накладна разом, покриття й запаси.
- AC-03 → TC-SIF-API-003 → `draftIsReadBackAndCoversReceiptsOnDifferentDays`: PASS; часткове покриття надходжень за різні дні.
- AC-07 → TC-SIF-API-007 → `reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory`: PASS; видалення рядка звільняє лише власну кількість та зберігає сусідній match/історію.
- AC-08 → TC-SIF-API-008 → `anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt`: PASS; anonymous та створений scoped actor, відхилена операція без зміни документа/покриття.
- AC-03 → TC-SIF-UI-001 → `draftCreatedThroughUiReopensFromRegistry`: PASS; реальна форма, save draft, відкриття з реєстру.

Повна регресія ERP, повна матриця lifecycle/комплектів AC-01..08, Excel-імпорт/експорт нових реквізитів та історія зміни нових полів не входили до цього вузького запиту. Попередні контракти не змінювалися під фактичну реалізацію. Для ручної суми не досягнуто UI-збереження/повторне відкриття та зміна кількості/ціни після вводу; це наслідок доведеного дефекту, а не PASS цих кроків.

## Остаточний cleanup

Перевірено всі **14** after-method cleanup: вісім r1, один UI-ретест r2, п'ять суміжних сценаріїв. У кожному `Supplier flow cleanup` — `errors=0`; configuration failures немає. Збережені докази: [r1](supplier-invoice-fields-dev-20261211-r1-cleanup.md), [r2](supplier-invoice-fields-dev-20261211-r2-cleanup.md), [суміжний](supplier-invoice-fields-adjacent-dev-20261211-r2-cleanup.md). Власні чернетки видалено; внесені документи скасовано, надходження прибрано, запаси повернуто до нуля, ресурси/локації та рольового актора деактивовано з повторними GET. Скасовані накладні залишаються як погоджена історія тесту.

## TCM та статус роботи

Обидва TCM синхронізовані й перевірені повторними GET: [production REQ/AC/TC](http://tcm.local/features/219/detail), [stage REQ/AC/TC](http://localhost:18100/features/149/detail). Збережено стабільні існуючі ID; додано AC-09/AC-10 та вісім ACTIVE автоматизованих кейсів із посиланнями на Java-методи. Дані облікових записів у звіт не потрапляють. [Перевірені визначення production](tcm-production-definitions.md), [stage](tcm-stage-definitions.md).

- Первинний dev-прогін 5 PASS / 3 FAIL: [production 561](http://tcm.local/test-runs/561), [stage 258](http://localhost:18100/test-runs/258). UI-010 позначено TEST ERROR, історію збережено.
- Виправлений UI-ретест 1 PASS: [production 562](http://tcm.local/test-runs/562), [stage 259](http://localhost:18100/test-runs/259).
- Суміжний dev-прогін 5 PASS: [production 563](http://tcm.local/test-runs/563), [stage 260](http://localhost:18100/test-runs/260).

[Остаточне зіставлення всіх статусів та посилання на прогони](tcm-final-verification.md): усі результати зіставлені, unmatched/outOfScope немає, ERP environment=dev. Останні статуси восьми нових кейсів: 6 PASS / 2 FAIL; обидва чинні FAIL відповідають дефекту ручної суми.

**Статус роботи агента: завершено погоджений цикл із виявленим дефектом**, cleanup і TCM підтверджено. **Стан продукту: AC-10 не виконано; фіча в цілому не прийнята.** Збереження коду номенклатури, документарної одиниці, сорту й ціни та редагування/ізоляція підтверджені; частина AC-09 щодо повного набору п'яти полів залежить від дефектної ручної суми. Відсутні UI-кроки ручного save/reopen явно зазначені вище. Відомі межі: свіжість frontend ref не підтверджена через Forgejo auth failure, deployed SHA dev невідомий. Для ретесту після виправлення продукту потрібні API-017 та UI-009 і близька регресія; продуктовий код тут не змінювався.

## Відтворення

- Компіляція: `mvn test-compile -DskipTests`.
- Нові сценарії: `mvn test -Denv=dev -Dsuite=supplier-invoices -Dgroups=supplier-invoice-fields -Dtcm.enabled=false -Dsuite.artifact.sweep=false` (із власними унікальними `surefire.reportsDirectory` і `allure.results.directory` для кожного виконання).
- Framework: `mvn test -Denv=dev -Dsuite=framework`.
- [API-тести](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java), [Page Object](../../../../src/main/java/com/erp/pages/SupplierInvoiceFlowPage.java).
- [Колектор доказів](../../../../scripts/collect_supplier_invoice_fields.py), [синхронізація визначень/прогонів TCM](../../../../scripts/sync_tcm_supplier_invoice_fields.py).

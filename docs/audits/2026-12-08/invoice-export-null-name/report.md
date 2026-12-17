# Попартійний експорт без назви в накладній — ретест dev

Дата: 2026-12-08, Europe/Kyiv. Роботу агента завершено. **4 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0. **Дефект HTTP 500 не відтворено на поточному dev**: обидва endpoints та обидва UI flow повертають HTTP 200 і завантажують коректні XLSX. Це висновок для даних цього прогону; SHA розгорнутого backend не встановлено.
Контракт: запит користувача та REQ-INVNAME-EXPORT/AC-01, AC-04.

## План і трасування

- AC-01 → TC-INVNAME-EXP-API-001 → InvoiceNameExportApiTest#resourceExportsKeepReceiptNamesAndBlankValues: **PASS**, обидва endpoints, include_batches=false/true, точні Unicode назви, порожня клітинка, кількості 1/2/3. Доказ: чотири Invoice export HTTP, чотири XLSX і розібрані рядки у [індексі доказів](invoice-export-null-name-dev-20261208-r1-evidence.md).
- AC-01 → TC-INVNAME-EXP-UI-001 → InvoiceNameExportUiTest#receivedJournalDownloadsInvoiceNames: **PASS**, Отримано, власна локація, сьогодні, звичайне завантаження та меню По партійно. Доказ: два Запит експорту → 200, два XLSX та скріншот меню в індексі доказів.
- AC-01 → TC-INVNAME-EXP-UI-002 → InvoiceNameExportUiTest#globalExportDownloadsInvoiceNames: **PASS**, Експорт даних, Переміщення, сьогодні, прапорець партій. Доказ: два Invoice export HTTP UI → 200, XLSX та скріншот прапорця в індексі доказів.
- AC-04 → TC-INVNAME-EXP-API-003 → InvoiceNameExportApiTest#scopedAndAnonymousExportsDoNotLeakInvoiceNames: **PASS** у виконаному scope: контрольна локація без записів, anonymous не отримує XLSX журналу/майна, дані незмінні. Повторне читання повного snapshot отримань також пройшло після API й обох UI-експортів. Anonymous для глобального export endpoint окремо цим прогоном не перевірявся; повне розширення RBAC поза scope ретесту null-назви.
- AC-02/AC-03 про майно поза scope цього дефекту. Наявна fixture готує майно як контрольні дані; це не означає перевірку всіх AC майна.

Експорт лише читає дані; алгоритми залишків, нумерації та резервування не змінюються. Окремий race-тест не потрібний. Підготовка отримань послідовна. Тести використовують ADMIN, власні динамічні root/source/control/supplier та маркер iex-*. Suite sweep вимкнений, cleanup лише відстежених ID.

## Актуальність контракту

- Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git, remote forgejo, develop. Робоча гілка codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, дерево з локальними змінами. Fetch завершився Authentication failed, отриманого нового SHA немає; свіжість не підтверджена. Прочитано кешований forgejo/develop c2bd726b1300304520f436866ae8aebca2e465fc через git show. Локальна develop: 0 власних / 400 віддалених комітів. Checkout не змінювався.
- Frontend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git, remote forgejo, develop. Робоча гілка codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, дерево з локальними змінами. Fetch успішний; отримано і прочитано ff3ad3d83f5bda8444093d1e165156086002e093 через git show. Локальна develop: 0 власних / 507 віддалених комітів. Checkout не оновлювався через локальні зміни.

У кешованому backend ExcelExportService#accountingName використовує Objects.requireNonNullElse(batch.getAccResourceId(), item.getAccResourceId()). Якщо обидва null, виклик кидає NPE ще до filter(nonNull). Це пояснення з коду, а не доказ поточної розгорнутої ревізії dev.

Фактична конфігурація dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. MCP TCM вказують на інші адреси; синхронізація через AI API http://tcm.local та http://localhost:18100, project 1.

## Виконання та докази

Прогін `invoice-export-null-name-dev-20261208-r1`, 14:31–14:33 за Києвом.
Фактичний [TestNG](invoice-export-null-name-dev-20261208-r1/testng-results.xml)
та [індекс HTTP/XLSX/скріншотів/cleanup](invoice-export-null-name-dev-20261208-r1-evidence.md).
Збережено 10 XLSX вкладень (частина файлів прикріплена і download helper, і fixture),
6 UI-скріншотів. Перевірено вміст файлів: рівно одна колонка «Назва в накладній»,
точні назви за ID отримання, порожня клітинка для третього отримання,
кількості 1/2/3. UI-скріншоти меню та прапорця додатково переглянуті.

API-дані: `iex-cd5ba0ee`, source 15732, control 15733,
отримання 32408/32410/32412. UI-дані: `iex-8dc2237e`, source 15736,
control 15737, отримання 32414/32416/32418. У кожному наборі третє отримання
не має accounting ID, попередні два отримання того самого ресурсу мають
незалежні назви. Порожнє значення не підмінене назвою іншого отримання.

Запуск — підтримуваний код suite `invoice-name-export.xml`, цільовий вибір
чотирьох наявних методів через `-Dtest` без одноразового XML. Це не завантажує
suite listeners; результати імпортовано окремо. Параметри:
`-Denv=dev -Duse.database=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false
-Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`, Java 21.
Унікальна build/report директорія: `target/invoice-export-null-name-20261208-r1`.
Повна ERP-регресія не запускалась: scope — два export endpoints і два UI flow
з null-назвою, звичайний режим та чинна ізоляція/anonymous регресія.

## Перевірки тестового коду

Фінальна компіляція — BUILD SUCCESS. Перші два запуски компіляції помилково
перекрилися в одній build-директорії; ранній запуск отримав NoSuchFileException
на class-файлах. Після його завершення фінальний запуск повністю успішний;
наявність нової snapshot-перевірки у скомпільованій fixture звірено через javap.

Framework suite: **191 PASS / 0 FAIL / 0 SKIP**, configuration failures: 0;
`RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`
— PASS. [Перевірка](framework-verification.md), [TestNG](framework-r2-testng-results.xml).
Перша framework-спроба зупинена після заборони loopback для локальних mock-серверів
у sandbox; успішний повтор виконано з доступом до loopback. Це збій доступу
середовища виконання тестів, а не дефект ERP.

Класи вже зареєстровані у `regression.xml`, API — у `relocations.xml`, UI — у
`ui.xml`, обидва — у `invoice-name-export.xml`; нових runnable класів немає.

## Cleanup

**PASS для обох fixture**, alwaysRun cleanup завершився без configuration failures.
Власні отримання ресурсів видалено; ACCOUNTING mappings видалено, ресурси
деактивовано з повторним GET active=false. Контрольне майно списано, його
отримання видалено, моделі архівовано, працівників/категорії прибрано.
Усі 8 власних локацій архівовано з повторним GET active=false:
15731–15734 та 15735–15738. Докази: два `Cleanup invoice export` з errors=[],
два `Equipment comments cleanup` з errors=0 та успішні after-class hooks
у TestNG. Сторонні ID не очищались; suite sweep вимкнений.

## TCM

Оновлено існуючу REQ-INVNAME-EXPORT/AC-01 і розширено UI-001 на пункт
«По партійно» без нових дублів. Automation IDs і прив'язки до AC збережено.
Новий прогін зберігає історію попереднього FAIL, не змінюючи очікувань.

- Production: [вимога й кейси](http://tcm.local/projects/1?feature=216),
  [прогін 530](http://tcm.local/test-runs/530), **4 PASS**.
  [Контракт readback](tcm-production-records.md),
  [результати readback](invoice-export-null-name-dev-20261208-r1-tcm-production-run.json).
- Stage: [вимога й кейси](http://localhost:18100/projects/1?feature=145),
  [прогін 232](http://localhost:18100/test-runs/232), **4 PASS**.
  [Контракт readback](tcm-stage-records.md),
  [результати readback](invoice-export-null-name-dev-20261208-r1-tcm-stage-run.json).

Обидва імпорти matched=4, unmatched=[], outOfScope=[]; фактичне ERP-середовище dev.
Статуси прогонів і всіх чотирьох кейсів повторно прочитано та звірено з TestNG.

## Зміни та межі висновку

- [API-тест](../../../../src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java): період, HTTP-докази обох режимів та endpoint.
- [UI-тест](../../../../src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java): реальне меню По партійно, screenshot, повторне читання після обох UI flow.
- [Fixture](../../../../src/main/java/com/erp/fixtures/InvoiceNameExportFixture.java): порівняння повних snapshot отримань до/після експорту.
- [ExportAnalyticsPage](../../../../src/main/java/com/erp/pages/ExportAnalyticsPage.java): перевірка HTTP до очікування download, точні query-параметри й збереження доказу.
- [TCM sync](../../../../scripts/sync_tcm_invoice_export_null_name.py), [collector](../../../../scripts/collect_invoice_name_export_results.py): повторювана синхронізація існуючих записів та збереження доказів зі шляхами, сумісними з Windows.

Робота агента завершена у scope дефекту переміщень. Нових дефектів не виявлено;
HTTP 500 з початкового опису не відтворюється на поточному dev. Немає підстав
оголошувати перевіреною всю фічу майна або стверджувати SHA/причину продуктового
виправлення: backend fetch не пройшов, ревізія deployment не підтверджена.

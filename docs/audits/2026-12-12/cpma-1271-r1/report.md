# CPMA-1271 — Експорт назв з накладних в Excel

Дата: 2026-12-12, Europe/Kyiv. Повторний повний цикл за явним запитом користувача. ERP: dev, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; фактичні URL додатково звіряються в логах запуску. Production ERP не тестується.

## Контракт і план

Джерело: три вимоги користувача CPMA-1271; [REQ/AC](../../../REQ-INVNAME-EXPORT.md). Стабільні ID наявних семи тестів збережено; дублікати не створюються.

| AC | TC | Метод | План до виконання |
|---|---|---|---|
| AC-01 | TC-INVNAME-EXP-API-001 | InvoiceNameExportApiTest#resourceExportsKeepReceiptNamesAndBlankValues | Обидва endpoints, звичайний/попартійний XLSX, дві Unicode назви та порожня клітинка, кількості 1/2/3 |
| AC-01 | TC-INVNAME-EXP-UI-001 | InvoiceNameExportUiTest#receivedJournalDownloadsInvoiceNames | Реальні завантаження Отримано, звичайне та По партійно |
| AC-01 | TC-INVNAME-EXP-UI-002 | InvoiceNameExportUiTest#globalExportDownloadsInvoiceNames | Реальні завантаження Експорт даних, прапорець партій |
| AC-02 | TC-INVNAME-EXP-UI-004 | InvoiceNameExportUiTest#renamedReceiptFieldSavesEnteredInvoiceName | Новий підпис, введення, submit, повторний GET, reload і точна назва у файлі |
| AC-03 | TC-INVNAME-EXP-API-002 | InvoiceNameExportApiTest#equipmentExportKeepsNamesPerInventoryNumber | Назви/порожнє значення за конкретними інвентарними номерами |
| AC-03 | TC-INVNAME-EXP-UI-003 | InvoiceNameExportUiTest#equipmentListDownloadsInvoiceNames | Реальна кнопка Excel у списку майна, вміст файлу, повторний GET |
| AC-04 | TC-INVNAME-EXP-API-003 | InvoiceNameExportApiTest#scopedAndAnonymousExportsDoNotLeakInvoiceNames | Контрольна локація, anonymous для всіх трьох endpoints, незмінність даних |

Суміжна регресія: наявні TC-REL-COL-API-001/002/005/006 — структура колонок і тип отримувача, дві вкладки та дати. Framework suite і RegressionSuiteCompletenessTest обов'язкові після змін тестів. Широка ERP-регресія та повна RBAC-матриця не входять до цього scope.

Ризик перегонів: зміна підпису й серіалізації XLSX не змінює залишки, резервування чи генерацію номерів. Окремий конкурентний сценарій не потрібний. Підготовка отримань послідовна.

Дані: ADMIN, власні динамічні root/source/control/supplier; маркери iex-* та eqcomment-*. Фіксовані ID локацій і OWNER_1 не використовуються. Sweep вимкнений, cleanup лише власних ID; архівація перевіряється GET. Читання ресурсної unit/category не змінює довідники.

## Ревізії SUT

| Репозиторій | Forgejo | Робоче дерево | Результат fetch / прочитаний ref |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka; HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; незбережені зміни | Fetch завершився Authentication failed (credentials incorrect/expired). Свіжість не підтверджена. Прочитано наявний forgejo/develop 7fec9a7bb71f158c308aa087775209f2a8eb5c1c (CPMA-1271, 2026-12-11); develop позаду на 441, локальних комітів поза ref — 0 |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka; HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; незбережені зміни | Fetch успішний; отримано і прочитано forgejo/develop c1b860b758028852da11ae7037596b1ad192cab6 (CPMA-1271, 2026-12-11); develop позаду на 548, локальних комітів поза ref — 0 |

Початковий sandbox-fetch не мав доступу до FETCH_HEAD; після дозволеного повтору отримано результати вище. Checkout не перемикався через незбережені зміни; код прочитано git show/git grep ref. Чинні remotes не змінені. Продуктові файли не редагувались. SHA deployment не встановлено.

Перевірено ExcelExportService.accountingName та equipment export headers; frontend EquipmentItemCard і useEquipmentCreate: підпис Назва в накладній, multipart receipt items[].accResourceId = accountingName.trim() || null. Тести відтворюють цей payload і реальний UI submit.

## Результати

Основний прогін **7 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. Усі 7 Allure results мають passed. [Фактичні результати та індекс доказів](cpma-1271-dev-20261212-r1-evidence.md): 14 XLSX-вкладень, 11 скріншотів, HTTP-відповіді та розібрані рядки. Повторні вкладення окремих файлів не рахуються як незалежні перевірки. [TestNG XML](cpma-1271-dev-20261212-r1/testng-results.xml).

| AC | Фактичний результат | Доказ і межі |
|---|---|---|
| AC-01 | PASS: API-001, UI-001, UI-002 | Обидва endpoints і обидві сторінки, звичайний/попартійний XLSX; Unicode А/Б/порожньо, кількості 1/2/3. Усі 4 API export calls = 200, обидва UI flows завантажили файли |
| AC-02 | PASS: UI-004 | Новий label видимий, старого немає; введено Unicode, UI submit, повторний GET та reload, точне значення в XLSX |
| AC-03 | PASS: API-002, UI-003 | Колонка рівно одна, дві різні назви і порожнє значення за інвентарними номерами; окрема UI-одиниця також має введену назву |
| AC-04 | PASS: API-003 та повторні GET у fixture | Порожній контрольний scope, anonymous 401/403 для журналу/глобального експорту/майна; отримання, партії та контрольні одиниці незмінні. Повна рольова матриця не перевірялась |

Попередній HTTP 500 попартійного експорту за відсутності обох назв **не відтворено**. Нових продуктових дефектів у виконаному scope не виявлено. SHA розгорнутого backend не підтверджено, тому причин виправлення за цим прогоном не встановлюємо. `@Description` наявних тестів зберігає контекст історичного дефекту; поточний висновок визначений фактичними результатами.

Суміжна регресія **4 PASS / 0 FAIL / 0 SKIP**, configuration failures 0: TC-REL-COL-API-001/002/005/006. [Докази](cpma-1271-adjacent-dev-20261212-r1-evidence.md), [TestNG XML](cpma-1271-adjacent-dev-20261212-r1/testng-results.xml). Групові JDBC-сценарії не запускались: зміна не зачіпає групові правила.

Framework **191 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. RegressionSuiteCompletenessTest PASS; обидва класи присутні в regression.xml і відповідних domain/UI suites. [XML](framework-testng-results.xml), [підсумок перевірок і cleanup](verification.md). Основний Maven прогін скомпілював актуальні Java зміни, BUILD SUCCESS. Framework та adjacent запускались surefire:test на цих class-файлах послідовно, без конкурентної перекомпіляції. Python sync/collector: py_compile PASS.

## Cleanup

PASS. Обидві cleanupInvoiceExport конфігурації успішні: `Cleanup invoice export: errors=[]`, `Equipment comments cleanup: errors=0`. Власні отримання видалено; equipment GET 404; mappings/співробітників/категорії видалено, ресурс і порожні моделі архівовано. Для всіх 8 локацій основного прогону GET підтвердив active=false. UI-одиниця 3544 також прибрана. Маркери, ID та докази — у [verification.md](verification.md).

Cleanup суміжного прогону PASS: власні запаси прибрано, попартійний вибір вимкнено, ресурси та локації архівовано, для локацій повторний GET active=false. Завершені переміщення залишено як історію ERP за чинним контрактом fixture; це не невдалий cleanup.

## TCM

Конектори налаштовані на застарілі адреси `http://tcm.lab` і `http://localhost:8100`; використано AI API саме погоджених адрес. Токени у звіт не виводяться.

- Production `http://tcm.local`, project 1: [REQ-INVNAME-EXPORT і 7 кейсів](http://tcm.local/projects/1?feature=216), 4 AC. Вимоги, актуальні кроки і зв'язки автоматизації оновлено та перевірено повторним GET. [Readback](tcm-production-records.md).
- Основний [прогін 571](http://tcm.local/test-runs/571): 7 PASS, matched=7, unmatched/outOfScope порожні; результати прогону і кожного кейса перечитані. [Readback прогону та кейсів](cpma-1271-dev-20261212-r1-tcm-production-run.md).
- Суміжний [прогін 572](http://tcm.local/test-runs/572), [REQ-REL-COL і кейси](http://tcm.local/projects/1?feature=176): 4 PASS, matched=4, unmatched/outOfScope порожні. Наявні кейси прочитано до імпорту; результати і зв'язки перечитані після. [Readback](cpma-1271-adjacent-dev-20261212-r1-tcm-production-run.md).
- Stage `http://localhost:18100`, project 1: **заблоковано**, TCP connection refused / WinError 10061 до першого GET. Записи stage не змінені, результати не опубліковані; поточні stage-статуси не підтверджено. [Контракт і payload для відновлення синхронізації](tcm-stage-pending.md).

## Статус

Стан продукту: усі три вимоги CPMA-1271 та суміжний AC-04 пройшли у перевіреному scope на dev. Це не повна ERP/RBAC-регресія й не підтвердження SHA розгортання.

Стан роботи агента: **частково виконано**. API/UI перевірки, суміжна регресія, framework, докази, cleanup і production TCM виконані; stage TCM залишається заблокованим. Умова завершення: відновити stage на localhost:18100, синхронізувати REQ/AC/7 кейсів, імпортувати обидва збережені прогони й перевірити readback. Повторно запускати ERP-тести для цієї синхронізації не потрібно.

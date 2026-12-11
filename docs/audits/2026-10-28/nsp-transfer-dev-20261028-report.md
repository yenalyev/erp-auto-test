# CPMA-1066 — переміщення несерійних результатів, dev

Статус роботи агента: частково виконано — автоматизація, заплановані прогони й TCM завершені; залишилося обмеження початкового cleanup, описане нижче. Ідентифікатор: `nsp-transfer-dev-20261028`. Дата — Europe/Kyiv, 2026-10-28.

## Погоджений scope

Переміщення результату несерійного виробництва як ресурсу з партією, залишки, ізоляція, конкурентні дії, права та UI-видача. Користувач у цьому чаті погодив також прибрати статуси й рахувати строк керівника як два дні від дати початку. Контракт: [REQ-NSP-TRANSFER](../../REQ-NSP-TRANSFER.md).

ERP endpoint перед запуском підтверджений конфігурацією та runner: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не використовується. `use.database=false`, `ssh.enabled=false`, suite sweep вимкнений; очищення лише tracked даних сценарію. Публікація listener вимкнена, фактичні результати синхронізуються окремо зі стабільним remoteRunId.

## Ревізії SUT

- `tk`: гілка checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; після fetch `origin/develop` = `bb936cf155d61cd68143f5e51fb732df80fc1106`. Локальна develop має 0 власних/10 відсутніх комітів. Робоче дерево брудне: перехід/merge не виконані. Реалізацію CPMA-1066 прочитано через `git show origin/develop:path`, commit фічі `4f5d1e50771b3b0eb7d837d171dff1018679ad8a`.
- `tk-ui`: гілка checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; після fetch `origin/develop` = `a48aebb80dc6ddc43eec4af05474542a254949e5`. Локальна develop має 0 власних/11 відсутніх комітів. Робоче дерево брудне: перехід/merge не виконані. Реалізацію CPMA-1066 прочитано через `git show origin/develop:path`, commit фічі `4c63f07f4ccca8363dab5f3febf1a9d722019f82`.

Код у refs не доводить розгортання на dev. Продуктові файли не редагувались. Початкова спроба читання SUT у sandbox дала Permission denied; читання/fetch виконані через дозволений escalation.

## AC → TC → метод → результат

Нижче наведені останні фактичні результати кожного сценарію. Джерело API-001–007/009–011 — широкий прогін nsp-transfer-dev-final-20261028; API-008 — окремий розширений ретест строків; UI-001/002 — окремий UI-ретест. Це 13 різних кейсів, а не твердження про один зелений suite-run.

- AC-01/07/09 → TC-NSP-MOVE-API-001 → `outputIsStockResourceWithBatchWithoutStatus`: **PASS**. Новий ресурс/партія, точна сировина/історія, відсутність status, B/C=0.
- AC-09 → API-002 → `partialThenFullTransferPreservesBatchAndProduction`: **PASS**. 4+6 A→B, приймання, UUID, незмінний snapshot виробництва.
- AC-11 → API-003 → `overdrawAndZeroTransferLeaveStockUnchanged`: **PASS**. 11 при 10 та 0, атомарна відмова.
- AC-05/11 → API-004 → `reductionAndDeletionCannotInvalidateMovedOutput`: **PASS**. Передано 7, зменшення до 6 та DELETE, відмова без часткового rollback.
- AC-12 → API-005 → `competingTransfersCannotDoubleSpendOutput`: **PASS**. 7+7 при 10, latch, один успіх, A=3.
- AC-12 → API-006 → `compatibleTransfersDoNotLoseStockUpdates`: **PASS**. 4+6 при 10, обидва успіхи, A=0.
- AC-12 → API-007 → `simultaneousProductionMintsDistinctBatches`: **PASS**. Два POST одного виробу, різні UUID/номери партій, output/raw=14/72.
- AC-02/03/04 → API-008 → `twoDayBoundaryUsesStartAndAdminMayBackdate`: **PASS**. today-2, today-3, admin, зміна start не обходить строк.
- AC-10 → API-009 → `ownerScopeCannotBeForgedByStorageId`: **PASS**. Новий owner тільки A, чужі C/B відхилені, власна видача дозволена.
- AC-05/08/09 → API-010 → `editDeleteAndFilteredTotalPreserveSibling`: **PASS**. Створення/редагування/видалення, GET total/list, сировина, сусідній запис.
- AC-09 → API-011 → `invalidProductAndAmountDoNotCreatePhantomStock`: **PASS**. Regular як продукт та amount=0, без phantom stock.
- AC-06/07/13 → TC-NSP-MOVE-UI-001 → `existingProductCanBeProducedThroughFormWithoutStatus`: **PASS**. Реальний вибір/submit, відсутні статуси, GET, нова партія без сировини.
- AC-09/13 → UI-002 → `nonSeriesCheckboxOffersProductAndSendsItsBatch`: **PASS**. Реальний checkbox/ресурс/партія/кількість/видача, GET залишків.

Для AC-08 нова суміжна перевірка покриває ADMIN; окремий аудит-актор, Excel, legacy-міграція не включені у нові сценарії й не оголошуються перевіреними. Історичні кейси зі статусами потребують окремої міграції; нові результати не перезаписують їхню історію.

## Перегони та cleanup

Конфліктні й сумісні запити стартують через CountDownLatch з попередньою авторизацією; фіксуються монотонні інтервали початку/кінця й перевіряється їхнє перекриття. Це не доводить перекриття транзакцій БД. Повторів для отримання зеленого результату не планується. Кожен успішний POST tracked до перевірки очікуваного статусу.

Усі сценарії створюють власні A/B/C і ресурс сировини. Партії та результати отримують UUID-маркер. Cleanup: власні видачі → виробництва → надходження → нульові власні залишки → архівація ресурсів/локацій із повторним GET. Видалення сторонніх даних та sweep за префіксами вимкнені. У широкому прогоні, UI-ретесті та ретесті строків configuration failures=0; cleanup підтверджений Allure та повторними GET. Незмінні FINISHED/RETURNED передачі залишаються аудитною історією; повернення stock виконується зворотним переміщенням або CANCELLED→RETURNED.

## TCM

Production MCP endpoint із конфігурації: `http://tcm.lab`, project 1. Local MCP налаштований на `http://localhost:8100`, тому його не використано для local записів; прямий AI API `http://localhost:18100`, project 1, доступний після escalation. REQ-NON-SER-MAN у двох середовищах має DB id 32. Збереження вимог, кейсів і прогону має бути перевірено повторним читанням.

## Фактичні результати

Останні результати: **11 API PASS + 2 UI PASS**, без актуальних FAIL/SKIP у цих кейсах. Підтверджених дефектів продукту у виконаному scope немає. Контрольований 409 сумісної видачі з безпечним повтором погоджений користувачем і не класифікований як дефект.

- Початкова спроба: 0 PASS / 2 FAIL / 11 SKIP, 2 configuration failures. Причини — непогоджене на той момент очікування щодо 409, UI locator та неправильний cleanup. [TestNG](nsp-transfer-dev-20261028-testng.xml), [результати](nsp-transfer-dev-20261028-results.json).
- Друга спроба: 1 PASS / 2 FAIL / 10 SKIP, 1 configuration failure. Причини — спроба видалити незмінну settled-передачу, BigDecimal.equals для 2 проти 2.00000 та зайве згортання початково відкритих партій. Помилки тестів виправлені. [TestNG](nsp-transfer-dev-verified-20261028-testng.xml), [результати](nsp-transfer-dev-verified-20261028-results.json).
- Широкий прогін: **12 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. Усі 11 API і UI-001 пройшли; UI-002 використовував helper, скомпільований до виправлення згортання. [TestNG](nsp-transfer-dev-final-20261028-testng.xml), [результати та докази](nsp-transfer-dev-final-20261028-results.json).
- UI-ретест останнього helper: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. [TestNG](nsp-transfer-ui-retest-20261028-testng.xml), [результати й скріншоти](nsp-transfer-ui-retest-20261028-results.json).
- Розширений ретест API-008: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. Додатково підтверджено дозволені owner UPDATE/DELETE на today−2, GET після збереження/видалення та незмінність старого запису після спроби обійти строк. [TestNG](nsp-transfer-date-retest-20261028-testng.xml), [результати](nsp-transfer-date-retest-20261028-results.json).
- Framework suite: **142 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest=PASS. Фінальний повтор після останнього розширення API-008 також пройшов. [Остаточна перевірка](nsp-transfer-framework-last-code-testng.xml), [попередня](nsp-transfer-framework-final-testng.xml).

## Обмеження та початкове очищення

Початкова помилка cleanup видалила власні залишки разом із партіями до успішного rollback виробництва. Після recovery:

- Усі 6 початкових локацій і 4 ресурси архівовані; GET active=false, залишки=0, pending-передача скасована/повернута. [Підтвердження](nsp-transfer-initial-cleanup-recovery.md).
- Виробництво **1119** і надходження **26936** залишилися історичними записами під архівованою локацією **5814**. Їхнє повне фізичне видалення не виконане: штатний rollback відхилявся після втрати вихідних партій. БД і продуктовий код не змінювались. Для повного видалення потрібен окремо погоджений спосіб відновлення вихідних партій/історії. Цей залишок — наслідок помилки тестового cleanup, а не доведений дефект SUT.
- Дані другої спроби також архівовані, залишки=0, production IDs після GET відсутні. [Підтвердження](nsp-transfer-second-cleanup-recovery.md).
- Пізніші прогони завершили власний cleanup без configuration failures. Історію FINISHED/RETURNED переміщень збережено за контрактом SUT.

AC-02/03/04 закриті розширеним ретестом; AC-01/05/06/07/09/10/11/12/13 мають наведені вище фактичні докази. Для AC-08 підтверджено total/list як ADMIN. Owner/audit читачі AC-08, Excel, legacy-міграція, усі побічні зміни CPMA-1066 та повна ERP-регресія не виконувалися. Старі кейси/автотести зі статусами не мігровані цим набором і не оголошуються сумісними з новим контрактом. Фіча не оголошується повністю перевіреною поза цим scope.

## Збережений стан TCM

- Production: [вимога REQ-NON-SER-MAN, AC і кейси](http://tcm.lab/projects/1?feature=32), project 1. [API-001](http://tcm.lab/test-cases/2295), [API-008](http://tcm.lab/test-cases/2302), [UI-002](http://tcm.lab/test-cases/2305); усі 13 case IDs — 2295–2307.
- Production історія: [267](http://tcm.lab/test-runs/267), [268](http://tcm.lab/test-runs/268), [272 — широкий прогін](http://tcm.lab/test-runs/272), [273 — UI-ретест](http://tcm.lab/test-runs/273), [276 — строки](http://tcm.lab/test-runs/276). Повторним GET підтверджені environment=dev, зв’язки й результати; останній статус кожного з 13 кейсів PASS. [Повний readback](nsp-transfer-production-final-tcm-verified.json).
- Local: [вимога REQ-NON-SER-MAN, AC і кейси](http://localhost:18100/projects/1?feature=32). Прогони [328](http://localhost:18100/test-runs/328), [329](http://localhost:18100/test-runs/329), [333](http://localhost:18100/test-runs/333), [334](http://localhost:18100/test-runs/334); [338 — розширений ретест строків](http://localhost:18100/test-runs/338). Повторним GET підтверджено всі 13 останніх статусів PASS, environment=dev і зв’язки; remoteRunId збережені без дублів. [Повний readback](nsp-transfer-local-tcm.json).

Історичні FAIL/SKIP збережені окремими прогонами; новий PASS їх не стирає. Нові кейси мають виконувані API/UI automation IDs, стабільні @TestCaseId та реєстрацію в regression.xml і non-series-production.xml.

## Код і повторний запуск

- [API-тести](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesTransferApiTest.java).
- [UI-тести](../../../src/test/java/com/erp/tests/ui/NonSeriesTransferUiTest.java).
- [Ізольована fixture](../../../src/main/java/com/erp/fixtures/NonSeriesTransferFixture.java), [UI page](../../../src/main/java/com/erp/pages/NonSeriesTransferPage.java).
- Підтримуваний набір: mvn test -Denv=dev -Dsuite=non-series-transfer; локальний wrapper scripts/run_non_series_transfer_dev.ps1 з вимкненими sweep/listener publishing. Діагностичний -Dtest не завантажує suite listeners, тому результати синхронізовані явно.
- Змінено лише тестові активи erp-auto-test: DTO, schema, fixtures, page object, тести, suites, sync/report helpers та докази. Продуктовий код не редагувався.

# Вибірковий перерахунок глобального плану — dev, 2026-11-20

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Europe/Kyiv. Production ERP не тестується. Джерело очікувань — запит користувача та REQ-GP-SELECTIVE, що уточнює захист ручних локальних правок після зміни техкарти.

## Результат

На ERP dev фінальний прогін gp-selective-dev-20261120-02: **8 PASS / 0 FAIL / 0 SKIP**, configuration failures0, cleanup8 PASS. Framework: **145 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. Дефектів продукту в перевірених сценаріях не виявлено. Перевірено6 AC у наведених нижче межах.

Статус роботи агента: **частково виконано** через недоступну production TCM. API/UI, суміжна регресія, докази, cleanup та local TCM завершені; production REQ/AC/TC і результати не синхронізовані. Це блокування публікації, а не FAIL ERP.

## Фактичне AC → TC → метод → доказ

Префікс усіх ID — TC-GP-SELECT-. GlobalPlanSelectiveRegenerationTest:

- AC-01 → API-001 unaffectedManualChangesSurviveRecalculationAndReplay: **PASS**. A S20→30; B з ручним додаванням M4, видаленням Q та T6→99 зберігає точні output/id/опис/період, C незмінна; повторний generate ідемпотентний. [Allure результат і вкладення GET](gp-selective-dev-20261120-02/evidence/b9ad8094-5f17-4d25-a824-392773fd806a-result.json).
- AC-02 → API-003 staleSnapshotDoesNotDestroyManualPlans + API-001/UI-001/UI-002: **PASS**. Version+1; старий snapshot і плани до reassignment незмінні; справжній старий snapshot відхилено400, нові assignments після успішної генерації прочитані через GET. [Stale400 і незмінність](gp-selective-dev-20261120-02/evidence/de7454c6-e9a7-4a2f-b106-598b99a5d274-result.json), докази успішного replay — API-001/UI-002.
- AC-03 → UI-001 previewCancellationPreservesAllManualPlans: **PASS**. Реальні UI re-open/reassignment/decomposition/preview/cancel, generate POST відсутній; локальні плани й persisted snapshot незмінні. [Результат](gp-selective-dev-20261120-02/evidence/c1a10e1a-f901-46d1-bc34-681993c909fe-result.json), [preview перед скасуванням](gp-selective-dev-20261120-02/evidence/9b05239f-28b2-4441-834c-0f114e4a0aac-attachment.png).
- AC-04 → API-002 explicitConflictChoiceUpdatesAffectedLocationOnly + UI-002 explicitUiChoicePreservesOtherLocations: **PASS обидва**. Конфлікт A/S27→30, явний takeGenerated тільки A/S, GET A30; B/control незмінні. UI натискає «Нове» й підтвердження, перевіряє справжній POST з одним вибором. [API](gp-selective-dev-20261120-02/evidence/94845dc3-ef5f-4d32-bdaa-ee63f3a6fd1f-result.json), [UI](gp-selective-dev-20261120-02/evidence/91ba1832-88ac-480b-aa44-22c3e2303619-result.json), [скріншот явного вибору](gp-selective-dev-20261120-02/evidence/cfa7f252-dcc2-483e-8a69-ba8991df633d-attachment.png).
- AC-05 → API-004 readerCannotRegeneratePlans: **PASS**. Динамічний actor із global-plan.read: GET200, generate403, локальні плани незмінні; actor деактивовано й перечитано enabled=false. [Доказ](gp-selective-dev-20261120-02/evidence/1ccd00af-c468-498e-b6a8-0ec29ca4679b-result.json).
- AC-06 → API-005 concurrentUnrelatedManualEditIsPreserved / API-006 concurrentRegenerationReplayIsIdempotent: **PASS обидва**. Barrier, прогріта auth, client overlap; ручна B T101/V7/M8 без Q з тим самим id і нова A S30 збережені; два generate не створили дублів і не скинули B/control. [Generate + ручна правка](gp-selective-dev-20261120-02/evidence/e9cc0982-3688-4183-a62f-31b58aebff12-result.json), [два generate](gp-selective-dev-20261120-02/evidence/598bf444-6fbf-4617-975b-42b99cd442a3-result.json). В обох парах HTTP200/200, контрольований retry409 не знадобився. Перекриття клієнтських інтервалів приблизно299мс та332мс; перекриття транзакцій БД не доведено.

Обидва варіанти користувача прийнятні: вибір локацій або автоматичний перерахунок лише зачеплених. У dev є preview з вибором конфліктних ресурсів; тест явно обирає нове A/S, не вводячи додаткової вимоги до default конфлікту на зачепленій локації. Усі варіанти мають зберігати незачеплену B.

## Фактичний контракт і свіжість SUT

Fetch origin успішний для обох SUT. Checkout/ff не виконано через сторонні незбережені зміни. Stash/reset/history rewrite не застосовувалися. Обидві локальні develop не мають комітів поза origin/develop (count0).

- tk: branch codex/planerka; HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b;102 dirty paths; прочитаний remote e135111830cb2f6f9d4a34700df91d83942a075a.
- tk-ui: branch codex/planerka; HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9;78 dirty paths; прочитаний remote077c4e3e165461cf0c68d9b82929bbb4653daa46.

HEAD не дорівнює remote, свіжість checkout не підтверджена. Контракт читався git show origin/develop; він відстає від реального dev. Публічний index-5Oj5M1lT.js завантажує GlobalPlanWizardPage-B4R5hywV.js. У ньому POST /global-plans/{id}/generate/preview {blocks} та POST /generate {blocks,takeGenerated:[{storageId,resourceId}]}; generation-preview-* controls. [Збережений розгорнутий контракт](deployed-generation-contract.md). SHA backend невідомий.

Старий GlobalPlanFixture.prepareDecompositionChain використовує конфігураційні локації, тому він не викликається новим тестом. Новий fixture створює root/A/B/control, власні ресурси й техкарти, повний GP snapshot, ручні B та контрольний план. Replay використовує збережені assignments, змінює invalid map id та залежну кількість S20→30, як rescale клієнта. Порожні assignments не підміняють користувацький flow.

## Прогін, регресія, cleanup та TCM

Підтримуваний suite global-plan-selective-regeneration,8 кейсів; клас у global-plans/ui/regression. Суміжна регресія: initial generate, структурне versioning, stale guard, snapshot replay, no-op repeat, доступ, concurrent edits. Перегони обов'язкові через ризик втрати одночасної ручної правки й дублювання локальних планів. Перекриття транзакцій БД не доводиться.

Перед запуском перевірено runner: dev, browser auth, database=false, ssh=false, tcm/google listeners disabled, suite sweep=false. [Runner](../../../../scripts/run_gp_selective_dev.ps1), [автотести](../../../../src/test/java/com/erp/tests/ui/GlobalPlanSelectiveRegenerationTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/GlobalPlanSelectiveFixture.java), [suite](../../../../src/test/resources/suites/global-plan-selective-regeneration.xml). Тестовий endpoint preview та його request factory зареєстровані у фреймворку. Продуктовий код не редагувався.

- Історичний gp-selective-dev-20261120-01: **1 PASS / 0 FAIL / 7 SKIP**,8 configuration failures у cleanup. Помилка тесту: очікував GET404 для вже видаленого плану; entity-based permission guard повертає403 раніше за not-found handler. DELETE були успішні. Виправлено перевірку:403/404 плюс незалежний GET списку планів власної локації, який мусить бути порожнім. Жодне бізнес-очікування не послаблено. [Первинні результати](gp-selective-dev-20261120-01/results.json), [TestNG](gp-selective-dev-20261120-01/testng.xml).
- Фінальний gp-selective-dev-20261120-02: **8 PASS**,0 FAIL/SKIP/configuration failures,8 cleanup PASS. [Результати](gp-selective-dev-20261120-02/results.json), [TestNG](gp-selective-dev-20261120-02/testng.xml), [індекс Allure доказів](evidence-index.json). Збережено11 скріншотів, включно з ключовими UI-кроками. Компільована фінальна версія відповідає запущеним Java-тестам.
- Framework gp-selective-framework-20261120-02: **145 PASS**,0 FAIL/SKIP; allRunnableErpTestsAreRegisteredInRegressionSuite PASS. Запущено на тих самих фінальних classes/test-classes. [Підсумок](framework-results.json), [TestNG](framework-testng.xml). git diff --check для змінених tracked файлів без помилок.

Cleanup фінального прогону видалив8 власних GP і24 локальні/контрольні плани; деактивував власні техкарти,56 ресурсів і32 локації. Кожен hook повторно перевірив GP404, порожні списки планів A/B/C, відсутність активних власних карт, resource/storage active=false; рольовий actor enabled=false. Власні ID/names збережені в8 manifests поруч із результатами. Sweep сторонніх даних вимкнений.

Для всіх8 manifests першого прогону виконана окрема **read-only** перевірка через штатні ApiExecutor/ApiEndpointDefinition: GP404, порожні списки планів усіх32 локацій,56 resource active=false,32 storage active=false з точним збігом names, активних власних карт немає. [Незалежний доказ](run01-cleanup-verified.json), [verifier](../../../../scripts/VerifyGpSelectiveCleanup.java). Початковий sandbox запуск verifier не мав DNS-доступу до dev; дозволений мережевий запуск пройшов. Не залишено непідтверджених тестових даних цих двох прогонів.

Local TCM http://localhost:18100, project1: [REQ-GP-SELECTIVE190 з6 AC та8 кейсами](http://localhost:18100/features/190) збережена й перечитана. Parent [REQ-GLOBAL-PLAN68](http://localhost:18100/features/68) прочитано до зміни; пошук ручних правок/перерахунку не знайшов відповідних кейсів. Вузько уточнено старе AC-GP-16 про повторну генерацію; інші parent AC перевірено як незмінні. Local MCP спрямований на8100, тому використано AI API18100 з власним local token; import405 оброблено підтримуваним autotest API того самого18100 після читання suite.

Кейси: [API-001](http://localhost:18100/test-cases/2298), [API-002](http://localhost:18100/test-cases/2299), [API-003](http://localhost:18100/test-cases/2300), [API-004](http://localhost:18100/test-cases/2301), [API-005](http://localhost:18100/test-cases/2302), [API-006](http://localhost:18100/test-cases/2303), [UI-001](http://localhost:18100/test-cases/2304), [UI-002](http://localhost:18100/test-cases/2305). Automation=true, stable IDs і AC links перевірено; останні8 executionStatus=PASS/AUTO. Історію збережено: [run411 —1 PASS/7 SKIP](http://localhost:18100/test-runs/411), [run412 —8 PASS](http://localhost:18100/test-runs/412). matched8 для кожного, unmatched/outOfScope0; збережені статуси збігаються з TestNG. [Повний readback вимог, кейсів і двох прогонів](local-tcm-verified.json).

Production TCM http://tcm.lab, project1, tcm-ai-prod: MCP get/search **fetch failed**. Незалежний DNS lookup поза sandbox підтвердив **[Errno11001] getaddrinfo failed**. [Доказ блокування](production-tcm-blocked.json). Не синхронізовані REQ-GP-SELECTIVE,6 AC,8 кейсів, уточнення parent AC-GP-16 і2 фактичні прогони. [Підготовлений payload](tcm-pending-payload.json) і обидва tcm-import.json збережені. Для завершення потрібне відновлення DNS/мережевого доступу до tcm.lab; після цього виконати read-before/upsert/readback тим самим helper:

```powershell
python scripts/sync_tcm_gp_selective.py --audit docs/audits/2026-11-20/gp-selective-20261120-01 --environment production --results docs/audits/2026-11-20/gp-selective-20261120-01/gp-selective-dev-20261120-01/tcm-import.json docs/audits/2026-11-20/gp-selective-20261120-01/gp-selective-dev-20261120-02/tcm-import.json
```

Повна ERP-регресія, historical months, exports, production orders і повна матриця ролей не входили у scope. Перевірка409/retry реалізована, але в цьому виконанні обидва конкуренти успішні200; поведінка409 фактично не спостерігалась. Default ручного конфлікту на зачепленій локації та id заміненого A не є вимогами цього запиту. Межі не перешкоджають оцінці6 AC у перевіреному сценарії, але висновок не поширюється на довільні склади/карти або всі конкурентні розклади.

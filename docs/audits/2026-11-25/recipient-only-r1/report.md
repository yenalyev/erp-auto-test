# Регіони локації лише одержувача — dev, 25.11.2026

Статус: ретест виконано, описаний дефект на поточному dev не відтворюється. ERP: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Production ERP не використовується. Джерело очікувань — опис користувача 25.11.2026 та уточнений AC-01 у [вимозі](../../../REQ-LOC-REGION-ARCHIVE.md).

## Покриття до запуску

- AC-01 → TC-LRA-API-009 → `StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive`: два регіони FULL_ACCESS/REGIONS, тільки RECIPIENT, точні ID/назви/режими/ролі, page=0,size=500, пагінація size=1, незалежний контроль. Заплановано.
- AC-01 → TC-LRA-UI-007 → `StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard`: реальна картка, обидва режими, назви-посилання, тільки «Одержувач», переходи в обидва регіони, відсутність стороннього регіону, незмінність даних. Заплановано.
- AC-02 → TC-LRA-API-009: повторне читання після KEEP_ALL. Заплановано як близьку регресію. Інші AC архівування/прав — суміжна регресія підтримуваного suite `location-region-archive`, не розширення бізнес-контракту.
- Права: ADMIN для підготовки та основного сценарію; створений runtime actor у наявних API/UI кейсах AC-09, без фіксованих ID локацій.
- Framework suite та `RegressionSuiteCompletenessTest`: заплановано після зміни тестів. Обидва змінені класи вже включені в `regression`, `storage-regions`, `ui` та `location-region-archive` за належністю.

Предмет дефекту — читання списку та відображення, без зміни спільних залишків, номерів чи резервувань; окремий concurrency-тест для цього читання не потрібен. Підтримуваний suite додатково містить наявну конкурентну регресію архівування; її контракт не змінювався.

## Підготовка і TCM

Повторно використано стабільні TC-LRA-API-009 та TC-LRA-UI-007. UI раніше охоплював тільки REGIONS; тепер обидва режими на одній локації, з перевіркою переходів. API розширено перевірками пагінації, метаданих, відсутніх MEMBER/LOCATION та контролю. Очікування на дефекті залишають FAIL. Дані ізольовані; cleanup alwaysRun перевіряє DELETE регіонів через 404 та архівацію локацій через повторний GET.

Вимогу, 10 AC та 16 наявних виконуваних кейсів синхронізовано в обидва TCM і прочитано після запису:

- Stage: [вимога](http://localhost:18100/projects/1?feature=197), [API-кейс](http://localhost:18100/test-cases/by-test-id/TC-LRA-API-009), [UI-кейс](http://localhost:18100/test-cases/by-test-id/TC-LRA-UI-007), [readback](stage-contract-readback.md).
- Production: [вимога](http://tcm.local/projects/1?feature=203), [API-кейс](http://tcm.local/test-cases/by-test-id/TC-LRA-API-009), [UI-кейс](http://tcm.local/test-cases/by-test-id/TC-LRA-UI-007), [readback](prod-contract-readback.md). На цьому endpoint вимога була відсутня; створена зі стабільними business ID після перевірки.

MCP фактично спрямовані на старі localhost:8100 і tcm.lab, тому використано AI API правильних адрес localhost:18100 і tcm.local. Токени не збережено в доказах.

## Код SUT

[URL, гілки, SHA, fetch та стан checkout](sut-provenance.md). Обидва checkout мають сторонні зміни, тому не переключалися й не оновлювалися. Frontend Forgejo fetch успішний. Backend fetch відхилено авторизацією; ref згодом оновився зовнішнім процесом, прочитаний за зафіксованим SHA, власним fetch свіжість не підтверджена. У прочитаному SQL є відбір одержувача в основному та count-запиті. Це свідчить про код реалізації, але не доводить розгортання на dev.

## Фактичні результати

`recipient-only-dev-r1`, 25.11.2026, 15:52–16:02 Europe/Kyiv: **25 PASS / 0 FAIL / 0 SKIP**, configuration methods: 121 PASS, configuration failures: 0. Це 22 виконання 16 кейсів фічі (з DataProvider) і 3 кейси суміжної регресії. TestNG і Allure узгоджені. Історичні прогони 24.11.2026 не перезаписані.

API: власна локація 10044, регіони 250 (FULL_ACCESS) і 251 (REGIONS). Початковий GET page=0,size=500 повернув рівно два рядки з точними назвами, режимами й `roles=[RECIPIENT]`, `totalElements=2`. Обидві сторінки size=1 узгоджені з count. Після KEEP_ALL — ті самі записи; MEMBER/LOCATION залишилися порожніми. Контрольний регіон 252 не потрапив до target; стан контролю збережено. [Відповіді](api-evidence.md).

UI: власна локація 10091, регіони 280 і 281. Реальна картка показала обидві назви-посилання, тільки «Одержувач» та правильний режим у title іконки; клік кожної назви відкрив правильний URL та заголовок регіону. Обидва browser GET повернули ті самі регіони; стороннього контрольного рядка немає, дані після навігації не змінилися. Скріншоти картки й переходу перевірено візуально. [Докази й скріншоти](evidence-index.md).

Перший framework прогін: 158 PASS / 1 FAIL / 0 SKIP. Єдиний FAIL — RegressionSuiteCompletenessTest: паралельно створений ResourceInvoiceNamesApiTest ще не був зареєстрований. Під час перевірки інший процес уже додав API/UI класи до regression.xml; агент цього завдання не змінював реєстрацію. Після зміни зовнішнього стану framework-r2 завершився: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0; RegressionSuiteCompletenessTest — PASS. Історію r1 збережено. [Докази TestNG](execution.md).

## Фактичне трасування AC → TC → метод → результат

Назви методів і зв'язки TC збережено у [вимозі](../../../REQ-LOC-REGION-ARCHIVE.md); [TestNG доказ кожного методу](execution.md).

- AC-01 → TC-LRA-API-001/009, TC-LRA-UI-001/007 → `allRolesAreDeduplicatedAndPaginated`, `recipientOnlyRegionsAreListedBeforeAndAfterArchive`, `cardShowsMergedRolesModeAndNavigableRegion`, `recipientOnlyRegionIsVisibleInCard` → PASS. Основний scope дефекту перевірено в обох режимах, включно з UI навігацією.
- AC-02 → TC-LRA-API-003/009, TC-LRA-UI-002 → `explicitAndDefaultKeepPreserveArchivedMemberships`, `recipientOnlyRegionsAreListedBeforeAndAfterArchive`, `emptyAndArchivedCardsKeepRegionSection` → PASS.
- AC-03 → TC-LRA-UI-003 → `everyManualEntryShowsRegionsAndCancelDoesNotMutate`, 5 входів → PASS.
- AC-04 → TC-LRA-API-002/008, TC-LRA-UI-004 → `unenrollAllIsPersistedAuditedAndNotRestored`, `concurrentArchivesDoNotLoseUnrelatedMemberships`, `bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` → PASS у погодженій частині MEMBER/LOCATION. Поведінка видалення RECIPIENT не уточнювалася цим запитом і не проголошується перевіреним бізнес-рішенням.
- AC-05 → TC-LRA-API-003/007, TC-LRA-UI-004 → `explicitAndDefaultKeepPreserveArchivedMemberships`, `noRegionsArchivesNormally`, `bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` → PASS.
- AC-06 → TC-LRA-API-004/005 → `activeChildBlocksArchiveWithoutChangingRegions`, `stockBlocksArchiveWithoutChangingRegions` → PASS.
- AC-07 → TC-LRA-API-002 → `unenrollAllIsPersistedAuditedAndNotRestored` → PASS.
- AC-08 → TC-LRA-API-002, TC-LRA-UI-004 → `unenrollAllIsPersistedAuditedAndNotRestored`, `bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` → PASS.
- AC-09 → TC-LRA-API-006, TC-LRA-UI-006 → `readerCanReadButCannotArchiveOrUnenroll`, `readerSeesRegionsWithoutMutationActions` → PASS.
- AC-10 → TC-LRA-UI-005 → `archiveDialogUsesAgreedQuestionAndActionLabels` → PASS.
- Суміжна регресія TC-STR-006/007/008 → `StorageDeactivationTest#testDeactivateStorageHidesFromActiveNames`, `#testUnarchiveStorageRestoresActiveNames`, `#testDeactivatedNameCanBeReusedForNewStorage` → PASS.

Нових продуктових дефектів не виявлено. Початковий Actual `content=[]` у цьому прогоні не спостерігався. Повна ERP-регресія не запускалася; відкриті питання А–Д попередньої вимоги не входять до нового ретесту. Конкурентна регресія показала перекриття клієнтських запитів та збереження контролю; це не доводить одночасність транзакцій БД.

## Cleanup

22 alwaysRun hooks фічі — PASS; повторними GET перевірено 66 власних локацій (`active=false`) та 47 власних регіонів (HTTP 404). [ID та readback](cleanup.md). Фінальні GET п'яти додаткових локацій суміжної регресії після suite cleanup також підтвердили `active=false`: [доказ](adjacent-cleanup-readback.md). Разом підтверджено архівацію 71 власної локації та видалення 47 власних регіонів. Ресурс і runtime actors прибрані штатними hooks, configuration failures немає.

## Синхронізація фактичного прогону TCM

- Stage: [прогін фічі 470](http://localhost:18100/test-runs/470) — 16 PASS; [суміжна регресія 471](http://localhost:18100/test-runs/471) — 3 PASS. [Readback фічі](recipient-only-dev-r1-stage-run-verified.md), [readback регресії](recipient-only-dev-r1-regression-stage-run-verified.md).
- Production: [прогін фічі 377](http://tcm.local/test-runs/377) — 16 PASS; [суміжна регресія 378](http://tcm.local/test-runs/378) — 3 PASS. [Readback фічі](recipient-only-dev-r1-prod-run-verified.md), [readback регресії](recipient-only-dev-r1-regression-prod-run-verified.md).

В обох TCM перевірено environment=dev, точний набір testId/status та актуальні executionStatus пов'язаних кейсів; unmatched/outOfScope немає. Синхронізація використовує окремий remoteRunId цього виконання, попередні прогони збережені.

Статус роботи агента: завершено погоджений scope ретесту, докази збережено, cleanup та обидва TCM підтверджено. Стан продукту в цьому scope: PASS, описаний дефект не відтворився. Обмеження свіжості backend-коду наведено окремо і не підміняє результат реального ERP dev.

## Відтворюваність запуску

Java 21 (Corretto 21.0.9). Спочатку `mvn test-compile -DskipTests` — BUILD SUCCESS. Далі без повторної компіляції:

```powershell
mvn -o -B surefire:test -Denv=dev -Dsuite=location-region-archive -Duse.database=false -Dssh.enabled=false -Dframework.browser.channel=chrome -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsurefire.reportsDirectory=target/recipient-only-dev-r1/surefire-reports -Dallure.results.directory=target/recipient-only-dev-r1/allure-results
mvn -o -B surefire:test -Denv=dev -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsurefire.reportsDirectory=target/recipient-only-framework-r1/surefire-reports -Dallure.results.directory=target/recipient-only-framework-r1/allure-results
```

Suite XML listeners завантажуються. Автопублікацію вимкнено; фактичні результати імпортуються окремо ідемпотентно через правильні TCM endpoint. Raw логи/Allure лишаються в `target`; у звіт переносяться лише вибрані докази без сесій та облікових даних.

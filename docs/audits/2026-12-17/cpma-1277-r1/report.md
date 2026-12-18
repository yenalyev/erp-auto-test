# CPMA-1277 — окремі партії складових розбору

Дата: 17.12.2026, Europe/Kyiv. **Агент: роботу завершено в погодженому scope; cleanup і синхронізація обох TCM підтверджені.** Продукт: у перевіреному scope дефектів не виявлено.

Фактичні ERP endpoints підтверджено runtime-логом: **https://dev.cukerochka.sbs/server**, frontend https://dev.cukerochka.sbs. Production ERP не тестувався.

## Результат

| Прогін | PASS | FAIL | SKIP | Configuration failures |
|---|---:|---:|---:|---:|
| Нові сценарії r1 | 6 | 0 | 0 | 0 |
| Суміжна CRUD-регресія r1 | 7 | 0 | 0 | 0 |
| Фінальний suite r2: нові сценарії + ізольований CRUD | **13** | **0** | **0** | **0** |
| Framework r1 | 193 | 0 | 0 | 0 |
| Framework r2, остаточна версія коду | **193** | **0** | **0** | **0** |

RegressionSuiteCompletenessTest — PASS в обох framework-прогонах. Первинну помилку застосування Allure @Description до класу виправлено до ERP-запусків. Компіляція остаточного коду успішна; git diff --check для змінених файлів успішний.

## AC → TC → автотест → фактичний доказ

Методи нижче належать `src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java`.

| AC / область | TC | Метод | Результат та доказ r2 |
|---|---|---|---|
| AC-04 CPMA-1277 | TC-DIS-COMP-001 | eachComponentHasSeparatePersistedBatchAndExactStock | PASS: 2 номенклатури, різні UUID, GET запису/партій, 2.5 input → 1.25/3.75 output, точні залишки, незмінна контрольна локація |
| AC-04, lifecycle-регресія | TC-DIS-COMP-002 | updateAndDeleteKeepComponentBatchIdentityAndReverseStock | PASS: редагування 2→3, стабільні UUID, 1.5/4.5 у партіях; DELETE повертає точний початковий стан |
| AC-04, негативна регресія | TC-DIS-COMP-003 | missingAndCrossResourceBatchNamesAreRejectedAtomically | PASS: null/пробіли та спільна назва для різних ресурсів → 400; журнал, партії й залишки незмінні |
| AC-04, права | TC-DIS-COMP-004 | readerCannotCreateComponentBatches | PASS: disassembly.read=true/create=false на власній локації; POST →403 без побічних змін |
| AC-04, race: сумісні запити | TC-DIS-COMP-005 | concurrentCompatibleRecordsShareOnlyTheirOwnComponentBatches | PASS: 200/200, по одній партії кожної номенклатури, 2.5/7.5, input -5; без дублів і lost update |
| AC-04, race: різні техкарти | TC-DIS-COMP-006 | concurrentDifferentMapsCannotMixRecipesInComponentBatch | PASS: 200/400, рівно один набір 1/3, input -2; без змішаних рецептів і часткового запису |
| AC-01, суміжна регресія | TC-DIS-001…007 | DisassembleCrudApiTest: createDisassembleAdjustsStock; deleteDisassembleRestoresInput; updateDisassembleAdjustsStock; createDisassembleAddsProducedComponent; updateDisassembleRecalculatesBothStocks; deleteDisassembleReversesBothStocks; disassembleDoesNotChangeAnotherLocationStock | 7 PASS; create/update/delete, отриманий компонент, ізоляція іншої локації |

[Фактичні результати r2](r2/results.md), [TestNG фічі](r2/feature/testng-results.xml), [TestNG framework](r2/framework/testng-results.xml), [Allure: відповіді API, UUID, залишки, перекриття та cleanup](r2/allure-evidence.md).

Конкурентні запити підготовлені зі спільного початкового стану, авторизація прогріта, старт синхронізований barrier. Зафіксовано перекриття клієнтських інтервалів у сумісному й конфліктному сценаріях. Це не доводить перекриття транзакцій БД; результат не є load-тестом.

## Зміни тестових активів

- Новий DisassembleComponentBatchFixture і шість @TestCaseId; підтримуваний suite `disassemble-component-batches` включає нові тести й наявний CRUD; новий клас також у production/regression.
- ProcessResourceOutputRequest та ResourceUsageResponse підтримують outputs[].batchNumber; триаргументний конструктор request збережено, null-поле не змінює payload інших доменів.
- DisassembleDataFactory передає номер на output; CRUD читає його з output, відповідно до нового API, а не зі знятого singular поля запису.
- CRUD створює власні parent/source/main/control, використовує ADMIN, прибирає власні записи й техкарту, перевіряє архівацію GET. DisassembleFixture відстежує створені записи для cleanup.
- [Бізнес-контракт і перевірки](../../../REQ-MFG-DIS-COMP.md), runner `scripts/run_disassemble_component_batches_dev.ps1`, sync/collector `scripts/*disassemble_component*`.

## Cleanup

Фінальний r2: `cleanup` і `cleanupIsolatedStorage` — PASS, без configuration failures. Власні записи розбору видалені перед обнуленням запасів; техкарти деактивовані; всі власні локації та ресурси підтверджені неактивними повторним GET; scoped reader вимкнений і перевірений GET. Історичні надходження та записи інвентаризації cleanup зберігаються на архівних локаціях. Масове очищення сторонніх артефактів вимкнене.

Перший новий прогін r1: cleanup PASS. У первинному legacy CRUD r1 локації архівовані старим hook; окремо виконано [cleanup recovery](crud-r1-cleanup.md) за [точним manifest](crud-r1-owned-manifest.md): техкарта деактивована, ресурси неактивні за GET. Історичні розбори r1 збережені на архівних локаціях. Чужі parent/source не змінювались.

## Межі

AC-04 і релевантна AC-01 регресія перевірені API. Чинні AC-02 (формат автоматичних номерів) та AC-03 (Excel) цим запитом не змінені й не запускались. UI-вимог у CPMA-1277 немає, UI окремо не перевірявся. Міграція історичних партій, повна матриця ролей, усі види номенклатур і повна ERP-регресія не входили в цей scope.

## Код контракту

| Репозиторій | Forgejo | Гілка та HEAD робочого дерева | Отриманий і прочитаний develop | Fetch / checkout |
|---|---|---|---|---|
| tk | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | fdc3e7fe52d4e33c501d031e115560d4700c7bc0 | fetch успішний; дерево має сторонні зміни, checkout не оновлювався; читання git show |
| tk-ui | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 2a98f1857cf2a63ef5ccb789ae09b5f440a0e4c8 | fetch успішний; дерево має сторонні зміни, checkout не оновлювався; читання git show |

Локальні develop не мають власних комітів поза Forgejo (left=0), відстають на 484/586 відповідно. Читано DisassemblyBatchIT, DisassembleProcessFacade, DisassembleProcessValidator, controller, DTO; frontend useDisassembleCreate.handleSubmit. Payload містить inputs per-run і outputs з окремим batchNumber. Код не доводить розгортання на dev.

## TCM

REQ-MFG-DIS / AC-04 і TC-DIS-COMP-001…006 оновлені та перечитані в обох TCM. Чинні інші AC не переписані; відсутні stage TC-DIS-004…007 скопійовані з production-контракту й перевірені GET. Автоматизація пов’язана з реальними @TestCaseId.

Історичний feature r1: [production 762](http://tcm.local/test-runs/762), [stage 435](http://localhost:18100/test-runs/435), 6 PASS у кожному; [production readback](tcm-production-run.md), [stage readback](tcm-stage-run.md). Суміжний CRUD r1: [production 764](http://tcm.local/test-runs/764), [stage 436](http://localhost:18100/test-runs/436), 7 PASS у кожному; [production readback](crud-r1/tcm-production-run.md), [stage readback](crud-r1/tcm-stage-run.md). Фінальний r2: [production 765](http://tcm.local/test-runs/765), [stage 437](http://localhost:18100/test-runs/437), **13 PASS у кожному**; [production readback](r2/tcm-production-run.md), [stage readback](r2/tcm-stage-run.md). Повторним GET звірено всі 13 статусів, фактичні executedAt, environment=dev, зв’язки з AC і поточні executionStatus кейсів. Історичні прогони збережено.


| TCM | Вимога / AC-04 | Нові тест-кейси |
|---|---|---|
| Production | [REQ-MFG-DIS](http://tcm.local/features/99) | [001](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-001), [002](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-002), [003](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-003), [004](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-004), [005](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-005), [006](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-006) |
| Stage | [REQ-MFG-DIS](http://localhost:18100/features/99) | [001](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-001), [002](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-002), [003](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-003), [004](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-004), [005](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-005), [006](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-006) |

[Production визначення — readback](tcm-production.md); [stage визначення — readback](tcm-stage.md); [створені stage-копії CRUD](tcm-stage-crud-alignment.md). Дані прогонів містять фактичне ERP-середовище dev, а не середовище самого TCM. Статуси й часи виконання початкових двох прогонів звірено з TestNG XML.

Фінальна звірка завершення: усі релевантні AC мають PASS і докази; підтримуваний suite і framework виконані на остаточному коді; configuration failures відсутні; cleanup підтверджений; REQ/AC/TC і три історичні прогони синхронізовані в production та stage TCM. Невиконаних перевірок у погодженому scope немає. Межі scope наведено вище.


## Додаткова UI-перевірка 18.12.2026

За наступним запитом користувача виконано UI-створення та повторне відкриття окремих партій складових. Історичний scope цього API-звіту збережено; [новий UI-звіт і докази](../../2026-12-18/cpma-1277-ui-r1/report.md).

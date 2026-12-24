# CPMA-1277 — UI редагування та видалення

18.12.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs/server, frontend https://dev.cukerochka.sbs.
**Агент: роботу завершено в погодженому scope; UI, framework, cleanup і синхронізація обох TCM підтверджені.** Продукт: у перевіреному lifecycle окремі партії та точні залишки підтверджені.

## План покриття

AC-04 → TC-DIS-COMP-UI-002 → uiEditKeepsComponentBatchesAndRecalculatesStock → PASS: UI create 2.5 → UI edit 3.5 → reload → UI edit 1 → reload; ті самі номери/UUID, точні залишки UI/API та незмінний контроль.
AC-04 → TC-DIS-COMP-UI-003 → uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing → PASS: UI create/edit, cancel native confirm без змін, confirm DELETE, journal/reload/GET 404, відкат актуальних 3.5 input і двох партій, UI/API залишки 100/0/0, контроль незмінний.
Суміжний TC-DIS-COMP-UI-001 → uiCreatesAndReopensSeparateComponentBatches → PASS.

Усі методи — DisassembleComponentBatchUiTest. Клас уже у regression/production/ui/disassemble-component-batches. Після кожного методу прибираються лише власні розбори; після класу — техкарти, ресурси й локації. Остання зміна лишається лише на архівній власній локації за правилом ERP.

## Код контракту з Forgejo

Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; робоча codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; dirty tree. Fetch успішний, отримано/читано develop 1fa6154832c65495bfa6e598225488bc08f5fbcc; local develop 0 власних / 485 позаду.
Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; робоча codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; dirty tree. Fetch успішний, отримано/читано develop 4b2dbcc4712361db80da59e513691b5a934f024f; local develop 0 власних / 587 позаду. Checkout обох не оновлювався через сторонні зміни; читання git show.
UI update payload: shift snapshot, items[0] з id, disassembledItemId, techMapId, amount/date/time та outputs.resourceId/amount/totalAmount/batchNumber. Клієнт не передає inputs на edit. Delete: journal row button + window.confirm → DELETE з id/storageId. Прочитано update page/hook, journal useProductionListPage/production-cells; backend контракт відповідає попередньому UI-прогону.
Конкурентні stock/batch інваріанти вже перевірені API у попередньому scope. Цей запит — послідовний UI lifecycle; формат автоматичних номерів, ролі та повна регресія не розширюються.

## Історія до остаточного запуску

- r1: 1 PASS / 2 FAIL / 0 SKIP, configuration failures 0; tracked cleanup методів і класу PASS; framework 193 PASS і RegressionSuiteCompletenessTest PASS. Два FAIL — помилка UI stock-хелпера, який обрізав повні назви до 24 символів і отримував кілька рядків. До цієї звірки виконано реальні UI PUT/DELETE/cancel, підтверджено API залишки та UUID. На скріншотах залишки правильні. Додано окреме точне читання рядків за повною назвою без зміни очікувань. [Фактичні результати r1](attempt-r1/results.md), [докази r1](attempt-r1/evidence.md).
- r2: зупинився на testCompile через залежність нового стороннього тесту, що з’явилася під час збірки. ERP tests не виконувались, TCM-прогін не вигадувався. Сторонній код не редагувався. [Причина](compile-r2.md).
- r3: повторна збірка успішна після появи залежності; фінальні 3 PASS / 0 FAIL / 0 SKIP.


## Фінальний результат r3

**3 PASS / 0 FAIL / 0 SKIP**. Усі configuration hooks, cleanupMethodRecords після кожного методу та cleanup класу — PASS. **Framework: 193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS на остаточному коді. Скріншоти й Allure/TestNG звірено, компіляція й git diff --check для змінених файлів успішні.

### AC → TC → метод → результат і доказ

| AC / TC | Метод DisassembleComponentBatchUiTest | Фактичний результат | Доказ |
|---|---|---|---|
| AC-04 / TC-DIS-COMP-UI-001 | uiCreatesAndReopensSeparateComponentBatches | PASS: створення через UI, дві окремі партії, UI journal/editor/reload, GET UUID/stock | [TestNG](attempt-r3/testng-results.xml), [Allure](attempt-r3/evidence.md) |
| AC-04 / TC-DIS-COMP-UI-002 | uiEditKeepsComponentBatchesAndRecalculatesStock | PASS: UI 2.5→3.5→1, реальні PUT; обидва номери та UUID незмінні; UI editor/reload і UI/API stock точні; контроль незмінний | [Збільшення: Залишки](attempt-r3/screenshot-15.png), [номери після зменшення і reload](attempt-r3/screenshot-19.png), [Зменшення: Залишки](attempt-r3/screenshot-20.png) |
| AC-04 / TC-DIS-COMP-UI-003 | uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing | PASS: UI create/edit, cancel native confirm зберігає snapshot запису/партій/залишків; confirm виконує DELETE; журнал/reload і GET 404 підтверджують відсутність; відкат актуального обсягу 3.5; контроль незмінний | [Скасування](attempt-r3/screenshot-6.png), [журнал після DELETE/reload](attempt-r3/screenshot-7.png), [Залишки після DELETE](attempt-r3/screenshot-8.png) |

### Перерахунок залишків (UI та API)

| Стан | Input resource 18920 | Складова 18921 | Складова 18922 | Контроль 18923 |
|---|---:|---:|---:|---:|
| Перед створенням | 100 | 0 | 0 | 7 |
| Розбір 2.5 | 97.5 | 1.25 | 3.75 | 7 |
| UI збільшення до 3.5 | 96.5 | 1.75 | 5.25 | 7 |
| UI зменшення до 1 (TC-002) | 99 | 0.5 | 1.5 | 7 |
| UI DELETE після обсягу 3.5 (TC-003) | 100 | 0 | 0 | 7 |

Інша створена локація 19422: input 100, контроль 7, обидві складові 0 — незмінні на всіх кроках. Після DELETE нульові outputs приховані типовим фільтром UI; їхня відсутність допустима, API підтверджує 0 на кожній номенклатурі та у відповідних партіях. Вхідний ресурс 100 і контроль 7 відображаються на UI. Тест перевіряє нуль, якщо рядок лишився видимим.

### Стабільність партій

Для редагованого запису **17351**:

| Складова | Незмінний номер | Незмінний UUID після збільшення/зменшення |
|---|---|---|
| 18921 | Р-18.12.2026-18921-3 | 1bbdcdbf-5d69-4bc4-af3a-760eb38696d4 |
| 18922 | Р-18.12.2026-18922-3 | 7d31e6db-c8fa-4289-a85f-093122abb6da |

Для видаленого через UI запису **17350**: партії Р-18.12.2026-18921-2 / d2f9349e-1609-4f47-96bd-afb81795ca88 та Р-18.12.2026-18922-2 / cad62132-3300-411b-8499-e44245e5e116 зберегли UUID після редагування; cancel не змінив їхнього стану; після confirm DELETE їхній залишок 0. Метадані партії можуть зберігатися з нульовим залишком; фізичне видалення metadata не є вимогою.

## Cleanup і межі

У r1 та r3 усі tracked cleanup hooks PASS. У r3 UI-видалений 17350 прибраний із cleanup-трекера лише після GET 404 і перевірки journal; записи 17349/17351 очищені API в AfterMethod після закінчення відповідних UI-сценаріїв. Власні техкарти деактивовані; локації 19419/19420/19421/19422 та ресурси 18920/18921/18922/18923 перевірені неактивними повторним GET. Єдина остання зміна лишається тільки на архівній власній main-локації за правилом ERP. Історичні надходження й інвентаризації cleanup збережені. Чужі дані та глобальний orphan sweep не очищались.

Зміни внесено лише в erp-auto-test. Додано UI lifecycle-методи до [наявного тесту](../../../../src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java), взаємодії з editor/confirm у DisassembleCreateFormPage, точне читання рядків у UnitManagementPage та підтвердження UI delete у fixture. Мутації create/update/delete виконані браузером; API — arrange, readback і cleanup. Використано підтримуваний runner із -Dtest=DisassembleComponentBatchUiTest; suite listeners у такому режимі не завантажуються, результати публікуються явно. Клас уже зареєстрований у regression/production/ui/disassemble-component-batches.

Погоджений scope UI редагування/видалення покрито; повна ERP-регресія, матриця ролей і конкурентні UI-редагування не запускались. Stock/batch race invariants вже перевірені API у попередньому scope. Нові дефекти продукту в перевіреному сценарії не виявлені. Попередній FAIL stock-хелпера збережено окремо, assert не послаблено.

[Фактичні результати r3](attempt-r3/results.md), [26 скріншотів і API-докази](attempt-r3/evidence.md), [Framework XML](attempt-r3/framework-testng-results.xml).

## TCM

REQ-MFG-DIS / AC-04: бізнес-текст AC не змінено; документацію доповнено lifecycle-покриттям. UI-кейси 002/003 з реальними uiAutomationIds і automation=true створені/оновлені та перечитані в обох TCM. [Production визначення](tcm-production-definitions.md), [stage визначення](tcm-stage-definitions.md).

Історичний r1: [production 779](http://tcm.local/test-runs/779), [stage 452](http://localhost:18100/test-runs/452), 1 PASS / 2 FAIL; actualResult містить причину помилки автоматизації. r2 — лише compilation failure, ERP-прогін відсутній. Фінальний r3: [production 782](http://tcm.local/test-runs/782), [stage 454](http://localhost:18100/test-runs/454), 3 PASS у кожному. [Production readback](attempt-r3/tcm-production-run.md), [stage readback](attempt-r3/tcm-stage-run.md).


Суміжна AC-01 (списання input, зарахування outputs та відкат при видаленні) також перевірена тими самими UI-002/003: PASS, доказ — таблиця залишків UI/API вище. Кейси збережені під AC-04 для lifecycle партій, без дублювання сценаріїв.

| TCM | Вимога | Нові UI lifecycle-кейси | Фінальний прогін |
|---|---|---|---|
| Production | [REQ-MFG-DIS / AC-04](http://tcm.local/features/99) | [UI-002](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-UI-002), [UI-003](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-UI-003) | [782 — 3 PASS](http://tcm.local/test-runs/782) |
| Stage | [REQ-MFG-DIS / AC-04](http://localhost:18100/features/99) | [UI-002](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-UI-002), [UI-003](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-UI-003) | [454 — 3 PASS](http://localhost:18100/test-runs/454) |

Повторним GET звірено визначення, automation links, AC/feature, усі actualResult причин r1 FAIL, фактичні executedAt й статуси r1/r3 з TestNG XML; у фінальному прогоні та поточних кейсах усі 3 PASS, environment=dev. Історичні прогони збережено; r2 не публікувався, бо ERP tests не запускались.

Фінальна звірка: погоджені UI AC/TC мають фактичні PASS і докази; 193 framework PASS, completeness PASS; configuration failures відсутні; cleanup підтверджений; TCM production/stage синхронізовані та перечитані. Невиконаних дій у погодженому scope немає.

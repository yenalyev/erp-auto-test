# CPMA-1277 — UI редагування та видалення

18.12.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs/server, frontend https://dev.cukerochka.sbs.
Агент: підготовка. Продукт: результат ще не встановлено.

## План покриття

AC-04 → TC-DIS-COMP-UI-002 → uiEditKeepsComponentBatchesAndRecalculatesStock → заплановано: UI create 2.5 → UI edit 3.5 → reload → UI edit 1 → reload; ті самі номери/UUID, точні залишки UI/API та незмінний контроль.
AC-04 → TC-DIS-COMP-UI-003 → uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing → заплановано: UI create/edit, cancel native confirm без змін, confirm DELETE, journal/reload/GET 404, відкат актуальних 3.5 input і двох партій, UI/API залишки 100/0/0, контроль незмінний.
Суміжний TC-DIS-COMP-UI-001 → uiCreatesAndReopensSeparateComponentBatches → заплановано.

Усі методи — DisassembleComponentBatchUiTest. Клас уже у regression/production/ui/disassemble-component-batches. Після кожного методу прибираються лише власні розбори; після класу — техкарти, ресурси й локації. Остання зміна лишається лише на архівній власній локації за правилом ERP.

## Код контракту з Forgejo

Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; робоча codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; dirty tree. Fetch успішний, отримано/читано develop 1fa6154832c65495bfa6e598225488bc08f5fbcc; local develop 0 власних / 485 позаду.
Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; робоча codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; dirty tree. Fetch успішний, отримано/читано develop 4b2dbcc4712361db80da59e513691b5a934f024f; local develop 0 власних / 587 позаду. Checkout обох не оновлювався через сторонні зміни; читання git show.
UI update payload: shift snapshot, items[0] з id, disassembledItemId, techMapId, amount/date/time та outputs.resourceId/amount/totalAmount/batchNumber. Клієнт не передає inputs на edit. Delete: journal row button + window.confirm → DELETE з id/storageId. Прочитано update page/hook, journal useProductionListPage/production-cells; backend контракт відповідає попередньому UI-прогону.
Конкурентні stock/batch інваріанти вже перевірені API у попередньому scope. Цей запит — послідовний UI lifecycle; формат автоматичних номерів, ролі та повна регресія не розширюються.

## Історія до остаточного запуску

- r1: 1 PASS / 2 FAIL / 0 SKIP, configuration failures 0; tracked cleanup методів і класу PASS; framework 193 PASS і RegressionSuiteCompletenessTest PASS. Два FAIL — помилка UI stock-хелпера, який обрізав повні назви до 24 символів і отримував кілька рядків. До цієї звірки виконано реальні UI PUT/DELETE/cancel, підтверджено API залишки та UUID. На скріншотах залишки правильні. Додано окреме точне читання рядків за повною назвою без зміни очікувань. [Фактичні результати r1](attempt-r1/results.md), [докази r1](attempt-r1/evidence.md).
- r2: зупинився на testCompile через залежність нового стороннього тесту, що з’явилася під час збірки. ERP tests не виконувались, TCM-прогін не вигадувався. Сторонній код не редагувався. [Причина](compile-r2.md).
- r3: повторна збірка після появи залежності; результат очікується.

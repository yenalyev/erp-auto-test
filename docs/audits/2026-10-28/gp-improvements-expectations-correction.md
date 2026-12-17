# Корекція очікувань глобальних планів — 28.10.2026

Користувач уточнив, що фактичні дані за майбутні вересень 2028 або грудень 2027 неможливі. Попереднє очікування було помилкою тестового контракту. Висновок GP-PREV-001 відкликано; продуктового виправлення для цього висновку не потрібно.

## Уточнений контракт

Для майбутнього плану використовується останній завершений календарний місяць від дати перегляду в Europe/Kyiv. На 28.10.2026 плани на жовтень 2028 і січень 2028 мають показувати 01–30.09.2026. Семантику історичних планів цим уточненням не визначено.

Оновлено [вимоги](../../REQ-GP-IMPROVEMENTS.md), AC-GP-18 і два наявні кейси зі збереженням ID. Стабільні автотести:

- AC-GP-18 → TC-GP-PREV-UI-001 → GlobalPlanImprovementsUiTest#futureOctoberPlanUsesLatestCompletedMonth: **PASS**. Майбутній план, GET 01–30.09.2026, ID виробу й три метрики відповідають API. [HTTP-доказ](gp-improvements-20261028-r4-evidence/TC-GP-PREV-UI-001-request-1.md), [screenshot](gp-improvements-20261028-r4-evidence/TC-GP-PREV-UI-001-0.png).
- AC-GP-18 → TC-GP-PREV-UI-002 → GlobalPlanImprovementsUiTest#futureJanuaryPlanUsesLatestCompletedMonth: **PASS**. Січневий майбутній план використовує 01–30.09.2026; грудень 2027 не запитується. [HTTP-доказ](gp-improvements-20261028-r4-evidence/TC-GP-PREV-UI-002-request-1.md), [screenshot](gp-improvements-20261028-r4-evidence/TC-GP-PREV-UI-002-0.png).
- Регресія вибору продукції: TC-PLN-SELECT-API-001 → PlanProductSelectionApiTest#oneMultipleAndClearedSelectionRecalculateWithoutChangingPlans, TC-PLN-SELECT-API-002 → PlanProductSelectionApiTest#nonProductSelectionIsEmptyAndLocationPermissionIsRequired, TC-PLN-SELECT-UI-001 → GlobalPlanImprovementsUiTest#userSelectsOneThenMultipleProductsAndResetsCalculation — **3 PASS**, без зміни очікувань. [TestNG](gp-improvements-20261028-r4-evidence/testng-results.xml).

## Виконання

ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Фактичні endpoints перевірені конфігурацією й запитами; production ERP не тестувався.

- `global-plan-improvements`, gp-improvements-20261028-r4: **5 PASS / 0 FAIL / 0 SKIP**, configuration/cleanup failures **0**. [Результати](gp-improvements-20261028-r4-results.json), [TestNG](gp-improvements-20261028-r4-evidence/testng-results.xml).
- `framework`, gp-improvements-framework-20261028-r4: **142 PASS / 0 FAIL / 0 SKIP**; RegressionSuiteCompletenessTest — PASS. [Framework TestNG](gp-improvements-expectations-framework-testng.xml).
- Python scripts пройшли py_compile; у коді й актуальних вимогах немає посилань на попередні назви двох методів.
- Cleanup hooks обох класів пройшли. Власні глобальні плани видалені з повторним GET 404, локальні плани видалені, ресурси/техкарти архівовані; для локацій перевірено GET active=false, для користувача — enabled=false. Загальний sweep залишився вимкненим; сторонні артефакти не очищалися.

Робота агента щодо корекції завершена. Перевірений продукт відповідає уточненим очікуванням для майбутніх планів; попереднього календарного дефекту за цим контрактом немає.

Історичні r1–r3 та їхні FAIL збережені як докази виконання попередніх очікувань. Вони не переписуються на PASS. Поточний результат визначається новим окремим прогоном за уточненим контрактом.

## TCM

Production: [REQ-GLOBAL-PLAN](http://tcm.lab/projects/1?feature=68), [REQ-PLN-002](http://tcm.lab/projects/1?feature=107). Local: [REQ-GLOBAL-PLAN](http://localhost:18100/projects/1?feature=68), [REQ-PLN-002](http://localhost:18100/projects/1?feature=107). AC-GP-18, документацію й два кейси оновлено за уточненням; стабільні ID збережені. Readback полів та результатів пройдено в обох TCM, latest статуси всіх 5 кейсів — PASS, automation=true.

- Production кейси: [TC-GP-PREV-UI-001](http://tcm.lab/test-cases/by-test-id/TC-GP-PREV-UI-001), [TC-GP-PREV-UI-002](http://tcm.lab/test-cases/by-test-id/TC-GP-PREV-UI-002); нові прогони [264 — 2 PASS за уточненим періодом](http://tcm.lab/test-runs/264), [265 — 3 PASS регресії вибору](http://tcm.lab/test-runs/265).
- Local кейси: [TC-GP-PREV-UI-001](http://localhost:18100/test-cases/by-test-id/TC-GP-PREV-UI-001), [TC-GP-PREV-UI-002](http://localhost:18100/test-cases/by-test-id/TC-GP-PREV-UI-002); прогони [323 — 2 PASS](http://localhost:18100/test-runs/323), [325 — 3 PASS](http://localhost:18100/test-runs/325).
- Підтвердження: gp-improvements-expectations-tcm-prod-sync.json, gp-improvements-expectations-tcm-local-sync.json, gp-improvements-20261028-r4-tcm-local-runs.json. Local адресовано явно http://localhost:18100; production — через tcm-ai-prod. Історичні FAIL не переписувалися; нові PASS отримано фактичним новим виконанням.

Межі покриття залишаються: первинні ненульові історичні суми та комбінації вибору продукції з ненульовими stock/produced не перевіряються цією корекцією. Змінено лише контракт тестування; код SUT не змінюється.

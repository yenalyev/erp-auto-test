# Карти розкрою у виробничому плануванні

## Середовище

ERP dev — `https://dev.cukerochka.sbs`. API — `https://dev.cukerochka.sbs/server`. Dev OpenAPI опублікував маршрути операцій, планів, розрахунку й експорту. Frontend dev містить тип «Карта розкрою». Перевірки використовують ізольовані parent, work і control, окремі ресурси, обладнання, персонал і зміну. [Вимога та покриття](../../../REQ-MFG-CUTTING.md).

## Джерела контракту

- Backend. Робоче дерево `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, 102 змінені або нові записи. Локальний `develop` — `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, на 338 комітів позаду наявного `forgejo/develop`. Fetch повернув помилку автентифікації. Фактично прочитано наявну ревізію `26db326f64b8d02fdbe38f78d5eef4246dc2dacb`, її свіжість не підтверджено. Розгорнуті маршрути додатково звірено через OpenAPI dev. [Forgejo remote](https://forgejo.faita.army/CandyShop/candyshop-backend.git) · [PR #20](https://forgejo.faita.army/CandyShop/candyshop-backend/pulls/20).
- Frontend. Робоче дерево `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, 78 змінених або нових записів. Локальний `develop` — `3d7bbc089eb320b8918e7a43f79492023f13a836`, на 435 комітів позаду отриманого `forgejo/develop`. Fetch успішний. Отримано й прочитано `04906616cbdf2f1cd8285879ebb5d5cd156cb128`. Checkout залишився на робочій гілці через локальні зміни. [Forgejo remote](https://forgejo.faita.army/CandyShop/candyshop-frontend.git).

## Межі перевірки

Основний план має одну спільну карту для двох операцій, одне обладнання та один тижневий горизонт. Окремих прогонів для змішаного розкрою за кількома картами, переналаштування обладнання, місячного горизонту й попереднього перегляду факту зміни в цьому наборі немає. Перетин виміряно за часом двох клієнтських запитів до solver.

## Карти розкрою та планування

Контрольний прогін `cutting-dev-20261201-04` завершився з **7 PASS, 0 FAIL, 0 SKIP** без конфігураційних збоїв. [Результати TestNG і Allure](results.md).

- AC-01 → `TC-TM-CUT-API-001` → `persistsAndVersionsCuttingMapInItsLocation` → PASS. Повторні GET підтвердили тип, групу, історію, нову норму та межу видимості робочої локації для тимчасового актора.
- AC-02 → `TC-TM-CUT-API-002` → `rejectsMissingAndMultipleInputsAndAlternativeGroups` → PASS. Три некоректні варіанти відхилено з HTTP 400. Пошук за тестовою назвою порожній.
- AC-03 → `TC-TM-CUT-UI-001` → `createsFiltersAndReopensCuttingMap` → PASS. Форма зберегла один вхід і два виходи, фільтр показав потрібну карту, повторне відкриття підтвердило збережене. [Форма](evidence/cutting-form.png) · [Фільтр](evidence/cutting-filter.png).
- AC-04 → `TC-TM-CUT-API-003` → `rejectsDirectManufacturingWithoutStockChanges` → PASS. Пряме виготовлення повернуло HTTP 400 для `technologicalMapId`. Робочий і контрольний залишки збіглися зі snapshot.
- AC-05 → `TC-TM-CUT-API-004` і `TC-TM-CUT-UI-002` → `operationPersistsOnlyMatchingActiveCuttingPatterns` і `selectsCuttingPatternAndEquipmentInOperationWizard` → PASS. API відхилив повторну, невідповідну й звичайну карту. Майстер зберіг сумісну карту, обладнання й 4 листи/год. [Майстер](evidence/operation-wizard.png).
- AC-06 → `TC-TM-CUT-API-005` → `solvesSharedCuttingDemandOnceAndExportsBothParts` → PASS. План №10, версія 3, `SOLVED`. Спільна карта №5813 дала A=4 і B=6 у двох запусках на обладнанні №3274. Excel підтвердив обидва виходи й потребу у двох листах. Повторні GET підтвердили збереження залишків. [Завдання плану](evidence/solved-plan.md) · [Excel](evidence/cutting-plan.xlsx).
- AC-07 → `TC-TM-CUT-API-005` → `startConcurrentSolve` → PASS. Клієнтські інтервали двох POST перетнулися. Один запит повернув HTTP 200, другий — HTTP 400 для `status`. Збережений план містив рівно два потрібні запуски. [Перекриття запитів](evidence.md).

## Framework

`framework` завершився зі **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest` підтвердив реєстрацію runnable тестів у `regression.xml`. [Результати](results.md).

## Суміжна регресія

`tech-map-adjacent` завершився з **12 PASS, 1 FAIL, 0 SKIP** без конфігураційних збоїв. Пройшли глобальні та виробничі плани, двовихідний калькулятор, одновихідні форми й журнал. У тесті редагування виробничого плану додано очікування, доки форма підвантажить назву збереженого виробу. [Результати](results.md).

**HTTP 500 при прямому читанні видаленого виготовлення** — повторний прояв `TC-TM-ADJ-API-002`.

1. Створити виготовлення з двома виходами й записати його ID. У контрольному прогоні це №17241 на локації №14677.
2. Видалити запис і звірити повернення залишків.
3. Запросити `GET /api/v1/productions/17241?storageId=14677`. Очікувана відповідь для відсутнього запису — контрольована 4xx. Фактична відповідь — `500 Something went wrong`.

Пряме посилання на видалений запис повертає серверну помилку. [Відповідь dev](evidence.md) · [Попередній звіт](../tm-mo-dev-r1/report.md).

## Прибирання

Контрольний прогін має 7 підтверджень прибирання фікстури без помилок. Повторні GET підтвердили архівацію власних локацій, ресурсів, зміни та плану. Активні операції прибрано, тестове обладнання після видалення отримання повертає 404. Підсумковий sweep видалив 0 додаткових локацій і 0 областей. [Докази](evidence.md).

Проміжні діагностичні запуски виявили застарілий enum JSON-схеми, відсутнього постачальника в setup, передчасне читання UI, порівняння числових типів і різну точність часу між POST та GET операції. Початковий асерт очищення зміни очікував відсутність рядка. Фактичний GET для зміни №350 повернув версію 2 зі статусом `DELETED`. Виправлення виконано в тестових активах.

## TCM

Обидва TCM підтвердили документацію вимоги, 7 критеріїв, 7 кейсів та їхні зв’язки з автоматизацією. Повторне читання прогонів підтвердило 7 PASS для фічі й 12 PASS та 1 FAIL для суміжної регресії ERP dev.

- Production TCM. [Вимога й кейси](http://tcm.local/projects/1?feature=207) · [Прогін фічі №446](http://tcm.local/test-runs/446) · [Суміжний прогін №447](http://tcm.local/test-runs/447).
- Stage TCM. [Вимога й кейси](http://localhost:18100/projects/1?feature=123) · [Прогін фічі №143](http://localhost:18100/test-runs/143) · [Суміжний прогін №144](http://localhost:18100/test-runs/144).

## Тести

- [Створення і валідація CUTTING через API](../../../../src/test/java/com/erp/tests/functional/tech_map/CuttingTechMapApiTest.java).
- [Операції, розрахунок, concurrent solve і Excel](../../../../src/test/java/com/erp/tests/functional/tech_map/CuttingProductionPlanningApiTest.java).
- [Форма карти та майстер операцій у Playwright](../../../../src/test/java/com/erp/tests/ui/CuttingTechMapUiTest.java).
- [Підтримуваний suite](../../../../src/test/resources/suites/tech-map-cutting.xml).

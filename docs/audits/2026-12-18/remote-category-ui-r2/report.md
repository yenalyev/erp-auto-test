# Службова категорія віддаленого майна — dev, 18.12.2026

Статус роботи: **частково виконано**. Основний UI-маршрут перевірено, знайдений блокер; збереження категорії віддаленому майну через UI не досягнуте. Суміжний UI-015 потребує адаптації до поточної навігації. Продукт: вимога не підтверджена, доступний маршрут з довідника не працює.

ERP dev: https://dev.cukerochka.sbs; backend https://dev.cukerochka.sbs/server. Production ERP не тестували. [План](plan.md), [бізнес-контракт](../../../IMP-EQU-SREQ-REMOTE-CATEGORY.md).

## Результати та покриття

| AC → кейс → метод | Результат і межі |
|---|---|
| AC-10 → TC-EQU-SREQ-UI-016 → remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate | Виявлений блокер переходу з лічильника «без категорії». Категорія створена через UI, remote видно в «Майні служби», але count не відкриває робочий список. |
| AC-10 → UI-016 → bulk select/category/save → GET/reopen | Не досягнуто через попередній блокер. Немає PASS призначення через UI. |
| AC-10 → UI-016 → права та ізоляція | A read/update/service.update підтверджені; target/control update=false. Before/after GET і контроль до призначення — у navigation readback фінального прогону. Ізоляція після успішного remote save не перевірена. |
| AC-10 → TC-EQU-SREQ-UI-015 → acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker | FAIL/Allure broken: старий helper відкриває /equipment, а простір служби показує вітрину. Прийняття запиту та позначення виконані; category-крок не досягнуто. Не є доказом дефекту API категоризації. |
| AC-10 → TC-EQU-SREQ-API-012 → markedEquipmentCountsInServiceDashboardAndLocationFilters | PASS: службові лічильники й assets за локаціями. Не доводить UI save. |
| AC-10 → UI refresh/counters після remote save, помилки/часткові пропуски, виключення B/unmarked із фільтра | Неперевірено: UI save недосяжний; поточний UI-016 не має повного покриття всіх цих критеріїв. |
| Конкурентна категоризація/зміна позначки | Не виконано; можливий інваріант serviceCategory.service=equipment.service потребує окремого конкурентного сценарію. Не зараховано до PASS. |

Повна ERP-регресія не запускалася. Наявні стабільні кейси повторно використані. Клас зареєстрований у domain, ui та regression suites. Автотест доповнено точним assert переходу та GET/readback до очікування списку; очікування не послаблені.

## Дефект UI: лічильник не відкриває майно для категоризації

1. ADMIN створює динамічні A, target L та контрольні локації, власну й позначену A віддалену одиниці без категорії.
2. Користувач A має equipment.read/update/service.update на A, read на L; update на L/control відсутнє.
3. Через UI створити категорію A, перевірити лічильник «Не вказано: 2 одиниці» та remote у «Майні служби».
4. Повернутись до «Категорій майна» й натиснути «2 одиниці».

Expected: відкривається список відповідного майна A з доступним UI-призначенням категорії віддаленій одиниці; право update L не потрібне.

Actual: лишається /equipment-categories, робочий список не відкривається. У r2 старе очікування списку завершилось timeout; r3 додає безпосередній assert URL і readback. Віддалена категоризація не виконана. Вплив: службовий користувач не може пройти погоджений маршрут категоризації віддаленого майна. Це інша поточна точка блокування, ніж історичне виключення remote через storageIds=A.

Доказ реалізації: у frontend Forgejo ServiceCategoriesPanel.tsx лічильник без категорії — span без Link/onClick. Backend ServiceCategoryController.assign перевіряє equipment.update на serviceId; ServiceCategoryFacade.assign змінює serviceCategory лише для позначених службою одиниць. Код не є доказом deployed API PASS.

## Джерело коду

| SUT | Forgejo URL | Робоча гілка / HEAD | Отримана й прочитана ревізія |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | forgejo/develop / 41461522cb11667fa744c573a758236cb00ed688 |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | forgejo/develop / b90c0cc03f435b5cc2f157b9a776ca33ce32eb76 |

Для обох git fetch forgejo успішний поза sandbox. Checkout не оновлювали: робочі дерева з локальними змінами; читання через git show/grep forgejo/develop. Local develop має 0 власних комітів і відстає відповідно на 489/589. Продуктові файли не редагувались.

## Історія виконань

r1 UI та суміжний r1: sandbox DNS ERR_NAME_NOT_RESOLVED до створення сценарних даних. Це SKIP тестів і configuration/cleanup errors, не продуктові FAIL. Збережені окремо. r2 виконувався поза sandbox; UI-016 FAIL (Allure broken), API-012 PASS, UI-015 FAIL (Allure broken). У r2 configuration failures=0, cleanup та globalTeardown PASS. r3 — окремий прогін уточненого UI-016, історія попередніх запусків збережена.

Останні результати трьох кейсів: **1 PASS / 2 FAIL / 0 SKIP**. Один FAIL — продуктова відсутність UI-переходу, другий — несумісність наявного UI-015 із поточним маршрутом. Історія всіх 5 прогонів: **1 PASS / 3 FAIL / 3 SKIP**; configuration errors є лише в sandbox r1. [Підсумки](execution-summary.md), [параметри імпорту TCM](run-payloads.md).

Фінальний r3: **0 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. A=20055, L=20052, remote=4642, own=4643; маркер eqqty-1d1467a4. URL після кліку https://dev.cukerochka.sbs/equipment-categories. [Структурований before/after GET та UI requests](remote-category-ui-20261218-r3-navigation.md), [Allure/TestNG і cleanup](remote-category-ui-20261218-r3-results.md), [скриншот після кліку](screenshots/remote-category-ui-20261218-r3/99436131-f539-4d93-bda6-87da7ad54812-attachment.png).

Cleanup r3: PASS, service request errors=0, quantity errors=0, 1 власна категорія видалена з повторним порожнім GET; користувач деактивований, власні receipts/майно прибрані, 6 створених локацій/служб архівовані з readback. Retained retired history=[]; сторонні дані не очищались. Cleanup суміжного r2 та UI r2 також PASS. У sandbox r1 cleanup мав configuration failure через той самий DNS до створення сценарних даних; не подаємо цей запуск як cleanup PASS.

Framework після уточнення Java: **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. Попередній framework також 193 PASS. [Результати, completeness та SHA256 джерела](framework-and-source.md), [фінальний framework XML](remote-category-framework-20261218-r2/testng-results.xml).

Тести: [EquipmentServiceRequestUiTest.java](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java), [API regression](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java). Синхронізація: [verify_remote_category_ui.py](../../../../scripts/verify_remote_category_ui.py).

## TCM

Контракт, AC-10 і UI-016 оновлено без зміни погоджених очікувань чи ID. [Production readback](production-definitions-verified.md), [stage readback](stage-definitions-verified.md). Вимоги: [production REQ 230](http://tcm.local/features/230), [stage REQ 160](http://localhost:18100/features/160). Кейси: [production UI-016](http://tcm.local/test-cases/2961), [stage UI-016](http://localhost:18100/test-cases/1895). UI/API automation IDs та історія збережені.

**Синхронізація завершена в обох TCM:** п'ять окремих прогонів production 807–811 та stage 479–483. Фінальний UI-016: [production 811](http://tcm.local/test-runs/811), [stage 483](http://localhost:18100/test-runs/483). Нові результати не переписали попередні прогони; remoteRunId стабільні, повторна синхронізація не створює дублів. Повторний GET перевірив склад і статуси кожного прогону та останні статуси усіх трьох кейсів: [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). Інфраструктурні SKIP і технічний FAIL UI-015 мають явні причини. Непідтверджені PASS не публікувалися.

Умова завершення невиконаної частини: доступний UI-маршрут категоризації віддаленого майна; адаптований UI-015 до поточної навігації; тоді bulk select → category → save → GET/reopen, refresh/counters, негативні сценарії/ізоляція B та конкурентна зміна категорії/позначки. Виправлень SUT у цьому завданні немає.

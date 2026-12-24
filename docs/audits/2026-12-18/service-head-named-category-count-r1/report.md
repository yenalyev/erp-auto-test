# Керівник служби: перехід із лічильника конкретної категорії

ERP dev: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Europe/Kyiv: 18.12.2026. Scope: перевірити заповнену категорію; доповнити баг-тікет UI-016 лише за фактичною спорідненою помилкою, не переносити FAIL «Не вказано» на інший маршрут.

## Контракт та виконане покриття

Використано існуючий **REQ-EQU-SCAT / AC-11 → TC-EQU-SCAT-UI-010 → ServiceCategoryUiTest#countLinkOpensServiceAssetsFilteredByCategory**, без дублювання кейсу чи створення runnable класу. Клас уже в service-categories/ui/regression.

Сценарій: лише віддалене позначене майно. Категорія C містить дві позначені A одиниці на різних динамічних L1/L2; контрольні одиниці — категорія D, без категорії A, служба B та без служби. Stock A=[]. Керівник служби — штатна «Керівник локації» лише на A, без ручних permission grants; перевіряються read/update A=true та update L1/L2=false.

**PASS:** у довіднику реальний count C=2 → click → Майно служби з serviceCategory=C → рівно дві очікувані remote, чотири контрольні одиниці виключені. Повторний GET категорії має count=2, before/after GET всіх шести одиниць незмінний. Записані href, source/destination URL, visible row IDs, роль, screenshots; cleanup з GET, framework і completeness.

API використовується лише для arrange/readback/cleanup. Сам перехід — реальний UI-клік. Нових залишкових/конкурентних операцій ця read-only перевірка не додає; конкурентні сценарії та повна ERP-регресія не запускаються.

## Джерела коду

Backend Forgejo https://forgejo.faita.army/CandyShop/candyshop-backend.git: fetch успішний, отриманий/прочитаний forgejo/develop 5822b4c7f6594e23210e2164324aa00fb9118998. Checkout codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; local develop only=0, behind=491.

Frontend Forgejo https://forgejo.faita.army/CandyShop/candyshop-frontend.git: fetch не завершувався, перерваний після очікування; свіжість **не підтверджена**. Прочитаний наявний forgejo/develop 41d25c31f4c184c614a2d65963ed42423e9506d6. Checkout codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; local develop only=0, behind=590. У ServiceCategoriesPanel конкретна категорія має Link на /equipment/service/assets?serviceCategory=id, «Не вказано» — окремий span. Код не замінює deployed UI-прогін.

Обидва checkout мають локальні зміни (102/78 entries), не перемикались/не оновлювались; SUT не редагувався. Runtime endpoint dev перевірений; production ERP не тестували.

## Виконання та TCM

Окремий run service-head-named-category-count-20261218-r1: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. [TestNG/Allure та cleanup](service-head-named-category-count-20261218-r1-results.md), [XML](service-head-named-category-count-20261218-r1/testng-results.xml), [виконані перевірки](execution-summary.md). Generic collector latestCounts рахує лише префікс TC-EQU-SREQ і не використовується для цього SCAT кейсу; фактичний PASS підтверджений TestNG/Allure та import payload.

Фактичні дані: A=20121, категорія C=116 з count=2, remote IDs 4687 та 4688 на різних фізичних локаціях. Контрольні IDs 4689/4690/4691/4692 (D/uncategorized/B/free) не потрапили до списку. Href і фактичний URL: `/equipment/service/assets?serviceCategory=116`. DOM рядки рівно `service-assets-row-4687`, `service-assets-row-4688`. [Структурований drilldown із before/after GET](named-category-drilldown.md), [роль та effective permissions](role-readback.md).

Screenshots: [count=2 до кліку](screenshots/service-head-named-category-count-20261218-r1/8dcedf48-543a-4200-896e-31cad7d4e07a-attachment.png), [список після кліку](screenshots/service-head-named-category-count-20261218-r1/16704150-4d87-430f-84dd-dadef50d1aff-attachment.png).

Cleanup/globalTeardown **PASS**, errors=0: видалені 2 категорії A та 6 сценарних одиниць/receipts, актор деактивований, моделі та 6 локацій/служб архівовані з повторними GET. Categories A/B порожні, retained retired history=[], маркер eqqty-ec0f8b2e. Сторонні дані не очищалися, sweep=false.

Framework **193 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, RegressionSuiteCompletenessTest PASS — [summary](service-head-named-category-count-framework-20261218-r1-summary.md), [XML](service-head-named-category-count-framework-20261218-r1/testng-results.xml), [SHA256 модифікованого джерела](tested-source-hash.md). git diff --check PASS. Нових runnable класів немає.

## Висновок щодо UI-016

Роль керівника служби та лічильник **конкретної** категорії перевірені: перехід працює й правильно фільтрує позначене віддалене майно. Проблема UI-016 («Не вказано» не відкриває список) **не відтворюється цим маршрутом**. Тому баг-тікет UI-016 не розширювали новим дефектом; його scope залишається «Не вказано». Тест UI-016 і прямий edit UI-017 у цьому прогоні не перезапускалися; їхні останні результати не змінені. У документацію додано лише факт окремого робочого named-category маршруту.

Статус роботи агента: **виконано погоджений scope**. Продукт: цей конкретний count-маршрут PASS; загальна повнота AC-10/AC-11 та відсутність інших дефектів цим одним кейсом не заявляються.

## Синхронізація TCM

Актуалізовано існуючий UI-010 у production/stage зі збереженням ID, automation та історії; AC не змінені — [production definitions](production-definitions-verified.md), [stage definitions](stage-definitions-verified.md). REQ/IMP доповнені фактом нового PASS, бізнес-очікування не переписані під реалізацію.

| Запис | Production | Stage |
|---|---|---|
| REQ-EQU-SCAT / AC-11 | [239](http://tcm.local/features/239) | [169](http://localhost:18100/features/169) |
| TC-EQU-SCAT-UI-010 | [3047](http://tcm.local/test-cases/3047) | [1983](http://localhost:18100/test-cases/1983) |
| Новий named-count прогін | [819](http://tcm.local/test-runs/819) | [491](http://localhost:18100/test-runs/491) |

Синхронізація **завершена в обох TCM**: GET прогону та кейсу підтвердив PASS — [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). UI-016 до/після імпорту незмінний, executionStatus=FAIL — [production](production-UI-016-preserved.md), [stage](stage-UI-016-preserved.md). Фінальні REQ/IMP docs звірені з локальними Markdown, AC незмінні — [production](production-final-docs-verified.md), [stage](stage-final-docs-verified.md). Історичні прогони збережені; нове виконання має окремий remoteRunId.

Код: [ServiceCategoryUiTest.java](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java), [collector/sync](../../../../scripts/verify_named_category_count.py).

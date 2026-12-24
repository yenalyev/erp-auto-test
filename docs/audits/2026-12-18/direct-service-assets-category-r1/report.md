# Категоризація безпосередньо через «Майно служби»

ERP dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. Дата Europe/Kyiv: 18.12.2026. Застосовано test-feature, scope — прямий маршрут через assets без лічильника «Не вказано», роль керівника служби.

## Контракт і виконане покриття

Роль користувача за прямим уточненням: **керівник служби A**. Технічне представлення: штатна «Керівник локації» scoped лише на створену службу A, через `serviceLocationHead`; без ручних permission grants. Перевіряються role grant, effective equipment.read/update на A і відсутність equipment.update на L1/L2. Попередні scoped actors не оголошуються перевіркою цієї штатної ролі.

REQ-EQU-SREQ / AC-10 → **TC-EQU-SREQ-UI-017** → `serviceHeadAssignsRemoteCategoryDirectlyFromServiceAssets`:

1. ADMIN готує дві позначені A віддалені одиниці на L1/L2, одиницю B та непозначену; stock A=[]. Усі локації динамічні, без OWNER_1/config IDs.
2. Керівник служби створює категорію через UI довідника; напряму відкриває «Майно служби».
3. Обирає рядок remote → меню картки → «Редагувати» → «Категорія служби» → вибір A → «Зберегти».
4. Повторний GET перевіряє serviceCategory, збереження інших полів; контрольні remote/B/unmarked незмінні. Повторне відкриття форми підтверджує категорію.
5. Screenshots ключових кроків, fixture cleanup з повторними GET, framework і RegressionSuiteCompletenessTest.

Жодного API assign або переходу з count. Перед відсутньою/disabled дією зберігаються readback та screenshot; очікувана UI-можливість дає FAIL, не API-обхід. UI-016 не запускається й не закривається результатом UI-017. Повна ERP-регресія та конкурентні зміни категорії/позначки не входять у цей окремий маршрут; їхні попередні межі збережені.

## Код SUT

Backend Forgejo https://forgejo.faita.army/CandyShop/candyshop-backend.git; frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git. Обидва fetch успішні. Checkout не оновлювали через локальні зміни; читання git show/grep forgejo/develop.

| SUT | Checkout / HEAD | Отримано/прочитано forgejo/develop | Local develop only/behind |
|---|---|---|---|
| Backend | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 5822b4c7f6594e23210e2164324aa00fb9118998 | 0 / 491 |
| Frontend | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 41d25c31f4c184c614a2d65963ed42423e9506d6 | 0 / 590 |

Frontend додав can.edit через equipment.service.update на serviceId; AssetActions відкриває EquipmentFormDialog. EquipmentForm містить equipment-form-service-category та submit. Код не є доказом deployed PASS. Продуктові файли не змінені. Runtime endpoint dev перевірений; production ERP не тестували.

## Історія та результати

Новий окремий прогін direct-service-assets-category-20261218-r1: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. Новий метод у вже зареєстрованому EquipmentServiceRequestUiTest (domain/ui/regression); окремий runnable клас не створюється. [TestNG/Allure та cleanup](direct-service-assets-category-20261218-r1-results.md), [XML](direct-service-assets-category-20261218-r1/testng-results.xml), [підсумки](execution-summary.md).

**Призначити категорію безпосередньо через «Майно служби» можна.** Керівник служби пройшов UI відкриття remote → меню картки → «Редагувати» → «Категорія служби» → вибір → «Зберегти». Повторний GET повернув категорію 112, повторне відкриття форми показало її назву. Усі інші поля remote та контрольні other/B/unmarked збережені. Service A=20097, remote=4671, маркер eqqty-31eb81ea; stock A порожній.

Фактичний grant: рівно одна штатна роль «Керівник локації», scopeKind=LOCATION, storageId=20097, permissionKey=null. Effective equipment.read/update на A=true, equipment.update на L1/L2=false. Role/grants та permissions readback містяться в results вище. Отже, це перевірка бізнес-ролі **керівник служби**, без ручного додавання permissions.

Докази:

- [Картка remote та доступне редагування](screenshots/direct-service-assets-category-20261218-r1/17b20fb1-bf13-4ebf-9ffd-654bccb62369-attachment.png).
- [Обрана категорія перед збереженням](screenshots/direct-service-assets-category-20261218-r1/80f1f059-f789-496d-b751-952365d98645-attachment.png).
- [Категорія після повторного відкриття](screenshots/direct-service-assets-category-20261218-r1/5dc7ff8b-5218-4df4-bfc0-edb8226e0fcf-attachment.png).
- [Початкові snapshots, URL та editVisible](direct-assets-category-evidence.md), [повторний GET remote](direct-assets-category-persisted.md). Останній attachment зберігає текстове представлення Java Map; це не окремий JSON API payload.

Cleanup та globalTeardown **PASS**, errors=0: власна категорія 112 видалена з повторним порожнім GET; власні 4 одиниці й receipts прибрані, актор деактивований, моделі та 6 створених локацій/служб архівовані з readback. Retained retired history=[]; сторонні дані не очищалися, sweep=false.

Framework: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, RegressionSuiteCompletenessTest PASS. [Summary](direct-service-assets-category-framework-20261218-r1-summary.md), [XML](direct-service-assets-category-framework-20261218-r1/testng-results.xml), [SHA256 джерел](source-hashes.md). git diff --check PASS.

Статус роботи агента: **виконано погоджену пряму перевірку**. Продукт: прямий маршрут категоризації працює. UI-016 стосується переходу з лічильника; його не перезапускали й не закривали. Його старий FAIL не доводить неможливість категоризації всіма UI-маршрутами. Повне покриття AC-10 цим одним PASS не заявляється.

## TCM та документація

Роль «керівник служби» з її технічним grant і межами історичних scoped actors записана до [REQ](../../../REQ-EQU-SREQ.md) та [IMP](../../../IMP-EQU-SREQ-REMOTE-CATEGORY.md), документації обох TCM та AC-10. Створено окремий runnable TC-EQU-SREQ-UI-017; пошук наявних записів збережений у before snapshots, прямий маршрут не дублює UI-016/count чи SCAT/bulk. [Production definitions](production-definitions-verified.md), [stage definitions](stage-definitions-verified.md).

| Запис | Production | Stage |
|---|---|---|
| Вимога / AC-10 | [REQ 230](http://tcm.local/features/230) | [REQ 160](http://localhost:18100/features/160) |
| UI-017 | [3110](http://tcm.local/test-cases/3110) | [2055](http://localhost:18100/test-cases/2055) |
| Новий прямий UI-прогін | [816](http://tcm.local/test-runs/816) | [488](http://localhost:18100/test-runs/488) |

Синхронізація результату завершена в обох TCM: GET прогону й UI-017 підтвердив **PASS** — [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). UI-016 повторно прочитаний до/після імпорту: об'єкт незмінний, executionStatus=FAIL — [production](production-UI-016-preserved.md), [stage](stage-UI-016-preserved.md). Історичні прогони не переписувались, нове виконання має власний remoteRunId.

Фінальні REQ/IMP із роллю керівника служби та уточненим впливом UI-016 синхронізовані й звірені з локальними Markdown: [production](production-final-docs-verified.md), [stage](stage-final-docs-verified.md). Цей фінальний крок не змінював AC чи результати.

Код: [тест](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java), [синхронізація](../../../../scripts/verify_direct_assets_category.py).

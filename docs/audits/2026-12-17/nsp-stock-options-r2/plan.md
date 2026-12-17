# Уточнення контракту редагування — r2

Погоджено користувачем: показувати всю раніше використану сировину,
незалежно від поточного залишку; для додавання пропонувати тільки
ресурси з поточним додатним залишком поточної локації.
REQ/AC/TC ID зберігаються; AC-04 уточнюється, AC-05 та UI-005/006 додаються.
Історичний r1 і його результати не переписуються.

| AC | TC / метод | До запуску |
|---|---|---|
| 01,02 | API-001 / formSourceKeepsExactLocalQuantitiesAndIsolation | Заплановано: точні локальні кількості й ізоляція |
| 01,02 | UI-001 / listsOnlyNonZeroLocalStockIncludingFractions | Заплановано: регресія створення, повний список і пошук |
| 03 | UI-002 / reopeningReflectsStockTransitions | Заплановано: регресія 0→0.5→0 після повторного відкриття |
| 02 | UI-003 / switchingLocationsDoesNotLeakOptionsIntoEmptyLocation | Заплановано: регресія зміни workspace та порожньої локації |
| 04 | UI-004 / editKeepsPreviouslyConsumedMaterialAtZeroStock | Заплановано: два збережені рядки, один із stock=0, другий 0.125; опис, save і GET |
| 05 | UI-005 / editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage | Заплановано: додатні локальні кандидати; виключення нуля, іншої локації, каталогу; додавання, save, GET і точні stock delta |
| 05 | UI-006 / editHasNoAddOptionsWhenAllLocalStockIsConsumed | Заплановано: за наявності збереженого рецепта й усіх stock=0 список нового рядка порожній |

Повний префікс TC: TC-NSP-STOCK-. API-клас NonSeriesStockOptionsApiTest,
UI-клас NonSeriesStockOptionsUiTest. Підтримуваний suite non-series-stock-options;
обидва класи вже включені в regression і domain suite, UI-клас у ui.
Після змін — framework і RegressionSuiteCompletenessTest.

ERP dev: frontend https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server.
Перед запуском endpoint звіряється з фактичним логом runner. ADMIN;
власні root/main/control/empty локації й 5 ресурсів, усі ID динамічні.
Cleanup у finally та @AfterClass, видалення власних рядків, архівація з GET.

Відбір не змінює запаси чи резерви й не додає конкурентних операцій запису.
Новий save-сценарій перевіряє чинний контракт різниці витрат, який ця вимога
не змінює; окрема race-перевірка поза scope. Незмінні RBAC та повна
ERP-регресія окремо не запускаються. Раніше доведений дефект редагування
не виправляється в SUT; assert очікуваної поведінки зберігається активним.

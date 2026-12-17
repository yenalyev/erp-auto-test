# Несерійне виробництво: уточнений контракт редагування — 17.12.2026

Оновлено вимогу, AC, TCM-кейси та виконувані автотести за явною домовленістю:
**редагування показує всю раніше використану сировину незалежно від залишку;
для додавання доступні лише ресурси з додатним поточним залишком цієї локації.**

Робота агента **завершена з виявленим продуктовим дефектом**. Після вузького
ретесту актуальні статуси покриття: **6 PASS / 1 FAIL / 0 SKIP**.
Це результати семи кейсів із двох окремих виконань, а не один зелений suite:
r2 — 5 PASS / 2 FAIL і 1 configuration failure; r3 — 1 PASS / 0 FAIL,
configuration failures 0. Доведений продуктовий FAIL UI-004 лишається активним.
Остаточний `framework`: **193 PASS / 0 FAIL / 0 SKIP**.

## Що змінено

- [REQ-NSP-STOCK-OPTIONS](../../../../docs/REQ-NSP-STOCK-OPTIONS.md): уточнено
  AC-04 про всі збережені рядки; додано AC-05 про незалежний список нового рядка.
  Раніше використаний ресурс із поточним 0 має лишатися в рецепті, але не
  пропонуватися для додавання. Чинну формулу доступної кількості збережено.
- TC-NSP-STOCK-UI-004 і його Java-метод збережено; сценарій посилено двома
  раніше використаними ресурсами з різними поточними залишками.
- Додано TC-NSP-STOCK-UI-005: точний список і пошук кандидатів, вибір нового
  ресурсу, save, повторний GET усіх трьох рядків і точні зміни запасів.
- Додано TC-NSP-STOCK-UI-006: коли обидва збережені ресурси повністю витрачені,
  список та пошук нового рядка порожні; рецепт і залишки незмінні.
- [UI-тести](../../../../src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java),
  [fixture](../../../../src/main/java/com/erp/fixtures/NonSeriesStockOptionsFixture.java),
  [Page Object](../../../../src/main/java/com/erp/pages/NonSeriesProductionFormPage.java),
  [синхронізація TCM](../../../../scripts/sync_tcm_nsp_stock_options.py).
  Класи вже включені в regression, non-series-production та ui для UI-класу;
  підтримуваний suite non-series-stock-options охоплює всі 7 кейсів.

Початкові ID вимоги, AC-01…04 та п'яти TC збережено й перевірено повторним GET.
Історичні [r1](../nsp-stock-options-r1/report.md), [r2](execution-payload.md)
і [r3](../nsp-stock-options-r3/execution-payload.md) зберігаються окремо.
[План до запуску](plan.md), [поточні хеші перевіреного коду](../nsp-stock-options-r3/tested-source-hashes.md).

## Середовище і прочитані ревізії

Фактичний runner підтвердив frontend `https://dev.cukerochka.sbs`,
backend `https://dev.cukerochka.sbs/server`; тільки ERP dev. ADMIN;
власні root/main/control/empty локації та 5 ресурсів на fixture, динамічні ID.
Фіксовані локації й залишки сторонніх ресурсів не використовувалися.

| SUT / Forgejo URL | Робоча гілка і HEAD | Отриманий develop = прочитаний SHA |
|---|---|---|
| [backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 9340d4c783f4ff825eff8cbeebcd7ac3e07c5d93 |
| [frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | b229a255c44298090114f542ba5382248e091e26 |

Обидва fetch успішні. Дерева dirty (102/78 шляхів), checkout/merge не виконувалися;
читання через git show/grep forgejo/develop. Локальні develop:
backend eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a,
frontend 3d7bbc089eb320b8918e7a43f79492023f13a836; локальних комітів поза
Forgejo develop — 0 в обох. [Повна перевірка та витяги реалізації](source-evidence.md).
Збіг розгорнутого коду з конкретним SHA не заявляється.

Відбір — операція читання без зміни резервів чи балансу. Збереження нового
рядка перевіряє наявний механізм різниці витрат, який ця вимога не змінює;
окремої нової конкурентної операції не додано. Race, повна RBAC-матриця,
окрема роль owner та повна ERP-регресія поза цим scope. Live-refresh вже
відкритого dropdown не є вимогою; повторне відкриття після зміни stock перевірено.

## AC → TC → метод → фактичний результат

Префікс усіх TC нижче: TC-NSP-STOCK-. API-001 належить
NonSeriesStockOptionsApiTest, UI-001…006 — NonSeriesStockOptionsUiTest.
[Докази r2 зі скріншотами](evidence.md), [докази вузького ретесту r3](../nsp-stock-options-r3/evidence.md).

| AC | TC / метод | Результат і доказ |
|---|---|---|
| 01,02 | API-001 / formSourceKeepsExactLocalQuantitiesAndIsolation | r2 PASS: локальні кількості 3/0.25, контроль 7/5, порожня локація, без дублів і змін запасів |
| 01,02 | UI-001 / listsOnlyNonZeroLocalStockIncludingFractions | r2 PASS: створення, нуль/інша локація/лише каталог виключені, дробовий залишок доступний; повний список і пошук |
| 03 | UI-002 / reopeningReflectsStockTransitions | r2 PASS: 0→0.5→0, повторне відкриття, контроль незмінний |
| 02 | UI-003 / switchingLocationsDoesNotLeakOptionsIntoEmptyLocation | r2 PASS: реальна зміна workspace, локальні кандидати й порожній список |
| 04 | UI-004 / editKeepsPreviouslyConsumedMaterialAtZeroStock | r2 FAIL продукту: GET зберігає обидва рядки 3/0.125, але UI ховає ресурс із поточним 0; другий рядок видимий. Опис, save і повторний GET після правки не досягнуті через дефект |
| 05 | UI-005 / editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage | r2 FAIL автотесту (локатор); r3 PASS після виправлення: тільки додатні локальні кандидати 0.125/0.5, нульовий/інша локація/каталог відсутні у списку й пошуку. Save зберіг 3/0.125/0.25, запаси 0/0.125/0.25; інші залишки й контроль незмінні |
| 05 | UI-006 / editHasNoAddOptionsWhenAllLocalStockIsConsumed | r2 PASS: обидва збережені ресурси мають stock=0, новий список та пошук порожні; повторний GET рецепта і запасів незмінний |

AC-01…03 та AC-05 підтверджено в зазначеному scope; AC-04 FAIL.
Наявність усіх тестів і успішний save UI-005 не оголошуються повним PASS AC-04.

## Дефект і технічні результати

Продуктовий дефект відтворено повторно: створити виріб із витратами 3 та
0.125 двох ресурсів при початкових 3/0.25; відкрити редагування. Expected:
обидва ресурси й витрати видимі, доступно 3 та 0.25. Actual: перший combobox
порожній, хоча поряд лишилася витрата 3; другий ресурс показаний правильно.
[Скріншот](allure/9549b324-5ed8-4bc9-bffd-956a43a946d8-attachment.png).
Це спотворює відображення рецепта. Втрату збережених даних не заявляємо:
UI-005 після виправлення локатора підтвердив збереження попередніх рядків через GET.
Активний failing assert не послаблено; продуктовий код не змінювався.

У r2 новий локатор вибору ресурсу використовував Java-цитування в regex,
яке не знаходило наявний пункт combobox. Виправлено дію вибору на текстовий
локатор унікальної назви; перевірки списку, ізоляції й залишків збережено.
Для r3 виконано тільки зачеплений метод через підтримуваний -Dtest=Class#method,
без одноразового suite та без повторення незмінного продуктового FAIL.

У r2 також globalTeardown впав із NoClassDefFoundError TestArtifactCleanup:
наступну перекомпіляцію було запущено до завершення попереднього процесу,
який ще використовував target/classes. Подальші Maven-запуски виконано
послідовно. [TestNG r2](surefire/testng-results.xml): 5/2/0 і окремий config FAIL.
[TestNG r3](../nsp-stock-options-r3/surefire/testng-results.xml): 1/0/0,
усі конфігурації PASS. Остаточний [framework](../nsp-stock-options-r3/framework/testng-results.xml):
193/0/0, RegressionSuiteCompletenessTest PASS. Компіляція та git diff --check успішні.

## Cleanup

Cleanup даних обох fixture r2 PASS до технічного збою globalTeardown:
власні виробництва видалено у finally, stock-рядки обнулено й прибрано,
8 локацій і 10 ресурсів архівовано з повторним GET active=false.
У r3 fixture cleanup та globalTeardown PASS, додаткові 4 локації й 5 ресурсів
так само прибрано й перевірено. Масовий sweep вимкнено; сторонні ID не чіпалися.
[ID та конфігурації r2](cleanup.md), [ID та конфігурації r3](../nsp-stock-options-r3/cleanup.md).

## TCM

Використано AI API явних endpoint-ів http://tcm.local та http://localhost:18100,
project 1. Конектори лишаються налаштованими на застарілі адреси, тому не використовувалися.
Збережено REQ ID 233/163, AC-04 ID 1282/817 і TC-UI-004 ID 2954/1888;
додано AC-05 ID 1283/818 та TC-UI-005/006 ID 2955/2956 і 1889/1890.
Усі 7 кейсів ACTIVE, automation=true, мають відповідні Java-методи та AC-зв'язки.

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| Вимога / 5 AC / 7 кейсів | [233](http://tcm.local/features/233) | [163](http://localhost:18100/features/163) |
| r2: 5 PASS / 2 FAIL, окремий config FAIL | [700](http://tcm.local/test-runs/700) | [372](http://localhost:18100/test-runs/372) |
| r3: вузький ретест UI-005, 1 PASS | [701](http://tcm.local/test-runs/701) | [373](http://localhost:18100/test-runs/373) |
| REQ/AC/TC readback | [production](tcm-production-readback.md) | [stage](tcm-stage-readback.md) |
| Прогони й статуси | [r2](tcm-production-run.md), [r3](../nsp-stock-options-r3/tcm-production-run.md) | [r2](tcm-stage-run.md), [r3](../nsp-stock-options-r3/tcm-stage-run.md) |
| Актуальні 6 PASS / 1 FAIL | [production](tcm-production-final-status.md) | [stage](tcm-stage-final-status.md) |

Для кожного фактичного виконання використано окремий стабільний remoteRunId;
історичні r1/r2 не переписано й не видалено. Вимоги не підганялися під дефект.

| Кейс | Production TCM | Stage TCM |
|---|---|---|
| TC-NSP-STOCK-UI-004 | [Уся збережена сировина](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-004) | [Уся збережена сировина](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-004) |
| TC-NSP-STOCK-UI-005 | [Додатні локальні кандидати, save](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-005) | [Додатні локальні кандидати, save](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-005) |
| TC-NSP-STOCK-UI-006 | [Порожній список додавання](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-006) | [Порожній список додавання](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-006) |

# Несерійне виробництво: редагування витраченої сировини — новий прогін r4

ERP: dev, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Контракт: явний опис користувача; чинна REQ-NSP-STOCK-OPTIONS без зміни очікувань.
Раніші прогони r1–r3 збережені; цей звіт стосується нового виконання.

## Заплановане покриття

| AC | TC / метод NonSeriesStockOptions*Test | До виконання |
|---|---|---|
| AC-01,02 | API-001 / formSourceKeepsExactLocalQuantitiesAndIsolation | Заплановано: джерело залишків та ізоляція |
| AC-01,02 | UI-001 / listsOnlyNonZeroLocalStockIncludingFractions | Заплановано: створення, список/пошук, дробові залишки |
| AC-03 | UI-002 / reopeningReflectsStockTransitions | Заплановано: повторне відкриття після 0→0.5→0 |
| AC-02 | UI-003 / switchingLocationsDoesNotLeakOptionsIntoEmptyLocation | Заплановано: workspace, контрольна/порожня локації |
| AC-04 | UI-004 / editKeepsPreviouslyConsumedMaterialAtZeroStock | Заплановано: усі збережені рядки, доступно 3/0.25, правка опису та повторний GET |
| AC-05 | UI-005 / editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage | Заплановано: додавання лише додатних локальних, save/GET, точні залишки |
| AC-05 | UI-006 / editHasNoAddOptionsWhenAllLocalStockIsConsumed | Заплановано: порожні кандидати при всіх залишках 0 |
| AC-04 | UI-007 / editValidatesCurrentStockPlusPreviouslyConsumedQuantity | Заплановано: межі 3/3.001 та 0.25/0.251, незмінність persisted state |

Власні root/main/control/empty локації й ресурси; ADMIN. Повна RBAC-матриця
не змінюється цією фічею; доступ до іншої локації перевіряється як ізоляція
даних. Новий UI-007 змінює лише незбережені поля: одночасні дії не можуть
порушити його інваріант. Фіча про відображення/кандидатів/клієнтську межу,
конкурентне списання й server-side overdraw не оголошуються перевіреними.

Підтримуваний suite: non-series-stock-options, обидва класи вже у regression,
non-series-production та UI-клас у ui. Одноразових suite XML немає.
Cleanup: видалення лише власних виробів; очищення власних складських рядків;
архівація власних ресурсів і локацій з повторним GET active=false.

## Актуальність SUT

| SUT | Forgejo URL | Checkout гілка / HEAD | Отриманий і прочитаний develop |
|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | fc67d508ea77516d0b929a8d172b644a3277e284 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 377b5de6c53cd286004d940646c7ffa0e1579fc0 |

Fetch обох Forgejo remote успішний. Робочі дерева брудні, тому checkout/merge
не виконувалися. Локальні develop не мають власних комітів поза Forgejo,
відстають відповідно на 477 та 580. Контракт реалізації прочитано через
git show/git grep forgejo/develop. Продуктові файли не змінювались.

Backend InventoryController#getStorageItems: nonZeroStock=false повертає
всі рядки, інакше amount>0. Frontend getStorageItems(storageId,!isEdit):
редагування завантажує всі рядки; resourceOptions формується з цього ж масиву,
а value Combobox шукається серед resourceOptions. Це потенційно відновлює
назву нульового ресурсу, але може пропонувати його в новому рядку.
Локальний код не є доказом розгортання; висновок лише за новим UI-прогоном.

## Результати

Framework: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite
PASS. [TestNG](framework/testng-results.xml).

Запуски виконуються послідовно, зі спільним target/classes без паралельної
перекомпіляції. Команда framework:

```powershell
mvn test -Denv=dev -Dsuite=framework -Dsurefire.reportsDirectory=docs/audits/2026-12-17/nsp-consumed-edit-r4/framework -Dallure.results.directory=docs/audits/2026-12-17/nsp-consumed-edit-r4/framework-allure
```

Команда фічі (TCM listener зберігає outbox; синхронізація обох TCM окремо):

```powershell
mvn test -Denv=dev -Dsuite=non-series-stock-options -Dsuite.artifact.sweep=false -Dtcm.outbox.only=true -Dtcm.remote.run.id=nsp-consumed-edit-dev-20261217-r4 -Dtcm.results.file=docs/audits/2026-12-17/nsp-consumed-edit-r4/tcm-results.jsonl -Dsurefire.reportsDirectory=docs/audits/2026-12-17/nsp-consumed-edit-r4/surefire -Dallure.results.directory=docs/audits/2026-12-17/nsp-consumed-edit-r4/allure
```

ERP-прогін ще виконується. Початковий дефект UI-004 уже має PASS; окремий
UI-007 також PASS. Обидва негативні сценарії кандидатів UI-005/006 мають FAIL
за очікуваними assert. Остаточні підсумки й cleanup будуть додані після suite.

## Виявлений дефект: нульові залишки доступні для додавання при редагуванні

Середовище: dev. Скріншот [UI-006](allure/7485a1ce-b68d-4a6d-b268-760558d3ecf8-attachment.png).

1. На власній локації підготувати A=3, B=0.25, C=0; C не використовується у виробі.
2. Створити виріб, повністю використавши A=3 та B=0.25. Поточні запаси A/B/C=0.
3. Відкрити редагування → «Додати» у секції сировини.

Expected: A і B відображаються в збережених рядках із витратами 3 та 0.25;
для нового рядка список порожній, бо немає додатних поточних залишків.

Actual: збережені рядки відображаються, але новий список пропонує **3 ресурси**:
A «доступно: 3», B «доступно: 0.25» та невикористаний C «доступно: 0».
Це суперечить AC-05. UI-005 також отримав 3 кандидати замість 2; пошук
повністю витраченого A повернув 1 замість 0. Власне збереження дозволеного
нового ресурсу та повторний GET у UI-005 виконалися до фінального soft assert.

Вплив: список нового рядка пропонує сировину без поточного локального запасу
і показує раніше витрачену кількість як доступну для кандидата. Обхід
валідації або подвійне списання цим прогоном не доведено: UI-007 перевіряє
межу витрати і проходить. Продуктовий код не виправлявся.

Технічна причина в прочитаній frontend-ревізії: один resourceOptions на основі
всіх availableResources використовується і для value збережених Combobox,
і для кандидатів кожного нового рядка; фільтра amount>0 для кандидатів немає.
Шляхи: src/pages/non-series-production/NonSeriesProductionFormPage.tsx
(resourceOptions та Combobox items), src/api/nonSeriesProduction.ts
(nonZeroStock=false при редагуванні). Backend явно підтримує всі рядки
при nonZeroStock=false. Повернення назви збереженого ресурсу саме по собі
не підтверджує правильність кандидатів нового рядка.

## Синхронізація TCM

TCM MCP адреси відрізняються від погоджених:
tcm-ai=http://localhost:8100, tcm-ai-prod=http://tcm.lab. Тому використовується
наявний AI API клієнт з явними http://tcm.local та http://localhost:18100,
project 1. Початкова sandbox-спроба мала мережеву помилку; перевірка
поза sandbox успішна. Stage TCM: REQ ID 163, усі 5 AC та 8 кейсів
оновлені й перевірені GET; [readback](tcm-stage-readback.md).
Production TCM: REQ ID 233, усі 5 AC та 8 кейсів також оновлені й перевірені
GET; [readback](tcm-production-readback.md). Секрети не виводяться.

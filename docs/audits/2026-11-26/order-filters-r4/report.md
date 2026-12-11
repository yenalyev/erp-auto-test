# Замовлення — фільтри: фінальний звіт dev

**Робота агента завершена; у продукті виявлено дефект назви фільтра.**

ERP dev: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Фінальний прогін `order-filters-dev-20261126-r4`: **6 PASS / 1 FAIL / 0 SKIP**, configuration failures 0. Два API й чотири UI-сценарії PASS; окремий UI-сценарій назви «Замовник» FAIL. TestNG і Allure звірено: [TestNG XML](surefire-reports/testng-results.xml), [Allure-підсумок зі скріншотами](allure-summary.md), [журнал](execution-log.md).

## Вимоги й реалізація тестів

Джерело очікувань — запит користувача; [REQ-ORD-FILTERS](../../../REQ-ORD-FILTERS.md). Додано ізольовані `OrderFiltersFixture`, `OrderFiltersPage`, `OrderFiltersTest`, підтримуваний suite `order-filters.xml` та runner `run_order_filters_dev.ps1`. Клас зареєстровано також у `orders.xml`, `ui.xml`, `regression.xml`.

Наявні TC-ORD-UI-002 і TC-ORD-032 збережено та посилено: замість перевірки факту завантаження чи непорожнього списку тепер перевіряються точні включення, виключення, контрольні записи й no-match. Старі методи з цими ID прибрано, дублювання ID немає. Продуктовий код не змінювався.

## AC → кейс → метод → результат

- **AC-01 — PASS:** TC-ORD-FLT-UI-001 → `OrderFiltersTest#idColumnMatchesPersistedOrders`: точні API ID у рядках до та після фільтрації. [До фільтра](idColumnMatchesPersistedOrders-0.png), [після](idColumnMatchesPersistedOrders-1.png).
- **AC-02 — PASS:** TC-ORD-UI-002 → `#resourceTextSearchAndReset`: реальне окреме текстове поле, частина назви, інший регістр, контрольний ресурс, no-match, очищення і reset. [Пошук](resourceTextSearchAndReset-0.png), [reset](resourceTextSearchAndReset-1.png). TC-ORD-032 → `#apiResourceSearchReturnsExactOrders`: точні результати API, порожній рядок і відсутній збіг.
- **AC-03 — функціональна частина PASS, назва FAIL:** TC-ORD-FLT-UI-002 → `#battalionAutomaticallyIncludesDescendants`: один UI-вибір батальйону передає його ID, ID двох дочірніх локацій і онука; усі їхні замовлення видно, інший батальйон виключений. [Доказ](battalionAutomaticallyIncludesDescendants-0.png). TC-ORD-FLT-UI-003 → `#customerAndResourceFiltersIntersect`: перетин тексту й замовника та збереження замовника після no-match PASS. [Доказ](customerAndResourceFiltersIntersect-0.png). TC-ORD-FLT-UI-004 → `#customerFilterHasRequestedName`: немає назви «Замовник», FAIL. [Доказ](customerFilterHasRequestedName-0.png).
- **AC-04 — PASS:** TC-ORD-FLT-API-001 → `#apiFiltersCannotExposeForeignBattalion`: новий керівник бачить власний наданий батальйон; додавання чужого ID не розкриває його замовлення; ADMIN підтверджує наявність контрольного чужого замовлення.

Перевірено ризикову суміжну регресію: reset, перетин фільтрів, порожній результат, незмінні ID після фільтрації та межі доступу. Повну ERP-регресію, сортування, пагінацію й усі комбінації інших ролей не запускали: вони не входили до погодженого scope. Довідник замовників перевірено на двох ізольованих батальйонах, а не шляхом аудиту всіх стендових локацій. Фільтри виконують читання, тому сценарій перегонів для залишків/номерів не потрібен.

## Дефект: контрол замовника не має назви «Замовник»

1. Увійти на ERP dev користувачем із доступом до замовлень.
2. Відкрити `/orders` у режимі «Всі локації».
3. Переглянути контрол дерева локацій ліворуч від текстового пошуку ресурсу.

**Expected:** фільтр позначено назвою «Замовник» відповідно до запиту.

**Actual:** видно лише іконку складу та placeholder «Виберіть...», без текстової чи доступної назви «Замовник». Вибір батальйону й включення дочірніх локацій працюють.

**Вплив:** користувачу складно визначити призначення контролу й відрізнити його від workspace/локації збору. Severity MINOR. Відтворено в окремому assert і на скріншоті; тест залишається увімкненим і падає на очікуваній поведінці. Зовнішній issue не створювався.

## Framework

Після останніх змін повторно виконано `framework`: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [XML](framework-testng-results.xml).

## Cleanup

`cleanupFilters` — PASS, із повторними GET і SoftAssertions для кожного створеного об’єкта:

- власні замовлення **464–469** — CANCELLED;
- власний scoped-користувач вимкнений, grant відкликаний;
- ресурси **12298, 12299** — inactive;
- локації **10415–10420**, включно з parent, двома батальйонами, siblings та grandchild — inactive;
- binding динамічного користувача скинуто; сторонні сутності не очищались.

Історичні скасовані замовлення збережені штатно. Попередні dev-r2/dev-r3 також завершили tracked cleanup з PASS; історію не перезаписано.

## TCM

Production і stage TCM project 1 синхронізовано через фактичні AI API `http://tcm.local` та `http://localhost:18100`. MCP-конектори в конфігурації мали застарілі адреси; їх не використовували. Сім кейсів мають `automation=true`, правильні REQ/AC і методи автотестів. Вимоги, кейси та фактичні статуси прогону повторно прочитано; unmatched/out-of-scope немає. Середовище результатів в обох TCM — **ERP dev**.

- Production: [вимога й AC](http://tcm.local/features/205), [кейси](http://tcm.local/test-cases/by-test-id/TC-ORD-FLT-UI-002), [прогін 389](http://tcm.local/test-runs/389), [перевірка результатів](prod-order-filters-dev-20261126-r4.md).
- Stage: [вимога й AC](http://localhost:18100/features/202), [кейси](http://localhost:18100/test-cases/by-test-id/TC-ORD-FLT-UI-002), [прогін 482](http://localhost:18100/test-runs/482), [перевірка результатів](stage-order-filters-dev-20261126-r4.md).
- Повний readback вимог/семи кейсів: [production](prod-contract-readback.md), [stage](stage-contract-readback.md).

Попередні прогони з помилками тестів збережено як історію, а не продуктові дефекти: dev-r2 1 PASS / 6 FAIL — production 387 / stage 480; dev-r3 2 PASS / 5 FAIL — production 388 / stage 481. Після виправлень виконано весь набір; фінальний стан визначає dev-r4.

## Актуальність SUT і межі висновку

Перед читанням коду успішно отримано Forgejo develop для обох SUT. Backend прочитано з `0763440acbf03bcb6bc988c830c1de65ef1b353d`, frontend — з `f62c5a47124061d4020d7351e0084acbdb4a1afb`. Checkout обох залишився на `codex/planerka` через сторонні локальні зміни. URL, локальні HEAD/develop, отримані SHA, порівняння комітів та процедура читання зафіксовані в [історії підготовки](../../2026-11-25/order-filters-r1/report.md#актуальність-коду-продукту). Свіжий код Forgejo сам по собі не використовувався як доказ deployment: підсумок продукту спирається на фактичний API/UI-прогін dev.

Невиконаних дій погодженого scope або інфраструктурних блокувань немає. Статус агента — **завершено з виявленим дефектом**; стан продукту — **AC-03 виконано частково через відсутню назву фільтра**, тому фіча не оголошується повністю прийнятою.

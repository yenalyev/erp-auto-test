# Сторінка замовлень — фільтри: dev, 25.11.2026

Статус на підготовці: перевірки заплановано; PASS продукту ще не підтверджено.

## Контракт і середовище

Джерело — запит користувача: колонка ID, текстове поле назви ресурсу, фільтр «Замовник» зі списком батальйонів та автоматичним включенням їхніх дочірніх локацій. Вимоги: [REQ-ORD-FILTERS](../../../REQ-ORD-FILTERS.md).

ERP frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Production ERP не тестується. Тестові suite вимикають JDBC/SSH, глобальний orphan sweep, автоматичні TCM/Google Sheets listeners; результати до двох TCM публікуються окремо за фактичним TestNG XML.

## Актуальність коду продукту

- Backend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, fetch успішний. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево містить сторонні зміни. Локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`; порівняння develop...forgejo/develop: 0 локальних / 239 віддалених комітів. Отримано і фактично прочитано `0763440acbf03bcb6bc988c830c1de65ef1b353d` через `git show/git grep forgejo/develop`.
- Frontend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, fetch успішний. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево містить сторонні зміни. Локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`; порівняння: 0 локальних / 333 віддалених комітів. Отримано і прочитано `f62c5a47124061d4020d7351e0084acbdb4a1afb`.
- Checkout обох SUT не оновлено через нечисті дерева; локальні зміни не скидались, stash і перемикання гілок не виконувались. GitLab origin не використовувався як джерело актуального контракту.
- Прочитано frontend `OrderListPage.tsx`, `orders.ts`, `storage-tree-multi-select.tsx`, `receiverTree.ts`; backend `OrderController.java`, `OrderSpecifications.java`, `OrderService.java`. Реалізація використовує `resourceSearch`, `storageIds` з явним переліком нащадків, debounce 400 ms. У коді є ID; назва контролу замовника наразі placeholder «Виберіть...». Це докази коду, а не підтвердження deployment.

## Покриття до запуску

- AC-01 → TC-ORD-FLT-UI-001 → `OrderFiltersTest#idColumnMatchesPersistedOrders` → заплановано; ID до/після фільтра.
- AC-02 → TC-ORD-UI-002 → `#resourceTextSearchAndReset` → заплановано; реальне текстове поле, частина назви/регістр, no-match, очищення, reset.
- AC-02 → TC-ORD-032 → `#apiResourceSearchReturnsExactOrders` → заплановано; точні ID, контрольний ресурс, no-match/порожній рядок.
- AC-03 → TC-ORD-FLT-UI-002 → `#battalionAutomaticallyIncludesDescendants` → заплановано; два siblings і grandchild, фактичний request, інший батальйон виключено.
- AC-03 → TC-ORD-FLT-UI-003 → `#customerAndResourceFiltersIntersect` → заплановано; перетин та збереження замовника після no-match.
- AC-03 → TC-ORD-FLT-UI-004 → `#customerFilterHasRequestedName` → заплановано; назва «Замовник».
- AC-04 → TC-ORD-FLT-API-001 → `#apiFiltersCannotExposeForeignBattalion` → заплановано; динамічний scoped керівник і чужі storageIds.

Пов’язана регресія входить до набору: reset, перетин фільтрів, порожня вибірка, ID після фільтрації та API-ізоляція. Наявні TC-ORD-UI-002 / TC-ORD-032 перенесено до посиленого класу без дублювання ID; решту наявних тестів не видалено. Клас включено до `order-filters.xml`, `orders.xml`, `ui.xml`, `regression.xml`.

Конкурентність: фільтри виконують читання і не змінюють спільні залишки, номери чи резерви. Конкурентний тест не потрібен. Сценарії використовують лише власні динамічні локації й ресурси; фіксовані owner/location ID не використовуються.

## Прогони та перевірка фреймворку

Фактичні результати будуть додані після завершення процесів. Початкова діагностична компіляція перетнулася з правками fixture й завершилась через застарілий class-файл; ERP-тести тоді не виконувались. Початковий Windows PowerShell wrapper трактував Java startup stderr як terminating error; runner виправлено, Maven пише власний log-file. Ці події не є дефектами ERP і не публікуються як продуктова перевірка.

## Cleanup та TCM

Cleanup має перевіряти CANCELLED власних замовлень, disabled власного користувача, inactive власних ресурсів і всіх локацій через повторні GET. Історичні скасовані замовлення зберігаються штатно.

Конектори налаштовано на застарілі адреси: prod `http://tcm.lab`, stage `http://localhost:8100`. Використано AI API правильних адрес: production `http://tcm.local`, stage `http://localhost:18100`, project 1; токени не виводились.

- Production requirement: [REQ-ORD-FILTERS](http://tcm.local/features/205).
- Stage requirement: [REQ-ORD-FILTERS](http://localhost:18100/features/202).
- Readback вимог, AC й кейсів: [prod](prod-contract-readback.md), [stage](stage-contract-readback.md).

Публікація фактичного прогону та остаточний readback очікують виконання ERP-тестів.

## Історія dev-r2

TestNG: 1 PASS / 6 FAIL / 0 SKIP; configuration failures 0, `cleanupFilters` PASS. [XML](dev-r2-testng-results.xml). Прогін збережено окремо: [production 387](http://tcm.local/test-runs/387), [stage 480](http://localhost:18100/test-runs/480).

Це діагностичний прогін: п’ять FAIL спричинено помилками тестів — неоднозначний локатор захоплював також workspace; для ID невдалий ARIA-локатор попри візуально наявну колонку; позитивний RBAC-запит містив дочірні ID, на які актор не мав окремих grants. Локатори виправлено, позитивна частина RBAC звертається саме до наданого батальйону. Ці результати не класифікуються як продуктові дефекти. API resourceSearch PASS.

Окремий FAIL `TC-ORD-FLT-UI-004` відтворив відсутність назви «Замовник»: видно лише іконку складу та placeholder «Виберіть...». [Скріншот](customer-filter-without-name-r2.png). Очікування не змінюється.

## Подальші прогони

Dev-r3: 2 PASS / 5 FAIL / 0 SKIP, configuration failures 0, cleanup PASS. Два API-сценарії PASS; чотири UI-сценарії зупинив локатор popup/семантичної таблиці, що не відповідав фактичному deployment; відсутня назва «Замовник» залишилася окремим продуктовим FAIL. [XML](dev-r3/surefire-reports/testng-results.xml), [production 388](http://tcm.local/test-runs/388), [stage 481](http://localhost:18100/test-runs/481).

Остаточні результати 26.11.2026: [фінальний звіт](../../2026-11-26/order-filters-r4/report.md). Цей файл зберігає історію підготовки й діагностики та не замінює фінального висновку.

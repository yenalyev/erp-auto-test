# Запити на ресурси — весь рядок відкриває перегляд

Джерело: запит користувача від 25.11.2026. Середовище: ERP dev.
Розділ `/resource-requests`, не замовлення `/orders` і не внутрішні запити переміщень.
Батьківська вимога: REQ-ENTITY-CHANGE; додатковий AC-11.

## Контракт

Весь рядок списку клікабельний і відкриває перегляд саме вибраного запиту.
Це стосується вмісту кожної комірки й вільного місця навколо нього.
Чинне посилання назви ресурсу зберігає свою дію. Перегляд не змінює дані.
Тестуємо CREATE/UPDATE у відкритих, CANCELLED/REJECTED/APPLIED у закритих.

## Покриття

- AC-11 → TC-ECR-RES-UI-002 → `ResourceRequestRowUiTest#resourceOpenRequestWholeRowOpensDetails`: CREATE/UPDATE, усі 7 комірок, padding першої, ресурсу та останньої комірок; повернення до списку, GET snapshots та контрольний ресурс. **2 PASS** на dev, 25.11.2026.
- AC-11 → TC-ECR-RES-UI-003 → `ResourceRequestRowUiTest#resourceClosedRequestWholeRowOpensDetails`: три фінальні статуси, усі 8 комірок і padding; snapshots незмінні. **3 PASS**.
- AC-11 → TC-ECR-RES-UI-004 → `ResourceRequestRowUiTest#resourceRowSelectsCorrectRequestAndLinkStillWorks`: два сусідні ID, переходи між ними та посилання назви; незмінність обох. **1 PASS**.
- Суміжна регресія: TC-ECR-RES-UI-001 — чинні порівняння та UI-відмова з повторним читанням. **1 PASS**.

[Звіт і докази](audits/2026-11-25/resource-request-row-r1/report.md). Початковий план збережений у попередніх TCM readbacks та описі сценаріїв; результати відповідають фактичному прогону `resource-request-row-dev-20261125-r2`.

Усі локації, включно з батьківською, створює `EntityChangeRequestFixture` під ADMIN; cleanup з GET readback у alwaysRun.
Навігація не мутує спільний стан, тому конкурентний сценарій для цієї правки не потрібний.
Зміни RBAC не заявлені: новий тест працює під ADMIN; повна матриця ролей/маршрутів погодження поза scope цієї правки.
Mobile, keyboard navigation та перевірка всіх дозволів не заявлені й не входять у цей прогін.

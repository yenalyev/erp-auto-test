# Повний supplier-invoices на dev

2026-12-16, Europe/Kyiv. Запит користувача: виконати повний підтримуваний suite supplier-invoices і синхронізувати фактичні результати в production та stage TCM.

ERP UI: `https://dev.cukerochka.sbs`, backend: `https://dev.cukerochka.sbs/server`. Усі 29 API та 18 UI методів у SupplierInvoiceFlowApiTest / SupplierInvoiceFlowUiTest, без groups/method/TCM scope фільтрів. Окремий чистий build `target/supplier-invoices-full-build-20261216-r1`, TestNG і Allure шляхи `target/supplier-invoices-full-20261216-r1-*`; remoteRunId `supplier-invoices-full-dev-20261216-r1`. Історію попередніх прогонів не змінюємо.

Scope: накладна разом із надходженням, документ/товар перший, оригінальна назва та ідентифікація, зіставлення й зняття, комплекти, незалежне закриття та перевідкриття, додавання/видалення позицій, реєстр і картка, документарні поля, ручна сума, створення моделі. Включено чинні негативні, рольові, ізоляційні та конкурентні сценарії. Вимоги не змінюються: цей запит — повний прогін чинного suite.

Підготовка ADMIN, власні динамічні локації/ресурси/моделі та унікальні маркери. Tracked cleanup із повторним GET; глобальний orphan sweep вимкнено. Автоматичний TCM listener вимкнено для керованого явного імпорту того самого виконання в обидва TCM без дубля.

Перед публікацією перевіряються 47 очікуваних TC, TestNG/Allure PASS/FAIL/SKIP та configuration failures, cleanup й причини збоїв. Будуть збережені фактичні результати, зокрема FAIL/SKIP. TCM endpoints: production `http://tcm.local`, stage `http://localhost:18100`, project 1, ERP environment=dev. Об’єкти читаються до й після імпорту; бізнес-вимоги залишаються незмінними.

Продуктовий код не змінюється. Контракт і Forgejo provenance вже перевірені в [попередньому ретесті](../supplier-invoice-edit-model-20261216-r1/source-provenance.md). Нового тестового коду немає, додатковий framework прогін не потрібний: свіжий framework попереднього ретесту має 193 PASS.

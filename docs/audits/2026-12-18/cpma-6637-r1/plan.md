# CPMA-6637: план нового повного прогону

Дата: 18.12.2026, Europe/Kyiv. ERP dev: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Очікування — повторно наданий опис користувача та попередні явні уточнення у REQ-EQU-SCAT. Додатковий Claude artifact недоступний через web tool, його вміст не використовувався.

Обидва Forgejo fetch успішні після дозволеної sandbox escalation. Checkout dirty, без перемикання гілок чи зміни продуктових файлів. Прочитано тільки наведені remote refs.

| SUT / Forgejo URL | Гілка / HEAD робочого дерева | Отриманий і прочитаний develop SHA | Порівняння local develop |
|---|---|---|---|
| backend `https://forgejo.faita.army/CandyShop/candyshop-backend.git` | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `1fa6154832c65495bfa6e598225488bc08f5fbcc` | 0 локальних / 485 віддалених комітів |
| frontend `https://forgejo.faita.army/CandyShop/candyshop-frontend.git` | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `4b2dbcc4712361db80da59e513691b5a934f024f` | 0 локальних / 587 віддалених комітів |

Прочитані ServiceCategoryController/Validator/Service, ServiceCategoriesPanel, ServiceCategoryField і ServiceAssetsPage. Код не доводить стан dev deployment.

## Запланований зв’язок AC → TC

Префікс кейсів `TC-EQU-SCAT-`; методи у ServiceCategoryApiTest та ServiceCategoryUiTest. До виконання всі результати — заплановані.

| AC | TC | Перевірки |
|---|---|---|
| AC-01 | API-007, UI-001 | CRUD керівника служби; UI create/search, count=0; інші співробітники виключені з scope за явним уточненням користувача «розглядаємо тільки Керівник локації» |
| AC-02 | API-001/008, UI-002 | порожня/дубльована назва, rename/cancel, конкурентна унікальність і сумісні створення |
| AC-03 | API-001 | однакова назва у різних службах |
| AC-04 | API-002, UI-003 | rename persist і бейдж вітрини |
| AC-05 | API-002, UI-004 | populated delete, кількість/попередження, cancel, позначка та бізнес-поля збережені |
| AC-06 | UI-005 | empty delete без діалогу, сусідня категорія незмінна |
| AC-07 | API-003/010, UI-006 | 2/3, warning, пропуск чужої/непозначеної одиниці, фізична локація окремо |
| AC-08 | UI-007 | default keep, реальна зміна іншого поля |
| AC-09 | API-003, UI-007 | clear, сусідні бізнес-поля незмінні |
| AC-10 | UI-008/013 | inline create, auto-select, save; required/duplicate/cancel |
| AC-11 | UI-009/010/015 | колонка/бейдж, фільтр категорії/без категорії + пошук, count drilldown, remote майно |
| AC-12 | API-004/009 | unmark/remark та конкурентний unmark/assign |
| AC-13 | API-005/006, UI-012/014 | штатна роль на сторонній локації/B; після явного уточнення користувача 18.12.2026 читання 200 дозволене, чужі мутації заборонені, UI ізоляція збережена; попередні FAIL з очікуванням 403/404 залишаються історією старого контракту |
| AC-14 | UI-015 | окремий актуальний ADMIN сценарій |
| AC-15 | UI-011 | реальне завантаження Excel та POI content перевірка |

Race risk: одночасна унікальність назв та unmark/assign можуть порушити інваріант. Чинні тести використовують barrier, прогріту авторизацію, часові інтервали HTTP та повторні GET контролю. Перекриття клієнтських інтервалів не доводить перекриття DB transactions.

Суміжна регресія: TC-EQU-SREQ-API-010/011/012 (право списання, власник позначки, службові лічильники). Після зміни Java — framework suite з RegressionSuiteCompletenessTest. Повна ERP-регресія не потрібна для локального розширення тестів категорій.

Runner вимикає suite-wide sweep, DB, зовнішню публікацію listener; залишає tracked cleanup власних динамічних даних і Allure. Production ERP не використовується. TCM синхронізується явним AI API: production `http://tcm.local`, stage `http://localhost:18100`; MCP має застарілі endpoints `tcm.lab`/8100, тому не використовується. Токени не виводяться. Історичні прогони не змінюються.

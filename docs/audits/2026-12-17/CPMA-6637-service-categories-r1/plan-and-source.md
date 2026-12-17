# CPMA-6637: Категорії служби для позначеного майна

Дата: 17.12.2026, Europe/Kyiv. Scope: повний test-feature за наданим описом. ERP: `dev`, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Preflight поза sandbox: `/api/v1/users/me` без сесії → 401, очікувано. Production ERP не використовується.

## Джерела й актуальність реалізації

Надані користувачем вимоги — джерело очікувань. Додатковий [Claude artifact](https://claude.ai/artifact/JJF9rqTb4kru6vxnccVpuy#page-dcb81aee8d83) недоступний через web tool; його вміст не використовувався й не вигадувався.

| Репозиторій / Forgejo | Робоча гілка / HEAD | Fetch develop / фактично прочитаний SHA | Оновлення checkout |
|---|---|---|---|
| backend `https://forgejo.faita.army/CandyShop/candyshop-backend.git` | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `ae9bc8b64777034f00d7ad109fc2f76c044bb487` | Fetch успішний після sandbox escalation; дерево dirty, checkout не змінювався. Локальна develop: 0 локальних / 482 віддалених комітів. Читання через git show/grep forgejo/develop. |
| frontend `https://forgejo.faita.army/CandyShop/candyshop-frontend.git` | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `16ab0c0f4f1a638f2df694fc5745e5461a208c22` | Fetch успішний після sandbox escalation; дерево dirty, checkout не змінювався. Локальна develop: 0 локальних / 585 віддалених комітів. Читання через git show/grep forgejo/develop. |

Прочитані ServiceCategoryController/Validator/Facade/Service, ServiceCategoriesPanel, ServiceCategoryField, BulkEditDialog та ServiceAssetsPage. Локальний код не доводить стан розгортання.

## Покриття до запуску

Усі нижченаведені результати спочатку **заплановані**, не PASS. API-клас `ServiceCategoryApiTest`; UI-клас `ServiceCategoryUiTest`. Повний метод і статус буде у `*-actual-results.md`.

| AC | TC (префікс TC-EQU-SCAT-) | Заплановані докази |
|---|---|---|
| AC-01 | API-001, API-007, UI-001 | create/readback, звичайний співробітник, UI список/0/пошук |
| AC-02 | API-001, API-008, UI-002 | порожня/дубльована назва, помилки create/rename, cancel, конкурентна унікальність |
| AC-03 | API-001 | дві служби з однаковими назвами, ізоляція |
| AC-04 | API-002, UI-003 | rename через UI/API, GET category/equipment, бейдж у вітрині |
| AC-05 | API-002, UI-004 | populated DELETE, confirm/cancel, GET null і збережена позначка |
| AC-06 | UI-005 | DELETE без підтвердження, контрольна категорія незмінна |
| AC-07 | API-003, UI-006 | 3 одиниці / 2 позначені, попередження X/Y, точні GET, незмінна третя |
| AC-08 | UI-007 | default keep зі справжнім save іншого поля; різні категорії збережені |
| AC-09 | API-003, UI-007 | явне clear; GET null лише позначених одиниць |
| AC-10 | UI-008, UI-002 | inline create/autoselect/save/GET; валідація довідника перевіряється UI-002, inline негативні ще не покриті |
| AC-11 | UI-009, UI-010 | колонка/бейдж, комбіновані фільтри, count, drilldown на вітрину |
| AC-12 | API-004 | повний multipart remove/remark snapshot, GET без відновлення категорії |
| AC-13 | API-005, API-006, UI-012 | сторонній location editor і service B; UI/прямий API, незмінність даних |
| AC-14 | UI-009 | ADMIN бачить колонку і фільтр вітрини |
| AC-15 | UI-011 | реальна кнопка download, POI headers та категорія конкретного інвентарного номера |

Конкурентна перевірка обов’язкова через інваріант унікальності назв; процедура concurrency.md прочитана. Два barrier-синхронізовані запити, прогріта сесія, перевірка перекриття клієнтських інтервалів, контроль служби Б. Обмеження: не доводить перекриття транзакцій БД.

## Виконання

Початкові прогони: `cpma-6637-framework-r1`, `cpma-6637-dev-r1`. Публікація listeners вимкнена, щоб явно імпортувати фактичні результати саме в погоджені endpoints TCM. Sweep сторонніх даних вимкнений; cleanup лише tracked даних цього виклику. Результати та конфігураційні збої будуть перевірені після завершення.

TCM MCP фактично вказують на старі `localhost:8100` / `tcm.lab`; використовується AI API `http://localhost:18100` та `http://tcm.local`, project 1. Discovery знайшов суміжний `TC-EQU-SREQ-UI-016`; його історію і основний зв’язок не змінюємо. CPMA-6637 має окремий контракт категорій, що ширший за попередній remote-permission сценарій.

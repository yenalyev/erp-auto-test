# Ревізії продуктового коду

Дата перевірки: 07.12.2026, Europe/Kyiv. ERP frontend: https://dev.cukerochka.sbs; backend: https://dev.cukerochka.sbs/server.

## Backend

- Джерело: https://forgejo.faita.army/CandyShop/candyshop-backend.git, remote `forgejo`, гілка `develop`.
- Робочий checkout: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, 102 dirty/untracked записи. Локальна `develop`: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`.
- Перший fetch: authentication failed. Повтор за явним запитом користувача: успіх, отримано `d500957702f88c62ecb43fce12e7dceef644abf3`.
- Прочитана ревізія: `forgejo/develop` = `d500957702f88c62ecb43fce12e7dceef644abf3`, через `git show`/`git grep`. До успішного fetch попередньо читався ref `6bd33b7d90739a2f1daba9b93b6bea873a262bd3`; між ними змінено лише SystemRoles та SupplierDocumentsRolesTest, контракт запитів повторно звірено.
- `develop...forgejo/develop`: 0 локальних / 390 віддалених комітів. Checkout не оновлювався через dirty tree; SHA HEAD не дорівнює ref. Локальні зміни збережені.

## Frontend

- Джерело: https://forgejo.faita.army/CandyShop/candyshop-frontend.git, remote `forgejo`, гілка `develop`.
- Робочий checkout: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, 78 dirty/untracked записів. Локальна `develop`: `3d7bbc089eb320b8918e7a43f79492023f13a836`.
- Fetch успішний: отримана та прочитана ревізія `658effdd16db28326e32baab9ef20daf4eaa6ac1` через `git show`/`git grep`.
- `develop...forgejo/develop`: 0 локальних / 496 віддалених комітів. Checkout не оновлювався через dirty tree; SHA HEAD не дорівнює ref. Локальні зміни збережені.

## Контракт і межі доказу

Прочитано Resource/TechMapChangeRequestController, Facade, Service, Authorization; frontend api/resourceChangeRequests.ts, api/techMapChangeRequests.ts, сторінки detail і sidebarItems. Resource CREATE — multipart JSON request; tech map — JSON із proposed snapshot; resource APPLY включає applyImage=false без запропонованого фото.

У refs знайдено NEW/APPLIED/REJECTED/CANCELLED запитів, створення каталожного об'єкта під час apply та одне кінцеве рішення. Окрему конфігурацію списку відповідальних і режимів АБО/І/послідовно для цих двох сутностей не знайдено. Погодження кошторисів virtual-storage — інший домен і не замінює ці AC. Це аналіз коду, а не доказ розгортання або відсутності екрана на dev.

MCP TCM налаштовані на застарілі http://tcm.lab і http://localhost:8100. Використано точні погоджені AI API http://tcm.local та http://localhost:18100, project 1; токени не зберігалися у звіті. Production ERP не тестується.

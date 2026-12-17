# Ревізії SUT та доступ

Дата: 24.11.2026, Europe/Kyiv. Продуктові файли не змінювалися.

## Backend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git
- remote: forgejo; git fetch forgejo: FAIL — Authentication failed, credentials incorrect or expired.
- Робоча гілка: codex/planerka; HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b.
- Робоче дерево: 102 змінені/нові шляхи; checkout та merge не виконувалися.
- Наявний, але не оновлений forgejo/develop: c63ef4ddd287e5f31859b363da200b94ad081466.
- Прочитано саме цей ref через git show/git grep; свіжість backend НЕ підтверджена.
- develop...forgejo/develop: 0 локальних / 215 віддалених комітів.

## Frontend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git
- remote: forgejo; git fetch forgejo: PASS, develop b2b92737 → 4a8c035e.
- Робоча гілка: codex/planerka; HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9.
- Робоче дерево: 78 змінені/нові шляхи; checkout та merge не виконувалися.
- Отримано й прочитано forgejo/develop: 4a8c035e607ab4144e3d4708d143b9bbce427341.
- develop...forgejo/develop: 0 локальних / 309 віддалених комітів.

## Фактичні endpoints

- ERP frontend: https://dev.cukerochka.sbs; backend https://dev.cukerochka.sbs/server.
- GET /server/api/v1/users/me без сесії: HTTP 401 (мережевий доступ поза sandbox підтверджено).
- Production TCM http://tcm.local, project 1; stage http://localhost:18100, project 1.
- MCP налаштовані на застарілі http://tcm.lab і http://localhost:8100. Використано AI API на погоджених адресах з окремими токенами, без їх виводу.
- Production ERP не тестувалася.

## Свідчення коду (не доказ розгорнутої поведінки)

- ResourceChangeRequestFacade.create та TechMapChangeRequestFacade.create зберігають proposal; каталог CREATE викликається у apply.
- TechMapChangeRequestService.create зберігає NEW, не змінює active чинної техкарти.
- ResourceChangeRequestResponse/TechMapChangeRequestResponse мають одного decidedBy/decidedAt; конфігуровані АБО/І/порядок у прочитаному контракті не знайдені.
- Frontend Router: /resource-requests, /tech-map-requests, окремі suggest та apply екрани; у Router та відповідних request pages не знайдено окремого екрана конфігурації маршрутів.

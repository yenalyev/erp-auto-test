# Джерело коду та середовище

Дата: 25.11.2026, Europe/Kyiv. ERP dev: `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

## Backend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git ; remote `forgejo`.
- Робоче дерево: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, незбережені зміни.
- Fetch успішний; отримано й прочитано `forgejo/develop` = `0763440acbf03bcb6bc988c830c1de65ef1b353d`.
- Локальна develop проти отриманої: 0 локальних / 239 віддалених комітів.
- Checkout/merge не виконувалися через брудне дерево. Читання через `git show`/`git grep forgejo/develop`.
- Контракт: `ResourceChangeRequestController`: `/api/v1/resource-change-requests`; GET списку/деталей, PUT cancel, POST apply/reject. Manage читає загальний список; інші — за явними storageIds та read.

## Frontend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git ; remote `forgejo`.
- Робоче дерево: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, незбережені зміни.
- Fetch успішний; отримано й прочитано `forgejo/develop` = `f62c5a47124061d4020d7351e0084acbdb4a1afb`.
- Локальна develop проти отриманої: 0 локальних / 333 віддалених комітів.
- Checkout/merge не виконувалися через брудне дерево. Продуктові файли не редагувалися.
- `sidebarItems.ts`: «Запити на ресурси» → `/resource-requests`.
- `ResourceChangeRequestsPage.tsx`: ServerTable `onRowClick` переходить на `/resource-requests/{id}`; окреме посилання назви ресурсу збережено.
- `ui/data-table.tsx`: клік рядка обробляється поза `a, button`; посилання саме виконує навігацію.
- CREATE показує `resource-request-proposed`, UPDATE — `resource-request-changes`; обидва мають `resource-request-reason`.

Код Forgejo є доказом реалізації у репозиторії. Стан розгортання підтверджується окремим браузерним прогоном.

## TCM

Конфігурація MCP містить старі адреси, тому використано AI API за погодженими адресами:
production `http://tcm.local`, stage `http://localhost:18100`, project 1.
Перед змінами прочитані REQ-ENTITY-CHANGE і всі його кейси. Вільні ID AC-11 та TC-ECR-RES-UI-002…004 додані без переписування AC-01…10.
Обидва readback підтвердили тексти, зв’язки, automation і кроки; див. `production-contract-readback.md`, `stage-contract-readback.md`.

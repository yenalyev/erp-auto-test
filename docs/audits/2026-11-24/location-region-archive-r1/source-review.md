# Походження контракту та огляд відкритих питань

Уточнення користувача від 24.11.2026: поточні тексти та дії діалогу архівування залишаємо як є. Описана нижче початкова розбіжність текстів — історичне спостереження за старим AC-10; після рішення вона не є дефектом. Дефект списку одержувача лишається актуальним.

Дата: 2026-11-24, Europe/Kyiv. Продуктові файли не редагувалися. Обидва дерева мають сторонні зміни й залишені на `codex/planerka`; checkout/merge/stash/reset не виконувалися.

## Backend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git, remote `forgejo`.
- Робочий HEAD: `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; локальна `develop`: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`.
- Власний `git fetch forgejo` завершився Authentication failed / credentials incorrect or expired. Свіжість цим fetch не підтверджена.
- Початковий `forgejo/develop`: `d1d8d099161f6f03dbe2c9a398460d7b5cc851bc`; локальна develop відставала на 230 комітів без власних комітів.
- Під час роботи інший процес оновив remote ref; пізніше спостерігали `5324625b61cdfbc86fd987097c15b187597cd6c7` (commit 2026-11-24 16:03:57 +02:00). Огляд починався через рухомий `forgejo/develop`; фінальні SQL/audit/автоархівування прочитані або звірені через цю SHA. Не приписуємо зовнішній fetch цьому прогону.

## Frontend

- Forgejo: https://forgejo.faita.army/CandyShop/candyshop-frontend.git, remote `forgejo`.
- Робочий HEAD: `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; локальна `develop`: `3d7bbc089eb320b8918e7a43f79492023f13a836`.
- Власний `git fetch forgejo` завершився без помилки; отриманий `forgejo/develop`: `e72caa52e206b1d1f99230222b95a650fb832f7a`; локальна develop відставала на 317 комітів без власних комітів.
- Пізніше інший процес оновив ref до `8e98c4c0fd4f7e2fcbbefd6c4cb82b15e67aec5d` (commit 2026-11-24 16:04:06 +02:00). UI API та компоненти спочатку читалися через рухомий `forgejo/develop`; фінальне звірення — через цю SHA.

Локальний код не доводить розгортання. Результати ERP визначає лише dev-прогін.

## Відкриті питання: що реалізовано

- **А:** `StorageFacade.softDelete(id, scope)` викликає softDelete і за UNENROLL_ALL прибирає лише таблиці MEMBER/LOCATION. Recipient не змінюється. `ArchiveStorageDialog` попереджає «Одержувачем регіону локація залишиться. Змініть одержувача в регіоні окремо». Запропонованого блокування одержувача в оглянутому ручному flow немає; це спостереження коду, не погодження нового AC.
- **Б:** збереження колишньої назви в старих документах не перевірене. Приховування й правила видимості поза погодженим scope; PASS не виставляється.
- **В:** `fight/process/SyncTeamProcess#archiveInactiveTeams` викликає `storageFacade.softDelete(teamStorageId)` без scope. Перевантаження використовує KEEP_ALL, отже зв'язки регіонів не чіпає. Реальна синхронізація Файти не запускалася; блокування через одержувача не підтверджено.
- **Г:** у `StorageRegionRepository#getLinksWithRegionsAndLocations(A)` прямий рядок повертає `storage_location.location_storage_id=B`, коли `storage_id=A`. А розв'язання доступу `geAllAccessibleLocationsByUserFrom` бере організації користувача з `location_storage_id=B` і повертає `storage_id=A` як granted. За цим кодом користувачі Б бачать А. Регіональний рядок у тому ж блоці береться з membership А. Отже асиметрія, зазначена в питанні, підтверджується кодом; бізнес-задум і живий доступ у цьому прогоні не перевірені.
- **Д:** API та діалог мають тільки KEEP_ALL/UNENROLL_ALL. Вибору окремих регіонів немає.

## Ризики та відхилення для перевірки наживо

- SQL `findStorageRegions`: фільтр EXISTS MEMBER або LOCATION; RECIPIENT обчислюється як `location AND recipient_storage_id=storageId`. Одержувач без LOCATION ризикує бути відсутнім і як регіон, і як роль. Для цього додано API-009 та UI-007 із погодженим очікуванням «усі регіони».
- Діалог використовує радіовибір та одну кнопку «Архівувати»; точні тексти AC-10 відсутні. UI-005 зберігає погоджені asserts.
- Адміністратор має дії додавання/вилучення з картки регіонів. Це розширення реалізації поза запитаною зміною, не підстава тестувати зміни регіонів із нового списку як частину цієї фічі.

## TCM endpoints

MCP конфігурація вказує на застарілі `http://tcm.lab` та `http://localhost:8100`; ці endpoints не використовувалися для синхронізації.

Використано AI API `http://localhost:18100`, project 1; production `http://tcm.local`, project 1 недоступний через DNS `getaddrinfo failed` і поза sandbox. Production ERP не використовувався.

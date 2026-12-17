# CPMA-6646: приймальна перевірка на ізольованій копії dev

15.12.2026, Europe/Kyiv. Продовження попереднього [dev-ретесту](../resource-pagination-20261215-r1/report.md) за прямим запитом користувача: стабільний набір ресурсів, закриття UI SKIP та підтвердження всіх AC. Початкові прогони збережено.

## Стенд і план до запуску

Один одноразовий Docker-стек: власні PostgreSQL, Keycloak, backend, frontend, файловий том, контейнер тестів із Chromium та внутрішня мережа. Активних ERP-прогонів перед стартом немає; чинні TCM та CRM не зупиняються. Fixtures створюють лише власні ресурси; глобальний artifact sweep вимкнено.

Backend Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, отриманий і прочитаний develop `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d`. Frontend Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681`. Обидва fetch успішні. Оригінальні checkout залишено dirty на codex/planerka, HEAD відповідно `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` і `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Свіжі build-копії створено всередині target, продуктовий код не редагувався; backend bootJar та frontend tsc/vite build успішні.

Свіжий read-only pg_dump dev: початок `2026-12-15T15:47:35.949Z`, схема **V271**, **154167557 байтів**, SHA-256 **21fb337ce456f9ea03abdd01a10d2792ae8887846735272fb9df8ad3d4d5d5ef**. Перед dump у таблиці було 17675 рядків / унікальних ID; остаточні counts перевіряються після restore. Дамп має власний узгоджений snapshot, контроль перед dump не підміняє його фактичний вміст. Стандартний restore runner виключає непридатні локальному ключу notification payload/address data; ресурсний довідник та його залежності відновлюються повністю.

Експорт у цій ревізії має `@Transactional(readOnly=true)` на ExportDbFacade. Ізольований backend: Hikari pool=2, prepareThreshold=1, TRANSACTION_REPEATABLE_READ. Початковий pool=1 блокував Flyway, що потребує другого з'єднання; лише власний зупинений backend перезапущено з pool=2, дані й образ збережено. Власний PostgreSQL: default_transaction_isolation=repeatable read; auto_explain log_analyze, verbose та JSON із PID/virtual transaction ID. Це дозволяє встановити перехід custom → generic під час **справжнього HTTP-експорту в одній транзакції**, без зміни SUT-коду. Окремий JDBC probe на read-only snapshot додатково звіряє впорядкований і негативний невпорядкований варіанти.

| AC | TC / автоматизація | План і очікуваний доказ |
| --- | --- | --- |
| AC-01: заголовки й правильні ID | API-001, API-002, UI-001 | Заплановано: незмінені strict assertions заголовків, позитивних та унікальних ID |
| AC-02: повний набір як у БД | API-002, UI-001, JDBC comparator | Заплановано: точний збіг UI XLSX з повним SELECT id БД, без missing/extra/duplicate; контрольні API-набори до/після незмінні |
| AC-03: custom → generic на одному snapshot | Реальний HTTP export + PostgreSQL auto_explain; ResourceExportPaginationProbe | Заплановано: обидва типи плану в одній virtual transaction, Repeatable Read; файл містить усі ID; SQL-контроль 0/0 для ORDER BY id |
| AC-04: активні/архівовані й метадані | API-002, UI-001, ResourceExportFixture | Заплановано: точні ID, властивості/порожні клітинки, статуси, колонка служби; GET unchanged; cleanup GET active=false |
| AC-05: API/UI suite проходить | resource-excel-export; framework | Заплановано: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0; framework та RegressionSuiteCompletenessTest без помилок |

Результати, image IDs, runner UUID, cleanup та нові TCM-прогони будуть записані після фактичного виконання. Середовище результатів — `local-isolated-dev-copy`, а не live dev. Повний ERP regression не потрібен для цього звуженого scope.

## Завершення

Підготовку продовжено після паузи хоста. Остаточний [звіт 16.12.2026](../../2026-12-16/resource-pagination-isolated-r1/report.md): runner d4a5334b-0314-4be1-9c2f-7181da06cc20, **4 PASS / 0 FAIL / 0 SKIP**, framework 193 PASS, усі AC підтверджені; cleanup і синхронізація обох TCM завершені. Цей документ збережений як початковий план, фактичні результати — в остаточному звіті.

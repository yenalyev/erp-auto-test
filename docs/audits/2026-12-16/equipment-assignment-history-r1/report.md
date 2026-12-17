# Об’єднання історії закріплень обладнання — 2026-12-16, r1

Статус роботи: dev та ізольовані міграційні перевірки завершено, виявлено два дефекти. Стан продукту: FAIL; повну готовність до видалення legacy джерела не підтверджено. ERP: dev, `https://dev.cukerochka.sbs`, backend `/server`. Production ERP не тестувався. TCM: production `http://tcm.local`, stage `http://localhost:18100`, project 1. Конектори в конфігурації вказують на старі адреси `tcm.lab` / `localhost:8100`, тому використано AI API правильних endpoint.

## Контракт і план

Джерело: вимоги користувача, REQ-EQU-004 AC-02/05/06/07 та REQ-OPER-HIST AC-21. Додано AC-08 для відкладеного видалення таблиці. Збережено існуючі ID. Повторно використано API/UI сценарії; додано scoped API доступ, DROP скрипт і TestNG runner обох міграцій із `@TestCaseId`, Allure attachments та реєстрацією у regression і підтримуваному migration suite.

| Вимога користувача / AC | TC → автотест або runner | Фактичний результат і доказ |
|---|---|---|
| 1, AC-06: одна сутність, рівно одна подія переходу | TC-EQ-AH-API-001 → EquipmentAssignmentHistoryApiTest.assignmentAndReturnShareOneHistory | PASS у r1 і access r2: повторні GET, примітки, співробітник, час, локація, незмінні сусіди. [r2](access/surefire/testng-results.xml) |
| 1, AC-06: конкурентне повернення | TC-EQ-AH-API-002 → concurrentReturnCreatesOneHistoryEvent | FAIL: запити перекрились, додано два RETURNED. [r1](surefire/testng-results.xml) |
| 2, AC-07: перенесення старих даних | TC-EQ-AH-MIG-001 → EquipmentAssignmentMigrationTest.backfillPreservesEveryAssignmentExactlyOnce → test-equipment-assignment-backfill.ps1 | FAIL: перенесено 7 із 8 очікуваних подій; повтор V228 не виправив. [runner r2](migrations-r2/surefire/testng-results.xml), [SQL evidence](migration-backfill.md) |
| 3, AC-02/05: одна таблиця в картці | TC-EQ-AH-UI-001 → EquipmentAssignmentHistoryUiTest.unitDialogShowsOneHistoryTable | PASS: справжні UI assign/return, reload; три операції в одній таблиці, legacy секції немає. [r1](surefire/testng-results.xml), [PNG](allure/579cf60d-dfda-45a9-8e01-1a4524da81af-attachment.png) |
| 4, REQ-OPER-HIST AC-21 | TC-EQ-AH-UI-002 → operationsEquipmentTabShowsAssignmentAndReturn | PASS: вкладка Обладнання/Майно, інвентарний номер, співробітник, примітки. [PNG](allure/f04214b3-2782-4757-be46-323f82bfe9bc-attachment.png) |
| 4, REQ-OPER-HIST AC-21: права та ізоляція | TC-EQ-AH-API-003 → assignmentHistoryRespectsLocationAccess | PASS: reader тільки на source, незалежна локація з історією виключена, reader writes 403, anonymous reads 401/403, snapshots незмінні. [r2](access/surefire/testng-results.xml) |
| Відкладений DROP, AC-08 | TC-EQ-AH-MIG-002 → EquipmentAssignmentMigrationTest.dropPreservesUnifiedHistoryAndSiblings → test-equipment-assignment-drop.ps1 | PASS лише ізольованої V249: V228 → snapshot → V249 двічі, точна незмінність даних. [r2](migrations-r2/surefire/testng-results.xml). Production prerequisite та реальна повнота перенесення не підтверджені |

Ризик race condition підтверджено: два повернення однієї ASSIGNED одиниці створили дубль. Використано існуючий конкурентний тест; перекриття HTTP не доводить перекриття транзакцій БД. Для DROP перевірено синтетичні дані, production gate не відтворювався. Для прав перевірено scoped reader та anonymous, без механічної повної матриці ролей.

## Запуски

- Основний dev прогін: `mvn test -Denv=dev -Dsuite=equipment-history -Dgroups=equipment-assignment-history -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dtcm.outbox.only=true` з окремими каталогами Surefire/Allure. 3 PASS / 1 FAIL / 0 SKIP; configuration failures = 0.
- Доступ і близька регресія після розширення тесту: той самий suite, `-Dgroups=equipment-assignment-access`: 2 PASS / 0 FAIL / 0 SKIP, configuration failures = 0. Початкова компіляція виявила мою помилку типу user ID (`Long` замість `String`), виправлено до виконання. Це не продуктова помилка; історію збережено у `access-compile-error.md`.
- Підтримуваний міграційний runner: `mvn test -Denv=dev -Dsuite=equipment-assignment-migrations -Dequipment.migration.revision=c81ebdd93f574d3ef46a4e7b40e164648de0fa8d`. Потрібні PowerShell 7 (`pwsh.exe`, override `equipment.migration.shell`), Docker і `postgres:17.0`; немає ERP login або з’єднання з dev БД. Початковий runner викликав Windows PowerShell 5: обидві Java перевірки FAIL через заборону запуску scripts, жодна міграція тоді не виконувалась. Цей прогін синхронізується як BLOCKED середовища `windows-runner`, не як продуктова помилка. Після переходу на наявний PowerShell 7 без зміни execution policy прогін r2 має очікувані 1 PASS / 1 FAIL. Повтор V228 потрібен для перевірки нового TestNG runner, очікування не послаблено.
- Framework suite: фінальний прогін після всіх Java/suite змін — 193 PASS / 0 FAIL / 0 SKIP, configuration failures = 0. [RegressionSuiteCompletenessTest PASS](framework-final-r2/surefire/testng-results.xml) включає новий клас.
- TCM listeners працюють у `outbox.only`, прямої публікації під час тестів немає; фактичні статуси синхронізуються окремо зі стабільними remoteRunId.

## Ревізії SUT

Обидва fetch спочатку не мали доступу до `.git/FETCH_HEAD` у sandbox; поза sandbox Forgejo повернув `Authentication failed` / `Credentials are incorrect or have expired`. Свіжість не підтверджено. Через локальні зміни checkout не оновлювався; код читався через `git show` / `git grep` з уже наявних refs.

| SUT / Forgejo URL | Робоча гілка / HEAD | Наявний ref і фактично прочитаний SHA |
|---|---|---|
| backend — https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | forgejo/develop / c81ebdd93f574d3ef46a4e7b40e164648de0fa8d, commit 2026-12-15 |
| frontend — https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | forgejo/develop / edca5f01d3c5f39cca6722cb7b4ddf1ddb938681, commit 2026-12-15 |

Новий отриманий SHA відсутній, оскільки fetch не вдався. Локальні develop не мали комітів поза збереженим Forgejo ref (0/464 backend, 0/571 frontend). Робочі дерева містять зміни користувача. Продуктовий код не редагувався.

## Результати

Сім унікальних кейсів після завершення перевірок: **5 PASS / 2 FAIL / 0 SKIP**. У фінальних функціональних/міграційних suite виконаннях разом **6 PASS / 2 FAIL / 0 SKIP** (8 виконань: послідовний API кейс перевірено повторно як близьку регресію). Початковий Windows runner окремо: дві TestNG FAIL, класифіковані як інфраструктурні BLOCKED; повтор r2 усунув блокування. Початкові sandbox спроби Maven/TCM/Docker та помилка компіляції не є результатами ERP тестів. [Машинно звірені підсумки й cleanup](execution-summary.md), [payloads фактичних прогонів](run-payloads.md).

### Дефект міграції: втрата повторного закріплення в межах 10 секунд

- Тест: TC-EQ-AH-MIG-001; PostgreSQL 17.0, контейнер `--rm --network none --pull never`, оригінальна V228 з backend SHA вище.
- Кроки: підготувати синтетичну одиницю INV-1; legacy закріплення ALPHA о 08:00:00, повернення о 08:00:03, закріплення BRAVO о 08:00:06 з Note B / actor-b. В operation history вже є перше закріплення та legacy повернення. Застосувати V228 і порівняти події; повторити V228.
- Expected: усі 8 ASSIGNED/RETURNED подій із 5 legacy закріплень та 3 повернень збережені рівно раз, включно з BRAVO о 08:00:06.
- Actual: 7 подій; відсутнє `(equipment_id=1, assignee_id=102, 2026-01-01 08:00:06+00, ASSIGNED, Note B, actor-b)`. Повтор V228 не відновлює запис. Runner завершується exit 3 з assert expected behavior.
- Причина в прочитаній реалізації: найближчий ASSIGNED у вікні ±10 секунд може бути зіставлений з двома legacy закріпленнями; перевірки взаємно однозначної відповідності немає.
- Вплив: неповна історія; після DROP старої таблиці пропущене закріплення більше не доступне з legacy джерела.
- Доказ: [migration-backfill.md](migration-backfill.md), fixture `scripts/equipment-assignment-backfill-fixture.sql`.

V249 окремо PASS: таблиця відсутня після першого та другого застосування, усі 8 фактично наявних рядків історії (7 assignment/return + ADDED), 3 одиниці та 2 співробітники збережені без змін. Це не PASS перенесення. Доказ: [migration-drop.md](migration-drop.md).

### Дефект dev: конкурентне повернення створює два RETURNED

- Тест: TC-EQ-AH-API-002, одиниця 3857 у власній локації 17041; маркер `eqcomment-e0b638b2`.
- Кроки: створити одиницю, закріпити; зі спільного ASSIGNED snapshot одночасно надіслати два `PUT /equipment/{id}/assignments/return` з різними note; повторно прочитати картку й глобальну історію.
- Expected: один перехід і рівно один RETURNED, примітка успішного запиту; попередні події та контроль незмінні.
- Actual: HTTP 200/200, два RETURNED о `2026-12-16T08:51:19.674Z` та `.676Z`, обидві примітки A/B; 4 загальні події замість 3. Дубль відображається в обох API історіях.
- Клієнтські інтервали `System.nanoTime`: A `[379260201034800, 379260489277100]`, B `[379260201008100, 379260495173800]`; перекриття 288.24 ms. Перекриття транзакцій БД окремо не вимірювалося.
- Вплив: дубль повернення спотворює аудит і кількість операцій; кінцевий статус AVAILABLE сам по собі не доводить коректності історії.
- Докази: [Surefire](surefire/testng-results.xml), [перекриття](allure/e3277481-7a76-4a9f-87f3-2f3565f56167-attachment.txt), Allure result `f54a02b6-20cd-47c3-9373-f157fe150b08-result.json`. Продуктовий код не змінювався, assert очікує одну подію.

UI докази: [одна таблиця картки після reload](allure/579cf60d-dfda-45a9-8e01-1a4524da81af-attachment.png), [вкладка історії з трьома операціями](allure/f04214b3-2782-4757-be46-323f82bfe9bc-attachment.png). Скриншоти переглянуто; у картці частина таблиці нижче viewport, усі очікувані рядки перевірені Playwright locators.

## Cleanup і TCM

Cleanup PASS: усі 7 fixture завершилися `errors=0`; 28 створених локацій archived із GET active=false, 10 одиниць прибрані через власні receipts із GET 404, створені моделі archived, співробітники й категорії прибрані. Новий reader disabled, підтверджено GET. Сторонні дані не прибиралися; suite sweep вимкнений. Усі PostgreSQL контейнери одноразові, без volumes і мережі; exit отримано після `docker run --rm`. [Cleanup manifests](execution-summary.md).

## Межі перевірки

- Пункти 1 і 2 вимоги мають FAIL; пункт 3 PASS, пункт 4 PASS на нових даних dev та scoped reader. AC-08 частково перевірений лише ізольованою V249.
- Не перевірялися production rollout основної задачі, стан production schema та фактичне застосування DROP. Production ERP не входить до погодженого dev scope.
- Повна звірка реальних legacy даних до/після V228 потребує контрольного snapshot. Синтетичний контрприклад уже доводить дефект; незмінні повтори не потрібні.
- Fetch обох Forgejo репозиторіїв не вдався через authentication; прочитані ref SHA зафіксовано, свіжість develop і SHA розгорнутого dev коду не підтверджені.
- Відомий дефект V228 також був зафіксований у [попередньому аудиті 2026-11-30](../../2026-11-30/equipment-assignment-history/report.md); поточні докази й результати збережено окремо. Старі TCM результати не переписувалися.

## Підтверджена синхронізація TCM

Production і stage завершені: 5 релевантних AC REQ-EQU-004 (AC-02/05/06/07 та новий AC-08), 7 кейсів з виконуваними automation IDs. REQ-OPER-HIST / AC-21 збережено, існуючий UI кейс актуалізовано й додано API перевірку прав. Старі ID та бізнес-очікування збережені. Вимоги й кейси прочитано до змін, тексти, automation links, scope та фактичні результати перевірено після запису.

- Production: [REQ-EQU-004](http://tcm.local/projects/1?feature=106), [REQ-OPER-HIST](http://tcm.local/projects/1?feature=37), [перевірені записи](production-definitions-verified.md).
- Stage: [REQ-EQU-004](http://localhost:18100/projects/1?feature=106), [REQ-OPER-HIST](http://localhost:18100/projects/1?feature=37), [перевірені записи](stage-definitions-verified.md).

| Кейс | Production TCM | Stage TCM | Останній результат |
|---|---|---|---|
| TC-EQ-AH-API-001 | [TC-EQ-AH-API-001](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-001) | [TC-EQ-AH-API-001](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-001) | PASS |
| TC-EQ-AH-API-002 | [TC-EQ-AH-API-002](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-002) | [TC-EQ-AH-API-002](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-002) | FAIL |
| TC-EQ-AH-API-003 | [TC-EQ-AH-API-003](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-003) | [TC-EQ-AH-API-003](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-003) | PASS |
| TC-EQ-AH-UI-001 | [TC-EQ-AH-UI-001](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-UI-001) | [TC-EQ-AH-UI-001](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-UI-001) | PASS |
| TC-EQ-AH-UI-002 | [TC-EQ-AH-UI-002](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-UI-002) | [TC-EQ-AH-UI-002](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-UI-002) | PASS |
| TC-EQ-AH-MIG-001 | [TC-EQ-AH-MIG-001](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-MIG-001) | [TC-EQ-AH-MIG-001](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-MIG-001) | FAIL |
| TC-EQ-AH-MIG-002 | [TC-EQ-AH-MIG-002](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-MIG-002) | [TC-EQ-AH-MIG-002](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-MIG-002) | PASS |

| Прогін / середовище | Production TCM | Stage TCM | Статуси |
|---|---|---|---|
| equipment-assignment-access-dev-20261216-r2-req-equ-004 / dev | [646](http://tcm.local/test-runs/646) ([GET proof](production-equipment-assignment-access-dev-20261216-r2-req-equ-004.md)) | [324](http://localhost:18100/test-runs/324) ([GET proof](stage-equipment-assignment-access-dev-20261216-r2-req-equ-004.md)) | TC-EQ-AH-API-001 PASS |
| equipment-assignment-access-dev-20261216-r2-req-oper-hist / dev | [647](http://tcm.local/test-runs/647) ([GET proof](production-equipment-assignment-access-dev-20261216-r2-req-oper-hist.md)) | [325](http://localhost:18100/test-runs/325) ([GET proof](stage-equipment-assignment-access-dev-20261216-r2-req-oper-hist.md)) | TC-EQ-AH-API-003 PASS |
| equipment-assignment-history-dev-20261216-r1-req-equ-004 / dev | [644](http://tcm.local/test-runs/644) ([GET proof](production-equipment-assignment-history-dev-20261216-r1-req-equ-004.md)) | [322](http://localhost:18100/test-runs/322) ([GET proof](stage-equipment-assignment-history-dev-20261216-r1-req-equ-004.md)) | TC-EQ-AH-API-001 PASS, TC-EQ-AH-API-002 FAIL, TC-EQ-AH-UI-001 PASS |
| equipment-assignment-history-dev-20261216-r1-req-oper-hist / dev | [645](http://tcm.local/test-runs/645) ([GET proof](production-equipment-assignment-history-dev-20261216-r1-req-oper-hist.md)) | [323](http://localhost:18100/test-runs/323) ([GET proof](stage-equipment-assignment-history-dev-20261216-r1-req-oper-hist.md)) | TC-EQ-AH-UI-002 PASS |
| equipment-assignment-migrations-20261216-r1-req-equ-004 / windows-runner | [648](http://tcm.local/test-runs/648) ([GET proof](production-equipment-assignment-migrations-20261216-r1-req-equ-004.md)) | [326](http://localhost:18100/test-runs/326) ([GET proof](stage-equipment-assignment-migrations-20261216-r1-req-equ-004.md)) | TC-EQ-AH-MIG-001 BLOCKED, TC-EQ-AH-MIG-002 BLOCKED |
| equipment-assignment-migrations-20261216-r2-req-equ-004 / isolated-postgresql-17 | [649](http://tcm.local/test-runs/649) ([GET proof](production-equipment-assignment-migrations-20261216-r2-req-equ-004.md)) | [327](http://localhost:18100/test-runs/327) ([GET proof](stage-equipment-assignment-migrations-20261216-r2-req-equ-004.md)) | TC-EQ-AH-MIG-001 FAIL, TC-EQ-AH-MIG-002 PASS |

Поточні сім статусів: 5 PASS / 2 FAIL, без невирішених SKIP/BLOCKED. Окремі BLOCKED прогонів Windows runner збережено як історію; r2 усунув інфраструктурний збій. Публікація використовувала фактичне ERP dev або ізольоване середовище; production TCM не означає production ERP тестування.

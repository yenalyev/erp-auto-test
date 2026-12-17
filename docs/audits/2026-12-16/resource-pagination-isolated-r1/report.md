# CPMA-6646: завершення на ізольованій копії dev

16.12.2026, Europe/Kyiv. Запит: завершити [попередній ретест](../../2026-12-15/resource-pagination-20261215-r1/report.md) на стабільних даних, закрити UI SKIP та підтвердити AC. Live ERP dev і production не змінюються. Роль — ADMIN, створена всередині власного Keycloak.

**Завершено: AC-01–05 PASS. API/UI 4 PASS / 0 FAIL / 0 SKIP, framework 193 PASS. UI XLSX точно містить 17679/17679 довідникових ID; повторів і пропусків немає. Custom → generic підтверджено у справжньому HTTP-експорті на одній транзакції. Cleanup і синхронізація обох TCM завершені.** Висновок стосується зафіксованої пари c81ebdd9/edca5f01.

## Ізоляція та походження

Фінальний UUID runner: `d4a5334b-0314-4be1-9c2f-7181da06cc20`. Один власний Docker-стек із внутрішньою мережею, PostgreSQL, Keycloak, файлами, backend, frontend, Chromium і тестами. Зовнішніх writers немає; інтеграційні jobs вимкнено. Глобальний artifact sweep вимкнено; tracked cleanup збережено. Endpoints усередині контейнера: frontend http://localhost:5173, backend http://localhost:8080, DB postgres:5432/tkdb, Keycloak http://keycloak:8090.

- Свіжий snapshot dev отримано read-only pg_dump 15.12.2026 о `15:47:35.949 UTC`; схема V271, 154167557 байтів, SHA-256 `21fb337ce456f9ea03abdd01a10d2792ae8887846735272fb9df8ad3d4d5d5ef`. Повторні спроби відновлюють ті самі незмінні байти. Після restore: 17675 ресурсів, 17675 унікальних ID, 7113 активних, 10562 архівованих. Стандартна процедура виключає encrypted notification payload/address data; ресурси й залежності копіюються повністю.
- Backend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, develop `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d`, image `sha256:aef13c31d74b0152ba55c499c09e0d64fa68cd0d30a57ab3e888cab70d7c112d`. Ця точна ревізія містить Sort.by(id); bootJar успішний, git.properties містить цей SHA.
- Frontend: Forgejo `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, develop `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681`, image `sha256:5da56ca415bdf7165d7515fad2a8e7849a0e7f7b5348233a621162876a2d53fb`, build ID дорівнює SHA; tsc/vite build успішний.
- Framework: HEAD `4bbf3d5c0c11fab0fb5d347fb7c4d75117ea7398` плюс підготовлені локальні зміни попереднього ретесту; source SHA-256 `3eddd159e0a3674c4fb0e38cfc04746e80c82af1ada7cf9870968e7871e9b5d7`, image `sha256:d2aa0af2c535b329a5d2c27a1c91c4a594b4d5d2280ec0041d102575417e23ee`. 1536 src-файлів та pom.xml побайтово звірено з образом. Збережено окремий незмінний framework-source, щоб паралельні редагування workspace не змінювали ретест.
- PostgreSQL image `sha256:97fb53376be3e4fb1a8a61421daa69dcc3bf2fa39bda3259f5245f9a455af1a9`; Keycloak image `sha256:9409c59bdfb65dbffa20b11e6f18b8abb9281d480c7ca402f51ed3d5977e6007`.

Обидва Forgejo fetch 15.12 успішні, ревізії зафіксовано до збірки. Повторний backend fetch 16.12 відхилено: credentials incorrect/expired, тому свіжість backend develop станом на 16.12 **не підтверджена**. Перевіряється конкретна раніше отримана ревізія виправлення, не невідома нова версія. Frontend ref залишається edca5f01. Оригінальні SUT checkout dirty на codex/planerka; HEAD backend `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, frontend `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, робочі файли не змінювалися. Локальні develop мають 0 власних / 464 та 571 відсутній коміт до зафіксованих refs; читалися саме отримані SHA через git show і чисті build-копії в target.

## Перевірки

До запуску: AC-01/02/04/05 → наявні TC-RES-XLS-ID-API-001/002/003 та UI-001, suite resource-excel-export; AC-03 → реальний HTTP export із PostgreSQL auto_explain + додатковий JDBC probe. Методи й незмінені strict assertions у ResourceExcelExportApiTest, ResourceExcelExportUiTest, ResourceExportAssertions і ResourceExportFixture. Framework suite включає RegressionSuiteCompletenessTest та контрприклад дубля/пропуску при правильному count.

PostgreSQL і Hikari задають Repeatable Read; ExportDbFacade має @Transactional(readOnly=true). Hikari pool=2, prepareThreshold=1. Auto_explain з JSON, PID та virtual transaction ID встановлює фактичні типи планів і межі транзакції кожної порції. Це інструментування окремого стенда, без зміни продуктового коду. Додатково кожен початковий ресурс звіряється з DB oracle за всіма 11 колонками, а власні нові ресурси — strict fixture assertions і повторним GET.

## Історія підготовки

- `bb3019f3-af0c-4846-9363-297a0d559358`: тести не стартували. Pool=1 блокував Flyway; після виправлення на pool=2 вичерпано первинний readiness timeout. Стенд і томи видалені.
- `1f52b15d-3baa-495b-93b1-eecba78aa74c`: preflight відхилив рухомий fingerprint спільного workspace, ERP не стартував. Додано незмінний snapshot перевірених src/pom образу.
- `0920df72-23d0-404c-a2ed-011794e16946`: AUT verified, 3 API PASS; довга пауза хоста з 15 на 16 грудня перервала UI і спричинила timeout. Стенд/томи видалено, незавершений TestNG-прогін не публікується як повний. Уже збережений SQL-журнал підтверджує 36 сторінок першого HTTP-експорту: 5 custom + 31 generic, virtual transaction `373:9/114`, 17677 рядків. Цей історичний доказ не підміняє фінальний прогін.
- Фінальний прогін виконується на тих самих AUT, framework та dump; idle sleep хоста тимчасово заблокований лише на час виконання, після завершення стандартний режим повертається.

## Фактичні результати

Фінальний runner: **DONE, exitCode=0, error=null, autVerified=true**, 424 секунди. Штатний `resource-excel-export`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures=**0**. [TestNG](surefire-reports/testng-results.xml), [Allure-звірка, XLSX та cleanup](results.md).

| TC | Метод | Результат та доказ |
| --- | --- | --- |
| TC-RES-XLS-ID-API-001 | idIsFirstColumnAndLegacyHeadersArePreserved | PASS; 17677 рядків, 17677 унікальних ID, точні заголовки |
| TC-RES-XLS-ID-API-002 | idsMatchResourcesAndDoNotShiftMetadata | PASS; 17677 ID точно збігаються з повними незмінними API-контролями до/після download; активний/архівований ресурс із точними ID та метаданими, GET unchanged |
| TC-RES-XLS-ID-API-003 | anonymousCannotDownloadResourceIds | PASS; anonymous не отримує файл, контрольні ресурси незмінні |
| TC-RES-XLS-ID-UI-001 | resourcesDownloadHasIdAsFirstColumn | **PASS, попередній SKIP закрито новим прогоном**; реальні Експорт даних → Ресурси (Довідник) → Експорт в Excel, download, скріншоти; 17679 унікальних ID, точні метадані й незмінність ресурсів; обидві повні API-вибірки незмінні |

Усі три XLSX відсортовані за ID; ID `6346` є лише один раз — рядок **5760**. Файли збережені без дедуплікації чи інших змін у [evidence](evidence/). Різниця API 17677 / UI 17679 — два власні ресурси, створені UI-fixture після API-класу; це контрольована підготовка, а не пропуск.

### Пряма звірка БД та метаданих

[UI XLSX → БД](ui-database-comparison.md): **17679 рядків / 17679 унікальних ID**, точна рівність повному набору реальних записів довідника, missing=[], unexpected=[], повторів немає. [Read-only DB control](database-control.md) і [вихідні ID після restore](restored-resource-baseline.md) збережені.

Фізичний count таблиці — 17680: 17679 реальних ресурсів із ID>0 та один **службовий селектор ID=0 «Всі ресурси», created_by=system, active=false**, створений migration V71__technical_resource_with_region.sql. Він не є позицією довідника та не входить у контракт публічного списку ресурсів або початкові strict assertions позитивних ID. [Scope check](table-scope.md) підтверджує саме один непозитивний запис; реальних ресурсів поза контролем немає. Очікування унікальності та повноти не послаблювалися.

[Повна звірка 11 колонок](metadata-comparison.md): усі **17675 початкових ресурсів**, включно з **7113 активними та 10562 архівованими**, перевірені в **кожному з трьох XLSX**. ID, назва, одиниця, категорія, п'ять властивостей/порожні клітинки, статус і відповідальна служба збігаються з незалежним [DB oracle](database-metadata-oracle.md). **0 розбіжностей, 0 відсутніх початкових ресурсів**. Чотири нові власні ресурси додатково перевірені fixture assertions під час API/UI-сценаріїв.

Перший запуск нового metadata-аналізатора помилково порівнював лексичний XLSX ID `1.0` зі строкою `1`; це помилка аналізатора, не продукту. ID уже був перевірений як точний позитивний integer. Виправлено його канонічне представлення, повторена лише звірка тих самих незмінених файлів; усі 11 колонок збіглися. Перевірки значень ID, їхньої унікальності та наборів не змінювалися.

### Custom → generic у справжньому HTTP-експорті

[Повний PostgreSQL auto_explain доказ](http-export-plan-transition.md):

| HTTP-export | PID / virtual transaction | Порцій | Custom | Generic | Фактичних рядків |
| --- | --- | ---: | ---: | ---: | ---: |
| Перший, холодний API XLSX | **353 / 10/123** | 36 | **5** | **31** | 17677 |
| Строго перевірений API XLSX | 353 / 10/142 | 36 | 0 | 36 | 17677 |
| UI XLSX | 353 / 10/219 | 36 | 0 | 36 | 17679 |

Кожен експорт має власну незмінну virtual transaction для всіх порцій. Типи планів визначені за фактичним JSON Plan, зокрема generic-параметром `$1` в Index Cond, а не припущенням за порядком ID. Hikari/JDBC та PostgreSQL підтверджують **Repeatable Read**, клас ExportDbFacade — readOnly-транзакцію; @Transactional у продуктовому коді не змінювався. Результат першого HTTP-запиту з переходом планів повністю збігається за послідовністю ID та всіма метаданими зі строго перевіреним API XLSX: [порівняння холодного експорту](cold-export-comparison.md). Отже, це наскрізний доказ на SUT, а не лише моделювання SQL-стратегії.

[Додатковий JDBC контроль на одному read-only snapshot](database-plan-transition.md):

| Варіант | Рядків | Унікальних ID | Повторів | Пропусків |
| --- | ---: | ---: | ---: | ---: |
| Без ORDER BY, custom → generic | 17679 | 17208 | 471 | 471 |
| **ORDER BY id**, custom → generic | **17679** | **17679** | **0** | **0** |

Обидва типи планів підтверджені лічильниками prepared statement, транзакція read_only=on / repeatable read. UI XLSX точно відповідає тому самому повному DB baseline. SET LOCAL/statement deallocate/rollback застосовані лише до власної сесії. Standalone probe завершився успішно.

### Framework та cleanup

Framework: **193 PASS / 0 FAIL / 0 SKIP**, [TestNG](framework/testng-results.xml), включно з RegressionSuiteCompletenessTest та XlsxColumnContractTest#resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect. Компіляція backend, frontend і framework успішна; Python-скрипти пройшли py_compile. Повна ERP-регресія та сторонні види експорту поза scope і не запускалися.

[Cleanup підтверджено](cleanup.md): **18275, 18276, 18277, 18278**, кожен повторним GET active=false; обидва cleanup hooks PASS. Після збереження доказів усі контейнери, томи та мережа з label фінального UUID видалені — перевірено docker ps -a / volume ls / network ls, усі три вибірки порожні. Інші локальні сервіси та live dev не змінювалися. Локальний дамп і build-артефакти залишені в ignored target для відтворення; runtime-секрети знищено разом зі стеком. Режим idle sleep повернуто.

## AC → TC → автотест → результат

| AC | TC / метод / доказ | Підсумок |
| --- | --- | --- |
| AC-01: заголовок і правильні ID | API-001, API-002, UI-001; assertHeaders/assertResourceRows | **PASS** |
| AC-02: повний набір ID як у БД | API-002, UI-001; assertCompleteIds; ui-database-comparison.md та DB baseline | **PASS:** 17679/17679, missing/extra/duplicate = 0 |
| AC-03: custom → generic на одному snapshot | Інструментований HTTP API-001, той самий endpoint UI; PID/vtx 353/10/123, cold-export-comparison.md; JDBC probe | **PASS:** 5 custom → 31 generic в одній Repeatable Read транзакції, повний файл; SQL 0/0 для ORDER BY id |
| AC-04: активні/архівовані та метадані | API-002, UI-001; fixture unchanged; незалежна звірка всіх початкових 17675 рядків × 3 файли × 11 колонок | **PASS:** 0 розбіжностей, statuses та service не зміщені |
| AC-05: API/UI suite проходить без послаблення унікальності | resource-excel-export; framework; RegressionSuiteCompletenessTest | **PASS:** 4/0/0, configuration failures=0; framework 193/0/0 |

Тести: [API](../../../../src/test/java/com/erp/tests/functional/resource/ResourceExcelExportApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/ResourceExcelExportUiTest.java), [assertions](../../../../src/main/java/com/erp/utils/assertions/ResourceExportAssertions.java), [runner](../../../../scripts/run_resource_export_isolated.py), [metadata verifier](../../../../scripts/verify_resource_export_metadata.py), [JDBC probe](../../../../scripts/ResourceExportPaginationProbe.java). Виконані байти framework збережені у sourceSnapshot маніфесту; спільний workspace може змінюватися іншими задачами.

## TCM та висновок

Нові фактичні прогони, **середовище local-isolated-dev-copy**, 4 PASS / 0 FAIL / 0 SKIP; matched=4, unmatched=0. Статуси всіх кейсів та середовище перевірені повторним читанням:

- Production: [REQ 187](http://tcm.local/features/187), [API-002](http://tcm.local/test-cases/2251), [UI-001](http://tcm.local/test-cases/2253), [прогін 639](http://tcm.local/test-runs/639); [run read-back](d4a5334b-0314-4be1-9c2f-7181da06cc20-tcm-production-run.md).
- Stage: [REQ 152](http://localhost:18100/features/152), [API-002](http://localhost:18100/test-cases/1685), [UI-001](http://localhost:18100/test-cases/1687), [прогін 317](http://localhost:18100/test-runs/317); [run read-back](d4a5334b-0314-4be1-9c2f-7181da06cc20-tcm-stage-run.md).

Документація вимоги та всі чотири наявні кейси **оновлені й перевірені повторним читанням**: [production documentation read-back](tcm-production-readback.md), [stage documentation read-back](tcm-stage-readback.md). AC, expectedResult, steps, automation IDs та історія збережені. Початкові live-dev FAIL/SKIP і неповний локальний прогін залишаються історичними результатами; вони не переписані на PASS. В обох TCM останній UI-001 — PASS саме нового ізольованого прогону.

**Стан продукту на зафіксованій збірці: виправлення CPMA-6646 підтверджене, усі AC пройдені, нових дефектів не виявлено.** Це висновок щодо c81ebdd9/edca5f01 на ізольованій копії dev, не підтвердження невідомого нового backend HEAD або стану production ERP.

**Статус роботи агента: завершено.** Погоджений scope виконано, UI SKIP закрито окремим прогоном, докази та матриця AC збережені, cleanup і обидва TCM підтверджені. Для цього ізольованого приймального scope невиконаних AC немає.

# «Комірник: заявки на транспорт» — створення з роллю та відмова без неї

**Уточнений сценарій пройшов. Роботу завершено.** Останні фактичні результати шести кейсів із r2+r3: **6 PASS / 0 FAIL / 0 SKIP**, без configuration failures. Це підсумок останнього виконання кожного кейсу, не окремий синтетичний прогін. ERP: **dev**, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`; endpoint підтверджено runner-логом. Production ERP не тестувалося.

## Уточнений контракт

Останнє явне уточнення користувача: роль називається **«Комірник: заявки на транспорт»**; з нею комірник може створити заявку, без неї — не може. Це **роль користувача**, не функція локації. Вимога має пріоритет над початковим формулюванням. Попередні висновки про відсутність нової функції локації та старий sidebar feature gate не оцінюють цей контракт; [історичний звіт](../transport-location-role-r1/report.md) позначено як замінений уточненням.

Порівнюються два комірники з однаковою роллю керівника однієї створеної локації RELOCATIONS. Лише одному призначається саме названа роль з чинного каталогу ERP; `logistics-request.create` **не видається прямим grant**. Перевірено active grants, відсутність альтернативного прямого дозволу та ефективні права. Фактична роль: **ID87, GLOBAL, system=true**, назва «Комірник: заявки на транспорт», єдиний permission key `logistics-request.create`. ADMIN лише готував/прибрав власні дані та змінював роль.

Scope: повний валідний API payload (`from`, `to`, `loadingDate`, `loadingTime`, `cargo`, `comment`), повторний GET; відмова403 без insert/змін; реальне створення через UI; недоступність UI та прямого URL без ролі; revoke→replay того самого payload у чинній сесії, restore→create; submit уже відкритої форми після відкликання. Старі заявки, контрольні залишки й переміщення мають залишитися незмінними.

Ризик перегонів: ця зміна стосується авторизації, не алгоритму номерів/залишків/резервування. Конкурентна генерація номерів уже належить до AC-14 первинної транспортної фічі; тут не перетестовується. Відкликання між відкриттям і submit перевіряється послідовно, з точним контролем порядку; це окремий обов'язковий сценарій авторизації.

## Код і актуальність

Fetch Forgejo успішний повторно перед цим прогоном. Обидва checkout мають локальні зміни, тому checkout/merge не виконувалися; прочитано отримані refs через `git show`/`git grep`. Локальні develop не мають власних комітів поза Forgejo develop: 0/485 backend, 0/587 frontend.

| Repo / Forgejo URL | Робоча гілка / HEAD | Отриманий і прочитаний develop |
|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 1fa6154832c65495bfa6e598225488bc08f5fbcc |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 4b2dbcc4712361db80da59e513691b5a934f024f |

Backend: `LogisticsRequestController#create` перевіряє `hasPermission('logistics-request', 'create')`; каталог визначає глобальний `logistics-request.create`. UI: `LogisticsMyRequestsPage`, `LogisticsRequestFormPage`, справжній payload із `requestDraft`. Назва ролі читається з фактичного dev-каталогу; роль у БД не виводиться зі статичного коду.

## AC → TC → метод → результат

Клас `src/test/java/com/erp/tests/ui/TransportRequestRoleTest.java`; fixture `TransportRequestRoleFixture`; підтримуваний suite `transport-request-role`, також transport-requests/ui/regression. Історичні TC ID збережено, зміст оновлено за явним уточненням; перші три кейси комбінують UI-контекст та API-авторизацію.

| AC | TC-TR-ROLE-UI | Метод | Результат |
|---|---|---|---|
| AC-21 | 001 | namedRoleCreatesRequestViaApi | **PASS, r2**: названа роль, POST200/GET/автор/маршрут/NEW; ізоляція. [API-докази](tr-user-role-dev-20261218-r2-evidence.md) |
| AC-22 | 002 | keeperWithoutRoleCannotCreateViaApi | **PASS, r2**: той самий валідний payload →403; zero insert/update/stock effects. [API-докази](tr-user-role-dev-20261218-r2-evidence.md) |
| AC-23 | 003 | revocationAndRestorationControlApiCreation | **PASS, r2**: create→revoke→exact replay403 у чинній сесії→restore→create200; контрольний комірник403. [Докази](tr-user-role-dev-20261218-r2-evidence.md) |
| AC-21 | 004 | namedRoleCreatesRequestThroughUi | **PASS, r3**: sidebar→форма→реальний submit→GET, заявка ТР-0070/ID70; ізоляція. [Скріншот збереження](tr-user-role-dev-20261218-r3/13c5db17-0a10-4a7a-a677-1e7fe1819f10-attachment.png) |
| AC-22 | 005 | keeperWithoutRoleCannotOpenCreateUi | **PASS, r3**: меню приховано, прямий URL дає UI403 без активного submit; API403. [Скріншот](tr-user-role-dev-20261218-r3/6d6cf1cd-fc89-4002-ba8e-a7f60888b4e5-attachment.png) |
| AC-23 | 006 | revokedRoleCannotSubmitAlreadyOpenedForm | **PASS, r3** (також r2): відкрита форма→revoke→submit403/помилка→reload приховує меню; zero changes. [Скріншот](tr-user-role-dev-20261218-r3/f5b151af-cad7-46ca-90bb-17d5c6f69a76-attachment.png) |

## Історія прогонів та виправлені помилки тесту

| Прогін | PASS / FAIL / SKIP | Configuration failures | Висновок |
|---|---|---|---|
| r1 | 0 / 6 / 0 | 0 | Помилка helper: очікування combobox для single-location owner. Прибрано передумову; роль/ефективні права були підготовлені правильно. [Докази](tr-user-role-dev-20261218-r1-evidence.md) |
| r2 | 4 / 2 / 0 | 0 | API001…003 та UI006 пройшли. UI004: недостатнє очікування початкового redirect перед sidebar-кліком. UI005: тест чекав текст/alert замість фактичного екрана403. Обидві помилки helper виправлено, бізнес-асерти не послаблювалися. [Докази](tr-user-role-dev-20261218-r2-evidence.md) |
| r3 — цільовий UI-повтор | 3 / 0 / 0 | 0 | UI004…006 пройшли з остаточним кодом. Використано дозволений `-Dtest=TransportRequestRoleTest#...` через підтримуваний runner; результати опубліковано окремим імпортом. [Докази](tr-user-role-dev-20261218-r3-evidence.md) |

Тести не вимикалися й не переводилися в manual. Не виконували повторення незміненого продуктового збою: кожен повтор перевіряв виправлений test helper. Попередні FAIL не класифіковані як продуктові дефекти. В уточненому scope доведених дефектів продукту немає.

## Cleanup

`cleanupRoles`, class/suite teardown — PASS у всіх трьох прогонах; manifests мають `errors=[]`. Власні заявки переведено у CANCELLED; delete API немає, термінальна історія залишається. Власні залишки обнулено, ресурс і користувачі деактивовані, локації архівовані; repeated GET підтвердив `active=false`/`enabled=false`, grants користувачів відкликано. Системну роль87 й сторонні дані не змінювали. Suite artifact sweep вимкнений.

| Прогін | Локації | Користувачі | Термінальні заявки |
|---|---|---|---|
| r1 | 19423, 19424, 19425, 19426 | fcdbbc22-fb05-4cb5-bcfe-f51089cab4e9; 7ca30a94-7fec-4fbf-a3a1-06506879d18f | 66 |
| r2 | 19427, 19428, 19429, 19430 | 8a8ac9dc-06ce-42b3-9751-aca81feacb49; 3e80682c-c2fa-4971-a569-c9adbf900fa6 | 67, 68, 69 |
| r3 | 19431, 19432, 19433, 19434 | 39fd60d7-445d-4219-8773-186832f57e2f; ab263ba8-0594-49a6-95cd-3647a2a22a3b | 70 |

## Framework і регресія

Остаточний framework suite: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures0; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. [Фактичні результати](framework-results.md). Той самий compiled test class скопійовано в окремий build-каталог для паралельного локального прогону; SHA256 до/після копіювання збігаються. [Остаточні активи](asset-manifest.md).

Суміжна регресія включена у кейси: RELOCATIONS не підмінює користувацьку роль; відмова й створення не змінюють контрольних залишків/переміщень/інших заявок; відкликання блокує стару форму, повернення ролі відновлює API. Повна ERP-регресія та AC-01…20 широкої транспортної фічі не перетестовувалися. Не перевіряли альтернативні привілеї адміністратора або інших ролей; негативний актор навмисно не має іншого шляху створення. Точний SHA розгорнутого dev не визначався; робоча реалізація перевірена live API/UI.

## TCM і завершення

AC-21…23 й ті самі шість ACTIVE automated кейсів оновлено без дублів за явним уточненням користувача; збережено ID, нові посилання на код, правильний контракт користувацької ролі. Інші AC не змінювалися. Кожне виконання має окремий remoteRunId; історію не переписували. Старі прогони location-role не оцінюють поточний контракт.

| TCM | Вимоги/AC та кейси | r1 — helper error | r2 — API PASS, UI repeat needed | r3 — UI PASS |
|---|---|---|---|---|
| production | [REQ-LOG-TR](http://tcm.local/features/237); [001](http://tcm.local/test-cases/3081), [002](http://tcm.local/test-cases/3082), [003](http://tcm.local/test-cases/3083), [004](http://tcm.local/test-cases/3084), [005](http://tcm.local/test-cases/3085), [006](http://tcm.local/test-cases/3086) | [783](http://tcm.local/test-runs/783) | [784](http://tcm.local/test-runs/784) | [785](http://tcm.local/test-runs/785) |
| stage | [REQ-LOG-TR](http://localhost:18100/features/167); [001](http://localhost:18100/test-cases/2015), [002](http://localhost:18100/test-cases/2016), [003](http://localhost:18100/test-cases/2017), [004](http://localhost:18100/test-cases/2018), [005](http://localhost:18100/test-cases/2019), [006](http://localhost:18100/test-cases/2020) | [455](http://localhost:18100/test-runs/455) | [456](http://localhost:18100/test-runs/456) | [457](http://localhost:18100/test-runs/457) |

Результати та executionStatus імпортованих кейсів повторно прочитані й звірені: [production r2](production-tr-user-role-dev-20261218-r2-run-readback.md), [stage r2](stage-tr-user-role-dev-20261218-r2-run-readback.md), [production r3](production-tr-user-role-dev-20261218-r3-run-readback.md), [stage r3](stage-tr-user-role-dev-20261218-r3-run-readback.md). Фінальна звірка всіх AC/кейсів і трьох прогонів: [production](production-final-readback.md), [stage](stage-final-readback.md). У всіх записах ERP environment=dev.

Статус агента: **роботу завершено**; уточнений scope покрито, cleanup і TCM підтверджені. Статус продукту: **AC-21…23 PASS у перевірених умовах** — з названою роллю створення API/UI дозволено, без неї й після відкликання заборонено. Це не висновок про повну транспортну фічу поза поточним scope.

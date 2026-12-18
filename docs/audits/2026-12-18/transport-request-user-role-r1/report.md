# «Комірник: заявки на транспорт» — створення з роллю та відмова без неї

Статус: прогін виконується. ERP: **dev**, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не тестується.

## Уточнений контракт

Останнє явне уточнення користувача: роль називається **«Комірник: заявки на транспорт»**; з нею комірник може створити заявку, без неї — не може. Це **роль користувача**, не функція локації. Вимога має пріоритет над початковим формулюванням. Попередні висновки про відсутність нової функції локації та старий sidebar feature gate не оцінюють цей контракт; [історичний звіт](../transport-location-role-r1/report.md) позначено як замінений уточненням.

Порівнюються два комірники з однаковою роллю керівника однієї створеної локації RELOCATIONS. Лише одному призначається саме названа роль з чинного каталогу ERP; `logistics-request.create` **не видається прямим grant**. Перевіряються active grants, відсутність альтернативного прямого дозволу та ефективні права. ADMIN лише готує/прибирає власні дані та змінює роль.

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
| AC-21 | 001 | namedRoleCreatesRequestViaApi | Заплановано: призначена саме названа роль, POST200/GET/автор/маршрут/NEW; ізоляція |
| AC-22 | 002 | keeperWithoutRoleCannotCreateViaApi | Заплановано: однаковий валідний payload →403; zero insert/update/stock effects |
| AC-23 | 003 | revocationAndRestorationControlApiCreation | Заплановано: create→revoke→exact replay403→restore→create200; контрольний комірник403 |
| AC-21 | 004 | namedRoleCreatesRequestThroughUi | Заплановано: sidebar→форма→реальний submit→GET та ізоляція |
| AC-22 | 005 | keeperWithoutRoleCannotOpenCreateUi | Заплановано: меню/прямий URL недоступні, API403 |
| AC-23 | 006 | revokedRoleCannotSubmitAlreadyOpenedForm | Заплановано: реальна відкрита форма→revoke→submit403/помилка→reload; zero changes |

## Cleanup, framework і TCM

Очікують завершення прогону. Cleanup завжди виконується: власні заявки переводяться у термінальний стан (delete API немає), власні залишки обнуляються, ресурс/користувачі деактивуються, локації архівуються; повторні GET. Історія термінальних заявок зберігається за контрактом ERP.

У TCM оновлюються AC-21…23 та ті самі шість кейсів без дублів. Старі прогони залишаються історією попереднього scope; нове виконання має окремий remoteRunId. Результати нового контракту не виводяться зі старих FAIL/PASS.

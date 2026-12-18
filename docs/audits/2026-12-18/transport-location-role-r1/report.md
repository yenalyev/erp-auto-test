# Окрема роль локації «Замовлення транспорту» — dev

> **Попередній scope скасовано уточненням користувача.** Перевіряти треба роль **користувача** «Комірник: заявки на транспорт» та дозвіл створення заявки з/без неї. Цей історичний прогін перевіряв інший контракт; його FAIL щодо ролі локації **не є дефектами уточненої задачі**. Результати нижче збережені як історія, новий прогін — `../transport-request-user-role-r1/report.md`.

Статус продукту: **виявлено невідповідності; покриття часткове**. Повторний dev-прогін: **1 PASS / 2 FAIL / 3 SKIP**, configuration failures: **0**. Джерело контракту: запит користувача 18.12.2026; REQ-LOG-TR AC-21…23. Endpoint підтверджено runner-логом: https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server. Production ERP не тестувалося.

## Контракт і scope

Нова роль керує видимістю пункту «Мої заявки на транспорт» незалежно від RELOCATIONS. Чинний дозвіл `logistics-request.create` залишається передумовою. Запит не визначає нової заборони прямих API-викликів, міграції існуючих локацій, зовнішніх локацій, CREW/FLY_POINT чи режиму «Всі локації»; ці додаткові очікування не вигадуються. Перевіряються звичайні внутрішні LOCATION.

Сценарій не змінює залишки, заявки, резервування чи номери. Нового конкурентного інваріанта немає; перевірка перегонів не потрібна. Ізоляція: окремі динамічні parent/home/control і користувач із доступом до home/control; ADMIN готує та змінює лише власні дані. Cleanup завжди виконується, архівація й деактивація перевіряються повторним GET.

## Код SUT

Fetch обох Forgejo remote успішний 18.12.2026. Робочі дерева мають сторонні локальні зміни, checkout/merge не виконувалися. Код прочитано через `git show`/`git grep forgejo/develop`.

| Repo / Forgejo URL | Робоча гілка | HEAD | Отриманий і прочитаний develop |
|---|---|---|---|
| backend https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 1fa6154832c65495bfa6e598225488bc08f5fbcc |
| frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 4b2dbcc4712361db80da59e513691b5a934f024f |

Локальні develop не мають комітів поза отриманим Forgejo develop (0/485 backend, 0/587 frontend). Нова роль відсутня в обох LocationFeature; frontend sidebarItems.ts прив'язує `/logistics/my-requests` до RELOCATIONS. Це доказ стану коду, а не результат live dev.

## AC → TC → автоматизація → результат

Усі методи: `src/test/java/com/erp/tests/ui/TransportLocationRoleUiTest.java`; підтримуваний suite `transport-location-role`, також `transport-requests`, `ui`, `regression`. UI-збереження перевіряється повторним API GET, без припущення технічного enum-ключа: він читається з checkbox з погодженою назвою.

| AC | TC | Метод | Результат / доказ |
|---|---|---|---|
| AC-21 | TC-TR-ROLE-UI-001 | independentTransportRolePersists | **FAIL**: checkbox «Замовлення транспорту» відсутній. До цього API підтвердив порожній набір функцій home, незмінність control та дозволів. Save/GET/reopen саме нової ролі неможливі. [Скріншот](tr-role-dev-20261218-r2/b6b07c05-d952-4bb5-9b4d-382ec951124b-attachment.png) |
| AC-22 | TC-TR-ROLE-UI-002 | relocationsAloneDoesNotShowTransportMenu | **FAIL**: лише RELOCATIONS, але транспортний пункт видно. «Видати/Отримати» перевірено як видимий до FAIL — суміжна регресія пройшла. Reload не досягнуто. [Скріншот](tr-role-dev-20261218-r2/9427f820-4814-44f9-ac96-5c701e457baa-attachment.png) |
| AC-22 | TC-TR-ROLE-UI-003 | neitherRoleHidesBothMenus | **PASS**: за відсутності обох ролей обидва пункти приховано, також після reload; API roundtrip, sibling та дозволи незмінні. [Скріншот після reload](tr-role-dev-20261218-r2/a41a2ba3-95e2-49f9-9749-d19bf6329f68-attachment.png) |
| AC-22 | TC-TR-ROLE-UI-004 | transportAloneShowsAndOpensMyRequests | **SKIP**: залежність від TC-001, нова роль недоступна. Не перевірено transport-only й реальне відкриття журналу |
| AC-22 | TC-TR-ROLE-UI-005 | bothRolesShowIndependentMenus | **SKIP**: та сама передумова. Не перевірено співіснування двох ролей й відкриття журналу |
| AC-23 | TC-TR-ROLE-UI-006 | workspaceSwitchAndRevocationRemainIsolated | **SKIP**: та сама передумова. Не перевірено UI перемикання, revoke → reload → повторна перевірка нової ролі |

TC-004…006 залежать від TC-001: без доступної й збереженої нової ролі їхня підготовка неможлива; залежні SKIP не є PASS. Незалежні негативні сценарії виконуються навіть за FAIL TC-001.

## Докази й історія

- [Фактичні TestNG-статуси, конфігурація, API readback, manifest і cleanup](tr-role-dev-20261218-r2-evidence.md). 7 PNG зі станом ключових кроків і фінальним станом збережено поруч. Allure: `target/tr-role-dev-20261218-r2/allure-results`; TestNG: `target/tr-role-dev-20261218-r2/surefire-reports/testng-results.xml`.
- [Початкові невдалі компіляції](build-attempts.md): зайвий `@Override` у новій фікстурі виправлено; сторонній `OrderRotaTest` було виправлено іншим процесом. На цих двох спробах TestNG не виконувався.
- [Початковий live r1](tr-role-dev-20261218-r1-evidence.md): **0 PASS / 0 FAIL / 6 SKIP**, окремо **1 configuration failure** `arrangeRoles`. Помилка тестової підготовки: роль «Керівник локації» сама по собі не дає глобального `logistics-request.create`. Фікстура тепер видає його явно до входу; це не продуктовий дефект. Повторний r2 не має configuration failures. Історичні результати не переписувалися.

## Невідповідність імпруву

**Нова роль «Замовлення транспорту» відсутня; меню досі залежить від RELOCATIONS.**

Кроки: ADMIN відкриває редагування звичайної внутрішньої локації та секцію «Функції»; шукає «Замовлення транспорту». Далі залишає лише RELOCATIONS. Окремий користувач із правами на цю локацію й явним `logistics-request.create` відкриває її робочий простір.

Expected: нова роль доступна незалежно від RELOCATIONS; без неї «Мої заявки на транспорт» приховано, «Видати/Отримати» доступно за RELOCATIONS.

Actual: нової ролі немає; за однієї RELOCATIONS транспортний пункт видно. Вплив: неможливо окремо налаштувати доступність транспортного пункту та переміщень. Скріншоти TC-001/002 і API-набір `features=[RELOCATIONS]` наведено вище. Отриманий Forgejo develop підтверджує стару реалізацію. Код SUT не змінювався; зовнішні баг-тікети не створювалися.

## Cleanup

Обидва live-прогони завершили cleanup без помилок; `cleanupRoles`, class/suite teardown — PASS. Архівація перевірена повторним GET, `active=false`; користувачі — `enabled=false`, їхні grants відкликано. Залишків і заявок тести не створювали.

| Прогін | Власні локації | Власний користувач | Результат |
|---|---|---|---|
| r1 | 19292, 19293, 19294 | 48e8b2bd-9222-4d9b-ab4f-2a13221fc2e9 | Очищено, repeated GET та assertions пройшли |
| r2 | 19327, 19328, 19329 | b1f7fcb1-ced0-4288-956a-eed7cc030e57 | Очищено, repeated GET та assertions пройшли |

## TCM

Використано AI API саме `http://tcm.local` та `http://localhost:18100`, project 1, з окремими токенами. Оновлено наявний REQ-LOG-TR, додано AC-21…23 і шість ACTIVE automated UI-кейсів з посиланнями на методи; інші AC не змінювалися. Після кожного запису перевірено readback. Початкове sandbox-блокування мережі усунуто дозволеним виконанням поза sandbox.

| TCM | Вимоги/AC | Кейси TC-TR-ROLE-UI-001…006 | Початковий r1 | Повторний r2 |
|---|---|---|---|---|
| production | [REQ-LOG-TR](http://tcm.local/features/237) | [001](http://tcm.local/test-cases/3081), [002](http://tcm.local/test-cases/3082), [003](http://tcm.local/test-cases/3083), [004](http://tcm.local/test-cases/3084), [005](http://tcm.local/test-cases/3085), [006](http://tcm.local/test-cases/3086) | [772](http://tcm.local/test-runs/772) | [774](http://tcm.local/test-runs/774) |
| stage | [REQ-LOG-TR](http://localhost:18100/features/167) | [001](http://localhost:18100/test-cases/2015), [002](http://localhost:18100/test-cases/2016), [003](http://localhost:18100/test-cases/2017), [004](http://localhost:18100/test-cases/2018), [005](http://localhost:18100/test-cases/2019), [006](http://localhost:18100/test-cases/2020) | [444](http://localhost:18100/test-runs/444) | [445](http://localhost:18100/test-runs/445) |

[Production contract readback](production-contract-readback.md), [stage contract readback](stage-contract-readback.md); [production r2 run readback](production-tr-role-dev-20261218-r2-run-readback.md), [stage r2 run readback](stage-tr-role-dev-20261218-r2-run-readback.md). Environment у всіх прогонах — `dev`; фактичні executionStatus кейсів підтверджені.

Фінальне перечитування вимог, AC, шести кейсів та обох історичних прогонів: [production](production-final-readback.md), [stage](stage-final-readback.md). Документація, зв'язки й актуальні executionStatus відповідають повторному r2.

## Перевірки й завершення

Framework suite: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [Фактичні результати](framework-results.md). Використано `surefire:test` із тим самим актуальним compiled output після успішної компіляції r2, без повторної зміни тестового коду. Доданий клас зареєстрований рівно один раз у кожному з чотирьох підтримуваних suites. Повна ERP-регресія не запускалася: scope стосується локального feature gate, суміжне меню RELOCATIONS перевірене у TC-002. AC-01…20 транспортних заявок не перетестовувалися.

Статус роботи агента: **частково виконано через продуктове блокування**. Автотести, доступні перевірки, framework, докази, cleanup та синхронізацію TCM завершено. Продукт не відповідає AC-21/22; AC-23 та позитивні комбінації AC-22 заблоковані відсутністю нової ролі. Умова продовження: розгортання нової ролі й нового sidebar gate на dev; повтор suite `transport-location-role` та суміжної перевірки RELOCATIONS. Наявність автоматизації не означає повного виконання AC.

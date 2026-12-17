# Області видимості логістичних селекторів — погоджений контракт

17.12.2026, Europe/Kyiv. ERP **dev**, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

Користувач явно погодив: обидва поля «Звідки» / «Куди», а також «Що веземо» мають враховувати області видимості. Нові AC-19/20 у [REQ-LOG-TR](../../../REQ-LOG-TR.md) доповнюють початкові 18 AC; вони не змінені під фактичний глобальний довідник реалізації. Початкова діагностика й незавершений тоді контракт збережені [окремо](../transport-location-scope-r1/report.md).

## Покриття й фактичні результати

До запуску всі 12 кейсів були заплановані. Нижче — останній фактичний результат кожного кейсу, без підміни попередніх прогонів.

| AC | TC → метод | Останній результат і доказ |
|---|---|---|
| AC-19 | TC-TR-VIS-API-001 → `locationTreeHonorsRegions` | **FAIL**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-19 | TC-TR-VIS-API-002 → `locationSearchHonorsRegions` | **FAIL**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-20 | TC-TR-VIS-API-003 → `cargoSearchAndPaginationHonorResourceRegions` | **FAIL**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-20 | TC-TR-VIS-API-004 → `cargoWithoutDepartureHonorsActorScope` | **FAIL**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-20 | TC-TR-VIS-API-005 → `hiddenLocationStockCannotBeReadThroughCargoOptions` | **FAIL**, [r2, включно з відповіддю stockAmount=7](transport-request-visibility-dev-r2/results.md) |
| AC-20 | TC-TR-VIS-API-006 → `revokedResourceDisappearsOnRepeatedSearch` | **FAIL**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-19/20 | TC-TR-VIS-API-007 → `selectorReadsDoNotChangeRequestsOrInventory` | **PASS**, [r3](transport-request-visibility-dev-r3/results.md) |
| AC-19/20 | TC-TR-VIS-API-008 → `fullAccessAndAdminRetainEligibleOptions` | **PASS**, [r2](transport-request-visibility-dev-r2/results.md) |
| AC-19 | TC-TR-VIS-UI-001 → `fromPickerHidesOutsideRegionLocation` | **FAIL**, [r2: UI](transport-request-visibility-dev-r2/screenshots.md) |
| AC-19 | TC-TR-VIS-UI-002 → `toPickerHidesOutsideRegionLocation` | **FAIL**, [r2: UI](transport-request-visibility-dev-r2/screenshots.md) |
| AC-20 | TC-TR-VIS-UI-003 → `cargoPickerHidesOutsideRegionResource` | **FAIL**, [r3: UI](transport-request-visibility-dev-r3/screenshots.md) |
| AC-20 | TC-TR-VIS-UI-004 → `cargoPickerRefreshesAfterResourceRevocation` | **FAIL**, [r3: UI](transport-request-visibility-dev-r3/screenshots.md) |

Класи: [API](../../../../src/test/java/com/erp/tests/functional/logistics/TransportRequestVisibilityApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/TransportRequestVisibilityUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/TransportRequestVisibilityFixture.java). Підтримуваний suite `transport-request-visibility`, також зареєстровані у `transport-requests`, `regression`, UI у `ui`.

Власні REGIONS/FULL_ACCESS локації, parent, видима/прихована/зовнішня локації, 3 ресурси та 2 регіони створюються ADMIN. Рольові сесії — окремі нові власники лише цих локацій. Звичайні контекстні селектори служать контролем передумов. Початкові залишки лише у своїх home/hidden локаціях, перевіряються на незмінність і прибираються після класу. Cleanup alwaysRun архівує локації, деактивує користувачів/ресурси, видаляє регіони, підтверджує повторними GET. Фінальні runnable тести лише читають селектори та не подають заявок.

Обґрунтування concurrency scope: фільтрація/пошук і перевірка доступу не змінюють лічильники, резервування або залишки. Послідовна перевірка відкликання використовує точний повтор запиту. Конкурентні номер/редагування заявок залишаються у чинних тестах транспортних заявок; нової гонки для фільтрації не додається.

## Актуальність SUT

Forgejo backend: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, HEAD дерева `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`. Fetch успішний: прочитано `forgejo/develop=6a785ab31568c4b8fb0a4081110b111df5ad8d89`; develop відстає 481 коміт без власних. Перший fetch очікував інтерактивний credential flow і був перерваний; повтор із забороненим інтерактивним prompt завершився успішно.

Forgejo frontend: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, HEAD дерева `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`. Fetch успішний: прочитано `forgejo/develop=9d874665e0a4b8e94772c77afc23516eb4c6b556`; develop відстає 583 коміти без власних.

Обидва checkout лишились на `codex/planerka` зі сторонніми незбереженими змінами (102/78 статусних записів відповідно), тому checkout/merge не виконувались. Читались отримані refs через git show/grep. Між попередніми refs і новими логістичний код не змінився. Реальну поведінку розгортання підтверджують тільки результати dev-прогону нижче.

Причина в коді: `LogisticsLocationRepository` відбирає лише active/kind/name; tree формує бізнес-групи без actor-region фільтра. `LogisticsCargoOptionService` з'єднує stock та решту активного довідника; `findOutOfStock` не має resource-region фільтра. Без storageId використовується NO_STORAGE, що зберігає увесь довідник. UI `CargoNameField` відправляє storageId/q/page/size, PlacePicker фільтрує спільне дерево за назвою. Операційні права POST та read visibility відокремлені в чинному REQ-REGION; нові AC не вводять непогодженої заборони подання ID.

## Виконання

Початкова компіляція r1 виявила зайву `@Override` на методі fixture, який не оголошений у BaseFixture. Власну помилку виправлено; ERP тести в r1 не виконувались, TCM прогін для компіляції не створюється.

R2: з 11 релевантних поточних кейсів **1 PASS / 10 FAIL / 0 SKIP**. Серед FAIL — 8 підтверджених продуктових перевірок і 2 помилки UI helper: відкладене повернення фокуса Radix після закриття селектора скасовувало debounced cargo lookup. Helper виправлено очікуванням закриття popover і явним фокусом input; assertions видимості не послаблено. У r3 повторено лише ці два UI сценарії та змінений API-007: **1 PASS / 2 FAIL / 0 SKIP**. Обидва UI FAIL тепер на погоджених assertions: прихована entity-option має count=1 замість 0; відкликаний ресурс залишається у варіантах.

Сирий r2 TestNG містить також один прототип перевірки заборони POST (разом 12 методів, 1 PASS / 11 FAIL). Він помилково розширював очікування видимості на операційні права подання ID. Після звірки з розділом 6 REQ-REGION прототип замінено перевіркою ізоляції читання, непогоджені формулювання вилучено з нових AC/кейсу; його результат не публікувався як продуктовий FAIL або поточний TC. Збережений у `excludedPrototypeResults` локальних доказів. Створені ним чотири власні заявки 55…58 у cleanup переведено в CANCELLED з повторним GET; історія лишилася.

Останні результати всіх 12 кейсів: **2 PASS / 10 FAIL / 0 SKIP**. Це підсумок останніх результатів окремих виконань, не синтетичний TestNG/TCM run. **AC-19 і AC-20 не виконуються продуктом.** Позитивна суміжна регресія FULL_ACCESS/ADMIN та ізоляція читання проходять. Configuration failures в обох dev-прогонах — **0**.

Framework після фінальних змін: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [TestNG XML](../../../../target/transport-request-visibility-framework-r1/surefire-reports/testng-results.xml), [Maven log](../../../../target/transport-request-visibility-framework-r1/maven.log). Повна компіляція фінального main/test коду успішна у r3; framework запущено підтримуваним suite через surefire:test на цих скомпільованих класах. `git diff --check` для змінених tracked файлів успішний; Python скрипти перевірені `py_compile`.

Cleanup усіх чотирьох class-fixture виконань r2/r3 підтверджено: **24 локації archived (GET active=false), 12 ресурсів inactive (GET), 8 регіонів видалені (GET 404), 8 користувачів disabled (GET)**; власні контрольні запаси обнулено. До очищення перевірено незмінність початкових scoped запасів. В усіх чотирьох cleanup records `errors=[]`; незакритих активних власних заявок немає. Фінальні тести r3 не створювали заявок. Дані інших користувачів не змінювали.

Неперевірені частини: аліаси REGIONS-регіонів, багатолокаційний користувач, зміна workspace у відкритій формі, відкликання локацій та нескінченне прокручування UI. Нові тести перевіряють незалежні API-сторінки й UI-пошук; повну регресію всієї ERP та початкові AC-01…18 не перезапускали для цього scope. Продуктовий код не змінювався. Статус роботи агента: **виконано погоджений scope, виявлено дефект**; стан продукту: **FAIL нових AC-19/20**.

## Докази дефекту

- [«Звідки»: прихована локація у списку](transport-request-visibility-dev-r2/104385cb-2ab9-4b4e-8358-e63e8a6fef62-attachment.png).
- [«Куди»: прихована локація у списку](transport-request-visibility-dev-r2/20d255f9-a0a4-4737-ab77-111315db50b8-attachment.png).
- [«Що веземо»: прихований ресурс](transport-request-visibility-dev-r3/5ef1ff0a-8e9d-4872-95fd-dc945a129772-attachment.png).
- [Відкликаний ресурс після reload і повторного пошуку](transport-request-visibility-dev-r3/efbcc339-cc23-456c-aa35-eb2c2a1fa9ae-attachment.png).
- [API-відповіді та cleanup r2](transport-request-visibility-dev-r2/results.md): API-005 повернув `resourceId=18720`, `stockAmount=7` зі сторонньої тестової локації 18635; звичайний selector ці сутності приховував.
- [Assertions і cleanup r3](transport-request-visibility-dev-r3/results.md).

## TCM

Конектори залишаються налаштованими на застарілі `http://tcm.lab` та `http://localhost:8100`; використано прямі AI API чинних `http://tcm.local` і `http://localhost:18100`, project 1. Оновлено документацію, додано AC-19/20 до існуючого REQ-LOG-TR, збережено початкові 18 AC. Додано 12 ACTIVE автоматизованих кейсів із Java-методами та підтримуваними suites, без дублювання й видалення старих кейсів.

| Середовище TCM | Вимога та 20 AC | Прогони dev | Підтвердження запису |
|---|---|---|---|
| Production | [REQ-LOG-TR 237](http://tcm.local/features/237) | [r2 / 730](http://tcm.local/test-runs/730), [r3 / 731](http://tcm.local/test-runs/731) | [AC/кейси](production-cases-readback.md), [r2](production-transport-request-visibility-dev-r2-run-readback.md), [r3](production-transport-request-visibility-dev-r3-run-readback.md), [кінцевий readback](production-final-readback.md) |
| Stage | [REQ-LOG-TR 167](http://localhost:18100/features/167) | [r2 / 402](http://localhost:18100/test-runs/402), [r3 / 403](http://localhost:18100/test-runs/403) | [AC/кейси](stage-cases-readback.md), [r2](stage-transport-request-visibility-dev-r2-run-readback.md), [r3](stage-transport-request-visibility-dev-r3-run-readback.md), [кінцевий readback](stage-final-readback.md) |

| TC | Production | Stage |
|---|---|---|
| TC-TR-VIS-API-001 | [3014](http://tcm.local/test-cases/3014) | [1948](http://localhost:18100/test-cases/1948) |
| TC-TR-VIS-API-002 | [3015](http://tcm.local/test-cases/3015) | [1949](http://localhost:18100/test-cases/1949) |
| TC-TR-VIS-API-003 | [3016](http://tcm.local/test-cases/3016) | [1950](http://localhost:18100/test-cases/1950) |
| TC-TR-VIS-API-004 | [3017](http://tcm.local/test-cases/3017) | [1951](http://localhost:18100/test-cases/1951) |
| TC-TR-VIS-API-005 | [3018](http://tcm.local/test-cases/3018) | [1952](http://localhost:18100/test-cases/1952) |
| TC-TR-VIS-API-006 | [3019](http://tcm.local/test-cases/3019) | [1953](http://localhost:18100/test-cases/1953) |
| TC-TR-VIS-API-007 | [3020](http://tcm.local/test-cases/3020) | [1954](http://localhost:18100/test-cases/1954) |
| TC-TR-VIS-API-008 | [3021](http://tcm.local/test-cases/3021) | [1955](http://localhost:18100/test-cases/1955) |
| TC-TR-VIS-UI-001 | [3022](http://tcm.local/test-cases/3022) | [1956](http://localhost:18100/test-cases/1956) |
| TC-TR-VIS-UI-002 | [3023](http://tcm.local/test-cases/3023) | [1957](http://localhost:18100/test-cases/1957) |
| TC-TR-VIS-UI-003 | [3024](http://tcm.local/test-cases/3024) | [1958](http://localhost:18100/test-cases/1958) |
| TC-TR-VIS-UI-004 | [3025](http://tcm.local/test-cases/3025) | [1959](http://localhost:18100/test-cases/1959) |

Результати r2 зберігають два UI збої як TEST ERROR у причинах FAIL; r3 є окремим ретестом після виправлення helper. Історичні прогони не переписано. Фінальна перевірка звіряє документацію, незмінні AC, 12 automation=true кейсів, методи та останні executionStatus (2 PASS / 10 FAIL) у кожному TCM.

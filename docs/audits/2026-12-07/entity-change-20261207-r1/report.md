# Запити на створення та редагування — ERP dev

> **Уточнення після прогону, 07.12.2026.** Користувач погодив описану поведінку
> CREATE/UPDATE як норму. Дві наведені нижче розбіжності більше не є дефектами
> за [чинною редакцією вимоги](../../../REQ-ENTITY-CHANGE.md).
> Цей звіт зберігає результати й оцінку за попереднім контрактом; FAIL не
> переписано на PASS, нового прогону не було. [Рішення та наслідки для кейсів](../entity-change-contract-accepted/decision.md).

Збережено [редакцію контракту до цього уточнення](../entity-change-contract-accepted/contract-before.md),
за якою оцінювалися наведені нижче результати.

Дата: **07.12.2026, Europe/Kyiv**. Робота агента: **частково виконано**.
Історична оцінка продукту за контрактом на момент прогону: **два дефекти**;
після наведеного вище погодження ця кваліфікація для них знята.
Маршрути погодження, призначення відповідальних і сповіщення залишаються неперевіреними.

## Фактичні результати

Останнє виконання кожного методу з кожним набором параметрів: **24 PASS / 6 FAIL / 0 SKIP**,
30 виконань, 25 унікальних TC. Це зведення трьох збережених прогонів, а не окремий новий прогін.
[TC → метод → параметри → останній результат → доказ](latest-results.md).

- Основний `entity-change-dev-20261207-r2`: **20 PASS / 10 FAIL / 0 SKIP**, configuration failures **0**, cleanup **30 PASS**. Шість FAIL — продукт; чотири — помилка нового fixture (неканонічні permission keys), виправлена й перевірена окремо. [Результати](main/actual-results.md), [TestNG](main/testng-results.xml), [HTTP і 76 UI-скріншотів](main/evidence-index.md).
- Рольовий ретест `entity-change-reader-dev-20261207-r1`: **2 PASS / 2 FAIL / 0 SKIP**, configuration failures **0**, cleanup **4 PASS**. Ресурси LOCATION/SUBTREE PASS. Техкарти впали через помилку порівняння actor-specific `canDecide`: у адміністратора true, у читача має бути false. Це помилка тесту, не дефект продукту. [Результати й історія](reader-r1/actual-results.md), [HTTP](reader-r1/evidence-index.md).
- Остаточний ретест техкарт `entity-change-tech-map-reader-dev-20261207-r1`: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**, cleanup **2 PASS**. Очікується саме `canDecide=false`, усі інші поля відповіді збігаються; після заборонених рішень обидва повні адміністративні snapshot незмінні. [Результати](tech-map-reader-r1/actual-results.md), [TestNG](tech-map-reader-r1/testng-results.xml), [HTTP](tech-map-reader-r1/evidence-index.md).
- Framework після останньої зміни: **191 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`. [Результат](framework-final/results.md), [TestNG](framework-final/testng-results.xml).
- Початковий sandbox-запуск: **0 PASS / 0 FAIL / 26 SKIP**, 26 configuration failures через `net::ERR_NAME_NOT_RESOLVED`. Це інфраструктурне блокування, не перевірена поведінка ERP. Поза sandbox DNS і неавторизований `/users/me` перевірено; dev повернув 401. [Історія](sandbox-attempt/actual-results.md). Початковий framework-процес теж блокувався на loopback; його зупинено, підтверджений результат — лише наведений вище фінальний suite.

TCM згортає DataProvider-виконання за TC до найгіршого статусу. Тому основний TCM-прогін має 25 кейсів: 17 PASS / 8 FAIL; зведення останніх результатів — 19 PASS / 6 FAIL для 25 TC.

ERP frontend: `https://dev.cukerochka.sbs`; backend: `https://dev.cukerochka.sbs/server`.
Авторизація — browser session через Playwright/Keycloak. Production ERP не тестувалася.

## Історична розбіжність 1: новий об’єкт відсутній до погодження

**Кроки:** ADMIN створює власні динамічні локації й контрольні об’єкти; подає валідний CREATE ресурсу або техкарти; перечитує NEW-запит; шукає запропоновану унікальну назву прямим GET каталогу. У парному сценарії відхиляє запит з причиною.

**Expected, AC-01 до нового погодження 07.12.2026:** новий об’єкт уже існує у стані «Не затверджено» та не доступний для операцій. Відмова видаляє цей об’єкт.

**Actual:** пошук каталогу до рішення повертає **0** об’єктів для обох типів; request entity ID відсутній. Після відмови запит REJECTED і причина збережена, але видалення попередньо створеного об’єкта підтвердити неможливо — його не було. Погодження CREATE створює доступний об’єкт (два позитивні PASS).

**Вплив:** життєвий цикл «існує, але не затверджено» не відповідає вимозі. Чотири FAIL `TC-ECR-RES/TM-001,002` описують один дефект для двох типів сутності. Недоступність саме існуючого нового об’єкта і його третій стан не перевірені через ранній FAIL на відсутності об’єкта.

Докази: відповідні розділи [HTTP-індексу](main/evidence-index.md) та [точні asserts](main/actual-results.md).

## Історична розбіжність 2: чинний об’єкт доступний під час редагування

**Кроки:** створити активний об’єкт і контрольного сусіда; подати UPDATE з новою назвою й причиною; перечитати запит/каталог і запитати доступний вибір для власної локації.

**Expected, AC-02 до нового погодження 07.12.2026:** чинні дані збережені, але об’єкт повністю недоступний для операцій до рішення, включно з попередньою версією.

**Actual:** snapshot, proposal та сусіди збережені, однак ресурс **17346** залишається в autocomplete разом із контролем **17347**; техкарта **6001** залишається в активному списку разом із контролем **6002**. `TC-ECR-RES-004` і `TC-ECR-TM-004` FAIL.

**Вплив:** користувач може вибрати об’єкт із незавершеним редагуванням. Доказ стосується доступного вибору; виконання фактичної складської/виробничої операції з ним у цьому прогоні не перевірялося.

Докази: [HTTP-індекс](main/evidence-index.md), [TestNG](main/testng-results.xml).

## Покриття та невиконані частини

Повна звірка всіх AC із TC, методами, результатами та межами: [coverage.md](coverage.md).

- AC-01,02 — підтверджені розбіжності. AC-03,04,10 — PASS у наведених у coverage межах; це не повна перевірка всіх структурних полів, фото й усіх конкурентних варіантів.
- AC-05 — anonymous та LOCATION/SUBTREE ізоляція PASS; призначення відповідальних і адресати сповіщень не перевірені.
- AC-06…09 — не виконані. В отриманих свіжих Forgejo refs не знайдено API/UI конфігурації списку погоджувачів і режимів АБО/І/порядок для ресурсів/техкарт. Це не доказ відсутності екрана на розгорнутому dev. Endpoint не вигадувався; п’ять `TC-ECR-ROUTE-001…005` залишені DRAFT із планом Java-автоматизації, без automation links. Це незавершена частина scope.
- AC-11 — суміжна регресія клікабельних рядків: шість UI-виконань PASS.
- Не погоджені очікування для початково архівного об’єкта, зміни маршруту відкритого запиту й самопогодження не вигадувалися. Не виконано порівняння всіх структурних змін рецепта/фото, конкурентні різні відкриті запити та пряму операцію з pending-об’єктом.

Для продовження AC-06…09 та відповідальних/сповіщень потрібен доступний контракт і реалізація адміністративного налаштування маршрутів на dev.

## Що змінено та як перевірено

- Розширено [EntityChangeRequestApiTest](../../../../src/test/java/com/erp/tests/functional/change_request/EntityChangeRequestApiTest.java): null-причина відмови і незмінний snapshot; два TC для LOCATION/SUBTREE, кожен з двома виконаннями, власними й чужими запитами, змішаним списком та забороненими рішеннями.
- [Fixture](../../../../src/main/java/com/erp/fixtures/EntityChangeRequestFixture.java) створює окремих акторів з canonical `resource.suggest` / `tech-map.suggest`, перевіряє відсутність прав рішення, деактивує їх із повторним GET. Жодних фіксованих ID локацій.
- Виконано наявні [UI comparison/decision тести](../../../../src/test/java/com/erp/tests/ui/EntityChangeRequestUiTest.java) та [регресію рядків](../../../../src/test/java/com/erp/tests/ui/ResourceRequestRowUiTest.java). Скріншот порівняння ресурсу додатково оглянуто.
- Підтримано [REQ/AC](../../../REQ-ENTITY-CHANGE.md), [TCM sync](../../../../scripts/sync_tcm_entity_change.py) та додано [збір/публікацію реальних результатів](../../../../scripts/report_entity_change_run.py) з незмінним remoteRunId для повторної синхронізації.
- Використано підтримуваний `entity-change-requests` suite; нові методи належать класу, вже зареєстрованому в `regression.xml`. Рольовий ретест виконано через групу цього suite, останній вузький ретест — `-Dtest=EntityChangeRequestApiTest#techMapScopedReaderCannotDecide`. Його результати опубліковано окремим importer з readback.
- Java 21; `use.database=false`, `ssh.enabled=false`, suite sweep і автоматичні TCM/Sheets listeners вимкнено. Tracked cleanup виконано. Python-скрипти пройшли `py_compile`, власні зміни — `git diff --check`.
- Суміжна регресія: каталожний CRUD, unit/category/recipe, динамічні локації, права читання, ізоляція, terminal replay і UI-рядки. Повна ERP-регресія не запускалася.

## Cleanup

Основний прогін: **30 cleanup PASS**; рольові ретести: **4 + 2 cleanup PASS**.
Нові користувачі деактивовані й перевірені GET. Відкриті власні запити скасовані з CANCELLED readback; ресурси деактивовані, карти та їхні версії прибрані з активного вибору; батьківські й дочірні локації архівовані та повторно прочитані. Історія APPLIED/REJECTED залишається за контрактом API. Сторонні дані не видалялися. Початкова DNS-спроба не змогла створити дані.

## Ревізії та TCM

[Повний provenance](source-revisions.md): backend Forgejo `develop` **d500957702f88c62ecb43fce12e7dceef644abf3** отримано успішним повторним fetch; frontend **658effdd16db28326e32baab9ef20daf4eaa6ac1**. Dirty checkout `codex/planerka` не перемикався; читання — через refs. Код продукту не редагувався. SHA refs не є підтвердженням версії розгорнутого dev.

В обох TCM синхронізовано 11 AC та 30 кейсів: 25 ACTIVE автоматизованих, 5 DRAFT маршрутів. У stage вимоги й кейсів фічі спочатку не було — їх створено після пошуку без дублів. Production історія збережена.

- Production: [вимога та кейси, feature 196](http://tcm.local/projects/1?feature=196); [основний прогін 491](http://tcm.local/test-runs/491), [рольовий 492](http://tcm.local/test-runs/492), [остаточний tech-map 493](http://tcm.local/test-runs/493), [початкова DNS-спроба 490](http://tcm.local/test-runs/490).
- Stage: [вимога та кейси, feature 140](http://localhost:18100/projects/1?feature=140); [основний прогін 186](http://localhost:18100/test-runs/186), [рольовий 187](http://localhost:18100/test-runs/187), [остаточний tech-map 188](http://localhost:18100/test-runs/188), [початкова DNS-спроба 185](http://localhost:18100/test-runs/185).
- Readback кожного виконання: [main prod](main/production-run-readback.md), [main stage](main/stage-run-readback.md), [reader prod](reader-r1/production-run-readback.md), [reader stage](reader-r1/stage-run-readback.md), [tech-map prod](tech-map-reader-r1/production-run-readback.md), [tech-map stage](tech-map-reader-r1/stage-run-readback.md).
- [Фінальна звірка обох середовищ](tcm-final-summary.md), [production: усі визначення й статуси](production-final-verification.md), [stage: усі визначення й статуси](stage-final-verification.md).

Фактичні MCP endpoints застарілі, тому використано точні погоджені API адреси. Збереження всіх прогонів і останніх статусів кейсів підтверджено повторним AI GET. Токени та облікові дані у звіт не додавалися.

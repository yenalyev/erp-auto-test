# «Особисте» у джерелах постачання — dev

Run scope: `personal-provider-r1`, 2026-12-16, Europe/Kyiv.
Статус роботи агента: завершено перевірку й повтор зі стандартним POM.
**Актуальний результат після повтору: 6 PASS / 1 FAIL / 0 SKIP** —
виявлено HTTP 500 при конфлікті ручного номера. Компіляція всіх класів,
framework (193 PASS) і dashboard-метод (1 PASS) пройшли без виключень.
[Повторна перевірка, дефект, cleanup та нові TCM-прогони](standard-recheck.md).
Нижче збережено історію первісного прогону: 7 PASS / 0 FAIL / 0 SKIP.

## Контракт і середовище

[REQ-EQU-PERSONAL](../../../REQ-EQU-PERSONAL.md) походить із запиту користувача:
«Додати новий бейдж в Джерело постачання при отриманні майна кнопку Особисте».
Основний scope — UI-кнопка та збереження вибору; суміжний — комплекти,
обов'язковість, атомарність, права локацій та конкурентні номери.

Перевірена конфігурація: frontend `https://dev.cukerochka.sbs`, backend
`https://dev.cukerochka.sbs/server`. Production ERP не використовується.
JDBC/SSH і suite artifact sweep вимкнені; fixture cleanup увімкнений.
Listener-публікація вимкнена для контрольованого імпорту фактичних результатів
в обидва TCM. Облікові дані беруться з наявної конфігурації, не копіюються.

## Актуальність SUT

| SUT | Forgejo URL | Checkout branch / HEAD | Fetch / received develop SHA | Прочитана ревізія |
|---|---|---|---|---|
| Backend | [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | PASS / `3a7351663a3a5d83e8066a1ad18fc08bbe2e0176` | `forgejo/develop` = received SHA |
| Frontend | [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | PASS / `7dcd16e0fed1d145671253ff2188378ebc8f2cf5` | `forgejo/develop` = received SHA |

Обидва checkout мають численні сторонні зміни. Перемикання й merge не
виконувались; локальна develop не має власних комітів поза отриманою:
backend `0/470`, frontend `0/574` (left/right). Початковий sandbox fetch
не мав права записати FETCH_HEAD; погоджений процедурою fetch поза sandbox
успішний. Remotes обрані за точними Forgejo URL; GitLab origin не використано.
SUT не редагувався. Розгортання визначається лише результатами dev, не кодом.

Прочитано через `git show` / `git grep forgejo/develop`:

- Backend `entity/EquipmentProvider.java`: `PERSONAL`; `equipment.properties`:
  `equipment.provider.PERSONAL=Особисте`; `EquipmentValidator` і
  `EquipmentReceiptValidator` залишають обов'язковий provider.
- Frontend `types/api.ts`: PERSONAL → «Особисте»; `ProviderPicker.tsx`:
  кнопка `role=radio`, стан `aria-checked`, цикл чинних джерел.
- `useEquipmentCreate.ts`, приблизно рядки 902–929: реальний multipart
  `request` на receipts, `items[].provider` і `kits[].provider`.
- `help/equipment.ts`: джерело позиції комплекту спільне для kit і частин.

## Покриття AC

До запуску всі нижченаведені перевірки були заплановані. Фактичні результати
звірені з TestNG, Allure та повторними GET; [докази кожного TC і скріншоти](personal-provider-dev-r1-evidence.md).

| AC | TC → метод | Фактичний результат і доказ |
|---|---|---|
| AC-01 | TC-EQU-PERSONAL-UI-001 → selectsPersonalIndependentlyAndPersistsAfterReload | PASS: чинні кнопки, Особисте → МОУ → Особисте, один активний вибір; друга позиція незалежна; PNG |
| AC-02 | TC-EQU-PERSONAL-API-001 → personalAndExistingSourcePersistIndependently; UI-001 | PASS: API count=2 PERSONAL + count=1 GOVERNMENT; UI submit двох позицій, GET і картка після reload; контроль незмінний |
| AC-03 | TC-EQU-PERSONAL-UI-002 → receivesPersonalKitAndAllParts | PASS: UI submit, GET комплекту та трьох складових = PERSONAL, правильні kitId/location та унікальні номери; PNG |
| AC-04 | API-002 → missingOrUnknownSourceRejectsWholeReceipt (2 rows); API-003 → personalDoesNotBypassLocationPermissions; UI-001 | PASS: invalid rows 400 без нових одиниць; scoped owner не отримує у чужу локацію; без джерела UI save disabled |
| AC-05 | API-004 → concurrentPersonalReceiptsKeepUniqueNumbers | PASS: авто — 2 успіхи, ручний конфлікт — 1 успіх і 400/409; точні кількості, без дублів; HTTP overlap 332.8342 / 481.2334 ms |

Усі TC мають префікс `TC-EQU-PERSONAL-`. API-клас:
[PersonalProviderApiTest](../../../../src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java);
UI-клас: [PersonalProviderUiTest](../../../../src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java).
Підтримуваний suite: `equipment-provider`; класи зареєстровані в regression,
UI також у ui suite. Попереднього кейса PERSONAL у TCM не знайдено.

## Виконання та обмеження збірки

Початкова стандартна збірка `personal-provider-framework-r1` зупинилася
на трьох compile errors у сторонньому незавершеному
`EquipmentServiceRequestApiTest.java` (228, 234, 238): відсутні
`SERVICE_EQUIPMENT_OVERVIEW` / `SERVICE_EQUIPMENT_ASSETS`.
Це не результат ERP-тестів і не продуктовий FAIL цієї фічі.

Для незалежного прогону тимчасовий build POM виключає лише цей сторонній
Java-клас із testCompile. Основний pom, його код і suite registration не
змінюються. Решта main/test source, framework і тести фічі компілюються.
На час первісного прогону стандартна збірка була заблокована цим класом.
Після появи обох endpoint-констант повторна стандартна збірка всіх 524
test-класів успішна; виключення більше не потрібне — [доказ](standard-framework-evidence.md).

- `personal-provider-framework-r2`: **193 PASS / 0 FAIL / 0 SKIP**,
  configuration failures/skips = 0; `RegressionSuiteCompletenessTest` PASS.
  [Фактичні результати framework](framework-evidence.md).
- `personal-provider-dev-r1`: **7 PASS / 0 FAIL / 0 SKIP**, configuration
  failures/skips = 0. Це шість TC: API-002 має два DataProvider-виконання.
  [Докази](personal-provider-dev-r1-evidence.md).
- ERP suite запущено з підтримуваного `equipment-provider.xml` через
  `mvn -o -f target-personal-provider.pom.xml surefire:test -Denv=dev -Dsuite=equipment-provider`
  після успішної компіляції. Runtime URLs збігаються з dev-конфігурацією.
  Зібрані класи під час прогону не змінювались.
- Суміжна регресія: старі кнопки та МОУ в змішаному отриманні, count > 1,
  комплекти, обов'язковість, атомарність, location scope, авто/ручні номери.
  Повна ERP-регресія, production ERP, експорт, фільтри та редагування джерела
  не запускались: вони поза запитом про кнопку при отриманні.

## Cleanup

**7/7 cleanup fixtures PASS**, configuration failures = 0. Власні отримання
й одиниці видалені (GET одиниць 404), моделі/шаблон архівовані, ресурси
деактивовані; scoped actor disabled. **28 власних локацій** архівовані з
повторними GET `active=false`: 21 catalog location і 7 service locations.
Дані поза fixture не прибирались; загальний sweep вимкнено.
[Докази cleanup та перекриття HTTP](cleanup-concurrency.md).

Фактичний overlap HTTP не доводить перекриття транзакцій БД. У первісному
прогоні FAIL не було; у повторі AC-05 має FAIL через 500. Актуальні результати
й межі виконаних assertions наведені в [окремому повторному звіті](standard-recheck.md).

## TCM

Фактичні MCP endpoints у config — застарілі `tcm.lab` / порт 8100; тому
використано AI API `http://tcm.local` і `http://localhost:18100`, project 1.
Початковий доступ у sandbox був заблокований мережею; поза sandbox обидва
endpoint доступні. Вимоги, п'ять AC та шість виконуваних TC записані та
повторно прочитані з перевіркою текстів, зв'язків і automation IDs:

- [Production definitions readback](tcm-production-definitions.md), feature DB ID 231.
- [Stage definitions readback](tcm-stage-definitions.md), feature DB ID 161.

Вимоги: [production №231](http://tcm.local/features/231),
[stage №161](http://localhost:18100/features/161).

| TC | Production | Stage |
|---|---|---|
| API-001 | [2918](http://tcm.local/test-cases/2918) | [1852](http://localhost:18100/test-cases/1852) |
| API-002 | [2919](http://tcm.local/test-cases/2919) | [1853](http://localhost:18100/test-cases/1853) |
| API-003 | [2920](http://tcm.local/test-cases/2920) | [1854](http://localhost:18100/test-cases/1854) |
| API-004 | [2921](http://tcm.local/test-cases/2921) | [1855](http://localhost:18100/test-cases/1855) |
| UI-001 | [2922](http://tcm.local/test-cases/2922) | [1856](http://localhost:18100/test-cases/1856) |
| UI-002 | [2923](http://tcm.local/test-cases/2923) | [1857](http://localhost:18100/test-cases/1857) |

Новий dev-прогін збережено в [production №680](http://tcm.local/test-runs/680)
та [stage №346](http://localhost:18100/test-runs/346): **6 PASS кейсів**;
два DataProvider rows API-002 агреговані в один PASS після перевірки обох
фактичних PASS. Історичні прогони не змінені. Readback результатів, зв'язків,
`environment=dev` і executionStatus усіх кейсів підтверджений:

- [Production run readback](personal-provider-dev-r1-20261216-tcm-production-run.md).
- [Stage run readback](personal-provider-dev-r1-20261216-tcm-stage-run.md).

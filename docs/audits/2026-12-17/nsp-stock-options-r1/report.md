# Несерійне виробництво: ненульові залишки — dev, 17.12.2026, r1

Створення працює за вимогою: нульові залишки приховані, додатні й дробові
доступні лише в поточній локації. Виявлено суміжну регресію редагування:
раніше витрачена сировина з поточним залишком 0 показана порожнім полем.

Фактичний результат feature suite: **4 PASS / 1 FAIL / 0 SKIP**,
configuration failures **0**. `framework`: **193 PASS / 0 FAIL / 0 SKIP**,
зокрема `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`.
Робота агента: **завершено з виявленим дефектом**; перевірки, докази, cleanup та синхронізація обох TCM підтверджені.
Стан продукту: основні AC створення PASS, суміжна регресія FAIL.

## Середовище і джерела

Фактично використані endpoint-и, підтверджені логом прогону:
frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
ERP production не тестувався. Роль ADMIN; динамічні власні локації й ресурси.
[Погоджений контракт і план](../../../../docs/REQ-NSP-STOCK-OPTIONS.md).
Наявні TCM-вимоги/кейси знайдено до синхронізації; нова дочірня
`REQ-NSP-STOCK-OPTIONS` зберігає батьківську `REQ-NON-SER-MAN` без переписування
її історичних критеріїв. Поточну вимогу також знайдено в backend-коміті CPMA-6666.

| SUT | Forgejo URL | Робоча гілка / HEAD | Отриманий develop і фактично прочитаний SHA |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 9340d4c783f4ff825eff8cbeebcd7ac3e07c5d93 |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | b229a255c44298090114f542ba5382248e091e26 |

Обидва `git fetch forgejo` успішні після запуску з дозволеним доступом поза
workspace. Робочі дерева мають локальні зміни, тому checkout/merge не виконувались;
код прочитано через `git show`/`git grep forgejo/develop`. Локальні develop:
backend `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`,
frontend `3d7bbc089eb320b8918e7a43f79492023f13a836`;
в обох `forgejo/develop..develop` — 0 локальних комітів.
Свіжість прочитаних remote-tracking ревізій підтверджена fetch;
відповідність розгортання конкретному SHA не заявляється.
[Витяги коду з номерами рядків](source-evidence.md).

Backend `InventoryController#getStorageItems` повертає лише amount>0;
frontend використовує `/storages/{id}/storage-item` для створення і редагування.
Фільтр сам не змінює баланс, резерви чи номери: окрема конкурентна перевірка
не потрібна для інваріанта відбору. Зміна запасу з повторним відкриттям перевірена.
Live-refresh відкритого списку, негативні невалідні запаси, повна RBAC-матриця
та повна ERP-регресія поза scope; нові права/операції запису фіча не додає.
Роль owner окремо в цьому прогоні не перевірялася.

## AC → TC → метод → результат

До запуску всі наведені сценарії були заплановані у вимозі й виконуваному suite.
Нижче фактичні результати; [докази, Allure results і скріншоти](evidence.md),
[TestNG feature results](surefire/testng-results.xml).

| AC | TC | Автотест / метод | Результат і доказ |
|---|---|---|---|
| AC-01,02: локальні додатні та дробові залишки | TC-NSP-STOCK-API-001 | NonSeriesStockOptionsApiTest#formSourceKeepsExactLocalQuantitiesAndIsolation | PASS: 3/0.25, контроль 7/5, порожня локація, унікальні ID, незмінність запасів. API-контроль не замінює UI-відсів нуля. |
| AC-01,02: повний список і пошук | TC-NSP-STOCK-UI-001 | NonSeriesStockOptionsUiTest#listsOnlyNonZeroLocalStockIncludingFractions | PASS: рівно 2 додатні ресурси; нульовий, лише іншої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні. |
| AC-03: зміна залишку | TC-NSP-STOCK-UI-002 | NonSeriesStockOptionsUiTest#reopeningReflectsStockTransitions | PASS: 0→0.5→0, повторне відкриття додає/прибирає ресурс, сусіди незмінні. |
| AC-02: поточна/порожня локація | TC-NSP-STOCK-UI-003 | NonSeriesStockOptionsUiTest#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation | PASS: реальні дії sidebar, правильні 2 ресурси контролю та 0 порожньої локації. |
| AC-04: редагування витраченої сировини | TC-NSP-STOCK-UI-004 | NonSeriesStockOptionsUiTest#editKeepsPreviouslyConsumedMaterialAtZeroStock | FAIL: при поточному stock=0 поле сировини порожнє, доступно=3 відсутнє. Подальші правка опису, збереження й повторний GET не досягнуті через дефект. |

## Відтворений дефект

**Назва:** після повної витрати сировини форма редагування не показує використаний ресурс.

1. На власній виробничій локації підготувати 3 одиниці ресурсу.
2. Створити несерійний виріб з результатом «Не зберігати в залишки»,
   кількістю 1 і витратою всіх 3 одиниць; API підтверджує поточний stock=0.
3. Відкрити «Редагування виробу».

Expected: вибраний раніше ресурс показано з `доступно: 3` (поточний 0 + витрачений 3).

Actual: поле показує «Оберіть сировину…»; назва ресурсу й доступна кількість
відсутні, хоча кількість використання 3 лишається в сусідньому полі.
[Скріншот](allure/7e31215e-ab2d-4cf3-9322-a0f79e152517-attachment.png).
Відтворено на виробі 1905, локація 18033; після перевірки їх прибрано.

Вплив: користувач не бачить сировину існуючого виробу та її ліміт.
Втрату збереженого рецепта чи помилкове списання цей прогін не доводить:
save не виконувався після падіння перевірки відображення.
Імовірна причина: спільний `/storage-item` тепер відкидає нульові записи,
а frontend будує labels лише з цієї відповіді, не додаючи витрачені ресурси
з початкового виробу. SUT не змінювався; failing assert залишено активним.

## Виконання, покриття і cleanup

Запущено підтримуваний `non-series-stock-options` на dev;
TCM listener зберіг outbox без автоматичного мережевого імпорту.
RemoteRunId: `suite-e31341c9-e0cd-413e-b901-950270f7672c`.
[Точний payload результатів](execution-payload.md).
`mvn test-compile` успішний. Feature suite повернув exit 1 через доведений
продуктовий FAIL, без SKIP/configuration failures; повтор незмінного дефекту не запускався.

`mvn test -Dsuite=framework`: 193 PASS; [TestNG](framework/testng-results.xml).
[API-тест](../../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesStockOptionsApiTest.java),
[UI-тести](../../../../src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java),
[fixture](../../../../src/main/java/com/erp/fixtures/NonSeriesStockOptionsFixture.java).
Нові класи включено у `regression`, `non-series-production`, UI-клас також у `ui`;
окремий feature suite збережено для наступних ретестів. `git diff --check` пройшов.
Повну ERP-регресію не запускали: перевірено відбір у формі, джерело даних і
безпосередньо зачеплене редагування після повної витрати.

Cleanup обох fixture та globalTeardown PASS: власний виріб видалено у finally,
складські рядки обнулено й прибрано, inventory порожній; 8 локацій і 10 ресурсів
архівовано з повторним GET active=false. [ID та конфігурації cleanup](cleanup.md).
Масовий sweep пропущено конфігурацією; cleanup зачіпав відстежені власні ID.
[Хеші перевірених тестових джерел](tested-source-hashes.md).

## TCM

Конектори налаштовано на старі адреси `http://tcm.lab` та `http://localhost:8100`;
використано AI API точних погоджених endpoint-ів, project 1.
Створено 4 AC і 5 ACTIVE автоматизованих кейсів, зв'язки з кодом збережено.

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| Вимога / AC / кейси | [REQ-NSP-STOCK-OPTIONS, 233](http://tcm.local/features/233) | [REQ-NSP-STOCK-OPTIONS, 163](http://localhost:18100/features/163) |
| Новий dev-прогін: 4 PASS / 1 FAIL | [699](http://tcm.local/test-runs/699) | [371](http://localhost:18100/test-runs/371) |
| Readback | [Записи](tcm-production-readback.md), [прогін і статуси кейсів](tcm-production-run.md) | [Записи](tcm-stage-readback.md), [прогін і статуси кейсів](tcm-stage-run.md) |

Історичні прогони збережено; один remoteRunId використовується для цього виконання
в обох TCM, повтор імпорту не створює нового виконання.

### Прямі посилання на кейси

| TC | Production TCM | Stage TCM |
|---|---|---|
| TC-NSP-STOCK-API-001 | [TC-NSP-STOCK-API-001](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-API-001) | [TC-NSP-STOCK-API-001](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-API-001) |
| TC-NSP-STOCK-UI-001 | [TC-NSP-STOCK-UI-001](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-001) | [TC-NSP-STOCK-UI-001](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-001) |
| TC-NSP-STOCK-UI-002 | [TC-NSP-STOCK-UI-002](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-002) | [TC-NSP-STOCK-UI-002](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-002) |
| TC-NSP-STOCK-UI-003 | [TC-NSP-STOCK-UI-003](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-003) | [TC-NSP-STOCK-UI-003](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-003) |
| TC-NSP-STOCK-UI-004 | [TC-NSP-STOCK-UI-004](http://tcm.local/test-cases/by-test-id/TC-NSP-STOCK-UI-004) | [TC-NSP-STOCK-UI-004](http://localhost:18100/test-cases/by-test-id/TC-NSP-STOCK-UI-004) |

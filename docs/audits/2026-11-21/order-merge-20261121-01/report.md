# Об’єднання замовлень — ERP dev, 2026-11-21

**Фінальна оцінка17 кейсів:9 PASS /8 FAIL /0 SKIP. Виявлено4 групи дефектів продукту.** Це останні результати кожного stable ID, з урахуванням ізольованих ретестів; це не один спільний прогін17 PASS/FAIL. Повний основний прогін04 мав7 PASS/10 FAIL; дві власні помилки перевірок виправлено, відповідні ретести PASS. Історію збережено. [Усі останні результати, методи, прогони та докази](final-case-results.json).

Стан продукту: вимоги виконані частково; критичний дефект конкурентного споживання джерел та інші невідповідності відкриті. Продуктовий код не виправлявся. Стан роботи агента: **частково виконано через недоступну production TCM**; перевірки dev, тестовий код, cleanup, докази й local TCM завершені та перевірені нижче. Джерело очікувань — запит і явне уточнення користувача про всі незакриті стани.

ERP https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Preflight frontend200, неавторизований users/me401. Production ERP не використовувалася. Europe/Kyiv.

## Контракт і Git

Fetch origin успішний для tk/tk-ui. Checkout/ff не виконано через102/78 сторонніх dirty paths; reset/stash/history rewrite не застосовувалися. [Ревізії](sut-revisions.json). tk branch codex/planerka HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, прочитаний origin/develop e135111830cb2f6f9d4a34700df91d83942a075a. tk-ui branch codex/planerka HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, прочитаний remote077c4e3e165461cf0c68d9b82929bbb4653daa46. Local develop мають0 локальних комітів поза remote. Свіжість checkout не підтверджена; remote-контракт не містить merge, розгорнутий dev новіший.

Докази фактичного dev: [merge API](deployed-merge-api.md), [список і controls](deployed-order-list.md), index-BI2MWOJD.js. POST /orders/merge body storageId/orderIds. Поточний код вибору NEW-only не приймається за вимогу після уточнення користувача.

## Фактичне AC → TC → метод → результат і доказ

- **AC-01 — FAIL**: [TC-ORD-MERGE-API-001](order-merge-dev-20261121-04/evidence/abd53afe-d58e-4569-a8c6-7701cfbc7046-result.json) → adminMergesQuantitiesAndCommentsAndRejectsReplay → **PASS**; [TC-ORD-MERGE-API-002](order-merge-dev-20261121-04/evidence/979cb3f5-abf9-4a5a-a6b2-2fdf603114e5-result.json) → handlerLocationHeadCanMerge → **FAIL**; [TC-ORD-MERGE-API-005](order-merge-dev-20261121-04/evidence/3bd181bd-6d2f-4e4b-9e80-85d2d9c5e668-result.json) → readOnlyActorCannotMerge → **PASS**; [TC-ORD-MERGE-UI-004](order-merge-dev-20261121-04/evidence/b0d06a19-ddfe-4bf4-bf48-12b9fc963b68-result.json) → handlerHeadSeesMergeControls → **FAIL**. Адміністратор працює, читач заблокований, але дозволений керівник ORDER_HUB A отримує403 і не бачить CTA. Йому не додавалась роль order-admin.
- **AC-02 — FAIL**: [TC-ORD-MERGE-API-009](order-merge-dev-20261121-04/evidence/81583f35-8849-4a86-9831-c3eda068fed9-result.json) → inProgressOrdersCanBeMerged → **FAIL**; [TC-ORD-MERGE-API-010](order-merge-dev-20261121-04/evidence/f809f2eb-b203-40d7-8a11-f34cf989961b-result.json) → readyOrdersCanBeMerged → **FAIL**; [TC-ORD-MERGE-UI-005](order-merge-dev-20261121-04/evidence/aaa2b22b-1cd3-4ea1-936d-1945e58465c4-result.json) → inProgressRowsRemainSelectable → **FAIL**; [TC-ORD-MERGE-UI-006](order-merge-dev-20261121-04/evidence/649c6301-2a68-4342-8165-a60b218d28af-result.json) → readyRowsRemainSelectable → **FAIL**. Штатні переходи до IN_PROGRESS/READY підтверджені GET перед merge; обидва API400 з NEW-only валідацією, чекбоксів немає. [Послідовності станів і помилки](active-state-facts.json). IN_DELIVERY не виконувався; успішна семантика перенесення його доставок/броней не заявляється.
- **AC-03 — PASS**: [TC-ORD-MERGE-API-004](order-merge-dev-20261121-04/evidence/93307ef0-41c9-47c0-8ea5-b2be8b09eb50-result.json) → fewerThanTwoDistinctOrdersAreRejected → **PASS**; [TC-ORD-MERGE-UI-001](order-merge-dev-20261121-07/evidence/1ebfa7cb-05ea-4aeb-b3af-4722d137db19-result.json) → selectionThresholdTooltipAndHelp → **PASS**. API0/1/duplicate ID відхилено400 без мутації. UI0/1 disabled,2 enabled, deselect знову disabled, точний hover tooltip підтверджений. Початковий hover по wrapper у04 не відкрив підказку після вибору; ретест07 навів курсор точно на disabled кнопку за чинним POM-патерном і пройшов. Дефект підказки не підтверджено.
- **AC-04 — PASS**: [TC-ORD-MERGE-API-003](order-merge-dev-20261121-06/evidence/fb2020cf-8806-4a13-93b9-c6c3fa36ab7e-result.json) → differentRequestersAreRejectedAtomically → **PASS**; [TC-ORD-MERGE-API-008](order-merge-dev-20261121-04/evidence/76aa1c8b-9dac-429e-b612-f0867f1bde95-result.json) → differentDestinationsAreRejectedAtomically → **PASS**; [TC-ORD-MERGE-UI-003](order-merge-dev-20261121-04/evidence/636c392b-9ac8-4554-83b8-b959acbaf5f7-result.json) → uiDifferentRequestersShowErrorWithoutMutation → **PASS**. Ретест06 ізолює requester-перевірку: обидві destination=null, різняться лише A/B. API400 з нульовою мутацією; різні точки A/point1/point2 також400. UI показав помилку різних замовників і не відправив merge POST.
- **AC-05 — PASS для послідовного NEW flow**: [TC-ORD-MERGE-API-001](order-merge-dev-20261121-04/evidence/abd53afe-d58e-4569-a8c6-7701cfbc7046-result.json) → adminMergesQuantitiesAndCommentsAndRejectsReplay → **PASS**; [TC-ORD-MERGE-UI-002](order-merge-dev-20261121-04/evidence/9fafeb43-d4ec-44ba-a5ac-89c21547c2af-result.json) → uiMergePersistsCommentsAndQuantities → **PASS**. Один новий A/point1, R1=4,R2=7.5 без повторних рядків, джерела більше неактивні; control і stock незмінні. Replay спожитих ID відхилено без phantom. Конкурентна гарантія окремо FAIL у AC-08.
- **AC-06 — PASS для успішного NEW flow**: [TC-ORD-MERGE-API-001](order-merge-dev-20261121-04/evidence/abd53afe-d58e-4569-a8c6-7701cfbc7046-result.json) → adminMergesQuantitiesAndCommentsAndRejectsReplay → **PASS**; [TC-ORD-MERGE-UI-002](order-merge-dev-20261121-04/evidence/9fafeb43-d4ec-44ba-a5ac-89c21547c2af-result.json) → uiMergePersistsCommentsAndQuantities → **PASS**. Коментарі з Unicode/переносом рядка і різними авторами збережені по одному разу з текстом/автором/часом; GET та повторне відкриття картки через UI підтверджують збережене.
- **AC-07 — FAIL за змістом довідки**: [TC-ORD-MERGE-UI-001](order-merge-dev-20261121-07/evidence/1ebfa7cb-05ea-4aeb-b3af-4722d137db19-result.json) → selectionThresholdTooltipAndHelp → **PASS**; [TC-ORD-MERGE-UI-007](order-merge-dev-20261121-04/evidence/a97522a0-130b-4de7-863f-049a33305fdd-result.json) → helpDoesNotExcludeAuthorizedHandlerHead → **FAIL**. Довідка доступна, merge описано трьома короткими кроками; помилкове виключення другої ролі та інструкція NEW-only суперечать вимозі. Довільний ліміт довжини не вводився.
- **AC-08 — FAIL**: [TC-ORD-MERGE-API-006](order-merge-dev-20261121-04/evidence/a6a2526b-4f5d-4723-998d-7750821c6b8a-result.json) → concurrentSameSourcesCreateOneMergedOrder → **FAIL**; [TC-ORD-MERGE-API-007](order-merge-dev-20261121-05/evidence/b578bc75-e6de-4b58-9681-e8d668e51ee7-result.json) → concurrentDisjointPairsRemainIsolated → **PASS**. Спільні джерела дали два200 з різними новими IDs, обидва persisted NEW. [Запити/відповіді/інтервали](duplicate-race-facts.json), [GET двох NEW після перегонів](duplicate-race-persistence.json). Disjoint pairs пройшли у05 з різними IDs і правильними сумами/контролем/stock. Перекриття клієнтів доведено, транзакцій БД — ні.

## Тести, історія прогонів і перевірка коду

[Автотести](../../../../src/test/java/com/erp/tests/ui/OrderMergeTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/OrderMergeFixture.java), [POM](../../../../src/main/java/com/erp/pages/OrderMergePage.java), [вимога](../../../REQ-ORD-MERGE.md), [підтримуваний suite](../../../../src/test/resources/suites/order-merge.xml), [runner](../../../../scripts/run_order_merge_dev.ps1). Клас також у orders/ui/regression. Розширено SSOT endpoint/request strategy, merge DTO, create needBy/destination та MERGED/IN_DELIVERY enum/schema під фактичний dev.

Усі нові локації створені динамічно; старі OrderApiTestBase/OrderUiTestBase і OrderFixture.prepareContext з конфігураційними storage IDs не використовуються. Власні root/handler-requester A/requester B/points/resources/actors; A має features ORDERS/ORDER_HUB. READY підготовлено штатними take-work/gathering/booking/ready на власних parent/hub. Існуюча gathering candidate використана лише як read-only ancestry anchor; глобальна availability-конфігурація не змінювалась. Supplier визначався через штатний GET, а stock receipt писався лише на власний hub.

Runner: dev, Java21/Chrome, database=false, ssh=false, suite sweep=false, автоматичні TCM/Google публікації вимкнені. TCM синхронізується явним helper за фактичним TestNG. [Історія початкової компіляції та підготовки](initial-build.md):

- order-merge-dev-20261120-01: compile error overload containsText; жодного виконаного тесту чи створеного ERP запису. TCM-прогін не вигадувався.
- [02](order-merge-dev-20261121-02/results.json):17 SKIP,36 configuration failures. Власні помилки ORDERS/features та передачі queryParams; cleanup assertions18 FAIL. Незалежний read-only verifier підтвердив фактичне очищення5 локацій/2 ресурсів/3 users, orders0.
- [03](order-merge-dev-20261121-03/results.json):17 SKIP,17 configuration failures через відсутній needBy у власному create DTO/fixture; orders0, cleanup18 PASS. Додано реальне обов’язкове поле dev без зміни merge-очікувань.
- [04](order-merge-dev-20261121-04/results.json):7 PASS/10 FAIL/0 SKIP; configuration failures0, cleanup18 PASS. Вісім продуктових FAIL та дві власні помилки перевірки (API-007 unreadCommentsCount null у POST проти0 у GET; UI-001 hover wrapper).
- [05](order-merge-dev-20261121-05/results.json): ізольований ретест API-007 —1 PASS, configuration failures0, cleanup2 PASS; похідний unread count виключено з порівняння control, кількості/ID/стан/ресурси/control/stock перевіряються.
- [06](order-merge-dev-20261121-06/results.json): сильніша ізольована перевірка API-003 —1 PASS, configuration failures0, cleanup2 PASS; однаковий optional destination відділяє requester guard від point guard.
- [07](order-merge-dev-20261121-07/results.json): ретест UI-001 —1 PASS, configuration failures0, cleanup2 PASS; точне наведення на кнопку з виходом/поверненням курсора, усі0/1/2/deselect кроки й довідка виконані.

Ретести запускалися через підтримуваний runner з -Dtest конкретного методу та окремими build directories, новими own fixtures/actors. Дані й compiled classes JVM прогону04 не змінювались. Продуктові збої не повторювались без змін заради зеленого результату. [Індекс Allure результатів, ключових вкладень та скріншотів](evidence-index.json).

Після останніх Java/POM змін запущено framework07 на тій самій фінальній compiled збірці: **145 PASS/0 FAIL/0 SKIP**, allRunnableErpTestsAreRegisteredInRegressionSuite PASS. [Підсумок](framework-results.json), [TestNG](framework-testng.xml). Проміжні framework03/04/05 також145 PASS; початковий framework02 у sandbox не завершився, зупинено лише власний JVM, PASS йому не приписувався. git diff --check для змінених tracked файлів без помилок.

## Cleanup

Для шести runtime-прогонів02–07 створено32 власні локації,12 ресурсів,18 users і77 orders. Cleanup03–07 завершився PASS з повторними GET: власні order стани terminal, ACTIVE броней немає; users enabled=false; ресурси й локації active=false. На READY hub фізичний залишок30 скинуто до0 штатною інвентаризацією після звільнення броней. Для02 із помилкою cleanup-перевірки є [незалежний read-only доказ](run02-cleanup-verified.json), [verifier](../../../../scripts/VerifyOrderMergeCleanup.java). Exact own manifests з ID/names збережені біля кожного results.json.

Історичні MERGED/CANCELLED orders та завершене отримання stock залишаються штатною історією; API фізичного видалення orders відсутнє. Активних замовлень/броней або активних тестових локацій/ресурсів/user не залишено. Чужі замовлення, залишки, локації й глобальні налаштування не прибирались; suite sweep вимкнений.

## TCM

Local http://localhost:18100, project1: [REQ-ORD-MERGE191 з8 AC та17 кейсами](http://localhost:18100/features/191) збережена й перечитана. Parent [REQ-ORD95](http://localhost:18100/features/95) прочитано до змін; до AC-11 додано вузьке уточнення лише права об’єднання та активних станів. AC-13 не змінено. Local MCP спрямований на8100, тому використано явний AI API18100; import405 оброблено підтримуваним autotest API того самого18100 після читання suite, з власним local token.

Кейси: [API-001](http://localhost:18100/test-cases/2306), [API-002](http://localhost:18100/test-cases/2307), [API-003](http://localhost:18100/test-cases/2308), [API-004](http://localhost:18100/test-cases/2309), [API-005](http://localhost:18100/test-cases/2310), [API-006](http://localhost:18100/test-cases/2311), [API-007](http://localhost:18100/test-cases/2312), [API-008](http://localhost:18100/test-cases/2313), [API-009](http://localhost:18100/test-cases/2314), [API-010](http://localhost:18100/test-cases/2315), [UI-001](http://localhost:18100/test-cases/2316), [UI-002](http://localhost:18100/test-cases/2317), [UI-003](http://localhost:18100/test-cases/2318), [UI-004](http://localhost:18100/test-cases/2319), [UI-005](http://localhost:18100/test-cases/2320), [UI-006](http://localhost:18100/test-cases/2321), [UI-007](http://localhost:18100/test-cases/2322). Усі17 ACTIVE/automation=true, AC refs/automation IDs/кроки й очікування звірено з підготовленим payload. Останні executionStatus=AUTO:9 PASS/8 FAIL, збігаються з фактичними результатами; невиконаний IN_DELIVERY не вигадувався.

Історію6 прогонів збережено: [413](http://localhost:18100/test-runs/413), [414](http://localhost:18100/test-runs/414), [415](http://localhost:18100/test-runs/415), [416](http://localhost:18100/test-runs/416), [417](http://localhost:18100/test-runs/417), [418](http://localhost:18100/test-runs/418). 413/414 — початкові17 SKIP кожен;415 — основні7 PASS/10 FAIL;416 — ретест API-007 PASS;417 — незалежний requester guard API-003 PASS;418 — повний UI threshold/tooltip/help-access PASS. Для кожного імпорту matched дорівнює кількості переданих ID, unmatched/outOfScope0. Збережені items/environment=dev перечитані й порівняні зі своїми tcm-import.json. [Повний readback](local-tcm-verified.json). Stable remoteRunId відповідає конкретному run directory; історію не перезаписано іншими виконаннями.

Production http://tcm.lab, project1, tcm-ai-prod: MCP search fetch failed; незалежний DNS lookup поза sandbox — [Errno11001] getaddrinfo failed. [Доказ блокування](production-tcm-blocked.json). Не синхронізовано REQ-ORD-MERGE/8 AC/17 cases, вузьке уточнення parent AC-11 та6 фактичних dev виконань. [Фінальний підготовлений payload](tcm-pending-payload.json) і tcm-import.json кожного run збережені. Після відновлення DNS/мережі helper sync_tcm_order_merge.py --environment production виконує read-before/upsert/readback з власним production token і stable remoteRunId. Production ERP не використовується.

## Межі висновку

Суміжна регресія включала decimal sums, replay consumed IDs, атомарні відмови, comments persistence, role isolation, booking/ready та реальні перегони. Повна ERP-регресія, усі комбінації броней/виробничих зв’язків, IN_DELIVERY і всі конкурентні розклади не виконувались. Успішне перенесення броней READY не підтверджене, бо merge відхилено400. Ці частини не оголошуються PASS. Для AC-02 уже отримано мінімальне живе відтворення порушення явної вимоги до незакритих станів.

## Підтверджені дефекти

### DEF-ORDMERGE-01 — P1: одночасне об’єднання дублює замовлення

Кроки: створити два NEW замовлення одного замовника/точки; прогріти сесію адміністратора замовлень; через barrier одночасно виконати два POST merge з тим самим body. У прогоні storageId7162, orderIds[33,34].

Expected: джерела спожиті лише один раз, один новий активний запис із R1=4/R2=7.5; конкурент відхилений контрольовано або повертає той самий результат без додаткового замовлення.

Actual: HTTP200/200, різні нові NEW id36 та37, кожен із R1=4/R2=7.5. Результат подвоює сумарний попит до R1=8/R2=15. Client overlap приблизно561мс. [Факти обох запитів/відповідей та інтервалів](duplicate-race-facts.json). TC-ORD-MERGE-API-006 FAIL; сирі HTTP докази збережені в Allure. [GET підтверджує обидва записи NEW](duplicate-race-persistence.json). Перекриття транзакцій БД не вимірювалося.

### DEF-ORDMERGE-02 — P2: керівник локації-обробника не має доступу до об’єднання

Кроки: власна A має features ORDERS/ORDER_HUB; створити actor лише з «Керівник локації» на A, без order-admin; два NEW замовлення A/point1; відкрити журнал як цей actor і викликати merge з його API-сесією.

Expected: кнопка/чекбокси доступні, merge200 у власній області.

Actual: CTA/чекбоксів немає, прямий POST403 Access Denied. TC-ORD-MERGE-UI-004 та API-002 FAIL. Скриншот підтверджує завантажений журнал з потрібними власними рядками; це не збій навігації або логіну. Ефективні права актора прикріплені до API-кейса.

### DEF-ORDMERGE-03 — P2: об’єднання обмежене станом NEW всупереч уточненню

Кроки: створити два NEW замовлення однієї точки, штатно перевести їх «В роботу», як адміністратор замовлень виконати той самий merge.

Expected: дозволене об’єднання, оскільки користувач явно включив усі незакриті стани.

Actual для IN_PROGRESS: HTTP400, валідація orderIds дозволяє лише стан Нове. TC-ORD-MERGE-API-009 FAIL. READY_TO_DELIVER також відхилено400; UI-005/006 не мають чекбоксів. [GET підтвердження вихідних станів і відповіді валідації](active-state-facts.json). IN_DELIVERY не оголошується PASS.

### DEF-ORDMERGE-04 — P3: довідка виключає дозволену другу роль

Кроки: відкрити «Довідка» на сторінці замовлень, прочитати примітку про кнопки керування, включно з об’єднанням.

Expected: текст відповідає обом дозволеним ролям і не звужує доступ лише до адміністратора замовлень.

Actual: текст стверджує «бачить лише адміністратор замовлень». TC-ORD-MERGE-UI-007 FAIL. У merge-інструкції також описано тільки NEW; це суперечить уточненню про активні стани.

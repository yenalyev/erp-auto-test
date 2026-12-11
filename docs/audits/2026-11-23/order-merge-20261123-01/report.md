# Об’єднання замовлень — ERP dev,23.11.2026

> **Уточнення ролі після цього прогону:** початкові API-002/UI-004 перевіряли requester A без призначеної Локації збору й не доводили дефект керівника обробника. Після підтвердження користувачем поля gatheringStorage виконано окремий коректний ретест05: requester7260, handler7265, HEAD лише на handler. API403 і відсутня UI CTA підтверджені заново;2 PASS/2 FAIL, cleanup успішний. [Поточний рольовий звіт і докази](../order-merge-handler-clarification-20261123-02/report.md). Результати нижче залишаються історією основного прогону.

**Роботу агента завершено з виявленими дефектами. Стан продукту: вимоги виконані частково;4 групи дефектів залишаються відкритими.** Продуктовий код не змінювався.

Останні результати19 stable ID: **11 PASS /8 FAIL /0 SKIP**. Це18 результатів основного прогону01 та один результат фінального delivery04, а не один спільний прогін19 кейсів. [Кожен результат, метод і доказ](final-case-results.json).

ERP: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Frontend200, неавторизований users/me401. Production ERP не тестувалася. Поточний frontend index-DG-sr3He.js; [preflight і SHA256](dev-preflight.json). Дати/час Europe/Kyiv.

Контракт: вихідний запит, збережене уточнення NEW/IN_PROGRESS/READY_TO_DELIVER та відповідь користувача23.11: **після початку доставки об’єднання заборонене**. [Вимога](../../../REQ-ORD-MERGE.md), [план і зміна scope](plan.md). Реалізація не підміняла очікування.

## Код Forgejo та фактично прочитані ревізії

Fetch forgejo успішний для обох репозиторіїв. Checkout/ff пропущено через сторонні зміни; stash/reset/history rewrite не застосовувалися. Локальна develop у кожному репозиторії не має локальних комітів поза Forgejo, але робочі дерева не оновлювалися. Код читався через git show/grep forgejo/develop. [Повний стан](sut-revisions.json), [витяги контракту](forgejo-contract.md).

- tk: https://forgejo.faita.army/CandyShop/candyshop-backend.git; branch `codex/planerka`; HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; fetched/read `c63ef4ddd287e5f31859b363da200b94ad081466`; dirty paths 102; local develop left/right 0/215.
- tk-ui: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; branch `codex/planerka`; HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; fetched/read `b2b927371cde9e5d7baaed06fc5ee5d45898362a`; dirty paths 78; local develop left/right 0/307.

POST /api/v1/orders/merge: `{storageId,orderIds}`. Поточний код/API/UI обмежують NEW та order.manage; ці обмеження не прийняті за погоджений контракт.

## AC → TC → метод → фактичний результат і доказ

### AC-01 — FAIL

Адміністратор працює, читач і head поза наданою локацією заблоковані. Дозволений керівник власної ORDER_HUB отримує403 та не бачить controls.

- [TC-ORD-MERGE-API-001](order-merge-dev-20261123-01/evidence/5230c94f-c36c-4276-843f-4268516e0bbe-result.json) → `OrderMergeTest#adminMergesQuantitiesAndCommentsAndRejectsReplay` → **PASS**.
- [TC-ORD-MERGE-API-002](order-merge-dev-20261123-01/evidence/056050dd-b1ec-4176-a750-307b01fc4073-result.json) → `OrderMergeTest#handlerLocationHeadCanMerge` → **FAIL**.
- [TC-ORD-MERGE-API-005](order-merge-dev-20261123-01/evidence/b67c1eb1-5d35-4aa6-b175-1607d8b94703-result.json) → `OrderMergeTest#readOnlyActorCannotMerge` → **PASS**.
- [TC-ORD-MERGE-API-011](order-merge-dev-20261123-01/evidence/4f74e28a-ac25-486b-9932-d72a6a226c1c-result.json) → `OrderMergeTest#handlerHeadCannotMergeOutsideGrantedLocation` → **PASS**.
- [TC-ORD-MERGE-UI-004](order-merge-dev-20261123-01/evidence/0a86a363-369d-4ca8-95b7-8100beb7c86d-result.json) → `OrderMergeTest#handlerHeadSeesMergeControls` → **FAIL**.

### AC-02 — FAIL

NEW selectable; IN_PROGRESS та READY_TO_DELIVER отримують400 і не мають checkbox. Після початку доставки IN_DELIVERY прямий merge відхилено без мутації, рядок видимий без checkbox — PASS за уточненням. Успішний результат merge для IN_PROGRESS/READY не можна перевірити через відмову продукту.

- [TC-ORD-MERGE-API-009](order-merge-dev-20261123-01/evidence/0872b6b1-0254-46a5-a025-048f313be945-result.json) → `OrderMergeTest#inProgressOrdersCanBeMerged` → **FAIL**.
- [TC-ORD-MERGE-API-010](order-merge-dev-20261123-01/evidence/6487b16b-80a5-430e-8876-82a2d271a0c4-result.json) → `OrderMergeTest#readyOrdersCanBeMerged` → **FAIL**.
- [TC-ORD-MERGE-UI-001](order-merge-dev-20261123-01/evidence/da562b13-debc-4399-b21a-f0514b726e22-result.json) → `OrderMergeTest#selectionThresholdTooltipAndHelp` → **PASS**.
- [TC-ORD-MERGE-UI-005](order-merge-dev-20261123-01/evidence/e36585f1-24e9-4103-bbc6-45a74b955706-result.json) → `OrderMergeTest#inProgressRowsRemainSelectable` → **FAIL**.
- [TC-ORD-MERGE-UI-006](order-merge-dev-20261123-01/evidence/4eeadb4b-3f1a-4442-8e62-173583f36a7b-result.json) → `OrderMergeTest#readyRowsRemainSelectable` → **FAIL**.
- [TC-ORD-MERGE-UI-008](order-merge-delivery-dev-20261123-04/evidence/5bd849ca-5ae6-4e1e-b43c-ef964441132e-result.json) → `OrderMergeTest#deliveryStartedCannotMergeThroughApiOrUi` → **PASS**.

### AC-03 — PASS

0/1 disabled,2 enabled, deselect знову disabled; точний hover tooltip. API0/1/duplicate ID відхилені без мутації.

- [TC-ORD-MERGE-API-004](order-merge-dev-20261123-01/evidence/14b05642-1b92-4b77-bcb0-79b480e479d8-result.json) → `OrderMergeTest#fewerThanTwoDistinctOrdersAreRejected` → **PASS**.
- [TC-ORD-MERGE-UI-001](order-merge-dev-20261123-01/evidence/da562b13-debc-4399-b21a-f0514b726e22-result.json) → `OrderMergeTest#selectionThresholdTooltipAndHelp` → **PASS**.

### AC-04 — PASS

Різні замовники перевірені з однаковим відсутнім destination, щоб не маскувати guard точки. Різні точки одного замовника також відхилені. UI показує помилку; джерела/коментарі/count/stock незмінні.

- [TC-ORD-MERGE-API-003](order-merge-dev-20261123-01/evidence/5ee526bb-91bc-424b-b29d-78f5c831a288-result.json) → `OrderMergeTest#differentRequestersAreRejectedAtomically` → **PASS**.
- [TC-ORD-MERGE-API-008](order-merge-dev-20261123-01/evidence/f8fc87d8-ba08-46dc-9181-14b05ae4076a-result.json) → `OrderMergeTest#differentDestinationsAreRejectedAtomically` → **PASS**.
- [TC-ORD-MERGE-UI-003](order-merge-dev-20261123-01/evidence/60eb5775-e70c-4ca0-8cc4-d50bec74d0f5-result.json) → `OrderMergeTest#uiDifferentRequestersShowErrorWithoutMutation` → **PASS**.

### AC-05 — PASS у послідовному NEW flow

Одне нове замовлення тієї самої локації/точки; R1=4,R2=7.5 без дублів; джерела MERGED; control і stock незмінні; replay відхилено. Конкурентна гарантія окремо FAIL у AC-08. Інші позитивні стани блоковані AC-02.

- [TC-ORD-MERGE-API-001](order-merge-dev-20261123-01/evidence/5230c94f-c36c-4276-843f-4268516e0bbe-result.json) → `OrderMergeTest#adminMergesQuantitiesAndCommentsAndRejectsReplay` → **PASS**.
- [TC-ORD-MERGE-UI-002](order-merge-dev-20261123-01/evidence/a4d8769d-0f66-4ca5-91b0-7edf98a5ef05-result.json) → `OrderMergeTest#uiMergePersistsCommentsAndQuantities` → **PASS**.

### AC-06 — PASS у NEW flow

Усі початкові коментарі джерел по одному разу, з текстом/автором/часом; повторний GET і відкриття картки UI підтверджують перенесення. Інші позитивні стани блоковані AC-02.

- [TC-ORD-MERGE-API-001](order-merge-dev-20261123-01/evidence/5230c94f-c36c-4276-843f-4268516e0bbe-result.json) → `OrderMergeTest#adminMergesQuantitiesAndCommentsAndRejectsReplay` → **PASS**.
- [TC-ORD-MERGE-UI-002](order-merge-dev-20261123-01/evidence/a4d8769d-0f66-4ca5-91b0-7edf98a5ef05-result.json) → `OrderMergeTest#uiMergePersistsCommentsAndQuantities` → **PASS**.

### AC-07 — FAIL за змістом довідки

Довідка доступна і має3 короткі кроки об’єднання. Твердження про виключне право адміністратора та NEW-only інструкція суперечать контракту. Довільний ліміт тексту не вводився. Скріншот перевірено візуально.

- [TC-ORD-MERGE-UI-001](order-merge-dev-20261123-01/evidence/da562b13-debc-4399-b21a-f0514b726e22-result.json) → `OrderMergeTest#selectionThresholdTooltipAndHelp` → **PASS**.
- [TC-ORD-MERGE-UI-007](order-merge-dev-20261123-01/evidence/5c8f6e31-23a1-46cd-94fb-83f01f764211-result.json) → `OrderMergeTest#helpDoesNotExcludeAuthorizedHandlerHead` → **FAIL**.

### AC-08 — FAIL

Конфліктна пара створила два persisted NEW, сумісні різні пари ізольовані. Barrier/client overlap підтверджено, перекриття транзакцій БД не стверджується.

- [TC-ORD-MERGE-API-006](order-merge-dev-20261123-01/evidence/445dc9a3-d76f-4077-8677-ac1e32b402c2-result.json) → `OrderMergeTest#concurrentSameSourcesCreateOneMergedOrder` → **FAIL**.
- [TC-ORD-MERGE-API-007](order-merge-dev-20261123-01/evidence/6dcd0d98-118c-4eb3-babb-8c1ef2059d8d-result.json) → `OrderMergeTest#concurrentDisjointPairsRemainIsolated` → **PASS**.

## Дефекти продукту

### 1. Критичний: одночасний merge дублює замовлення

Кроки: адміністратором надіслати через barrier два merge для тих самих джерел110/111 одного замовника/точки. Очікувано: один200, другий400/409 та один новий запис. Фактично: два200; GET підтвердив NEW113 і114 з тими самими кількостями. Фізичний stock не змінився, але створено подвійну потребу з ризиком повторного виконання. [Інтервали, збережені замовлення та коментарі](duplicate-race-facts.json).

### 2. Високий: керівнику локації-обробника недоступне об’єднання

Кроки: користувач лише з роллю «Керівник локації» на власній A з ORDERS/ORDER_HUB; відкрити її замовлення й виконати merge. Очікувано: видимі controls і успішна дія. Фактично: API403, у UI немає кнопки. Додавання ролі адміністратора як обхід не застосовувалося. API-002/UI-004.

### 3. Високий: об’єднання обмежене лише NEW

Кроки: штатно перевести два замовлення у IN_PROGRESS; повторити з READY через take-work/gathering/booking/ready. Очікувано: можливість вибору й merge. Фактично: API400 «Об’єднати можна лише замовлення у статусі “Нове”», checkbox відсутній. API-009/010, UI-005/006. Стан підтверджено GET до merge.

### 4. Середній: довідка неправильно описує ролі й активні стани

Кроки: відкрити довідку на сторінці замовлень. Очікувано: опис обох дозволених ролей та об’єднання до початку доставки. Фактично: керування включно з merge описане як доступне лише адміністратору, інструкція обмежує вибір станом NEW. UI-007; screenshot є в [індексі](evidence-index.json). Зовнішні issue не створювалися.

## Прогони, перевірка коду та регресія

- [Основний01](order-merge-dev-20261123-01/results.json):18 тестів,10 PASS /8 FAIL /0 SKIP; configuration failures0; усі19 cleanup hooks PASS. Maven exit1 спричинений8 очікуваними FAIL на доведених дефектах.
- [Delivery02](order-merge-delivery-dev-20261123-02/results.json):1 функціональний PASS,2 configuration failures. Власна помилка cleanup: LOCATION-only receive був застосований до FLY_POINT. Виправлено на штатний parcel deliver; [recovery02](delivery02-recovery.json).
- [Delivery03](order-merge-delivery-dev-20261123-03/results.json):1 функціональний PASS, per-method cleanup PASS, class cleanup FAIL. Основний паралельний прогін створив власний readiness subtree під hub03, блокуючи архівацію. Доказ: main request attachment104c2373-fa8c-4bdf-9512-64ac080f4bc0 має parentId7249. Fixtures тепер виключають autotest-локації при виборі read-only anchor. Чужі дочірні записи не видалялися; [recovery03 після завершення залежного прогону](delivery03-recovery.json).
- [Фінальний delivery04](order-merge-delivery-dev-20261123-04/results.json):1 PASS /0 FAIL/SKIP, configuration failures0; обидва cleanup hooks PASS. Новий власний subtree; READY → pack → receive на власній проміжній B; merge400 без мутації parcel/orders/stock; реальний UI без checkbox для доставки.
- [Фінальний framework04](framework-results.json):156 PASS /0 FAIL/SKIP, configuration failures0; RegressionSuiteCompletenessTest PASS. Попередні framework01/02/03 також156 PASS; фінальний04 запущено після виправлення ізоляції fixture.

[Тести](../../../../src/test/java/com/erp/tests/ui/OrderMergeTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/OrderMergeFixture.java), [POM](../../../../src/main/java/com/erp/pages/OrderMergePage.java), [runner](../../../../scripts/run_order_merge_dev.ps1), [suite](../../../../src/test/resources/suites/order-merge.xml). Клас також присутній в orders/ui/regression. Розширено існуючі активи: API-011 для міжлокаційної заборони, UI-008 для початку доставки, SSOT parcel endpoints/стратегії та збереження GET результатів перегонів до assertion.

Суміжна регресія: replay, guards0/1/duplicate ID, права читача й іншої локації, ізоляція control/orders/comments/stock, конкурентні різні пари, lifecycle підготовки й завершення власної доставки. Повна ERP-регресія, усі комбінації броней/виробничих зв’язків та всі конкурентні розклади не запускалися. Наявні FAIL не послаблювалися й не вимикалися. Git diff --check для змінених tracked активів без помилок.

## Cleanup

**Незалежне повторне читання всіх4 exact owned manifests завершено:28 локацій та8 ресурсів archived,12 users disabled,77 orders terminal; ACTIVE броней0, залишки власних локацій0, усі власні посилки завершені.** [Машинний доказ](cleanup-verified.json), [read-only verifier](../../../../scripts/VerifyOrderMergeCleanup.java), [точковий recovery](../../../../scripts/RecoverOrderMergeDelivery.java).

Історичні MERGED/CANCELLED/DONE orders, отримання stock і завершені доставки залишаються штатною історією: фізичного DELETE orders API немає. Перевірялися лише ID створених даних; сторонні замовлення/залишки/локації й глобальні налаштування не очищалися; suite sweep вимкнений. Для READY використовується лише read-only ancestry anchor, усі змінювані parent/hub/point створені динамічно. UserRole.OWNER_1 та конфігураційні storage IDs у нових сценаріях не використовуються.

Початкова діагностична перевірка cleanup мала неправильне очікування щодо storageIds: API також повертає замовлення локації збору. Виправлено лише verifier; він перевіряє точне членство ID у manifest і окремим GET перевіряє власну локацію кожного замовлення. Повторна перевірка успішна.

## TCM: вимоги, кейси та історія поточних виконань

Оновлено8 AC і19 ACTIVE/automation=true кейсів з API/UI automation IDs та зв’язками. Вузьке уточнення merge у parent REQ-ORD AC-11 збережено; решта parent AC не змінювалися. Поточна документація вимоги, поля кейсів, статуси11 PASS/8 FAIL, час виконання й причини FAIL перечитані й звірені. [Фінальна перевірка](tcm-final-validation.json). Конектори мають старі8100/tcm.lab, тому використано AI API актуальних адрес; stage results — підтримуваний autotest API того самого18100 після405, з його власним token. Облікові дані у звіт не включені.

- Stage: [REQ-ORD-MERGE](http://localhost:18100/features/191); прогони [425](http://localhost:18100/test-runs/425), [426](http://localhost:18100/test-runs/426), [427](http://localhost:18100/test-runs/427), [428](http://localhost:18100/test-runs/428).
- Production: [REQ-ORD-MERGE](http://tcm.local/features/195); прогони [338](http://tcm.local/test-runs/338), [339](http://tcm.local/test-runs/339), [340](http://tcm.local/test-runs/340), [341](http://tcm.local/test-runs/341).

Назви проміжних TCM прогонів02/03 явно містять cleanup FAIL; їхні функціональні assertions були PASS, configuration failures збережені в TestNG/цьому звіті. Фінальний04 не перезаписує історію. Stable remoteRunId прив’язаний до конкретної директорії виконання; дублювання прогонів не створено. Посилання на всі19 кейсів наведено нижче.

### local

- [TC-ORD-MERGE-API-001](http://localhost:18100/test-cases/2306) → PASS.
- [TC-ORD-MERGE-API-002](http://localhost:18100/test-cases/2307) → FAIL.
- [TC-ORD-MERGE-API-003](http://localhost:18100/test-cases/2308) → PASS.
- [TC-ORD-MERGE-API-004](http://localhost:18100/test-cases/2309) → PASS.
- [TC-ORD-MERGE-API-005](http://localhost:18100/test-cases/2310) → PASS.
- [TC-ORD-MERGE-API-006](http://localhost:18100/test-cases/2311) → FAIL.
- [TC-ORD-MERGE-API-007](http://localhost:18100/test-cases/2312) → PASS.
- [TC-ORD-MERGE-API-008](http://localhost:18100/test-cases/2313) → PASS.
- [TC-ORD-MERGE-API-009](http://localhost:18100/test-cases/2314) → FAIL.
- [TC-ORD-MERGE-API-010](http://localhost:18100/test-cases/2315) → FAIL.
- [TC-ORD-MERGE-UI-001](http://localhost:18100/test-cases/2316) → PASS.
- [TC-ORD-MERGE-UI-002](http://localhost:18100/test-cases/2317) → PASS.
- [TC-ORD-MERGE-UI-003](http://localhost:18100/test-cases/2318) → PASS.
- [TC-ORD-MERGE-UI-004](http://localhost:18100/test-cases/2319) → FAIL.
- [TC-ORD-MERGE-UI-005](http://localhost:18100/test-cases/2320) → FAIL.
- [TC-ORD-MERGE-UI-006](http://localhost:18100/test-cases/2321) → FAIL.
- [TC-ORD-MERGE-UI-007](http://localhost:18100/test-cases/2322) → FAIL.
- [TC-ORD-MERGE-API-011](http://localhost:18100/test-cases/2336) → PASS.
- [TC-ORD-MERGE-UI-008](http://localhost:18100/test-cases/2337) → PASS.

### production

- [TC-ORD-MERGE-API-001](http://tcm.local/test-cases/2387) → PASS.
- [TC-ORD-MERGE-API-002](http://tcm.local/test-cases/2388) → FAIL.
- [TC-ORD-MERGE-API-003](http://tcm.local/test-cases/2389) → PASS.
- [TC-ORD-MERGE-API-004](http://tcm.local/test-cases/2390) → PASS.
- [TC-ORD-MERGE-API-005](http://tcm.local/test-cases/2391) → PASS.
- [TC-ORD-MERGE-API-006](http://tcm.local/test-cases/2392) → FAIL.
- [TC-ORD-MERGE-API-007](http://tcm.local/test-cases/2393) → PASS.
- [TC-ORD-MERGE-API-008](http://tcm.local/test-cases/2394) → PASS.
- [TC-ORD-MERGE-API-009](http://tcm.local/test-cases/2395) → FAIL.
- [TC-ORD-MERGE-API-010](http://tcm.local/test-cases/2396) → FAIL.
- [TC-ORD-MERGE-UI-001](http://tcm.local/test-cases/2397) → PASS.
- [TC-ORD-MERGE-UI-002](http://tcm.local/test-cases/2398) → PASS.
- [TC-ORD-MERGE-UI-003](http://tcm.local/test-cases/2399) → PASS.
- [TC-ORD-MERGE-UI-004](http://tcm.local/test-cases/2400) → FAIL.
- [TC-ORD-MERGE-UI-005](http://tcm.local/test-cases/2401) → FAIL.
- [TC-ORD-MERGE-UI-006](http://tcm.local/test-cases/2402) → FAIL.
- [TC-ORD-MERGE-UI-007](http://tcm.local/test-cases/2403) → FAIL.
- [TC-ORD-MERGE-API-011](http://tcm.local/test-cases/2404) → PASS.
- [TC-ORD-MERGE-UI-008](http://tcm.local/test-cases/2405) → PASS.

## Докази та межі висновку

[Індекс TestNG/Allure і34 screenshots](evidence-index.json); raw result/attachment файли збережені в evidence директоріях кожного прогону. Архівовані manifests містять exact created IDs. Свіжий Forgejo код є доказом контракту реалізації, але не доказом deployment; окремо зафіксовано frontend dev і фактичні HTTP/UI результати.

Усі8 AC мають фактичні перевірки та докази;4 AC містять доведені невідповідності. Суми й перенесення коментарів позитивно підтверджені для NEW. Поведінка успішного merge IN_PROGRESS/READY залишається недоступною через дефект NEW-only; це не оголошується PASS. Заборону після початку доставки перевірено наскрізно за уточненням користувача.

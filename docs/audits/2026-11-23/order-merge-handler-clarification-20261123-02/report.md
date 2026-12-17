# Ретест керівника Локації збору — dev,23.11.2026

**Роботу завершено з підтвердженим дефектом доступу керівника призначеної Локації збору.** Ретест05: **2 PASS /2 FAIL /0 SKIP**, configuration failures0, усі5 cleanup hooks PASS. Framework: **156 PASS /0 FAIL/SKIP**, RegressionSuiteCompletenessTest PASS.

## Підтверджений контракт і правильні актори

Користувач підтвердив: локація-обробник — саме поле «Локація збору» (gatheringStorage), окреме від локації замовника. Також уточнив: точки вильоту (FLY_POINT) та екіпажі (CREW) не створюють замовлення.

У ретесті замовник A=7260 має kind=LOCATION. Усі12 POST /orders використовують storageId7260. Точка7262 вказана лише в destinationFlyPointId як місце доставки; жодного замовлення з requester типу FLY_POINT чи CREW не створено, екіпажів у fixture немає. [Повторне читання типу та всі create payload](requester-type-evidence.json). Негативні перевірки заборони створення для цих типів не входять до рольового ретесту merge й не оголошуються виконаними.

Призначена Локація збору H=7265 має ORDERS/ORDER_HUB. Позитивний HEAD має лише роль «Керівник локації» на H, без grant на A та без order-admin. Негативний HEAD має роль лише на A, без grant на H. Фактичні grants перевірені UserFixture при створенні акторів; scope та /users/me записані в [доказах](role-scope-evidence.json).

Джерела взято в роботу й штатно призначено H. GET перевіряє IN_PROGRESS, requester A, gatheringStorage H та A≠H до merge. NEW не використовувався для цього рольового сценарію, бо штатне призначення збору доступне після take-work. Реальний merge body містить storageId=A та source orderIds; підстановка H замість requester не застосовувалася.

## AC → TC → метод → результат і доказ

- [TC-ORD-MERGE-UI-008](order-merge-handler-dev-20261123-05/evidence/1b4d9f77-e8e4-4269-b0e2-881cd14436ce-result.json) → `OrderMergeTest#deliveryStartedCannotMergeThroughApiOrUi` → **PASS**.
- [TC-ORD-MERGE-API-011](order-merge-handler-dev-20261123-05/evidence/b333ce15-9bec-402d-b66c-f9faf0b024f5-result.json) → `OrderMergeTest#handlerHeadCannotMergeOutsideGrantedLocation` → **PASS**.
- [TC-ORD-MERGE-UI-004](order-merge-handler-dev-20261123-05/evidence/dbac2b31-89c0-4f91-91c7-54f2c303f293-result.json) → `OrderMergeTest#handlerHeadSeesMergeControls` → **FAIL**.
- [TC-ORD-MERGE-API-002](order-merge-handler-dev-20261123-05/evidence/a3f293b4-6cd5-409e-bfea-07d981472b7d-result.json) → `OrderMergeTest#handlerLocationHeadCanMerge` → **FAIL**.

- AC-01 / API-002: HEAD лише H; джерела188/189 requester A/gathering H. Очікувано200 і коректне нове замовлення. Фактично403 Access Denied; повторні GET підтверджують відсутність мутації orders/comments/count/control/stock.
- AC-01 / UI-004: HEAD лише H, workspace H. Джерела183/184 видимі, але order-list-merge відсутня. Отже, помилка не пояснюється порожнім списком або неправильною локацією. Вибір checkbox/enabled/подальший merge не виконано через відсутню CTA. [Ключовий screenshot](order-merge-handler-dev-20261123-05/evidence/c624299c-cf79-4d13-9b3e-c6e484b0f82b-attachment.png).
- AC-01 / API-011: HEAD лише requester A, джерела179/180 призначені H. Очікувана403 та нульова мутація підтверджені. Роль керівника замовника не підміняє роль керівника збору.
- AC-02 / суміжна UI-008: READY/stock/pack/receive створюють IN_DELIVERY; API відхиляє merge, UI не дає вибрати рядок доставки. PASS. Цей сценарій повторено, бо у fixture розділено створення H та stock seeding.

Результат успішного merge керівником H, включно з перенесенням його IN_PROGRESS джерел, заблокований403 і не позначається PASS. Інші15 попередніх кейсів не повторювалися; [останні19 результатів з provenance](latest-feature-case-results.json) залишаються11 PASS /8 FAIL. Це поєднання4 нових результатів05 та15 старих виконань, а не новий спільний прогін19 кейсів.

## Баг: керівник призначеної Локації збору не може об’єднати її замовлення

Кроки:

1. Створити два замовлення звичайної локації A на одну точку доставки.
2. Взяти їх у роботу та призначити окрему Локацію збору H.
3. Користувачу надати лише роль «Керівник локації» на H.
4. Відкрити workspace H або надіслати реальний merge {storageId:A,orderIds:[...]} цим користувачем.

Expected: керівник призначеного збору бачить керування об’єднанням та може виконати його для дозволених активних станів.

Actual: API403; у UI обидва призначені джерела видимі, кнопки об’єднання немає. Керівник може прочитати призначені записи, але не виконує запитану дію. Вплив: друга дозволена бізнес-роль не може користуватися фічею. Додавання order-admin чи прав на requester як обхід не застосовувалося. Продуктовий код не змінювався.

## Зміни тестів та перевірка коду

[OrderMergeTest](../../../../src/test/java/com/erp/tests/ui/OrderMergeTest.java): виправлено підготовку API-002/UI-004 та негативний API-011. [OrderMergeFixture](../../../../src/main/java/com/erp/fixtures/OrderMergeFixture.java): окрема динамічна H, окремий handlerHead, відновлення requester HEAD перед кожним arrange, підтвердження persisted A/H, окреме seeding stock для READY. Власні динамічні локації; конфігураційні storage IDs та OWNER_1 не використовуються.

Клас уже зареєстрований у order-merge/orders/ui/regression. [Framework156 PASS](framework-results.json), [TestNG](framework-testng.xml). Підтримуваний [runner](../../../../scripts/run_order_merge_dev.ps1) використано з чотирма методами через -Dtest; suite listeners публікації не завантажувалися, TCM синхронізовано явним helper. ERP dev, database/ssh/sweep/автоматичні TCM/Google публікації вимкнені. Ніяких одноразових suite XML не створено. Конкурентний код не змінювався; перегони повторно не запускалися.

## Cleanup та докази

Незалежний read-only verifier підтвердив7 архівованих локацій,2 архівовані ресурси,4 disabled users і12 terminal orders:1 DONE та11 CANCELLED. ACTIVE броней0, stock власних локацій0; власна посилка DELIVERED. [Повний доказ](cleanup-verified.json). Історичні orders/доставка/отримання stock залишаються штатною історією. Чужі дані не очищалися; масовий sweep вимкнений.

[Фактичний TestNG/cleanup/screenshots](order-merge-handler-dev-20261123-05/results.json), [raw TestNG](order-merge-handler-dev-20261123-05/testng.xml), [Allure evidence](role-scope-evidence.json), [рольова інтерпретація початкового прогону](prior-role-results.json). Початкові некоректні рольові перевірки не переписувалися;05 — окремий коректний ретест, який заново підтверджує дефект. Всього у05 збережено6 screenshots.

## SUT, середовище та свіжість

ERP https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server; preflight200/anonymous users-me401. Frontend index-DG-sr3He.js; [версія та SHA256](dev-preflight.json). Production ERP не використовувалася. Час Europe/Kyiv.

Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git; branch codex/planerka, HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; читається cached forgejo/develop c63ef4ddd287e5f31859b363da200b94ad081466. Fetch у цьому уточненні не вдався через прострочені/неправильні credentials: поточна свіжість backend не підтверджена. GitLab origin не підставлявся.

Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git; branch codex/planerka, HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; fetched/read forgejo/develop b2b927371cde9e5d7baaed06fc5ee5d45898362a. Fetch успішний. Checkout/ff обох пропущено через102/78 dirty paths; локальних develop-комітів поза отриманими refs немає; reset/stash/history rewrite не застосовано. [Повний стан](sut-revisions.json). Фактичні HTTP/UI dev результати перевірені незалежно від локального deployment коду.

## TCM

Оновлено REQ-ORD-MERGE AC-01, три рольові кейси зі стабільними ID та parent REQ-ORD AC-11 щодо merge. Типи замовника уточнені в документації обох вимог та передумовах рольових кейсів. Кожен об’єкт прочитано до зміни та перечитано після; інші parent AC й історичні результати збережені. [Фінальна валідація](tcm-final-validation.json). Конектори спрямовані на старі адреси, тому використано актуальні AI API; stage import — підтримуваний autotest API того самого18100 після405. Токени не виводилися.

- Stage: [REQ-ORD-MERGE](http://localhost:18100/features/191), [новий прогін429](http://localhost:18100/test-runs/429).
  - [TC-ORD-MERGE-API-002](http://localhost:18100/test-cases/2307) → FAIL.
  - [TC-ORD-MERGE-UI-004](http://localhost:18100/test-cases/2319) → FAIL.
  - [TC-ORD-MERGE-API-011](http://localhost:18100/test-cases/2336) → PASS.
  - [TC-ORD-MERGE-UI-008](http://localhost:18100/test-cases/2337) → PASS.
- Production: [REQ-ORD-MERGE](http://tcm.local/features/195), [новий прогін342](http://tcm.local/test-runs/342).
  - [TC-ORD-MERGE-API-002](http://tcm.local/test-cases/2388) → FAIL.
  - [TC-ORD-MERGE-UI-004](http://tcm.local/test-cases/2400) → FAIL.
  - [TC-ORD-MERGE-API-011](http://tcm.local/test-cases/2404) → PASS.
  - [TC-ORD-MERGE-UI-008](http://tcm.local/test-cases/2405) → PASS.

Час виконання, статуси4 items і причини обох FAIL збігаються з TestNG. Current AUTO statuses19 кейсів11 PASS/8 FAIL збережені. Артефакти readback: [production](production-tcm-verified.json), [stage](local-tcm-verified.json), [типи замовника production](production-requester-contract-readback.json), [типи замовника stage](local-requester-contract-readback.json).

Робота агента щодо підтвердженої прив’язки ролі завершена. Стан продукту — дефект права керівника Локації збору підтверджений; успішне об’єднання цією роллю не перевірене через403. Нове уточнення типів замовника враховане в даних/контракті; окрема регресія заборонених create-типів та повна ERP-регресія не запускалися.

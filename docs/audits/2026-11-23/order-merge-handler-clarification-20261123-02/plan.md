# Уточнення ролі керівника локації-обробника

Джерело: уточнення користувача23.11.2026 після списку FAIL: «мається на увазі локації обробника замовлень».

У початковій fixture джерела мають storage=A, destination=pointA, gatheringStorage=null. Роль HEAD надана на A. Отже, ці дані не відокремлюють локацію замовника від локації-обробника. TC-ORD-MERGE-API-002 та UI-004 фактично FAIL, але висновок про дефект керівника саме обробника потребує коректного ретесту. Історичні результати не переписуються.

Користувач підтвердив «так»: локація-обробник — поле «Локація збору» (gatheringStorage). Позитивний HEAD має лише роль на окремій призначеній H, негативний HEAD — лише на requester A. Обидва джерела IN_PROGRESS, бо штатне призначення збору доступне після take-work. Очікування merge200 не послаблюється через наявний NEW-only дефект.

Заплановано відокремити requester та handler; head має лише роль на handler, без grant на requester. Перевірити actual GET належності замовлень обробнику, scoped grants, видимість у workspace handler та прямий merge з реальним storageId requester. Контрольний head лише requester не повинен отримувати права обробника. Exact owned fixtures/cleanup, підтримуваний runner, framework suite, новий прогін і readback обох TCM.

## Код та свіжість

Backend Forgejo fetch у цьому уточненні відхилено: Credentials are incorrect or have expired. GitLab origin не використовувався. Читається раніше отриманий forgejo/develop c63ef4ddd287e5f31859b363da200b94ad081466; поточна свіжість backend не підтверджена. Backend HEAD6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, codex/planerka,102 dirty paths, checkout не змінювався.

Frontend Forgejo fetch успішний, develop b2b927371cde9e5d7baaed06fc5ee5d45898362a; HEAD06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, codex/planerka,78 dirty paths, checkout не змінювався. Код читається через git show/grep отриманого ref.

Forgejo URLs: https://forgejo.faita.army/CandyShop/candyshop-backend.git та https://forgejo.faita.army/CandyShop/candyshop-frontend.git.

## AC → TC → метод → запланований результат

- AC-01 → API-002 → handlerLocationHeadCanMerge: HEAD лише H, обидва джерела requester A/gathering H; реальний body storageId=A; очікується200 та правильний persisted результат.
- AC-01 → UI-004 → handlerHeadSeesMergeControls: workspace H, обидва призначені джерела видимі, merge CTA/checkbox/enabled при2.
- AC-01 → API-011 → handlerHeadCannotMergeOutsideGrantedLocation: HEAD лише requester A, handler H; очікується403 та незмінні orders/comments/count/stock.
- Суміжна регресія → UI-008 → deliveryStartedCannotMergeThroughApiOrUi: перевірка READY/seed/parcel/cleanup після розділення створення H та stock seeding у fixture.
- Framework suite та RegressionSuiteCompletenessTest після Java-змін. Решта15 попередніх кейсів не повторюються без потреби. Конкурентний код не змінюється, поточне уточнення — RBAC та ізольована підготовка.

## Обмеження типу замовника

Користувач уточнив: FLY_POINT та CREW не створюють замовлення. Дані поточного ретесту відповідають цьому правилу: requester7260 має kind=LOCATION, усі12 create requests мають storageId7260; fly point7262 — лише destination. Екіпажів немає. Доказ requester-type-evidence.json; негативне тестування створення для заборонених типів не заявляється виконаним.

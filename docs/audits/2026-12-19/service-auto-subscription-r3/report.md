# Автопідписка керівників служб — погоджений контракт, dev r3

**Історичний контракт.** Під час виконання користувач уточнив, що прив'язка
автопідписки до «Менеджер служби» правильна. Це скасувало попереднє
очікування автопідписки від «Керівник локації». Нижче збережений предмет
цього історичного запуску; його рольові FAIL не є продуктовим дефектом
актуального контракту. Фінальна перевірка — окремий dev-r4.
[Код на момент виконання](test-source-at-execution.md).

Дата: 19.12.2026, Europe/Kyiv. ERP dev:
`https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Production ERP не тестувався. Історія попередніх r1/r2 збережена
[окремо](../service-auto-subscription-r1/report.md).

## Погоджена поведінка

Користувач підтвердив: **«Керівник локації» на службі**, допустиме автоматичне
створення підписки під час першого входу. Тест призначає лише цю штатну роль,
без «Менеджера служби», прямих permission grants або POST підписок.

Очікуємо шість подій підсистеми «Запити на службу»:
`equipment_service_request_created`, `_cancelled`, `_accepted`, `_rejected`,
`_comment`, `_comment_location`. Область кожної підписки — лише служби,
на яких призначено штатну роль; не parent, фізична або чужа служба.
Повторний вхід не створює дублів. Новий запит до A доставляється лише A.

Код вважається доказом реалізації, а не джерелом зміни очікувань.
Рольовий контракт не підміняється «Менеджером служби» для PASS.

## Джерела і свіжість

| SUT | Forgejo URL | Checkout | Отриманий і прочитаний develop |
|---|---|---|---|
| Backend `../tk` | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; 102 dirty entries | fetch успішний; `95fb2fcbca2021196264ed01b66856eb5e4164b7`; `git show/grep forgejo/develop` |
| Frontend `../tk-ui` | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; 78 dirty entries | fetch успішний; `41d25c31f4c184c614a2d65963ed42423e9506d6`; `git show forgejo/develop` |

Локальні develop: backend `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`,
0 локальних / 493 віддалених комітів; frontend
`3d7bbc089eb320b8918e7a43f79492023f13a836`, 0 / 590.
Checkout не оновлювали через локальні зміни. GitLab origin не використовували.
Попередній frontend fetch мав auth failure; у цьому продовженні fetch успішний.

Backend: `RoleSubscriptionRules`, `RoleSubscriptions`,
`WebPushRecipientListener`, SQL `R__notification_equipment_service_request`,
раніше прочитані `ServiceManagerSubscriptionListener` та `NotificationFacade`.
Frontend: `GrantDialog`, раніше `UserCreatePage`/`UserForm` на тому самому SHA.
Фактичний deploy визначаємо через ERP API, не з локального коду.

## План і трасування

| AC | TC | Метод `ServiceAutoSubscriptionTest` | Статус перед запуском |
|---|---|---|---|
| AC-14: автоматичні persisted підписки, ізоляція A/B | TC-NOTIF-SERVICE-AUTO-001 | `serviceLocationHeadIsSubscribedOnFirstLogin` | PLANNED |
| AC-15: без ролей, контроль незмінний | TC-NOTIF-SERVICE-AUTO-002 | `newUserWithoutServiceRoleIsNotSubscribed` | PLANNED, r2 PASS |
| AC-15: фізична локація без служби | TC-NOTIF-SERVICE-AUTO-003 | `physicalLocationHeadIsNotSubscribedToServiceRequests` | PLANNED, r2 PASS |
| AC-16: дві служби, повторний вхід, один recipient | TC-NOTIF-SERVICE-AUTO-004 | `repeatedLoginKeepsTwoServiceSubscriptionsUnique` | PLANNED |
| AC-16: сумісні concurrent grants A/B | TC-NOTIF-SERVICE-AUTO-005 | `concurrentServiceGrantsPreserveBothScopes` | PLANNED |
| AC-14: доставка без ручного subscribe | TC-NOTIF-SERVICE-AUTO-006 | `newRequestReachesOnlyItsServiceHeadWithoutManualSubscription` | PLANNED |
| AC-02: суміжний каталог шаблонів | TC-NOTIF-010 | `NotificationTemplateTest#getTemplatesContainsSeededCodes` | PLANNED, r2 PASS |

Suite: `service-auto-subscription.xml`; клас також у `notifications.xml`,
`equipment-service-requests.xml` та `regression.xml`.
Запуск: `scripts/run_equipment_service_requests_dev.ps1 -RunId service-auto-subscription-dev-r3 -Suite service-auto-subscription`.
TCM/Sheets listeners вимкнено в runner, фактичні результати синхронізуються
через AI API після перевірки TestNG XML. Одноразових suite XML немає.

Fixtures створюють власні parent/A/B/physical та профілі. Для доставки
використано `EquipmentServiceRequestFixture` → `EquipmentBulkEditFixture`
→ `EquipmentQuantityFixture`, у якому parent/target/control/supplier
також динамічні. Фіксовані IDs/OWNER_1/config location IDs не використовуються.

У TC-001 поєднано персональний GET та незалежний ADMIN GET підписок
того самого WEB_PUSH recipient. Після 12-секундного bounded очікування
перевіряється фактичний останній snapshot; відсутність підписки дає FAIL,
не SKIP. Soft assertions дозволяють зібрати докази обох служб/ролей.

## Конкурентність і межі

Ризик — втрачена область підписки за сумісних одночасних grants A/B.
TC-005 використовує прогріту ADMIN-сесію, два реальні POST grants,
barrier/latch і перевірку перекриття клієнтських HTTP інтервалів.
Перевіряються обидва grants, точні підписки й незмінний контроль.
Це не доказ перекриття транзакцій БД. Окремого накладання browser OAuth
першого входу на grant не інструментовано; перевіряються обидва послідовні
порядки та concurrent grant/grant. Stock, reservation і shared numbering
автопідписка не змінює.

## Результати

Історичний ERP r3: **4 PASS / 3 FAIL / 0 SKIP**, configuration failures 0.
FAIL у TC-001/004/005: під попередньою роллю «Керівник локації» підписки
служби не створилися. Після останнього уточнення користувача це очікувана
відмінність ролей, а не продуктовий дефект. TC-002/003/006 і TC-NOTIF-010 PASS.
Framework r3: **193 PASS / 0 FAIL / 0 SKIP**, completeness PASS.
[ERP докази](service-auto-subscription-dev-r3-evidence.md),
[framework](service-auto-subscription-framework-r3-evidence.md).

## Cleanup

Кожен метод виконує cleanup навіть на FAIL: тільки власні підписки,
WEB_PUSH recipients DISABLED, користувачі disabled, локації archived,
підтвердження повторним GET. У delivery case запити скасовуються,
створені отримання/майно/моделі/категорія прибираються штатною фікстурою
з readback; fixture завжди завершується перед cleanup користувачів служби.
Suite orphan sweep вимкнено. Усі 6 cleanup hooks PASS; шість primary
readback manifests без помилок. Додатковий cleanup delivery fixture також PASS.

## TCM

Production `http://tcm.local`, stage `http://localhost:18100`, project 1.
Використовується AI API за явними адресами; локальні MCP URL застарілі.
REQ-NOTIF AC-14/15/16 та TC-001…006 синхронізовано за погодженим контрактом,
з GET до/після зміни. Старі прогони збережені.

- [Production REQ-NOTIF](http://tcm.local/projects/1?feature=90),
  [TC-001](http://tcm.local/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-001).
- [Stage REQ-NOTIF](http://localhost:18100/projects/1?feature=90),
  [TC-001](http://localhost:18100/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-001).
- [Production contract readback](production-contract-readback.md),
  [stage contract readback](stage-contract-readback.md).

Історичні фактичні результати синхронізовано й перевірено GET:
[production run 822](http://tcm.local/test-runs/822),
[stage run 494](http://localhost:18100/test-runs/494).
Назва прогону прямо містить позначку superseded location-head contract.
[Production readback](production-service-auto-subscription-dev-r3-run-readback.md),
[stage readback](stage-service-auto-subscription-dev-r3-run-readback.md).

## Активи

- [Автотести](../../../../src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java)
- [Фікстура](../../../../src/main/java/com/erp/fixtures/ServiceAutoSubscriptionFixture.java)
- [Погоджена вимога](../../../REQ-NOTIF-notifications.md)
- [Suite](../../../../src/test/resources/suites/service-auto-subscription.xml)
- [TCM sync/collect](../../../../scripts/sync_tcm_service_auto_subscription.py)
- Повні machine TestNG/Allure/logs: `target/service-auto-subscription-dev-r3/`
  та `target/service-auto-subscription-framework-r3/`.

UI вигляд перемикачів не входить до цього контракту про автоматичне збереження.
Доставка перевіряється реальним browser notification API зі збереженням кожної
відповіді destructive endpoint; screenshot UI не підміняє цю перевірку.
Повну ERP-регресію не запускали; суміжна регресія — шаблони й доставка.

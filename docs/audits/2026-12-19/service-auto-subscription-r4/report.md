# Автопідписка «Менеджера служби» — ERP dev

19.12.2026, Europe/Kyiv. Endpoint перевірено runner і логом:
frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Production ERP не тестували. **Роботу завершено в погодженому scope.**
Стан продукту: перевірені AC-14/15/16 проходять на dev;
підтверджених дефектів за чинним контрактом не виявлено.

## Остаточний контракт

Останнє явне уточнення користувача: **прив'язка автопідписки до
«Менеджер служби» є правильною поведінкою**. Воно замінило попередню
домовленість про автоматичну підписку лише від «Керівник локації».
Створення підписки під час першого входу дозволене.

Основні позитивні тести призначають тільки штатний «Менеджер служби»
на власній службі, без ручних permission grants або POST підписок.
Інтеграційна доставка перевіряється для користувача з двома штатними ролями:
«Керівник локації» дає розгляд запитів, «Менеджер служби» — автопідписку.

Шість подій: `equipment_service_request_created`, `_cancelled`, `_accepted`,
`_rejected`, `_comment`, `_comment_location`. Персональний GET та незалежний
ADMIN GET того самого WEB_PUSH recipient повинні підтвердити рівно одну
підписку на кожну подію й точну область власних служб. Контрольні користувачі
та локації не змінюються. Повторний вхід не створює дублів.

## Трасування покриття

| AC | TC | Метод `ServiceAutoSubscriptionTest` | Фактичний результат |
|---|---|---|---|
| AC-14: перший вхід, persisted підписки й ізоляція A/B | TC-NOTIF-SERVICE-AUTO-001 | `serviceManagerIsSubscribedOnFirstLogin` | r4 PASS; r5 PASS із точним snapshot першого входу |
| AC-15: без ролей, контроль незмінний | TC-NOTIF-SERVICE-AUTO-002 | `newUserWithoutServiceRoleIsNotSubscribed` | r4 PASS |
| AC-15: фізична локація без служби | TC-NOTIF-SERVICE-AUTO-003 | `physicalLocationHeadIsNotSubscribedToServiceRequests` | r4 PASS |
| AC-16: дві служби, повторний вхід, один recipient | TC-NOTIF-SERVICE-AUTO-004 | `repeatedLoginKeepsTwoServiceSubscriptionsUnique` | r4 PASS; r5 PASS із точним snapshot першого входу |
| AC-16: сумісні concurrent grants A/B | TC-NOTIF-SERVICE-AUTO-005 | `concurrentServiceGrantsPreserveBothScopes` | r4 PASS |
| AC-14: доставка без ручного subscribe | TC-NOTIF-SERVICE-AUTO-006 | `newRequestReachesOnlyItsServiceHeadWithoutManualSubscription` | r4 PASS |
| AC-15: тільки керівник на службі без менеджера | TC-NOTIF-SERVICE-AUTO-007 | `serviceLocationHeadWithoutManagerDoesNotTriggerSubscription` | r4 PASS |
| AC-02, суміжна регресія | TC-NOTIF-010 | `NotificationTemplateTest#getTemplatesContainsSeededCodes` | r4 PASS |

## Виконання і докази

Підтримуваний suite `service-auto-subscription.xml`, runnable клас також
зареєстрований у `regression.xml`, `notifications.xml` та
`equipment-service-requests.xml`. Runner:
`scripts/run_equipment_service_requests_dev.ps1 -RunId service-auto-subscription-dev-r4 -Suite service-auto-subscription`.
TCM/Sheets listeners у runner вимкнені; фактичні результати публікуються
AI API після перевірки TestNG XML. Попередні прогони не перезаписуються.

Повний r4: **8 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
Framework r4: **193 PASS / 0 FAIL / 0 SKIP**, completeness PASS.
[ERP доказ](service-auto-subscription-dev-r4-evidence.md),
[framework доказ](service-auto-subscription-framework-r4-evidence.md).

Точковий r5 перевіряє TC-001/004 після додавання ADMIN snapshot безпосередньо
після password bootstrap першого входу, ще до API session binding, яке
повторно авторизує клієнта. Так момент створення перевіряється незалежно
від другого входу. Решта сценаріїв не змінювалася; повтор обмежений двома
зачепленими методами через підтримуваний runner з `-Dtest=Class#method+method`.
R5: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures 0.
Три незалежні ADMIN snapshots (менеджери A/B та менеджер одразу A+B)
містять шість підписок із точними областями ще до API binding/login.
[R5 докази](service-auto-subscription-dev-r5-evidence.md).
Фінальний framework r5: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0,
`RegressionSuiteCompletenessTest` PASS.
[Framework r5](service-auto-subscription-framework-r5-evidence.md).
Відсутня підписка після bounded 12с очікування дає FAIL очікуваної поведінки.

Конкурентність: прогріта ADMIN-сесія, два одночасні POST grants до одного
нового користувача на A/B, barrier і перевірка реального перекриття
клієнтських HTTP інтервалів. Обидва grants, точні підписки й контроль
перевіряються повторними GET. Перекриття транзакцій БД не доводиться.
Окремого накладання першого browser OAuth входу на grant не інструментовано;
перевіряються порядки grant→first-login і first-login→grant та concurrent
grant/grant. Ризик stock/reservation/shared numbering для підписки відсутній.

Доставка: зберігаються всі відповіді destructive browser endpoint протягом
15с, A має отримати рівно одне повідомлення з request_id, B — нуль.
PASS доставки окремо не доводить збереження підписки.
UI вигляд перемикачів не входить до вимоги про автоматичне збереження.
Повну ERP-регресію не запускали; суміжне покриття — каталог і доставка.
Область цього контракту — прямі LOCATION grants на створених службах.
SUBTREE/ALL, міграція старих користувачів, відкликання ролі та збереження
ручного opt-out не входять у цю перевірку створення користувача.

## Дані та cleanup

Кожен тест створює власні parent/A/B/physical і профілі через fixtures.
Для доставки `EquipmentQuantityFixture` створює додаткові власні
root/target/control/supplier, категорію та майно. Перевірено відсутність
прихованих config location IDs/OWNER_1 у цьому ланцюжку helpers.

Cleanup r4: усі **7 hooks PASS**, readback manifests без помилок.
11 профілів disabled, 28 основних локацій archived, отримувачі DISABLED,
їхні підписки видалені. У delivery fixture ще 6 локацій архівовано,
дві одиниці 4695/4696 прибрано, запит 139 скасовано, отримання/моделі/
категорію очищено. Обидва додаткові manifests мають errors=0.
[Маніфести](service-auto-subscription-dev-r4-evidence.md).

Cleanup виконується на FAIL: свої підписки видалено, recipients DISABLED,
профілі disabled, локації archived із повторним GET. Delivery fixture
скасовує свої запити та прибирає отримання/майно/моделі/категорію;
виконується до cleanup користувачів служби. Suite orphan sweep вимкнено.
Cleanup r5: обидва hooks PASS, 3 профілі disabled, 8 локацій archived,
отримувачі DISABLED, підписки видалені; всі повторні GET/assert PASS,
маніфести без помилок. [R5 маніфести](service-auto-subscription-dev-r5-evidence.md).

## Джерела

Forgejo fetch обох SUT успішний у цьому продовженні; dirty checkout не змінено.

| SUT | Forgejo | Checkout branch / SHA | Отриманий і прочитаний develop |
|---|---|---|---|
| Backend `../tk` | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, dirty | `95fb2fcbca2021196264ed01b66856eb5e4164b7` |
| Frontend `../tk-ui` | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, dirty | `41d25c31f4c184c614a2d65963ed42423e9506d6` |

Локальні develop: backend `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`
(0 локальних / 493 віддалених комітів), frontend
`3d7bbc089eb320b8918e7a43f79492023f13a836` (0 / 590).
Читання через `git show/grep forgejo/develop`; checkout/merge не виконували.
GitLab origin не підміняв Forgejo. Продуктовий код не редагували.

Backend прочитано: `RoleSubscriptionRules`, `RoleSubscriptions`,
`WebPushRecipientListener`, `UserNotificationFacade`, `ServiceRequestRecipients`,
SQL `R__notification_equipment_service_request`, раніше
`ServiceManagerSubscriptionListener`, `NotificationFacade`.
Frontend: `GrantDialog`, раніше `UserCreatePage`/`UserForm` на тому самому SHA.
Джерело очікувань — останнє погодження користувача; deployment перевіряється API.

## TCM та історія

Production `http://tcm.local`, stage `http://localhost:18100`, project 1.
Застосовано AI API з явними адресами (MCP локально налаштовані на старі URL).
Tokens не виводяться. REQ-NOTIF AC-14/15/16 та TC-001…007 оновлено
за останнім погодженням, із GET до/після зміни.

- [Production REQ](http://tcm.local/projects/1?feature=90),
  [TC-001](http://tcm.local/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-001),
  [TC-007](http://tcm.local/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-007).
- [Stage REQ](http://localhost:18100/projects/1?feature=90),
  [TC-001](http://localhost:18100/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-001),
  [TC-007](http://localhost:18100/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-007).
- [Production contract](production-contract-readback.md),
  [stage contract](stage-contract-readback.md).
- r4: [production run 823](http://tcm.local/test-runs/823),
  [stage run 495](http://localhost:18100/test-runs/495).
  Вісім PASS, environment=dev, зв'язки кейсів та executionStatus перевірено GET:
  [production readback](production-service-auto-subscription-dev-r4-run-readback.md),
  [stage readback](stage-service-auto-subscription-dev-r4-run-readback.md).
- r5: [production run 824](http://tcm.local/test-runs/824),
  [stage run 496](http://localhost:18100/test-runs/496).
  Два PASS прив'язані до dev; виконання і поточні executionStatus перевірено GET:
  [production readback](production-service-auto-subscription-dev-r5-run-readback.md),
  [stage readback](stage-service-auto-subscription-dev-r5-run-readback.md).
- Фінальна звірка всіх семи ACTIVE automated кейсів, AC-14/15/16,
  незмінності обох збережених прогонів та cleanup/framework доказів:
  [production](production-final-readback.md), [stage](stage-final-readback.md).

[r3](../service-auto-subscription-r3/report.md) виконував попередній контракт
«Керівник локації» під час його зміни користувачем. Його FAIL не є дефектом
нового контракту. Збережено код на момент виконання, результати й cleanup;
r4 є окремим прогоном за «Менеджер служби». r1/r2 лишаються історією
незалежних негативних перевірок.

## Код

- [Тести](../../../../src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java)
- [Фікстура](../../../../src/main/java/com/erp/fixtures/ServiceAutoSubscriptionFixture.java)
- [Вимога](../../../REQ-NOTIF-notifications.md)
- [Suite](../../../../src/test/resources/suites/service-auto-subscription.xml)
- [TCM sync/collect](../../../../scripts/sync_tcm_service_auto_subscription.py)
- Повні TestNG/Allure/logs: `target/service-auto-subscription-dev-r4/`,
  `target/service-auto-subscription-dev-r5/` та
  `target/service-auto-subscription-framework-r5/`.
  Framework r5 використовує скомпільовані класи dev-r5 з окремими reports/
  Allure/logs; попередні ERP результати не перезаписані.

Перед завершенням: усі релевантні AC мають фактичні результати та докази;
обрана суміжна регресія пройдена, framework/completeness пройдені,
cleanup підтверджено, REQ/AC/TC та прогони синхронізовано в обох TCM.

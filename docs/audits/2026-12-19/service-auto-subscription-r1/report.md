# Автопідписка керівників служб на «Запити на службу»

Дата: 19.12.2026, Europe/Kyiv. ERP: **dev**, frontend
`https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`.
Production ERP не тестувався. Статус роботи: **частково виконано**;
основний позитивний контракт очікує уточнення системної ролі.

## Контракт і межі висновку

Запит користувача: автоматично підписувати керівників служб на вебсповіщення
«Запити на службу» при створенні користувача служби. У чинній документації
`REQ-EQU-SREQ` керівник служби — штатний «Керівник локації» на службі.
Отриманий backend реалізує автопідписку для `service-manager`
(«Менеджер служби»). Це різні ролі. Очікування не переписано під код.
Питання користувачу: яка саме системна роль має отримувати автопідписку —
«Менеджер служби», «Керівник локації» на службі чи обидві.

Незалежна частина: новий користувач без ролей і керівник лише фізичної локації
без доступу до служб не повинні отримувати підписку на запити служб.
Додано два runnable API-тести з browser OAuth login, повторним GET,
ізоляцією та cleanup. У тестах не викликається POST підписки.

Позитивний сценарій, повний перелік підписок підсистеми, точна область своєї
служби, два керівники, повторний вхід без дублів, доставка нового запиту,
порядки grant→first-login і first-login→grant та їхня конкурентна взаємодія
ще не перевірені. Момент матеріалізації підписки до/після першого входу
потребує погодженого трактування вимоги «при створенні».
UI-відображення перемикачів та доставка через дзвіночок не перевірялися.

## Актуальність джерел

| Репозиторій | Forgejo URL | Checkout | Отриманий/доступний develop | Що прочитано |
|---|---|---|---|---|
| Backend `../tk` | https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka`, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, dirty | fetch успішний, `8e991c15494ef4a8a141b99e39c1b5c552ef5548` | `git show/grep forgejo/develop` на `8e991c15494ef4a8a141b99e39c1b5c552ef5548` |
| Frontend `../tk-ui` | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka`, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, dirty | fetch неуспішний: credentials incorrect/expired; попередній ref `41d25c31f4c184c614a2d65963ed42423e9506d6` | `git show forgejo/develop` на `41d25c31f4c184c614a2d65963ed42423e9506d6`; свіжість не підтверджена |

Локальна backend develop: `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`,
порівняння з отриманим ref: 0 локальних / 492 віддалених комітів.
Локальна frontend develop: `3d7bbc089eb320b8918e7a43f79492023f13a836`,
порівняння з доступним ref: 0 локальних / 590 віддалених комітів.
Через dirty checkout гілки не перемикалися, merge не виконувався.
GitLab origin не використовувався як джерело актуальності.

Прочитано backend `RoleSubscriptionRules`, `RoleSubscriptions`,
`ServiceManagerSubscriptionListener`, `WebPushRecipientListener` references,
`NotificationFacade`, `ServiceRequestNotificationListener`,
`V276__role_notification_subscriptions.sql`, `SystemRoles`.
Frontend: `UserCreatePage`, `UserForm`, `GrantDialog`.
Створення профілю та видача grant — окремі клієнтські дії.
Локальний код не доводить deployment на dev.

## Трасування AC → TC → метод → результат

| AC | TC | Автотест/метод | Результат і доказ |
|---|---|---|---|
| AC-14, основний позитив | заплановано | ще не реалізовано через суперечність ролей | BLOCKED: потрібне підтвердження ролі та моменту підписки |
| AC-15, без ролей та ізоляція контролю | TC-NOTIF-SERVICE-AUTO-002 | `ServiceAutoSubscriptionTest#newUserWithoutServiceRoleIsNotSubscribed` | r1 SKIP, DNS до створення локації; r2 PASS, [доказ](service-auto-subscription-dev-r2-evidence.md) |
| AC-15, фізична локація без служби | TC-NOTIF-SERVICE-AUTO-003 | `ServiceAutoSubscriptionTest#physicalLocationHeadIsNotSubscribedToServiceRequests` | r1 SKIP, DNS до створення локації; r2 PASS, [доказ](service-auto-subscription-dev-r2-evidence.md) |
| AC-02, суміжна регресія | TC-NOTIF-010 | `NotificationTemplateTest#getTemplatesContainsSeededCodes` | r2 PASS, [доказ](service-auto-subscription-dev-r2-evidence.md) |

Новий клас включено до `notifications.xml`, `equipment-service-requests.xml`
та `regression.xml`. Для цільового діагностичного запуску використано
підтримуваний runner із `-Dtest`, без suite listeners; результати TCM
імпортовано окремо за фактичним TestNG XML. Одноразових suite XML немає.

Ризик конкурентності: перетин first-login (асинхронний WEB_PUSH recipient)
та role grant може вплинути на автопідписку. Процедуру concurrency.md
прочитано; сценарій чекає уточнення бізнес-ролі. Негативні сценарії
працюють із різними новими профілями та не змінюють grant під час входу.

## Прогони та перевірка фреймворку

- `service-auto-subscription-dev-r1`: 0 PASS / 0 FAIL / 2 SKIP тестових
  методів; два configuration FAIL у `arrange` через
  `net::ERR_NAME_NOT_RESOLVED` під час admin login. До створення першої
  локації не дійшло, тестових сутностей цей запуск не створив.
- `service-auto-subscription-framework-r1`: **193 PASS / 0 FAIL / 0 SKIP**.
  `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`
  — PASS. Попередження cleanup у framework suite належать mock-сценаріям.
- `service-auto-subscription-dev-r2`: **3 PASS / 0 FAIL / 0 SKIP**,
  configuration failures 0. Повтор поза DNS sandbox + каталог шаблонів.
  [Результати та cleanup](service-auto-subscription-dev-r2-evidence.md).
- `service-auto-subscription-framework-r2`: фінальний код,
  **193 PASS / 0 FAIL / 0 SKIP**, configuration failures 0,
  `RegressionSuiteCompletenessTest` PASS.
  [Доказ](service-auto-subscription-framework-r2-evidence.md).
  Використано скомпільовані класи dev-r2 з окремими reports/Allure/logs
  у `target/service-auto-subscription-framework-r2/`; попередні ERP XML збережені.

Configuration failure не оголошується дефектом ERP. Підтверджених продуктових
дефектів за цими прогонами немає. AC-15 підтверджено, основний AC-14
не виконано; це не висновок про готовність фічі. Повну ERP-регресію не запускали.

## Cleanup

r1: cleanup hooks PASS, створених даних немає через помилку авторизації
до першого POST локації. r2: обидва cleanup hooks PASS, 3 власні користувачі
деактивовані, 8 створених локацій архівовані, підписки власних отримувачів
видалено, отримувачів вимкнено. Всі відповідні повторні GET/assert PASS.
Локації: 20123–20130. [Маніфест](service-auto-subscription-dev-r2-evidence.md).
Фікстура відстежує власні профілі, parent, дві служби та фізичну локацію;
видаляє підписки лише своїх отримувачів, вимикає отримувачів,
деактивує профілі й архівує локації з повторним GET.
Suite orphan sweep вимкнено, сторонні дані не очищаються.

## TCM

MCP endpoints у локальній конфігурації застарілі (`localhost:8100`,
`tcm.lab`), тому використано AI API за потрібними явними endpoint:
production `http://tcm.local`, stage `http://localhost:18100`, project 1.
Tokens у звіт/логи не включено. До змін виконано пошук і читання, після — GET.

Додано незалежний AC-15 і два автоматизовані кейси до чинної REQ-NOTIF;
попередні AC/рольовий контракт та історія прогонів збережені.
Основний AC-14 поки є лише локальним планом, а не погодженим рольовим AC TCM.

- [Production REQ-NOTIF](http://tcm.local/projects/1?feature=90),
  [кейс 002](http://tcm.local/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-002),
  [кейс 003](http://tcm.local/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-003),
  [r1 — 820](http://tcm.local/test-runs/820),
  [r2 — 821](http://tcm.local/test-runs/821).
- [Stage REQ-NOTIF](http://localhost:18100/projects/1?feature=90),
  [кейс 002](http://localhost:18100/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-002),
  [кейс 003](http://localhost:18100/test-cases/by-test-id/TC-NOTIF-SERVICE-AUTO-003),
  [r1 — 492](http://localhost:18100/test-runs/492),
  [r2 — 493](http://localhost:18100/test-runs/493).

Збережені GET: [production contract](production-contract-readback.md),
[stage contract](stage-contract-readback.md),
[production r1](production-service-auto-subscription-dev-r1-run-readback.md),
[stage r1](stage-service-auto-subscription-dev-r1-run-readback.md),
[production r2](production-service-auto-subscription-dev-r2-run-readback.md),
[stage r2](stage-service-auto-subscription-dev-r2-run-readback.md).
REQ/AC, кейси, обидва історичні прогони й поточні executionStatus перевірено GET
в обох TCM. У r2 також синхронізовано фактичний PASS суміжного TC-NOTIF-010.

## Код і докази

- [Тести](../../../../src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java)
- [Фікстура](../../../../src/main/java/com/erp/fixtures/ServiceAutoSubscriptionFixture.java)
- [Вимога](../../../REQ-NOTIF-notifications.md)
- [TCM sync](../../../../scripts/sync_tcm_service_auto_subscription.py)
- TestNG/Allure/logs: `target/service-auto-subscription-dev-r1/`,
  `target/service-auto-subscription-dev-r2/`,
  `target/service-auto-subscription-framework-r1/`.
- [Стислий протокол r1](service-auto-subscription-dev-r1-evidence.md),
  [r2](service-auto-subscription-dev-r2-evidence.md),
  [framework r1](service-auto-subscription-framework-r1-evidence.md),
  [framework r2](service-auto-subscription-framework-r2-evidence.md).

Питання про допустимість створення підписки під час першого входу також
надіслано користувачу; відповідь ще не отримана. Підставу паузи задає
`test-feature`: «За суперечності між вимогами або неясності очікування уточни
спірну частину до написання assert і продовжуй незалежні перевірки».

Для продовження потрібне уточнення ролі й моменту підписки; для повного фінального висновку —
позитивний сценарій, область служби, ідемпотентність/конкурентність,
фактичні результати, cleanup та їх синхронізація TCM.

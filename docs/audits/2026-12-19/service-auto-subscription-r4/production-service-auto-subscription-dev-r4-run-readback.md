# production-service-auto-subscription-dev-r4-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 823,
    "name": "AUTO service-auto-subscription-dev-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 140,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:52:42.833451",
    "completedAt": "2026-12-19T08:52:43.275786",
    "createdAt": "2026-12-19T08:52:42.833567",
    "items": [
      {
        "id": 23033,
        "testId": "TC-NOTIF-010",
        "title": "Актуальний каталог шаблонів сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-010",
        "executedAt": "2026-12-19T10:52:09"
      },
      {
        "id": 23034,
        "testId": "TC-NOTIF-SERVICE-AUTO-001",
        "title": "Менеджер служби автоматично підписаний після першого входу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-001",
        "executedAt": "2026-12-19T10:51:29"
      },
      {
        "id": 23035,
        "testId": "TC-NOTIF-SERVICE-AUTO-002",
        "title": "Новий користувач без ролей не отримує підписку на запити служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-002",
        "executedAt": "2026-12-19T10:49:40"
      },
      {
        "id": 23036,
        "testId": "TC-NOTIF-SERVICE-AUTO-003",
        "title": "Керівник фізичної локації без доступу до служб не отримує підписку служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-003",
        "executedAt": "2026-12-19T10:50:12"
      },
      {
        "id": 23037,
        "testId": "TC-NOTIF-SERVICE-AUTO-004",
        "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-004",
        "executedAt": "2026-12-19T10:50:36"
      },
      {
        "id": 23038,
        "testId": "TC-NOTIF-SERVICE-AUTO-005",
        "title": "Конкурентні grants керівника на A/B зберігають обидві області підписок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-005",
        "executedAt": "2026-12-19T10:47:34"
      },
      {
        "id": 23039,
        "testId": "TC-NOTIF-SERVICE-AUTO-006",
        "title": "Новий запит доставляється тільки своєму керівнику без ручної підписки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-006",
        "executedAt": "2026-12-19T10:48:13"
      },
      {
        "id": 23040,
        "testId": "TC-NOTIF-SERVICE-AUTO-007",
        "title": "Керівник локації на службі без Менеджер служби не запускає автопідписку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-007",
        "executedAt": "2026-12-19T10:51:06"
      }
    ]
  },
  "cases": [
    {
      "id": 3115,
      "testId": "TC-NOTIF-SERVICE-AUTO-005",
      "title": "Конкурентні grants керівника на A/B зберігають обидві області підписок",
      "description": "Новий користувач без ролей проходить перший login. Прогріти ADMIN auth; barrier → два одночасні POST grants штатного Менеджер служби на A/B. Зберегти HTTP timings/responses і перевірити overlap, grants, GET персональних та ADMIN підписок.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#concurrentServiceGrantsPreserveBothScopes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "Обидва POST 200, збережено два штатні grants без прямих permission keys. Шість підписок рівно з A/B та без дублів. Контрольний користувач без ролей незмінний. Клієнтське перекриття не доводить перекриття БД.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:47:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1373,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий користувач без ролей проходить перший login. Прогріти ADMIN auth; barrier → два одночасні POST grants штатного Менеджер служби на A/B. Зберегти HTTP timings/responses і перевірити overlap, grants, GET персональних та ADMIN підписок.",
          "expectedText": "Обидва POST 200, збережено два штатні grants без прямих permission keys. Шість підписок рівно з A/B та без дублів. Контрольний користувач без ролей незмінний. Клієнтське перекриття не доводить перекриття БД."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.644609",
      "updatedAt": "2026-12-19T08:52:43.185566"
    },
    {
      "id": 3116,
      "testId": "TC-NOTIF-SERVICE-AUTO-006",
      "title": "Новий запит доставляється тільки своєму керівнику без ручної підписки",
      "description": "Нові користувачі з двома штатними ролями Керівник локації + Менеджер служби на власній A/B проходять перший login. ADMIN створює реальний запит на A з власним майном фізичної локації. 15с зберігати всі відповіді destructive browser endpoint; повторний GET request/equipment/control.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#newRequestReachesOnlyItsServiceHeadWithoutManualSubscription",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "A отримав рівно одне повідомлення з request_id; B — нуль. Request NEW, майно й контроль незмінні. Ручних підписок немає. PASS доставки не замінює перевірку persisted підписки TC-001.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:48:13",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1372,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Нові користувачі з двома штатними ролями Керівник локації + Менеджер служби на власній A/B проходять перший login. ADMIN створює реальний запит на A з власним майном фізичної локації. 15с зберігати всі відповіді destructive browser endpoint; повторний GET request/equipment/control.",
          "expectedText": "A отримав рівно одне повідомлення з request_id; B — нуль. Request NEW, майно й контроль незмінні. Ручних підписок немає. PASS доставки не замінює перевірку persisted підписки TC-001."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.871929",
      "updatedAt": "2026-12-19T08:52:43.232534"
    },
    {
      "id": 3111,
      "testId": "TC-NOTIF-SERVICE-AUTO-002",
      "title": "Новий користувач без ролей не отримує підписку на запити служби",
      "description": "Створити контрольного користувача, прочитати його підписки. Створити новий профіль без access grants, виконати перший browser login та повторні GET /notifications/my.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#newUserWithoutServiceRoleIsNotSubscribed",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; повторний GET дає той самий результат, підписки контрольного користувача незмінні.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:49:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити контрольного користувача, прочитати його підписки. Створити новий профіль без access grants, виконати перший browser login та повторні GET /notifications/my.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; повторний GET дає той самий результат, підписки контрольного користувача незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:14:56.750991",
      "updatedAt": "2026-12-19T08:52:43.030072"
    },
    {
      "id": 3112,
      "testId": "TC-NOTIF-SERVICE-AUTO-003",
      "title": "Керівник фізичної локації без доступу до служб не отримує підписку служби",
      "description": "Створити власні parent, служби A/B та фізичну локацію без SERVICE. Створити профіль, призначити лише Керівник локації на фізичну локацію до першого входу. Увійти браузером та повторно прочитати персональні підписки.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#physicalLocationHeadIsNotSubscribedToServiceRequests",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Доступ до служб A/B не надано.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:50:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власні parent, служби A/B та фізичну локацію без SERVICE. Створити профіль, призначити лише Керівник локації на фізичну локацію до першого входу. Увійти браузером та повторно прочитати персональні підписки.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Доступ до служб A/B не надано."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:14:57.010711",
      "updatedAt": "2026-12-19T08:52:43.084922"
    },
    {
      "id": 3114,
      "testId": "TC-NOTIF-SERVICE-AUTO-004",
      "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
      "description": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → GET → evict session → новий browser login → GET та ADMIN readback.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#repeatedLoginKeepsTwoServiceSubscriptionsUnique",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:50:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1373,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → GET → evict session → новий browser login → GET та ADMIN readback.",
          "expectedText": "По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:12.418689",
      "updatedAt": "2026-12-19T08:52:43.136546"
    },
    {
      "id": 3117,
      "testId": "TC-NOTIF-SERVICE-AUTO-007",
      "title": "Керівник локації на службі без Менеджер служби не запускає автопідписку",
      "description": "Новий профіль → тільки Керівник локації на SERVICE A без Менеджер служби → перший browser login → персональні та ADMIN GET підписок і grants.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#serviceLocationHeadWithoutManagerDoesNotTriggerSubscription",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Менеджер служби не призначений.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:51:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1371,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий профіль → тільки Керівник локації на SERVICE A без Менеджер служби → перший browser login → персональні та ADMIN GET підписок і grants.",
          "expectedText": "WEB_PUSH отримувач створено, підписки equipment_service_request* відсутні; один початковий grant незмінний. Менеджер служби не призначений."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:45:54.695484",
      "updatedAt": "2026-12-19T08:52:43.285038"
    },
    {
      "id": 3113,
      "testId": "TC-NOTIF-SERVICE-AUTO-001",
      "title": "Менеджер служби автоматично підписаний після першого входу",
      "description": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#serviceManagerIsSubscribedOnFirstLogin",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує лише власні динамічні локації та користувачів. Жодних ручних POST підписок.",
      "testData": "Власні parent, A/B SERVICE та фізична контрольна локація без SERVICE. Cleanup користувачів і локацій з повторним GET.",
      "expectedResult": "Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний.",
      "tags": "notifications,service,auto-subscription,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-SERVICE-AUTO-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:51:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1372,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.",
          "expectedText": "Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:11.554175",
      "updatedAt": "2026-12-19T08:52:42.97837"
    },
    {
      "id": 880,
      "testId": "TC-NOTIF-010",
      "title": "Актуальний каталог шаблонів сповіщень",
      "description": "Перевіряє нові шаблони замовлень і видалення застарілих кодів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Авторизований Admin; notification templates ініціалізовані.",
      "testData": null,
      "expectedResult": "order_created і production_order_created присутні; invoice_generated і tech_map_mode_changed відсутні.",
      "tags": "notifications,orders,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NOTIF-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-19T10:52:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 366,
      "acId": "AC-02",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Викликати GET /api/v1/notifications/templates.",
          "expectedText": "HTTP 200; повернуто список шаблонів."
        },
        {
          "stepOrder": 2,
          "actionText": "Перевірити коди шаблонів.",
          "expectedText": "Нові коди присутні, обидва видалені коди відсутні."
        }
      ],
      "createdAt": "2026-07-31T15:46:00.98503",
      "updatedAt": "2026-12-19T08:52:42.930214"
    }
  ],
  "verified": true
}
```

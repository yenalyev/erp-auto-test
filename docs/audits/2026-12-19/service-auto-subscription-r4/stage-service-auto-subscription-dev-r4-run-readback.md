# stage-service-auto-subscription-dev-r4-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 495,
    "name": "AUTO service-auto-subscription-dev-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 83,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:52:33.402258",
    "completedAt": "2026-12-19T08:52:33.760575",
    "createdAt": "2026-12-19T08:52:33.402632",
    "items": [
      {
        "id": 19046,
        "testId": "TC-NOTIF-010",
        "title": "API — GET seeded notification templates",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-010",
        "executedAt": "2026-12-19T10:52:09"
      },
      {
        "id": 19047,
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
        "id": 19048,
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
        "id": 19049,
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
        "id": 19050,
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
        "id": 19051,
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
        "id": 19052,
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
        "id": 19053,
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
      "id": 2060,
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
      "acceptanceCriterionId": 915,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:40:37.55688",
      "updatedAt": "2026-12-19T08:52:33.681296"
    },
    {
      "id": 2061,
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
      "acceptanceCriterionId": 914,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:40:41.949689",
      "updatedAt": "2026-12-19T08:52:33.726163"
    },
    {
      "id": 2056,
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
      "acceptanceCriterionId": 913,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:14:55.463585",
      "updatedAt": "2026-12-19T08:52:33.573485"
    },
    {
      "id": 2057,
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
      "acceptanceCriterionId": 913,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:14:59.787882",
      "updatedAt": "2026-12-19T08:52:33.609628"
    },
    {
      "id": 2059,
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
      "acceptanceCriterionId": 915,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:40:33.127571",
      "updatedAt": "2026-12-19T08:52:33.644894"
    },
    {
      "id": 2062,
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
      "acceptanceCriterionId": 913,
      "acId": "AC-15",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:46:31.28855",
      "updatedAt": "2026-12-19T08:52:33.767034"
    },
    {
      "id": 2058,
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
      "acceptanceCriterionId": 914,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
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
      "createdAt": "2026-12-19T08:40:19.912233",
      "updatedAt": "2026-12-19T08:52:33.53396"
    },
    {
      "id": 880,
      "testId": "TC-NOTIF-010",
      "title": "API — GET seeded notification templates",
      "description": null,
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": null,
      "testData": null,
      "expectedResult": "",
      "tags": null,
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
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET /api/v1/notifications/templates",
          "expectedText": "Містить stock_red, stock_yellow, tech_map_mode_changed"
        }
      ],
      "createdAt": "2026-07-31T15:46:00.98503",
      "updatedAt": "2026-12-19T08:52:33.494913"
    }
  ],
  "verified": true
}
```

# production-service-auto-subscription-dev-r2-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 821,
    "name": "AUTO service-auto-subscription-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 140,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:20:06.203416",
    "completedAt": "2026-12-19T08:20:06.391597",
    "createdAt": "2026-12-19T08:20:06.203534",
    "items": [
      {
        "id": 23023,
        "testId": "TC-NOTIF-010",
        "title": "Актуальний каталог шаблонів сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-010",
        "executedAt": "2026-12-19T10:18:06"
      },
      {
        "id": 23024,
        "testId": "TC-NOTIF-SERVICE-AUTO-002",
        "title": "Новий користувач без ролей не отримує підписку на запити служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-002",
        "executedAt": "2026-12-19T10:18:19"
      },
      {
        "id": 23025,
        "testId": "TC-NOTIF-SERVICE-AUTO-003",
        "title": "Керівник фізичної локації без доступу до служб не отримує підписку служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-003",
        "executedAt": "2026-12-19T10:18:58"
      }
    ]
  },
  "cases": [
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
      "executionStatusAt": "2026-12-19T10:18:19",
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
      "updatedAt": "2026-12-19T08:20:06.331033"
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
      "executionStatusAt": "2026-12-19T10:18:58",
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
      "updatedAt": "2026-12-19T08:20:06.407831"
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
      "executionStatusAt": "2026-12-19T10:18:06",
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
      "updatedAt": "2026-12-19T08:20:06.283479"
    }
  ],
  "verified": true
}
```

# stage-service-auto-subscription-dev-r2-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 493,
    "name": "AUTO service-auto-subscription-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 83,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:19:56.437141",
    "completedAt": "2026-12-19T08:19:56.736682",
    "createdAt": "2026-12-19T08:19:56.438036",
    "items": [
      {
        "id": 19036,
        "testId": "TC-NOTIF-010",
        "title": "API — GET seeded notification templates",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-010",
        "executedAt": "2026-12-19T10:18:06"
      },
      {
        "id": 19037,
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
        "id": 19038,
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
      "executionStatusAt": "2026-12-19T10:18:19",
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
      "updatedAt": "2026-12-19T08:19:56.702057"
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
      "executionStatusAt": "2026-12-19T10:18:58",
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
      "updatedAt": "2026-12-19T08:19:56.744216"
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
      "executionStatusAt": "2026-12-19T10:18:06",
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
      "updatedAt": "2026-12-19T08:19:56.643176"
    }
  ],
  "verified": true
}
```

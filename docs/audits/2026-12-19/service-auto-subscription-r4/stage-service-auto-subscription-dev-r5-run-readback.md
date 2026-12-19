# stage-service-auto-subscription-dev-r5-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 496,
    "name": "AUTO service-auto-subscription-dev-r5",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 83,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:56:05.282685",
    "completedAt": "2026-12-19T08:56:05.376473",
    "createdAt": "2026-12-19T08:56:05.282803",
    "items": [
      {
        "id": 19054,
        "testId": "TC-NOTIF-SERVICE-AUTO-001",
        "title": "Менеджер служби автоматично підписаний після першого входу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-001",
        "executedAt": "2026-12-19T10:54:43"
      },
      {
        "id": 19055,
        "testId": "TC-NOTIF-SERVICE-AUTO-004",
        "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NOTIF-SERVICE-AUTO-004",
        "executedAt": "2026-12-19T10:54:01"
      }
    ]
  },
  "cases": [
    {
      "id": 2059,
      "testId": "TC-NOTIF-SERVICE-AUTO-004",
      "title": "Дві служби та повторний вхід зберігають точні підписки без дублів",
      "description": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → ADMIN snapshot ще до API binding → GET → evict session → новий browser login → GET та ADMIN readback.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#repeatedLoginKeepsTwoServiceSubscriptionsUnique",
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
      "executionStatusAt": "2026-12-19T10:54:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 915,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий профіль → рівно два LOCATION grants Менеджер служби на A/B → перший browser login → ADMIN snapshot ще до API binding → GET → evict session → новий browser login → GET та ADMIN readback.",
          "expectedText": "По одній WEB_PUSH підписці на кожну з шести подій, у кожній рівно A/B без повторів та зайвих локацій. Отримувач один; grants незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:33.127571",
      "updatedAt": "2026-12-19T08:56:05.384898"
    },
    {
      "id": 2058,
      "testId": "TC-NOTIF-SERVICE-AUTO-001",
      "title": "Менеджер служби автоматично підписаний після першого входу",
      "description": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → ADMIN snapshot persisted підписок ще до API binding/повторної авторизації → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.\nКод: src/test/java/com/erp/tests/functional/notification/ServiceAutoSubscriptionTest.java#serviceManagerIsSubscribedOnFirstLogin",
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
      "executionStatusAt": "2026-12-19T10:54:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 914,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити нового менеджера B і прочитати стан. POST нового профілю → тільки штатний Менеджер служби на A → перший browser login → ADMIN snapshot persisted підписок ще до API binding/повторної авторизації → WEB_PUSH → повторний GET /notifications/my та ADMIN GET підписок.",
          "expectedText": "Шість подій Запити на службу мають рівно одну WEB_PUSH підписку тільки на A; для менеджера B тільки B. Немає ручного POST підписок, ролі Керівник локації чи permission grants. Контроль B незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Деактивувати лише створені профілі та локації, перевірити повторним GET.",
          "expectedText": "Власні профілі disabled, усі створені локації archived."
        }
      ],
      "createdAt": "2026-12-19T08:40:19.912233",
      "updatedAt": "2026-12-19T08:56:05.340791"
    }
  ],
  "verified": true
}
```

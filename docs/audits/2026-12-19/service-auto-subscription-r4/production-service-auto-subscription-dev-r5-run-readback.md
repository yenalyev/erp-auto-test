# production-service-auto-subscription-dev-r5-run-readback

```json
{
  "endpoint": "http://tcm.local",
  "run": {
    "id": 824,
    "name": "AUTO service-auto-subscription-dev-r5",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 140,
    "testPlanName": "AUTO TP REQ-NOTIF",
    "startedAt": "2026-12-19T08:56:14.894448",
    "completedAt": "2026-12-19T08:56:15.067417",
    "createdAt": "2026-12-19T08:56:14.894572",
    "items": [
      {
        "id": 23041,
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
        "id": 23042,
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
      "id": 3114,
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
      "acceptanceCriterionId": 1373,
      "acId": "AC-16",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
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
      "createdAt": "2026-12-19T08:40:12.418689",
      "updatedAt": "2026-12-19T08:56:15.076409"
    },
    {
      "id": 3113,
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
      "acceptanceCriterionId": 1372,
      "acId": "AC-14",
      "featureDbId": 90,
      "featureId": "REQ-NOTIF",
      "featureTitle": "Система сповіщень",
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
      "createdAt": "2026-12-19T08:40:11.554175",
      "updatedAt": "2026-12-19T08:56:14.995868"
    }
  ],
  "verified": true
}
```

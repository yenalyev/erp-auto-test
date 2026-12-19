# stage-before

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 90,
    "featureId": "REQ-NOTIF",
    "title": "Система нотифікацій (WhatsApp chatbot)",
    "description": "Конфігурація отримувачів, шаблонів, підписок і журналу сповіщень з доставкою через зовнішній chatbot API.",
    "documentation": "# REQ-NOTIF — Нотифікації (chatbot)\n\nAdmin API `/api/v1/notifications*` + UI `/notifications`.\nRecipients (addressInfo), seeded templates, subscriptions, journal.\nDelivery via POST chatbot `/messages/notifications-update`.\n\n\n## Автопідписка служб: незалежні негативні перевірки — 19.12.2026\n\nНовий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». Створення користувача не змінює підписки контрольного користувача.\n\nПозитивний контракт із запиту користувача: новий керівник служби автоматично отримує вебпідписку «Запити на службу». Відповідність бізнес-ролі системній ролі уточнюється; чинні рольові вимоги не змінено. Основний позитивний сценарій ще не перевірено.\n",
    "module": "NOTIF",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-INTEGRATION",
    "acceptanceCriteria": [
      {
        "id": 365,
        "acId": "AC-01",
        "text": "CRUD отримувачів нотифікацій: create/get/update; addressInfo маскується у відповіді; DISABLED замість delete",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-001",
          "TC-NOTIF-002",
          "TC-NOTIF-003",
          "TC-NOTIF-004",
          "TC-NOTIF-005",
          "TC-NOTIF-006"
        ]
      },
      {
        "id": 366,
        "acId": "AC-02",
        "text": "GET шаблонів повертає seeded коди stock_red, stock_yellow, tech_map_mode_changed з полями code/description/template/state",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-010"
        ]
      },
      {
        "id": 367,
        "acId": "AC-05",
        "text": "RBAC: без notification* permission → 403 на всі /api/v1/notifications* endpoints",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-RBAC-001"
        ]
      },
      {
        "id": 368,
        "acId": "AC-06",
        "text": "UI /notifications: вкладки Отримувачі, Шаблони, Підписки, Журнал сповіщень; створення отримувача через діалог",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-UI-001",
          "TC-NOTIF-UI-002",
          "TC-NOTIF-UI-003",
          "TC-NOTIF-UI-004"
        ]
      },
      {
        "id": 369,
        "acId": "AC-04",
        "text": "Журнал нотифікацій: paged list з templateCode, state, attempt, recipientNames, timestamps; без message/addressInfo",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-030"
        ]
      },
      {
        "id": 370,
        "acId": "AC-03",
        "text": "Підписки: upsert за (recipientId, templateCode); storages=[] означає всі локації; DELETE ідемпотентний",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-020",
          "TC-NOTIF-021",
          "TC-NOTIF-022",
          "TC-NOTIF-023",
          "TC-NOTIF-024"
        ]
      },
      {
        "id": 371,
        "acId": "AC-07",
        "text": "Назви локацій/ресурсів зі спецсимволами (* ( ) : - _, лапки тощо) коректно потрапляють у нотифікацію; WhatsApp не ламає форматування через *текст*",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-ESC-001",
          "TC-NOTIF-ESC-002",
          "TC-NOTIF-ESC-003"
        ]
      },
      {
        "id": 445,
        "acId": "AC-08",
        "text": "Дзвіночок «Перейти» на relocation_incoming перемикає контекст на відправника: на /relocations — «Робочий простір» = локація відправника; на /logistics — фільтр «Відправник» = відправник",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-UI-010",
          "TC-NOTIF-UI-011",
          "TC-NOTIF-UI-012"
        ]
      },
      {
        "id": 913,
        "acId": "AC-15",
        "text": "Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». Створення користувача не змінює підписки контрольного користувача.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-002",
          "TC-NOTIF-SERVICE-AUTO-003"
        ]
      }
    ]
  },
  "cases": {
    "001": null,
    "002": {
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
    "003": {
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
    "004": null,
    "005": null,
    "006": null
  }
}
```

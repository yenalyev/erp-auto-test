# stage-final-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 90,
    "featureId": "REQ-NOTIF",
    "title": "Система нотифікацій (WhatsApp chatbot)",
    "description": "Конфігурація отримувачів, шаблонів, підписок і журналу сповіщень з доставкою через зовнішній chatbot API.",
    "documentation": "# REQ-NOTIF — Нотифікації (chatbot)\n\nAdmin API `/api/v1/notifications*` + UI `/notifications`.\nRecipients (addressInfo), seeded templates, subscriptions, journal.\nDelivery via POST chatbot `/messages/notifications-update`.\n\n\n## Автопідписка служб: погоджений контракт — 19.12.2026\n\nОстаннє явне уточнення користувача: прив’язка автопідписки до Менеджер служби є правильною поведінкою. Воно замінює попереднє очікування автопідписки від Керівник локації. Допустиме створення підписки під час першого входу. Основні тести: тільки Менеджер служби; доставка: обидві штатні ролі. Ручні permission grants не додаються. Прогін dev-r3 виконував попередній контракт і є лише історією; його FAIL не є дефектом нового контракту.\n\nAC-14: Новий користувач зі штатною роллю «Менеджер служби» на службі автоматично отримує WEB_PUSH підписки підсистеми «Запити на службу» для своєї служби без ручного POST підписки; допустиме створення під час першого входу. Власна служба не включає сторонні служби, батьківську або фізичну локацію. Новий запит до A доставляється користувачу служби A з ролями Керівник локації + Менеджер служби, але не B.\n\nAC-15: Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». «Керівник локації» на службі без «Менеджер служби» також не запускає цю автопідписку. Створення користувача не змінює підписки контрольного користувача.\n\nAC-16: Повторний вхід зберігає одного WEB_PUSH отримувача й одну підписку на кожну подію, з точним об’єднанням власних служб без дублів. Сумісне конкурентне призначення «Менеджер служби» на A/B вже створеному користувачу зберігає обидва grants та обидві служби в підписках; контрольний користувач незмінний.\n\nКоди подій: equipment_service_request_created/cancelled/accepted/rejected/comment/comment_location. Історичні прогони 820/821 (prod) та 492/493 (stage) перевіряли лише негативні сценарії й не доводять позитивний контракт.\n",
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
        "text": "Новий користувач без ролей і керівник лише фізичної локації без доступу до служб не отримують автопідписки «Запити на службу». «Керівник локації» на службі без «Менеджер служби» також не запускає цю автопідписку. Створення користувача не змінює підписки контрольного користувача.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-002",
          "TC-NOTIF-SERVICE-AUTO-003",
          "TC-NOTIF-SERVICE-AUTO-007"
        ]
      },
      {
        "id": 914,
        "acId": "AC-14",
        "text": "Новий користувач зі штатною роллю «Менеджер служби» на службі автоматично отримує WEB_PUSH підписки підсистеми «Запити на службу» для своєї служби без ручного POST підписки; допустиме створення під час першого входу. Власна служба не включає сторонні служби, батьківську або фізичну локацію. Новий запит до A доставляється користувачу служби A з ролями Керівник локації + Менеджер служби, але не B.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-001",
          "TC-NOTIF-SERVICE-AUTO-006"
        ]
      },
      {
        "id": 915,
        "acId": "AC-16",
        "text": "Повторний вхід зберігає одного WEB_PUSH отримувача й одну підписку на кожну подію, з точним об’єднанням власних служб без дублів. Сумісне конкурентне призначення «Менеджер служби» на A/B вже створеному користувачу зберігає обидва grants та обидві служби в підписках; контрольний користувач незмінний.",
        "featureDbId": 90,
        "featureId": "REQ-NOTIF",
        "featureTitle": "Система нотифікацій (WhatsApp chatbot)",
        "testIds": [
          "TC-NOTIF-SERVICE-AUTO-004",
          "TC-NOTIF-SERVICE-AUTO-005"
        ]
      }
    ]
  },
  "cases": [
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
      "updatedAt": "2026-12-19T08:53:22.606036"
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
      "updatedAt": "2026-12-19T08:53:26.909088"
    },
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
      "updatedAt": "2026-12-19T08:53:35.440331"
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
      "updatedAt": "2026-12-19T08:53:39.678897"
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
      "updatedAt": "2026-12-19T08:53:43.960455"
    }
  ],
  "runs": [
    {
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
    {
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
    }
  ],
  "firstLoginSnapshotsVerified": 3,
  "frameworkPass": 193,
  "cleanupVerified": true,
  "verified": true
}
```

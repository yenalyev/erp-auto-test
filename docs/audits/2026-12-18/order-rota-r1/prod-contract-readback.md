# prod-contract-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 242,
    "featureId": "REQ-ORD-ROTA",
    "title": "Обов’язкова рота в замовленні батальйону",
    "description": "Вимога користувача 18.12.2026: обов’язкова Рота, єдиний перелік 1–4 для всіх батальйонів.",
    "documentation": "# REQ-ORD-ROTA — обов'язкова рота замовлення батальйону\n\nДжерело: запит користувача 18.12.2026. ERP: dev.\n\n- **AC-01:** Форма нового замовлення має обов'язкове поле «Рота». Для всіх батальйонів доступний однаковий перелік із чотирьох рот (1–4), без додаткових значень.\n- **AC-02:** API створює замовлення з кожною ротою 1–4; вибрана рота, батальйон і рядки зберігаються та повертаються повторним GET. Інші замовлення не змінюються.\n- **AC-03:** Без роти, з null, порожнім/пробільним або невідомим значенням створення відхиляється; замовлення не з'являється. UI показує валідацію обов'язкового поля.\n- **AC-04:** При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення.\n- **AC-05:** Наявні права на батальйони зберігаються: актор із правами лише на батальйон A не може створити/змінити замовлення батальйону B, вказавши валідну роту.\n\nТехнічне зіставлення: `rota`: «Рота 1», «Рота 2», «Рота 3», «Рота 4».\nНазви зіставлено з Forgejo develop, бізнес-діапазон визначено запитом користувача.\nПоведінка історичних замовлень без роти та merge різних рот не задана цим запитом; окремі бізнес-вимоги не вигадуються.\nRace condition: поле належить одному замовленню, не використовує спільні лічильники, резерви чи залишки; окремий конкурентний сценарій не потрібний.\n\n## Покриття\n\n- **TC-ORD-ROTA-API-001 [AC-02]:** `OrderRotaTest#allFourRotasPersistForBothBattalions` — усі чотири значення на двох батальйонах, GET і контрольний запис.\n- **TC-ORD-ROTA-API-002 [AC-03]:** `OrderRotaTest#invalidCreateDoesNotCreateOrders` — omitted/null/empty/blank/0/5/free text, точна незмінність списку.\n- **TC-ORD-ROTA-API-003 [AC-04]:** `OrderRotaTest#editPersistsAndRejectsInvalidRota` — зміна роти, відхилені оновлення, незмінні рядки та сусід.\n- **TC-ORD-ROTA-API-004 [AC-05]:** `OrderRotaTest#rotaDoesNotBypassBattalionPermissions` — scoped актор A, заборона create/update B.\n- **TC-ORD-ROTA-UI-001 [AC-01, AC-03]:** `OrderRotaTest#sameRequiredOptionsForBothBattalions` — реальні форми двох батальйонів, точний перелік та валідація без POST.\n- **TC-ORD-ROTA-UI-002 [AC-02, AC-04]:** `OrderRotaTest#uiCreateEditAndReopen` — створити через UI, змінити роту через UI, повторний GET і відкриття.\n",
    "module": "ORD",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-ORD",
    "acceptanceCriteria": [
      {
        "id": 1353,
        "acId": "AC-01",
        "text": "Форма нового замовлення має обов'язкове поле «Рота». Для всіх батальйонів доступний однаковий перелік із чотирьох рот (1–4), без додаткових значень.",
        "featureDbId": 242,
        "featureId": "REQ-ORD-ROTA",
        "featureTitle": "Обов’язкова рота в замовленні батальйону",
        "testIds": [
          "TC-ORD-ROTA-UI-001"
        ]
      },
      {
        "id": 1354,
        "acId": "AC-02",
        "text": "API створює замовлення з кожною ротою 1–4; вибрана рота, батальйон і рядки зберігаються та повертаються повторним GET. Інші замовлення не змінюються.",
        "featureDbId": 242,
        "featureId": "REQ-ORD-ROTA",
        "featureTitle": "Обов’язкова рота в замовленні батальйону",
        "testIds": [
          "TC-ORD-ROTA-API-001"
        ]
      },
      {
        "id": 1355,
        "acId": "AC-03",
        "text": "Без роти, з null, порожнім/пробільним або невідомим значенням створення відхиляється; замовлення не з'являється. UI показує валідацію обов'язкового поля.",
        "featureDbId": 242,
        "featureId": "REQ-ORD-ROTA",
        "featureTitle": "Обов’язкова рота в замовленні батальйону",
        "testIds": [
          "TC-ORD-ROTA-API-002"
        ]
      },
      {
        "id": 1356,
        "acId": "AC-04",
        "text": "При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення.",
        "featureDbId": 242,
        "featureId": "REQ-ORD-ROTA",
        "featureTitle": "Обов’язкова рота в замовленні батальйону",
        "testIds": [
          "TC-ORD-ROTA-API-003",
          "TC-ORD-ROTA-UI-002"
        ]
      },
      {
        "id": 1357,
        "acId": "AC-05",
        "text": "Наявні права на батальйони зберігаються: актор із правами лише на батальйон A не може створити/змінити замовлення батальйону B, вказавши валідну роту.",
        "featureDbId": 242,
        "featureId": "REQ-ORD-ROTA",
        "featureTitle": "Обов’язкова рота в замовленні батальйону",
        "testIds": [
          "TC-ORD-ROTA-API-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3075,
      "testId": "TC-ORD-ROTA-API-001",
      "title": "Усі чотири роти зберігаються для двох батальйонів",
      "description": "- **TC-ORD-ROTA-API-001 [AC-02]:** `OrderRotaTest#allFourRotasPersistForBothBattalions` — усі чотири значення на двох батальйонах, GET і контрольний запис.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#allFourRotasPersistForBothBattalions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "API створює замовлення з кожною ротою 1–4; вибрана рота, батальйон і рядки зберігаються та повертаються повторним GET. Інші замовлення не змінюються.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-ROTA-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1354,
      "acId": "AC-02",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-API-001 [AC-02]:** `OrderRotaTest#allFourRotasPersistForBothBattalions` — усі чотири значення на двох батальйонах, GET і контрольний запис.",
          "expectedText": "API створює замовлення з кожною ротою 1–4; вибрана рота, батальйон і рядки зберігаються та повертаються повторним GET. Інші замовлення не змінюються."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:30.757407",
      "updatedAt": "2026-12-18T07:50:33.157712"
    },
    {
      "id": 3076,
      "testId": "TC-ORD-ROTA-API-002",
      "title": "Невалідна або відсутня рота не створює замовлень",
      "description": "- **TC-ORD-ROTA-API-002 [AC-03]:** `OrderRotaTest#invalidCreateDoesNotCreateOrders` — omitted/null/empty/blank/0/5/free text, точна незмінність списку.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#invalidCreateDoesNotCreateOrders",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "Без роти, з null, порожнім/пробільним або невідомим значенням створення відхиляється; замовлення не з'являється. UI показує валідацію обов'язкового поля.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-ROTA-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1355,
      "acId": "AC-03",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-API-002 [AC-03]:** `OrderRotaTest#invalidCreateDoesNotCreateOrders` — omitted/null/empty/blank/0/5/free text, точна незмінність списку.",
          "expectedText": "Без роти, з null, порожнім/пробільним або невідомим значенням створення відхиляється; замовлення не з'являється. UI показує валідацію обов'язкового поля."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:31.312686",
      "updatedAt": "2026-12-18T07:51:15.019027"
    },
    {
      "id": 3077,
      "testId": "TC-ORD-ROTA-API-003",
      "title": "Зміна роти зберігається, невалідна зміна відхиляється",
      "description": "- **TC-ORD-ROTA-API-003 [AC-04]:** `OrderRotaTest#editPersistsAndRejectsInvalidRota` — зміна роти, відхилені оновлення, незмінні рядки та сусід.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#editPersistsAndRejectsInvalidRota",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-ROTA-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1356,
      "acId": "AC-04",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-API-003 [AC-04]:** `OrderRotaTest#editPersistsAndRejectsInvalidRota` — зміна роти, відхилені оновлення, незмінні рядки та сусід.",
          "expectedText": "При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:31.740177",
      "updatedAt": "2026-12-18T07:51:56.798566"
    },
    {
      "id": 3078,
      "testId": "TC-ORD-ROTA-API-004",
      "title": "Валідна рота не обходить права батальйону",
      "description": "- **TC-ORD-ROTA-API-004 [AC-05]:** `OrderRotaTest#rotaDoesNotBypassBattalionPermissions` — scoped актор A, заборона create/update B.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#rotaDoesNotBypassBattalionPermissions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "Наявні права на батальйони зберігаються: актор із правами лише на батальйон A не може створити/змінити замовлення батальйону B, вказавши валідну роту.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-ORD-ROTA-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1357,
      "acId": "AC-05",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-API-004 [AC-05]:** `OrderRotaTest#rotaDoesNotBypassBattalionPermissions` — scoped актор A, заборона create/update B.",
          "expectedText": "Наявні права на батальйони зберігаються: актор із правами лише на батальйон A не може створити/змінити замовлення батальйону B, вказавши валідну роту."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:32.218474",
      "updatedAt": "2026-12-18T07:52:38.515922"
    },
    {
      "id": 3079,
      "testId": "TC-ORD-ROTA-UI-001",
      "title": "Однаковий обов’язковий перелік рот для двох батальйонів",
      "description": "- **TC-ORD-ROTA-UI-001 [AC-01, AC-03]:** `OrderRotaTest#sameRequiredOptionsForBothBattalions` — реальні форми двох батальйонів, точний перелік та валідація без POST.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#sameRequiredOptionsForBothBattalions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "Форма нового замовлення має обов'язкове поле «Рота». Для всіх батальйонів доступний однаковий перелік із чотирьох рот (1–4), без додаткових значень.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-ROTA-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1353,
      "acId": "AC-01",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-UI-001 [AC-01, AC-03]:** `OrderRotaTest#sameRequiredOptionsForBothBattalions` — реальні форми двох батальйонів, точний перелік та валідація без POST.",
          "expectedText": "Форма нового замовлення має обов'язкове поле «Рота». Для всіх батальйонів доступний однаковий перелік із чотирьох рот (1–4), без додаткових значень."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:32.759841",
      "updatedAt": "2026-12-18T07:53:20.208115"
    },
    {
      "id": 3080,
      "testId": "TC-ORD-ROTA-UI-002",
      "title": "UI створення, зміна роти та повторне відкриття",
      "description": "- **TC-ORD-ROTA-UI-002 [AC-02, AC-04]:** `OrderRotaTest#uiCreateEditAndReopen` — створити через UI, змінити роту через UI, повторний GET і відкриття.\nКод: src/test/java/com/erp/tests/ui/OrderRotaTest.java#uiCreateEditAndReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Власний parent, два динамічні батальйони A/B, ресурс, scoped актор A. ADMIN arrange. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення.",
      "tags": "orders,rota,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ORD-ROTA-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1356,
      "acId": "AC-04",
      "featureDbId": 242,
      "featureId": "REQ-ORD-ROTA",
      "featureTitle": "Обов’язкова рота в замовленні батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити ізольовані дані через OrderRotaFixture.",
          "expectedText": "Усі ID відстежуються."
        },
        {
          "stepOrder": 2,
          "actionText": "- **TC-ORD-ROTA-UI-002 [AC-02, AC-04]:** `OrderRotaTest#uiCreateEditAndReopen` — створити через UI, змінити роту через UI, повторний GET і відкриття.",
          "expectedText": "При редагуванні NEW замовлення вибрана рота зберігається після повторного відкриття. Порожня або невідома рота відхиляється без зміни збереженого замовлення."
        },
        {
          "stepOrder": 3,
          "actionText": "Скасувати власні замовлення, деактивувати актора/ресурс, архівувати локації.",
          "expectedText": "Повторний GET підтверджує cleanup."
        }
      ],
      "createdAt": "2026-12-18T07:45:33.256025",
      "updatedAt": "2026-12-18T07:54:01.899231"
    }
  ],
  "searches": {
    "Рота": [
      {
        "id": 3075,
        "testId": "TC-ORD-ROTA-API-001",
        "title": "Усі чотири роти зберігаються для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-02",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3076,
        "testId": "TC-ORD-ROTA-API-002",
        "title": "Невалідна або відсутня рота не створює замовлень",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-03",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3077,
        "testId": "TC-ORD-ROTA-API-003",
        "title": "Зміна роти зберігається, невалідна зміна відхиляється",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3078,
        "testId": "TC-ORD-ROTA-API-004",
        "title": "Валідна рота не обходить права батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-05",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3079,
        "testId": "TC-ORD-ROTA-UI-001",
        "title": "Однаковий обов’язковий перелік рот для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-01",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3080,
        "testId": "TC-ORD-ROTA-UI-002",
        "title": "UI створення, зміна роти та повторне відкриття",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      }
    ],
    "rota": [
      {
        "id": 3075,
        "testId": "TC-ORD-ROTA-API-001",
        "title": "Усі чотири роти зберігаються для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-02",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3076,
        "testId": "TC-ORD-ROTA-API-002",
        "title": "Невалідна або відсутня рота не створює замовлень",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-03",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3077,
        "testId": "TC-ORD-ROTA-API-003",
        "title": "Зміна роти зберігається, невалідна зміна відхиляється",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3078,
        "testId": "TC-ORD-ROTA-API-004",
        "title": "Валідна рота не обходить права батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-05",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3079,
        "testId": "TC-ORD-ROTA-UI-001",
        "title": "Однаковий обов’язковий перелік рот для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-01",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3080,
        "testId": "TC-ORD-ROTA-UI-002",
        "title": "UI створення, зміна роти та повторне відкриття",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      }
    ],
    "TC-ORD-ROTA": [
      {
        "id": 3075,
        "testId": "TC-ORD-ROTA-API-001",
        "title": "Усі чотири роти зберігаються для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-02",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3076,
        "testId": "TC-ORD-ROTA-API-002",
        "title": "Невалідна або відсутня рота не створює замовлень",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-03",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3077,
        "testId": "TC-ORD-ROTA-API-003",
        "title": "Зміна роти зберігається, невалідна зміна відхиляється",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3078,
        "testId": "TC-ORD-ROTA-API-004",
        "title": "Валідна рота не обходить права батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-05",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3079,
        "testId": "TC-ORD-ROTA-UI-001",
        "title": "Однаковий обов’язковий перелік рот для двох батальйонів",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-01",
        "featureId": "REQ-ORD-ROTA"
      },
      {
        "id": 3080,
        "testId": "TC-ORD-ROTA-UI-002",
        "title": "UI створення, зміна роти та повторне відкриття",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-04",
        "featureId": "REQ-ORD-ROTA"
      }
    ]
  },
  "verified": true
}
```

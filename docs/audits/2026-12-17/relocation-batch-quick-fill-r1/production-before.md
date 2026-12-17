# production-before

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 17,
    "featureId": "REQ-WMS-001-01-03",
    "title": "Список продукції у видачі",
    "description": "У видачу додають ресурси з додатним залишком на поточному складі. Пошук допомагає знайти ресурс, а форма показує залишок та одиницю виміру. Кількість не може перевищувати доступний залишок. Один ресурс додається одним рядком; у видачі має залишатися принаймні один рядок. Автотест цього підрозділу перевіряє наявність ресурсу з залишком у списку; інші правила поки без окремих автотестів.",
    "documentation": "## Список продукції у видачі\n\nУ видачу додають ресурси з додатним залишком на поточному складі. Пошук допомагає знайти ресурс, а форма показує залишок та одиницю виміру. Кількість не може перевищувати доступний залишок. Один ресурс додається одним рядком; у видачі має залишатися принаймні один рядок. Автотест цього підрозділу перевіряє наявність ресурсу з залишком у списку; інші правила поки без окремих автотестів.",
    "module": "WMS",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 3,
    "parentFeatureId": "REQ-WMS-001-01",
    "acceptanceCriteria": [
      {
        "id": 23,
        "acId": "AC-01",
        "text": "У список продукції можна додати лише ресурс із додатним залишком на поточному складі.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-WMS-004"
        ]
      },
      {
        "id": 24,
        "acId": "AC-02",
        "text": "Ресурс у формі видачі можна знайти за частиною назви.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-002"
        ]
      },
      {
        "id": 25,
        "acId": "AC-03",
        "text": "Під час вибору ресурсу користувач бачить його назву, доступний залишок і одиницю виміру.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-003"
        ]
      },
      {
        "id": 26,
        "acId": "AC-04",
        "text": "Кількість ресурсу можна ввести дробовим числом з українською або англійською розкладкою клавіатури.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-004"
        ]
      },
      {
        "id": 27,
        "acId": "AC-05",
        "text": "Один і той самий ресурс можна додати до видачі лише одним рядком.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-005"
        ]
      },
      {
        "id": 28,
        "acId": "AC-06",
        "text": "Одиниця виміру заповнюється після вибору ресурсу; до вибору поле порожнє.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-006"
        ]
      },
      {
        "id": 29,
        "acId": "AC-07",
        "text": "Користувач може видалити рядок ресурсу й продовжити оформлення видачі.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-007"
        ]
      },
      {
        "id": 30,
        "acId": "AC-08",
        "text": "Кількість ресурсу у видачі не може перевищувати доступний залишок.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-008"
        ]
      },
      {
        "id": 31,
        "acId": "AC-09",
        "text": "У видачі має залишитися щонайменше один рядок продукції.",
        "featureDbId": 17,
        "featureId": "REQ-WMS-001-01-03",
        "featureTitle": "Список продукції у видачі",
        "testIds": [
          "TC-UI-WMS-ITEM-009"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1738,
      "testId": "TC-UI-WMS-ITEM-002",
      "title": "Пошук ресурсу за частиною назви під час видачі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-02",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1739,
      "testId": "TC-UI-WMS-ITEM-003",
      "title": "Доступний залишок та одиниця виміру при виборі ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1745,
      "testId": "TC-UI-WMS-ITEM-004",
      "title": "Дробова кількість приймається з крапкою та комою",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1740,
      "testId": "TC-UI-WMS-ITEM-005",
      "title": "Один ресурс додається до видачі лише один раз",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1744,
      "testId": "TC-UI-WMS-ITEM-006",
      "title": "Одиниця виміру заповнюється після вибору ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-06",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1742,
      "testId": "TC-UI-WMS-ITEM-007",
      "title": "Видалення рядка ресурсу під час оформлення видачі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-07",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1743,
      "testId": "TC-UI-WMS-ITEM-008",
      "title": "Видача понад доступний залишок заборонена",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-08",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 1741,
      "testId": "TC-UI-WMS-ITEM-009",
      "title": "Порожню видачу не можна підтвердити",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-09",
      "featureId": "REQ-WMS-001-01-03"
    },
    {
      "id": 4,
      "testId": "TC-WMS-004",
      "title": "Список продукції в формі видачі продукції",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-WMS-001-01-03"
    }
  ]
}
```

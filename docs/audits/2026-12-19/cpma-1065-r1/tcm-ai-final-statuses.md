# Final case status readback

```json
[
  {
    "id": 622,
    "testId": "TC-RVW-BOM-001",
    "title": "Пряме переміщення відстежуваного ресурсу",
    "description": "Перевірити, що пряме переміщення відстежуваного ресурсу враховується у Resource Viewer без розкладання на компоненти.",
    "priority": "CRITICAL",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "На складі є 10 одиниць Ресурсу Б. Ресурс Б не є результатом виробництва. Одержувачем є підрозділ. У Resource Viewer відстежується Ресурс Б.",
    "testData": "Ресурс Б: залишок 10 од.; кількість переміщення 4 од.",
    "expectedResult": "Переміщення присутнє в журналі один раз. Ресурс Б показаний як безпосередньо переданий ресурс, а не як компонент продукту. Кількість у переміщенні та підсумкова кількість Ресурсу Б дорівнюють 4.",
    "tags": "api,rvw,gap-import",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-BOM-001"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T11:51:41",
    "executionStatusComment": null,
    "acceptanceCriterionId": 493,
    "acId": "AC-01",
    "featureDbId": 113,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Передати зі складу до підрозділу 4 одиниці Ресурсу Б.",
        "expectedText": "Переміщення успішно виконано."
      },
      {
        "stepOrder": 2,
        "actionText": "Відкрити журнал Resource Viewer за період, що охоплює переміщення, та відфільтрувати результати за Ресурсом Б.",
        "expectedText": "Виконане переміщення доступне у результатах."
      },
      {
        "stepOrder": 3,
        "actionText": "Перевірити запис журналу та підсумкову кількість Ресурсу Б.",
        "expectedText": "Переміщення враховане один раз як пряме переміщення 4 одиниць Ресурсу Б."
      }
    ],
    "createdAt": "2026-07-22T11:41:29.255728",
    "updatedAt": "2026-12-19T09:57:40.980167"
  },
  {
    "id": 623,
    "testId": "TC-RVW-BOM-002",
    "title": "Переміщення продукту власного виробництва",
    "description": "Перевірити, що склад продукту власного виробництва визначається за фактичними виробничими даними явно вибраної партії.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "Технологічна карта Продукту А передбачає 2 одиниці Компонента Б на 1 одиницю продукту. Вироблено 10 одиниць Продукту А з фактичним використанням 20 одиниць Компонента Б. Для продукту створено унікальну партію та збережено виробничі факти. У Resource Viewer відстежується Компонент Б.",
    "testData": "Продукт А: вироблено 10 од.; Компонент Б: фактично використано 20 од.; переміщення Продукту А: 4 од.; очікувана кількість Компонента Б: 8 од.",
    "expectedResult": "Переміщення присутнє в журналі один раз. Продукт А визначений як продукт, що містить Компонент Б. Склад визначено за фактичними виробничими даними вибраної партії. Для 4 одиниць Продукту А враховано 8 одиниць Компонента Б; підсумок Компонента Б дорівнює 8. Технологічна карта не підміняє наявні виробничі факти.",
    "tags": "api,rvw,gap-import",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-BOM-002"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "FAIL",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T11:51:44",
    "executionStatusComment": null,
    "acceptanceCriterionId": 494,
    "acId": "AC-02",
    "featureDbId": 113,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Створити переміщення 4 одиниць Продукту А до підрозділу та обов'язково вибрати унікальну партію власного виробництва.",
        "expectedText": "Переміщення створено для вказаної виробничої партії."
      },
      {
        "stepOrder": 2,
        "actionText": "Виконати переміщення та відкрити журнал Resource Viewer з фільтром за Компонентом Б.",
        "expectedText": "Виконане переміщення доступне у результатах."
      },
      {
        "stepOrder": 3,
        "actionText": "Перевірити склад продукту та підсумкову кількість Компонента Б.",
        "expectedText": "Склад визначено за виробничими фактами партії; для 4 одиниць Продукту А враховано 8 одиниць Компонента Б."
      }
    ],
    "createdAt": "2026-07-22T11:41:29.306897",
    "updatedAt": "2026-12-19T09:57:41.020053"
  },
  {
    "id": 633,
    "testId": "TC-RVW-BOM-031",
    "title": "Інвентаризаційна партія: техкарта раніше того самого дня",
    "description": "CPMA-1065; ResourceViewerBomApiTest#testInventoryCreatedProductFallsBackToHistoricalTechMap",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "REGRESSION",
    "preconditions": "ERP dev; власні динамічні локації та ресурси; ADMIN arrange; системний Resource Viewer read; немає production record.",
    "testData": "B×2 → A×1; карта: той самий календарний день, карта першою; A=10; видача A=4.",
    "expectedResult": "Точне переміщення знайдено за B; B=8; isProduct=true. Сторонній target порожній; залишок A=6, фізичний B=0, контроль порожній; cleanup підтверджено GET.",
    "tags": "resource-viewer,bom,CPMA-1065,automated",
    "author": "ai-mcp",
    "jiraIssueKey": "CPMA-1065",
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-BOM-031"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T11:51:49",
    "executionStatusComment": null,
    "acceptanceCriterionId": 503,
    "acId": "AC-11",
    "featureDbId": 113,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Створити карту B×2 → A×1; дата: той самий календарний день, карта першою",
        "expectedText": "Карта існує до інвентаризації та видачі."
      },
      {
        "stepOrder": 2,
        "actionText": "Інвентаризацією встановити A=10, закрити сесію; FIFO-видача 4 A сьогодні.",
        "expectedText": "A=6; production record відсутній."
      },
      {
        "stepOrder": 3,
        "actionText": "GET Resource Viewer за B і власним отримувачем; звірити точний relocationId; повторити зі стороннім ресурсом.",
        "expectedText": "Точне переміщення A, сума B=8; API isProduct=true; залишки незмінні."
      }
    ],
    "createdAt": "2026-07-22T11:41:29.941735",
    "updatedAt": "2026-12-19T09:57:41.049024"
  },
  {
    "id": 2063,
    "testId": "TC-RVW-BOM-038",
    "title": "Інвентаризаційна партія: контроль техкарти на три дні раніше",
    "description": "CPMA-1065; ResourceViewerBomApiTest#testInventoryFallbackWithThreeDayOldMap",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "REGRESSION",
    "preconditions": "ERP dev; власні динамічні локації та ресурси; ADMIN arrange; системний Resource Viewer read; немає production record.",
    "testData": "B×2 → A×1; карта: −3 дні (потрібна БД); A=10; видача A=4.",
    "expectedResult": "Точне переміщення знайдено за B; B=8; isProduct=true. Сторонній target порожній; залишок A=6, фізичний B=0, контроль порожній; cleanup підтверджено GET.",
    "tags": "resource-viewer,bom,CPMA-1065,automated",
    "author": "ai-mcp",
    "jiraIssueKey": "CPMA-1065",
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-BOM-038"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T11:52:14",
    "executionStatusComment": null,
    "acceptanceCriterionId": 503,
    "acId": "AC-11",
    "featureDbId": 113,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Створити карту B×2 → A×1; дата: −3 дні (потрібна БД)",
        "expectedText": "Карта існує до інвентаризації та видачі."
      },
      {
        "stepOrder": 2,
        "actionText": "Інвентаризацією встановити A=10, закрити сесію; FIFO-видача 4 A сьогодні.",
        "expectedText": "A=6; production record відсутній."
      },
      {
        "stepOrder": 3,
        "actionText": "GET Resource Viewer за B і власним отримувачем; звірити точний relocationId; повторити зі стороннім ресурсом.",
        "expectedText": "Точне переміщення A, сума B=8; API isProduct=true; залишки незмінні."
      }
    ],
    "createdAt": "2026-12-19T09:43:44.715747",
    "updatedAt": "2026-12-19T09:57:41.076183"
  },
  {
    "id": 2064,
    "testId": "TC-UI-RVW-BOM-001",
    "title": "UI: пошук B у видачі інвентаризаційної A з картою того самого дня",
    "description": "CPMA-1065; ResourceViewerUiTest#inventorySameDayMapIsVisibleByComponent",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev; власні динамічні локації та ресурси; ADMIN arrange; системний Resource Viewer read; немає production record.",
    "testData": "B×2 → A×1; карта: той самий календарний день, карта першою; A=10; видача A=4.",
    "expectedResult": "Точне переміщення знайдено за B; B=8; isProduct=true. Сторонній target порожній; залишок A=6, фізичний B=0, контроль порожній; cleanup підтверджено GET.",
    "tags": "resource-viewer,bom,CPMA-1065,automated",
    "author": "ai-mcp",
    "jiraIssueKey": "CPMA-1065",
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-UI-RVW-BOM-001"
    ],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T11:53:08",
    "executionStatusComment": null,
    "acceptanceCriterionId": 503,
    "acId": "AC-11",
    "featureDbId": 113,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Створити карту B×2 → A×1; дата: той самий календарний день, карта першою",
        "expectedText": "Карта існує до інвентаризації та видачі."
      },
      {
        "stepOrder": 2,
        "actionText": "Інвентаризацією встановити A=10, закрити сесію; FIFO-видача 4 A сьогодні.",
        "expectedText": "A=6; production record відсутній."
      },
      {
        "stepOrder": 3,
        "actionText": "Через UI встановити власного отримувача, вибрати B та натиснути Шукати.",
        "expectedText": "Точне переміщення A, сума B=8; API isProduct=true; залишки незмінні."
      }
    ],
    "createdAt": "2026-12-19T09:43:51.009337",
    "updatedAt": "2026-12-19T09:57:41.106069"
  }
]
```

# stage-final-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 172,
    "featureId": "REQ-BAT-FILTER",
    "title": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
    "description": "Додати точки вильоту до фільтра Локації.",
    "documentation": "# REQ-BAT-FILTER — CPMA-5879: точки вильоту у залишках батальйону\n\nДжерело: опис CPMA-5879, наданий користувачем 2026-12-17.\nСередовище ERP: dev, https://dev.cukerochka.sbs/server.\n\nКористувач батальйону має бачити залишки конкретних БЧ на конкретних точках вильоту та порівнювати їх. У фільтр «Локації» сторінки залишків батальйону додаються точки вильоту; наявна фільтрація складів зберігається.\n\n| AC | Погоджена поведінка |\n|---|---|\n| AC-01 | У «Локаціях» вибраного батальйону доступні його точки вильоту та склади. |\n| AC-02 | Вибір однієї точки показує точні залишки БЧ цієї точки без залишків інших точок і складів. Пошук БЧ працює разом із фільтром. |\n| AC-03 | Можна вибрати декілька точок і склад, порівняти їхні залишки; підсумок дорівнює сумі вибраних залишків. Прибирання вибору повертає залишки батальйону. |\n| AC-04 | Фільтр дотримується доступу: чужі точки недоступні користувачу; запити фільтра не змінюють запаси вибраних і контрольних локацій. |\n\nAC-02–04 деталізують заявлену мету й регресію наявного фільтра. Експорт і вкладені екіпажі не змінювались у наданому описі, до scope цього прогону не включені. Конкурентний сценарій не застосовується: операція лише читає стан, не резервує та не змінює залишки.\n",
    "module": "BAT",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 886,
        "acId": "AC-01",
        "text": "У «Локаціях» вибраного батальйону доступні його точки вильоту та склади.",
        "featureDbId": 172,
        "featureId": "REQ-BAT-FILTER",
        "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
        "testIds": [
          "TC-BAT-FILTER-UI-001"
        ]
      },
      {
        "id": 887,
        "acId": "AC-02",
        "text": "Вибір однієї точки показує точні залишки БЧ цієї точки без залишків інших точок і складів. Пошук БЧ працює разом із фільтром.",
        "featureDbId": 172,
        "featureId": "REQ-BAT-FILTER",
        "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
        "testIds": [
          "TC-BAT-FILTER-API-001"
        ]
      },
      {
        "id": 888,
        "acId": "AC-03",
        "text": "Можна вибрати декілька точок і склад, порівняти їхні залишки; підсумок дорівнює сумі вибраних залишків. Прибирання вибору повертає залишки батальйону.",
        "featureDbId": 172,
        "featureId": "REQ-BAT-FILTER",
        "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
        "testIds": [
          "TC-BAT-FILTER-UI-002"
        ]
      },
      {
        "id": 889,
        "acId": "AC-04",
        "text": "Фільтр дотримується доступу: чужі точки недоступні користувачу; запити фільтра не змінюють запаси вибраних і контрольних локацій.",
        "featureDbId": 172,
        "featureId": "REQ-BAT-FILTER",
        "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
        "testIds": [
          "TC-BAT-FILTER-API-002"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1998,
      "testId": "TC-BAT-FILTER-API-001",
      "title": "Точні залишки окремої точки та комбінації точок і складу",
      "description": "src/test/java/com/erp/tests/functional/inventory/BattalionLocationFilterApiTest.java#singleAndCombinedLocationsHaveExactIsolatedStock",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні батальйон, 2 точки, склад, чужа точка; ADMIN arrange, окремий користувач з правами на створене піддерево.",
      "testData": null,
      "expectedResult": "Вибір однієї точки показує точні залишки БЧ цієї точки без залишків інших точок і складів. Пошук БЧ працює разом із фільтром.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-5879",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BAT-FILTER-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:32:39",
      "executionStatusComment": null,
      "acceptanceCriterionId": 887,
      "acId": "AC-02",
      "featureDbId": 172,
      "featureId": "REQ-BAT-FILTER",
      "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Точні залишки окремої точки та комбінації точок і складу",
          "expectedText": "Вибір однієї точки показує точні залишки БЧ цієї точки без залишків інших точок і складів. Пошук БЧ працює разом із фільтром."
        }
      ],
      "createdAt": "2026-12-17T15:24:53.463104",
      "updatedAt": "2026-12-17T15:34:33.389115"
    },
    {
      "id": 1999,
      "testId": "TC-BAT-FILTER-API-002",
      "title": "Чужа точка недоступна, читання не змінює запасів",
      "description": "src/test/java/com/erp/tests/functional/inventory/BattalionLocationFilterApiTest.java#outsiderPointIsDeniedAndStocksAreUnchanged",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні батальйон, 2 точки, склад, чужа точка; ADMIN arrange, окремий користувач з правами на створене піддерево.",
      "testData": null,
      "expectedResult": "Фільтр дотримується доступу: чужі точки недоступні користувачу; запити фільтра не змінюють запаси вибраних і контрольних локацій.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-5879",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BAT-FILTER-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:32:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 889,
      "acId": "AC-04",
      "featureDbId": 172,
      "featureId": "REQ-BAT-FILTER",
      "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Чужа точка недоступна, читання не змінює запасів",
          "expectedText": "Фільтр дотримується доступу: чужі точки недоступні користувачу; запити фільтра не змінюють запаси вибраних і контрольних локацій."
        }
      ],
      "createdAt": "2026-12-17T15:24:59.826086",
      "updatedAt": "2026-12-17T15:34:33.415739"
    },
    {
      "id": 2000,
      "testId": "TC-BAT-FILTER-UI-001",
      "title": "Точки вильоту й склад доступні, фільтруються та порівнюються",
      "description": "src/test/java/com/erp/tests/ui/BattalionLocationFilterUiTest.java#flyPointsCanBeSelectedAndComparedWithWarehouse",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; власні батальйон, 2 точки, склад, чужа точка; ADMIN arrange, окремий користувач з правами на створене піддерево.",
      "testData": null,
      "expectedResult": "У «Локаціях» вибраного батальйону доступні його точки вильоту та склади.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-5879",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BAT-FILTER-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:33:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 886,
      "acId": "AC-01",
      "featureDbId": 172,
      "featureId": "REQ-BAT-FILTER",
      "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Точки вильоту й склад доступні, фільтруються та порівнюються",
          "expectedText": "У «Локаціях» вибраного батальйону доступні його точки вильоту та склади."
        }
      ],
      "createdAt": "2026-12-17T15:25:06.143858",
      "updatedAt": "2026-12-17T15:34:33.443965"
    },
    {
      "id": 2001,
      "testId": "TC-BAT-FILTER-UI-002",
      "title": "Прибирання вибору повертає батальйон; чужа точка відсутня",
      "description": "src/test/java/com/erp/tests/ui/BattalionLocationFilterUiTest.java#removingSelectionRestoresBattalionAndOutsiderIsAbsent",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; власні батальйон, 2 точки, склад, чужа точка; ADMIN arrange, окремий користувач з правами на створене піддерево.",
      "testData": null,
      "expectedResult": "Можна вибрати декілька точок і склад, порівняти їхні залишки; підсумок дорівнює сумі вибраних залишків. Прибирання вибору повертає залишки батальйону.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-5879",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BAT-FILTER-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:33:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 888,
      "acId": "AC-03",
      "featureDbId": 172,
      "featureId": "REQ-BAT-FILTER",
      "featureTitle": "CPMA-5879: точки вильоту у фільтрі залишків батальйону",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прибирання вибору повертає батальйон; чужа точка відсутня",
          "expectedText": "Можна вибрати декілька точок і склад, порівняти їхні залишки; підсумок дорівнює сумі вибраних залишків. Прибирання вибору повертає залишки батальйону."
        }
      ],
      "createdAt": "2026-12-17T15:25:12.480081",
      "updatedAt": "2026-12-17T15:34:33.475939"
    }
  ],
  "runs": [
    {
      "id": 432,
      "name": "AUTO CPMA-5879 — cpma-5879-adjacent-r1",
      "url": "http://localhost:18100/test-runs/432"
    },
    {
      "id": 430,
      "name": "AUTO CPMA-5879 — cpma-5879-dev-r1",
      "url": "http://localhost:18100/test-runs/430"
    },
    {
      "id": 431,
      "name": "AUTO CPMA-5879 — cpma-5879-dev-r2",
      "url": "http://localhost:18100/test-runs/431"
    },
    {
      "id": 433,
      "name": "AUTO CPMA-5879 — cpma-5879-dev-r3",
      "url": "http://localhost:18100/test-runs/433"
    }
  ],
  "verified": true
}
```

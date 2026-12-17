# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "report": {
    "baseUrl": "http://localhost:18100",
    "feature": {
      "created": true,
      "updated": false
    },
    "acceptanceCriteria": {
      "created": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04"
      ],
      "updated": []
    },
    "testCases": {
      "created": [
        "TC-NSP-STOCK-API-001",
        "TC-NSP-STOCK-UI-001",
        "TC-NSP-STOCK-UI-002",
        "TC-NSP-STOCK-UI-003",
        "TC-NSP-STOCK-UI-004"
      ],
      "updated": []
    },
    "verification": {
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "parentFeatureId": "REQ-NON-SER-MAN",
      "status": "ACTIVE",
      "documentationLength": 2714,
      "documentationSha256": "63a813e73ba98cf5f4c73ac30b8b3dd00b30d31f973c0ae6359853d40a3e159c",
      "sourceDocumentationSha256": "63a813e73ba98cf5f4c73ac30b8b3dd00b30d31f973c0ae6359853d40a3e159c",
      "requiredAcPresent": true,
      "managedAcCount": 4,
      "managedCaseCount": 5,
      "automatedCaseCount": 5,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-NSP-STOCK-API-001": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-NSP-STOCK-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-001": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-001"
          ],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-002": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-002"
          ],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-003": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-003"
          ],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-004": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-004"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 163,
    "featureId": "REQ-NSP-STOCK-OPTIONS",
    "title": "Несерійне виробництво: лише ненульові залишки сировини",
    "description": "Погоджена вимога користувача 17.12.2026: список ресурсів на формі створення містить лише ненульові залишки.",
    "documentation": "# REQ-NSP-STOCK-OPTIONS — сировина з ненульовими залишками\n\nПогоджено користувачем 17.12.2026: на формі створення несерійного виробництва\nсписок ресурсів має містити лише записи з ненульовими залишками.\nБатьківська вимога: REQ-NON-SER-MAN. ERP: dev.\n\n## Критерії приймання\n\n- AC-01: у списку сировини створення доступні ресурси з додатним залишком\n  поточної локації, зокрема дробовим 0.25. Нульовий складський рядок\n  відсутній у повному списку та пошуку. Для валідних невід'ємних запасів\n  ненульовий залишок означає >0; негативний запас не створюємо штучно.\n- AC-02: залишок іншої локації не робить ресурс доступним у поточній;\n  ресурс лише каталогу відсутній. Порожня локація має порожній список.\n  Перегляд/пошук не змінюють запаси.\n- AC-03: після зміни залишку 0 → 0.5 → 0 повторне відкриття створення\n  відповідно додає та прибирає ресурс. Інші ресурси й контрольна локація незмінні.\n- AC-04 (суміжна регресія чинної вимоги): редагування зберігає раніше\n  використану сировину при нульовому поточному залишку; доступно = поточний\n  залишок + використано на цей виріб. Правка лише опису не списує запаси повторно.\n\n## Автоматизація\n\n| AC | TC | Метод |\n|---|---|---|\n| 01,02 | TC-NSP-STOCK-API-001 | NonSeriesStockOptionsApiTest#formSourceKeepsExactLocalQuantitiesAndIsolation |\n| 01,02 | TC-NSP-STOCK-UI-001 | NonSeriesStockOptionsUiTest#listsOnlyNonZeroLocalStockIncludingFractions |\n| 03 | TC-NSP-STOCK-UI-002 | NonSeriesStockOptionsUiTest#reopeningReflectsStockTransitions |\n| 02 | TC-NSP-STOCK-UI-003 | NonSeriesStockOptionsUiTest#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation |\n| 04 | TC-NSP-STOCK-UI-004 | NonSeriesStockOptionsUiTest#editKeepsPreviouslyConsumedMaterialAtZeroStock |\n\nПідтримуваний suite: `non-series-stock-options`; класи також у\n`non-series-production`, `ui` (UI-клас), `regression`.\nADMIN; власні root/main/control/empty локації, 5 власних ресурсів.\nСпільні unit/category тільки читаються. Інвентаризація створює контрольні\nзапаси; усі змінені ID належать цьому прогону. Cleanup: видалення власного\nвиробництва, обнулення/видалення власних складських рядків, архівація\nресурсів і локацій з повторним GET active=false.\n\nФільтр виконує лише читання, не змінює резерви чи баланс, не генерує номерів.\nПерегони списання та server-side overdraw не змінюються цією фічею;\nокремий конкурентний сценарій тут не потрібен. Актуальність після мутації\nперевіряється повторним відкриттям; live-оновлення вже відкритого dropdown\nі повна RBAC-матриця не є новими вимогами цього запиту.\n\nBackend-контракт `InventoryController#getStorageItems` фільтрує amount>0;\nfrontend читає `/storages/{id}/storage-item`. Тести перевіряють фактичний UI,\nа не вважають наявність коду доказом розгортання.\n",
    "module": "NSP",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-NON-SER-MAN",
    "acceptanceCriteria": [
      {
        "id": 814,
        "acId": "AC-01",
        "text": "На створенні доступні лише додатні залишки поточної локації, включно з 0.25. Нульовий складський рядок відсутній у повному списку й пошуку.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-API-001",
          "TC-NSP-STOCK-UI-001"
        ]
      },
      {
        "id": 815,
        "acId": "AC-02",
        "text": "Інші локації й ресурс лише каталогу не підмішуються; порожня локація має порожній список. Перегляд не змінює залишки.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-003"
        ]
      },
      {
        "id": 816,
        "acId": "AC-03",
        "text": "Після переходів 0 → 0.5 → 0 повторне відкриття відповідно додає та прибирає ресурс; сусідні ресурси й контрольна локація незмінні.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-002"
        ]
      },
      {
        "id": 817,
        "acId": "AC-04",
        "text": "Суміжна регресія: редагування зберігає раніше витрачену сировину при поточному залишку 0; доступно=поточний залишок+витрачено. Правка опису не змінює запасів.",
        "featureDbId": 163,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
        "testIds": [
          "TC-NSP-STOCK-UI-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1884,
      "testId": "TC-NSP-STOCK-API-001",
      "title": "Точні залишки та ізоляція джерела форми",
      "description": "src/test/java/com/erp/tests/functional/non_series_production/NonSeriesStockOptionsApiTest.java#formSourceKeepsExactLocalQuantitiesAndIsolation\nSuite: non-series-stock-options; regression.\nПрочитати /storage-item головної, контрольної та порожньої локацій.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Cleanup: видалення власного виробу та складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "3 і 0.25 тільки на головній; 7 і 5 тільки на контрольній; порожня локація порожня, без дублів і змін запасів.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-NSP-STOCK-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 814,
      "acId": "AC-01",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прочитати /storage-item головної, контрольної та порожньої локацій.",
          "expectedText": "3 і 0.25 тільки на головній; 7 і 5 тільки на контрольній; порожня локація порожня, без дублів і змін запасів."
        }
      ],
      "createdAt": "2026-12-17T08:52:02.519816",
      "updatedAt": "2026-12-17T08:52:02.53704"
    },
    {
      "id": 1885,
      "testId": "TC-NSP-STOCK-UI-001",
      "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#listsOnlyNonZeroLocalStockIncludingFractions\nSuite: non-series-stock-options; regression.\nЖурнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Cleanup: видалення власного виробу та складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Рівно два ресурси із 3 та 0.25. Нульовий, чужої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 814,
      "acId": "AC-01",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.",
          "expectedText": "Рівно два ресурси із 3 та 0.25. Нульовий, чужої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:06.665532",
      "updatedAt": "2026-12-17T08:52:06.683538"
    },
    {
      "id": 1886,
      "testId": "TC-NSP-STOCK-UI-002",
      "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#reopeningReflectsStockTransitions\nSuite: non-series-stock-options; regression.\nІнвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Cleanup: видалення власного виробу та складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Ресурс з’являється при 0.5 та зникає при 0; інші залишки й контрольна локація незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 816,
      "acId": "AC-03",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Інвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.",
          "expectedText": "Ресурс з’являється при 0.5 та зникає при 0; інші залишки й контрольна локація незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:10.814963",
      "updatedAt": "2026-12-17T08:52:10.834214"
    },
    {
      "id": 1887,
      "testId": "TC-NSP-STOCK-UI-003",
      "title": "Зміна workspace та порожня локація",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation\nSuite: non-series-stock-options; regression.\nУ sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Cleanup: видалення власного виробу та складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Лише два локальні ресурси 7 і 5; у порожній жодного. Каталог та інші локації не підмішуються.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 815,
      "acId": "AC-02",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.",
          "expectedText": "Лише два локальні ресурси 7 і 5; у порожній жодного. Каталог та інші локації не підмішуються."
        }
      ],
      "createdAt": "2026-12-17T08:52:14.965196",
      "updatedAt": "2026-12-17T08:52:14.985583"
    },
    {
      "id": 1888,
      "testId": "TC-NSP-STOCK-UI-004",
      "title": "Редагування після повної витрати сировини",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editKeepsPreviouslyConsumedMaterialAtZeroStock\nSuite: non-series-stock-options; regression.\nСтворити власний виріб із витратою всіх 3 одиниць; через UI відкрити редагування й змінити опис; GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Cleanup: видалення власного виробу та складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Вибрана сировина залишається, доступно=3 при поточному 0; опис збережено, використання=3, запаси незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 817,
      "acId": "AC-04",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: лише ненульові залишки сировини",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити власний виріб із витратою всіх 3 одиниць; через UI відкрити редагування й змінити опис; GET.",
          "expectedText": "Вибрана сировина залишається, доступно=3 при поточному 0; опис збережено, використання=3, запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:19.171666",
      "updatedAt": "2026-12-17T08:52:19.188232"
    }
  ],
  "readbackVerified": true
}
```

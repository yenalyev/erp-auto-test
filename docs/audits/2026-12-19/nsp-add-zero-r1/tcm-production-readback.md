# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "report": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-NSP-STOCK-API-001",
        "TC-NSP-STOCK-UI-001",
        "TC-NSP-STOCK-UI-002",
        "TC-NSP-STOCK-UI-003",
        "TC-NSP-STOCK-UI-004",
        "TC-NSP-STOCK-UI-005",
        "TC-NSP-STOCK-UI-006",
        "TC-NSP-STOCK-UI-007"
      ]
    },
    "verification": {
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "parentFeatureId": "REQ-NON-SER-MAN",
      "status": "ACTIVE",
      "documentationLength": 4975,
      "documentationSha256": "9c558970e945490a0cb5c4969b9be5f3f4a181a5f7b4f5084335fcd2a48a36f9",
      "sourceDocumentationSha256": "9c558970e945490a0cb5c4969b9be5f3f4a181a5f7b4f5084335fcd2a48a36f9",
      "requiredAcPresent": true,
      "managedAcCount": 5,
      "managedCaseCount": 8,
      "automatedCaseCount": 8,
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
        },
        "TC-NSP-STOCK-UI-005": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-005"
          ],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-006": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-006"
          ],
          "stepCount": 1
        },
        "TC-NSP-STOCK-UI-007": {
          "featureId": "REQ-NSP-STOCK-OPTIONS",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-NSP-STOCK-UI-007"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 233,
    "featureId": "REQ-NSP-STOCK-OPTIONS",
    "title": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
    "description": "Погоджено користувачем 17.12.2026: створення й додавання сировини при редагуванні — лише додатні залишки поточної локації; на редагуванні вся раніше використана сировина відображається незалежно від поточного залишку.",
    "documentation": "# REQ-NSP-STOCK-OPTIONS — збережена сировина та ресурси для додавання\n\nПогоджено користувачем 17.12.2026: на формі створення несерійного виробництва\nсписок ресурсів має містити лише записи з ненульовими залишками.\nУточнення користувача 17.12.2026: під час редагування показувати всю раніше\nвикористану сировину, навіть із нульовим поточним залишком; для додавання\nпропонувати лише ресурси з додатним залишком поточної локації.\nБатьківська вимога: REQ-NON-SER-MAN. ERP: dev.\n\n## Критерії приймання\n\n- AC-01: у списку сировини створення доступні ресурси з додатним залишком\n  поточної локації, зокрема дробовим 0.25. Нульовий складський рядок\n  відсутній у повному списку та пошуку. Для валідних невід'ємних запасів\n  ненульовий залишок означає >0; негативний запас не створюємо штучно.\n- AC-02: залишок іншої локації не робить ресурс доступним у поточній;\n  ресурс лише каталогу відсутній. Порожня локація має порожній список.\n  Перегляд/пошук не змінюють запаси.\n- AC-03: після зміни залишку 0 → 0.5 → 0 повторне відкриття створення\n  відповідно додає та прибирає ресурс. Інші ресурси й контрольна локація незмінні.\n- AC-04: форма редагування показує ВСЮ раніше використану сировину з її\n  збереженими кількостями, зокрема одночасно рядки з нульовим і додатним\n  поточним залишком. Доступно = поточний залишок + використано на цей виріб.\n  Правка лише опису зберігає всі рядки та не списує запаси повторно.\n- AC-05: у новому рядку сировини при редагуванні повний список і пошук\n  пропонують лише ресурси з поточним додатним залишком цієї локації,\n  зокрема дробовим. Раніше використаний ресурс із поточним 0 відображається\n  в збереженому рядку, але не стає кандидатом для додавання. Ресурси лише\n  каталогу чи інших локацій відсутні. Без додатних локальних залишків список\n  додавання порожній, навіть якщо виріб має збережену сировину.\n  Додавання дозволеної сировини зберігає попередні рядки й списує лише\n  її нову витрату; сусідні ресурси й локації незмінні.\n\n## Автоматизація\n\n| AC | TC | Метод |\n|---|---|---|\n| 01,02 | TC-NSP-STOCK-API-001 | NonSeriesStockOptionsApiTest#formSourceKeepsExactLocalQuantitiesAndIsolation |\n| 01,02 | TC-NSP-STOCK-UI-001 | NonSeriesStockOptionsUiTest#listsOnlyNonZeroLocalStockIncludingFractions |\n| 03 | TC-NSP-STOCK-UI-002 | NonSeriesStockOptionsUiTest#reopeningReflectsStockTransitions |\n| 02 | TC-NSP-STOCK-UI-003 | NonSeriesStockOptionsUiTest#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation |\n| 04 | TC-NSP-STOCK-UI-004 | NonSeriesStockOptionsUiTest#editKeepsPreviouslyConsumedMaterialAtZeroStock |\n| 04 | TC-NSP-STOCK-UI-007 | NonSeriesStockOptionsUiTest#editValidatesCurrentStockPlusPreviouslyConsumedQuantity |\n| 05 | TC-NSP-STOCK-UI-005 | NonSeriesStockOptionsUiTest#editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage |\n| 05 | TC-NSP-STOCK-UI-006 | NonSeriesStockOptionsUiTest#editHasNoAddOptionsWhenAllLocalStockIsConsumed |\n\nTC-UI-004: два раніше використані ресурси — 3 при поточному 0 та 0.125 при\nпоточному 0.125. TC-UI-005: до того самого рецепта додати третій ресурс\nз поточним 0.5 і витратою 0.25; повторний GET зберігає всі три рядки.\nTC-UI-006: обидва збережені ресурси витрачено повністю, для додавання немає варіантів.\nУточнено 19.12.2026: перевіряються повний список і пошук кожного з трьох\nнульових ресурсів, включно з невикористаним у виробі. Помилка списку не\nперериває перевірки пошуку та повторного GET рецепта і запасів.\nЦе перевірки двох незалежних наборів даних: збережений рецепт та доступні\nкандидати нового рядка. Спільний dropdown не має приховувати збережений рецепт\nабо повертати нульовий ресурс для нового додавання.\n\nTC-UI-007 перевіряє межі у реальній формі без збереження: для поточного 0\nі раніше використаних 3 допустимо 3, але не 3.001; для поточного 0.125\nі раніше використаних 0.125 допустимо 0.25, але не 0.251. Повторний GET\nпідтверджує незмінність рецепта та запасів. Це перевірка клієнтської\nвалідації; конкурентне списання та серверна валідація не входять у цей AC.\n\nПідтримуваний suite: `non-series-stock-options`; класи також у\n`non-series-production`, `ui` (UI-клас), `regression`.\nADMIN; власні root/main/control/empty локації, 5 власних ресурсів.\nСпільні unit/category тільки читаються. Інвентаризація створює контрольні\nзапаси; усі змінені ID належать цьому прогону. Cleanup: видалення власного\nвиробництва, обнулення/видалення власних складських рядків, архівація\nресурсів і локацій з повторним GET active=false.\n\nФільтр виконує лише читання, не змінює резерви чи баланс, не генерує номерів.\nПерегони списання та server-side overdraw не змінюються цією фічею;\nокремий конкурентний сценарій тут не потрібен. Актуальність після мутації\nперевіряється повторним відкриттям; live-оновлення вже відкритого dropdown\nі повна RBAC-матриця не є новими вимогами цього запиту.\n\nBackend-контракт `InventoryController#getStorageItems` фільтрує amount>0;\nfrontend читає `/storages/{id}/storage-item`. Тести перевіряють фактичний UI,\nа не вважають наявність коду доказом розгортання.\n",
    "module": "NSP",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-NON-SER-MAN",
    "acceptanceCriteria": [
      {
        "id": 1279,
        "acId": "AC-01",
        "text": "На створенні доступні лише додатні залишки поточної локації, включно з 0.25. Нульовий складський рядок відсутній у повному списку й пошуку.",
        "featureDbId": 233,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
        "testIds": [
          "TC-NSP-STOCK-API-001",
          "TC-NSP-STOCK-UI-001"
        ]
      },
      {
        "id": 1280,
        "acId": "AC-02",
        "text": "Інші локації й ресурс лише каталогу не підмішуються; порожня локація має порожній список. Перегляд не змінює залишки.",
        "featureDbId": 233,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
        "testIds": [
          "TC-NSP-STOCK-UI-003"
        ]
      },
      {
        "id": 1281,
        "acId": "AC-03",
        "text": "Після переходів 0 → 0.5 → 0 повторне відкриття відповідно додає та прибирає ресурс; сусідні ресурси й контрольна локація незмінні.",
        "featureDbId": 233,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
        "testIds": [
          "TC-NSP-STOCK-UI-002"
        ]
      },
      {
        "id": 1282,
        "acId": "AC-04",
        "text": "Погоджено користувачем 17.12.2026: редагування показує ВСЮ раніше використану сировину та її збережені кількості, зокрема рядки з нульовим і додатним поточним залишком. Доступно=поточний залишок+витрачено на цей виріб. Правка лише опису зберігає всі рядки й не змінює запасів.",
        "featureDbId": 233,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
        "testIds": [
          "TC-NSP-STOCK-UI-004",
          "TC-NSP-STOCK-UI-007"
        ]
      },
      {
        "id": 1283,
        "acId": "AC-05",
        "text": "Погоджено користувачем 17.12.2026: для додавання сировини при редагуванні повний список і пошук містять лише ресурси з поточним додатним залишком цієї локації, включно з дробовим. Раніше використаний ресурс із поточним 0 залишається у збереженому рядку, але відсутній серед кандидатів нового рядка. Ресурси лише інших локацій чи каталогу відсутні. Без додатних локальних залишків список додавання порожній. Додавання зберігає попередні рядки й списує лише нову витрату; інші запаси й локації незмінні.",
        "featureDbId": 233,
        "featureId": "REQ-NSP-STOCK-OPTIONS",
        "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
        "testIds": [
          "TC-NSP-STOCK-UI-005",
          "TC-NSP-STOCK-UI-006"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2950,
      "testId": "TC-NSP-STOCK-API-001",
      "title": "Точні залишки та ізоляція джерела форми",
      "description": "src/test/java/com/erp/tests/functional/non_series_production/NonSeriesStockOptionsApiTest.java#formSourceKeepsExactLocalQuantitiesAndIsolation\nSuite: non-series-stock-options; regression.\nПрочитати /storage-item головної, контрольної та порожньої локацій.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:05:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1279,
      "acId": "AC-01",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прочитати /storage-item головної, контрольної та порожньої локацій.",
          "expectedText": "3 і 0.25 тільки на головній; 7 і 5 тільки на контрольній; порожня локація порожня, без дублів і змін запасів."
        }
      ],
      "createdAt": "2026-12-17T08:54:10.86128",
      "updatedAt": "2026-12-19T09:12:59.225022"
    },
    {
      "id": 2951,
      "testId": "TC-NSP-STOCK-UI-001",
      "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#listsOnlyNonZeroLocalStockIncludingFractions\nSuite: non-series-stock-options; regression.\nЖурнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:07:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1279,
      "acId": "AC-01",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.",
          "expectedText": "Рівно два ресурси із 3 та 0.25. Нульовий, чужої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:54:38.649044",
      "updatedAt": "2026-12-19T09:12:59.500391"
    },
    {
      "id": 2952,
      "testId": "TC-NSP-STOCK-UI-002",
      "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#reopeningReflectsStockTransitions\nSuite: non-series-stock-options; regression.\nІнвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:07:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1281,
      "acId": "AC-03",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Інвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.",
          "expectedText": "Ресурс з’являється при 0.5 та зникає при 0; інші залишки й контрольна локація незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:55:06.38819",
      "updatedAt": "2026-12-19T09:12:59.731201"
    },
    {
      "id": 2953,
      "testId": "TC-NSP-STOCK-UI-003",
      "title": "Зміна workspace та порожня локація",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#switchingLocationsDoesNotLeakOptionsIntoEmptyLocation\nSuite: non-series-stock-options; regression.\nУ sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:07:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1280,
      "acId": "AC-02",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.",
          "expectedText": "Лише два локальні ресурси 7 і 5; у порожній жодного. Каталог та інші локації не підмішуються."
        }
      ],
      "createdAt": "2026-12-17T08:55:34.228011",
      "updatedAt": "2026-12-19T09:13:00.020266"
    },
    {
      "id": 2954,
      "testId": "TC-NSP-STOCK-UI-004",
      "title": "Редагування показує всю збережену сировину незалежно від поточного залишку",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editKeepsPreviouslyConsumedMaterialAtZeroStock\nSuite: non-series-stock-options; regression.\nСтворити виріб із двома ресурсами: витрати 3 та 0.125, поточні залишки 0 та 0.125. Відкрити редагування, перевірити обидва рядки, змінити лише опис; повторний GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Обидва ресурси відображаються з витратами 3 та 0.125, доступно відповідно 3 та 0.25. Опис збережено, обидва рядки й запаси незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:07:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1282,
      "acId": "AC-04",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із двома ресурсами: витрати 3 та 0.125, поточні залишки 0 та 0.125. Відкрити редагування, перевірити обидва рядки, змінити лише опис; повторний GET.",
          "expectedText": "Обидва ресурси відображаються з витратами 3 та 0.125, доступно відповідно 3 та 0.25. Опис збережено, обидва рядки й запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:56:01.998397",
      "updatedAt": "2026-12-19T09:13:00.300765"
    },
    {
      "id": 2955,
      "testId": "TC-NSP-STOCK-UI-005",
      "title": "Редагування: додавання лише з додатного залишку поточної локації",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editAddsOnlyPositiveLocalStockWithoutLosingPreviousUsage\nSuite: non-series-stock-options; regression.\nСтворити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:06:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1283,
      "acId": "AC-05",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.",
          "expectedText": "Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:18:32.84266",
      "updatedAt": "2026-12-19T09:13:00.592619"
    },
    {
      "id": 2956,
      "testId": "TC-NSP-STOCK-UI-006",
      "title": "Редагування: порожній список додавання при повністю витраченій сировині",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editHasNoAddOptionsWhenAllLocalStockIsConsumed\nSuite: non-series-stock-options; regression.\nСтворити виріб із витратою всіх 3 та 0.25 двох ресурсів; третій ресурс має 0. Відкрити редагування → Додати; перевірити повний список і пошук усіх трьох нульових ресурсів, включно з невикористаним; повторно GET рецепта та запасів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "Новий рядок має порожній список і пошук. Раніше використані ресурси не стають кандидатами при поточному 0; збережений рецепт і залишки не змінюються.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:06:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1283,
      "acId": "AC-05",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із витратою всіх 3 та 0.25 двох ресурсів; третій ресурс має 0. Відкрити редагування → Додати; перевірити повний список і пошук усіх трьох нульових ресурсів, включно з невикористаним; повторно GET рецепта та запасів.",
          "expectedText": "Новий рядок має порожній список і пошук. Раніше використані ресурси не стають кандидатами при поточному 0; збережений рецепт і залишки не змінюються."
        }
      ],
      "createdAt": "2026-12-17T09:19:00.643486",
      "updatedAt": "2026-12-19T09:13:00.894478"
    },
    {
      "id": 2960,
      "testId": "TC-NSP-STOCK-UI-007",
      "title": "Редагування: точна межа витрати дорівнює поточному залишку плюс раніше використано",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editValidatesCurrentStockPlusPreviouslyConsumedQuantity\nSuite: non-series-stock-options; regression.\nВідкрити виріб із витратами 3 та 0.125, залишками 0 та 0.125. Для другого рядка перевірити 0.25 та 0.251, відновити 0.125; для першого перевірити 3.001 та 3. Не зберігати зміни, повторити GET рецепта й залишків.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/main/control/empty локації й 5 ресурсів; без фіксованих ID.",
      "testData": "main: 3,0.25,0; control: 7,5; empty: порожня. Редагування: витрати 3+0.125 або 3+0.25. UI-005: третій ресурс 0.5, додається 0.25. Cleanup: видалення власного виробу, відновлення власного zero до 0, видалення складських рядків; архівація ресурсів/локацій із GET active=false.",
      "expectedResult": "3 та 0.25 дозволено; 3.001 та 0.251 блокують збереження і показують помилку залишків. Збережений рецепт, поточні запаси та контрольна локація незмінні.",
      "tags": "non-series-production,stock-options,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-NSP-STOCK-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:07:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1282,
      "acId": "AC-04",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити виріб із витратами 3 та 0.125, залишками 0 та 0.125. Для другого рядка перевірити 0.25 та 0.251, відновити 0.125; для першого перевірити 3.001 та 3. Не зберігати зміни, повторити GET рецепта й залишків.",
          "expectedText": "3 та 0.25 дозволено; 3.001 та 0.251 блокують збереження і показують помилку залишків. Збережений рецепт, поточні запаси та контрольна локація незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:04:22.108406",
      "updatedAt": "2026-12-19T09:13:01.152634"
    }
  ],
  "readbackVerified": true
}
```

# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 371,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 371,
    "name": "AUTO CPMA-6666 — ненульові залишки створення та регресія редагування — 2026-12-17 r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 70,
    "testPlanName": "AUTO TP REQ-NSP-STOCK-OPTIONS",
    "startedAt": "2026-12-17T08:57:26.286033",
    "completedAt": "2026-12-17T08:57:26.528979",
    "createdAt": "2026-12-17T08:57:26.286263",
    "items": [
      {
        "id": 18382,
        "testId": "TC-NSP-STOCK-API-001",
        "title": "Точні залишки та ізоляція джерела форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-API-001",
        "executedAt": "2026-12-17T10:52:55"
      },
      {
        "id": 18383,
        "testId": "TC-NSP-STOCK-UI-001",
        "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-001",
        "executedAt": "2026-12-17T10:54:56"
      },
      {
        "id": 18384,
        "testId": "TC-NSP-STOCK-UI-002",
        "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-002",
        "executedAt": "2026-12-17T10:55:02"
      },
      {
        "id": 18385,
        "testId": "TC-NSP-STOCK-UI-003",
        "title": "Зміна workspace та порожня локація",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-003",
        "executedAt": "2026-12-17T10:55:16"
      },
      {
        "id": 18386,
        "testId": "TC-NSP-STOCK-UI-004",
        "title": "Редагування після повної витрати сировини",
        "status": "FAIL",
        "actualResult": "Після повної витрати 3 одиниць сировини поле ресурсу порожнє, доступно=3 відсутнє. Правка опису та повторний GET не виконані. Combobox для ресурсу «nsp-stock-dcb3883c-positive_1797497612895_T3» не знайдено у блоці «Використана сировина на одиницю» протягом 30000 мс Доказ: docs/audits/2026-12-17/nsp-stock-options-r1/evidence.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-004",
        "executedAt": "2026-12-17T10:53:51"
      }
    ]
  },
  "cases": [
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:53:51",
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
      "updatedAt": "2026-12-17T08:57:26.533219"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:54:56",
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
      "updatedAt": "2026-12-17T08:57:26.417326"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:55:02",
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
      "updatedAt": "2026-12-17T08:57:26.462282"
    },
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:52:55",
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
      "updatedAt": "2026-12-17T08:57:26.374156"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:55:16",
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
      "updatedAt": "2026-12-17T08:57:26.498974"
    }
  ],
  "readbackVerified": true
}
```

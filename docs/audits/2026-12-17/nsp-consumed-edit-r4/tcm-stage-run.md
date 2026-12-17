# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 378,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 378,
    "name": "AUTO nsp-consumed-edit-dev-20261217-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 70,
    "testPlanName": "AUTO TP REQ-NSP-STOCK-OPTIONS",
    "startedAt": "2026-12-17T10:09:24.210248",
    "completedAt": "2026-12-17T10:09:24.662897",
    "createdAt": "2026-12-17T10:09:24.210578",
    "items": [
      {
        "id": 18406,
        "testId": "TC-NSP-STOCK-API-001",
        "title": "Точні залишки та ізоляція джерела форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-API-001",
        "executedAt": "2026-12-17T12:05:35"
      },
      {
        "id": 18407,
        "testId": "TC-NSP-STOCK-UI-001",
        "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-001",
        "executedAt": "2026-12-17T12:07:24"
      },
      {
        "id": 18408,
        "testId": "TC-NSP-STOCK-UI-002",
        "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-002",
        "executedAt": "2026-12-17T12:07:30"
      },
      {
        "id": 18409,
        "testId": "TC-NSP-STOCK-UI-003",
        "title": "Зміна workspace та порожня локація",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-003",
        "executedAt": "2026-12-17T12:07:44"
      },
      {
        "id": 18410,
        "testId": "TC-NSP-STOCK-UI-004",
        "title": "Редагування показує всю збережену сировину незалежно від поточного залишку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-004",
        "executedAt": "2026-12-17T12:07:10"
      },
      {
        "id": 18411,
        "testId": "TC-NSP-STOCK-UI-005",
        "title": "Редагування: додавання лише з додатного залишку поточної локації",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --Locator expected to have count: 2\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)\n-- failure 2 --Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\nat AssertionsBase.expectImpl(AssertionsBase.java:74)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-005",
        "executedAt": "2026-12-17T12:06:34"
      },
      {
        "id": 18412,
        "testId": "TC-NSP-STOCK-UI-006",
        "title": "Редагування: порожній список додавання при повністю витраченій сировині",
        "status": "FAIL",
        "actualResult": "Locator expected to have count: 0\nReceived: 3\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"[data-slot='combobox-item']\")\n    9 × locator resolved to 3 elements\n      - unexpected value \"3\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-006",
        "executedAt": "2026-12-17T12:06:59"
      },
      {
        "id": 18413,
        "testId": "TC-NSP-STOCK-UI-007",
        "title": "Редагування: точна межа витрати дорівнює поточному залишку плюс раніше використано",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-007",
        "executedAt": "2026-12-17T12:07:17"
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
      "acceptanceCriterionId": 814,
      "acId": "AC-01",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прочитати /storage-item головної, контрольної та порожньої локацій.",
          "expectedText": "3 і 0.25 тільки на головній; 7 і 5 тільки на контрольній; порожня локація порожня, без дублів і змін запасів."
        }
      ],
      "createdAt": "2026-12-17T08:52:02.519816",
      "updatedAt": "2026-12-17T10:09:24.297911"
    },
    {
      "id": 1889,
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
      "acceptanceCriterionId": 818,
      "acId": "AC-05",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із двома ресурсами, один повністю витрачений. Третій ресурс має 0.5. Редагування → Додати: перевірити точний список і пошук, вибрати третій ресурс із витратою 0.25; зберегти й повторити GET.",
          "expectedText": "Для додавання лише два ресурси з поточними додатними залишками 0.125 і 0.5. Раніше витрачений до 0 ресурс, чужої локації й лише каталогу відсутні. Збережено всі три рядки; списано лише нові 0.25, інші запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:14:01.710389",
      "updatedAt": "2026-12-17T10:09:24.580551"
    },
    {
      "id": 1890,
      "testId": "TC-NSP-STOCK-UI-006",
      "title": "Редагування: порожній список додавання при повністю витраченій сировині",
      "description": "src/test/java/com/erp/tests/ui/NonSeriesStockOptionsUiTest.java#editHasNoAddOptionsWhenAllLocalStockIsConsumed\nSuite: non-series-stock-options; regression.\nСтворити виріб із витратою всіх 3 та 0.25 двох ресурсів. Відкрити редагування → Додати; перевірити повний список і пошук обох збережених ресурсів; повторно GET рецепта та запасів.",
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
      "acceptanceCriterionId": 818,
      "acId": "AC-05",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із витратою всіх 3 та 0.25 двох ресурсів. Відкрити редагування → Додати; перевірити повний список і пошук обох збережених ресурсів; повторно GET рецепта та запасів.",
          "expectedText": "Новий рядок має порожній список і пошук. Раніше використані ресурси не стають кандидатами при поточному 0; збережений рецепт і залишки не змінюються."
        }
      ],
      "createdAt": "2026-12-17T09:14:05.89695",
      "updatedAt": "2026-12-17T10:09:24.622034"
    },
    {
      "id": 1888,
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
      "acceptanceCriterionId": 817,
      "acId": "AC-04",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із двома ресурсами: витрати 3 та 0.125, поточні залишки 0 та 0.125. Відкрити редагування, перевірити обидва рядки, змінити лише опис; повторний GET.",
          "expectedText": "Обидва ресурси відображаються з витратами 3 та 0.125, доступно відповідно 3 та 0.25. Опис збережено, обидва рядки й запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:19.171666",
      "updatedAt": "2026-12-17T10:09:24.534687"
    },
    {
      "id": 1894,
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
      "acceptanceCriterionId": 817,
      "acId": "AC-04",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити виріб із витратами 3 та 0.125, залишками 0 та 0.125. Для другого рядка перевірити 0.25 та 0.251, відновити 0.125; для першого перевірити 3.001 та 3. Не зберігати зміни, повторити GET рецепта й залишків.",
          "expectedText": "3 та 0.25 дозволено; 3.001 та 0.251 блокують збереження і показують помилку залишків. Збережений рецепт, поточні запаси та контрольна локація незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:59:05.742336",
      "updatedAt": "2026-12-17T10:09:24.66979"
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
      "acceptanceCriterionId": 814,
      "acId": "AC-01",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал → Новий виріб → Додати; перевірити весь список і знайти ресурс з нульовим запасом.",
          "expectedText": "Рівно два ресурси із 3 та 0.25. Нульовий, чужої локації й лише каталогу відсутні; пошук нульового порожній; запаси незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:06.665532",
      "updatedAt": "2026-12-17T10:09:24.36888"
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
      "acceptanceCriterionId": 816,
      "acId": "AC-03",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Інвентаризацією змінити власний залишок на 0.5, повторно відкрити форму; обнулити й повторити.",
          "expectedText": "Ресурс з’являється при 0.5 та зникає при 0; інші залишки й контрольна локація незмінні."
        }
      ],
      "createdAt": "2026-12-17T08:52:10.814963",
      "updatedAt": "2026-12-17T10:09:24.42548"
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
      "acceptanceCriterionId": 815,
      "acId": "AC-02",
      "featureDbId": 163,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У sidebar вибрати контрольну локацію, відкрити створення; повторити для порожньої.",
          "expectedText": "Лише два локальні ресурси 7 і 5; у порожній жодного. Каталог та інші локації не підмішуються."
        }
      ],
      "createdAt": "2026-12-17T08:52:14.965196",
      "updatedAt": "2026-12-17T10:09:24.482436"
    }
  ],
  "readbackVerified": true
}
```

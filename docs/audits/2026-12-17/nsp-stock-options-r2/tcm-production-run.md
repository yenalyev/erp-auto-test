# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 700,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 700,
    "name": "AUTO NSP edit stock contract r2 — 5 PASS / 2 FAIL; configuration failure globalTeardown",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 130,
    "testPlanName": "AUTO TP REQ-NSP-STOCK-OPTIONS",
    "startedAt": "2026-12-17T09:24:00.223089",
    "completedAt": "2026-12-17T09:24:00.554573",
    "createdAt": "2026-12-17T09:24:00.223238",
    "items": [
      {
        "id": 22374,
        "testId": "TC-NSP-STOCK-API-001",
        "title": "Точні залишки та ізоляція джерела форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-API-001",
        "executedAt": "2026-12-17T11:14:27"
      },
      {
        "id": 22375,
        "testId": "TC-NSP-STOCK-UI-001",
        "title": "Створення: додатні, дробові та нульові залишки у списку й пошуку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-001",
        "executedAt": "2026-12-17T11:16:18"
      },
      {
        "id": 22376,
        "testId": "TC-NSP-STOCK-UI-002",
        "title": "Повторне відкриття після переходів 0 → 0.5 → 0",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-002",
        "executedAt": "2026-12-17T11:16:23"
      },
      {
        "id": 22377,
        "testId": "TC-NSP-STOCK-UI-003",
        "title": "Зміна workspace та порожня локація",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-003",
        "executedAt": "2026-12-17T11:16:36"
      },
      {
        "id": 22378,
        "testId": "TC-NSP-STOCK-UI-004",
        "title": "Редагування показує всю збережену сировину незалежно від поточного залишку",
        "status": "FAIL",
        "actualResult": "Продуктовий дефект: на редагуванні один із двох збережених ресурсів (витрачено 3, поточний 0) має порожнє поле; інший ресурс із додатним залишком видимий. Зміна опису й save не досягнуті. Multiple Failures (1 failure)\r\n-- failure 1 --\r\n[Збережена сировина «nsp-stock-afab1414-positive_1797498906126_T3»: назва й витрата 3.0; фактичні рядки {=3.0, nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт=0.125}] \r\nExpecting any element of:\r\n  [\"\"=3.0,\r\n    \"nsp-stock-afab1414-fraction_1797498906492_T3 - доступно: 0.25шт\"=0.125]\r\nto satisfy the given assertions requirements but none did:\r\n\r\n\"\"=3.0\r\nerror: java.lang.AssertionError: \r\nExpecting actual:\r\n  \"\"\r\nto start with:\r\n  \"nsp-stock-afab1414-positive_1797498906126_T3 - доступно:\"\r\n\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$2(NonSeriesProductionFormPage.java:232)\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$1(NonSeriesProductionFormPage.java:231)\r\n\tat com.erp.pages.NonSeriesProductionFormPage.lambda$assertUsedResourceRows$0(NonSeriesProductionFormPage.",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-004",
        "executedAt": "2026-12-17T11:16:13"
      },
      {
        "id": 22379,
        "testId": "TC-NSP-STOCK-UI-005",
        "title": "Редагування: додавання лише з додатного залишку поточної локації",
        "status": "FAIL",
        "actualResult": "Помилка автотесту: таймаут локатора вибору ресурсу після успішних перевірок списку й пошуку. Локатор виправлено; збереження та повторний GET перевіряються окремим прогоном r3. Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-3737934698587864285\\package\\lib\\server",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-005",
        "executedAt": "2026-12-17T11:15:24"
      },
      {
        "id": 22380,
        "testId": "TC-NSP-STOCK-UI-006",
        "title": "Редагування: порожній список додавання при повністю витраченій сировині",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-NSP-STOCK-UI-006",
        "executedAt": "2026-12-17T11:16:07"
      }
    ]
  },
  "cases": [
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:16:13",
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
      "updatedAt": "2026-12-17T09:24:00.484133"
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
      "executionStatusAt": "2026-12-17T11:16:18",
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
      "updatedAt": "2026-12-17T09:24:00.346796"
    },
    {
      "id": 2956,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T11:16:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1283,
      "acId": "AC-05",
      "featureDbId": 233,
      "featureId": "REQ-NSP-STOCK-OPTIONS",
      "featureTitle": "Несерійне виробництво: збережена сировина та додатні залишки для додавання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити виріб із витратою всіх 3 та 0.25 двох ресурсів. Відкрити редагування → Додати; перевірити повний список і пошук обох збережених ресурсів; повторно GET рецепта та запасів.",
          "expectedText": "Новий рядок має порожній список і пошук. Раніше використані ресурси не стають кандидатами при поточному 0; збережений рецепт і залишки не змінюються."
        }
      ],
      "createdAt": "2026-12-17T09:19:00.643486",
      "updatedAt": "2026-12-17T09:24:00.561371"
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
      "executionStatusAt": "2026-12-17T11:16:36",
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
      "updatedAt": "2026-12-17T09:24:00.438732"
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
      "executionStatusAt": "2026-12-17T11:16:23",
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
      "updatedAt": "2026-12-17T09:24:00.391748"
    },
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
      "executionStatusAt": "2026-12-17T11:14:27",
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
      "updatedAt": "2026-12-17T09:24:00.302122"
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
      "executionStatusAt": "2026-12-17T11:15:24",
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
      "updatedAt": "2026-12-17T09:24:00.521457"
    }
  ],
  "readbackVerified": true
}
```

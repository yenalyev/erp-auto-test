# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 561,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 561,
    "name": "AUTO supplier-invoice-fields-dev-20261211-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-11T15:14:37.94644",
    "completedAt": "2026-12-11T15:14:38.364039",
    "createdAt": "2026-12-11T15:14:37.946822",
    "items": [
      {
        "id": 21549,
        "testId": "TC-SIF-API-016",
        "title": "Код, одиниця документа, сорт та десяткова ціна зберігаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-016",
        "executedAt": "2026-12-11T17:09:47"
      },
      {
        "id": 21550,
        "testId": "TC-SIF-API-017",
        "title": "Введена сума зберігається незалежно від кількості й ціни",
        "status": "FAIL",
        "actualResult": "[manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-017",
        "executedAt": "2026-12-11T17:10:29"
      },
      {
        "id": 21551,
        "testId": "TC-SIF-API-018",
        "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-018",
        "executedAt": "2026-12-11T17:10:05"
      },
      {
        "id": 21552,
        "testId": "TC-SIF-API-019",
        "title": "Необов’язкові поля та нульова ціна підтримуються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-019",
        "executedAt": "2026-12-11T17:10:49"
      },
      {
        "id": 21553,
        "testId": "TC-SIF-API-020",
        "title": "Конкурентні правки реквізитів не втрачають дані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-020",
        "executedAt": "2026-12-11T17:09:11"
      },
      {
        "id": 21554,
        "testId": "TC-SIF-UI-009",
        "title": "Ручне введення суми у формі та повторне відкриття",
        "status": "FAIL",
        "actualResult": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-009",
        "executedAt": "2026-12-11T17:12:18"
      },
      {
        "id": 21555,
        "testId": "TC-SIF-UI-010",
        "title": "Картка та UI-редагування документарних реквізитів",
        "status": "FAIL",
        "actualResult": "TEST ERROR: exact accessible-name locator did not find the visibly present sum header; corrected table-scoped locator, retest separately. Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Сума, грн\").setExact(true))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-010",
        "executedAt": "2026-12-11T17:11:32"
      },
      {
        "id": 21556,
        "testId": "TC-SIF-UI-011",
        "title": "UI зберігає накладну з порожніми необов’язковими реквізитами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-011",
        "executedAt": "2026-12-11T17:11:03"
      }
    ]
  },
  "cases": [
    {
      "id": 2754,
      "testId": "TC-SIF-UI-011",
      "title": "UI зберігає накладну з порожніми необов’язковими реквізитами",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#blankOptionalDocumentFieldsCanBeSavedThroughUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-011"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:11:03",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN: назва й кількість; код/од./сорт/ціна порожні; save draft; GET та повторне відкриття.",
          "expectedText": "Збереження дозволене; реквізити порожні, ціна відсутня; у відповідних колонках картки прочерки; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:13:45.360031",
      "updatedAt": "2026-12-11T15:14:38.373892"
    },
    {
      "id": 2753,
      "testId": "TC-SIF-UI-010",
      "title": "Картка та UI-редагування документарних реквізитів",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:11:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої накладної з надходження й контрольної накладної; картка показує код/од./сорт/ціну; reopen → Редагувати позиції → змінити код/од., очистити сорт → save → reload; GET.",
          "expectedText": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:13:45.125216",
      "updatedAt": "2026-12-11T15:14:38.318175"
    },
    {
      "id": 2747,
      "testId": "TC-SIF-API-016",
      "title": "Код, одиниця документа, сорт та десяткова ціна зберігаються",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#documentFieldsAndDecimalPricePersistWithoutChangingCatalogue",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-016"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:09:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити чернетку з двома рядками; код 00070196896, од. ящ., сорт ІІ / А, ціна 1057800.50; повторний GET накладної, каталогу й залишків.",
          "expectedText": "Точні значення збережені; початкові нулі та Unicode не втрачені; контрольний рядок, каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:07:25.53698",
      "updatedAt": "2026-12-11T15:14:38.039553"
    },
    {
      "id": 2748,
      "testId": "TC-SIF-API-017",
      "title": "Введена сума зберігається незалежно від кількості й ціни",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumIsPersistedInsteadOfRecalculated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Після GET sum=99.99, а не 20.50; контрольна накладна, каталог і залишки незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-017"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:10:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart create: lines[0] amount=2, unitPrice=10.25, sum=99.99; повторний GET. Окрема контрольна накладна до/після.",
          "expectedText": "Після GET sum=99.99, а не 20.50; контрольна накладна, каталог і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:07:25.726075",
      "updatedAt": "2026-12-11T15:14:38.088046"
    },
    {
      "id": 2749,
      "testId": "TC-SIF-API-018",
      "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#editingDocumentFieldsPreservesMatchedReceiptAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-018"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:10:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 4; invoice from receipt; reopen; positions із збереженими id/kind/amount, новим кодом/одиницею й очищеним сортом; GET усіх сутностей.",
          "expectedText": "Код/одиниця оновлені, сорт порожній; price, match ID/amount, covered=4 та stock=4 незмінні; sibling invoice незмінна."
        }
      ],
      "createdAt": "2026-12-11T15:07:47.301133",
      "updatedAt": "2026-12-11T15:14:38.133777"
    },
    {
      "id": 2752,
      "testId": "TC-SIF-API-020",
      "title": "Конкурентні правки реквізитів не втрачають дані",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-020"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:09:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти, barrier, одна версія positions, різні коди одного рядка; потім одночасні правки двох різних накладних; GET усіх записів.",
          "expectedText": "HTTP overlap>0; один конфліктний успіх, інший 409; збережений точний код переможця; для різних накладних обидві правки успішні, каталог і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:10:58.188515",
      "updatedAt": "2026-12-11T15:14:38.231133"
    },
    {
      "id": 2750,
      "testId": "TC-SIF-API-019",
      "title": "Необов’язкові поля та нульова ціна підтримуються",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#optionalDocumentFieldsAndZeroPriceRemainValid",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-019"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:10:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1179,
      "acId": "AC-09",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити два рядки: без нових реквізитів/ціни та з unitPrice=0; повторний GET.",
          "expectedText": "Без реквізитів збереження дозволене, поля порожні; нульова ціна збережена як 0; каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:08:15.025375",
      "updatedAt": "2026-12-11T15:14:38.180864"
    },
    {
      "id": 2751,
      "testId": "TC-SIF-UI-009",
      "title": "Ручне введення суми у формі та повторне відкриття",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Сума доступна для редагування й залишається 99.99 у формі, GET та картці; решта реквізитів точні. Відомий ризик: доступний код показує розраховану суму в div.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:12:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1180,
      "acId": "AC-10",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN: заповнити всі п’ять полів; amount=2, price=10.25, ручна sum=99.99; змінити amount=3 і price=5; save draft; відкрити з реєстру.",
          "expectedText": "Сума доступна для редагування й залишається 99.99 у формі, GET та картці; решта реквізитів точні. Відомий ризик: доступний код показує розраховану суму в div."
        }
      ],
      "createdAt": "2026-12-11T15:08:42.760489",
      "updatedAt": "2026-12-11T15:14:38.274896"
    }
  ],
  "readbackVerified": true
}
```

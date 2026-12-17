# Verified TCM run

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 663,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 663,
    "name": "AUTO invoice-horizontal-scroll-dev-20261216-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-16T12:43:24.201459",
    "completedAt": "2026-12-16T12:43:24.665097",
    "createdAt": "2026-12-16T12:43:24.201636",
    "items": [
      {
        "id": 22199,
        "testId": "TC-SIF-API-001",
        "title": "Ресурси й накладна зберігаються разом",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-001",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22200,
        "testId": "TC-SIF-API-003",
        "title": "Чернетка й приймання за накладною в різні дні",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-003",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22201,
        "testId": "TC-SIF-API-007",
        "title": "Видалення після перевідкриття звільняє лише свій рядок",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-007",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22202,
        "testId": "TC-SIF-API-008",
        "title": "Anonymous і користувач без документарних прав",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-008",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22203,
        "testId": "TC-SIF-UI-001",
        "title": "Чернетка створюється та відкривається з реєстру",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-001",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22204,
        "testId": "TC-SIF-UI-019",
        "title": "Форма з надходження без горизонтального скролу",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-019",
        "executedAt": "2026-12-16T14:34:43"
      },
      {
        "id": 22205,
        "testId": "TC-SIF-UI-020",
        "title": "Довга назва й кілька позицій без обрізання форми",
        "status": "SKIPPED",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-020",
        "executedAt": "2026-12-16T14:34:43"
      }
    ]
  },
  "cases": [
    {
      "id": 2899,
      "testId": "TC-SIF-UI-019",
      "title": "Форма з надходження без горизонтального скролу",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#receiptInvoiceDialogFitsWithoutHorizontalScroll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Chromium; ADMIN; динамічні parent/supplier/recipient/service та ресурси. Tracked cleanup навіть після FAIL; GET active=false. Перегони не потрібні: вимога про геометрію UI.",
      "testData": null,
      "expectedResult": "scrollWidth≤clientWidth (допуск округлення 1 px); усі поля/кнопки в горизонтальних межах діалогу й viewport; вкладених горизонтальних скролів немає. Вертикальна прокрутка дозволена. Нова накладна не створена, надходження/контрольна накладна незмінні; stock=5, контрольні залишки=0.",
      "tags": "supplier-invoice,layout,horizontal-scroll,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-019"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1254,
      "acId": "AC-12",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний постачальник із контролем документів; ресурс із довгою назвою як на скріншоті, з маркером прогону; надходження 5 без накладної; контрольна чернетка. Контроль → відфільтрувати постачальника → Внести накладну з цього надходження; заповнити номер і службу. На 1083×834, 768×900, 1366×900 зняти геометрію та скріншоти форми й футера; Скасувати; GET.",
          "expectedText": "scrollWidth≤clientWidth (допуск округлення 1 px); усі поля/кнопки в горизонтальних межах діалогу й viewport; вкладених горизонтальних скролів немає. Вертикальна прокрутка дозволена. Нова накладна не створена, надходження/контрольна накладна незмінні; stock=5, контрольні залишки=0."
        }
      ],
      "createdAt": "2026-12-16T12:35:35.64092",
      "updatedAt": "2026-12-16T12:43:24.619097"
    },
    {
      "id": 2710,
      "testId": "TC-SIF-API-008",
      "title": "Anonymous і користувач без документарних прав",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні. Повний PUT snapshot із manualSum=99.99 також відхилений для anonymous/scoped owner без зміни даних.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1168,
      "acId": "AC-08",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN arrange; anonymous GET; створений location owner на власній локації пробує cancel; GET. Anonymous і scoped owner також надсилають повний PUT snapshot із manualSum=99.99.",
          "expectedText": "Anonymous 401/403; owner 403/404; накладна й покриття незмінні."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.348947",
      "updatedAt": "2026-12-16T12:43:24.493232"
    },
    {
      "id": 2712,
      "testId": "TC-SIF-UI-001",
      "title": "Чернетка створюється та відкривається з реєстру",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#draftCreatedThroughUiReopensFromRegistry",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1163,
      "acId": "AC-03",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: supplier/service/UNKNOWN → save draft; реєстр → Відкрити накладну.",
          "expectedText": "DRAFT після GET; оригінальна назва на картці; дія рядка має правильний підпис."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.705188",
      "updatedAt": "2026-12-16T12:43:24.560792"
    },
    {
      "id": 2709,
      "testId": "TC-SIF-API-007",
      "title": "Видалення після перевідкриття звільняє лише свій рядок",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005).",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1167,
      "acId": "AC-07",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive 5; match rows 2+3; close; reopen з причиною; UI-shaped positions лишає рядок 3, видаляє 2, додає UNKNOWN.",
          "expectedText": "Збережений match=3 незмінний; receipt covered=3; історія REOPENED/LINE_ADDED/LINE_REMOVED, released=2 і причина. Явний unlink фіксує MATCH_REMOVED (API-005)."
        }
      ],
      "createdAt": "2026-12-08T08:10:22.142094",
      "updatedAt": "2026-12-16T12:43:24.433048"
    },
    {
      "id": 2703,
      "testId": "TC-SIF-API-001",
      "title": "Ресурси й накладна зберігаються разом",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#goodsAndInvoiceAreSavedTogether",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "CLOSED; matched=4; COVERED; оригінальна назва; sibling=0.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1161,
      "acId": "AC-01",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Receive multipart supplierInvoice + invoiceLineIndex; повторні GET invoice/documents/stock.",
          "expectedText": "CLOSED; matched=4; COVERED; оригінальна назва; sibling=0."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.000983",
      "updatedAt": "2026-12-16T12:43:24.316273"
    },
    {
      "id": 2900,
      "testId": "TC-SIF-UI-020",
      "title": "Довга назва й кілька позицій без обрізання форми",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#longNamesAndMultiplePositionsFitInvoiceDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; Chromium; ADMIN; динамічні parent/supplier/recipient/service та ресурси. Tracked cleanup навіть після FAIL; GET active=false. Перегони не потрібні: вимога про геометрію UI.",
      "testData": null,
      "expectedResult": "Немає горизонтального переповнення чи обрізаних полів/кнопок, включно з футером; після видалення рядка назва першого збережена у формі; після скасування немає нових моделей/накладних, каталог і запаси незмінні.",
      "tags": "supplier-invoice,layout,horizontal-scroll,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-020"
      ],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1254,
      "acId": "AC-12",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реєстр → Нова накладна; власний постачальник/служба; Майно → довга нова назва → Створити модель. Довга назва документа; додати другу позицію. Геометрія/скріншоти на 1083×834, 768×900, 1366×900; видалити другу позицію; Скасувати; повторний GET реєстру, каталогу й запасів.",
          "expectedText": "Немає горизонтального переповнення чи обрізаних полів/кнопок, включно з футером; після видалення рядка назва першого збережена у формі; після скасування немає нових моделей/накладних, каталог і запаси незмінні."
        }
      ],
      "createdAt": "2026-12-16T12:36:17.261741",
      "updatedAt": "2026-12-16T12:43:24.674679"
    },
    {
      "id": 2705,
      "testId": "TC-SIF-API-003",
      "title": "Чернетка й приймання за накладною в різні дні",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#draftIsReadBackAndCoversReceiptsOnDifferentDays",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "SKIPPED",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:34:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1163,
      "acId": "AC-03",
      "featureDbId": 219,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "DRAFT 8 → enter → receive 3 вчора → receive 5 сьогодні; GET після кожного.",
          "expectedText": "Той самий invoice ID; matched 3/8; ENTERED/CLOSED; обидва надходження COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:10:21.351497",
      "updatedAt": "2026-12-16T12:43:24.374765"
    }
  ],
  "readbackVerified": true
}
```

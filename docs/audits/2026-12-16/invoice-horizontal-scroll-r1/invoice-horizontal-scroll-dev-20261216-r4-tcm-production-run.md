# Verified TCM run

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 669,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 669,
    "name": "AUTO invoice-horizontal-scroll-dev-20261216-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-16T12:48:41.137075",
    "completedAt": "2026-12-16T12:48:41.243427",
    "createdAt": "2026-12-16T12:48:41.137241",
    "items": [
      {
        "id": 22238,
        "testId": "TC-SIF-UI-019",
        "title": "Форма з надходження без горизонтального скролу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-019",
        "executedAt": "2026-12-16T14:45:14"
      },
      {
        "id": 22239,
        "testId": "TC-SIF-UI-020",
        "title": "Довга назва й кілька позицій без обрізання форми",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-020",
        "executedAt": "2026-12-16T14:44:13"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:45:14",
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
      "updatedAt": "2026-12-16T12:48:41.201466"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T14:44:13",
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
      "updatedAt": "2026-12-16T12:48:41.252832"
    }
  ],
  "readbackVerified": true
}
```

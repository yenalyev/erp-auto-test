# Stage manual sum case definitions restored from production

```json
{
  "endpoint": "http://localhost:18100",
  "acceptanceCriterionId": 730,
  "cases": [
    {
      "id": 1826,
      "testId": "TC-SIF-API-021",
      "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#manualSumWithoutPriceSurvivesCreateAndFullEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-021"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити без ціни з manualSum=99.99; GET; реальний повний snapshot PUT з id/version, новою кількістю; потім перше введення та зміна ціни, кожного разу GET.",
          "expectedText": "До введення ціни unitPrice=null; sum=manualSum=99.99 на всіх кроках; контрольний рядок/накладна та запаси незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:34:50.782309",
      "updatedAt": "2026-12-16T10:34:50.830546"
    },
    {
      "id": 1828,
      "testId": "TC-SIF-API-022",
      "title": "Автоматична сума оновлюється до ручного введення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#automaticSumUpdatesUntilManualOverrideIsSaved",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-022"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Create 2×10.25 без manualSum; GET; snapshot PUT amount=3; GET; manualSum=99.99; GET; PUT amount=4/price=5 з відновленим snapshot.",
          "expectedText": "sum 20.50 → 30.75 → 99.99 → 99.99; manualSum відсутня до override; контрольний рядок незмінний."
        }
      ],
      "createdAt": "2026-12-16T10:34:57.184222",
      "updatedAt": "2026-12-16T10:34:57.238123"
    },
    {
      "id": 1829,
      "testId": "TC-SIF-API-023",
      "title": "Редагування суми перевідкритої позиції без ціни зберігає зіставлення",
      "description": "src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java#positionsManualSumWithoutPricePreservesCoverageAndSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-SIF-API-023"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Накладна з надходження з двома рядками й без ціни; reopen; positions snapshot з manualSum=99.99 для першого; повторний GET.",
          "expectedText": "sum=manualSum=99.99, unitPrice=null; match ID/amount, covered, stock, сусідній рядок та накладна незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:03.540114",
      "updatedAt": "2026-12-16T10:35:03.573189"
    },
    {
      "id": 1830,
      "testId": "TC-SIF-UI-012",
      "title": "Створення й редагування ручної суми без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#manualSumWithoutPricePersistsAcrossUiCreateAndEdit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-012"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма UNKNOWN без ціни: sum=99.99 → save → картка → редагування; змінити кількість, вперше ввести ціну 10.25 та знову очистити її, sum залишається 99.99; потім sum=88.88 → save → повторне відкриття й GET.",
          "expectedText": "99.99 після create, 88.88 після edit; unitPrice=null у GET та порожнє поле редактора на всіх кроках; контрольні дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:09.935496",
      "updatedAt": "2026-12-16T10:35:09.966372"
    },
    {
      "id": 1831,
      "testId": "TC-SIF-UI-013",
      "title": "UI автоматично перераховує суму до ручного введення",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#automaticSumRecalculatesThroughUiAndAfterReopen",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-013"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальна форма: amount=2, price=10.25, sum не вводити; amount=3 → save; картка → редагування → amount=4 → save; GET.",
          "expectedText": "Показаний автоматичний результат 20.50 → 30.75 → 41.00; manualSum=null; API та картка відповідають формі."
        }
      ],
      "createdAt": "2026-12-16T10:35:16.236182",
      "updatedAt": "2026-12-16T10:35:16.252497"
    },
    {
      "id": 1832,
      "testId": "TC-SIF-UI-014",
      "title": "Редактор позицій дозволяє ввести суму без ціни",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#positionsDialogSavesManualSumWithoutPrice",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-014"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 730,
      "acId": "AC-10",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої позиції з надходження без ціни; картка → перевідкрити з причиною → Редагувати позиції → sum=99.99 → save → reload → знову редактор; GET.",
          "expectedText": "99.99 у картці й редакторі; sum=manualSum=99.99 та unitPrice=null у GET; контрольна накладна, covered=2 та stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-16T10:35:22.540225",
      "updatedAt": "2026-12-16T10:35:22.560814"
    }
  ],
  "verified": true
}
```

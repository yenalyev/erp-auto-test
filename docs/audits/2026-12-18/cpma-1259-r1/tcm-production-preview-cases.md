# Preview assertions — TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "verified": true,
  "records": [
    {
      "before": {
        "id": 2713,
        "testId": "TC-SIF-UI-002",
        "title": "Excel preview і підтвердження приймання з накладною",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#excelPreviewAndReceiveSaveInvoiceTogether",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-002"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:44:50",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1161,
        "acId": "AC-01",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Реальне завантаження XLSX → preview → source → apply → service → submit; GET.",
            "expectedText": "Кількість 1234.5; бухгалтерська назва; invoice CLOSED, receipt COVERED."
          }
        ],
        "createdAt": "2026-12-08T08:10:22.904031",
        "updatedAt": "2026-12-18T07:43:27.325407"
      },
      "after": {
        "id": 2713,
        "testId": "TC-SIF-UI-002",
        "title": "Excel preview і підтвердження приймання з накладною",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#excelPreviewAndReceiveSaveInvoiceTogether",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Номер з Excel, дата 2026-11-05 у preview та формі; кількість 1234.5; бухгалтерська назва; GET з номером та обраною датою; invoice CLOSED, receipt COVERED.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-002"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:44:50",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1161,
        "acId": "AC-01",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Реальне завантаження XLSX → preview номера/дати → source → apply → дата в картці → service → поточна дата → submit; GET.",
            "expectedText": "Номер з Excel, дата 2026-11-05 у preview та формі; кількість 1234.5; бухгалтерська назва; GET з номером та обраною датою; invoice CLOSED, receipt COVERED."
          }
        ],
        "createdAt": "2026-12-08T08:10:22.904031",
        "updatedAt": "2026-12-18T07:58:00.911067"
      }
    },
    {
      "before": {
        "id": 2719,
        "testId": "TC-SIF-UI-004",
        "title": "Excel обладнання переносить serial і назви та зберігає накладну",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-004"
        ],
        "parameterized": false,
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:44:36",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1161,
        "acId": "AC-01",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Реальний equipment XLSX upload; preview форми; дві serial/назви; service; submit; GET.",
            "expectedText": "Дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED."
          }
        ],
        "createdAt": "2026-12-08T08:16:34.589898",
        "updatedAt": "2026-12-18T07:43:28.9282"
      },
      "after": {
        "id": 2719,
        "testId": "TC-SIF-UI-004",
        "title": "Excel обладнання переносить serial і назви та зберігає накладну",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Точні номер і дата з Excel до підтвердження; дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-004"
        ],
        "parameterized": false,
        "executionStatus": "FAIL",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:44:36",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1161,
        "acId": "AC-01",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Реальний equipment XLSX upload; preview номера, дати, двох serial/назв; service; submit; GET.",
            "expectedText": "Точні номер і дата з Excel до підтвердження; дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED."
          }
        ],
        "createdAt": "2026-12-08T08:16:34.589898",
        "updatedAt": "2026-12-18T07:58:42.634806"
      }
    },
    {
      "before": {
        "id": 2721,
        "testId": "TC-SIF-UI-006",
        "title": "Контроль блокує дубль будь-якої дати з поверненням із preview",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-006"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:42:55",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1162,
        "acId": "AC-02",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → переглянути → назад; popup надходження.",
            "expectedText": "Submit disabled; дубль іншої дати знайдений; повернення зберігає форму; з картки надходження є Внести накладну."
          }
        ],
        "createdAt": "2026-12-08T08:24:30.42773",
        "updatedAt": "2026-12-18T07:43:29.475545"
      },
      "after": {
        "id": 2721,
        "testId": "TC-SIF-UI-006",
        "title": "Контроль блокує дубль будь-якої дати з поверненням із preview",
        "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
        "testData": null,
        "expectedResult": "Submit disabled; preview містить номер, постачальника та позицію і посилання на правильну картку; повернення зберігає форму; з картки надходження є Внести накладну.",
        "tags": "supplier-invoice,document-flow,dev,automated",
        "author": "ai-mcp",
        "jiraIssueKey": "CPMA-1259",
        "dependencies": null,
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-SIF-UI-006"
        ],
        "parameterized": false,
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-16T12:42:55",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1162,
        "acId": "AC-02",
        "featureDbId": 219,
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "featureTitle": "Improvement — документообіг накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → дочекатися вмісту preview → назад; popup надходження.",
            "expectedText": "Submit disabled; preview містить номер, постачальника та позицію і посилання на правильну картку; повернення зберігає форму; з картки надходження є Внести накладну."
          }
        ],
        "createdAt": "2026-12-08T08:24:30.42773",
        "updatedAt": "2026-12-18T07:59:24.56086"
      }
    }
  ]
}
```

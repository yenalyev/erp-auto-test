# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 450,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 450,
    "name": "AUTO CPMA-1259 — документообіг накладних — dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-18T08:08:18.567472",
    "completedAt": "2026-12-18T08:08:18.857161",
    "createdAt": "2026-12-18T08:08:18.567679",
    "items": [
      {
        "id": 18818,
        "testId": "TC-SIF-UI-002",
        "title": "Excel preview і підтвердження приймання з накладною",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-002",
        "executedAt": "2026-12-18T10:06:21"
      },
      {
        "id": 18819,
        "testId": "TC-SIF-UI-004",
        "title": "Excel обладнання переносить serial і назви та зберігає накладну",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Error: Not an input element\n  name='Error\n  stack='Error: Error: Not an input element\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\javascript.js:229:12)\n    at async Frame._expectInternal (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1344:9)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1271:18\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\progress.js:79:22)\n    at async Frame._expectImpl (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1270:31)\n    at async Frame.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1241:20)\n    at async FrameDispatcher.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\dispatchers\\frameDispatcher.js:281:20)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n}\nCall log:\n-   - Locator.expect with timeout 5000ms\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-invoice-date\\\"]\")",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-004",
        "executedAt": "2026-12-18T10:05:56"
      },
      {
        "id": 18820,
        "testId": "TC-SIF-UI-006",
        "title": "Контроль блокує дубль будь-якої дати з поверненням із preview",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-006",
        "executedAt": "2026-12-18T10:05:17"
      }
    ]
  },
  "cases": [
    {
      "id": 1649,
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
      "executionStatusAt": "2026-12-18T10:05:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 703,
      "acId": "AC-02",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний supplier docsTracking; receive без документа; старіша накладна; Контроль → Внести → номер дубля → дочекатися вмісту preview → назад; popup надходження.",
          "expectedText": "Submit disabled; preview містить номер, постачальника та позицію і посилання на правильну картку; повернення зберігає форму; з картки надходження є Внести накладну."
        }
      ],
      "createdAt": "2026-12-08T08:26:17.823638",
      "updatedAt": "2026-12-18T08:08:18.871451"
    },
    {
      "id": 1647,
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
      "executionStatusAt": "2026-12-18T10:05:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальний equipment XLSX upload; preview номера, дати, двох serial/назв; service; submit; GET.",
          "expectedText": "Точні номер і дата з Excel до підтвердження; дві одиниці з точними serial і бухгалтерськими назвами; invoice CLOSED."
        }
      ],
      "createdAt": "2026-12-08T08:18:18.696706",
      "updatedAt": "2026-12-18T08:08:18.776882"
    },
    {
      "id": 1641,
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
      "executionStatusAt": "2026-12-18T10:06:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 702,
      "acId": "AC-01",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальне завантаження XLSX → preview номера/дати → source → apply → дата в картці → service → поточна дата → submit; GET.",
          "expectedText": "Номер з Excel, дата 2026-11-05 у preview та формі; кількість 1234.5; бухгалтерська назва; GET з номером та обраною датою; invoice CLOSED, receipt COVERED."
        }
      ],
      "createdAt": "2026-12-08T08:11:41.280913",
      "updatedAt": "2026-12-18T08:08:18.702827"
    }
  ],
  "readbackVerified": true
}
```

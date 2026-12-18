# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 453,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 453,
    "name": "AUTO CPMA-1259 — документообіг накладних — dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-18T08:14:19.492312",
    "completedAt": "2026-12-18T08:14:19.578353",
    "createdAt": "2026-12-18T08:14:19.492657",
    "items": [
      {
        "id": 18831,
        "testId": "TC-SIF-UI-004",
        "title": "Excel обладнання переносить serial і назви та зберігає накладну",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-004",
        "executedAt": "2026-12-18T10:12:44"
      }
    ]
  },
  "cases": [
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T10:12:44",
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
      "updatedAt": "2026-12-18T08:14:19.585425"
    }
  ],
  "readbackVerified": true
}
```

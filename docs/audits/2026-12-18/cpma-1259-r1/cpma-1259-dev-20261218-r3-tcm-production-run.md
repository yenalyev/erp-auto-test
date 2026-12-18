# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 781,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 781,
    "name": "AUTO CPMA-1259 — документообіг накладних — dev",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-18T08:15:10.631165",
    "completedAt": "2026-12-18T08:15:10.717551",
    "createdAt": "2026-12-18T08:15:10.631251",
    "items": [
      {
        "id": 22818,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T10:12:44",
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
      "updatedAt": "2026-12-18T08:15:10.728111"
    }
  ],
  "readbackVerified": true
}
```

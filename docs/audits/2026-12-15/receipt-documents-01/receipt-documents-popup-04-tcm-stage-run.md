# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 314,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 314,
    "name": "AUTO receipt-documents-popup-04",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 66,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T15:56:10.502674",
    "completedAt": "2026-12-15T15:56:10.577171",
    "createdAt": "2026-12-15T15:56:10.502975",
    "items": [
      {
        "id": 18040,
        "testId": "TC-REL-DOCS-UI-008",
        "title": "Попап, нова вкладка та окремі/ZIP download",
        "status": "FAIL",
        "actualResult": "[The requested name action opens XLSX in a new tab] \r\nExpected size: 1 but was: 0 in:\r\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-008",
        "executedAt": "2026-12-15T17:54:42"
      }
    ]
  },
  "cases": [
    {
      "id": 1813,
      "testId": "TC-REL-DOCS-UI-008",
      "title": "Попап, нова вкладка та окремі/ZIP download",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#popupOpensAndDownloadsAll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Кількість, заголовок/підзаголовок, нова вкладка для назв PDF і XLSX за вимогою користувача, точні окремі файли й ZIP.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:54:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 779,
      "acId": "AC-07",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
          "expectedText": "Кількість, заголовок/підзаголовок, нова вкладка для назв PDF і XLSX за вимогою користувача, точні окремі файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:25:35.501158",
      "updatedAt": "2026-12-15T15:56:10.584349"
    }
  ],
  "readbackVerified": true
}
```

# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 638,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 638,
    "name": "AUTO receipt-documents-xlsx-06",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 126,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T16:05:05.028849",
    "completedAt": "2026-12-15T16:05:05.116004",
    "createdAt": "2026-12-15T16:05:05.028956",
    "items": [
      {
        "id": 22029,
        "testId": "TC-REL-DOCS-UI-008",
        "title": "Попап, нова вкладка та окремі/ZIP download",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-008",
        "executedAt": "2026-12-15T18:03:35"
      }
    ]
  },
  "cases": [
    {
      "id": 2872,
      "testId": "TC-REL-DOCS-UI-008",
      "title": "Попап, нова вкладка та окремі/ZIP download",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#popupOpensAndDownloadsAll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T18:03:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
          "expectedText": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.664346",
      "updatedAt": "2026-12-15T16:05:05.123044"
    }
  ],
  "readbackVerified": true
}
```

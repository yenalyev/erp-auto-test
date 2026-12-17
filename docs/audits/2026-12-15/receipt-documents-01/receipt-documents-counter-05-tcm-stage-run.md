# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 315,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 315,
    "name": "AUTO receipt-documents-counter-05",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 66,
    "testPlanName": "AUTO TP REQ-REL-DOCS",
    "startedAt": "2026-12-15T16:00:00.396039",
    "completedAt": "2026-12-15T16:00:00.448909",
    "createdAt": "2026-12-15T16:00:00.396256",
    "items": [
      {
        "id": 18041,
        "testId": "TC-REL-DOCS-UI-001",
        "title": "Заголовок, лічильник, tooltip та checkbox",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-REL-DOCS-UI-001",
        "executedAt": "2026-12-15T17:58:32"
      }
    ]
  },
  "cases": [
    {
      "id": 1806,
      "testId": "TC-REL-DOCS-UI-001",
      "title": "Заголовок, лічильник, tooltip та checkbox",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#formLayoutAndLongName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:58:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 775,
      "acId": "AC-03",
      "featureDbId": 159,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити реальну форму; довга назва через chooser.",
          "expectedText": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається."
        }
      ],
      "createdAt": "2026-12-15T15:25:06.012206",
      "updatedAt": "2026-12-15T16:00:00.453042"
    }
  ],
  "readbackVerified": true
}
```

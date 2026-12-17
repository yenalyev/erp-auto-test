# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 259,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 259,
    "name": "AUTO supplier-invoice-fields-dev-20261211-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-11T15:18:01.65922",
    "completedAt": "2026-12-11T15:18:01.778487",
    "createdAt": "2026-12-11T15:18:01.660155",
    "items": [
      {
        "id": 17697,
        "testId": "TC-SIF-UI-010",
        "title": "Картка та UI-редагування документарних реквізитів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-010",
        "executedAt": "2026-12-11T17:16:35"
      }
    ]
  },
  "cases": [
    {
      "id": 1704,
      "testId": "TC-SIF-UI-010",
      "title": "Картка та UI-редагування документарних реквізитів",
      "description": "src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні supplier/recipient/service/root та ресурси. Рольовий користувач створений у тесті.",
      "testData": null,
      "expectedResult": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні.",
      "tags": "supplier-invoice,document-flow,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-SIF-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-11T17:16:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 729,
      "acId": "AC-09",
      "featureDbId": 149,
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
      "featureTitle": "Improvement — документообіг накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API arrange закритої накладної з надходження й контрольної накладної; картка показує код/од./сорт/ціну; reopen → Редагувати позиції → змінити код/од., очистити сорт → save → reload; GET.",
          "expectedText": "Значення відображені у правильних колонках; після reload нові код/од. та порожній сорт; контрольна накладна, covered=2 і stock=2 незмінні."
        }
      ],
      "createdAt": "2026-12-11T15:09:59.848713",
      "updatedAt": "2026-12-11T15:18:01.786054"
    }
  ],
  "readbackVerified": true
}
```

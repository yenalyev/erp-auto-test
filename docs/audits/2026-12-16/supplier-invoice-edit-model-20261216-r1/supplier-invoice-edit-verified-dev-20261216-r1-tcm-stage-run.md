# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 331,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 331,
    "name": "AUTO supplier-invoice-edit-verified-dev-20261216-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-16T10:19:54.651227",
    "completedAt": "2026-12-16T10:19:54.757523",
    "createdAt": "2026-12-16T10:19:54.65158",
    "items": [
      {
        "id": 18116,
        "testId": "TC-SIF-API-018",
        "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-018",
        "executedAt": "2026-12-16T12:17:47"
      },
      {
        "id": 18117,
        "testId": "TC-SIF-API-020",
        "title": "Конкурентні правки реквізитів не втрачають дані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-020",
        "executedAt": "2026-12-16T12:17:15"
      },
      {
        "id": 18118,
        "testId": "TC-SIF-UI-017",
        "title": "Редагування створює модель реальними UI діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-017",
        "executedAt": "2026-12-16T12:18:06"
      }
    ]
  },
  "cases": [
    {
      "id": 1779,
      "testId": "TC-SIF-UI-017",
      "title": "Редагування створює модель реальними UI діями",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 1701,
      "testId": "TC-SIF-API-018",
      "title": "Редагування документарних полів зберігає зв’язки й сусідню накладну",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 1698,
      "testId": "TC-SIF-API-020",
      "title": "Конкурентні правки реквізитів не втрачають дані",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```

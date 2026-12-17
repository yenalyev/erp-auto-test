# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 618,
    "matched": 2,
    "created": 2,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 618,
    "name": "AUTO invoice-new-model-identify-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-15T14:05:45.655678",
    "completedAt": "2026-12-15T14:05:45.844846",
    "createdAt": "2026-12-15T14:05:45.655867",
    "items": [
      {
        "id": 21932,
        "testId": "TC-SIF-API-029",
        "title": "Ідентифікація UNKNOWN створює нову модель",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-029",
        "executedAt": "2026-12-15T16:01:47"
      },
      {
        "id": 21933,
        "testId": "TC-SIF-UI-018",
        "title": "Ідентифікація створює модель реальними UI діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-018",
        "executedAt": "2026-12-15T16:02:05"
      }
    ]
  },
  "cases": [
    {
      "id": 2839,
      "testId": "TC-SIF-API-029",
      "title": "Ідентифікація UNKNOWN створює нову модель",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2840,
      "testId": "TC-SIF-UI-018",
      "title": "Ідентифікація створює модель реальними UI діями",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```

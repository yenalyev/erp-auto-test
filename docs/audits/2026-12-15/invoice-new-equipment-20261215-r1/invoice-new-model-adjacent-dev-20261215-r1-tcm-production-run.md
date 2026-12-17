# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 617,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 617,
    "name": "AUTO invoice-new-model-adjacent-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-15T14:05:16.736191",
    "completedAt": "2026-12-15T14:05:17.006538",
    "createdAt": "2026-12-15T14:05:16.736289",
    "items": [
      {
        "id": 21927,
        "testId": "TC-SIF-API-001",
        "title": "Ресурси й накладна зберігаються разом",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-001",
        "executedAt": "2026-12-15T15:56:59"
      },
      {
        "id": 21928,
        "testId": "TC-SIF-API-003",
        "title": "Чернетка й приймання за накладною в різні дні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-003",
        "executedAt": "2026-12-15T15:56:37"
      },
      {
        "id": 21929,
        "testId": "TC-SIF-API-007",
        "title": "Видалення після перевідкриття звільняє лише свій рядок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-007",
        "executedAt": "2026-12-15T15:57:23"
      },
      {
        "id": 21930,
        "testId": "TC-SIF-API-008",
        "title": "Anonymous і користувач без документарних прав",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-008",
        "executedAt": "2026-12-15T15:56:06"
      },
      {
        "id": 21931,
        "testId": "TC-SIF-UI-001",
        "title": "Чернетка створюється та відкривається з реєстру",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-001",
        "executedAt": "2026-12-15T15:57:45"
      }
    ]
  },
  "cases": [
    {
      "id": 2705,
      "testId": "TC-SIF-API-003",
      "title": "Чернетка й приймання за накладною в різні дні",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2710,
      "testId": "TC-SIF-API-008",
      "title": "Anonymous і користувач без документарних прав",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2709,
      "testId": "TC-SIF-API-007",
      "title": "Видалення після перевідкриття звільняє лише свій рядок",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2712,
      "testId": "TC-SIF-UI-001",
      "title": "Чернетка створюється та відкривається з реєстру",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2703,
      "testId": "TC-SIF-API-001",
      "title": "Ресурси й накладна зберігаються разом",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```

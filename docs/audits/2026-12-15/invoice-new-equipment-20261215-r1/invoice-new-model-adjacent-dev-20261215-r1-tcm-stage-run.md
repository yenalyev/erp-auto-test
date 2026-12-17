# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 295,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 295,
    "name": "AUTO invoice-new-model-adjacent-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-15T14:03:57.995135",
    "completedAt": "2026-12-15T14:03:58.201464",
    "createdAt": "2026-12-15T14:03:57.995295",
    "items": [
      {
        "id": 17940,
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
        "id": 17941,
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
        "id": 17942,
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
        "id": 17943,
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
        "id": 17944,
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
      "id": 1633,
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
      "id": 1638,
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
      "id": 1637,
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
      "id": 1640,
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
      "id": 1631,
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

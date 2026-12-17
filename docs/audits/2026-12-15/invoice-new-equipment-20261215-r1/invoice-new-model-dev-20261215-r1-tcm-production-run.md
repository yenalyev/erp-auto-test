# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 616,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 616,
    "name": "AUTO invoice-new-model-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-15T14:04:20.294553",
    "completedAt": "2026-12-15T14:04:20.748589",
    "createdAt": "2026-12-15T14:04:20.294675",
    "items": [
      {
        "id": 21919,
        "testId": "TC-SIF-API-024",
        "title": "Нова модель зберігається, наявна назва повторно використовується",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-024",
        "executedAt": "2026-12-15T15:57:10"
      },
      {
        "id": 21920,
        "testId": "TC-SIF-API-025",
        "title": "Невалідні рядки не залишають моделей чи накладних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-025",
        "executedAt": "2026-12-15T15:56:16"
      },
      {
        "id": 21921,
        "testId": "TC-SIF-API-026",
        "title": "Редагування рядка прив’язує нову модель",
        "status": "FAIL",
        "actualResult": "[Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\nEvidence: docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/invoice-new-model-dev-20261215-r1-evidence.md; edit-http-evidence.md. Product failure: valid UNKNOWN -> EQUIPMENT edit with a new model returns HTTP 500.",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-026",
        "executedAt": "2026-12-15T15:56:02"
      },
      {
        "id": 21922,
        "testId": "TC-SIF-API-027",
        "title": "Конкурентні накладні не дублюють і не змішують моделі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-027",
        "executedAt": "2026-12-15T15:55:12"
      },
      {
        "id": 21923,
        "testId": "TC-SIF-API-028",
        "title": "Нова назва не обходить права накладної",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-028",
        "executedAt": "2026-12-15T15:56:39"
      },
      {
        "id": 21924,
        "testId": "TC-SIF-UI-015",
        "title": "Модель створюється у формі накладної й відкривається повторно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-015",
        "executedAt": "2026-12-15T15:58:26"
      },
      {
        "id": 21925,
        "testId": "TC-SIF-UI-016",
        "title": "Скасування нової моделі не створює записів; наявний вибір працює",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-016",
        "executedAt": "2026-12-15T15:57:31"
      },
      {
        "id": 21926,
        "testId": "TC-SIF-UI-017",
        "title": "Редагування створює модель реальними UI діями",
        "status": "FAIL",
        "actualResult": "[Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\nEvidence: docs/audits/2026-12-15/invoice-new-equipment-20261215-r1/invoice-new-model-dev-20261215-r1-evidence.md; edit-http-evidence.md. Product failure: valid UNKNOWN -> EQUIPMENT edit with a new model returns HTTP 500.",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-017",
        "executedAt": "2026-12-15T15:58:07"
      }
    ]
  },
  "cases": [
    {
      "id": 2835,
      "testId": "TC-SIF-API-028",
      "title": "Нова назва не обходить права накладної",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2831,
      "testId": "TC-SIF-API-024",
      "title": "Нова модель зберігається, наявна назва повторно використовується",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2836,
      "testId": "TC-SIF-UI-015",
      "title": "Модель створюється у формі накладної й відкривається повторно",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2832,
      "testId": "TC-SIF-API-025",
      "title": "Невалідні рядки не залишають моделей чи накладних",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2838,
      "testId": "TC-SIF-UI-017",
      "title": "Редагування створює модель реальними UI діями",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2837,
      "testId": "TC-SIF-UI-016",
      "title": "Скасування нової моделі не створює записів; наявний вибір працює",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2834,
      "testId": "TC-SIF-API-027",
      "title": "Конкурентні накладні не дублюють і не змішують моделі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2833,
      "testId": "TC-SIF-API-026",
      "title": "Редагування рядка прив’язує нову модель",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```

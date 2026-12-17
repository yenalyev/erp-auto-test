# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 294,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 294,
    "name": "AUTO invoice-new-model-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-15T14:03:48.259693",
    "completedAt": "2026-12-15T14:03:48.536378",
    "createdAt": "2026-12-15T14:03:48.259845",
    "items": [
      {
        "id": 17932,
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
        "id": 17933,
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
        "id": 17934,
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
        "id": 17935,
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
        "id": 17936,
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
        "id": 17937,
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
        "id": 17938,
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
        "id": 17939,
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
      "id": 1776,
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
      "id": 1772,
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
      "id": 1777,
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
      "id": 1773,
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
      "id": 1779,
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
      "id": 1778,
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
      "id": 1775,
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
      "id": 1774,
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

# TCM run readback

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 330,
    "matched": 10,
    "created": 10,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 330,
    "name": "AUTO supplier-invoice-edit-model-dev-20261216-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 54,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-16T10:15:25.422111",
    "completedAt": "2026-12-16T10:15:25.799513",
    "createdAt": "2026-12-16T10:15:25.422587",
    "items": [
      {
        "id": 18106,
        "testId": "TC-SIF-API-024",
        "title": "Нова модель зберігається, наявна назва повторно використовується",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-024",
        "executedAt": "2026-12-16T12:11:45"
      },
      {
        "id": 18107,
        "testId": "TC-SIF-API-025",
        "title": "Невалідні рядки не залишають моделей чи накладних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-025",
        "executedAt": "2026-12-16T12:10:47"
      },
      {
        "id": 18108,
        "testId": "TC-SIF-API-026",
        "title": "Редагування рядка прив’язує нову модель",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-026",
        "executedAt": "2026-12-16T12:10:03"
      },
      {
        "id": 18109,
        "testId": "TC-SIF-API-027",
        "title": "Конкурентні накладні не дублюють і не змішують моделі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-027",
        "executedAt": "2026-12-16T12:09:27"
      },
      {
        "id": 18110,
        "testId": "TC-SIF-API-028",
        "title": "Нова назва не обходить права накладної",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-028",
        "executedAt": "2026-12-16T12:11:12"
      },
      {
        "id": 18111,
        "testId": "TC-SIF-API-029",
        "title": "Ідентифікація UNKNOWN створює нову модель",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-029",
        "executedAt": "2026-12-16T12:10:25"
      },
      {
        "id": 18112,
        "testId": "TC-SIF-UI-015",
        "title": "Модель створюється у формі накладної й відкривається повторно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-015",
        "executedAt": "2026-12-16T12:13:27"
      },
      {
        "id": 18113,
        "testId": "TC-SIF-UI-016",
        "title": "Скасування нової моделі не створює записів; наявний вибір працює",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-016",
        "executedAt": "2026-12-16T12:12:02"
      },
      {
        "id": 18114,
        "testId": "TC-SIF-UI-017",
        "title": "Редагування створює модель реальними UI діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-017",
        "executedAt": "2026-12-16T12:12:34"
      },
      {
        "id": 18115,
        "testId": "TC-SIF-UI-018",
        "title": "Ідентифікація створює модель реальними UI діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-018",
        "executedAt": "2026-12-16T12:13:01"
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
      "id": 1781,
      "testId": "TC-SIF-UI-018",
      "title": "Ідентифікація створює модель реальними UI діями",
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
      "id": 1780,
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
      "id": 1774,
      "testId": "TC-SIF-API-026",
      "title": "Редагування рядка прив’язує нову модель",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-11",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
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
    }
  ],
  "readbackVerified": true
}
```

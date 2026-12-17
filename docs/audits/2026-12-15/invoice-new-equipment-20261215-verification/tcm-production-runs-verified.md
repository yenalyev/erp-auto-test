# TCM existing runs verification

```json
{
  "endpoint": "http://tcm.local",
  "runs": [
    {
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
    {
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
    {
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
    }
  ]
}
```

# TCM run readback

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 587,
    "matched": 10,
    "created": 10,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 587,
    "name": "AUTO supplier-invoice-manual-sum-dev-20261214-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 116,
    "testPlanName": "AUTO TP REQ-SUPPLIER-INVOICE-FLOW",
    "startedAt": "2026-12-14T15:47:02.507297",
    "completedAt": "2026-12-14T15:47:03.046138",
    "createdAt": "2026-12-14T15:47:02.507431",
    "items": [
      {
        "id": 21720,
        "testId": "TC-SIF-API-001",
        "title": "Ресурси й накладна зберігаються разом",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-001",
        "executedAt": "2026-12-14T17:39:54"
      },
      {
        "id": 21721,
        "testId": "TC-SIF-API-003",
        "title": "Чернетка й приймання за накладною в різні дні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-003",
        "executedAt": "2026-12-14T17:39:32"
      },
      {
        "id": 21722,
        "testId": "TC-SIF-API-007",
        "title": "Видалення після перевідкриття звільняє лише свій рядок",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-007",
        "executedAt": "2026-12-14T17:40:37"
      },
      {
        "id": 21723,
        "testId": "TC-SIF-API-008",
        "title": "Anonymous і користувач без документарних прав",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-008",
        "executedAt": "2026-12-14T17:38:38"
      },
      {
        "id": 21724,
        "testId": "TC-SIF-API-021",
        "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-021",
        "executedAt": "2026-12-14T17:40:14"
      },
      {
        "id": 21725,
        "testId": "TC-SIF-API-022",
        "title": "Автоматична сума оновлюється до ручного введення",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-API-022",
        "executedAt": "2026-12-14T17:39:10"
      },
      {
        "id": 21726,
        "testId": "TC-SIF-UI-001",
        "title": "Чернетка створюється та відкривається з реєстру",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-001",
        "executedAt": "2026-12-14T17:40:55"
      },
      {
        "id": 21727,
        "testId": "TC-SIF-UI-009",
        "title": "Ручна сума замінює автоматичну та переживає зміни й повторне відкриття",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-009",
        "executedAt": "2026-12-14T17:41:17"
      },
      {
        "id": 21728,
        "testId": "TC-SIF-UI-012",
        "title": "Створення й редагування ручної суми без ціни",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-012",
        "executedAt": "2026-12-14T17:41:41"
      },
      {
        "id": 21729,
        "testId": "TC-SIF-UI-014",
        "title": "Редактор позицій дозволяє ввести суму без ціни",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-SIF-UI-014",
        "executedAt": "2026-12-14T17:42:06"
      }
    ]
  },
  "cases": [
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
      "id": 2776,
      "testId": "TC-SIF-API-021",
      "title": "Ручна сума без ціни зберігається при створенні та редагуванні",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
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
    },
    {
      "id": 2779,
      "testId": "TC-SIF-UI-012",
      "title": "Створення й редагування ручної суми без ціни",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2777,
      "testId": "TC-SIF-API-022",
      "title": "Автоматична сума оновлюється до ручного введення",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    },
    {
      "id": 2781,
      "testId": "TC-SIF-UI-014",
      "title": "Редактор позицій дозволяє ввести суму без ціни",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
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
      "id": 2751,
      "testId": "TC-SIF-UI-009",
      "title": "Ручна сума замінює автоматичну та переживає зміни й повторне відкриття",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-SUPPLIER-INVOICE-FLOW"
    }
  ],
  "readbackVerified": true
}
```

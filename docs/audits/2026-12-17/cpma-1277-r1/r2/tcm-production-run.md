# TCM run readback — http://tcm.local

```json
{
  "endpoint": "http://tcm.local",
  "verified": true,
  "run": {
    "id": 765,
    "name": "AUTO CPMA-1277 — component batches — cpma-1277-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 23,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T16:05:02.153121",
    "completedAt": "2026-12-17T16:05:02.777173",
    "createdAt": "2026-12-17T16:05:02.15341",
    "items": [
      {
        "id": 22695,
        "testId": "TC-DIS-001",
        "title": "Створення розбору зменшує запас предмета розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-001",
        "executedAt": "2026-12-17T18:00:07"
      },
      {
        "id": 22696,
        "testId": "TC-DIS-002",
        "title": "Видалення розбору повертає запас предмета розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-002",
        "executedAt": "2026-12-17T18:00:11"
      },
      {
        "id": 22697,
        "testId": "TC-DIS-003",
        "title": "Збільшення кількості розбору не збільшує запас його предмета",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-003",
        "executedAt": "2026-12-17T18:00:09"
      },
      {
        "id": 22698,
        "testId": "TC-DIS-004",
        "title": "Створення розбору додає отримані компоненти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-004",
        "executedAt": "2026-12-17T18:00:13"
      },
      {
        "id": 22699,
        "testId": "TC-DIS-005",
        "title": "Зміна кількості розбору точно перераховує обидва запаси",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-005",
        "executedAt": "2026-12-17T18:00:15"
      },
      {
        "id": 22700,
        "testId": "TC-DIS-006",
        "title": "Видалення розбору скасовує надходження компонентів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-006",
        "executedAt": "2026-12-17T18:00:17"
      },
      {
        "id": 22701,
        "testId": "TC-DIS-007",
        "title": "Розбір однієї локації не змінює запаси іншої",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-007",
        "executedAt": "2026-12-17T18:00:19"
      },
      {
        "id": 22702,
        "testId": "TC-DIS-COMP-001",
        "title": "Окремі партії двох складових розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-001",
        "executedAt": "2026-12-17T17:59:11"
      },
      {
        "id": 22703,
        "testId": "TC-DIS-COMP-002",
        "title": "Редагування і видалення зберігають ізоляцію партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-002",
        "executedAt": "2026-12-17T17:59:40"
      },
      {
        "id": 22704,
        "testId": "TC-DIS-COMP-003",
        "title": "Невалідні номери партій складових відхиляються атомарно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-003",
        "executedAt": "2026-12-17T17:59:15"
      },
      {
        "id": 22705,
        "testId": "TC-DIS-COMP-004",
        "title": "Читач розбору не створює партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-004",
        "executedAt": "2026-12-17T17:59:24"
      },
      {
        "id": 22706,
        "testId": "TC-DIS-COMP-005",
        "title": "Сумісні конкурентні розбори не дублюють партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-005",
        "executedAt": "2026-12-17T17:59:00"
      },
      {
        "id": 22707,
        "testId": "TC-DIS-COMP-006",
        "title": "Конкурентні різні техкарти не змішують походження партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-006",
        "executedAt": "2026-12-17T17:59:06"
      }
    ]
  },
  "cases": [
    {
      "id": 1031,
      "testId": "TC-DIS-001",
      "title": "Створення розбору зменшує запас предмета розбору",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1028,
      "testId": "TC-DIS-002",
      "title": "Видалення розбору повертає запас предмета розбору",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1044,
      "testId": "TC-DIS-003",
      "title": "Збільшення кількості розбору не збільшує запас його предмета",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1577,
      "testId": "TC-DIS-004",
      "title": "Створення розбору додає отримані компоненти",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1578,
      "testId": "TC-DIS-005",
      "title": "Зміна кількості розбору точно перераховує обидва запаси",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1579,
      "testId": "TC-DIS-006",
      "title": "Видалення розбору скасовує надходження компонентів",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 1580,
      "testId": "TC-DIS-007",
      "title": "Розбір однієї локації не змінює запаси іншої",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3066,
      "testId": "TC-DIS-COMP-001",
      "title": "Окремі партії двох складових розбору",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3067,
      "testId": "TC-DIS-COMP-002",
      "title": "Редагування і видалення зберігають ізоляцію партій складових",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3068,
      "testId": "TC-DIS-COMP-003",
      "title": "Невалідні номери партій складових відхиляються атомарно",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3069,
      "testId": "TC-DIS-COMP-004",
      "title": "Читач розбору не створює партій складових",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3070,
      "testId": "TC-DIS-COMP-005",
      "title": "Сумісні конкурентні розбори не дублюють партій складових",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 3071,
      "testId": "TC-DIS-COMP-006",
      "title": "Конкурентні різні техкарти не змішують походження партії",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    }
  ]
}
```

# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 437,
    "name": "AUTO CPMA-1277 — component batches — cpma-1277-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T16:05:35.740044",
    "completedAt": "2026-12-17T16:05:36.545561",
    "createdAt": "2026-12-17T16:05:35.740199",
    "items": [
      {
        "id": 18708,
        "testId": "TC-DIS-001",
        "title": "Create disassemble adjusts stock",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-001",
        "executedAt": "2026-12-17T18:00:07"
      },
      {
        "id": 18709,
        "testId": "TC-DIS-002",
        "title": "Delete disassemble restores input",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-002",
        "executedAt": "2026-12-17T18:00:11"
      },
      {
        "id": 18710,
        "testId": "TC-DIS-003",
        "title": "Update disassemble adjusts stock",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-003",
        "executedAt": "2026-12-17T18:00:09"
      },
      {
        "id": 18711,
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
        "id": 18712,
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
        "id": 18713,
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
        "id": 18714,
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
        "id": 18715,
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
        "id": 18716,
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
        "id": 18717,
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
        "id": 18718,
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
        "id": 18719,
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
        "id": 18720,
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
      "title": "Create disassemble adjusts stock",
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
      "title": "Delete disassemble restores input",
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
      "title": "Update disassemble adjusts stock",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 2008,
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
      "id": 2009,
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
      "id": 2010,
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
      "id": 2011,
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
      "id": 2002,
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
      "id": 2003,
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
      "id": 2004,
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
      "id": 2005,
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
      "id": 2006,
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
      "id": 2007,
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

# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 454,
    "name": "AUTO CPMA-1277 UI — cpma-1277-ui-lifecycle-dev-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-18T08:18:16.857323",
    "completedAt": "2026-12-18T08:18:16.976372",
    "createdAt": "2026-12-18T08:18:16.857499",
    "items": [
      {
        "id": 18832,
        "testId": "TC-DIS-COMP-UI-001",
        "title": "UI: кожна складова розбору отримує окрему збережену партію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-001",
        "executedAt": "2026-12-18T10:14:42"
      },
      {
        "id": 18833,
        "testId": "TC-DIS-COMP-UI-002",
        "title": "UI: редагування розбору зберігає партії та точно перераховує залишки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-002",
        "executedAt": "2026-12-18T10:15:38"
      },
      {
        "id": 18834,
        "testId": "TC-DIS-COMP-UI-003",
        "title": "UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-UI-003",
        "executedAt": "2026-12-18T10:15:02"
      }
    ]
  },
  "cases": [
    {
      "id": 2013,
      "testId": "TC-DIS-COMP-UI-001",
      "title": "UI: кожна складова розбору отримує окрему збережену партію",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 2027,
      "testId": "TC-DIS-COMP-UI-002",
      "title": "UI: редагування розбору зберігає партії та точно перераховує залишки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    },
    {
      "id": 2028,
      "testId": "TC-DIS-COMP-UI-003",
      "title": "UI: видалення відредагованого розбору відновлює залишки; cancel не змінює партії",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-DIS"
    }
  ]
}
```

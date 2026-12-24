# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 469,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 469,
    "name": "AUTO Equipment service requests / bell-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T09:27:05.430874",
    "completedAt": "2026-12-18T09:27:05.475033",
    "createdAt": "2026-12-18T09:27:05.431003",
    "items": [
      {
        "id": 18958,
        "testId": "TC-EQU-SREQ-UI-014",
        "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:427)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:428)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-014",
        "executedAt": "2026-12-18T11:21:34"
      }
    ]
  },
  "readbackVerified": true
}
```

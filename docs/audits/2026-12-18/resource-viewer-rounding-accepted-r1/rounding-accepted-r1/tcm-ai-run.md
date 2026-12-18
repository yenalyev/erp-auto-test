# TCM run readback — http://localhost:18100

```json
{
  "id": 485,
  "name": "AUTO Resource Viewer disassembly rounding-accepted-r1",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 82,
  "testPlanName": "AUTO TP REQ-RVW-DIS",
  "startedAt": "2026-12-18T12:12:52.209942",
  "completedAt": "2026-12-18T12:12:52.365675",
  "createdAt": "2026-12-18T12:12:52.210228",
  "items": [
    {
      "id": 19022,
      "testId": "TC-RVW-DIS-API-011",
      "title": "Excel застосовує погоджене округлення предків і зберігає вкладені частини",
      "status": "FAIL",
      "actualResult": "expected: 2\n but was: 1",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-011",
      "executedAt": "2026-12-18T14:09:35"
    },
    {
      "id": 19023,
      "testId": "TC-RVW-DIS-API-014",
      "title": "Excel округлює предків на іншому виробі й інших числах",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-014",
      "executedAt": "2026-12-18T14:09:26"
    },
    {
      "id": 19024,
      "testId": "TC-RVW-DIS-UI-003",
      "title": "UI округлює кількості предків за погодженим правилом",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-003",
      "executedAt": "2026-12-18T14:11:33"
    },
    {
      "id": 19025,
      "testId": "TC-RVW-DIS-UI-006",
      "title": "UI показує погоджені округлені предки та точні підсумки",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-006",
      "executedAt": "2026-12-18T14:11:14"
    }
  ]
}
```

# Local TCM: повторне відкриття після 400

Повторним читанням підтверджено документацію, AC-04, усі 5 кроків/expectedResult, ACTIVE, automationId та останній PASS. Окремий прогін dev COMPLETED містить фактичний 1 PASS.

```json
{
  "endpoint": "http://localhost:18100",
  "featureId": "REQ-MFG-002-03",
  "acId": "AC-04",
  "testId": "TC-PROD-ALT-DAY-UI-004",
  "status": "ACTIVE",
  "automation": true,
  "executionStatus": "PASS",
  "executionStatusAt": "2026-10-27T16:57:00",
  "stepCount": 5,
  "run": {
    "id": 285,
    "name": "AUTO Виготовлення за день: альтернативні групи та автоматична партія",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-MFG-002-03",
    "startedAt": "2026-10-27T15:00:14.596311",
    "completedAt": "2026-10-27T15:00:14.644334",
    "createdAt": "2026-10-27T15:00:14.596481",
    "items": [
      {
        "id": 21379,
        "testId": "TC-PROD-ALT-DAY-UI-004",
        "title": "Дві UI-форми: конфлікт 400 і повторне збереження з новою автоматичною партією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-PROD-ALT-DAY-UI-004",
        "executedAt": "2026-10-27T16:57:00"
      }
    ]
  }
}
```

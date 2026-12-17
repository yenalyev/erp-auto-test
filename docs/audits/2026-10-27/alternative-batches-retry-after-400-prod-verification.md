# Production TCM: повторне відкриття після 400

Read → update → read-back підтвердив оновлені документацію REQ-MFG-002-03, AC-04, expectedResult та п'ять кроків TC-PROD-ALT-DAY-UI-004. Стабільні testId й automationId збережено; виконання імпортовано окремим прогоном без заміни історії. Після імпорту повторно прочитано кейс і прогін: dev, COMPLETED, 1 PASS.

```json
{
  "endpoint": "http://tcm.lab",
  "featureId": "REQ-MFG-002-03",
  "acId": "AC-04",
  "testId": "TC-PROD-ALT-DAY-UI-004",
  "status": "ACTIVE",
  "automation": true,
  "executionStatus": "PASS",
  "executionStatusAt": "2026-10-27T16:57:00",
  "stepCount": 5,
  "run": {
    "id": 224,
    "name": "AUTO Виготовлення за день: альтернативні групи та автоматична партія",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 24,
    "testPlanName": "AUTO TP REQ-MFG-002-03",
    "startedAt": "2026-10-27T14:59:27.645795",
    "completedAt": "2026-10-27T14:59:27.827162",
    "createdAt": "2026-10-27T14:59:27.645882",
    "items": [
      {
        "id": 19499,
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

# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 359,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 359,
    "name": "AUTO Equipment service requests / completion-r4",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T14:19:26.64737",
    "completedAt": "2026-12-16T14:19:26.756683",
    "createdAt": "2026-12-16T14:19:26.647557",
    "items": [
      {
        "id": 18339,
        "testId": "TC-EQU-SREQ-API-019",
        "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
        "status": "FAIL",
        "actualResult": "HTTP 409 під час arrange receipt за GET version; cleanup повторним свіжим GET успішно завершив отримання і retired/archived власні дані. Fixture доповнено одним контрольованим reopen/GET replay на 409; незмінний snapshot не повторюється. Повтор completion-r5. Причину фонового інкременту version не встановлено.\n[{\"errors\":[{\"field\":null,\"messages\":[\"Переміщення змінили, поки ви його редагували. Поверніться до списку та відкрийте його заново\"]}]}] \r\nexpected: 200\r\n but was: 409",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-019",
        "executedAt": "2026-12-16T16:08:25"
      }
    ]
  },
  "readbackVerified": true
}
```

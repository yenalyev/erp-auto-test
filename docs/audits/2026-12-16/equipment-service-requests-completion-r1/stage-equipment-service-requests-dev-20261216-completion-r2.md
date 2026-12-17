# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 357,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 357,
    "name": "AUTO Equipment service requests / completion-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T14:19:13.546652",
    "completedAt": "2026-12-16T14:19:13.58435",
    "createdAt": "2026-12-16T14:19:13.54682",
    "items": [
      {
        "id": 18337,
        "testId": "TC-EQU-SREQ-API-019",
        "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
        "status": "FAIL",
        "actualResult": "Помилка тестового assert: явна зміна власника на поточну службу змінює похідний state ISSUED→IN_STOCK. Не є дефектом збереження власника. Cleanup також повідомив помилку перевірки sender через ієрархічний receiverIds; власні дані retired/archived. Див. виправлений повтор completion-r3 і cleanup manifest readback.\n[Equipment 4019 unchanged state] \r\nexpected: \"ISSUED\"\r\n but was: \"IN_STOCK\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-019",
        "executedAt": "2026-12-16T16:00:57"
      }
    ]
  },
  "readbackVerified": true
}
```

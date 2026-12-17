# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 379,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 379,
    "name": "AUTO Equipment service requests / remote-category-ui-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-17T10:17:18.418517",
    "completedAt": "2026-12-17T10:17:18.484418",
    "createdAt": "2026-12-17T10:17:18.418906",
    "items": [
      {
        "id": 18414,
        "testId": "TC-EQU-SREQ-UI-016",
        "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
        "status": "FAIL",
        "actualResult": "ПРОДУКТОВИЙ UI-БЛОКЕР: довідник служби показує 2 одиниці без категорії, але реальний перехід /equipment?serviceCategory=none надсилає storageIds=A разом із serviceId=A і показує лише фізично власну одиницю. Віддалене marked майно видно в assets, у його картці немає Редагувати. Права equipment.update A=true, physical target/control=false перевірені; категорія успішно створена через UI. Bulk select/category/save для remote недосяжні; жодного API assign, GET serviceCategory=null, фізичні й контрольні дані незмінні.\n[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-016",
        "executedAt": "2026-12-17T12:16:21"
      }
    ]
  },
  "readbackVerified": true
}
```

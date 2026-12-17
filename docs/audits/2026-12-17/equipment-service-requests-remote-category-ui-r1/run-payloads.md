# Execution evidence

```json
[
  {
    "featureBusinessId": "REQ-EQU-SREQ",
    "remoteRunId": "equipment-service-requests-dev-20261217-remote-category-ui-r1",
    "runName": "Equipment service requests / remote-category-ui-r1",
    "environment": "dev",
    "suite": "equipment-service-requests",
    "results": [
      {
        "testCaseId": "TC-EQU-SREQ-UI-016",
        "status": "FAIL",
        "durationMs": 41996,
        "executedAt": "2026-12-17T12:16:21",
        "errorMessage": "ПРОДУКТОВИЙ UI-БЛОКЕР: довідник служби показує 2 одиниці без категорії, але реальний перехід /equipment?serviceCategory=none надсилає storageIds=A разом із serviceId=A і показує лише фізично власну одиницю. Віддалене marked майно видно в assets, у його картці немає Редагувати. Права equipment.update A=true, physical target/control=false перевірені; категорія успішно створена через UI. Bulk select/category/save для remote недосяжні; жодного API assign, GET serviceCategory=null, фізичні й контрольні дані незмінні.\n[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false"
      }
    ]
  }
]
```

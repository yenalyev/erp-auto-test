# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 467,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 467,
    "name": "AUTO Equipment service requests / notification-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-18T09:26:52.3973",
    "completedAt": "2026-12-18T09:26:52.522454",
    "createdAt": "2026-12-18T09:26:52.397393",
    "items": [
      {
        "id": 18952,
        "testId": "TC-EQU-SREQ-API-015",
        "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Текст доставленого сповіщення request=126, role=DYNAMIC_GLOBAL_ACTOR, очікує=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)\r\n-- failure 2 --\r\n[Текст доставленого сповіщення request=126, role=ORDER_SOURCE_KEEPER, очікує=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-015",
        "executedAt": "2026-12-18T11:13:55"
      },
      {
        "id": 18953,
        "testId": "TC-EQU-SREQ-API-016",
        "title": "Рішення прийняття й відмови сповіщають керівника локації",
        "status": "FAIL",
        "actualResult": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Текст доставленого сповіщення request=123, role=DYNAMIC_LOCATION_OWNER, очікує=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)\r\n-- failure 2 --\r\n[Текст доставленого сповіщення request=124, role=DYNAMIC_LOCATION_OWNER, очікує=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-016",
        "executedAt": "2026-12-18T11:11:42"
      },
      {
        "id": 18954,
        "testId": "TC-EQU-SREQ-API-017",
        "title": "Дії без запиту й зняття позначки не створюють сповіщень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-017",
        "executedAt": "2026-12-18T11:17:00"
      },
      {
        "id": 18955,
        "testId": "TC-EQU-SREQ-API-018",
        "title": "Моє з активного запиту окремо сповіщає керівника локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-018",
        "executedAt": "2026-12-18T11:15:23"
      }
    ]
  },
  "readbackVerified": true
}
```

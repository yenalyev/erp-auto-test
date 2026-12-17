# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 704,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 704,
    "name": "AUTO Equipment service requests / marking-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-17T10:06:41.252671",
    "completedAt": "2026-12-17T10:06:41.490731",
    "createdAt": "2026-12-17T10:06:41.253134",
    "items": [
      {
        "id": 22387,
        "testId": "TC-EQU-SREQ-UI-003",
        "title": "UI пошуку, «Не моє», повернення й «Моє»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-003",
        "executedAt": "2026-12-17T11:58:55"
      },
      {
        "id": 22388,
        "testId": "TC-EQU-SREQ-UI-004",
        "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-004",
        "executedAt": "2026-12-17T11:59:22"
      },
      {
        "id": 22389,
        "testId": "TC-EQU-SREQ-UI-015",
        "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
        "status": "FAIL",
        "actualResult": "ПОМИЛКА ТЕСТОВОГО HELPER, не продуктовий блокер: EquipmentListPage чекав співробітників у combobox nth(1), але на просторі служби це категорія служби. Майно було завантажене. Helper виправлено; повтор — marking-r2.\nTimeout 30000ms exceeded",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-015",
        "executedAt": "2026-12-17T11:58:09"
      }
    ]
  },
  "readbackVerified": true
}
```

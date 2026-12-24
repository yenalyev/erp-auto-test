# Remote-only service evidence

```json
{
  "endpoint": "http://tcm.local",
  "runIds": [
    811,
    812
  ],
  "unchanged": true,
  "runs": [
    {
      "id": 811,
      "name": "AUTO Equipment service requests / remote-category-ui-20261218-r3",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 127,
      "testPlanName": "AUTO TP REQ-EQU-SREQ",
      "startedAt": "2026-12-18T11:06:59.090765",
      "completedAt": "2026-12-18T11:06:59.178776",
      "createdAt": "2026-12-18T11:06:59.090877",
      "items": [
        {
          "id": 23006,
          "testId": "TC-EQU-SREQ-UI-016",
          "title": "Служба без власного майна: UI призначення категорії позначеному віддаленому майну",
          "status": "FAIL",
          "actualResult": "UI count does not navigate to selectable service equipment. Category/save/reopen after remote UI save not reached. See Remote category navigation readback and screenshots.\nPage URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-UI-016",
          "executedAt": "2026-12-18T13:05:24"
        }
      ]
    },
    {
      "id": 812,
      "name": "AUTO Equipment service requests / service-category-adjacent-nav-20261218-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 127,
      "testPlanName": "AUTO TP REQ-EQU-SREQ",
      "startedAt": "2026-12-18T11:53:33.781133",
      "completedAt": "2026-12-18T11:53:33.919625",
      "createdAt": "2026-12-18T11:53:33.781253",
      "items": [
        {
          "id": 23007,
          "testId": "TC-EQU-SREQ-API-012",
          "title": "Позначене майно входить у лічильники й фільтри служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-API-012",
          "executedAt": "2026-12-18T13:51:48"
        },
        {
          "id": 23008,
          "testId": "TC-EQU-SREQ-UI-015",
          "title": "Служба без власного майна: UI прийняття/Моє та категорія віддаленим через API",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-UI-015",
          "executedAt": "2026-12-18T13:52:42"
        }
      ]
    }
  ]
}
```

# Verification evidence

```json
{
  "endpoint": "http://localhost:18100",
  "ids": [
    487,
    488
  ],
  "unchanged": true,
  "runs": [
    {
      "id": 487,
      "name": "AUTO Equipment service requests / remote-only-service-20261218-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 68,
      "testPlanName": "AUTO TP REQ-EQU-SREQ",
      "startedAt": "2026-12-18T12:20:37.229679",
      "completedAt": "2026-12-18T12:20:37.316198",
      "createdAt": "2026-12-18T12:20:37.22979",
      "items": [
        {
          "id": 19027,
          "testId": "TC-EQU-SREQ-UI-015",
          "title": "Служба без власного майна: UI прийняття/Моє та категорія віддаленим через API",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-UI-015",
          "executedAt": "2026-12-18T14:18:26"
        },
        {
          "id": 19028,
          "testId": "TC-EQU-SREQ-UI-016",
          "title": "Керівник служби: перехід з лічильника Не вказано до віддаленого майна",
          "status": "FAIL",
          "actualResult": "Page URL expected to match regex: .*/equipment(?:/service/assets)?(?:\\?.*)?$\nReceived: https://dev.cukerochka.sbs/equipment-categories\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\":root\")\n    9 × locator resolved to <html lang=\"uk\">…</html>\n      - unexpected value \"https://dev.cukerochka.sbs/equipment-categories\"",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-UI-016",
          "executedAt": "2026-12-18T14:19:36"
        }
      ]
    },
    {
      "id": 488,
      "name": "AUTO Equipment service requests / direct-service-assets-category-20261218-r1",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 68,
      "testPlanName": "AUTO TP REQ-EQU-SREQ",
      "startedAt": "2026-12-18T12:53:54.40814",
      "completedAt": "2026-12-18T12:53:54.479798",
      "createdAt": "2026-12-18T12:53:54.408282",
      "items": [
        {
          "id": 19029,
          "testId": "TC-EQU-SREQ-UI-017",
          "title": "Керівник служби: категорія віддаленого майна безпосередньо через Майно служби",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-EQU-SREQ-UI-017",
          "executedAt": "2026-12-18T14:53:03"
        }
      ]
    }
  ]
}
```

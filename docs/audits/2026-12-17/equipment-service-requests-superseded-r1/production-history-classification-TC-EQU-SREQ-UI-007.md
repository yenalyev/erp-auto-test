# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "runId": 681,
  "before": {
    "id": 681,
    "name": "AUTO Equipment service requests / r6",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:33:06.404825",
    "completedAt": "2026-12-16T13:33:06.4861",
    "createdAt": "2026-12-16T13:33:06.404936",
    "items": [
      {
        "id": 22303,
        "testId": "TC-EQU-SREQ-UI-007",
        "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
        "status": "FAIL",
        "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(\"eqqty-5cb0703a-location-status\")).first().getByText(\"На локації\", new Locator.GetByTextOptions().setExact(true))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-007",
        "executedAt": "2026-12-16T15:31:29"
      }
    ]
  },
  "after": {
    "id": 681,
    "name": "AUTO Equipment service requests / r6",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 127,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-16T13:33:06.404825",
    "completedAt": "2026-12-17T07:48:28.802084",
    "createdAt": "2026-12-16T13:33:06.404936",
    "items": [
      {
        "id": 22303,
        "testId": "TC-EQU-SREQ-UI-007",
        "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
        "status": "FAIL",
        "actualResult": "ІСТОРИЧНИЙ FAIL ЗА ПОПЕРЕДНІМ КОНТРАКТОМ. 17.12.2026 користувач прийняв напис «Видано» для state=ISSUED. Це більше не продуктовий дефект; незмінність фізичних даних перевіряється у equipment-service-requests-dev-20261217-contract-r1.\n\nПервісна фактична помилка:\nLocator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHasText(\"eqqty-5cb0703a-location-status\")).first().getByText(\"На локації\", new Locator.GetByTextOptions().setExact(true))",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-007",
        "executedAt": "2026-12-16T15:31:29"
      }
    ]
  },
  "readbackVerified": true
}
```

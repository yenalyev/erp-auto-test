# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 364,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 364,
    "name": "AUTO Equipment service requests / contract-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 68,
    "testPlanName": "AUTO TP REQ-EQU-SREQ",
    "startedAt": "2026-12-17T07:51:51.761443",
    "completedAt": "2026-12-17T07:51:51.89117",
    "createdAt": "2026-12-17T07:51:51.761673",
    "items": [
      {
        "id": 18351,
        "testId": "TC-EQU-SREQ-API-005",
        "title": "Застарілі preview і рішення не дають часткового запису",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-005",
        "executedAt": "2026-12-17T09:50:18"
      },
      {
        "id": 18352,
        "testId": "TC-EQU-SREQ-API-008",
        "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-008",
        "executedAt": "2026-12-17T09:49:22"
      },
      {
        "id": 18353,
        "testId": "TC-EQU-SREQ-API-014",
        "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
        "status": "FAIL",
        "actualResult": "\r\nexpected: \"Прийнято службою eqqty-83ab2f8a-service-B-loc_1797493778507_T1\"\r\n but was: null",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-API-014",
        "executedAt": "2026-12-17T09:49:47"
      },
      {
        "id": 18354,
        "testId": "TC-EQU-SREQ-UI-007",
        "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SREQ-UI-007",
        "executedAt": "2026-12-17T09:50:45"
      }
    ]
  },
  "readbackVerified": true
}
```

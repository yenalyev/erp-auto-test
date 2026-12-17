# production-cpma-5854-dev-20261211-04-sort-confirm-results

```json
{
  "importResult": {
    "runId": 567,
    "matched": 1,
    "created": 1,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 567,
    "name": "AUTO CPMA-5854 dev focused sort confirmation after complete reload and GET",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-11T15:40:34.68985",
    "completedAt": "2026-12-11T15:40:34.773629",
    "createdAt": "2026-12-11T15:40:34.689957",
    "items": [
      {
        "id": 21590,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела, збереження, фільтри й сортування",
        "status": "FAIL",
        "actualResult": "\r\nexpected: \"page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CDESC%2Cignorecase\"\r\n but was: \"page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CASC%2Cignorecase\"\nReload complete; provider-only GET and unchanged control assertions passed before this sort mismatch. Evidence: docs/audits/2026-12-11/cpma-5854-20261211-01/report.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-11T17:38:01"
      }
    ]
  }
}
```

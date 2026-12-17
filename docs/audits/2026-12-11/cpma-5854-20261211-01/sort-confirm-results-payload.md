# Focused actual result

```json
{
  "projectId": 1,
  "runName": "CPMA-5854 dev focused sort confirmation after complete reload and GET",
  "environment": "dev",
  "suite": "EquipmentBulkEditUiTest#mixedProvidersSaveAndPreserveFiltersAndSort",
  "buildName": "Maven",
  "remoteRunId": "cpma-5854-dev-20261211-04-sort-confirm",
  "importSource": "RUNNER_FALLBACK",
  "results": [
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "FAIL",
      "durationMs": 12168,
      "executedAt": "2026-12-11T17:38:01",
      "errorMessage": "\r\nexpected: \"page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CDESC%2Cignorecase\"\r\n but was: \"page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CASC%2Cignorecase\"\nReload complete; provider-only GET and unchanged control assertions passed before this sort mismatch. Evidence: docs/audits/2026-12-11/cpma-5854-20261211-01/report.md"
    }
  ]
}
```

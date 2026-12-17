# Dashboard endpoint verification

Standard pom.xml, full compiled EquipmentServiceRequestApiTest, diagnostic method selector only. Actual TestNG: `{'ignored': '0', 'total': '1', 'passed': '1', 'failed': '0', 'skipped': '0'}`.

Configuration failures/skips: 0. After fixtures: `[('classTeardown', 'passed'), ('cleanup', 'passed'), ('testTeardown', 'passed')]`.

- [Service overview](service-dashboard-standard-dev-r1/0438fa0d-4827-45d2-9bb3-ecd5c439b7c7-attachment.md)
- [Service assets by location](service-dashboard-standard-dev-r1/b454dacb-6645-47c1-8e18-2349dba02ba7-attachment.md)
- [Service assets by location](service-dashboard-standard-dev-r1/0ea25553-a01a-4d95-bc09-4200191d058e-attachment.md)
- [Service request cleanup](service-dashboard-standard-dev-r1/22df5cb7-0c5c-44e4-b1ce-a20b0d2dd53d-attachment.md)
- [Equipment quantity cleanup](service-dashboard-standard-dev-r1/a1ea2b98-2c44-4de4-97b9-57c2ed24bf55-attachment.md)

## TCM payload

```json
{
  "projectId": 1,
  "remoteRunId": "service-dashboard-standard-dev-r1-20261216",
  "runName": "Service dashboard after full standard compilation",
  "environment": "dev",
  "suite": "diagnostic EquipmentServiceRequestApiTest#markedEquipmentCountsInServiceDashboardAndLocationFilters",
  "results": [
    {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 7815,
      "executedAt": "2026-12-16T15:41:08",
      "errorMessage": null
    }
  ]
}
```

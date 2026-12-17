# Execution evidence

```json
{
  "label": "adjacent-r1",
  "source": "target\\equipment-service-requests-adjacent-r1",
  "totals": {
    "ignored": "0",
    "total": "4",
    "passed": "4",
    "failed": "0",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 27028,
      "executedAt": "2026-12-16T15:15:48",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-001] changesOnlyProviderForEverySelectedUnit",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 9172,
      "executedAt": "2026-12-16T15:16:12",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-004] concurrentBatchesPreserveAtomicProvider",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=395149556663300, end=395149854323100, status=200, provider=VOLUNTEER], Attempt[start=395149556629500, end=395149878899600, status=200, provider=VOLUNTEER]]"
        },
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=395151478096900, end=395151959643100, status=200, provider=VOLUNTEER], Attempt[start=395151478077100, end=395151861924600, status=200, provider=GOVERNMENT]]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 7331,
      "executedAt": "2026-12-16T15:16:32",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-002] invalidRequestChangesNoUnits",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 38283,
      "executedAt": "2026-12-16T15:17:23",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-003] scopedPermissionsRejectEntireMixedSelection",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-67690965, locations=[17648, 17649, 17650, 17651], deleted equipment=[3909, 3910, 3911], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-5134141b, locations=[17641, 17643, 17644, 17646], deleted equipment=[3903, 3904, 3905, 3908], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-99daecc7, locations=[17634, 17635, 17636, 17637], deleted equipment=[3901, 3899, 3897, 3898, 3902], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f31d2ef5, locations=[17652, 17653, 17654, 17655], deleted equipment=[3912, 3913], errors=0"
    }
  ]
}
```

# Execution evidence

```json
{
  "label": "completion-adjacent",
  "source": "target\\equipment-service-requests-completion-adjacent",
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
      "durationMs": 22648,
      "executedAt": "2026-12-16T15:53:58",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-001] changesOnlyProviderForEverySelectedUnit",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 8463,
      "executedAt": "2026-12-16T15:54:21",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-004] concurrentBatchesPreserveAtomicProvider",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=397439218551600, end=397439593734900, status=200, provider=VOLUNTEER], Attempt[start=397439218537200, end=397439499230000, status=200, provider=VOLUNTEER]]"
        },
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=397440896102000, end=397441240305300, status=200, provider=VOLUNTEER], Attempt[start=397440896079000, end=397441174510000, status=200, provider=GOVERNMENT]]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 9381,
      "executedAt": "2026-12-16T15:54:45",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-002] invalidRequestChangesNoUnits",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 29651,
      "executedAt": "2026-12-16T15:55:29",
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
      "content": "marker=eqqty-ac09af14, locations=[17811, 17813, 17814, 17815], deleted equipment=[3992, 3993, 3994, 3995], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-cf15720d, locations=[17802, 17803, 17804, 17805], deleted equipment=[3990, 3989, 3987, 3988, 3991], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-2c5c3a8e, locations=[17816, 17817, 17818, 17819], deleted equipment=[3999, 4000, 4001], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-037552cd, locations=[17826, 17827, 17828, 17829], deleted equipment=[4002, 4003], retained retired history=[], errors=0"
    }
  ]
}
```

# Execution evidence

```json
{
  "label": "adjacent-r1",
  "source": "target\\cpma-6635-dev-20261218-adjacent-r1",
  "totals": {
    "ignored": "0",
    "total": "9",
    "passed": "8",
    "failed": "1",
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
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 27805,
      "executedAt": "2026-12-18T11:12:51",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-001] changesOnlyProviderForEverySelectedUnit",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 12037,
      "executedAt": "2026-12-18T11:13:24",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-004] concurrentBatchesPreserveAtomicProvider",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=553382145301100, end=553382637344200, status=200, provider=VOLUNTEER], Attempt[start=553382145276800, end=553382697451800, status=200, provider=VOLUNTEER]]"
        },
        {
          "name": "Client HTTP intervals",
          "content": "[Attempt[start=553384844340099, end=553385335249700, status=200, provider=VOLUNTEER], Attempt[start=553384844298800, end=553385336559499, status=200, provider=GOVERNMENT]]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 10394,
      "executedAt": "2026-12-18T11:13:52",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-002] invalidRequestChangesNoUnits",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 45316,
      "executedAt": "2026-12-18T11:14:50",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-API-003] scopedPermissionsRejectEntireMixedSelection",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "FAIL",
      "durationMs": 16304,
      "executedAt": "2026-12-18T11:15:24",
      "errorMessage": "ЗАСТАРІЛИЙ ТЕСТОВИЙ ДОВІДНИК: очікував 5 radio, але погоджена 16.12 REQ-EQU-PERSONAL додала шосте Особисте. Це не дефект CPMA-6635. Assert оновлено до всіх 6 опцій із перевіркою одноосібного вибору кожної; повтор adjacent-r2.\nLocator expected to have count: 5\nReceived: 6\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").locator(\"[role=radio]\")\n    9 × locator resolved to 6 elements\n      - unexpected value \"6\"",
      "name": "[TC-EQU-BULK-UI-002] commonProviderPrefillAndDirtyState",
      "allureStatus": "failed",
      "screenshots": [
        {
          "name": "TC-EQU-BULK-UI-002 — shared provider",
          "path": "screenshots/adjacent-r1/c62e5882-8c13-4de5-a57c-dd1ad593319a-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-002 - failure",
          "path": "screenshots/adjacent-r1/8bd13d0e-e3d2-44a0-89e8-1efd3be31cb7-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "PASS",
      "durationMs": 53793,
      "executedAt": "2026-12-18T11:16:28",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-UI-001] groupedCountCollapsedListScrollAndReopen",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-BULK-UI-001 — collapsed selection",
          "path": "screenshots/adjacent-r1/507b1000-d925-42b1-907d-81c6b260f675-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-001 — expanded selection",
          "path": "screenshots/adjacent-r1/e8da359a-f999-49f5-ac3c-83d765e1714e-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-001 — expanded scrolled selection",
          "path": "screenshots/adjacent-r1/bde25de3-e466-48ee-9180-920abab0aee2-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-001 — reopened selection",
          "path": "screenshots/adjacent-r1/ce66f500-acba-4e7c-91c1-3e30e01a8f49-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-001 - final state",
          "path": "screenshots/adjacent-r1/6dbe3265-913f-4c94-8977-b086bb942527-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "PASS",
      "durationMs": 18612,
      "executedAt": "2026-12-18T11:17:07",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-UI-003] mixedProvidersSaveAndPreserveFiltersAndSort",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-BULK-UI-003 — name DESC before save",
          "path": "screenshots/adjacent-r1/cde7c728-5e97-42a0-a0a1-7669ead807cd-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-003 — mixed sources",
          "path": "screenshots/adjacent-r1/56a9318c-1f68-44e9-a079-1626712bc7fc-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-003 — saved selection cleared",
          "path": "screenshots/adjacent-r1/77d7c870-f3f9-4ebb-b1b0-c227f3ee37d6-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-003 - final state",
          "path": "screenshots/adjacent-r1/85dee642-d560-4320-b488-31c10a6d3fa2-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "PASS",
      "durationMs": 22455,
      "executedAt": "2026-12-18T11:17:46",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-UI-005] readerCannotSeeBulkEditAction",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-BULK-UI-005 — reader workspace",
          "path": "screenshots/adjacent-r1/182dfbf0-7090-43e4-b034-51b5ff8d8518-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-005 - final state",
          "path": "screenshots/adjacent-r1/40f56bfb-e72a-4467-a036-260f68d0cd3e-attachment.png"
        }
      ],
      "attachments": []
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 10499,
      "executedAt": "2026-12-18T11:18:10",
      "errorMessage": null,
      "name": "[TC-EQU-BULK-UI-004] rejectedSaveKeepsDialogSelectionAndSupportsRetry",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-BULK-UI-004 — inline save error",
          "path": "screenshots/adjacent-r1/cbd55255-d009-4565-8f78-d604357e023e-attachment.png"
        },
        {
          "name": "TC-EQU-BULK-UI-004 - final state",
          "path": "screenshots/adjacent-r1/964bf4a3-6124-424b-b7e4-54d7d4e2e646-attachment.png"
        }
      ],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-523eb3d9, locations=[19915, 19916, 19917, 19918], deleted equipment=[4596, 4597], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-3820518e, locations=[19937, 19938, 19939, 19940], deleted equipment=[4603, 4604], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c020f0ab, locations=[19907, 19908, 19910, 19911], deleted equipment=[4591, 4592, 4593], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-02cc5c66, locations=[19874, 19880, 19881, 19882], deleted equipment=[4578, 4577, 4575, 4576, 4579], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-271dab7b, locations=[19971, 19972, 19973, 19974], deleted equipment=[4624, 4625], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c5967e09, locations=[19941, 19942, 19943, 19944], deleted equipment=[4615, 4614, 4613, 4612, 4611, 4610, 4609, 4608, 4607, 4605, 4606], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b8f2ef57, locations=[19967, 19968, 19969, 19970], deleted equipment=[4623], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-dfabc93c, locations=[19895, 19896, 19897, 19898], deleted equipment=[4584, 4585, 4586, 4587], retained retired history=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1ff89a0b, locations=[19957, 19958, 19959, 19960], deleted equipment=[4622, 4621, 4619, 4620], retained retired history=[], errors=0"
    }
  ]
}
```

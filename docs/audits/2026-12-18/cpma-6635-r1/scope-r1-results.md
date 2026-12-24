# Execution evidence

```json
{
  "label": "scope-r1",
  "source": "target\\cpma-6635-dev-20261218-scope-r1",
  "totals": {
    "ignored": "0",
    "total": "2",
    "passed": "2",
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
      "name": "globalTeardown",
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
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 47583,
      "executedAt": "2026-12-18T11:14:31",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-API-006] scopedRolesCannotCrossLocationOrService",
      "allureStatus": "passed",
      "screenshots": [],
      "attachments": [
        {
          "name": "Create requests",
          "content": "Not allowed"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":127,\"equipment\":{\"id\":4594,\"name\":\"eqqty-32558cdc-allowed\",\"inventoryNumber\":\"EQ-2026-2878\",\"kind\":\"UNIT\",\"category\":{\"id\":911,\"name\":\"eqqty-32558cdc\"}},\"storage\":{\"id\":19906,\"name\":\"eqqty-32558cdc-target-loc_1797585219157_T1\"},\"service\":{\"id\":19913,\"name\":\"eqqty-32558cdc-service-A-loc_1797585221968_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-32558cdc\",\"reason\":null,\"createdBy\":\"autotest-permission-1060101cef03\",\"createdAt\":\"2026-12-18T09:14:09.587950714Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":false}]"
        },
        {
          "name": "Create requests",
          "content": "[{\"id\":128,\"equipment\":{\"id\":4595,\"name\":\"eqqty-32558cdc-forbidden\",\"inventoryNumber\":\"EQ-2026-2879\",\"kind\":\"UNIT\",\"category\":{\"id\":911,\"name\":\"eqqty-32558cdc\"}},\"storage\":{\"id\":19909,\"name\":\"eqqty-32558cdc-control-loc_1797585219882_T1\"},\"service\":{\"id\":19914,\"name\":\"eqqty-32558cdc-service-B-loc_1797585222854_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-32558cdc\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:14:10.628045551Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        },
        {
          "name": "Decisions",
          "content": "Access Denied"
        },
        {
          "name": "Decisions",
          "content": "Not allowed"
        },
        {
          "name": "Decisions",
          "content": "[{\"id\":127,\"equipment\":{\"id\":4594,\"name\":\"eqqty-32558cdc-allowed\",\"inventoryNumber\":\"EQ-2026-2878\",\"kind\":\"UNIT\",\"category\":{\"id\":911,\"name\":\"eqqty-32558cdc\"}},\"storage\":{\"id\":19906,\"name\":\"eqqty-32558cdc-target-loc_1797585219157_T1\"},\"service\":{\"id\":19913,\"name\":\"eqqty-32558cdc-service-A-loc_1797585221968_T1\"},\"status\":\"ACCEPTED\",\"comment\":\"eqqty-32558cdc\",\"reason\":null,\"createdBy\":\"autotest-permission-1060101cef03\",\"createdAt\":\"2026-12-18T09:14:09.587951Z\",\"decidedBy\":\"autotest-permission-5b69c87eddc8\",\"decidedAt\":\"2026-12-18T09:14:30.536484468Z\",\"version\":1,\"canCancel\":false,\"canDecide\":false}]"
        }
      ]
    },
    {
      "testCaseId": "TC-EQU-SREQ-UI-002",
      "status": "PASS",
      "durationMs": 25579,
      "executedAt": "2026-12-18T11:15:21",
      "errorMessage": null,
      "name": "[TC-EQU-SREQ-UI-002] eligibilityAndNoChangePreserveExistingRequests",
      "allureStatus": "passed",
      "screenshots": [
        {
          "name": "TC-EQU-SREQ-UI-002 — eligible and skipped equipment",
          "path": "screenshots/scope-r1/e11da305-96f7-4327-bf72-d020a795e879-attachment.png"
        },
        {
          "name": "TC-EQU-SREQ-UI-002 - final state",
          "path": "screenshots/scope-r1/1d4e36ae-2cd8-49f7-a9ce-dd8543488ff7-attachment.png"
        }
      ],
      "attachments": [
        {
          "name": "Create requests",
          "content": "[{\"id\":129,\"equipment\":{\"id\":4600,\"name\":\"eqqty-c5113bc8-pending\",\"inventoryNumber\":\"EQ-2026-2884\",\"kind\":\"UNIT\",\"category\":{\"id\":915,\"name\":\"eqqty-c5113bc8\"}},\"storage\":{\"id\":19932,\"name\":\"eqqty-c5113bc8-target-loc_1797585293227_T1\"},\"service\":{\"id\":19935,\"name\":\"eqqty-c5113bc8-service-A-loc_1797585294820_T1\"},\"status\":\"NEW\",\"comment\":\"eqqty-c5113bc8\",\"reason\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-18T09:14:59.704261425Z\",\"decidedBy\":null,\"decidedAt\":null,\"version\":0,\"canCancel\":true,\"canDecide\":true}]"
        }
      ]
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[129, 132], services=[19935, 19936], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-c5113bc8, locations=[19931, 19932, 19933, 19934], deleted equipment=[4600, 4599, 4598], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[127, 128], services=[19913, 19914], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-32558cdc, locations=[19902, 19906, 19909, 19912], deleted equipment=[4594, 4595], retained retired history=[], errors=0"
    }
  ]
}
```

# execution-summary

```json
{
  "runId": "equipment-bulk-overflow-20261214-01",
  "counts": {
    "PASS": 8,
    "FAIL": 1
  },
  "configurationCounts": {
    "PASS": 48
  },
  "configurationFailures": [],
  "tests": [
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "changesOnlyProviderForEverySelectedUnit",
      "status": "PASS",
      "durationMs": 12818,
      "testCaseId": "TC-EQU-BULK-API-001",
      "startedAt": "2026-12-14T18:10:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "concurrentBatchesPreserveAtomicProvider",
      "status": "PASS",
      "durationMs": 7870,
      "testCaseId": "TC-EQU-BULK-API-004",
      "startedAt": "2026-12-14T18:10:35 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "invalidRequestChangesNoUnits",
      "status": "PASS",
      "durationMs": 7297,
      "testCaseId": "TC-EQU-BULK-API-002",
      "startedAt": "2026-12-14T18:10:55 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "scopedPermissionsRejectEntireMixedSelection",
      "status": "PASS",
      "durationMs": 24988,
      "testCaseId": "TC-EQU-BULK-API-003",
      "startedAt": "2026-12-14T18:11:14 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "commonProviderPrefillAndDirtyState",
      "status": "PASS",
      "durationMs": 15468,
      "testCaseId": "TC-EQU-BULK-UI-002",
      "startedAt": "2026-12-14T18:11:55 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "groupedCountCollapsedListScrollAndReopen",
      "status": "FAIL",
      "durationMs": 29285,
      "testCaseId": "TC-EQU-BULK-UI-001",
      "startedAt": "2026-12-14T18:12:23 EET",
      "errorMessage": "Multiple Failures (16 failures)\n-- failure 1 --\n[reopened / UL:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  688.0930786132812\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 2 --\n[reopened / LI:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  727.1221313476562\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 3 --\n[reopened / SPAN:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  734.8892822265625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 4 --\n[reopened / SPAN:2 од.: права межа] \nExpecting actual:\n  796.5248413085938\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 5 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-11 од.: права межа] \nExpecting actual:\n  816.7880249023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 6 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  825.0927124023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 7 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-21 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 8 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 9 --\n[reopened / DIV:radiogroup: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 10 --\n[reopened / BUTTON:equipment-bulk-provider-marikeit: права межа] \nExpecting actual:\n  687.578125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 11 --\n[reopened / BUTTON:equipment-bulk-provider-bgv: права межа] \nExpecting actual:\n  751.953125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 12 --\n[reopened / BUTTON:equipment-bulk-provider-volunteer: права межа] \nExpecting actual:\n  739.765625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 13 --\n[reopened / BUTTON:equipment-bulk-service: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 14 --\n[reopened / BUTTON:equipment-bulk-provider-cancel: права межа] \nExpecting actual:\n  744.984375\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 15 --\n[reopened / BUTTON:equipment-bulk-provider-submit: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 16 --\n[reopened / BUTTON:Close: права межа] \nExpecting actual:\n  847.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)"
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "mixedProvidersSaveAndPreserveFiltersAndSort",
      "status": "PASS",
      "durationMs": 11102,
      "testCaseId": "TC-EQU-BULK-UI-003",
      "startedAt": "2026-12-14T18:13:12 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "readerCannotSeeBulkEditAction",
      "status": "PASS",
      "durationMs": 12551,
      "testCaseId": "TC-EQU-BULK-UI-005",
      "startedAt": "2026-12-14T18:13:35 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "rejectedSaveKeepsDialogSelectionAndSupportsRetry",
      "status": "PASS",
      "durationMs": 6059,
      "testCaseId": "TC-EQU-BULK-UI-004",
      "startedAt": "2026-12-14T18:13:59 EET",
      "errorMessage": null
    }
  ],
  "allureCounts": {
    "passed": 8,
    "failed": 1
  },
  "cleanupReadbacks": [
    "marker=eqqty-6c84c054, locations=[16406, 16407, 16408, 16409], deleted equipment=[3608, 3609, 3610], errors=0",
    "marker=eqqty-6283d3f9, locations=[16426, 16427, 16428, 16429], deleted equipment=[3632], errors=0",
    "marker=eqqty-5c63aecb, locations=[16402, 16403, 16404, 16405], deleted equipment=[3604, 3605, 3606, 3607], errors=0",
    "marker=eqqty-659e4343, locations=[16398, 16399, 16400, 16401], deleted equipment=[3602, 3601, 3599, 3600, 3603], errors=0",
    "marker=eqqty-1be35908, locations=[16414, 16415, 16416, 16417], deleted equipment=[3616, 3615, 3613, 3614], errors=0",
    "marker=eqqty-9b1d43f6, locations=[16422, 16423, 16424, 16425], deleted equipment=[3631, 3630, 3628, 3629], errors=0",
    "marker=eqqty-e6940416, locations=[16430, 16431, 16432, 16433], deleted equipment=[3633, 3634], errors=0",
    "marker=eqqty-ba21ab7c, locations=[16418, 16419, 16420, 16421], deleted equipment=[3627, 3626, 3625, 3624, 3623, 3622, 3621, 3620, 3619, 3617, 3618], errors=0",
    "marker=eqqty-e2b761fe, locations=[16410, 16411, 16412, 16413], deleted equipment=[3611, 3612], errors=0"
  ],
  "evidence": [
    {
      "label": "TC-EQU-BULK-UI-003 — name DESC before save",
      "file": "evidence/TC-EQU-BULK-UI-003 _ name DESC before save-2113e718-3239-4832-a6fb-3ebdcb010422-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — mixed sources",
      "file": "evidence/TC-EQU-BULK-UI-003 _ mixed sources-d9a72476-e263-4fc2-9429-d1844244dd59-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — saved selection cleared",
      "file": "evidence/TC-EQU-BULK-UI-003 _ saved selection cleared-5723b8d1-5604-4263-9d03-0e6eb2e5a0b0-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 - final state",
      "file": "evidence/TC-EQU-BULK-UI-003 - final state-1bd61537-fedf-43eb-a976-375206fed8e6-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-54b670f5-3c9c-4ad9-bc01-5ee40659cf96-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-092928dd-f5d2-4df8-8de1-17ec389f2b89-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-c421a019-b7ae-476c-8300-40cdbac320e7-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-2af0bfd8-b868-4aba-8619-e8c49a89f267-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-004 — inline save error",
      "file": "evidence/TC-EQU-BULK-UI-004 _ inline save error-20463a9c-7006-401d-ad21-39c0408438c9-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-004 - final state",
      "file": "evidence/TC-EQU-BULK-UI-004 - final state-381c00ca-d554-4a6d-bb1b-d7bcbea38d9f-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-9c92a0bd-b3c9-4c3f-ab5a-4d8488a2348b-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-1a69cf19-c2ba-4dc4-8643-4756775a3abc-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-005 — reader workspace",
      "file": "evidence/TC-EQU-BULK-UI-005 _ reader workspace-e0fe4b2b-4e76-43ae-9b35-1f9a5a7a250b-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-005 - final state",
      "file": "evidence/TC-EQU-BULK-UI-005 - final state-dd364cb6-a2a3-4f58-9b56-b3d08db203ed-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-77f983cd-3956-4bb7-bd7f-9269f568131f-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-c9e1f6c5-9d6c-4e5c-8648-93da1c2a1ce3-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-7f19a900-d47f-4b6e-b9c5-156db15877f3-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-002 — shared provider",
      "file": "evidence/TC-EQU-BULK-UI-002 _ shared provider-0b23228a-1b35-413c-914f-75c4dc1a24e7-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-002 - final state",
      "file": "evidence/TC-EQU-BULK-UI-002 - final state-1f099c85-add2-4d16-bdf3-bd503fe9c86b-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — collapsed selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ collapsed selection-ecc91a32-8ae0-48d1-80c1-8da99daa4136-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — long name",
      "file": "evidence/TC-EQU-BULK-UI-001 _ long name-4abfaf89-bb82-4aa0-889a-234c24f68ae5-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded selection-d378df20-e307-47c9-a23b-25399ad3b17c-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded scrolled selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded scrolled selection-9b8938df-2a36-4c10-b69a-4fbf96a6b974-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 - failure",
      "file": "evidence/TC-EQU-BULK-UI-001 - failure-299606a6-ca69-4fdc-a9ff-69a5858fcd0a-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — collapsed",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ collapsed-73979ba7-d75e-4c9b-bef2-55df95e6ec70-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-07db79bb-511e-427e-8556-c1d29c528776-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded-scrolled",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-scrolled-caec759d-0d5c-4993-8adc-f7df1c191f02-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — reopened",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ reopened-d0e3ba16-f864-4fb1-be53-d6d94ec9d15f-attachment.txt.md"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-61dfa4c5-678d-4acf-a1ce-9bf2de76a234-attachment.txt.md"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-de3d00d7-4659-424d-adce-b9ec358c6399-attachment.txt.md"
    }
  ]
}
```

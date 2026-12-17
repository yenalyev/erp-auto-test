# execution-summary

```json
{
  "runId": "equipment-bulk-edit-20261215-02",
  "counts": {
    "PASS": 9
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
      "durationMs": 23817,
      "testCaseId": "TC-EQU-BULK-API-001",
      "startedAt": "2026-12-15T09:54:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "concurrentBatchesPreserveAtomicProvider",
      "status": "PASS",
      "durationMs": 8197,
      "testCaseId": "TC-EQU-BULK-API-004",
      "startedAt": "2026-12-15T09:55:38 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "invalidRequestChangesNoUnits",
      "status": "PASS",
      "durationMs": 7964,
      "testCaseId": "TC-EQU-BULK-API-002",
      "startedAt": "2026-12-15T09:55:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "scopedPermissionsRejectEntireMixedSelection",
      "status": "PASS",
      "durationMs": 30843,
      "testCaseId": "TC-EQU-BULK-API-003",
      "startedAt": "2026-12-15T09:56:18 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "commonProviderPrefillAndDirtyState",
      "status": "PASS",
      "durationMs": 17125,
      "testCaseId": "TC-EQU-BULK-UI-002",
      "startedAt": "2026-12-15T09:57:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "groupedCountCollapsedListScrollAndReopen",
      "status": "PASS",
      "durationMs": 34198,
      "testCaseId": "TC-EQU-BULK-UI-001",
      "startedAt": "2026-12-15T09:57:36 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "mixedProvidersSaveAndPreserveFiltersAndSort",
      "status": "PASS",
      "durationMs": 13151,
      "testCaseId": "TC-EQU-BULK-UI-003",
      "startedAt": "2026-12-15T09:58:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "readerCannotSeeBulkEditAction",
      "status": "PASS",
      "durationMs": 13604,
      "testCaseId": "TC-EQU-BULK-UI-005",
      "startedAt": "2026-12-15T09:58:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "rejectedSaveKeepsDialogSelectionAndSupportsRetry",
      "status": "PASS",
      "durationMs": 7695,
      "testCaseId": "TC-EQU-BULK-UI-004",
      "startedAt": "2026-12-15T09:59:23 EET",
      "errorMessage": null
    }
  ],
  "allureCounts": {
    "passed": 9
  },
  "cleanupReadbacks": [
    "marker=eqqty-2e18d277, locations=[16514, 16515, 16516, 16517], deleted equipment=[3727, 3728], errors=0",
    "marker=eqqty-64d97848, locations=[16502, 16503, 16504, 16505], deleted equipment=[3721, 3720, 3719, 3718, 3717, 3716, 3715, 3714, 3713, 3711, 3712], errors=0",
    "marker=eqqty-6ab952ca, locations=[16510, 16511, 16512, 16513], deleted equipment=[3726], errors=0",
    "marker=eqqty-1b93e3a8, locations=[16498, 16499, 16500, 16501], deleted equipment=[3710, 3709, 3707, 3708], errors=0",
    "marker=eqqty-14f25395, locations=[16506, 16507, 16508, 16509], deleted equipment=[3725, 3724, 3722, 3723], errors=0",
    "marker=eqqty-039645bf, locations=[16490, 16491, 16492, 16493], deleted equipment=[3702, 3703, 3704], errors=0",
    "marker=eqqty-4793f557, locations=[16486, 16487, 16488, 16489], deleted equipment=[3698, 3699, 3700, 3701], errors=0",
    "marker=eqqty-f6696395, locations=[16482, 16483, 16484, 16485], deleted equipment=[3696, 3695, 3693, 3694, 3697], errors=0",
    "marker=eqqty-c0afed1c, locations=[16494, 16495, 16496, 16497], deleted equipment=[3705, 3706], errors=0"
  ],
  "evidence": [
    {
      "label": "TC-EQU-BULK-UI-004 — inline save error",
      "file": "evidence/TC-EQU-BULK-UI-004 _ inline save error-1d6c30f4-4d9d-4d9a-a503-ea23ec1361c0-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-004 - final state",
      "file": "evidence/TC-EQU-BULK-UI-004 - final state-17264499-5ae4-4a44-bcdc-dac4a8d235b6-attachment.png"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-1faf7a2c-29fb-4090-a636-d2c9474e52d3-attachment.txt.md"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-efc63676-7784-4553-a897-0c5ca0d1abfe-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-edae8ffd-b63a-4591-9222-d3bbe2452789-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-1c3e0562-aeba-4496-af81-166cd115343d-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-3b026986-7d42-4d3f-ad89-a4d7ebcf2f71-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-d2f28baf-7b30-4ee1-afb8-8988710418ce-attachment.json.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-299d397d-7311-4054-b5fc-20e29908e25d-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-d7eddee8-9250-4a2a-a1c3-5a77c50d33e9-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — long name",
      "file": "evidence/TC-EQU-BULK-UI-001 _ long name-7bfa9c55-5bbf-4da2-b2b4-1de7beb761e6-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — collapsed selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ collapsed selection-30db6a00-8ef1-4535-98a6-9340209db289-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded selection-02b2e89e-8430-40b4-8e6b-7648b1e7c4e3-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded scrolled selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded scrolled selection-65da6d5d-2f4d-4758-a986-2dd26b019a13-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — reopened selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ reopened selection-5bd5d236-9411-40aa-9b33-84edaf8cd816-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 - final state",
      "file": "evidence/TC-EQU-BULK-UI-001 - final state-19246594-0445-4acb-98bb-f72ab1234ee9-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — collapsed",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ collapsed-6b546fec-e4bd-4ab8-8b51-35799ff92c33-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-24756e15-6087-4f9d-929c-6dc95b7cc0cb-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded-scrolled",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-scrolled-4030239c-b8d9-4e26-bcfb-39f8242f2fa1-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — reopened",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ reopened-d5263cfe-0c86-412d-b3ec-74a09dfd03d8-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-60ab092e-bed0-4ffb-9fb7-62bc32c877f8-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-8806ea5f-ea11-4ff4-ba1b-9a99286e8e1b-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-e9c27eb7-c9ee-4b26-a546-28e98ef3a347-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-85b2022a-4b4b-4d28-ba59-55fc767206e2-attachment.json.md"
    },
    {
      "label": "TC-EQU-BULK-UI-005 — reader workspace",
      "file": "evidence/TC-EQU-BULK-UI-005 _ reader workspace-aeb6e7bf-4979-411a-ac17-e665fd51757d-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-005 - final state",
      "file": "evidence/TC-EQU-BULK-UI-005 - final state-d9f9d875-5bd5-4d7b-a0d8-73613084d4d1-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-c6eb27ee-1d5c-411f-8a5e-60c21876c681-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-4d03a7fd-aea2-464b-b2be-719b7fdb12a1-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-a0895f3b-9b6f-4f8d-b87b-6afed77d614f-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-3edc73d2-035c-4b54-9b4b-3547b613adae-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — table headers",
      "file": "evidence/TC-EQU-BULK-UI-003 _ table headers-f5194034-d9dd-4faa-8537-e43a57b2ec18-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — name DESC before save",
      "file": "evidence/TC-EQU-BULK-UI-003 _ name DESC before save-8303f25a-94e0-4028-9831-17ecca233627-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — mixed sources",
      "file": "evidence/TC-EQU-BULK-UI-003 _ mixed sources-1293f63a-2f12-46ea-831c-6657b5452758-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — saved selection cleared",
      "file": "evidence/TC-EQU-BULK-UI-003 _ saved selection cleared-5f61e443-4a3d-4929-92de-3910f5440a24-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — grouped queries before and after save",
      "file": "evidence/TC-EQU-BULK-UI-003 _ grouped queries before and after save-d615077a-dc69-4551-972d-11e53f739921-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — saved table rows",
      "file": "evidence/TC-EQU-BULK-UI-003 _ saved table rows-eb8ede20-d68b-469a-af5e-ba8816314cd8-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 - final state",
      "file": "evidence/TC-EQU-BULK-UI-003 - final state-e5c257fd-fbeb-49fc-8d21-9e27b8d2ee28-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — provider PUT payload",
      "file": "evidence/TC-EQU-BULK-UI-003 _ provider PUT payload-118140ab-9ab2-46b9-8948-48535633bc5f-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — provider PUT response",
      "file": "evidence/TC-EQU-BULK-UI-003 _ provider PUT response-f17067ec-eecd-4439-a54e-c48bd6a8ae31-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-002 — shared provider",
      "file": "evidence/TC-EQU-BULK-UI-002 _ shared provider-de0fdeaa-612b-41be-a975-40cef2fa0cae-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-002 — all dictionary providers",
      "file": "evidence/TC-EQU-BULK-UI-002 _ all dictionary providers-d902f23c-fe48-4754-aeb6-a2f2204998b4-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-002 - final state",
      "file": "evidence/TC-EQU-BULK-UI-002 - final state-afb8600c-fcad-4c7d-a6de-b58be33f3e71-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-c3f71db6-de71-4064-8fff-a798bd14c728-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-89825000-f5d9-47a6-bc44-5fd9a4b7a713-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-db570484-4ec2-4b87-8332-8027fe931bbe-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-0e5df907-6a65-401b-a494-8259ac39d8d1-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-bff4492d-214c-4f67-b639-ef2c426cc4eb-attachment.json.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-2b250bc0-03b8-4e9f-b876-f05d5552dc8b-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-9faaed94-f0c5-4de2-af48-b72829083e9d-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-51c5819c-241c-4802-80c0-497fed5338d3-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-703b6016-fcc7-45a0-9f98-7d1222a34ced-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-e7613832-488a-48c6-b30a-dccb39f704c1-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-55f65c2f-e8a4-416f-91d5-743b0e56892b-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-be293770-6adf-4cab-b8c1-4d93f6bd009e-attachment.json.md"
    }
  ]
}
```

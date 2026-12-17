# execution-summary

```json
{
  "runId": "equipment-bulk-edit-20261215-01",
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
      "durationMs": 14224,
      "testCaseId": "TC-EQU-BULK-API-001",
      "startedAt": "2026-12-15T09:46:15 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "concurrentBatchesPreserveAtomicProvider",
      "status": "PASS",
      "durationMs": 8073,
      "testCaseId": "TC-EQU-BULK-API-004",
      "startedAt": "2026-12-15T09:46:44 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "invalidRequestChangesNoUnits",
      "status": "PASS",
      "durationMs": 8208,
      "testCaseId": "TC-EQU-BULK-API-002",
      "startedAt": "2026-12-15T09:47:04 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentBulkEditApiTest",
      "method": "scopedPermissionsRejectEntireMixedSelection",
      "status": "PASS",
      "durationMs": 29287,
      "testCaseId": "TC-EQU-BULK-API-003",
      "startedAt": "2026-12-15T09:47:23 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "commonProviderPrefillAndDirtyState",
      "status": "PASS",
      "durationMs": 17842,
      "testCaseId": "TC-EQU-BULK-UI-002",
      "startedAt": "2026-12-15T09:48:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "groupedCountCollapsedListScrollAndReopen",
      "status": "PASS",
      "durationMs": 33956,
      "testCaseId": "TC-EQU-BULK-UI-001",
      "startedAt": "2026-12-15T09:48:40 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "mixedProvidersSaveAndPreserveFiltersAndSort",
      "status": "PASS",
      "durationMs": 14121,
      "testCaseId": "TC-EQU-BULK-UI-003",
      "startedAt": "2026-12-15T09:49:35 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "readerCannotSeeBulkEditAction",
      "status": "PASS",
      "durationMs": 14133,
      "testCaseId": "TC-EQU-BULK-UI-005",
      "startedAt": "2026-12-15T09:50:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentBulkEditUiTest",
      "method": "rejectedSaveKeepsDialogSelectionAndSupportsRetry",
      "status": "PASS",
      "durationMs": 8141,
      "testCaseId": "TC-EQU-BULK-UI-004",
      "startedAt": "2026-12-15T09:50:28 EET",
      "errorMessage": null
    }
  ],
  "allureCounts": {
    "passed": 9
  },
  "cleanupReadbacks": [
    "marker=eqqty-4577e6f2, locations=[16458, 16459, 16460, 16461], deleted equipment=[3674, 3673, 3672, 3671, 3670, 3669, 3668, 3667, 3666, 3664, 3665], errors=0",
    "marker=eqqty-8a14e9a4, locations=[16446, 16447, 16448, 16449], deleted equipment=[3655, 3656, 3657], errors=0",
    "marker=eqqty-6e7382da, locations=[16438, 16439, 16440, 16441], deleted equipment=[3649, 3648, 3646, 3647, 3650], errors=0",
    "marker=eqqty-58337bb4, locations=[16470, 16471, 16472, 16473], deleted equipment=[3680, 3681], errors=0",
    "marker=eqqty-f0f50b5c, locations=[16466, 16467, 16468, 16469], deleted equipment=[3679], errors=0",
    "marker=eqqty-e6cabd28, locations=[16442, 16443, 16444, 16445], deleted equipment=[3651, 3652, 3653, 3654], errors=0",
    "marker=eqqty-fb42f69b, locations=[16450, 16451, 16452, 16453], deleted equipment=[3658, 3659], errors=0",
    "marker=eqqty-afacc7ea, locations=[16462, 16463, 16464, 16465], deleted equipment=[3678, 3677, 3675, 3676], errors=0",
    "marker=eqqty-672cb2a0, locations=[16454, 16455, 16456, 16457], deleted equipment=[3663, 3662, 3660, 3661], errors=0"
  ],
  "evidence": [
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-53d28337-f2fd-47bc-b7f2-748b31ce4cde-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-f091f90f-622e-45f6-8b1e-b41e9b7a0b20-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-10a28a3c-95f1-4762-ac50-33acd23874eb-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-f5d4345c-a860-4ca3-a660-a603e944b7ef-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-004 — inline save error",
      "file": "evidence/TC-EQU-BULK-UI-004 _ inline save error-58f36052-da38-40d2-9cfb-afdf30310130-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-004 - final state",
      "file": "evidence/TC-EQU-BULK-UI-004 - final state-7fb39ab8-cc29-46eb-9482-b3bd404d777e-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-002 — shared provider",
      "file": "evidence/TC-EQU-BULK-UI-002 _ shared provider-182c39cb-eb8a-47c6-8fac-b9fc8944a925-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-002 - final state",
      "file": "evidence/TC-EQU-BULK-UI-002 - final state-2b7840f9-7b83-4ec9-b464-18dd86fb478f-attachment.png"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-b41d6099-99d6-4727-878c-93daccbdc345-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-ca199bb7-73b3-433f-9486-16250aebb11c-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-a57dd8f8-fce8-4c49-aa22-0c913725be9e-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-327376c9-1648-45d4-8352-c4d93b8f5a0f-attachment.json.md"
    },
    {
      "label": "TC-EQU-BULK-UI-005 — reader workspace",
      "file": "evidence/TC-EQU-BULK-UI-005 _ reader workspace-7544bd39-d79d-44a8-b37d-da6501785078-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-005 - final state",
      "file": "evidence/TC-EQU-BULK-UI-005 - final state-93fbe88e-4680-441d-b39a-e6297662b4fe-attachment.png"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-0425d179-cee1-4e6c-852b-ad24ada2c10f-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-77729ffa-e548-42e0-91ce-492405ab01fa-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-c2a7ee3b-1328-41f4-a63f-506c0b492db2-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-1108df75-dcf1-4383-b954-cdf7d4b0c1b1-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-b7561f6c-5dd9-4cc4-a49b-675e1471ac93-attachment.json.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-39dfb716-cf60-46b0-96bd-18cb0e3a115b-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — long name",
      "file": "evidence/TC-EQU-BULK-UI-001 _ long name-a7e33ad1-ef48-4338-87ef-1b3f5ee0b035-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — collapsed selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ collapsed selection-782c7f33-b5c9-40a1-8e67-9c7198a7fc47-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded selection-2f410886-fcc6-46ea-86ea-f8f61e01d5c3-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — expanded scrolled selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ expanded scrolled selection-d102bfca-1265-416a-9343-8521397dc37c-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — reopened selection",
      "file": "evidence/TC-EQU-BULK-UI-001 _ reopened selection-93cdaf47-19ac-41a9-a484-878749ba3c77-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 - final state",
      "file": "evidence/TC-EQU-BULK-UI-001 - final state-1c1481c0-2d5e-48e7-8b64-101ab2b4206b-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — collapsed",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ collapsed-b32eadc6-dc69-49a6-a73b-9427fe828348-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-30649f19-bf68-41b6-9e85-b47075e5107d-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — expanded-scrolled",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ expanded-scrolled-3b70d04e-982f-4fb6-bfee-0cd3a23094e6-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-001 — horizontal bounds — reopened",
      "file": "evidence/TC-EQU-BULK-UI-001 _ horizontal bounds _ reopened-6d190695-4617-4e13-917d-69d4ff755d7a-attachment.txt.md"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-413e83a5-7c97-48f6-ba13-47b4a527e81e-attachment.txt.md"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-46420c76-bd96-4dae-8c36-fd482aeae430-attachment.txt.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-d7f2be18-311a-4b36-a014-cca8424362d0-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-a11d064e-be6d-4065-916d-5445639446e5-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-31e8250b-1694-4b10-bf5a-06ece5f79263-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-bfa84d67-5119-48dd-80ff-adbbf3bbdcf1-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-427b5449-5670-4b80-ab49-b0397dfd4e8a-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-4e292f33-e6d7-478e-bee7-129e9530155d-attachment.json.md"
    },
    {
      "label": "Bulk provider HTTP",
      "file": "evidence/Bulk provider HTTP-1b75e7c4-7d77-4fe0-a192-1dbe66c9edd7-attachment.json.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-2136bf8d-e104-40d6-b234-009fa0f6166c-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-a7195361-71cb-4830-a45e-5aaedac53d4a-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — table headers",
      "file": "evidence/TC-EQU-BULK-UI-003 _ table headers-f5f1d0ab-5aaa-4d41-a586-ddc5b28aac47-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — name DESC before save",
      "file": "evidence/TC-EQU-BULK-UI-003 _ name DESC before save-ac15cc29-4b33-4670-b2e4-4ef2c7cfd460-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — mixed sources",
      "file": "evidence/TC-EQU-BULK-UI-003 _ mixed sources-58fad1ec-0dff-441e-bff3-10423ef48cd6-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — saved selection cleared",
      "file": "evidence/TC-EQU-BULK-UI-003 _ saved selection cleared-3ca21bb4-584d-48c6-b790-0101dd156138-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — grouped queries before and after save",
      "file": "evidence/TC-EQU-BULK-UI-003 _ grouped queries before and after save-f65d679d-be97-4ba0-80f0-dcf08a06731e-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — saved table rows",
      "file": "evidence/TC-EQU-BULK-UI-003 _ saved table rows-0078f5d1-3ba5-4c37-91df-8d9b6f6e9887-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 - final state",
      "file": "evidence/TC-EQU-BULK-UI-003 - final state-79d01b8f-d1ab-40ca-8d6b-784385518d9d-attachment.png"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — provider PUT payload",
      "file": "evidence/TC-EQU-BULK-UI-003 _ provider PUT payload-bfb94265-7953-48fe-85e7-1c07b44eb075-attachment.txt.md"
    },
    {
      "label": "TC-EQU-BULK-UI-003 — provider PUT response",
      "file": "evidence/TC-EQU-BULK-UI-003 _ provider PUT response-67fe0aad-185f-42a7-a9ee-3bad0cfdee85-attachment.txt.md"
    }
  ]
}
```

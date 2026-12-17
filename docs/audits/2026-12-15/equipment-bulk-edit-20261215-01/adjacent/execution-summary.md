# execution-summary

```json
{
  "runId": "equipment-bulk-edit-20261215-01-adjacent",
  "counts": {
    "PASS": 9
  },
  "configurationCounts": {
    "PASS": 33
  },
  "configurationFailures": [],
  "tests": [
    {
      "className": "com.erp.tests.functional.equipment.EquipmentQuantityApiTest",
      "method": "createsExactlyTheRequestedUnits",
      "status": "PASS",
      "durationMs": 4565,
      "testCaseId": "TC-EQU-QTY-API-001",
      "startedAt": "2026-12-15T09:51:41 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentQuantityApiTest",
      "method": "generatesDistinctNumbersAcrossConcurrentBatches",
      "status": "PASS",
      "durationMs": 3673,
      "testCaseId": "TC-EQU-QTY-API-003",
      "startedAt": "2026-12-15T09:51:46 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentQuantityApiTest",
      "method": "rejectsInvalidCountWithoutCreatingEquipment",
      "status": "PASS",
      "durationMs": 2265,
      "testCaseId": "TC-EQU-QTY-API-002",
      "startedAt": "2026-12-15T09:51:49 EET",
      "errorMessage": null,
      "parameters": [
        "\n                zero\n              ",
        "\n                0\n              ",
        "\n                \n              "
      ]
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentQuantityApiTest",
      "method": "rejectsInvalidCountWithoutCreatingEquipment",
      "status": "PASS",
      "durationMs": 2269,
      "testCaseId": "TC-EQU-QTY-API-002",
      "startedAt": "2026-12-15T09:51:52 EET",
      "errorMessage": null,
      "parameters": [
        "\n                negative\n              ",
        "\n                -1\n              ",
        "\n                \n              "
      ]
    },
    {
      "className": "com.erp.tests.functional.equipment.EquipmentQuantityApiTest",
      "method": "rejectsInvalidCountWithoutCreatingEquipment",
      "status": "PASS",
      "durationMs": 2358,
      "testCaseId": "TC-EQU-QTY-API-002",
      "startedAt": "2026-12-15T09:51:54 EET",
      "errorMessage": null,
      "parameters": [
        "\n                serial\n              ",
        "\n                2\n              ",
        "\n                SN-\n              "
      ]
    },
    {
      "className": "com.erp.tests.ui.EquipmentQuantityUiTest",
      "method": "defaultsToOneAndIsDisabledBesideSerialNumber",
      "status": "PASS",
      "durationMs": 2552,
      "testCaseId": "TC-EQU-QTY-UI-001",
      "startedAt": "2026-12-15T09:52:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentQuantityUiTest",
      "method": "enablesCountWithoutSerialAndEnforcesMinimum",
      "status": "PASS",
      "durationMs": 9240,
      "testCaseId": "TC-EQU-QTY-UI-003",
      "startedAt": "2026-12-15T09:52:15 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentQuantityUiTest",
      "method": "savesQuantityAndSerialCardsInTheSameReceipt",
      "status": "PASS",
      "durationMs": 10233,
      "testCaseId": "TC-EQU-QTY-UI-004",
      "startedAt": "2026-12-15T09:52:26 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.ui.EquipmentQuantityUiTest",
      "method": "showsAvailabilityTooltipFromInfoIcon",
      "status": "PASS",
      "durationMs": 3768,
      "testCaseId": "TC-EQU-QTY-UI-002",
      "startedAt": "2026-12-15T09:52:37 EET",
      "errorMessage": null
    }
  ],
  "allureCounts": {
    "passed": 9
  },
  "cleanupReadbacks": [
    "marker=eqqty-4fce0cb6, locations=[16474, 16475, 16476, 16477], deleted equipment=[3687, 3688, 3685, 3686, 3682, 3683, 3684], errors=0",
    "marker=eqqty-fabb785c, locations=[16478, 16479, 16480, 16481], deleted equipment=[3689, 3690, 3691, 3692], errors=0"
  ],
  "evidence": [
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-1285dbef-c933-4e51-ba3a-71bff9f7f638-attachment.txt.md"
    },
    {
      "label": "Equipment quantity cleanup",
      "file": "evidence/Equipment quantity cleanup-d9e92d05-7128-4c6c-8ff8-19f8f86f4048-attachment.txt.md"
    },
    {
      "label": "TC-EQU-QTY-UI-002 — тултіп інфозначка",
      "file": "evidence/TC-EQU-QTY-UI-002 _ тултіп інфозначка-3d2f6c34-2b2f-4a44-bcf0-ba4260ef3314-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-002 - final state",
      "file": "evidence/TC-EQU-QTY-UI-002 - final state-dbd3891b-857c-4033-ada2-c48716e5e58b-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-001 — початковий стан форми",
      "file": "evidence/TC-EQU-QTY-UI-001 _ початковий стан форми-67dc6df4-6f2c-4946-9937-8bb3a3973130-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-001 - final state",
      "file": "evidence/TC-EQU-QTY-UI-001 - final state-56345784-b4f8-4222-b43d-7386cecd2928-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-003 — кількість 0",
      "file": "evidence/TC-EQU-QTY-UI-003 _ кількість 0-a5fa3f03-1f2c-4587-ab87-a206af3654e8-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-003 — кількість -1",
      "file": "evidence/TC-EQU-QTY-UI-003 _ кількість -1-ed42c168-0eaa-4011-aec2-0d286d13beb8-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-003 - final state",
      "file": "evidence/TC-EQU-QTY-UI-003 - final state-a399bf64-c6ed-4d4e-8b36-5983917f2a17-attachment.png"
    },
    {
      "label": "Client HTTP intervals",
      "file": "evidence/Client HTTP intervals-71de69d9-411d-43d2-846b-ff5f42879067-attachment.txt.md"
    },
    {
      "label": "TC-EQU-QTY-UI-004 — заблокований інвентарний номер і тултіп",
      "file": "evidence/TC-EQU-QTY-UI-004 _ заблокований інвентарний номер і тултіп-c2586dfc-19cf-4c62-ad05-a00a1fd5e458-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-004 — три копії та одна серійна одиниця",
      "file": "evidence/TC-EQU-QTY-UI-004 _ три копії та одна серійна одиниця-52345630-b78d-4a0e-97f7-66ae95979f79-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-004 — журнал після створення",
      "file": "evidence/TC-EQU-QTY-UI-004 _ журнал після створення-60fb1960-7aa5-406a-afba-add0f9b6755c-attachment.png"
    },
    {
      "label": "TC-EQU-QTY-UI-004 - final state",
      "file": "evidence/TC-EQU-QTY-UI-004 - final state-b69cd45e-8757-40ed-8bdb-92fb81c4f1a9-attachment.png"
    }
  ]
}
```

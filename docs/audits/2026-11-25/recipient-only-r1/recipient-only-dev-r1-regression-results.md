# recipient-only-dev-r1-regression-results

```json
{
  "importPayload": {
    "remoteRunId": "recipient-only-dev-r1-regression",
    "environment": "dev",
    "suite": "location-region-archive",
    "runName": "Регіони та архівування локацій — dev — recipient-only-dev-r1 — суміжна регресія локацій",
    "results": [
      {
        "testCaseId": "TC-STR-006",
        "status": "PASS",
        "durationMs": 5487,
        "executedAt": "2026-11-25T16:01:44",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-STR-007",
        "status": "PASS",
        "durationMs": 2590,
        "executedAt": "2026-11-25T16:01:50",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-STR-008",
        "status": "PASS",
        "durationMs": 2180,
        "executedAt": "2026-11-25T16:01:53",
        "errorMessage": null
      }
    ]
  },
  "instances": [
    {
      "testId": "TC-LRA-API-001",
      "method": "allRolesAreDeduplicatedAndPaginated",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-002",
      "method": "unenrollAllIsPersistedAuditedAndNotRestored",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-003",
      "method": "explicitAndDefaultKeepPreserveArchivedMemberships",
      "status": "PASS",
      "params": [
        "\n                KEEP_ALL\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-003",
      "method": "explicitAndDefaultKeepPreserveArchivedMemberships",
      "status": "PASS",
      "params": [
        ""
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-004",
      "method": "activeChildBlocksArchiveWithoutChangingRegions",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-005",
      "method": "stockBlocksArchiveWithoutChangingRegions",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-006",
      "method": "readerCanReadButCannotArchiveOrUnenroll",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-007",
      "method": "noRegionsArchivesNormally",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-008",
      "method": "concurrentArchivesDoNotLoseUnrelatedMemberships",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-001",
      "method": "cardShowsMergedRolesModeAndNavigableRegion",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-002",
      "method": "emptyAndArchivedCardsKeepRegionSection",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-003",
      "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
      "status": "PASS",
      "params": [
        "\n                card\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-003",
      "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
      "status": "PASS",
      "params": [
        "\n                list\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-003",
      "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
      "status": "PASS",
      "params": [
        "\n                hierarchy\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-003",
      "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
      "status": "PASS",
      "params": [
        "\n                fly\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-003",
      "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
      "status": "PASS",
      "params": [
        "\n                crew\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-004",
      "method": "bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks",
      "status": "PASS",
      "params": [
        "\n                KEEP_ALL\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-004",
      "method": "bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks",
      "status": "PASS",
      "params": [
        "\n                UNENROLL_ALL\n              "
      ],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-005",
      "method": "archiveDialogUsesAgreedQuestionAndActionLabels",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-006",
      "method": "readerSeesRegionsWithoutMutationActions",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-009",
      "method": "recipientOnlyRegionsAreListedBeforeAndAfterArchive",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-UI-007",
      "method": "recipientOnlyRegionIsVisibleInCard",
      "status": "PASS",
      "params": [],
      "message": ""
    }
  ],
  "configurationFailures": []
}
```

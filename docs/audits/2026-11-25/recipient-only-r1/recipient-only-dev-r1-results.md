# recipient-only-dev-r1-results

```json
{
  "importPayload": {
    "remoteRunId": "recipient-only-dev-r1",
    "environment": "dev",
    "suite": "location-region-archive",
    "runName": "Регіони та архівування локацій — dev — recipient-only-dev-r1",
    "results": [
      {
        "testCaseId": "TC-LRA-API-001",
        "status": "PASS",
        "durationMs": 10120,
        "executedAt": "2026-11-25T15:53:56",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-002",
        "status": "PASS",
        "durationMs": 12598,
        "executedAt": "2026-11-25T15:56:55",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-003",
        "status": "PASS",
        "durationMs": 15554,
        "executedAt": "2026-11-25T15:54:30",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-004",
        "status": "PASS",
        "durationMs": 37245,
        "executedAt": "2026-11-25T15:53:08",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-005",
        "status": "PASS",
        "durationMs": 15621,
        "executedAt": "2026-11-25T15:56:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-006",
        "status": "PASS",
        "durationMs": 39530,
        "executedAt": "2026-11-25T15:54:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-007",
        "status": "PASS",
        "durationMs": 2248,
        "executedAt": "2026-11-25T15:54:55",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-008",
        "status": "PASS",
        "durationMs": 9121,
        "executedAt": "2026-11-25T15:54:14",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-001",
        "status": "PASS",
        "durationMs": 12178,
        "executedAt": "2026-11-25T15:58:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-002",
        "status": "PASS",
        "durationMs": 9255,
        "executedAt": "2026-11-25T15:58:48",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-003",
        "status": "PASS",
        "durationMs": 55150,
        "executedAt": "2026-11-25T15:59:05",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-004",
        "status": "PASS",
        "durationMs": 32109,
        "executedAt": "2026-11-25T15:57:37",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-005",
        "status": "PASS",
        "durationMs": 14382,
        "executedAt": "2026-11-25T15:57:16",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-006",
        "status": "PASS",
        "durationMs": 25511,
        "executedAt": "2026-11-25T16:00:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-009",
        "status": "PASS",
        "durationMs": 38811,
        "executedAt": "2026-11-25T15:55:46",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-007",
        "status": "PASS",
        "durationMs": 23598,
        "executedAt": "2026-11-25T16:01:09",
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

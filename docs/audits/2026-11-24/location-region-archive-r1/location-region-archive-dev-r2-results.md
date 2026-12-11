# location-region-archive-dev-r2-results

```json
{
  "importPayload": {
    "remoteRunId": "location-region-archive-dev-r2",
    "environment": "dev",
    "suite": "location-region-archive",
    "runName": "Регіони та архівування локацій — dev — location-region-archive-dev-r2",
    "results": [
      {
        "testCaseId": "TC-LRA-API-006",
        "status": "PASS",
        "durationMs": 44309,
        "executedAt": "2026-11-24T16:27:26",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-001",
        "status": "PASS",
        "durationMs": 8177,
        "executedAt": "2026-11-24T16:28:24",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-002",
        "status": "PASS",
        "durationMs": 7909,
        "executedAt": "2026-11-24T16:28:39",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-006",
        "status": "PASS",
        "durationMs": 20289,
        "executedAt": "2026-11-24T16:28:52",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-009",
        "status": "FAIL",
        "durationMs": 1543,
        "executedAt": "2026-11-24T16:28:19",
        "errorMessage": "Expecting actual:\n  []\nto contain exactly in any order:\n  [155L, 156L]\nbut could not find the following elements:\n  [155L, 156L]"
      },
      {
        "testCaseId": "TC-LRA-UI-007",
        "status": "FAIL",
        "durationMs": 7974,
        "executedAt": "2026-11-24T16:29:20",
        "errorMessage": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-164-link\\\"]\")\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\""
      }
    ]
  },
  "instances": [
    {
      "testId": "TC-LRA-API-006",
      "method": "readerCanReadButCannotArchiveOrUnenroll",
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
      "testId": "TC-LRA-UI-006",
      "method": "readerSeesRegionsWithoutMutationActions",
      "status": "PASS",
      "params": [],
      "message": ""
    },
    {
      "testId": "TC-LRA-API-009",
      "method": "recipientOnlyRegionsAreListedBeforeAndAfterArchive",
      "status": "FAIL",
      "params": [],
      "message": "Expecting actual:\n  []\nto contain exactly in any order:\n  [155L, 156L]\nbut could not find the following elements:\n  [155L, 156L]"
    },
    {
      "testId": "TC-LRA-UI-007",
      "method": "recipientOnlyRegionIsVisibleInCard",
      "status": "FAIL",
      "params": [],
      "message": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-164-link\\\"]\")\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\""
    }
  ],
  "configurationFailures": []
}
```

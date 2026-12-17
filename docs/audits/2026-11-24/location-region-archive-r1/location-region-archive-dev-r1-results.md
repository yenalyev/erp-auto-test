# location-region-archive-dev-r1-results

```json
{
  "importPayload": {
    "remoteRunId": "location-region-archive-dev-r1",
    "environment": "dev",
    "suite": "location-region-archive",
    "runName": "Регіони та архівування локацій — dev — location-region-archive-dev-r1",
    "results": [
      {
        "testCaseId": "TC-LRA-API-001",
        "status": "PASS",
        "durationMs": 8081,
        "executedAt": "2026-11-24T16:15:08",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-002",
        "status": "PASS",
        "durationMs": 8294,
        "executedAt": "2026-11-24T16:16:35",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-003",
        "status": "PASS",
        "durationMs": 12767,
        "executedAt": "2026-11-24T16:15:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-004",
        "status": "PASS",
        "durationMs": 33068,
        "executedAt": "2026-11-24T16:14:27",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-005",
        "status": "PASS",
        "durationMs": 10883,
        "executedAt": "2026-11-24T16:16:17",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-006",
        "status": "FAIL",
        "durationMs": 15651,
        "executedAt": "2026-11-24T16:15:56",
        "errorMessage": "expected: 200\n but was: 403"
      },
      {
        "testCaseId": "TC-LRA-API-007",
        "status": "PASS",
        "durationMs": 1889,
        "executedAt": "2026-11-24T16:15:54",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-API-008",
        "status": "PASS",
        "durationMs": 7878,
        "executedAt": "2026-11-24T16:15:22",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-001",
        "status": "FAIL",
        "durationMs": 11372,
        "executedAt": "2026-11-24T16:17:41",
        "errorMessage": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-136-link\\\"]\")))"
      },
      {
        "testCaseId": "TC-LRA-UI-002",
        "status": "FAIL",
        "durationMs": 13190,
        "executedAt": "2026-11-24T16:17:59",
        "errorMessage": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-139-link\\\"]\")))"
      },
      {
        "testCaseId": "TC-LRA-UI-003",
        "status": "PASS",
        "durationMs": 46140,
        "executedAt": "2026-11-24T16:18:18",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-004",
        "status": "PASS",
        "durationMs": 24255,
        "executedAt": "2026-11-24T16:17:06",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-LRA-UI-005",
        "status": "FAIL",
        "durationMs": 11878,
        "executedAt": "2026-11-24T16:16:49",
        "errorMessage": "Locator expected to contain text: Локація входить до регіонів. Прибрати її з них?\nReceived: Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-archive-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1b_\" data-state=\"open\" aria-labelledby=\"radix-_r_1c_\" aria-describedby=\"radix-_r_1d_\" data-testid=\"storage-archive-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full max-w-lg translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 d…>…</div>\n      - unexpected value \"Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\""
      },
      {
        "testCaseId": "TC-LRA-UI-006",
        "status": "FAIL",
        "durationMs": 45914,
        "executedAt": "2026-11-24T16:19:34",
        "errorMessage": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\") to be visible"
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
      "status": "FAIL",
      "params": [],
      "message": "expected: 200\n but was: 403"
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
      "status": "FAIL",
      "params": [],
      "message": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-136-link\\\"]\")))"
    },
    {
      "testId": "TC-LRA-UI-002",
      "method": "emptyAndArchivedCardsKeepRegionSection",
      "status": "FAIL",
      "params": [],
      "message": "Locator expected to contain text: Учасник\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"tr\").filter(new Locator.FilterOptions().setHas(locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\").locator(\"internal:attr=[data-testid=\\\"storage-regions-row-139-link\\\"]\")))"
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
      "status": "FAIL",
      "params": [],
      "message": "Locator expected to contain text: Локація входить до регіонів. Прибрати її з них?\nReceived: Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"storage-archive-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1b_\" data-state=\"open\" aria-labelledby=\"radix-_r_1c_\" aria-describedby=\"radix-_r_1d_\" data-testid=\"storage-archive-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full max-w-lg translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 d…>…</div>\n      - unexpected value \"Архівувати локацію?Локація стане неактивною. Оберіть, що зробити з її регіонами.🏢ra-target--loc_1795529810789_T1ВласнийЛокаціяРегіони (2)🏠ra-region--loc_1795529811364_T1УчасникЛокація🏠ra-region--loc_1795529811623_T1УчасникЗалишити в регіонахЛокація лишиться учасником і локацією своїх регіонів. Виключити з усіх регіонівЛокацію буде видалено з учасників і локацій усіх регіонів. СкасуватиАрхівуватиClose\""
    },
    {
      "testId": "TC-LRA-UI-006",
      "method": "readerSeesRegionsWithoutMutationActions",
      "status": "FAIL",
      "params": [],
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-17224005561628498091\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"storage-regions-card\\\"]\") to be visible"
    }
  ],
  "configurationFailures": []
}
```

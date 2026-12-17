# transport-requests-dev-r2 — фактичні результати

```json
{
  "run": "transport-requests-dev-r2",
  "summary": {
    "ignored": "0",
    "total": "17",
    "passed": "12",
    "failed": "5",
    "skipped": "0"
  },
  "tests": [
    {
      "method": "declineReasonVisibleAndCancellationRequiresConfirmation",
      "status": "FAIL",
      "durationMs": 32856,
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))"
    },
    {
      "method": "internalAddressLockedAndExternalAddressReused",
      "status": "PASS",
      "durationMs": 10333,
      "error": ""
    },
    {
      "method": "managerGroupsDetailsAndTabletLayout",
      "status": "FAIL",
      "durationMs": 32346,
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))"
    },
    {
      "method": "missingFieldsAreHighlightedWithoutSubmitting",
      "status": "FAIL",
      "durationMs": 9091,
      "error": "Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\""
    },
    {
      "method": "palletWeightManualOverrideResetAndSave",
      "status": "PASS",
      "durationMs": 7964,
      "error": ""
    },
    {
      "method": "staleManagerDecisionOffersUpdatedRequest",
      "status": "FAIL",
      "durationMs": 32125,
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))"
    },
    {
      "method": "typedPlacesAndCargoSubmitAndDatesUseDayFirst",
      "status": "PASS",
      "durationMs": 7292,
      "error": ""
    },
    {
      "method": "addressesAndResourceChangesDoNotRewriteSubmittedSnapshot",
      "status": "PASS",
      "durationMs": 6587,
      "error": ""
    },
    {
      "method": "calculatedWeightPersistsWithoutInventoryEffects",
      "status": "PASS",
      "durationMs": 5448,
      "error": ""
    },
    {
      "method": "concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "status": "PASS",
      "durationMs": 6348,
      "error": ""
    },
    {
      "method": "concurrentEditAndDecisionHaveOneWinner",
      "status": "PASS",
      "durationMs": 3031,
      "error": ""
    },
    {
      "method": "managerFiltersCountersGroupingAndCargoOptions",
      "status": "PASS",
      "durationMs": 4303,
      "error": ""
    },
    {
      "method": "manualWeightSurvivesPiecesChangeAndResetRecalculates",
      "status": "PASS",
      "durationMs": 3796,
      "error": ""
    },
    {
      "method": "requiredFieldsAndInvalidCargoAreRejected",
      "status": "FAIL",
      "durationMs": 7527,
      "error": "[Required fields and invalid cargo] \nExpecting empty but was: [\"loadingDate -> HTTP 200\", \"loadingTime -> HTTP 200\"]"
    },
    {
      "method": "rolesLifecycleAndDeclineReasonAreEnforced",
      "status": "PASS",
      "durationMs": 38266,
      "error": ""
    },
    {
      "method": "staleDecisionsCannotOverwriteEditedRequest",
      "status": "PASS",
      "durationMs": 4341,
      "error": ""
    },
    {
      "method": "typedPlacesMixedCargoAndDimensionsPersist",
      "status": "PASS",
      "durationMs": 975,
      "error": ""
    }
  ],
  "configuration": [
    {
      "method": "arrangeTransportUi",
      "status": "PASS",
      "durationMs": 7062,
      "error": ""
    },
    {
      "method": "cleanupTransportUi",
      "status": "PASS",
      "durationMs": 18707,
      "error": ""
    },
    {
      "method": "arrangeTransport",
      "status": "PASS",
      "durationMs": 26203,
      "error": ""
    },
    {
      "method": "cleanupTransport",
      "status": "PASS",
      "durationMs": 39722,
      "error": ""
    }
  ],
  "allure": [
    {
      "case": "TC-TR-API-003",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-004",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-010",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-007",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-003",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-009",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-004",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-008",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-006",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-001",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-005",
      "status": "broken",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n"
    },
    {
      "case": "TC-TR-API-005",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-007",
      "status": "broken",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n"
    },
    {
      "case": "TC-TR-UI-006",
      "status": "broken",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18145429957754521763\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.OPTION).filter(new Locator.FilterOptions().setHasText(\"transport-a40c4807-1-from-loc_1797506892391_T1\"))\n"
    },
    {
      "case": "TC-TR-UI-001",
      "status": "failed",
      "message": "Locator expected to have attribute 'aria-invalid': true\nReceived: null\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-form-date\\\"]\")\n    9 × locator resolved to <button type=\"button\" data-slot=\"button\" data-size=\"default\" data-state=\"closed\" aria-expanded=\"false\" data-variant=\"outline\" aria-haspopup=\"dialog\" aria-controls=\"radix-_r_1d_\" data-testid=\"logistics-form-date\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>\n      - unexpected value \"null\""
    },
    {
      "case": "TC-TR-API-002",
      "status": "failed",
      "message": "[Required fields and invalid cargo] \r\nExpecting empty but was: [\"loadingDate -> HTTP 200\", \"loadingTime -> HTTP 200\"]"
    },
    {
      "case": "TC-TR-UI-002",
      "status": "passed",
      "message": ""
    }
  ],
  "fixtures": [
    {
      "name": "Fixture identifiers",
      "content": "{resource=18710, locations=[18445, 18446, 18447, 18448], marker=transport-d845bb5a-3}"
    },
    {
      "name": "Fixture identifiers",
      "content": "{resource=18711, locations=[18491, 18492, 18493, 18494], marker=transport-a40c4807-1}"
    }
  ],
  "businessEvidence": [
    {
      "case": "TC-TR-API-003",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":14,\"number\":\"ТР-0014\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":15,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:36.366790152Z\"}"
    },
    {
      "case": "TC-TR-API-003",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":15,\"number\":\"ТР-0015\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":16,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":500.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":250.00000,\"weightManual\":true,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":500.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:37.203080650Z\"}"
    },
    {
      "case": "TC-TR-API-010",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":12,\"number\":\"ТР-0012\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-21\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":13,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":4100.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":2,\"lengthCm\":120,\"widthCm\":110,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":600.00000,\"weightManual\":true,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":4100.00000,\"pallets\":6,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:32.053910373Z\"}"
    },
    {
      "case": "TC-TR-API-010",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":13,\"number\":\"ТР-0013\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":14,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":4100.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":2,\"lengthCm\":120,\"widthCm\":110,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":600.00000,\"weightManual\":true,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":4100.00000,\"pallets\":6,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:32.839307142Z\"}"
    },
    {
      "case": "TC-TR-API-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":22,\"number\":\"ТР-0022\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":25,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:27:26.047688215Z\"}"
    },
    {
      "case": "TC-TR-API-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":23,\"number\":\"ТР-0023\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":26,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:27:26.715233232Z\"}"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":8,\"number\":\"ТР-0008\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":9,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:24.977188862Z\"}"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":9,\"number\":\"ТР-0009\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":10,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:25.035636958Z\"}"
    },
    {
      "case": "TC-TR-API-004",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo[0].dims\",\"messages\":[\"Для довгомірного вантажу вказують лише ширину й висоту\"]}]}"
    },
    {
      "case": "TC-TR-API-004",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":24,\"number\":\"ТР-0024\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":null,\"from\":{\"name\":\"transport-d845bb5a-3 typed A\",\"address\":\"Адреса А\",\"addressId\":null},\"toStorageId\":null,\"to\":{\"name\":\"transport-d845bb5a-3 typed B\",\"address\":\"Адреса Б\",\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":28,\"position\":1,\"cargoType\":\"OTHER\",\"name\":\"transport-d845bb5a-3\",\"resourceId\":null,\"weightKg\":15.5,\"pallets\":null,\"lengthM\":null,\"volumeM3\":null,\"dims\":{\"lengthCm\":10,\"widthCm\":20,\"heightCm\":30}},{\"id\":29,\"position\":2,\"cargoType\":\"LONG\",\"name\":\"Труби\",\"resourceId\":null,\"weightKg\":100,\"pallets\":null,\"lengthM\":6,\"volumeM3\":null,\"dims\":{\"lengthCm\":null,\"widthCm\":20,\"heightCm\":30}},{\"id\":30,\"position\":3,\"cargoType\":\"BULK\",\"name\":\"Пісок\",\"resourceId\":null,\"weightKg\":200,\"pallets\":null,\"lengthM\":null,\"volumeM3\":2,\"dims\":null},{\"id\":31,\"position\":4,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":915.50000,\"pallets\":2,\"volumeM3\":2,\"maxLengthM\":6},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:27:30.230769934Z\"}"
    },
    {
      "case": "TC-TR-API-008",
      "name": "Concurrent HTTP intervals",
      "content": "[Attempt[start=474972598244700, end=474973051331200, status=409, body={\"errors\":[{\"field\":null,\"messages\":[\"Дані змінив інший користувач. Оновіть сторінку та повторіть дію\"]}]}], Attempt[start=474972598216400, end=474972995196200, status=200, body={\"id\":11,\"number\":\"ТР-0011\",\"status\":\"IN_WORK\",\"version\":1,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":12,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":\"vector\",\"decidedAt\":\"2026-12-17T11:26:30.793395991Z\",\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:29.980885Z\"}]]"
    },
    {
      "case": "TC-TR-API-008",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":10,\"number\":\"ТР-0010\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":11,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:29.082169862Z\"}"
    },
    {
      "case": "TC-TR-API-008",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":11,\"number\":\"ТР-0011\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":12,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:29.980885099Z\"}"
    },
    {
      "case": "TC-TR-API-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":18,\"number\":\"ТР-0018\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":21,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-permission-f322d416b1ba\",\"createdAt\":\"2026-12-17T11:27:14.205339524Z\"}"
    },
    {
      "case": "TC-TR-API-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":19,\"number\":\"ТР-0019\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":22,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-permission-f322d416b1ba\",\"createdAt\":\"2026-12-17T11:27:17.749820694Z\"}"
    },
    {
      "case": "TC-TR-API-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":20,\"number\":\"ТР-0020\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":23,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-permission-f322d416b1ba\",\"createdAt\":\"2026-12-17T11:27:20.732245843Z\"}"
    },
    {
      "case": "TC-TR-API-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":21,\"number\":\"ТР-0021\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":24,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"autotest-permission-f322d416b1ba\",\"createdAt\":\"2026-12-17T11:27:23.843274427Z\"}"
    },
    {
      "case": "TC-TR-API-001",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":7,\"number\":\"ТР-0007\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":8,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:19.576426911Z\"}"
    },
    {
      "case": "TC-TR-UI-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":27,\"number\":\"ТР-0027\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18491,\"from\":{\"name\":\"transport-a40c4807-1-from-loc_1797506892391_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18492,\"to\":{\"name\":\"transport-a40c4807-1-to-loc_1797506892822_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":34,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-a40c4807-1_1797506894302_T1\",\"resourceId\":18711,\"weightKg\":4100.00000,\"pallets\":[{\"count\":4,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":2,\"lengthCm\":120,\"widthCm\":110,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":600.00000,\"weightManual\":true,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":4100.00000,\"pallets\":6,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-a40c4807-1\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:29:03.684505507Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":3,\"number\":\"ТР-0003\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":4,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:10.688068Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":3,\"number\":\"ТР-0003\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":4,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:10.688068Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":3,\"number\":\"ТР-0003\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":4,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:10.688067822Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":3,\"number\":\"ТР-0003\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":4,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:10.688068Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":4,\"number\":\"ТР-0004\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":5,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:11.556823425Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":4,\"number\":\"ТР-0004\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":5,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:11.556823Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":5,\"number\":\"ТР-0005\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":6,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:12.669340780Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":5,\"number\":\"ТР-0005\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18448,\"from\":{\"name\":\"transport-d845bb5a-3-external-loc_1797506759998_T1\",\"address\":\"transport-d845bb5a-3 Address 1\",\"addressId\":1},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":6,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:12.669341Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":6,\"number\":\"ТР-0006\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":7,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:16.335941933Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":6,\"number\":\"ТР-0006\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":7,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:16.335942Z\"}"
    },
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":25,\"number\":\"ТР-0025\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18491,\"from\":{\"name\":\"transport-a40c4807-1-from-loc_1797506892391_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18492,\"to\":{\"name\":\"transport-a40c4807-1-to-loc_1797506892822_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":32,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-a40c4807-1_1797506894302_T1\",\"resourceId\":18711,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-a40c4807-1\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:28:18.247559054Z\"}"
    },
    {
      "case": "TC-TR-UI-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":29,\"number\":\"ТР-0029\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18491,\"from\":{\"name\":\"transport-a40c4807-1-from-loc_1797506892391_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18492,\"to\":{\"name\":\"transport-a40c4807-1-to-loc_1797506892822_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":36,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-a40c4807-1_1797506894302_T1\",\"resourceId\":18711,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-a40c4807-1\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:29:56.556983230Z\"}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"from\",\"messages\":[\"Вкажіть місце: оберіть локацію або впишіть назву\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"to\",\"messages\":[\"Вкажіть місце: оберіть локацію або впишіть назву\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":16,\"number\":\"ТР-0016\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":null,\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":19,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:43.173618706Z\"}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":17,\"number\":\"ТР-0017\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18445,\"from\":{\"name\":\"transport-d845bb5a-3-from-loc_1797506755289_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18446,\"to\":{\"name\":\"transport-d845bb5a-3-to-loc_1797506759122_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":null,\"cargo\":[{\"id\":20,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-d845bb5a-3_1797506761531_T1\",\"resourceId\":18710,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-d845bb5a-3\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:26:43.986175526Z\"}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo\",\"messages\":[\"Додайте щонайменше один вантаж\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo\",\"messages\":[\"Додайте щонайменше один вантаж\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo[0].weightKg\",\"messages\":[\"Вкажіть вагу вантажу в кг\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo[0].lengthM\",\"messages\":[\"Вкажіть довжину довгомірного вантажу в метрах\"]}]}"
    },
    {
      "case": "TC-TR-API-002",
      "name": "LOGISTICS_CREATE HTTP 400",
      "content": "{\"errors\":[{\"field\":\"cargo[0].volumeM3\",\"messages\":[\"Вкажіть об'єм вантажу в м³\"]}]}"
    }
  ],
  "cleanupReadback": [
    {
      "name": "Cleanup request 3",
      "content": "{id=3, number=ТР-0003, status=CANCELLED, version=2, fromStorageId=18448, from={name=transport-d845bb5a-3-external-loc_1797506759998_T1, address=transport-d845bb5a-3 Address 1, addressId=1}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=4, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:31.947772Z, createdBy=vector, createdAt=2026-12-17T11:26:10.688068Z}"
    },
    {
      "name": "Cleanup request 4",
      "content": "{id=4, number=ТР-0004, status=CANCELLED, version=2, fromStorageId=18448, from={name=transport-d845bb5a-3-external-loc_1797506759998_T1, address=transport-d845bb5a-3 Address 1, addressId=1}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=5, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:33.299621Z, createdBy=vector, createdAt=2026-12-17T11:26:11.556823Z}"
    },
    {
      "name": "Cleanup request 5",
      "content": "{id=5, number=ТР-0005, status=CANCELLED, version=2, fromStorageId=18448, from={name=transport-d845bb5a-3-external-loc_1797506759998_T1, address=transport-d845bb5a-3 Address 1, addressId=1}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=6, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:34.451268Z, createdBy=vector, createdAt=2026-12-17T11:26:12.669341Z}"
    },
    {
      "name": "Cleanup request 6",
      "content": "{id=6, number=ТР-0006, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=7, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:36.172642Z, createdBy=vector, createdAt=2026-12-17T11:26:16.335942Z}"
    },
    {
      "name": "Cleanup request 7",
      "content": "{id=7, number=ТР-0007, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=8, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:37.544199Z, createdBy=vector, createdAt=2026-12-17T11:26:19.576427Z}"
    },
    {
      "name": "Cleanup request 8",
      "content": "{id=8, number=ТР-0008, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=9, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:38.721168Z, createdBy=vector, createdAt=2026-12-17T11:26:24.977189Z}"
    },
    {
      "name": "Cleanup request 9",
      "content": "{id=9, number=ТР-0009, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=10, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:39.852678Z, createdBy=vector, createdAt=2026-12-17T11:26:25.035637Z}"
    },
    {
      "name": "Cleanup request 10",
      "content": "{id=10, number=ТР-0010, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=11, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:41.561691Z, createdBy=vector, createdAt=2026-12-17T11:26:29.082170Z}"
    },
    {
      "name": "Cleanup request 11",
      "content": "{id=11, number=ТР-0011, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=12, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:42.253764Z, createdBy=vector, createdAt=2026-12-17T11:26:29.980885Z}"
    },
    {
      "name": "Cleanup request 12",
      "content": "{id=12, number=ТР-0012, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-21, loadingTime=10:30:00, cargo=[{id=13, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=4100.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=2, lengthCm=120, widthCm=110, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=600.0, weightManual=true, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=4100.0, pallets=6, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:43.715887Z, createdBy=vector, createdAt=2026-12-17T11:26:32.053910Z}"
    },
    {
      "name": "Cleanup request 13",
      "content": "{id=13, number=ТР-0013, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=14, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=4100.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=2, lengthCm=120, widthCm=110, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=600.0, weightManual=true, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=4100.0, pallets=6, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:45.236661Z, createdBy=vector, createdAt=2026-12-17T11:26:32.839307Z}"
    },
    {
      "name": "Cleanup request 14",
      "content": "{id=14, number=ТР-0014, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=15, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:46.864372Z, createdBy=vector, createdAt=2026-12-17T11:26:36.366790Z}"
    },
    {
      "name": "Cleanup request 15",
      "content": "{id=15, number=ТР-0015, status=CANCELLED, version=4, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=18, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=800.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=800, unitWeightKg=0.5, palletWeightKg=400.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=800.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:48.254341Z, createdBy=vector, createdAt=2026-12-17T11:26:37.203081Z}"
    },
    {
      "name": "Cleanup request 16",
      "content": "{id=16, number=ТР-0016, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=null, loadingTime=10:30:00, cargo=[{id=19, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:50.096579Z, createdBy=vector, createdAt=2026-12-17T11:26:43.173619Z}"
    },
    {
      "name": "Cleanup request 17",
      "content": "{id=17, number=ТР-0017, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=null, cargo=[{id=20, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:51.286557Z, createdBy=vector, createdAt=2026-12-17T11:26:43.986176Z}"
    },
    {
      "name": "Cleanup request 18",
      "content": "{id=18, number=ТР-0018, status=DECLINED, version=1, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=21, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=transport-d845bb5a-3 reason, decidedBy=autotest-permission-7ad3aa8a3b7c, decidedAt=2026-12-17T11:27:16.724885Z, createdBy=autotest-permission-f322d416b1ba, createdAt=2026-12-17T11:27:14.205340Z}"
    },
    {
      "name": "Cleanup request 19",
      "content": "{id=19, number=ТР-0019, status=DONE, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=22, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=autotest-permission-7ad3aa8a3b7c, decidedAt=2026-12-17T11:27:19.391533Z, createdBy=autotest-permission-f322d416b1ba, createdAt=2026-12-17T11:27:17.749821Z}"
    },
    {
      "name": "Cleanup request 20",
      "content": "{id=20, number=ТР-0020, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=23, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=autotest-permission-7ad3aa8a3b7c, decidedAt=2026-12-17T11:27:22.695468Z, createdBy=autotest-permission-f322d416b1ba, createdAt=2026-12-17T11:27:20.732246Z}"
    },
    {
      "name": "Cleanup request 21",
      "content": "{id=21, number=ТР-0021, status=CANCELLED, version=1, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=24, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=null, decidedAt=null, createdBy=autotest-permission-f322d416b1ba, createdAt=2026-12-17T11:27:23.843274Z}"
    },
    {
      "name": "Cleanup request 22",
      "content": "{id=22, number=ТР-0022, status=CANCELLED, version=2, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=25, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:53.573005Z, createdBy=vector, createdAt=2026-12-17T11:27:26.047688Z}"
    },
    {
      "name": "Cleanup request 23",
      "content": "{id=23, number=ТР-0023, status=CANCELLED, version=3, fromStorageId=18445, from={name=transport-d845bb5a-3-from-loc_1797506755289_T1, address=null, addressId=null}, toStorageId=18446, to={name=transport-d845bb5a-3-to-loc_1797506759122_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=27, position=1, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-d845bb5a-3 edited, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:55.506469Z, createdBy=vector, createdAt=2026-12-17T11:27:26.715233Z}"
    },
    {
      "name": "Cleanup request 24",
      "content": "{id=24, number=ТР-0024, status=CANCELLED, version=2, fromStorageId=null, from={name=transport-d845bb5a-3 typed A, address=Адреса А, addressId=null}, toStorageId=null, to={name=transport-d845bb5a-3 typed B, address=Адреса Б, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=28, position=1, cargoType=OTHER, name=transport-d845bb5a-3, resourceId=null, weightKg=15.5, pallets=null, lengthM=null, volumeM3=null, dims={lengthCm=10, widthCm=20, heightCm=30}}, {id=29, position=2, cargoType=LONG, name=Труби, resourceId=null, weightKg=100.0, pallets=null, lengthM=6, volumeM3=null, dims={lengthCm=null, widthCm=20, heightCm=30}}, {id=30, position=3, cargoType=BULK, name=Пісок, resourceId=null, weightKg=200.0, pallets=null, lengthM=null, volumeM3=2, dims=null}, {id=31, position=4, cargoType=PALLET, name=transport-d845bb5a-3_1797506761531_T1, resourceId=18710, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=915.5, pallets=2, volumeM3=2, maxLengthM=6}, comment=transport-d845bb5a-3, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:27:56.957482Z, createdBy=vector, createdAt=2026-12-17T11:27:30.230770Z}"
    },
    {
      "name": "Cleanup resource 18710",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18445",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18446",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18447",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18448",
      "content": "active=false"
    },
    {
      "name": "Cleanup request 25",
      "content": "{id=25, number=ТР-0025, status=CANCELLED, version=2, fromStorageId=18491, from={name=transport-a40c4807-1-from-loc_1797506892391_T1, address=null, addressId=null}, toStorageId=18492, to={name=transport-a40c4807-1-to-loc_1797506892822_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=32, position=1, cargoType=PALLET, name=transport-a40c4807-1_1797506894302_T1, resourceId=18711, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-a40c4807-1, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:38.411183Z, createdBy=vector, createdAt=2026-12-17T11:28:18.247559Z}"
    },
    {
      "name": "Cleanup request 26",
      "content": "{id=26, number=ТР-0026, status=CANCELLED, version=2, fromStorageId=18494, from={name=transport-a40c4807-1-external-loc_1797506893374_T1, address=transport-a40c4807-1 external address, addressId=2}, toStorageId=18492, to={name=transport-a40c4807-1-to-loc_1797506892822_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=33, position=1, cargoType=PALLET, name=transport-a40c4807-1_1797506894302_T1, resourceId=18711, weightKg=300.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=300.0, pallets=1, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:40.239806Z, createdBy=vector, createdAt=2026-12-17T11:28:57.057580Z}"
    },
    {
      "name": "Cleanup request 27",
      "content": "{id=27, number=ТР-0027, status=CANCELLED, version=2, fromStorageId=18491, from={name=transport-a40c4807-1-from-loc_1797506892391_T1, address=null, addressId=null}, toStorageId=18492, to={name=transport-a40c4807-1-to-loc_1797506892822_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=34, position=1, cargoType=PALLET, name=transport-a40c4807-1_1797506894302_T1, resourceId=18711, weightKg=4100.0, pallets=[{count=4, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=2, lengthCm=120, widthCm=110, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=600.0, weightManual=true, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=4100.0, pallets=6, volumeM3=0, maxLengthM=0}, comment=transport-a40c4807-1, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:41.933974Z, createdBy=vector, createdAt=2026-12-17T11:29:03.684506Z}"
    },
    {
      "name": "Cleanup request 28",
      "content": "{id=28, number=ТР-0028, status=CANCELLED, version=2, fromStorageId=18491, from={name=transport-a40c4807-1-from-loc_1797506892391_T1, address=null, addressId=null}, toStorageId=18492, to={name=transport-a40c4807-1-to-loc_1797506892822_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=35, position=1, cargoType=PALLET, name=transport-a40c4807-1_1797506894302_T1, resourceId=18711, weightKg=400.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=800, unitWeightKg=0.5, palletWeightKg=400.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=400.0, pallets=1, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:43.576491Z, createdBy=vector, createdAt=2026-12-17T11:29:53.186319Z}"
    },
    {
      "name": "Cleanup request 29",
      "content": "{id=29, number=ТР-0029, status=CANCELLED, version=2, fromStorageId=18491, from={name=transport-a40c4807-1-from-loc_1797506892391_T1, address=null, addressId=null}, toStorageId=18492, to={name=transport-a40c4807-1-to-loc_1797506892822_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=36, position=1, cargoType=PALLET, name=transport-a40c4807-1_1797506894302_T1, resourceId=18711, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-a40c4807-1, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:45.177951Z, createdBy=vector, createdAt=2026-12-17T11:29:56.556983Z}"
    },
    {
      "name": "Cleanup request 30",
      "content": "{id=30, number=ТР-0030, status=CANCELLED, version=2, fromStorageId=null, from={name=transport-a40c4807-1 typed from, address=Адреса А, addressId=null}, toStorageId=null, to={name=transport-a40c4807-1 typed to, address=Адреса Б, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=37, position=1, cargoType=OTHER, name=transport-a40c4807-1 typed cargo, resourceId=null, weightKg=15.5, pallets=null, lengthM=null, volumeM3=null, dims=null}], totals={weightKg=15.5, pallets=0, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:30:46.931526Z, createdBy=vector, createdAt=2026-12-17T11:30:35.773576Z}"
    },
    {
      "name": "Cleanup resource 18711",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18491",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18492",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18493",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18494",
      "content": "active=false"
    }
  ],
  "screenshots": [
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 — new external address",
      "path": "transport-requests-dev-r2/e3d28a88-7a64-4ddd-8b3b-697c6c50207f-attachment.png"
    },
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 — saved address auto selected",
      "path": "transport-requests-dev-r2/4dafc489-1f59-45b2-b7be-fd68807ff9c3-attachment.png"
    },
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 - final state",
      "path": "transport-requests-dev-r2/a30990e3-f585-4f4d-bde9-4cd1ce07b00e-attachment.png"
    },
    {
      "case": "TC-TR-UI-003",
      "label": "TC-TR-UI-003 — typed form and date",
      "path": "transport-requests-dev-r2/47713bb8-2e98-44a5-b531-7a58af49780c-attachment.png"
    },
    {
      "case": "TC-TR-UI-003",
      "label": "TC-TR-UI-003 - final state",
      "path": "transport-requests-dev-r2/b316a4cb-f62e-4aa4-ac4e-36c572923752-attachment.png"
    },
    {
      "case": "TC-TR-UI-005",
      "label": "TC-TR-UI-005 - failure",
      "path": "transport-requests-dev-r2/7985d04d-196b-479a-abdf-da59822d67e6-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 - failure",
      "path": "transport-requests-dev-r2/fc455003-e403-4765-b419-97e4cbb42485-attachment.png"
    },
    {
      "case": "TC-TR-UI-006",
      "label": "TC-TR-UI-006 - failure",
      "path": "transport-requests-dev-r2/b1902bc7-aef2-4e73-b34f-8050c451a69a-attachment.png"
    },
    {
      "case": "TC-TR-UI-001",
      "label": "TC-TR-UI-001 — required field errors",
      "path": "transport-requests-dev-r2/e55515ba-1969-4572-961b-73f9eebf1e00-attachment.png"
    },
    {
      "case": "TC-TR-UI-001",
      "label": "TC-TR-UI-001 - failure",
      "path": "transport-requests-dev-r2/946093ef-be2c-4a56-9a7c-1ea390816b11-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 — manual weight survives pieces",
      "path": "transport-requests-dev-r2/65791891-a6a7-4e73-b659-524552d844fa-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 — saved own request",
      "path": "transport-requests-dev-r2/f6c9f2d2-993f-4451-98a0-f865bc1c8c58-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 - final state",
      "path": "transport-requests-dev-r2/094d5853-de78-452f-a5a4-3e74449c7646-attachment.png"
    }
  ]
}
```

## Скриншоти

- TC-TR-UI-004 — [TC-TR-UI-004 — new external address](transport-requests-dev-r2/e3d28a88-7a64-4ddd-8b3b-697c6c50207f-attachment.png)
- TC-TR-UI-004 — [TC-TR-UI-004 — saved address auto selected](transport-requests-dev-r2/4dafc489-1f59-45b2-b7be-fd68807ff9c3-attachment.png)
- TC-TR-UI-004 — [TC-TR-UI-004 - final state](transport-requests-dev-r2/a30990e3-f585-4f4d-bde9-4cd1ce07b00e-attachment.png)
- TC-TR-UI-003 — [TC-TR-UI-003 — typed form and date](transport-requests-dev-r2/47713bb8-2e98-44a5-b531-7a58af49780c-attachment.png)
- TC-TR-UI-003 — [TC-TR-UI-003 - final state](transport-requests-dev-r2/b316a4cb-f62e-4aa4-ac4e-36c572923752-attachment.png)
- TC-TR-UI-005 — [TC-TR-UI-005 - failure](transport-requests-dev-r2/7985d04d-196b-479a-abdf-da59822d67e6-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 - failure](transport-requests-dev-r2/fc455003-e403-4765-b419-97e4cbb42485-attachment.png)
- TC-TR-UI-006 — [TC-TR-UI-006 - failure](transport-requests-dev-r2/b1902bc7-aef2-4e73-b34f-8050c451a69a-attachment.png)
- TC-TR-UI-001 — [TC-TR-UI-001 — required field errors](transport-requests-dev-r2/e55515ba-1969-4572-961b-73f9eebf1e00-attachment.png)
- TC-TR-UI-001 — [TC-TR-UI-001 - failure](transport-requests-dev-r2/946093ef-be2c-4a56-9a7c-1ea390816b11-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 — manual weight survives pieces](transport-requests-dev-r2/65791891-a6a7-4e73-b659-524552d844fa-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 — saved own request](transport-requests-dev-r2/f6c9f2d2-993f-4451-98a0-f865bc1c8c58-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 - final state](transport-requests-dev-r2/094d5853-de78-452f-a5a4-3e74449c7646-attachment.png)

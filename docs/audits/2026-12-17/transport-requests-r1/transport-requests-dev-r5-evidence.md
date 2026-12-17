# transport-requests-dev-r5 — фактичні результати

```json
{
  "run": "transport-requests-dev-r5",
  "summary": {
    "ignored": "0",
    "total": "13",
    "passed": "9",
    "failed": "4",
    "skipped": "0"
  },
  "tests": [
    {
      "method": "declineReasonVisibleAndCancellationRequiresConfirmation",
      "status": "FAIL",
      "durationMs": 12941,
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)"
    },
    {
      "method": "dimensionsDialogPersistsPalletAndLongCargo",
      "status": "PASS",
      "durationMs": 9809,
      "error": ""
    },
    {
      "method": "internalAddressLockedAndExternalAddressReused",
      "status": "PASS",
      "durationMs": 10951,
      "error": ""
    },
    {
      "method": "managerCanFilterLocationBeyondFirstHundred",
      "status": "FAIL",
      "durationMs": 8488,
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-filter-from-option-18584\\\"]\")"
    },
    {
      "method": "managerFiltersAndStatusCountersFollowUiActions",
      "status": "PASS",
      "durationMs": 8065,
      "error": ""
    },
    {
      "method": "managerGroupsDetailsAndTabletLayout",
      "status": "FAIL",
      "durationMs": 14049,
      "error": "[logistics-filter-from] \nExpecting actual:\n  32.0\nto be greater than or equal to:\n  44.0"
    },
    {
      "method": "multipleExternalAddressesCanBeManagedInDialog",
      "status": "PASS",
      "durationMs": 10907,
      "error": ""
    },
    {
      "method": "palletWeightManualOverrideResetAndSave",
      "status": "PASS",
      "durationMs": 7330,
      "error": ""
    },
    {
      "method": "staleManagerDecisionOffersUpdatedRequest",
      "status": "PASS",
      "durationMs": 5659,
      "error": ""
    },
    {
      "method": "typedPlacesAndCargoSubmitAndDatesUseDayFirst",
      "status": "PASS",
      "durationMs": 6554,
      "error": ""
    },
    {
      "method": "addressesAndResourceChangesDoNotRewriteSubmittedSnapshot",
      "status": "PASS",
      "durationMs": 6792,
      "error": ""
    },
    {
      "method": "calculatedWeightPersistsWithoutInventoryEffects",
      "status": "PASS",
      "durationMs": 4489,
      "error": ""
    },
    {
      "method": "concurrentCreatesHaveUniqueNumbersAndNoStockEffects",
      "status": "FAIL",
      "durationMs": 3432,
      "error": "org.opentest4j.AssertionFailedError: [Something went wrong] \nexpected: 200\n but was: 500"
    }
  ],
  "configuration": [
    {
      "method": "arrangeTransportUi",
      "status": "PASS",
      "durationMs": 7796,
      "error": ""
    },
    {
      "method": "cleanupTransportUi",
      "status": "PASS",
      "durationMs": 38357,
      "error": ""
    },
    {
      "method": "arrangeTransport",
      "status": "PASS",
      "durationMs": 41386,
      "error": ""
    },
    {
      "method": "cleanupTransport",
      "status": "PASS",
      "durationMs": 20666,
      "error": ""
    }
  ],
  "allure": [
    {
      "case": "TC-TR-UI-009",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-011",
      "status": "failed",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-filter-from-option-18584\\\"]\")"
    },
    {
      "case": "TC-TR-API-005",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-003",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-007",
      "status": "failed",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)"
    },
    {
      "case": "TC-TR-API-009",
      "status": "broken",
      "message": "org.opentest4j.AssertionFailedError: [Something went wrong] \r\nexpected: 200\r\n but was: 500"
    },
    {
      "case": "TC-TR-UI-008",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-API-001",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-010",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-006",
      "status": "passed",
      "message": ""
    },
    {
      "case": "TC-TR-UI-005",
      "status": "failed",
      "message": "[logistics-filter-from] \r\nExpecting actual:\r\n  32.0\r\nto be greater than or equal to:\r\n  44.0\r\n"
    },
    {
      "case": "TC-TR-UI-004",
      "status": "passed",
      "message": ""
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
      "content": "{resource=18715, marker=transport-29a98589-a, locations=[18580, 18581, 18582, 18583]}"
    },
    {
      "name": "Fixture identifiers",
      "content": "{resource=18714, marker=transport-1fac5caa-2, locations=[18575, 18576, 18577, 18578]}"
    }
  ],
  "businessEvidence": [
    {
      "case": "TC-TR-UI-009",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":46,\"number\":\"ТР-0046\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18585,\"from\":{\"name\":\"transport-29a98589-a-address-dialog-loc_1797507731094_T1\",\"address\":\"transport-29a98589-a first\",\"addressId\":7},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":54,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:42:16.731756892Z\"}"
    },
    {
      "case": "TC-TR-UI-011",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":41,\"number\":\"ТР-0041\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18584,\"from\":{\"name\":\"яяя-transport-29a98589-a-late-loc_1797507697872_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":49,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:38.076749053Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":31,\"number\":\"ТР-0031\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":38,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.163176Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":31,\"number\":\"ТР-0031\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":38,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.163176Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":31,\"number\":\"ТР-0031\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":38,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.163175763Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":31,\"number\":\"ТР-0031\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":38,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.163176Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":32,\"number\":\"ТР-0032\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":39,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.777332751Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":32,\"number\":\"ТР-0032\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":39,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:15.777333Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":33,\"number\":\"ТР-0033\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":40,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:16.683772166Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":33,\"number\":\"ТР-0033\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18578,\"from\":{\"name\":\"transport-1fac5caa-2-external-loc_1797507608968_T1\",\"address\":\"transport-1fac5caa-2 Address 1\",\"addressId\":3},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":40,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:16.683772Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":34,\"number\":\"ТР-0034\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18575,\"from\":{\"name\":\"000-transport-1fac5caa-2-from-loc_1797507607401_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":41,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:21.141042893Z\"}"
    },
    {
      "case": "TC-TR-API-005",
      "name": "LOGISTICS_GET HTTP 200",
      "content": "{\"id\":34,\"number\":\"ТР-0034\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18575,\"from\":{\"name\":\"000-transport-1fac5caa-2-from-loc_1797507607401_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":41,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:21.141043Z\"}"
    },
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":37,\"number\":\"ТР-0037\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":44,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:58.480664510Z\"}"
    },
    {
      "case": "TC-TR-UI-007",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":38,\"number\":\"ТР-0038\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":45,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:04.168787787Z\"}"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 500",
      "content": "Something went wrong"
    },
    {
      "case": "TC-TR-API-009",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":36,\"number\":\"ТР-0036\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18579,\"from\":{\"name\":\"transport-1fac5caa-2-race-address-loc_1797507628735_T1\",\"address\":\"transport-1fac5caa-2 shared race address\",\"addressId\":4},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":43,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:29.068512679Z\"}"
    },
    {
      "case": "TC-TR-API-001",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":35,\"number\":\"ТР-0035\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18575,\"from\":{\"name\":\"000-transport-1fac5caa-2-from-loc_1797507607401_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18576,\"to\":{\"name\":\"000-transport-1fac5caa-2-to-loc_1797507608230_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":42,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-1fac5caa-2_1797507610187_T1\",\"resourceId\":18714,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-1fac5caa-2\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:40:23.733710805Z\"}"
    },
    {
      "case": "TC-TR-UI-010",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":42,\"number\":\"ТР-0042\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-17\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":50,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:47.050757824Z\"}"
    },
    {
      "case": "TC-TR-UI-010",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":43,\"number\":\"ТР-0043\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":51,\"position\":1,\"cargoType\":\"OTHER\",\"name\":\"transport-29a98589-a filter other\",\"resourceId\":null,\"weightKg\":10,\"pallets\":null,\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":10,\"pallets\":0,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:47.651283128Z\"}"
    },
    {
      "case": "TC-TR-UI-010",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":44,\"number\":\"ТР-0044\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18582,\"from\":{\"name\":\"000-transport-29a98589-a-control-loc_1797507652295_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-20\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":52,\"position\":1,\"cargoType\":\"OTHER\",\"name\":\"transport-29a98589-a filter other\",\"resourceId\":null,\"weightKg\":10,\"pallets\":null,\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":10,\"pallets\":0,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:48.250675040Z\"}"
    },
    {
      "case": "TC-TR-UI-006",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":48,\"number\":\"ТР-0048\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":56,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":600.00000,\"pallets\":[{\"count\":2,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":300.00000,\"weightManual\":false,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":600.00000,\"pallets\":2,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:42:30.514364652Z\"}"
    },
    {
      "case": "TC-TR-UI-005",
      "name": "LOGISTICS_CREATE HTTP 200",
      "content": "{\"id\":45,\"number\":\"ТР-0045\",\"status\":\"NEW\",\"version\":0,\"fromStorageId\":18580,\"from\":{\"name\":\"000-transport-29a98589-a-from-loc_1797507651642_T1\",\"address\":null,\"addressId\":null},\"toStorageId\":18581,\"to\":{\"name\":\"000-transport-29a98589-a-to-loc_1797507651960_T1\",\"address\":null,\"addressId\":null},\"loadingDate\":\"2026-12-19\",\"loadingTime\":\"10:30:00\",\"cargo\":[{\"id\":53,\"position\":1,\"cargoType\":\"PALLET\",\"name\":\"transport-29a98589-a_1797507653721_T1\",\"resourceId\":18715,\"weightKg\":4100.00000,\"pallets\":[{\"count\":4,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":2,\"lengthCm\":120,\"widthCm\":110,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":700.00000,\"weightManual\":true,\"dims\":null},{\"count\":1,\"palletSizeId\":1,\"lengthCm\":120,\"widthCm\":90,\"piecesPerPallet\":600,\"unitWeightKg\":0.50000,\"palletWeightKg\":600.00000,\"weightManual\":true,\"dims\":null}],\"lengthM\":null,\"volumeM3\":null,\"dims\":null}],\"totals\":{\"weightKg\":4100.00000,\"pallets\":6,\"volumeM3\":0,\"maxLengthM\":0},\"comment\":\"transport-29a98589-a\",\"declineReason\":null,\"decidedBy\":null,\"decidedAt\":null,\"createdBy\":\"vector\",\"createdAt\":\"2026-12-17T11:41:55.493831234Z\"}"
    }
  ],
  "cleanupReadback": [
    {
      "name": "Cleanup request 37",
      "content": "{id=37, number=ТР-0037, status=DECLINED, version=1, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=44, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=transport-29a98589-a declined reason, decidedBy=vector, decidedAt=2026-12-17T11:41:02.357748Z, createdBy=vector, createdAt=2026-12-17T11:40:58.480665Z}"
    },
    {
      "name": "Cleanup request 38",
      "content": "{id=38, number=ТР-0038, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=45, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:45.842058Z, createdBy=vector, createdAt=2026-12-17T11:41:04.168788Z}"
    },
    {
      "name": "Cleanup request 39",
      "content": "{id=39, number=ТР-0039, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=46, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=300.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims={lengthCm=120, widthCm=90, heightCm=150}}], lengthM=null, volumeM3=null, dims=null}, {id=47, position=2, cargoType=LONG, name=transport-29a98589-a long, resourceId=null, weightKg=100.0, pallets=null, lengthM=6, volumeM3=null, dims={lengthCm=null, widthCm=20, heightCm=30}}], totals={weightKg=400.0, pallets=1, volumeM3=0, maxLengthM=6}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:47.335282Z, createdBy=vector, createdAt=2026-12-17T11:41:22.305294Z}"
    },
    {
      "name": "Cleanup request 40",
      "content": "{id=40, number=ТР-0040, status=CANCELLED, version=2, fromStorageId=18583, from={name=transport-29a98589-a-external-loc_1797507652606_T1, address=transport-29a98589-a external address, addressId=6}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=48, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=300.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=300.0, pallets=1, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:48.767500Z, createdBy=vector, createdAt=2026-12-17T11:41:30.552616Z}"
    },
    {
      "name": "Cleanup request 41",
      "content": "{id=41, number=ТР-0041, status=CANCELLED, version=2, fromStorageId=18584, from={name=яяя-transport-29a98589-a-late-loc_1797507697872_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=49, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:50.231733Z, createdBy=vector, createdAt=2026-12-17T11:41:38.076749Z}"
    },
    {
      "name": "Cleanup request 42",
      "content": "{id=42, number=ТР-0042, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=50, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:51.730389Z, createdBy=vector, createdAt=2026-12-17T11:41:47.050758Z}"
    },
    {
      "name": "Cleanup request 43",
      "content": "{id=43, number=ТР-0043, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=51, position=1, cargoType=OTHER, name=transport-29a98589-a filter other, resourceId=null, weightKg=10.0, pallets=null, lengthM=null, volumeM3=null, dims=null}], totals={weightKg=10.0, pallets=0, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:53.220091Z, createdBy=vector, createdAt=2026-12-17T11:41:47.651283Z}"
    },
    {
      "name": "Cleanup request 44",
      "content": "{id=44, number=ТР-0044, status=CANCELLED, version=2, fromStorageId=18582, from={name=000-transport-29a98589-a-control-loc_1797507652295_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-20, loadingTime=10:30:00, cargo=[{id=52, position=1, cargoType=OTHER, name=transport-29a98589-a filter other, resourceId=null, weightKg=10.0, pallets=null, lengthM=null, volumeM3=null, dims=null}], totals={weightKg=10.0, pallets=0, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:54.871155Z, createdBy=vector, createdAt=2026-12-17T11:41:48.250675Z}"
    },
    {
      "name": "Cleanup request 45",
      "content": "{id=45, number=ТР-0045, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=53, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=4100.0, pallets=[{count=4, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=2, lengthCm=120, widthCm=110, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=700.0, weightManual=true, dims=null}, {count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=600.0, weightManual=true, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=4100.0, pallets=6, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:56.722082Z, createdBy=vector, createdAt=2026-12-17T11:41:55.493831Z}"
    },
    {
      "name": "Cleanup request 46",
      "content": "{id=46, number=ТР-0046, status=CANCELLED, version=2, fromStorageId=18585, from={name=transport-29a98589-a-address-dialog-loc_1797507731094_T1, address=transport-29a98589-a first, addressId=7}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=54, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:42:58.644425Z, createdBy=vector, createdAt=2026-12-17T11:42:16.731757Z}"
    },
    {
      "name": "Cleanup request 47",
      "content": "{id=47, number=ТР-0047, status=CANCELLED, version=2, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=55, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=400.0, pallets=[{count=1, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=800, unitWeightKg=0.5, palletWeightKg=400.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=400.0, pallets=1, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:43:00.405627Z, createdBy=vector, createdAt=2026-12-17T11:42:27.338810Z}"
    },
    {
      "name": "Cleanup request 48",
      "content": "{id=48, number=ТР-0048, status=CANCELLED, version=3, fromStorageId=18580, from={name=000-transport-29a98589-a-from-loc_1797507651642_T1, address=null, addressId=null}, toStorageId=18581, to={name=000-transport-29a98589-a-to-loc_1797507651960_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=57, position=1, cargoType=PALLET, name=transport-29a98589-a_1797507653721_T1, resourceId=18715, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-29a98589-a changed while viewing, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:43:02.061432Z, createdBy=vector, createdAt=2026-12-17T11:42:30.514365Z}"
    },
    {
      "name": "Cleanup request 49",
      "content": "{id=49, number=ТР-0049, status=CANCELLED, version=2, fromStorageId=null, from={name=transport-29a98589-a typed from, address=Адреса А, addressId=null}, toStorageId=null, to={name=transport-29a98589-a typed to, address=Адреса Б, addressId=null}, loadingDate=2026-12-17, loadingTime=10:30:00, cargo=[{id=58, position=1, cargoType=OTHER, name=transport-29a98589-a typed cargo, resourceId=null, weightKg=15.5, pallets=null, lengthM=null, volumeM3=null, dims=null}], totals={weightKg=15.5, pallets=0, volumeM3=0, maxLengthM=0}, comment=null, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:43:03.580649Z, createdBy=vector, createdAt=2026-12-17T11:42:42.425799Z}"
    },
    {
      "name": "Cleanup resource 18715",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18580",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18581",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18582",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18583",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18584",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18585",
      "content": "active=false"
    },
    {
      "name": "Cleanup request 31",
      "content": "{id=31, number=ТР-0031, status=CANCELLED, version=2, fromStorageId=18578, from={name=transport-1fac5caa-2-external-loc_1797507608968_T1, address=transport-1fac5caa-2 Address 1, addressId=3}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=38, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:30.991956Z, createdBy=vector, createdAt=2026-12-17T11:40:15.163176Z}"
    },
    {
      "name": "Cleanup request 32",
      "content": "{id=32, number=ТР-0032, status=CANCELLED, version=2, fromStorageId=18578, from={name=transport-1fac5caa-2-external-loc_1797507608968_T1, address=transport-1fac5caa-2 Address 1, addressId=3}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=39, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:32.518426Z, createdBy=vector, createdAt=2026-12-17T11:40:15.777333Z}"
    },
    {
      "name": "Cleanup request 33",
      "content": "{id=33, number=ТР-0033, status=CANCELLED, version=2, fromStorageId=18578, from={name=transport-1fac5caa-2-external-loc_1797507608968_T1, address=transport-1fac5caa-2 Address 1, addressId=3}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=40, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:34.061839Z, createdBy=vector, createdAt=2026-12-17T11:40:16.683772Z}"
    },
    {
      "name": "Cleanup request 34",
      "content": "{id=34, number=ТР-0034, status=CANCELLED, version=2, fromStorageId=18575, from={name=000-transport-1fac5caa-2-from-loc_1797507607401_T1, address=null, addressId=null}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=41, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:35.507702Z, createdBy=vector, createdAt=2026-12-17T11:40:21.141043Z}"
    },
    {
      "name": "Cleanup request 35",
      "content": "{id=35, number=ТР-0035, status=CANCELLED, version=2, fromStorageId=18575, from={name=000-transport-1fac5caa-2-from-loc_1797507607401_T1, address=null, addressId=null}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=42, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:37.000034Z, createdBy=vector, createdAt=2026-12-17T11:40:23.733711Z}"
    },
    {
      "name": "Cleanup request 36",
      "content": "{id=36, number=ТР-0036, status=CANCELLED, version=2, fromStorageId=18579, from={name=transport-1fac5caa-2-race-address-loc_1797507628735_T1, address=transport-1fac5caa-2 shared race address, addressId=4}, toStorageId=18576, to={name=000-transport-1fac5caa-2-to-loc_1797507608230_T1, address=null, addressId=null}, loadingDate=2026-12-19, loadingTime=10:30:00, cargo=[{id=43, position=1, cargoType=PALLET, name=transport-1fac5caa-2_1797507610187_T1, resourceId=18714, weightKg=600.0, pallets=[{count=2, palletSizeId=1, lengthCm=120, widthCm=90, piecesPerPallet=600, unitWeightKg=0.5, palletWeightKg=300.0, weightManual=false, dims=null}], lengthM=null, volumeM3=null, dims=null}], totals={weightKg=600.0, pallets=2, volumeM3=0, maxLengthM=0}, comment=transport-1fac5caa-2, declineReason=null, decidedBy=vector, decidedAt=2026-12-17T11:40:38.437628Z, createdBy=vector, createdAt=2026-12-17T11:40:29.068513Z}"
    },
    {
      "name": "Cleanup resource 18714",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18575",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18576",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18577",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18578",
      "content": "active=false"
    },
    {
      "name": "Cleanup location 18579",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered resource 18712",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18552",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18551",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18550",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18549",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered resource 18713",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18556",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18555",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18554",
      "content": "active=false"
    },
    {
      "name": "Cleanup recovered location 18553",
      "content": "active=false"
    }
  ],
  "screenshots": [
    {
      "case": "TC-TR-UI-009",
      "label": "TC-TR-UI-009 — two external addresses",
      "path": "transport-requests-dev-r5/65b076d7-4bab-41ed-b0f6-1f678fc73e4b-attachment.png"
    },
    {
      "case": "TC-TR-UI-009",
      "label": "TC-TR-UI-009 — saved edit and removal",
      "path": "transport-requests-dev-r5/c668f64a-3a5c-4425-b20b-dab0098041eb-attachment.png"
    },
    {
      "case": "TC-TR-UI-009",
      "label": "TC-TR-UI-009 - final state",
      "path": "transport-requests-dev-r5/31f15315-405a-48ed-84e5-536df07d3c73-attachment.png"
    },
    {
      "case": "TC-TR-UI-011",
      "label": "TC-TR-UI-011 — search for persisted location beyond preload",
      "path": "transport-requests-dev-r5/f1f57092-b65b-4a5b-a068-2b6a6e4a6921-attachment.png"
    },
    {
      "case": "TC-TR-UI-011",
      "label": "TC-TR-UI-011 - failure",
      "path": "transport-requests-dev-r5/f114dc05-60b5-4e2c-81dd-29ee510923c8-attachment.png"
    },
    {
      "case": "TC-TR-UI-003",
      "label": "TC-TR-UI-003 — typed form and date",
      "path": "transport-requests-dev-r5/d852b5fd-dc3e-451d-8e04-893f221b77f1-attachment.png"
    },
    {
      "case": "TC-TR-UI-003",
      "label": "TC-TR-UI-003 - final state",
      "path": "transport-requests-dev-r5/cf8f65ca-9832-4359-9f46-6d68b56ccb98-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 — keeper sees decline reason",
      "path": "transport-requests-dev-r5/5760c7b0-8fe5-4e10-bba1-a136f513d85a-attachment.png"
    },
    {
      "case": "TC-TR-UI-007",
      "label": "TC-TR-UI-007 - failure",
      "path": "transport-requests-dev-r5/b877a946-f43f-4b05-8247-cb855792b2cd-attachment.png"
    },
    {
      "case": "TC-TR-UI-008",
      "label": "TC-TR-UI-008 — long cargo width and height only",
      "path": "transport-requests-dev-r5/cb89ac2a-165b-45e3-830c-ca348020b4a8-attachment.png"
    },
    {
      "case": "TC-TR-UI-008",
      "label": "TC-TR-UI-008 - final state",
      "path": "transport-requests-dev-r5/f81583d5-1fbb-424b-be26-5fe6642860ef-attachment.png"
    },
    {
      "case": "TC-TR-UI-010",
      "label": "TC-TR-UI-010 — from to and cargo type",
      "path": "transport-requests-dev-r5/7d73cc74-3487-4032-b1f3-d2f30a9d3341-attachment.png"
    },
    {
      "case": "TC-TR-UI-010",
      "label": "TC-TR-UI-010 — inclusive loading day",
      "path": "transport-requests-dev-r5/35ae6992-547b-4e40-9991-6b8b652a6367-attachment.png"
    },
    {
      "case": "TC-TR-UI-010",
      "label": "TC-TR-UI-010 - final state",
      "path": "transport-requests-dev-r5/f562afc8-c4f8-49dd-8df4-e76052d0c245-attachment.png"
    },
    {
      "case": "TC-TR-UI-006",
      "label": "TC-TR-UI-006 — conflict and review action",
      "path": "transport-requests-dev-r5/3ea82a23-a626-4876-956f-c1b6377e3588-attachment.png"
    },
    {
      "case": "TC-TR-UI-006",
      "label": "TC-TR-UI-006 - final state",
      "path": "transport-requests-dev-r5/92d7e7df-2d27-4c43-b585-3f77c7f0f081-attachment.png"
    },
    {
      "case": "TC-TR-UI-005",
      "label": "TC-TR-UI-005 — groups and complete details",
      "path": "transport-requests-dev-r5/e5001a9b-345f-4441-a647-a03f140b0828-attachment.png"
    },
    {
      "case": "TC-TR-UI-005",
      "label": "TC-TR-UI-005 — tablet 744px form",
      "path": "transport-requests-dev-r5/71a193d7-d805-4014-8031-9807eb171c1a-attachment.png"
    },
    {
      "case": "TC-TR-UI-005",
      "label": "TC-TR-UI-005 — tablet manager controls",
      "path": "transport-requests-dev-r5/3d120e76-bebb-4664-af29-ce868944d4eb-attachment.png"
    },
    {
      "case": "TC-TR-UI-005",
      "label": "TC-TR-UI-005 - failure",
      "path": "transport-requests-dev-r5/46e7a4f2-4fb3-4689-8d48-393aba36386d-attachment.png"
    },
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 — new external address",
      "path": "transport-requests-dev-r5/e2ce6c07-fcd5-418f-9acd-d430971298f9-attachment.png"
    },
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 — saved address auto selected",
      "path": "transport-requests-dev-r5/ee594621-284a-4695-87bd-f839bcc62b4c-attachment.png"
    },
    {
      "case": "TC-TR-UI-004",
      "label": "TC-TR-UI-004 - final state",
      "path": "transport-requests-dev-r5/03318e55-ac33-4ac0-81e6-edadee2736b9-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 — manual weight survives pieces",
      "path": "transport-requests-dev-r5/584d7943-6e41-4685-8965-81216d560cbd-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 — saved own request",
      "path": "transport-requests-dev-r5/88b1521c-758a-4195-a581-fbb09086d4cf-attachment.png"
    },
    {
      "case": "TC-TR-UI-002",
      "label": "TC-TR-UI-002 - final state",
      "path": "transport-requests-dev-r5/7684b989-91f5-4d08-a7e4-19a1f733a46d-attachment.png"
    }
  ]
}
```

## Скриншоти

- TC-TR-UI-009 — [TC-TR-UI-009 — two external addresses](transport-requests-dev-r5/65b076d7-4bab-41ed-b0f6-1f678fc73e4b-attachment.png)
- TC-TR-UI-009 — [TC-TR-UI-009 — saved edit and removal](transport-requests-dev-r5/c668f64a-3a5c-4425-b20b-dab0098041eb-attachment.png)
- TC-TR-UI-009 — [TC-TR-UI-009 - final state](transport-requests-dev-r5/31f15315-405a-48ed-84e5-536df07d3c73-attachment.png)
- TC-TR-UI-011 — [TC-TR-UI-011 — search for persisted location beyond preload](transport-requests-dev-r5/f1f57092-b65b-4a5b-a068-2b6a6e4a6921-attachment.png)
- TC-TR-UI-011 — [TC-TR-UI-011 - failure](transport-requests-dev-r5/f114dc05-60b5-4e2c-81dd-29ee510923c8-attachment.png)
- TC-TR-UI-003 — [TC-TR-UI-003 — typed form and date](transport-requests-dev-r5/d852b5fd-dc3e-451d-8e04-893f221b77f1-attachment.png)
- TC-TR-UI-003 — [TC-TR-UI-003 - final state](transport-requests-dev-r5/cf8f65ca-9832-4359-9f46-6d68b56ccb98-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 — keeper sees decline reason](transport-requests-dev-r5/5760c7b0-8fe5-4e10-bba1-a136f513d85a-attachment.png)
- TC-TR-UI-007 — [TC-TR-UI-007 - failure](transport-requests-dev-r5/b877a946-f43f-4b05-8247-cb855792b2cd-attachment.png)
- TC-TR-UI-008 — [TC-TR-UI-008 — long cargo width and height only](transport-requests-dev-r5/cb89ac2a-165b-45e3-830c-ca348020b4a8-attachment.png)
- TC-TR-UI-008 — [TC-TR-UI-008 - final state](transport-requests-dev-r5/f81583d5-1fbb-424b-be26-5fe6642860ef-attachment.png)
- TC-TR-UI-010 — [TC-TR-UI-010 — from to and cargo type](transport-requests-dev-r5/7d73cc74-3487-4032-b1f3-d2f30a9d3341-attachment.png)
- TC-TR-UI-010 — [TC-TR-UI-010 — inclusive loading day](transport-requests-dev-r5/35ae6992-547b-4e40-9991-6b8b652a6367-attachment.png)
- TC-TR-UI-010 — [TC-TR-UI-010 - final state](transport-requests-dev-r5/f562afc8-c4f8-49dd-8df4-e76052d0c245-attachment.png)
- TC-TR-UI-006 — [TC-TR-UI-006 — conflict and review action](transport-requests-dev-r5/3ea82a23-a626-4876-956f-c1b6377e3588-attachment.png)
- TC-TR-UI-006 — [TC-TR-UI-006 - final state](transport-requests-dev-r5/92d7e7df-2d27-4c43-b585-3f77c7f0f081-attachment.png)
- TC-TR-UI-005 — [TC-TR-UI-005 — groups and complete details](transport-requests-dev-r5/e5001a9b-345f-4441-a647-a03f140b0828-attachment.png)
- TC-TR-UI-005 — [TC-TR-UI-005 — tablet 744px form](transport-requests-dev-r5/71a193d7-d805-4014-8031-9807eb171c1a-attachment.png)
- TC-TR-UI-005 — [TC-TR-UI-005 — tablet manager controls](transport-requests-dev-r5/3d120e76-bebb-4664-af29-ce868944d4eb-attachment.png)
- TC-TR-UI-005 — [TC-TR-UI-005 - failure](transport-requests-dev-r5/46e7a4f2-4fb3-4689-8d48-393aba36386d-attachment.png)
- TC-TR-UI-004 — [TC-TR-UI-004 — new external address](transport-requests-dev-r5/e2ce6c07-fcd5-418f-9acd-d430971298f9-attachment.png)
- TC-TR-UI-004 — [TC-TR-UI-004 — saved address auto selected](transport-requests-dev-r5/ee594621-284a-4695-87bd-f839bcc62b4c-attachment.png)
- TC-TR-UI-004 — [TC-TR-UI-004 - final state](transport-requests-dev-r5/03318e55-ac33-4ac0-81e6-edadee2736b9-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 — manual weight survives pieces](transport-requests-dev-r5/584d7943-6e41-4685-8965-81216d560cbd-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 — saved own request](transport-requests-dev-r5/88b1521c-758a-4195-a581-fbb09086d4cf-attachment.png)
- TC-TR-UI-002 — [TC-TR-UI-002 - final state](transport-requests-dev-r5/7684b989-91f5-4d08-a7e4-19a1f733a46d-attachment.png)

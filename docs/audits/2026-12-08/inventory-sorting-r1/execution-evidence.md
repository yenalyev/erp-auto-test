# Фактичні TestNG результати

```json
{
  "inventory-sorting-dev-20261208-r1": {
    "counts": {
      "ignored": "0",
      "total": "4",
      "passed": "0",
      "failed": "4",
      "skipped": "0"
    },
    "methods": [
      {
        "name": "defaultResourceAscending",
        "status": "FAIL",
        "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()"
      },
      {
        "name": "firstTotalClickDescending",
        "status": "FAIL",
        "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()"
      },
      {
        "name": "resourceBothDirections",
        "status": "FAIL",
        "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()"
      },
      {
        "name": "totalBothDirectionsAndSearch",
        "status": "FAIL",
        "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\progress.js:75:26)\n    at Frame._callOnElementOnceMatches (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1482:23)\n    at Frame.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\frames.js:1091:17)\n    at FrameDispatcher.innerText (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\frameDispatcher.js:187:32)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-7104398300586301440\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"table\").filter(new Locator.FilterOptions().setHas(locator(\"thead th\").filter(new Locator.FilterOptions().setHasText(\"Ресурс\")))).locator(\"tbody tr\").filter(new Locator.FilterOptions().setHas(locator(\"td:nth-child(2)\"))).first().locator(\"td\").nth(1).locator(\"a\").first()"
      }
    ],
    "configurationFailures": [],
    "cleanup": [
      {
        "name": "cleanupSorting",
        "status": "PASS"
      }
    ]
  },
  "inventory-sorting-dev-20261208-r2": {
    "counts": {
      "ignored": "0",
      "total": "4",
      "passed": "2",
      "failed": "2",
      "skipped": "0"
    },
    "methods": [
      {
        "name": "defaultResourceAscending",
        "status": "FAIL",
        "message": "Expecting actual:\n  [\"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"Z-sort-ff04224f-_1796734219727_T1\"\n  - element at index 1: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"Z-sort-ff04224f-_1796734219727_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\""
      },
      {
        "name": "firstTotalClickDescending",
        "status": "FAIL",
        "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory/unreconciled?storageIds=15744\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:70)\n-- failure 2 --\nExpecting actual:\n  [\"A-sort-ff04224f-_1796734217540_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"M-sort-ff04224f-_1796734218831_T1\"]\nto contain exactly (and in same order):\n  [\"M-sort-ff04224f-_1796734218831_T1\",\n    \"Z-sort-ff04224f-_1796734219727_T1\",\n    \"A-sort-ff04224f-_1796734217540_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"M-sort-ff04224f-_1796734218831_T1\" but was \"A-sort-ff04224f-_1796734217540_T1\"\n  - element at index 2: expected \"A-sort-ff04224f-_1796734217540_T1\" but was \"M-sort-ff04224f-_1796734218831_T1\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:71)"
      },
      {
        "name": "resourceBothDirections",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "totalBothDirectionsAndSearch",
        "status": "PASS",
        "message": ""
      }
    ],
    "configurationFailures": [],
    "cleanup": [
      {
        "name": "cleanupSorting",
        "status": "PASS"
      }
    ]
  },
  "inventory-sorting-dev-20261208-r3": {
    "counts": {
      "ignored": "0",
      "total": "4",
      "passed": "2",
      "failed": "2",
      "skipped": "0"
    },
    "methods": [
      {
        "name": "defaultResourceAscending",
        "status": "FAIL",
        "message": "Expecting actual:\n  [\"Z-sort-2d505563-_1796734415870_T1\",\n    \"A-sort-2d505563-_1796734413463_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\"]\nto contain exactly (and in same order):\n  [\"A-sort-2d505563-_1796734413463_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"A-sort-2d505563-_1796734413463_T1\" but was \"Z-sort-2d505563-_1796734415870_T1\"\n  - element at index 1: expected \"M-sort-2d505563-_1796734414793_T1\" but was \"A-sort-2d505563-_1796734413463_T1\"\n  - element at index 2: expected \"Z-sort-2d505563-_1796734415870_T1\" but was \"M-sort-2d505563-_1796734414793_T1\""
      },
      {
        "name": "firstTotalClickDescending",
        "status": "FAIL",
        "message": "Multiple Failures (2 failures)\n-- failure 1 --\nExpecting actual:\n  \"https://dev.cukerochka.sbs/server/api/v1/storages/inventory?parentStorageId=15766&searchTerm=&page=0&size=100&sort=total,asc&showZeroStock=false\"\nto contain:\n  \"total,desc\" \nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:70)\n-- failure 2 --\nExpecting actual:\n  [\"A-sort-2d505563-_1796734413463_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\",\n    \"M-sort-2d505563-_1796734414793_T1\"]\nto contain exactly (and in same order):\n  [\"M-sort-2d505563-_1796734414793_T1\",\n    \"Z-sort-2d505563-_1796734415870_T1\",\n    \"A-sort-2d505563-_1796734413463_T1\"]\nbut there were differences at these indexes:\n  - element at index 0: expected \"M-sort-2d505563-_1796734414793_T1\" but was \"A-sort-2d505563-_1796734413463_T1\"\n  - element at index 2: expected \"A-sort-2d505563-_1796734413463_T1\" but was \"M-sort-2d505563-_1796734414793_T1\"\nat InventorySortingUiTest.lambda$firstTotalClickDescending$1(InventorySortingUiTest.java:71)"
      },
      {
        "name": "resourceBothDirections",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "totalBothDirectionsAndSearch",
        "status": "PASS",
        "message": ""
      }
    ],
    "configurationFailures": [],
    "cleanup": [
      {
        "name": "cleanupSorting",
        "status": "PASS"
      }
    ]
  },
  "inventory-leaf-dev-20261208-r1": {
    "counts": {
      "ignored": "0",
      "total": "4",
      "passed": "4",
      "failed": "0",
      "skipped": "0"
    },
    "methods": [
      {
        "name": "emptyChildPreservesParentBreakdown",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "leafShowsOneQuantityAndBatches",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "parentBreakdownThenArchivedChildReturnsToLeaf",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "zeroLeafDoesNotDuplicateQuantity",
        "status": "PASS",
        "message": ""
      }
    ],
    "configurationFailures": [],
    "cleanup": [
      {
        "name": "cleanupLeafStock",
        "status": "PASS"
      },
      {
        "name": "cleanupLeafStock",
        "status": "PASS"
      },
      {
        "name": "cleanupLeafStock",
        "status": "PASS"
      },
      {
        "name": "cleanupLeafStock",
        "status": "PASS"
      }
    ]
  },
  "inventory-sorting-framework-20261208-final": {
    "counts": {
      "ignored": "0",
      "total": "191",
      "passed": "191",
      "failed": "0",
      "skipped": "0"
    },
    "methods": [
      {
        "name": "emptyNewSuiteDoesNotImportOldPass",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesExplicitRunnerId",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "businessUnitOwnerNeedsNoAdditionalGrant",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "catalogDefinesEveryBusinessRole",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "orderAdminMappingUsesExactDevRoleName",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "productionGroupDirectorUsesExactRole",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "projectOwnerMappingUsesGranularPermissions",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "testCaseMetadataCarriesBusinessRoles",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "unitKomirnikMappingIsCentralized",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enforcesBotGzipLimitOnDecodedBytes",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "masksEscapedJsonAndCaseInsensitiveHeaders",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "readsBotGzipResponseLargerThanTwentyMiB",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "readsBotRelocationsUsingPagedEndpointContract",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "connectionFailureKeepsItsOriginalCause",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledHealthyIntegrationRuns",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "explicitlyDisabledIntegrationDoesNotProbe",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "htmlLoginPageIsAFailureForEveryJsonConsumer",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsCorrectRowsWithReorderedColumns",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptedExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsDecimalsAndHeaderOnlyEmptyResult",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsGlobalExportAndChecksOwnedSubset",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMissingDuplicateForeignOrStaleRows",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsUnfilteredRowsInEmptyExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "existingSingleOutputRequestUsesCurrentWireFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "legacyPerLocationPermissionsRemainSupported",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "repeatedStockSeedingUsesDistinctNewExternalBatches",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "writeOffRejectsResponseThatLostBatchIdentity",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "createForExplicitLocationEnablesAndBindsOnlyThatLocation",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mapRequestsSerializeUsageWithoutInventoryFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "readsStillRequirePopulatedMetadata",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "updateAcceptsResourceReferences",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "doesNotRetryFastCallbackRejection",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "endpointMappingPreservesKitSpecifications",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "groupFixtureReadsUnitsFromTheCreationEnvelope",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "groupFixtureReadsUnitsFromTheCreationEnvelope",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "groupFixtureReadsUnitsFromTheCreationEnvelope",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "groupFixtureStillChecksTheRequestedCount",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMalformedCreationResponses",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "singleFixtureReadsTheCreatedUnit",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failedCreationIsNotCachedAsAUsableIdentity",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "legacyOverridesCannotSelectStandUsersOrLocations",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "missingSetupFailsBeforeAnyStandFallback",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "packagedProfilesContainOnlyAdminApplicationCredentials",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsExactWorkbook",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsForeignMaterials",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsForeignProducts",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMissingPerUnitHeader",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsTextInsteadOfNumber",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsUnmultipliedQuantity",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsWrongDescription",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "battalionParentPoolUsesGeneratedLocations",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "tsukProfilesUseSharedParentPool",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "allRunnableErpTestsAreRegisteredInRegressionSuite",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "compositeUsesEachPartMultiplierAndOneInitiator",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "pmTakesPriorityOverItsSbsParent",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsDecimalsZeroesAndSeparateUnits",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageIsIndependentOfLiveStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsBrokenExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "missingResponseIsAnError",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "validEmptyPageRepresentsZeroStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "numericCountCannotHideTextAmountInAnyRow",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "selectsNamedColumnAndChecksEveryAmount",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "mapsContainerEnvironmentWithoutOverridingCliProperties",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "firstTestCreatesTwoStoragesThatCannotBeArchivedYet",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "secondTestCreatesTwoStoragesThatCanBeArchived",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "queryParameterExecutionAlsoTracksSuccessfulCreates",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "storageSweepUsesRegisteredIdsAndRetriesFailures",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "trackedCleanupArchivesChildBeforeItsParent",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "concurrentAppendsProduceCompleteRecords",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "defaultPathsAreIsolatedByRunId",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "deliveryMarkerBelongsToItsRun",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "roundTripsControlCharactersAndRecoversCompleteRecords",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "runnerCanForwardResultRowsToStrictTcmDto",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "acceptsExactDecimalAndEmptyWorkbooks",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "comparesReasonAndOptionalNotesIndependently",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsMissingAndDuplicateOperations",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsTextInsteadOfNumericAmount",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "rejectsWrongDecimalAndForeignResource",
        "status": "PASS",
        "message": ""
      },
      {
        "name": "requiresExactColumnNamesAndOrder",
        "status": "PASS",
        "message": ""
      }
    ],
    "configurationFailures": [],
    "cleanup": [
      {
        "name": "cleanupAfterMethod",
        "status": "PASS"
      },
      {
        "name": "cleanupAfterMethod",
        "status": "PASS"
      }
    ]
  }
}
```

# Фактичні TestNG результати

```json
[
  {
    "run": "recipient-only-dev-r1",
    "counts": {
      "PASS": 25
    },
    "configurationFailures": [],
    "tests": [
      {
        "method": "testDeactivateStorageHidesFromActiveNames",
        "status": "PASS",
        "durationMs": "5487",
        "parameters": [],
        "message": null
      },
      {
        "method": "testUnarchiveStorageRestoresActiveNames",
        "status": "PASS",
        "durationMs": "2590",
        "parameters": [],
        "message": null
      },
      {
        "method": "testDeactivatedNameCanBeReusedForNewStorage",
        "status": "PASS",
        "durationMs": "2180",
        "parameters": [],
        "message": null
      },
      {
        "method": "activeChildBlocksArchiveWithoutChangingRegions",
        "status": "PASS",
        "durationMs": "37245",
        "parameters": [],
        "message": null
      },
      {
        "method": "allRolesAreDeduplicatedAndPaginated",
        "status": "PASS",
        "durationMs": "10120",
        "parameters": [],
        "message": null
      },
      {
        "method": "concurrentArchivesDoNotLoseUnrelatedMemberships",
        "status": "PASS",
        "durationMs": "9121",
        "parameters": [],
        "message": null
      },
      {
        "method": "explicitAndDefaultKeepPreserveArchivedMemberships",
        "status": "PASS",
        "durationMs": "8593",
        "parameters": [
          "\n                KEEP_ALL\n              "
        ],
        "message": null
      },
      {
        "method": "explicitAndDefaultKeepPreserveArchivedMemberships",
        "status": "PASS",
        "durationMs": "6961",
        "parameters": [
          ""
        ],
        "message": null
      },
      {
        "method": "noRegionsArchivesNormally",
        "status": "PASS",
        "durationMs": "2248",
        "parameters": [],
        "message": null
      },
      {
        "method": "readerCanReadButCannotArchiveOrUnenroll",
        "status": "PASS",
        "durationMs": "39530",
        "parameters": [],
        "message": null
      },
      {
        "method": "recipientOnlyRegionsAreListedBeforeAndAfterArchive",
        "status": "PASS",
        "durationMs": "38811",
        "parameters": [],
        "message": null
      },
      {
        "method": "stockBlocksArchiveWithoutChangingRegions",
        "status": "PASS",
        "durationMs": "15621",
        "parameters": [],
        "message": null
      },
      {
        "method": "unenrollAllIsPersistedAuditedAndNotRestored",
        "status": "PASS",
        "durationMs": "12598",
        "parameters": [],
        "message": null
      },
      {
        "method": "archiveDialogUsesAgreedQuestionAndActionLabels",
        "status": "PASS",
        "durationMs": "14382",
        "parameters": [],
        "message": null
      },
      {
        "method": "bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks",
        "status": "PASS",
        "durationMs": "15235",
        "parameters": [
          "\n                KEEP_ALL\n              "
        ],
        "message": null
      },
      {
        "method": "bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks",
        "status": "PASS",
        "durationMs": "16874",
        "parameters": [
          "\n                UNENROLL_ALL\n              "
        ],
        "message": null
      },
      {
        "method": "cardShowsMergedRolesModeAndNavigableRegion",
        "status": "PASS",
        "durationMs": "12178",
        "parameters": [],
        "message": null
      },
      {
        "method": "emptyAndArchivedCardsKeepRegionSection",
        "status": "PASS",
        "durationMs": "9255",
        "parameters": [],
        "message": null
      },
      {
        "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
        "status": "PASS",
        "durationMs": "9608",
        "parameters": [
          "\n                card\n              "
        ],
        "message": null
      },
      {
        "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
        "status": "PASS",
        "durationMs": "12460",
        "parameters": [
          "\n                list\n              "
        ],
        "message": null
      },
      {
        "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
        "status": "PASS",
        "durationMs": "11538",
        "parameters": [
          "\n                hierarchy\n              "
        ],
        "message": null
      },
      {
        "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
        "status": "PASS",
        "durationMs": "10525",
        "parameters": [
          "\n                fly\n              "
        ],
        "message": null
      },
      {
        "method": "everyManualEntryShowsRegionsAndCancelDoesNotMutate",
        "status": "PASS",
        "durationMs": "11019",
        "parameters": [
          "\n                crew\n              "
        ],
        "message": null
      },
      {
        "method": "readerSeesRegionsWithoutMutationActions",
        "status": "PASS",
        "durationMs": "25511",
        "parameters": [],
        "message": null
      },
      {
        "method": "recipientOnlyRegionIsVisibleInCard",
        "status": "PASS",
        "durationMs": "23598",
        "parameters": [],
        "message": null
      }
    ]
  },
  {
    "run": "recipient-only-framework-r1",
    "counts": {
      "PASS": 158,
      "FAIL": 1
    },
    "configurationFailures": [],
    "tests": [
      {
        "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
        "status": "PASS",
        "durationMs": "42",
        "parameters": [],
        "message": null
      },
      {
        "method": "failedCreationIsNotCachedAsAUsableIdentity",
        "status": "PASS",
        "durationMs": "21",
        "parameters": [],
        "message": null
      },
      {
        "method": "legacyOverridesCannotSelectStandUsersOrLocations",
        "status": "PASS",
        "durationMs": "165",
        "parameters": [],
        "message": null
      },
      {
        "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
        "status": "PASS",
        "durationMs": "1672",
        "parameters": [],
        "message": null
      },
      {
        "method": "missingSetupFailsBeforeAnyStandFallback",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
        "status": "PASS",
        "durationMs": "9",
        "parameters": [],
        "message": null
      },
      {
        "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
        "status": "PASS",
        "durationMs": "44",
        "parameters": [],
        "message": null
      },
      {
        "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
        "status": "PASS",
        "durationMs": "18",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsExactWorkbook",
        "status": "PASS",
        "durationMs": "154",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsForeignMaterials",
        "status": "PASS",
        "durationMs": "88",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsForeignProducts",
        "status": "PASS",
        "durationMs": "113",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingPerUnitHeader",
        "status": "PASS",
        "durationMs": "181",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsTextInsteadOfNumber",
        "status": "PASS",
        "durationMs": "172",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsUnmultipliedQuantity",
        "status": "PASS",
        "durationMs": "203",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsWrongDescription",
        "status": "PASS",
        "durationMs": "165",
        "parameters": [],
        "message": null
      },
      {
        "method": "battalionParentPoolUsesGeneratedLocations",
        "status": "PASS",
        "durationMs": "186",
        "parameters": [],
        "message": null
      },
      {
        "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
        "status": "PASS",
        "durationMs": "56",
        "parameters": [],
        "message": null
      },
      {
        "method": "tsukProfilesUseSharedParentPool",
        "status": "PASS",
        "durationMs": "10",
        "parameters": [],
        "message": null
      },
      {
        "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
        "status": "FAIL",
        "durationMs": "1418",
        "parameters": [],
        "message": "\n              [Runnable ERP test classes missing from regression.xml] \nExpecting empty but was: [\"com.erp.tests.functional.resource.ResourceInvoiceNamesApiTest\"]\n            "
      },
      {
        "method": "emptyNewSuiteDoesNotImportOldPass",
        "status": "PASS",
        "durationMs": "38",
        "parameters": [
          "\n                org.testng.TestRunner@46a6368f\n              "
        ],
        "message": null
      },
      {
        "method": "preservesExplicitRunnerId",
        "status": "PASS",
        "durationMs": "544",
        "parameters": [
          "\n                org.testng.TestRunner@46a6368f\n              "
        ],
        "message": null
      },
      {
        "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
        "status": "PASS",
        "durationMs": "24",
        "parameters": [
          "\n                org.testng.TestRunner@46a6368f\n              "
        ],
        "message": null
      },
      {
        "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
        "status": "PASS",
        "durationMs": "163",
        "parameters": [
          "\n                org.testng.TestRunner@46a6368f\n              "
        ],
        "message": null
      },
      {
        "method": "businessUnitOwnerNeedsNoAdditionalGrant",
        "status": "PASS",
        "durationMs": "677",
        "parameters": [],
        "message": null
      },
      {
        "method": "catalogDefinesEveryBusinessRole",
        "status": "PASS",
        "durationMs": "52",
        "parameters": [],
        "message": null
      },
      {
        "method": "orderAdminMappingUsesExactDevRoleName",
        "status": "PASS",
        "durationMs": "11",
        "parameters": [],
        "message": null
      },
      {
        "method": "productionGroupDirectorUsesExactRole",
        "status": "PASS",
        "durationMs": "14",
        "parameters": [],
        "message": null
      },
      {
        "method": "projectOwnerMappingUsesGranularPermissions",
        "status": "PASS",
        "durationMs": "7",
        "parameters": [],
        "message": null
      },
      {
        "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
        "status": "PASS",
        "durationMs": "15",
        "parameters": [],
        "message": null
      },
      {
        "method": "testCaseMetadataCarriesBusinessRoles",
        "status": "PASS",
        "durationMs": "64",
        "parameters": [],
        "message": null
      },
      {
        "method": "unitKomirnikMappingIsCentralized",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "compositeUsesEachPartMultiplierAndOneInitiator",
        "status": "PASS",
        "durationMs": "54",
        "parameters": [],
        "message": null
      },
      {
        "method": "pmTakesPriorityOverItsSbsParent",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
        "status": "PASS",
        "durationMs": "4",
        "parameters": [],
        "message": null
      },
      {
        "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
        "status": "PASS",
        "durationMs": "4",
        "parameters": [],
        "message": null
      },
      {
        "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
        "status": "PASS",
        "durationMs": "3",
        "parameters": [],
        "message": null
      },
      {
        "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
        "status": "PASS",
        "durationMs": "7074",
        "parameters": [],
        "message": null
      },
      {
        "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
        "status": "PASS",
        "durationMs": "1395",
        "parameters": [],
        "message": null
      },
      {
        "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
        "status": "PASS",
        "durationMs": "33",
        "parameters": [],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "9898",
        "parameters": [
          "\n                JSON\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "2288",
        "parameters": [
          "\n                POST\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1243",
        "parameters": [
          "\n                PUT\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1331",
        "parameters": [
          "\n                FILE\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1233",
        "parameters": [
          "\n                JSON_FILE\n              "
        ],
        "message": null
      },
      {
        "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "117",
        "parameters": [
          "\n                JSON\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "116",
        "parameters": [
          "\n                POST\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "96",
        "parameters": [
          "\n                PUT\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "120",
        "parameters": [
          "\n                FILE\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "181",
        "parameters": [
          "\n                JSON_FILE\n              "
        ],
        "message": null
      },
      {
        "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "durationMs": "5057",
        "parameters": [
          "\n                false\n              "
        ],
        "message": null
      },
      {
        "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "durationMs": "321",
        "parameters": [
          "\n                true\n              "
        ],
        "message": null
      },
      {
        "method": "connectionFailureKeepsItsOriginalCause",
        "status": "PASS",
        "durationMs": "15",
        "parameters": [],
        "message": null
      },
      {
        "method": "enabledHealthyIntegrationRuns",
        "status": "PASS",
        "durationMs": "13",
        "parameters": [],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "23",
        "parameters": [
          "\n                403\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "29",
        "parameters": [
          "\n                404\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "16",
        "parameters": [
          "\n                500\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "14",
        "parameters": [
          "\n                201\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "22",
        "parameters": [
          "\n                200\n              ",
          "\n                <html>login</html>\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "12",
        "parameters": [
          "\n                200\n              ",
          "\n                not json\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "7",
        "parameters": [
          "\n                200\n              ",
          "\n                \n              "
        ],
        "message": null
      },
      {
        "method": "explicitlyDisabledIntegrationDoesNotProbe",
        "status": "PASS",
        "durationMs": "11",
        "parameters": [],
        "message": null
      },
      {
        "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
        "status": "PASS",
        "durationMs": "12",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsDecimalsZeroesAndSeparateUnits",
        "status": "PASS",
        "durationMs": "910",
        "parameters": [],
        "message": null
      },
      {
        "method": "primaryUsageIsIndependentOfLiveStock",
        "status": "PASS",
        "durationMs": "465",
        "parameters": [],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "396",
        "parameters": [
          "\n                missing row\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "450",
        "parameters": [
          "\n                extra row\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "490",
        "parameters": [
          "\n                wrong usage total\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "254",
        "parameters": [
          "\n                text SBS number\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "206",
        "parameters": [
          "\n                swapped usage groups\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "384",
        "parameters": [
          "\n                wrong PM total\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "387",
        "parameters": [
          "\n                wrong category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "389",
        "parameters": [
          "\n                missing row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "268",
        "parameters": [
          "\n                extra row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "342",
        "parameters": [
          "\n                wrong total\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "542",
        "parameters": [
          "\n                text number\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "226",
        "parameters": [
          "\n                swapped sheets\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "206",
        "parameters": [
          "\n                wrong category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "310",
        "parameters": [
          "\n                wrong resource amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "312",
        "parameters": [
          "\n                swapped usage groups\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "223",
        "parameters": [
          "\n                wrong PM total\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "238",
        "parameters": [
          "\n                text SBS number\n              "
        ],
        "message": null
      },
      {
        "method": "acceptsCorrectRowsWithReorderedColumns",
        "status": "PASS",
        "durationMs": "1465",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "81",
        "parameters": [
          "\n                missing-header\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "70",
        "parameters": [
          "\n                duplicate-header\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "80",
        "parameters": [
          "\n                swapped-kind\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "86",
        "parameters": [
          "\n                swapped-affiliation\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "76",
        "parameters": [
          "\n                duplicate-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "82",
        "parameters": [
          "\n                foreign-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "72",
        "parameters": [
          "\n                missing-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "79",
        "parameters": [
          "\n                text-amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "81",
        "parameters": [
          "\n                wrong-amount\n              "
        ],
        "message": null
      },
      {
        "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
        "status": "PASS",
        "durationMs": "246",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsGlobalExportAndChecksOwnedSubset",
        "status": "PASS",
        "durationMs": "208",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
        "status": "PASS",
        "durationMs": "63",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingDuplicateForeignOrStaleRows",
        "status": "PASS",
        "durationMs": "540",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsUnfilteredRowsInEmptyExport",
        "status": "PASS",
        "durationMs": "102",
        "parameters": [],
        "message": null
      },
      {
        "method": "existingSingleOutputRequestUsesCurrentWireFields",
        "status": "PASS",
        "durationMs": "88",
        "parameters": [],
        "message": null
      },
      {
        "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
        "status": "PASS",
        "durationMs": "97",
        "parameters": [],
        "message": null
      },
      {
        "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
        "status": "PASS",
        "durationMs": "49",
        "parameters": [],
        "message": null
      },
      {
        "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "legacyPerLocationPermissionsRemainSupported",
        "status": "PASS",
        "durationMs": "7",
        "parameters": [],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "21",
        "parameters": [
          "\n                403\n              ",
          "\n                text/plain\n              ",
          "\n                Forbidden\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [
          "\n                404\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":[]}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [
          "\n                500\n              ",
          "\n                text/html\n              ",
          "\n                <html>Unavailable</html>\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "9",
        "parameters": [
          "\n                500\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":[]}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [
          "\n                200\n              ",
          "\n                text/html\n              ",
          "\n                <html>Login</html>\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "72",
        "parameters": [
          "\n                200\n              ",
          "\n                application/json\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "48",
        "parameters": [
          "\n                200\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":null}\n              "
        ],
        "message": null
      },
      {
        "method": "missingResponseIsAnError",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "validEmptyPageRepresentsZeroStock",
        "status": "PASS",
        "durationMs": "131",
        "parameters": [],
        "message": null
      },
      {
        "method": "numericCountCannotHideTextAmountInAnyRow",
        "status": "PASS",
        "durationMs": "5647",
        "parameters": [],
        "message": null
      },
      {
        "method": "selectsNamedColumnAndChecksEveryAmount",
        "status": "PASS",
        "durationMs": "255",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
        "status": "PASS",
        "durationMs": "260",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
        "status": "PASS",
        "durationMs": "124",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "78",
        "parameters": [
          "\n                empty\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "73",
        "parameters": [
          "\n                duplicate\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "122",
        "parameters": [
          "\n                date\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "73",
        "parameters": [
          "\n                location\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "111",
        "parameters": [
          "\n                resource\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "97",
        "parameters": [
          "\n                category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "119",
        "parameters": [
          "\n                amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "110",
        "parameters": [
          "\n                text amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "110",
        "parameters": [
          "\n                notes\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "123",
        "parameters": [
          "\n                missing header\n              "
        ],
        "message": null
      },
      {
        "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
        "status": "PASS",
        "durationMs": "70",
        "parameters": [],
        "message": null
      },
      {
        "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
        "status": "PASS",
        "durationMs": "98",
        "parameters": [],
        "message": null
      },
      {
        "method": "writeOffRejectsResponseThatLostBatchIdentity",
        "status": "PASS",
        "durationMs": "10",
        "parameters": [],
        "message": null
      },
      {
        "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
        "status": "PASS",
        "durationMs": "140",
        "parameters": [],
        "message": null
      },
      {
        "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
        "status": "PASS",
        "durationMs": "4979",
        "parameters": [],
        "message": null
      },
      {
        "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
        "status": "PASS",
        "durationMs": "923",
        "parameters": [],
        "message": null
      },
      {
        "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
        "status": "PASS",
        "durationMs": "118",
        "parameters": [],
        "message": null
      },
      {
        "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
        "status": "PASS",
        "durationMs": "149",
        "parameters": [],
        "message": null
      },
      {
        "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
        "status": "PASS",
        "durationMs": "128",
        "parameters": [],
        "message": null
      },
      {
        "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
        "status": "PASS",
        "durationMs": "194",
        "parameters": [],
        "message": null
      },
      {
        "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
        "status": "PASS",
        "durationMs": "208",
        "parameters": [],
        "message": null
      },
      {
        "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
        "status": "PASS",
        "durationMs": "77",
        "parameters": [],
        "message": null
      },
      {
        "method": "trackedCleanupArchivesChildBeforeItsParent",
        "status": "PASS",
        "durationMs": "153",
        "parameters": [],
        "message": null
      },
      {
        "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
        "status": "PASS",
        "durationMs": "453",
        "parameters": [],
        "message": null
      },
      {
        "method": "concurrentAppendsProduceCompleteRecords",
        "status": "PASS",
        "durationMs": "2517",
        "parameters": [],
        "message": null
      },
      {
        "method": "defaultPathsAreIsolatedByRunId",
        "status": "PASS",
        "durationMs": "92",
        "parameters": [],
        "message": null
      },
      {
        "method": "deliveryMarkerBelongsToItsRun",
        "status": "PASS",
        "durationMs": "94",
        "parameters": [],
        "message": null
      },
      {
        "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
        "status": "PASS",
        "durationMs": "82",
        "parameters": [],
        "message": null
      },
      {
        "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
        "status": "PASS",
        "durationMs": "105",
        "parameters": [],
        "message": null
      },
      {
        "method": "runnerCanForwardResultRowsToStrictTcmDto",
        "status": "PASS",
        "durationMs": "388",
        "parameters": [],
        "message": null
      },
      {
        "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
        "status": "PASS",
        "durationMs": "154",
        "parameters": [],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "2628",
        "parameters": [
          "\n                resourceId\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "155",
        "parameters": [
          "\n                amount\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "71",
        "parameters": [
          "\n                defaultFlag\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "86",
        "parameters": [
          "\n                version\n              "
        ],
        "message": null
      },
      {
        "method": "readsStillRequirePopulatedMetadata",
        "status": "PASS",
        "durationMs": "54",
        "parameters": [],
        "message": null
      },
      {
        "method": "updateAcceptsResourceReferences",
        "status": "PASS",
        "durationMs": "64",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsExactDecimalAndEmptyWorkbooks",
        "status": "PASS",
        "durationMs": "200",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingAndDuplicateOperations",
        "status": "PASS",
        "durationMs": "138",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsTextInsteadOfNumericAmount",
        "status": "PASS",
        "durationMs": "61",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsWrongDecimalAndForeignResource",
        "status": "PASS",
        "durationMs": "151",
        "parameters": [],
        "message": null
      }
    ]
  },
  {
    "run": "recipient-only-framework-r2",
    "counts": {
      "PASS": 159
    },
    "configurationFailures": [],
    "tests": [
      {
        "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
        "status": "PASS",
        "durationMs": "60",
        "parameters": [],
        "message": null
      },
      {
        "method": "failedCreationIsNotCachedAsAUsableIdentity",
        "status": "PASS",
        "durationMs": "36",
        "parameters": [],
        "message": null
      },
      {
        "method": "legacyOverridesCannotSelectStandUsersOrLocations",
        "status": "PASS",
        "durationMs": "89",
        "parameters": [],
        "message": null
      },
      {
        "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
        "status": "PASS",
        "durationMs": "2890",
        "parameters": [],
        "message": null
      },
      {
        "method": "missingSetupFailsBeforeAnyStandFallback",
        "status": "PASS",
        "durationMs": "10",
        "parameters": [],
        "message": null
      },
      {
        "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
        "status": "PASS",
        "durationMs": "14",
        "parameters": [],
        "message": null
      },
      {
        "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
        "status": "PASS",
        "durationMs": "63",
        "parameters": [],
        "message": null
      },
      {
        "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
        "status": "PASS",
        "durationMs": "169",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsExactWorkbook",
        "status": "PASS",
        "durationMs": "139",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsForeignMaterials",
        "status": "PASS",
        "durationMs": "50",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsForeignProducts",
        "status": "PASS",
        "durationMs": "52",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingPerUnitHeader",
        "status": "PASS",
        "durationMs": "52",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsTextInsteadOfNumber",
        "status": "PASS",
        "durationMs": "45",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsUnmultipliedQuantity",
        "status": "PASS",
        "durationMs": "61",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsWrongDescription",
        "status": "PASS",
        "durationMs": "59",
        "parameters": [],
        "message": null
      },
      {
        "method": "battalionParentPoolUsesGeneratedLocations",
        "status": "PASS",
        "durationMs": "162",
        "parameters": [],
        "message": null
      },
      {
        "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
        "status": "PASS",
        "durationMs": "78",
        "parameters": [],
        "message": null
      },
      {
        "method": "tsukProfilesUseSharedParentPool",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
        "status": "PASS",
        "durationMs": "1023",
        "parameters": [],
        "message": null
      },
      {
        "method": "emptyNewSuiteDoesNotImportOldPass",
        "status": "PASS",
        "durationMs": "49",
        "parameters": [
          "\n                org.testng.TestRunner@7d726fa1\n              "
        ],
        "message": null
      },
      {
        "method": "preservesExplicitRunnerId",
        "status": "PASS",
        "durationMs": "417",
        "parameters": [
          "\n                org.testng.TestRunner@7d726fa1\n              "
        ],
        "message": null
      },
      {
        "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
        "status": "PASS",
        "durationMs": "37",
        "parameters": [
          "\n                org.testng.TestRunner@7d726fa1\n              "
        ],
        "message": null
      },
      {
        "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
        "status": "PASS",
        "durationMs": "196",
        "parameters": [
          "\n                org.testng.TestRunner@7d726fa1\n              "
        ],
        "message": null
      },
      {
        "method": "businessUnitOwnerNeedsNoAdditionalGrant",
        "status": "PASS",
        "durationMs": "666",
        "parameters": [],
        "message": null
      },
      {
        "method": "catalogDefinesEveryBusinessRole",
        "status": "PASS",
        "durationMs": "88",
        "parameters": [],
        "message": null
      },
      {
        "method": "orderAdminMappingUsesExactDevRoleName",
        "status": "PASS",
        "durationMs": "24",
        "parameters": [],
        "message": null
      },
      {
        "method": "productionGroupDirectorUsesExactRole",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "projectOwnerMappingUsesGranularPermissions",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
        "status": "PASS",
        "durationMs": "11",
        "parameters": [],
        "message": null
      },
      {
        "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "testCaseMetadataCarriesBusinessRoles",
        "status": "PASS",
        "durationMs": "57",
        "parameters": [],
        "message": null
      },
      {
        "method": "unitKomirnikMappingIsCentralized",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "compositeUsesEachPartMultiplierAndOneInitiator",
        "status": "PASS",
        "durationMs": "60",
        "parameters": [],
        "message": null
      },
      {
        "method": "pmTakesPriorityOverItsSbsParent",
        "status": "PASS",
        "durationMs": "4",
        "parameters": [],
        "message": null
      },
      {
        "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [],
        "message": null
      },
      {
        "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
        "status": "PASS",
        "durationMs": "12",
        "parameters": [],
        "message": null
      },
      {
        "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
        "status": "PASS",
        "durationMs": "3",
        "parameters": [],
        "message": null
      },
      {
        "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
        "status": "PASS",
        "durationMs": "4060",
        "parameters": [],
        "message": null
      },
      {
        "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
        "status": "PASS",
        "durationMs": "1123",
        "parameters": [],
        "message": null
      },
      {
        "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
        "status": "PASS",
        "durationMs": "72",
        "parameters": [],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "9974",
        "parameters": [
          "\n                JSON\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1885",
        "parameters": [
          "\n                POST\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1209",
        "parameters": [
          "\n                PUT\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1153",
        "parameters": [
          "\n                FILE\n              "
        ],
        "message": null
      },
      {
        "method": "allRequestTypesRespectTheConfiguredTimeout",
        "status": "PASS",
        "durationMs": "1139",
        "parameters": [
          "\n                JSON_FILE\n              "
        ],
        "message": null
      },
      {
        "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
        "status": "PASS",
        "durationMs": "10",
        "parameters": [],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "69",
        "parameters": [
          "\n                JSON\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "55",
        "parameters": [
          "\n                POST\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "65",
        "parameters": [
          "\n                PUT\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "69",
        "parameters": [
          "\n                FILE\n              "
        ],
        "message": null
      },
      {
        "method": "preservesJsonAndMultipartPayloads",
        "status": "PASS",
        "durationMs": "65",
        "parameters": [
          "\n                JSON_FILE\n              "
        ],
        "message": null
      },
      {
        "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "durationMs": "4246",
        "parameters": [
          "\n                false\n              "
        ],
        "message": null
      },
      {
        "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
        "status": "PASS",
        "durationMs": "188",
        "parameters": [
          "\n                true\n              "
        ],
        "message": null
      },
      {
        "method": "connectionFailureKeepsItsOriginalCause",
        "status": "PASS",
        "durationMs": "117",
        "parameters": [],
        "message": null
      },
      {
        "method": "enabledHealthyIntegrationRuns",
        "status": "PASS",
        "durationMs": "23",
        "parameters": [],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "33",
        "parameters": [
          "\n                403\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "9",
        "parameters": [
          "\n                404\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "79",
        "parameters": [
          "\n                500\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "10",
        "parameters": [
          "\n                201\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "16",
        "parameters": [
          "\n                200\n              ",
          "\n                <html>login</html>\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "13",
        "parameters": [
          "\n                200\n              ",
          "\n                not json\n              "
        ],
        "message": null
      },
      {
        "method": "enabledIntegrationFailuresNeverBecomeSkips",
        "status": "PASS",
        "durationMs": "34",
        "parameters": [
          "\n                200\n              ",
          "\n                \n              "
        ],
        "message": null
      },
      {
        "method": "explicitlyDisabledIntegrationDoesNotProbe",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
        "status": "PASS",
        "durationMs": "12",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsDecimalsZeroesAndSeparateUnits",
        "status": "PASS",
        "durationMs": "649",
        "parameters": [],
        "message": null
      },
      {
        "method": "primaryUsageIsIndependentOfLiveStock",
        "status": "PASS",
        "durationMs": "587",
        "parameters": [],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "453",
        "parameters": [
          "\n                missing row\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "432",
        "parameters": [
          "\n                extra row\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "479",
        "parameters": [
          "\n                wrong usage total\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "469",
        "parameters": [
          "\n                text SBS number\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "328",
        "parameters": [
          "\n                swapped usage groups\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "246",
        "parameters": [
          "\n                wrong PM total\n              "
        ],
        "message": null
      },
      {
        "method": "primaryUsageRejectsIncorrectCells",
        "status": "PASS",
        "durationMs": "435",
        "parameters": [
          "\n                wrong category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "483",
        "parameters": [
          "\n                missing row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "586",
        "parameters": [
          "\n                extra row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "554",
        "parameters": [
          "\n                wrong total\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "638",
        "parameters": [
          "\n                text number\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "97",
        "parameters": [
          "\n                swapped sheets\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "195",
        "parameters": [
          "\n                wrong category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "234",
        "parameters": [
          "\n                wrong resource amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "247",
        "parameters": [
          "\n                swapped usage groups\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "308",
        "parameters": [
          "\n                wrong PM total\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsBrokenExport",
        "status": "PASS",
        "durationMs": "190",
        "parameters": [
          "\n                text SBS number\n              "
        ],
        "message": null
      },
      {
        "method": "acceptsCorrectRowsWithReorderedColumns",
        "status": "PASS",
        "durationMs": "2505",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "73",
        "parameters": [
          "\n                missing-header\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "114",
        "parameters": [
          "\n                duplicate-header\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "177",
        "parameters": [
          "\n                swapped-kind\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "188",
        "parameters": [
          "\n                swapped-affiliation\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "162",
        "parameters": [
          "\n                duplicate-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "139",
        "parameters": [
          "\n                foreign-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "136",
        "parameters": [
          "\n                missing-row\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "106",
        "parameters": [
          "\n                text-amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptedExport",
        "status": "PASS",
        "durationMs": "91",
        "parameters": [
          "\n                wrong-amount\n              "
        ],
        "message": null
      },
      {
        "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
        "status": "PASS",
        "durationMs": "129",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsGlobalExportAndChecksOwnedSubset",
        "status": "PASS",
        "durationMs": "120",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
        "status": "PASS",
        "durationMs": "91",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingDuplicateForeignOrStaleRows",
        "status": "PASS",
        "durationMs": "510",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsUnfilteredRowsInEmptyExport",
        "status": "PASS",
        "durationMs": "84",
        "parameters": [],
        "message": null
      },
      {
        "method": "existingSingleOutputRequestUsesCurrentWireFields",
        "status": "PASS",
        "durationMs": "91",
        "parameters": [],
        "message": null
      },
      {
        "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
        "status": "PASS",
        "durationMs": "165",
        "parameters": [],
        "message": null
      },
      {
        "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
        "status": "PASS",
        "durationMs": "50",
        "parameters": [],
        "message": null
      },
      {
        "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "legacyPerLocationPermissionsRemainSupported",
        "status": "PASS",
        "durationMs": "14",
        "parameters": [],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "22",
        "parameters": [
          "\n                403\n              ",
          "\n                text/plain\n              ",
          "\n                Forbidden\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [
          "\n                404\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":[]}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "4",
        "parameters": [
          "\n                500\n              ",
          "\n                text/html\n              ",
          "\n                <html>Unavailable</html>\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [
          "\n                500\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":[]}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "8",
        "parameters": [
          "\n                200\n              ",
          "\n                text/html\n              ",
          "\n                <html>Login</html>\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "79",
        "parameters": [
          "\n                200\n              ",
          "\n                application/json\n              ",
          "\n                {}\n              "
        ],
        "message": null
      },
      {
        "method": "failuresCannotBecomeZeroStock",
        "status": "PASS",
        "durationMs": "56",
        "parameters": [
          "\n                200\n              ",
          "\n                application/json\n              ",
          "\n                {\"content\":null}\n              "
        ],
        "message": null
      },
      {
        "method": "missingResponseIsAnError",
        "status": "PASS",
        "durationMs": "5",
        "parameters": [],
        "message": null
      },
      {
        "method": "validEmptyPageRepresentsZeroStock",
        "status": "PASS",
        "durationMs": "114",
        "parameters": [],
        "message": null
      },
      {
        "method": "numericCountCannotHideTextAmountInAnyRow",
        "status": "PASS",
        "durationMs": "6079",
        "parameters": [],
        "message": null
      },
      {
        "method": "selectsNamedColumnAndChecksEveryAmount",
        "status": "PASS",
        "durationMs": "145",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
        "status": "PASS",
        "durationMs": "184",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
        "status": "PASS",
        "durationMs": "121",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "107",
        "parameters": [
          "\n                empty\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "93",
        "parameters": [
          "\n                duplicate\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "95",
        "parameters": [
          "\n                date\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "83",
        "parameters": [
          "\n                location\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "93",
        "parameters": [
          "\n                resource\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "64",
        "parameters": [
          "\n                category\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "109",
        "parameters": [
          "\n                amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "108",
        "parameters": [
          "\n                text amount\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "76",
        "parameters": [
          "\n                notes\n              "
        ],
        "message": null
      },
      {
        "method": "rejectsCorruptOrUnfilteredExport",
        "status": "PASS",
        "durationMs": "120",
        "parameters": [
          "\n                missing header\n              "
        ],
        "message": null
      },
      {
        "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
        "status": "PASS",
        "durationMs": "6",
        "parameters": [],
        "message": null
      },
      {
        "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
        "status": "PASS",
        "durationMs": "87",
        "parameters": [],
        "message": null
      },
      {
        "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
        "status": "PASS",
        "durationMs": "130",
        "parameters": [],
        "message": null
      },
      {
        "method": "writeOffRejectsResponseThatLostBatchIdentity",
        "status": "PASS",
        "durationMs": "27",
        "parameters": [],
        "message": null
      },
      {
        "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
        "status": "PASS",
        "durationMs": "182",
        "parameters": [],
        "message": null
      },
      {
        "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
        "status": "PASS",
        "durationMs": "3610",
        "parameters": [],
        "message": null
      },
      {
        "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
        "status": "PASS",
        "durationMs": "764",
        "parameters": [],
        "message": null
      },
      {
        "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
        "status": "PASS",
        "durationMs": "91",
        "parameters": [],
        "message": null
      },
      {
        "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
        "status": "PASS",
        "durationMs": "223",
        "parameters": [],
        "message": null
      },
      {
        "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
        "status": "PASS",
        "durationMs": "271",
        "parameters": [],
        "message": null
      },
      {
        "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
        "status": "PASS",
        "durationMs": "199",
        "parameters": [],
        "message": null
      },
      {
        "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
        "status": "PASS",
        "durationMs": "270",
        "parameters": [],
        "message": null
      },
      {
        "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
        "status": "PASS",
        "durationMs": "112",
        "parameters": [],
        "message": null
      },
      {
        "method": "trackedCleanupArchivesChildBeforeItsParent",
        "status": "PASS",
        "durationMs": "167",
        "parameters": [],
        "message": null
      },
      {
        "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
        "status": "PASS",
        "durationMs": "547",
        "parameters": [],
        "message": null
      },
      {
        "method": "concurrentAppendsProduceCompleteRecords",
        "status": "PASS",
        "durationMs": "3531",
        "parameters": [],
        "message": null
      },
      {
        "method": "defaultPathsAreIsolatedByRunId",
        "status": "PASS",
        "durationMs": "343",
        "parameters": [],
        "message": null
      },
      {
        "method": "deliveryMarkerBelongsToItsRun",
        "status": "PASS",
        "durationMs": "215",
        "parameters": [],
        "message": null
      },
      {
        "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
        "status": "PASS",
        "durationMs": "138",
        "parameters": [],
        "message": null
      },
      {
        "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
        "status": "PASS",
        "durationMs": "106",
        "parameters": [],
        "message": null
      },
      {
        "method": "runnerCanForwardResultRowsToStrictTcmDto",
        "status": "PASS",
        "durationMs": "397",
        "parameters": [],
        "message": null
      },
      {
        "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
        "status": "PASS",
        "durationMs": "126",
        "parameters": [],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "3311",
        "parameters": [
          "\n                resourceId\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "185",
        "parameters": [
          "\n                amount\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "159",
        "parameters": [
          "\n                defaultFlag\n              "
        ],
        "message": null
      },
      {
        "method": "mutationStillRejectsBrokenBusinessFields",
        "status": "PASS",
        "durationMs": "73",
        "parameters": [
          "\n                version\n              "
        ],
        "message": null
      },
      {
        "method": "readsStillRequirePopulatedMetadata",
        "status": "PASS",
        "durationMs": "69",
        "parameters": [],
        "message": null
      },
      {
        "method": "updateAcceptsResourceReferences",
        "status": "PASS",
        "durationMs": "70",
        "parameters": [],
        "message": null
      },
      {
        "method": "acceptsExactDecimalAndEmptyWorkbooks",
        "status": "PASS",
        "durationMs": "224",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsMissingAndDuplicateOperations",
        "status": "PASS",
        "durationMs": "237",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsTextInsteadOfNumericAmount",
        "status": "PASS",
        "durationMs": "73",
        "parameters": [],
        "message": null
      },
      {
        "method": "rejectsWrongDecimalAndForeignResource",
        "status": "PASS",
        "durationMs": "145",
        "parameters": [],
        "message": null
      }
    ]
  }
]
```

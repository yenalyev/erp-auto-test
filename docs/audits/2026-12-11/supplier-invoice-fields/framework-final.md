# Framework final verification

191 PASS / 0 FAIL / 0 SKIP. RegressionSuiteCompletenessTest: PASS.

```json
{
  "summary": {
    "ignored": "0",
    "total": "191",
    "passed": "191",
    "failed": "0",
    "skipped": "0"
  },
  "classes": [
    {
      "class": "com.erp.tests.framework.TcmReportListenerTest",
      "tests": [
        {
          "method": "emptyNewSuiteDoesNotImportOldPass",
          "status": "PASS"
        },
        {
          "method": "preservesExplicitRunnerId",
          "status": "PASS"
        },
        {
          "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
          "status": "PASS"
        },
        {
          "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "tests": [
        {
          "method": "businessUnitOwnerNeedsNoAdditionalGrant",
          "status": "PASS"
        },
        {
          "method": "catalogDefinesEveryBusinessRole",
          "status": "PASS"
        },
        {
          "method": "orderAdminMappingUsesExactDevRoleName",
          "status": "PASS"
        },
        {
          "method": "productionGroupDirectorUsesExactRole",
          "status": "PASS"
        },
        {
          "method": "projectOwnerMappingUsesGranularPermissions",
          "status": "PASS"
        },
        {
          "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
          "status": "PASS"
        },
        {
          "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
          "status": "PASS"
        },
        {
          "method": "testCaseMetadataCarriesBusinessRoles",
          "status": "PASS"
        },
        {
          "method": "unitKomirnikMappingIsCentralized",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.ForBossReportContractTest",
      "tests": [
        {
          "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
          "status": "PASS"
        },
        {
          "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
          "status": "PASS"
        },
        {
          "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "tests": [
        {
          "method": "allRequestTypesRespectTheConfiguredTimeout",
          "status": "PASS"
        },
        {
          "method": "allRequestTypesRespectTheConfiguredTimeout",
          "status": "PASS"
        },
        {
          "method": "allRequestTypesRespectTheConfiguredTimeout",
          "status": "PASS"
        },
        {
          "method": "allRequestTypesRespectTheConfiguredTimeout",
          "status": "PASS"
        },
        {
          "method": "allRequestTypesRespectTheConfiguredTimeout",
          "status": "PASS"
        },
        {
          "method": "enforcesBotGzipLimitOnDecodedBytes",
          "status": "PASS"
        },
        {
          "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
          "status": "PASS"
        },
        {
          "method": "preservesJsonAndMultipartPayloads",
          "status": "PASS"
        },
        {
          "method": "preservesJsonAndMultipartPayloads",
          "status": "PASS"
        },
        {
          "method": "preservesJsonAndMultipartPayloads",
          "status": "PASS"
        },
        {
          "method": "preservesJsonAndMultipartPayloads",
          "status": "PASS"
        },
        {
          "method": "preservesJsonAndMultipartPayloads",
          "status": "PASS"
        },
        {
          "method": "readsBotGzipResponseLargerThanTwentyMiB",
          "status": "PASS"
        },
        {
          "method": "readsBotRelocationsUsingPagedEndpointContract",
          "status": "PASS"
        },
        {
          "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
          "status": "PASS"
        },
        {
          "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "tests": [
        {
          "method": "connectionFailureKeepsItsOriginalCause",
          "status": "PASS"
        },
        {
          "method": "enabledHealthyIntegrationRuns",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "enabledIntegrationFailuresNeverBecomeSkips",
          "status": "PASS"
        },
        {
          "method": "explicitlyDisabledIntegrationDoesNotProbe",
          "status": "PASS"
        },
        {
          "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.RemainderExportContractTest",
      "tests": [
        {
          "method": "acceptsCorrectRowsWithReorderedColumns",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptedExport",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.DefectExportContractTest",
      "tests": [
        {
          "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
          "status": "PASS"
        },
        {
          "method": "acceptsGlobalExportAndChecksOwnedSubset",
          "status": "PASS"
        },
        {
          "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
          "status": "PASS"
        },
        {
          "method": "rejectsMissingDuplicateForeignOrStaleRows",
          "status": "PASS"
        },
        {
          "method": "rejectsUnfilteredRowsInEmptyExport",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.ProductionRunContractTest",
      "tests": [
        {
          "method": "existingSingleOutputRequestUsesCurrentWireFields",
          "status": "PASS"
        },
        {
          "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "tests": [
        {
          "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
          "status": "PASS"
        },
        {
          "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
          "status": "PASS"
        },
        {
          "method": "legacyPerLocationPermissionsRemainSupported",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.BatchIdentityContractTest",
      "tests": [
        {
          "method": "repeatedStockSeedingUsesDistinctNewExternalBatches",
          "status": "PASS"
        },
        {
          "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
          "status": "PASS"
        },
        {
          "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
          "status": "PASS"
        },
        {
          "method": "writeOffRejectsResponseThatLostBatchIdentity",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.TechMapUpdateContractTest",
      "tests": [
        {
          "method": "createForExplicitLocationEnablesAndBindsOnlyThatLocation",
          "status": "PASS"
        },
        {
          "method": "createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest",
          "status": "PASS"
        },
        {
          "method": "editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback",
          "status": "PASS"
        },
        {
          "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
          "status": "PASS"
        },
        {
          "method": "mapRequestsSerializeUsageWithoutInventoryFields",
          "status": "PASS"
        },
        {
          "method": "mutationStillRejectsBrokenBusinessFields",
          "status": "PASS"
        },
        {
          "method": "mutationStillRejectsBrokenBusinessFields",
          "status": "PASS"
        },
        {
          "method": "mutationStillRejectsBrokenBusinessFields",
          "status": "PASS"
        },
        {
          "method": "mutationStillRejectsBrokenBusinessFields",
          "status": "PASS"
        },
        {
          "method": "readsStillRequirePopulatedMetadata",
          "status": "PASS"
        },
        {
          "method": "updateAcceptsResourceReferences",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "tests": [
        {
          "method": "doesNotRetryFastCallbackRejection",
          "status": "PASS"
        },
        {
          "method": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
          "status": "PASS"
        },
        {
          "method": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
          "status": "PASS"
        },
        {
          "method": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.EquipmentCreateContractTest",
      "tests": [
        {
          "method": "endpointMappingPreservesKitSpecifications",
          "status": "PASS"
        },
        {
          "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
          "status": "PASS"
        },
        {
          "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
          "status": "PASS"
        },
        {
          "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
          "status": "PASS"
        },
        {
          "method": "groupFixtureStillChecksTheRequestedCount",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "rejectsMalformedCreationResponses",
          "status": "PASS"
        },
        {
          "method": "singleFixtureReadsTheCreatedUnit",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.RuntimeTestDataTest",
      "tests": [
        {
          "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
          "status": "PASS"
        },
        {
          "method": "failedCreationIsNotCachedAsAUsableIdentity",
          "status": "PASS"
        },
        {
          "method": "legacyOverridesCannotSelectStandUsersOrLocations",
          "status": "PASS"
        },
        {
          "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
          "status": "PASS"
        },
        {
          "method": "missingSetupFailsBeforeAnyStandFallback",
          "status": "PASS"
        },
        {
          "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
          "status": "PASS"
        },
        {
          "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
          "status": "PASS"
        },
        {
          "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.NonSeriesExportContractTest",
      "tests": [
        {
          "method": "acceptsExactWorkbook",
          "status": "PASS"
        },
        {
          "method": "rejectsForeignMaterials",
          "status": "PASS"
        },
        {
          "method": "rejectsForeignProducts",
          "status": "PASS"
        },
        {
          "method": "rejectsMissingPerUnitHeader",
          "status": "PASS"
        },
        {
          "method": "rejectsTextInsteadOfNumber",
          "status": "PASS"
        },
        {
          "method": "rejectsUnmultipliedQuantity",
          "status": "PASS"
        },
        {
          "method": "rejectsWrongDescription",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.LocationProfileCatalogTest",
      "tests": [
        {
          "method": "battalionParentPoolUsesGeneratedLocations",
          "status": "PASS"
        },
        {
          "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
          "status": "PASS"
        },
        {
          "method": "tsukProfilesUseSharedParentPool",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "tests": [
        {
          "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.FaitaUsageOracleTest",
      "tests": [
        {
          "method": "compositeUsesEachPartMultiplierAndOneInitiator",
          "status": "PASS"
        },
        {
          "method": "pmTakesPriorityOverItsSbsParent",
          "status": "PASS"
        },
        {
          "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
          "status": "PASS"
        },
        {
          "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
          "status": "PASS"
        },
        {
          "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
          "status": "PASS"
        },
        {
          "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "tests": [
        {
          "method": "acceptsDecimalsZeroesAndSeparateUnits",
          "status": "PASS"
        },
        {
          "method": "primaryUsageIsIndependentOfLiveStock",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "primaryUsageRejectsIncorrectCells",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        },
        {
          "method": "rejectsBrokenExport",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "tests": [
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "failuresCannotBecomeZeroStock",
          "status": "PASS"
        },
        {
          "method": "missingResponseIsAnError",
          "status": "PASS"
        },
        {
          "method": "validEmptyPageRepresentsZeroStock",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.XlsxColumnContractTest",
      "tests": [
        {
          "method": "numericCountCannotHideTextAmountInAnyRow",
          "status": "PASS"
        },
        {
          "method": "readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered",
          "status": "PASS"
        },
        {
          "method": "selectsNamedColumnAndChecksEveryAmount",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.DisassembleExportContractTest",
      "tests": [
        {
          "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
          "status": "PASS"
        },
        {
          "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        },
        {
          "method": "rejectsCorruptOrUnfilteredExport",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.utils.config.DotEnvLoaderTest",
      "tests": [
        {
          "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "tests": [
        {
          "method": "firstTestCreatesTwoStoragesThatCannotBeArchivedYet",
          "status": "PASS"
        },
        {
          "method": "secondTestCreatesTwoStoragesThatCanBeArchived",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.CleanupIsolationTest",
      "tests": [
        {
          "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
          "status": "PASS"
        },
        {
          "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
          "status": "PASS"
        },
        {
          "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
          "status": "PASS"
        },
        {
          "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
          "status": "PASS"
        },
        {
          "method": "overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry",
          "status": "PASS"
        },
        {
          "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
          "status": "PASS"
        },
        {
          "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
          "status": "PASS"
        },
        {
          "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
          "status": "PASS"
        },
        {
          "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
          "status": "PASS"
        },
        {
          "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
          "status": "PASS"
        },
        {
          "method": "trackedCleanupArchivesChildBeforeItsParent",
          "status": "PASS"
        },
        {
          "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.TcmResultOutboxTest",
      "tests": [
        {
          "method": "concurrentAppendsProduceCompleteRecords",
          "status": "PASS"
        },
        {
          "method": "defaultPathsAreIsolatedByRunId",
          "status": "PASS"
        },
        {
          "method": "deliveryMarkerBelongsToItsRun",
          "status": "PASS"
        },
        {
          "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
          "status": "PASS"
        },
        {
          "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
          "status": "PASS"
        },
        {
          "method": "runnerCanForwardResultRowsToStrictTcmDto",
          "status": "PASS"
        }
      ]
    },
    {
      "class": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "tests": [
        {
          "method": "acceptsExactDecimalAndEmptyWorkbooks",
          "status": "PASS"
        },
        {
          "method": "comparesReasonAndOptionalNotesIndependently",
          "status": "PASS"
        },
        {
          "method": "rejectsMissingAndDuplicateOperations",
          "status": "PASS"
        },
        {
          "method": "rejectsTextInsteadOfNumericAmount",
          "status": "PASS"
        },
        {
          "method": "rejectsWrongDecimalAndForeignResource",
          "status": "PASS"
        },
        {
          "method": "requiresExactColumnNamesAndOrder",
          "status": "PASS"
        }
      ]
    }
  ]
}
```

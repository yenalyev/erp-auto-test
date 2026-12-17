# Framework — фінальний код, 24.11.2026

157 PASS / 0 FAIL / 0 SKIP; configuration failures: 0. RegressionSuiteCompletenessTest: PASS.

Джерело: `C:\Users\gigam\IdeaProjects\erp-auto-test\target\password-reset-framework-20261124-02\surefire-reports\testng-results.xml`. Лог: `target/password-reset-framework-20261124-02.log`.

```json
[
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.failedCreationIsNotCachedAsAUsableIdentity",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.legacyOverridesCannotSelectStandUsersOrLocations",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.missingSetupFailsBeforeAnyStandFallback",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.newSuiteDoesNotReusePreviousUsersOrLocationIds",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.packagedProfilesContainOnlyAdminApplicationCredentials",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RuntimeTestDataTest.repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.acceptsExactWorkbook",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsForeignMaterials",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsForeignProducts",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsMissingPerUnitHeader",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsTextInsteadOfNumber",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsUnmultipliedQuantity",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.NonSeriesExportContractTest.rejectsWrongDescription",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LocationProfileCatalogTest.battalionParentPoolUsesGeneratedLocations",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LocationProfileCatalogTest.battalionUnitProfileDefinesLocationWithoutMilitaryType",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LocationProfileCatalogTest.tsukProfilesUseSharedParentPool",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmReportListenerTest.emptyNewSuiteDoesNotImportOldPass",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmReportListenerTest.preservesExplicitRunnerId",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmReportListenerTest.scopedEmptySuiteStillFailsEvenWithForeignOutbox",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmReportListenerTest.sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.businessUnitOwnerNeedsNoAdditionalGrant",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.catalogDefinesEveryBusinessRole",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.orderAdminMappingUsesExactDevRoleName",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.productionGroupDirectorUsesExactRole",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.projectOwnerMappingUsesGranularPermissions",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.regularActorsReceiveLocationHeadBeforeAdditionalRoles",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.resourceViewerMappingUsesGlobalTrackerRoleOnly",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.testCaseMetadataCarriesBusinessRoles",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BusinessRoleCatalogTest.unitKomirnikMappingIsCentralized",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.compositeUsesEachPartMultiplierAndOneInitiator",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.pmTakesPriorityOverItsSbsParent",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.simpleUsesIdMappingAndIgnoresNameOnlyAliases",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.FaitaUsageOracleTest.zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.ForBossReportContractTest.deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.ForBossReportContractTest.excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.ForBossReportContractTest.snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.allRequestTypesRespectTheConfiguredTimeout",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.masksEscapedJsonAndCaseInsensitiveHeaders",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.preservesJsonAndMultipartPayloads",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.preservesJsonAndMultipartPayloads",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.preservesJsonAndMultipartPayloads",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.preservesJsonAndMultipartPayloads",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.preservesJsonAndMultipartPayloads",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.redactsArtifactsAndLogsWithoutChangingTheWire",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.HttpClientInfrastructureTest.redactsArtifactsAndLogsWithoutChangingTheWire",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.connectionFailureKeepsItsOriginalCause",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledHealthyIntegrationRuns",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.enabledIntegrationFailuresNeverBecomeSkips",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.explicitlyDisabledIntegrationDoesNotProbe",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.IntegrationPrerequisitesTest.htmlLoginPageIsAFailureForEveryJsonConsumer",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.acceptsDecimalsZeroesAndSeparateUnits",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageIsIndependentOfLiveStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.primaryUsageRejectsIncorrectCells",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.PlanAnalyticsExportContractTest.rejectsBrokenExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.acceptsCorrectRowsWithReorderedColumns",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.RemainderExportContractTest.rejectsCorruptedExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DefectExportContractTest.acceptsDecimalsAndHeaderOnlyEmptyResult",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DefectExportContractTest.acceptsGlobalExportAndChecksOwnedSubset",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DefectExportContractTest.rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DefectExportContractTest.rejectsMissingDuplicateForeignOrStaleRows",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DefectExportContractTest.rejectsUnfilteredRowsInEmptyExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.UserMeResponsePermissionTest.aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.UserMeResponsePermissionTest.explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.UserMeResponsePermissionTest.legacyPerLocationPermissionsRemainSupported",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.failuresCannotBecomeZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.missingResponseIsAnError",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.helpers.InventorySnapshotContractTest.validEmptyPageRepresentsZeroStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.XlsxColumnContractTest.numericCountCannotHideTextAmountInAnyRow",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.XlsxColumnContractTest.selectsNamedColumnAndChecksEveryAmount",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.acceptsAgreedSixColumnsWithoutBatchOrTechMap",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.acceptsOptionalColumnsAlongsideRequiredBusinessData",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.DisassembleExportContractTest.rejectsCorruptOrUnfilteredExport",
    "status": "PASS"
  },
  {
    "test": "com.erp.utils.config.DotEnvLoaderTest.mapsContainerEnvironmentWithoutOverridingCliProperties",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BatchIdentityContractTest.sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BatchIdentityContractTest.writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.BatchIdentityContractTest.writeOffRejectsResponseThatLostBatchIdentity",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.cleanupCannotClaimAnExistingStorageOrTouchItsStock",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.onlySuccessfulCreatesConferOwnershipAcrossExecutors",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.queryParameterExecutionAlsoTracksSuccessfulCreates",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.storageSweepUsesRegisteredIdsAndRetriesFailures",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.trackedCleanupArchivesChildBeforeItsParent",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.CleanupIsolationTest.visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.concurrentAppendsProduceCompleteRecords",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.defaultPathsAreIsolatedByRunId",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.deliveryMarkerBelongsToItsRun",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.roundTripsControlCharactersAndRecoversCompleteRecords",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TcmResultOutboxTest.runnerCanForwardResultRowsToStrictTcmDto",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.mutationStillRejectsBrokenBusinessFields",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.mutationStillRejectsBrokenBusinessFields",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.mutationStillRejectsBrokenBusinessFields",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.mutationStillRejectsBrokenBusinessFields",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.readsStillRequirePopulatedMetadata",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.TechMapUpdateContractTest.updateAcceptsResourceReferences",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LowValueWriteOffExportContractTest.acceptsExactDecimalAndEmptyWorkbooks",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LowValueWriteOffExportContractTest.rejectsMissingAndDuplicateOperations",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LowValueWriteOffExportContractTest.rejectsTextInsteadOfNumericAmount",
    "status": "PASS"
  },
  {
    "test": "com.erp.tests.framework.LowValueWriteOffExportContractTest.rejectsWrongDecimalAndForeignResource",
    "status": "PASS"
  }
]
```

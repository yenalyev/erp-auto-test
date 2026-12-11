# framework-verified-results

```json
{
  "testngSummary": {
    "ignored": "0",
    "total": "157",
    "passed": "157",
    "failed": "0",
    "skipped": "0"
  },
  "testsByStatus": {
    "PASS": 157
  },
  "configurationFailures": [],
  "cleanup": [],
  "methods": [
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "failedCreationIsNotCachedAsAUsableIdentity",
      "status": "PASS",
      "durationMs": 9,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "legacyOverridesCannotSelectStandUsersOrLocations",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
      "status": "PASS",
      "durationMs": 755,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "missingSetupFailsBeforeAnyStandFallback",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
      "status": "PASS",
      "durationMs": 12,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "acceptsExactWorkbook",
      "status": "PASS",
      "durationMs": 154,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignMaterials",
      "status": "PASS",
      "durationMs": 59,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignProducts",
      "status": "PASS",
      "durationMs": 73,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsMissingPerUnitHeader",
      "status": "PASS",
      "durationMs": 49,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsTextInsteadOfNumber",
      "status": "PASS",
      "durationMs": 38,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsUnmultipliedQuantity",
      "status": "PASS",
      "durationMs": 40,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsWrongDescription",
      "status": "PASS",
      "durationMs": 39,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionParentPoolUsesGeneratedLocations",
      "status": "PASS",
      "durationMs": 91,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "tsukProfilesUseSharedParentPool",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
      "status": "PASS",
      "durationMs": 366,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "emptyNewSuiteDoesNotImportOldPass",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "preservesExplicitRunnerId",
      "status": "PASS",
      "durationMs": 226,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
      "status": "PASS",
      "durationMs": 23,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
      "status": "PASS",
      "durationMs": 144,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "businessUnitOwnerNeedsNoAdditionalGrant",
      "status": "PASS",
      "durationMs": 225,
      "startedAt": "2026-11-25T09:54:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "catalogDefinesEveryBusinessRole",
      "status": "PASS",
      "durationMs": 34,
      "startedAt": "2026-11-25T09:54:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "orderAdminMappingUsesExactDevRoleName",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "productionGroupDirectorUsesExactRole",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "projectOwnerMappingUsesGranularPermissions",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "testCaseMetadataCarriesBusinessRoles",
      "status": "PASS",
      "durationMs": 50,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "unitKomirnikMappingIsCentralized",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "compositeUsesEachPartMultiplierAndOneInitiator",
      "status": "PASS",
      "durationMs": 27,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "pmTakesPriorityOverItsSbsParent",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
      "status": "PASS",
      "durationMs": 2748,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
      "status": "PASS",
      "durationMs": 746,
      "startedAt": "2026-11-25T09:55:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
      "status": "PASS",
      "durationMs": 43,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 5516,
      "startedAt": "2026-11-25T09:54:43 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1477,
      "startedAt": "2026-11-25T09:54:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1238,
      "startedAt": "2026-11-25T09:54:50 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1116,
      "startedAt": "2026-11-25T09:54:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1113,
      "startedAt": "2026-11-25T09:54:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 57,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 44,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 51,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 59,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 2864,
      "startedAt": "2026-11-25T09:54:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 151,
      "startedAt": "2026-11-25T09:54:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "connectionFailureKeepsItsOriginalCause",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledHealthyIntegrationRuns",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "explicitlyDisabledIntegrationDoesNotProbe",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "acceptsDecimalsZeroesAndSeparateUnits",
      "status": "PASS",
      "durationMs": 296,
      "startedAt": "2026-11-25T09:55:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageIsIndependentOfLiveStock",
      "status": "PASS",
      "durationMs": 297,
      "startedAt": "2026-11-25T09:55:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 262,
      "startedAt": "2026-11-25T09:55:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 199,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 230,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 175,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 156,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 165,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 205,
      "startedAt": "2026-11-25T09:55:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 162,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 101,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 137,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 146,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 72,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 122,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 105,
      "startedAt": "2026-11-25T09:55:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 128,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 138,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-11-25T09:55:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "acceptsCorrectRowsWithReorderedColumns",
      "status": "PASS",
      "durationMs": 680,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 37,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 38,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 55,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 57,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 49,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 59,
      "startedAt": "2026-11-25T09:55:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 62,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 51,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
      "status": "PASS",
      "durationMs": 96,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsGlobalExportAndChecksOwnedSubset",
      "status": "PASS",
      "durationMs": 99,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
      "status": "PASS",
      "durationMs": 47,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsMissingDuplicateForeignOrStaleRows",
      "status": "PASS",
      "durationMs": 276,
      "startedAt": "2026-11-25T09:55:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsUnfilteredRowsInEmptyExport",
      "status": "PASS",
      "durationMs": 39,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
      "status": "PASS",
      "durationMs": 29,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "legacyPerLocationPermissionsRemainSupported",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 3,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 43,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 28,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "missingResponseIsAnError",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "validEmptyPageRepresentsZeroStock",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-11-25T09:55:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "numericCountCannotHideTextAmountInAnyRow",
      "status": "PASS",
      "durationMs": 3250,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "selectsNamedColumnAndChecksEveryAmount",
      "status": "PASS",
      "durationMs": 92,
      "startedAt": "2026-11-25T09:55:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
      "status": "PASS",
      "durationMs": 75,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
      "status": "PASS",
      "durationMs": 39,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 34,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 37,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 40,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 47,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 34,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 29,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 32,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 34,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 30,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.config.DotEnvLoaderTest",
      "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
      "status": "PASS",
      "durationMs": 78,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
      "status": "PASS",
      "durationMs": 75,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffRejectsResponseThatLostBatchIdentity",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
      "status": "PASS",
      "durationMs": 105,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
      "status": "PASS",
      "durationMs": 2261,
      "startedAt": "2026-11-25T09:54:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
      "status": "PASS",
      "durationMs": 509,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
      "status": "PASS",
      "durationMs": 75,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
      "status": "PASS",
      "durationMs": 41,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
      "status": "PASS",
      "durationMs": 83,
      "startedAt": "2026-11-25T09:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
      "status": "PASS",
      "durationMs": 57,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "trackedCleanupArchivesChildBeforeItsParent",
      "status": "PASS",
      "durationMs": 91,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
      "status": "PASS",
      "durationMs": 159,
      "startedAt": "2026-11-25T09:55:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "concurrentAppendsProduceCompleteRecords",
      "status": "PASS",
      "durationMs": 1151,
      "startedAt": "2026-11-25T09:54:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "defaultPathsAreIsolatedByRunId",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-11-25T09:54:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "deliveryMarkerBelongsToItsRun",
      "status": "PASS",
      "durationMs": 42,
      "startedAt": "2026-11-25T09:54:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
      "status": "PASS",
      "durationMs": 41,
      "startedAt": "2026-11-25T09:54:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
      "status": "PASS",
      "durationMs": 57,
      "startedAt": "2026-11-25T09:54:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "runnerCanForwardResultRowsToStrictTcmDto",
      "status": "PASS",
      "durationMs": 159,
      "startedAt": "2026-11-25T09:54:41 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
      "status": "PASS",
      "durationMs": 75,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 1424,
      "startedAt": "2026-11-25T09:55:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 65,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 60,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "readsStillRequirePopulatedMetadata",
      "status": "PASS",
      "durationMs": 36,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "updateAcceptsResourceReferences",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-11-25T09:55:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "acceptsExactDecimalAndEmptyWorkbooks",
      "status": "PASS",
      "durationMs": 64,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsMissingAndDuplicateOperations",
      "status": "PASS",
      "durationMs": 75,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsTextInsteadOfNumericAmount",
      "status": "PASS",
      "durationMs": 33,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsWrongDecimalAndForeignResource",
      "status": "PASS",
      "durationMs": 85,
      "startedAt": "2026-11-25T09:55:17 EET",
      "error": null
    }
  ],
  "allureResults": [],
  "screenshots": [],
  "concurrencyEvidence": [],
  "featureHttpEvidence": [],
  "archivedOwnedEntities": []
}
```

# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-framework-r2",
  "xmlSummary": {
    "ignored": "0",
    "total": "193",
    "passed": "193",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 193
  },
  "rows": [
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "emptyNewSuiteDoesNotImportOldPass",
      "status": "PASS",
      "durationMs": 19,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "preservesExplicitRunnerId",
      "status": "PASS",
      "durationMs": 138,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
      "status": "PASS",
      "durationMs": 74,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "businessUnitOwnerNeedsNoAdditionalGrant",
      "status": "PASS",
      "durationMs": 215,
      "startedAt": "2026-12-17T17:00:00 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "catalogDefinesEveryBusinessRole",
      "status": "PASS",
      "durationMs": 25,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "orderAdminMappingUsesExactDevRoleName",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "productionGroupDirectorUsesExactRole",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "projectOwnerMappingUsesGranularPermissions",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "testCaseMetadataCarriesBusinessRoles",
      "status": "PASS",
      "durationMs": 26,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "unitKomirnikMappingIsCentralized",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
      "status": "PASS",
      "durationMs": 5269,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
      "status": "PASS",
      "durationMs": 1341,
      "startedAt": "2026-12-17T17:00:30 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
      "status": "PASS",
      "durationMs": 32,
      "startedAt": "2026-12-17T17:00:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 6826,
      "startedAt": "2026-12-17T16:59:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1718,
      "startedAt": "2026-12-17T16:59:21 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1273,
      "startedAt": "2026-12-17T16:59:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1144,
      "startedAt": "2026-12-17T16:59:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1114,
      "startedAt": "2026-12-17T16:59:25 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "enforcesBotGzipLimitOnDecodedBytes",
      "status": "PASS",
      "durationMs": 111,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 67,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 67,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 50,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 63,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesRepeatedFilePartsAndUkrainianFilenames",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotGzipResponseLargerThanTwentyMiB",
      "status": "PASS",
      "durationMs": 547,
      "startedAt": "2026-12-17T16:59:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotRelocationsUsingPagedEndpointContract",
      "status": "PASS",
      "durationMs": 4479,
      "startedAt": "2026-12-17T16:59:27 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 3548,
      "startedAt": "2026-12-17T16:59:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 134,
      "startedAt": "2026-12-17T16:59:35 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "connectionFailureKeepsItsOriginalCause",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledHealthyIntegrationRuns",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 12,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 8,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "explicitlyDisabledIntegrationDoesNotProbe",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "acceptsCorrectRowsWithReorderedColumns",
      "status": "PASS",
      "durationMs": 909,
      "startedAt": "2026-12-17T17:00:35 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 53,
      "startedAt": "2026-12-17T17:00:35 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 63,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 72,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 81,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 143,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 110,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 127,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 73,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 167,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
      "status": "PASS",
      "durationMs": 180,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsGlobalExportAndChecksOwnedSubset",
      "status": "PASS",
      "durationMs": 178,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
      "status": "PASS",
      "durationMs": 105,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsMissingDuplicateForeignOrStaleRows",
      "status": "PASS",
      "durationMs": 461,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsUnfilteredRowsInEmptyExport",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "existingSingleOutputRequestUsesCurrentWireFields",
      "status": "PASS",
      "durationMs": 92,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
      "status": "PASS",
      "durationMs": 83,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
      "status": "PASS",
      "durationMs": 2,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "legacyPerLocationPermissionsRemainSupported",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "repeatedStockSeedingUsesDistinctNewExternalBatches",
      "status": "PASS",
      "durationMs": 29,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffRejectsResponseThatLostBatchIdentity",
      "status": "PASS",
      "durationMs": 14,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createForExplicitLocationEnablesAndBindsOnlyThatLocation",
      "status": "PASS",
      "durationMs": 305,
      "startedAt": "2026-12-17T17:00:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest",
      "status": "PASS",
      "durationMs": 65,
      "startedAt": "2026-12-17T17:00:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback",
      "status": "PASS",
      "durationMs": 172,
      "startedAt": "2026-12-17T17:00:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
      "status": "PASS",
      "durationMs": 67,
      "startedAt": "2026-12-17T17:00:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mapRequestsSerializeUsageWithoutInventoryFields",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-12-17T17:00:09 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 513,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 58,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "readsStillRequirePopulatedMetadata",
      "status": "PASS",
      "durationMs": 58,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "updateAcceptsResourceReferences",
      "status": "PASS",
      "durationMs": 52,
      "startedAt": "2026-12-17T17:00:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetryFastCallbackRejection",
      "status": "PASS",
      "durationMs": 2298,
      "startedAt": "2026-12-17T16:59:35 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
      "status": "PASS",
      "durationMs": 5494,
      "startedAt": "2026-12-17T16:59:38 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
      "status": "PASS",
      "durationMs": 11317,
      "startedAt": "2026-12-17T16:59:43 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
      "status": "PASS",
      "durationMs": 6075,
      "startedAt": "2026-12-17T16:59:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "endpointMappingPreservesKitSpecifications",
      "status": "PASS",
      "durationMs": 32,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 60,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 32,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureStillChecksTheRequestedCount",
      "status": "PASS",
      "durationMs": 26,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 14,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 18,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 22,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 22,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 23,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "singleFixtureReadsTheCreatedUnit",
      "status": "PASS",
      "durationMs": 30,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "failedCreationIsNotCachedAsAUsableIdentity",
      "status": "PASS",
      "durationMs": 12,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "legacyOverridesCannotSelectStandUsersOrLocations",
      "status": "PASS",
      "durationMs": 41,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
      "status": "PASS",
      "durationMs": 3443,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "missingSetupFailsBeforeAnyStandFallback",
      "status": "PASS",
      "durationMs": 26,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
      "status": "PASS",
      "durationMs": 19,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
      "status": "PASS",
      "durationMs": 23,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "acceptsExactWorkbook",
      "status": "PASS",
      "durationMs": 143,
      "startedAt": "2026-12-17T17:00:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignMaterials",
      "status": "PASS",
      "durationMs": 67,
      "startedAt": "2026-12-17T17:00:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignProducts",
      "status": "PASS",
      "durationMs": 81,
      "startedAt": "2026-12-17T17:00:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsMissingPerUnitHeader",
      "status": "PASS",
      "durationMs": 143,
      "startedAt": "2026-12-17T17:00:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsTextInsteadOfNumber",
      "status": "PASS",
      "durationMs": 160,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsUnmultipliedQuantity",
      "status": "PASS",
      "durationMs": 70,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsWrongDescription",
      "status": "PASS",
      "durationMs": 89,
      "startedAt": "2026-12-17T17:00:32 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionParentPoolUsesGeneratedLocations",
      "status": "PASS",
      "durationMs": 76,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
      "status": "PASS",
      "durationMs": 27,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "tsukProfilesUseSharedParentPool",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
      "status": "PASS",
      "durationMs": 849,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "compositeUsesEachPartMultiplierAndOneInitiator",
      "status": "PASS",
      "durationMs": 35,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "pmTakesPriorityOverItsSbsParent",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
      "status": "PASS",
      "durationMs": 19,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
      "status": "PASS",
      "durationMs": 9,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "acceptsDecimalsZeroesAndSeparateUnits",
      "status": "PASS",
      "durationMs": 390,
      "startedAt": "2026-12-17T17:00:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageIsIndependentOfLiveStock",
      "status": "PASS",
      "durationMs": 493,
      "startedAt": "2026-12-17T17:00:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 345,
      "startedAt": "2026-12-17T17:00:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 279,
      "startedAt": "2026-12-17T17:00:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 547,
      "startedAt": "2026-12-17T17:00:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 366,
      "startedAt": "2026-12-17T17:00:21 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 355,
      "startedAt": "2026-12-17T17:00:21 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 245,
      "startedAt": "2026-12-17T17:00:21 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 327,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 172,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 196,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 223,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 216,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 115,
      "startedAt": "2026-12-17T17:00:23 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 358,
      "startedAt": "2026-12-17T17:00:23 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 222,
      "startedAt": "2026-12-17T17:00:23 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 294,
      "startedAt": "2026-12-17T17:00:23 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 248,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 258,
      "startedAt": "2026-12-17T17:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-12-17T17:00:36 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 26,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 116,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 59,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "missingResponseIsAnError",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "validEmptyPageRepresentsZeroStock",
      "status": "PASS",
      "durationMs": 108,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "numericCountCannotHideTextAmountInAnyRow",
      "status": "PASS",
      "durationMs": 4673,
      "startedAt": "2026-12-17T17:00:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered",
      "status": "PASS",
      "durationMs": 245,
      "startedAt": "2026-12-17T17:00:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect",
      "status": "PASS",
      "durationMs": 2211,
      "startedAt": "2026-12-17T17:00:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "selectsNamedColumnAndChecksEveryAmount",
      "status": "PASS",
      "durationMs": 145,
      "startedAt": "2026-12-17T17:00:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
      "status": "PASS",
      "durationMs": 84,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
      "status": "PASS",
      "durationMs": 56,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 63,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 64,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 64,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 53,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 47,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 66,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 66,
      "startedAt": "2026-12-17T17:00:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 53,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 58,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 91,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.config.DotEnvLoaderTest",
      "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T17:00:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "firstTestCreatesTwoStoragesThatCannotBeArchivedYet",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "secondTestCreatesTwoStoragesThatCanBeArchived",
      "status": "PASS",
      "durationMs": 140,
      "startedAt": "2026-12-17T17:00:37 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
      "status": "PASS",
      "durationMs": 33,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
      "status": "PASS",
      "durationMs": 965,
      "startedAt": "2026-12-17T17:00:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
      "status": "PASS",
      "durationMs": 720,
      "startedAt": "2026-12-17T17:00:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
      "status": "PASS",
      "durationMs": 59,
      "startedAt": "2026-12-17T17:00:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry",
      "status": "PASS",
      "durationMs": 227,
      "startedAt": "2026-12-17T17:00:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
      "status": "PASS",
      "durationMs": 105,
      "startedAt": "2026-12-17T17:00:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
      "status": "PASS",
      "durationMs": 73,
      "startedAt": "2026-12-17T17:00:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
      "status": "PASS",
      "durationMs": 52,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
      "status": "PASS",
      "durationMs": 113,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
      "status": "PASS",
      "durationMs": 55,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "trackedCleanupArchivesChildBeforeItsParent",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
      "status": "PASS",
      "durationMs": 162,
      "startedAt": "2026-12-17T17:00:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "concurrentAppendsProduceCompleteRecords",
      "status": "PASS",
      "durationMs": 1365,
      "startedAt": "2026-12-17T16:59:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "defaultPathsAreIsolatedByRunId",
      "status": "PASS",
      "durationMs": 35,
      "startedAt": "2026-12-17T16:59:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "deliveryMarkerBelongsToItsRun",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T16:59:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-12-17T16:59:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
      "status": "PASS",
      "durationMs": 38,
      "startedAt": "2026-12-17T16:59:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "runnerCanForwardResultRowsToStrictTcmDto",
      "status": "PASS",
      "durationMs": 253,
      "startedAt": "2026-12-17T16:59:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "acceptsExactDecimalAndEmptyWorkbooks",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "comparesReasonAndOptionalNotesIndependently",
      "status": "PASS",
      "durationMs": 148,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsMissingAndDuplicateOperations",
      "status": "PASS",
      "durationMs": 123,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsTextInsteadOfNumericAmount",
      "status": "PASS",
      "durationMs": 97,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsWrongDecimalAndForeignResource",
      "status": "PASS",
      "durationMs": 125,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "requiresExactColumnNamesAndOrder",
      "status": "PASS",
      "durationMs": 138,
      "startedAt": "2026-12-17T17:00:34 EET",
      "error": null
    }
  ],
  "configurationFailures": [],
  "cleanup": [],
  "artifacts": []
}
```

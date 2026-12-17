# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-framework-r1",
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
      "durationMs": 31,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "preservesExplicitRunnerId",
      "status": "PASS",
      "durationMs": 197,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
      "status": "PASS",
      "durationMs": 99,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "businessUnitOwnerNeedsNoAdditionalGrant",
      "status": "PASS",
      "durationMs": 314,
      "startedAt": "2026-12-17T16:50:48 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "catalogDefinesEveryBusinessRole",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "orderAdminMappingUsesExactDevRoleName",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "productionGroupDirectorUsesExactRole",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "projectOwnerMappingUsesGranularPermissions",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "testCaseMetadataCarriesBusinessRoles",
      "status": "PASS",
      "durationMs": 30,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "unitKomirnikMappingIsCentralized",
      "status": "PASS",
      "durationMs": 7,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
      "status": "PASS",
      "durationMs": 3865,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
      "status": "PASS",
      "durationMs": 819,
      "startedAt": "2026-12-17T16:51:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
      "status": "PASS",
      "durationMs": 19,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 4706,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1305,
      "startedAt": "2026-12-17T16:50:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1105,
      "startedAt": "2026-12-17T16:50:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1083,
      "startedAt": "2026-12-17T16:50:17 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1062,
      "startedAt": "2026-12-17T16:50:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "enforcesBotGzipLimitOnDecodedBytes",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T16:50:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-12-17T16:50:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 33,
      "startedAt": "2026-12-17T16:50:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 35,
      "startedAt": "2026-12-17T16:50:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 30,
      "startedAt": "2026-12-17T16:50:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 27,
      "startedAt": "2026-12-17T16:50:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-12-17T16:50:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesRepeatedFilePartsAndUkrainianFilenames",
      "status": "PASS",
      "durationMs": 67,
      "startedAt": "2026-12-17T16:50:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotGzipResponseLargerThanTwentyMiB",
      "status": "PASS",
      "durationMs": 306,
      "startedAt": "2026-12-17T16:50:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotRelocationsUsingPagedEndpointContract",
      "status": "PASS",
      "durationMs": 1867,
      "startedAt": "2026-12-17T16:50:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 1750,
      "startedAt": "2026-12-17T16:50:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 112,
      "startedAt": "2026-12-17T16:50:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "connectionFailureKeepsItsOriginalCause",
      "status": "PASS",
      "durationMs": 9,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledHealthyIntegrationRuns",
      "status": "PASS",
      "durationMs": 9,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "explicitlyDisabledIntegrationDoesNotProbe",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "acceptsCorrectRowsWithReorderedColumns",
      "status": "PASS",
      "durationMs": 869,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 57,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 45,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 74,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 89,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 89,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 94,
      "startedAt": "2026-12-17T16:51:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 62,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 65,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 65,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
      "status": "PASS",
      "durationMs": 155,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsGlobalExportAndChecksOwnedSubset",
      "status": "PASS",
      "durationMs": 167,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
      "status": "PASS",
      "durationMs": 85,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsMissingDuplicateForeignOrStaleRows",
      "status": "PASS",
      "durationMs": 352,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsUnfilteredRowsInEmptyExport",
      "status": "PASS",
      "durationMs": 58,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "existingSingleOutputRequestUsesCurrentWireFields",
      "status": "PASS",
      "durationMs": 42,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
      "status": "PASS",
      "durationMs": 32,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
      "status": "PASS",
      "durationMs": 19,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "legacyPerLocationPermissionsRemainSupported",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "repeatedStockSeedingUsesDistinctNewExternalBatches",
      "status": "PASS",
      "durationMs": 18,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
      "status": "PASS",
      "durationMs": 38,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffRejectsResponseThatLostBatchIdentity",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createForExplicitLocationEnablesAndBindsOnlyThatLocation",
      "status": "PASS",
      "durationMs": 111,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback",
      "status": "PASS",
      "durationMs": 102,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
      "status": "PASS",
      "durationMs": 27,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mapRequestsSerializeUsageWithoutInventoryFields",
      "status": "PASS",
      "durationMs": 16,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 260,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 41,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 28,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 33,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "readsStillRequirePopulatedMetadata",
      "status": "PASS",
      "durationMs": 30,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "updateAcceptsResourceReferences",
      "status": "PASS",
      "durationMs": 24,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetryFastCallbackRejection",
      "status": "PASS",
      "durationMs": 1361,
      "startedAt": "2026-12-17T16:50:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
      "status": "PASS",
      "durationMs": 5422,
      "startedAt": "2026-12-17T16:50:25 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
      "status": "PASS",
      "durationMs": 11426,
      "startedAt": "2026-12-17T16:50:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
      "status": "PASS",
      "durationMs": 6417,
      "startedAt": "2026-12-17T16:50:42 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "endpointMappingPreservesKitSpecifications",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 31,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 17,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureStillChecksTheRequestedCount",
      "status": "PASS",
      "durationMs": 15,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 10,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 14,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 13,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 14,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "singleFixtureReadsTheCreatedUnit",
      "status": "PASS",
      "durationMs": 20,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
      "status": "PASS",
      "durationMs": 21,
      "startedAt": "2026-12-17T16:50:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "failedCreationIsNotCachedAsAUsableIdentity",
      "status": "PASS",
      "durationMs": 14,
      "startedAt": "2026-12-17T16:50:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "legacyOverridesCannotSelectStandUsersOrLocations",
      "status": "PASS",
      "durationMs": 42,
      "startedAt": "2026-12-17T16:50:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
      "status": "PASS",
      "durationMs": 2804,
      "startedAt": "2026-12-17T16:50:53 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "missingSetupFailsBeforeAnyStandFallback",
      "status": "PASS",
      "durationMs": 9,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
      "status": "PASS",
      "durationMs": 20,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "acceptsExactWorkbook",
      "status": "PASS",
      "durationMs": 105,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignMaterials",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignProducts",
      "status": "PASS",
      "durationMs": 66,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsMissingPerUnitHeader",
      "status": "PASS",
      "durationMs": 76,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsTextInsteadOfNumber",
      "status": "PASS",
      "durationMs": 87,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsUnmultipliedQuantity",
      "status": "PASS",
      "durationMs": 101,
      "startedAt": "2026-12-17T16:51:11 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsWrongDescription",
      "status": "PASS",
      "durationMs": 69,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionParentPoolUsesGeneratedLocations",
      "status": "PASS",
      "durationMs": 81,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
      "status": "PASS",
      "durationMs": 34,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "tsukProfilesUseSharedParentPool",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
      "status": "PASS",
      "durationMs": 381,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "compositeUsesEachPartMultiplierAndOneInitiator",
      "status": "PASS",
      "durationMs": 94,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "pmTakesPriorityOverItsSbsParent",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
      "status": "PASS",
      "durationMs": 20,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "acceptsDecimalsZeroesAndSeparateUnits",
      "status": "PASS",
      "durationMs": 185,
      "startedAt": "2026-12-17T16:51:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageIsIndependentOfLiveStock",
      "status": "PASS",
      "durationMs": 254,
      "startedAt": "2026-12-17T16:51:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 229,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 151,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 183,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 137,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 112,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 147,
      "startedAt": "2026-12-17T16:51:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 132,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 102,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 108,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 119,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 151,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 143,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 190,
      "startedAt": "2026-12-17T16:51:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 204,
      "startedAt": "2026-12-17T16:51:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 271,
      "startedAt": "2026-12-17T16:51:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 442,
      "startedAt": "2026-12-17T16:51:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 415,
      "startedAt": "2026-12-17T16:51:06 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 23,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 5,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 11,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 71,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 43,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "missingResponseIsAnError",
      "status": "PASS",
      "durationMs": 6,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "validEmptyPageRepresentsZeroStock",
      "status": "PASS",
      "durationMs": 83,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "numericCountCannotHideTextAmountInAnyRow",
      "status": "PASS",
      "durationMs": 3423,
      "startedAt": "2026-12-17T16:50:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered",
      "status": "PASS",
      "durationMs": 115,
      "startedAt": "2026-12-17T16:51:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect",
      "status": "PASS",
      "durationMs": 1216,
      "startedAt": "2026-12-17T16:51:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "selectsNamedColumnAndChecksEveryAmount",
      "status": "PASS",
      "durationMs": 60,
      "startedAt": "2026-12-17T16:51:02 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
      "status": "PASS",
      "durationMs": 103,
      "startedAt": "2026-12-17T16:51:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
      "status": "PASS",
      "durationMs": 77,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 68,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 64,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 234,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 71,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 73,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 55,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 71,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 54,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.utils.config.DotEnvLoaderTest",
      "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
      "status": "PASS",
      "durationMs": 4,
      "startedAt": "2026-12-17T16:50:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "firstTestCreatesTwoStoragesThatCannotBeArchivedYet",
      "status": "PASS",
      "durationMs": 86,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "secondTestCreatesTwoStoragesThatCanBeArchived",
      "status": "PASS",
      "durationMs": 103,
      "startedAt": "2026-12-17T16:51:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
      "status": "PASS",
      "durationMs": 60,
      "startedAt": "2026-12-17T16:50:49 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
      "status": "PASS",
      "durationMs": 1211,
      "startedAt": "2026-12-17T16:50:50 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
      "status": "PASS",
      "durationMs": 460,
      "startedAt": "2026-12-17T16:50:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
      "status": "PASS",
      "durationMs": 58,
      "startedAt": "2026-12-17T16:50:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry",
      "status": "PASS",
      "durationMs": 406,
      "startedAt": "2026-12-17T16:50:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
      "status": "PASS",
      "durationMs": 131,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
      "status": "PASS",
      "durationMs": 79,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
      "status": "PASS",
      "durationMs": 79,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
      "status": "PASS",
      "durationMs": 241,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
      "status": "PASS",
      "durationMs": 61,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "trackedCleanupArchivesChildBeforeItsParent",
      "status": "PASS",
      "durationMs": 122,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
      "status": "PASS",
      "durationMs": 182,
      "startedAt": "2026-12-17T16:50:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "concurrentAppendsProduceCompleteRecords",
      "status": "PASS",
      "durationMs": 961,
      "startedAt": "2026-12-17T16:50:08 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "defaultPathsAreIsolatedByRunId",
      "status": "PASS",
      "durationMs": 33,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "deliveryMarkerBelongsToItsRun",
      "status": "PASS",
      "durationMs": 56,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
      "status": "PASS",
      "durationMs": 37,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
      "status": "PASS",
      "durationMs": 27,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "runnerCanForwardResultRowsToStrictTcmDto",
      "status": "PASS",
      "durationMs": 172,
      "startedAt": "2026-12-17T16:50:10 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "acceptsExactDecimalAndEmptyWorkbooks",
      "status": "PASS",
      "durationMs": 92,
      "startedAt": "2026-12-17T16:51:13 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "comparesReasonAndOptionalNotesIndependently",
      "status": "PASS",
      "durationMs": 83,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsMissingAndDuplicateOperations",
      "status": "PASS",
      "durationMs": 104,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsTextInsteadOfNumericAmount",
      "status": "PASS",
      "durationMs": 77,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsWrongDecimalAndForeignResource",
      "status": "PASS",
      "durationMs": 158,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "requiresExactColumnNamesAndOrder",
      "status": "PASS",
      "durationMs": 180,
      "startedAt": "2026-12-17T16:51:14 EET",
      "error": null
    }
  ],
  "configurationFailures": [],
  "cleanup": [],
  "artifacts": []
}
```

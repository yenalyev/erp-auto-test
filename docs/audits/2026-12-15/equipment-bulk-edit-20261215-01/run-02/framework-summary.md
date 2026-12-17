# framework-summary

```json
{
  "runId": "equipment-bulk-edit-20261215-02-framework",
  "counts": {
    "PASS": 191
  },
  "configurationCounts": {
    "PASS": 15
  },
  "configurationFailures": [],
  "tests": [
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "emptyNewSuiteDoesNotImportOldPass",
      "status": "PASS",
      "durationMs": 18,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "preservesExplicitRunnerId",
      "status": "PASS",
      "durationMs": 92,
      "testCaseId": "FRAMEWORK-TCM-RUNNER",
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
      "status": "PASS",
      "durationMs": 9,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:59 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmReportListenerTest",
      "method": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
      "status": "PASS",
      "durationMs": 49,
      "testCaseId": "FRAMEWORK-TCM-CURRENT",
      "startedAt": "2026-12-15T10:00:59 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "businessUnitOwnerNeedsNoAdditionalGrant",
      "status": "PASS",
      "durationMs": 131,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "catalogDefinesEveryBusinessRole",
      "status": "PASS",
      "durationMs": 10,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "orderAdminMappingUsesExactDevRoleName",
      "status": "PASS",
      "durationMs": 2,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "productionGroupDirectorUsesExactRole",
      "status": "PASS",
      "durationMs": 2,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "projectOwnerMappingUsesGranularPermissions",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
      "status": "PASS",
      "durationMs": 2,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "testCaseMetadataCarriesBusinessRoles",
      "status": "PASS",
      "durationMs": 11,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BusinessRoleCatalogTest",
      "method": "unitKomirnikMappingIsCentralized",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "deltaRejectsCancelledContributionAndChangesToUnrelatedGroups",
      "status": "PASS",
      "durationMs": 1815,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas",
      "status": "PASS",
      "durationMs": 389,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:08 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.ForBossReportContractTest",
      "method": "snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero",
      "status": "PASS",
      "durationMs": 11,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 3241,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1265,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:27 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1081,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:29 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1066,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:30 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "allRequestTypesRespectTheConfiguredTimeout",
      "status": "PASS",
      "durationMs": 1048,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:31 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "enforcesBotGzipLimitOnDecodedBytes",
      "status": "PASS",
      "durationMs": 34,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "masksEscapedJsonAndCaseInsensitiveHeaders",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 23,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 22,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 28,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 23,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "preservesJsonAndMultipartPayloads",
      "status": "PASS",
      "durationMs": 27,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotGzipResponseLargerThanTwentyMiB",
      "status": "PASS",
      "durationMs": 246,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "readsBotRelocationsUsingPagedEndpointContract",
      "status": "PASS",
      "durationMs": 1163,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:32 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 1330,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:33 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.HttpClientInfrastructureTest",
      "method": "redactsArtifactsAndLogsWithoutChangingTheWire",
      "status": "PASS",
      "durationMs": 58,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:35 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "connectionFailureKeepsItsOriginalCause",
      "status": "PASS",
      "durationMs": 8,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledHealthyIntegrationRuns",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 6,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 17,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "enabledIntegrationFailuresNeverBecomeSkips",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "explicitlyDisabledIntegrationDoesNotProbe",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.IntegrationPrerequisitesTest",
      "method": "htmlLoginPageIsAFailureForEveryJsonConsumer",
      "status": "PASS",
      "durationMs": 2,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "acceptsCorrectRowsWithReorderedColumns",
      "status": "PASS",
      "durationMs": 455,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 31,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 28,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 45,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 47,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 45,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 39,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 37,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 37,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RemainderExportContractTest",
      "method": "rejectsCorruptedExport",
      "status": "PASS",
      "durationMs": 54,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsDecimalsAndHeaderOnlyEmptyResult",
      "status": "PASS",
      "durationMs": 99,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "acceptsGlobalExportAndChecksOwnedSubset",
      "status": "PASS",
      "durationMs": 70,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned",
      "status": "PASS",
      "durationMs": 45,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsMissingDuplicateForeignOrStaleRows",
      "status": "PASS",
      "durationMs": 190,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DefectExportContractTest",
      "method": "rejectsUnfilteredRowsInEmptyExport",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "existingSingleOutputRequestUsesCurrentWireFields",
      "status": "PASS",
      "durationMs": 38,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.ProductionRunContractTest",
      "method": "outputProjectionPreservesRunCountForExistingSingleOutputChecks",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
      "status": "PASS",
      "durationMs": 11,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.UserMeResponsePermissionTest",
      "method": "legacyPerLocationPermissionsRemainSupported",
      "status": "PASS",
      "durationMs": 4,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "repeatedStockSeedingUsesDistinctNewExternalBatches",
      "status": "PASS",
      "durationMs": 16,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "sendPreservesExistingBatchUuidAndRejectsMissingIdentity",
      "status": "PASS",
      "durationMs": 10,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffPreservesDistinctUuidsForBatchesWithTheSameName",
      "status": "PASS",
      "durationMs": 42,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.BatchIdentityContractTest",
      "method": "writeOffRejectsResponseThatLostBatchIdentity",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createForExplicitLocationEnablesAndBindsOnlyThatLocation",
      "status": "PASS",
      "durationMs": 144,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback",
      "status": "PASS",
      "durationMs": 78,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues",
      "status": "PASS",
      "durationMs": 21,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mapRequestsSerializeUsageWithoutInventoryFields",
      "status": "PASS",
      "durationMs": 12,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 224,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 35,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 26,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "mutationStillRejectsBrokenBusinessFields",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "readsStillRequirePopulatedMetadata",
      "status": "PASS",
      "durationMs": 30,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TechMapUpdateContractTest",
      "method": "updateAcceptsResourceReferences",
      "status": "PASS",
      "durationMs": 22,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetryFastCallbackRejection",
      "status": "PASS",
      "durationMs": 922,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:35 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
      "status": "PASS",
      "durationMs": 5321,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:36 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
      "status": "PASS",
      "durationMs": 11161,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:41 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocalParallelOAuthRecoveryTest",
      "method": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
      "status": "PASS",
      "durationMs": 5868,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:52 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "endpointMappingPreservesKitSpecifications",
      "status": "PASS",
      "durationMs": 19,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 16,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureReadsUnitsFromTheCreationEnvelope",
      "status": "PASS",
      "durationMs": 17,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "groupFixtureStillChecksTheRequestedCount",
      "status": "PASS",
      "durationMs": 16,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 4,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 15,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 8,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 15,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 15,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 7,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "rejectsMalformedCreationResponses",
      "status": "PASS",
      "durationMs": 10,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.EquipmentCreateContractTest",
      "method": "singleFixtureReadsTheCreatedUnit",
      "status": "PASS",
      "durationMs": 11,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "explicitActorBindingSurvives401WithoutProvisioningDefaultUsers",
      "status": "PASS",
      "durationMs": 10,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "failedCreationIsNotCachedAsAUsableIdentity",
      "status": "PASS",
      "durationMs": 22,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "legacyOverridesCannotSelectStandUsersOrLocations",
      "status": "PASS",
      "durationMs": 14,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation",
      "status": "PASS",
      "durationMs": 1532,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "missingSetupFailsBeforeAnyStandFallback",
      "status": "PASS",
      "durationMs": 7,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "packagedProfilesContainOnlyAdminApplicationCredentials",
      "status": "PASS",
      "durationMs": 24,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "newSuiteDoesNotReusePreviousUsersOrLocationIds",
      "status": "PASS",
      "durationMs": 0,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RuntimeTestDataTest",
      "method": "repeatedAndConcurrentAccessCreatesOneIdentityPerSlot",
      "status": "PASS",
      "durationMs": 9,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "acceptsExactWorkbook",
      "status": "PASS",
      "durationMs": 48,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignMaterials",
      "status": "PASS",
      "durationMs": 22,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsForeignProducts",
      "status": "PASS",
      "durationMs": 19,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsMissingPerUnitHeader",
      "status": "PASS",
      "durationMs": 41,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsTextInsteadOfNumber",
      "status": "PASS",
      "durationMs": 46,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsUnmultipliedQuantity",
      "status": "PASS",
      "durationMs": 23,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.NonSeriesExportContractTest",
      "method": "rejectsWrongDescription",
      "status": "PASS",
      "durationMs": 33,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:09 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionParentPoolUsesGeneratedLocations",
      "status": "PASS",
      "durationMs": 42,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
      "status": "PASS",
      "durationMs": 16,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LocationProfileCatalogTest",
      "method": "tsukProfilesUseSharedParentPool",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:58 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "method": "allRunnableErpTestsAreRegisteredInRegressionSuite",
      "status": "PASS",
      "durationMs": 199,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "compositeUsesEachPartMultiplierAndOneInitiator",
      "status": "PASS",
      "durationMs": 31,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "pmTakesPriorityOverItsSbsParent",
      "status": "PASS",
      "durationMs": 4,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "simpleUsesIdMappingAndIgnoresNameOnlyAliases",
      "status": "PASS",
      "durationMs": 4,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "utcBoundaryUsesKyivCalendarDateInSummerAndWinter",
      "status": "PASS",
      "durationMs": 7,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.FaitaUsageOracleTest",
      "method": "zeroAndNullResourceMappingsDoNotCreatePhantomUsage",
      "status": "PASS",
      "durationMs": 3,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:07 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "acceptsDecimalsZeroesAndSeparateUnits",
      "status": "PASS",
      "durationMs": 164,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageIsIndependentOfLiveStock",
      "status": "PASS",
      "durationMs": 171,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 152,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 113,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 138,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 98,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 106,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 98,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "primaryUsageRejectsIncorrectCells",
      "status": "PASS",
      "durationMs": 83,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 63,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 64,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 87,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 115,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 80,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 99,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 78,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 72,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 66,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.PlanAnalyticsExportContractTest",
      "method": "rejectsBrokenExport",
      "status": "PASS",
      "durationMs": 63,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:06 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 24,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 6,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 6,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 7,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 44,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "failuresCannotBecomeZeroStock",
      "status": "PASS",
      "durationMs": 41,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "missingResponseIsAnError",
      "status": "PASS",
      "durationMs": 5,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.helpers.InventorySnapshotContractTest",
      "method": "validEmptyPageRepresentsZeroStock",
      "status": "PASS",
      "durationMs": 64,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "numericCountCannotHideTextAmountInAnyRow",
      "status": "PASS",
      "durationMs": 1192,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:03 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered",
      "status": "PASS",
      "durationMs": 57,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:04 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.XlsxColumnContractTest",
      "method": "selectsNamedColumnAndChecksEveryAmount",
      "status": "PASS",
      "durationMs": 39,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:05 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsAgreedSixColumnsWithoutBatchOrTechMap",
      "status": "PASS",
      "durationMs": 65,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "acceptsOptionalColumnsAlongsideRequiredBusinessData",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 30,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 33,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 31,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 31,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 28,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 25,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 26,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.DisassembleExportContractTest",
      "method": "rejectsCorruptOrUnfilteredExport",
      "status": "PASS",
      "durationMs": 28,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.utils.config.DotEnvLoaderTest",
      "method": "mapsContainerEnvironmentWithoutOverridingCliProperties",
      "status": "PASS",
      "durationMs": 9,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:02 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "firstTestCreatesTwoStoragesThatCannotBeArchivedYet",
      "status": "PASS",
      "durationMs": 56,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:11 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases",
      "method": "secondTestCreatesTwoStoragesThatCanBeArchived",
      "status": "PASS",
      "durationMs": 46,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:12 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
      "status": "PASS",
      "durationMs": 28,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:59 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership",
      "status": "PASS",
      "durationMs": 701,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:59 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage",
      "status": "PASS",
      "durationMs": 347,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:59 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "onlySuccessfulCreatesConferOwnershipAcrossExecutors",
      "status": "PASS",
      "durationMs": 33,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry",
      "status": "PASS",
      "durationMs": 121,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions",
      "status": "PASS",
      "durationMs": 38,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "queryParameterExecutionAlsoTracksSuccessfulCreates",
      "status": "PASS",
      "durationMs": 21,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership",
      "status": "PASS",
      "durationMs": 23,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch",
      "status": "PASS",
      "durationMs": 48,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "storageSweepUsesRegisteredIdsAndRetriesFailures",
      "status": "PASS",
      "durationMs": 25,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "trackedCleanupArchivesChildBeforeItsParent",
      "status": "PASS",
      "durationMs": 64,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.CleanupIsolationTest",
      "method": "visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched",
      "status": "PASS",
      "durationMs": 119,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:00 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "concurrentAppendsProduceCompleteRecords",
      "status": "PASS",
      "durationMs": 633,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:23 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "defaultPathsAreIsolatedByRunId",
      "status": "PASS",
      "durationMs": 34,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "deliveryMarkerBelongsToItsRun",
      "status": "PASS",
      "durationMs": 40,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
      "status": "PASS",
      "durationMs": 29,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "roundTripsControlCharactersAndRecoversCompleteRecords",
      "status": "PASS",
      "durationMs": 24,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.TcmResultOutboxTest",
      "method": "runnerCanForwardResultRowsToStrictTcmDto",
      "status": "PASS",
      "durationMs": 146,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:00:24 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "acceptsExactDecimalAndEmptyWorkbooks",
      "status": "PASS",
      "durationMs": 73,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "comparesReasonAndOptionalNotesIndependently",
      "status": "PASS",
      "durationMs": 65,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsMissingAndDuplicateOperations",
      "status": "PASS",
      "durationMs": 54,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsTextInsteadOfNumericAmount",
      "status": "PASS",
      "durationMs": 30,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "rejectsWrongDecimalAndForeignResource",
      "status": "PASS",
      "durationMs": 58,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    },
    {
      "className": "com.erp.tests.framework.LowValueWriteOffExportContractTest",
      "method": "requiresExactColumnNamesAndOrder",
      "status": "PASS",
      "durationMs": 56,
      "testCaseId": null,
      "startedAt": "2026-12-15T10:01:10 EET",
      "errorMessage": null
    }
  ],
  "allureCounts": {
    "passed": 191
  },
  "cleanupReadbacks": [],
  "evidence": []
}
```

# Framework — sandbox loopback blocked

Запуск зупинено після підтвердження Unable to establish loopback connection: локальні HTTP-сервери framework не можуть відкрити loopback у sandbox. Часткові Allure-результати, це не повний TestNG-прогін і не продуктова регресія. Повтор виконується поза sandbox.

```json
[
  {
    "name": "restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind",
    "status": "passed",
    "message": ""
  },
  {
    "name": "runnerCanForwardResultRowsToStrictTcmDto",
    "status": "passed",
    "message": ""
  },
  {
    "name": "aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations",
    "status": "passed",
    "message": ""
  },
  {
    "name": "enforcesBotGzipLimitOnDecodedBytes",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "allRequestTypesRespectTheConfiguredTimeout",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "startLocalTcm",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "cleanupCannotClaimAnExistingStorageOrTouchItsStock",
    "status": "passed",
    "message": ""
  },
  {
    "name": "doesNotRetryFastCallbackRejection",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "allRequestTypesRespectTheConfiguredTimeout",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "redactsArtifactsAndLogsWithoutChangingTheWire",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "resourceViewerMappingUsesGlobalTrackerRoleOnly",
    "status": "passed",
    "message": ""
  },
  {
    "name": "defaultPathsAreIsolatedByRunId",
    "status": "passed",
    "message": ""
  },
  {
    "name": "productionGroupDirectorUsesExactRole",
    "status": "passed",
    "message": ""
  },
  {
    "name": "allRequestTypesRespectTheConfiguredTimeout",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "preservesJsonAndMultipartPayloads",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "unitKomirnikMappingIsCentralized",
    "status": "passed",
    "message": ""
  },
  {
    "name": "filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused",
    "status": "passed",
    "message": ""
  },
  {
    "name": "testCaseMetadataCarriesBusinessRoles",
    "status": "passed",
    "message": ""
  },
  {
    "name": "preservesJsonAndMultipartPayloads",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "readsBotRelocationsUsingPagedEndpointContract",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "sequentialSuitesUseDistinctIdsAndOnlyCurrentResults",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "tsukProfilesUseSharedParentPool",
    "status": "passed",
    "message": ""
  },
  {
    "name": "scopedEmptySuiteStillFailsEvenWithForeignOutbox",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "regularActorsReceiveLocationHeadBeforeAdditionalRoles",
    "status": "passed",
    "message": ""
  },
  {
    "name": "redactsArtifactsAndLogsWithoutChangingTheWire",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "startLocalServer",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "projectOwnerMappingUsesGranularPermissions",
    "status": "passed",
    "message": ""
  },
  {
    "name": "masksEscapedJsonAndCaseInsensitiveHeaders",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "preservesJsonAndMultipartPayloads",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "catalogDefinesEveryBusinessRole",
    "status": "passed",
    "message": ""
  },
  {
    "name": "preservesExplicitRunnerId",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "legacyPerLocationPermissionsRemainSupported",
    "status": "passed",
    "message": ""
  },
  {
    "name": "battalionUnitProfileDefinesLocationWithoutMilitaryType",
    "status": "passed",
    "message": ""
  },
  {
    "name": "readsBotGzipResponseLargerThanTwentyMiB",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "deliveryMarkerBelongsToItsRun",
    "status": "passed",
    "message": ""
  },
  {
    "name": "doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "allRequestTypesRespectTheConfiguredTimeout",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "allRequestTypesRespectTheConfiguredTimeout",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "battalionParentPoolUsesGeneratedLocations",
    "status": "passed",
    "message": ""
  },
  {
    "name": "preservesJsonAndMultipartPayloads",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "preservesJsonAndMultipartPayloads",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "orderAdminMappingUsesExactDevRoleName",
    "status": "passed",
    "message": ""
  },
  {
    "name": "businessUnitOwnerNeedsNoAdditionalGrant",
    "status": "passed",
    "message": ""
  },
  {
    "name": "preservesOAuthErrorWhenSecondCallbackAlsoFails",
    "status": "broken",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "emptyNewSuiteDoesNotImportOldPass",
    "status": "skipped",
    "message": "Unable to establish loopback connection"
  },
  {
    "name": "concurrentAppendsProduceCompleteRecords",
    "status": "passed",
    "message": ""
  },
  {
    "name": "roundTripsControlCharactersAndRecoversCompleteRecords",
    "status": "passed",
    "message": ""
  }
]
```

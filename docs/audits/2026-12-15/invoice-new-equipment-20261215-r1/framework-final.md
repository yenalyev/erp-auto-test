# Final framework verification

After splitting independent identification coverage.

TestNG: `{'ignored': '0', 'total': '192', 'passed': '192', 'failed': '0', 'skipped': '0'}`

RegressionSuiteCompletenessTest: `[('com.erp.tests.framework.RegressionSuiteCompletenessTest', 'allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="192" passed="192" failed="0" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T16:00:22 EET" name="Framework infrastructure" finished-at="2026-12-15T16:01:13 EET" duration-ms="50547">
    <groups>
    </groups>
    <test started-at="2026-12-15T16:00:22 EET" name="HTTP clients and TCM reporting" finished-at="2026-12-15T16:01:13 EET" duration-ms="50547">
      <class name="com.erp.tests.framework.TcmReportListenerTest">
        <test-method is-config="true" signature="startLocalTcm()[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="startLocalTcm" finished-at="2026-12-15T16:00:58 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- startLocalTcm -->
        <test-method signature="emptyNewSuiteDoesNotImportOldPass(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="emptyNewSuiteDoesNotImportOldPass" finished-at="2026-12-15T16:00:58 EET" duration-ms="14" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4db5663b]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- emptyNewSuiteDoesNotImportOldPass -->
        <test-method signature="preservesExplicitRunnerId(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="preservesExplicitRunnerId" finished-at="2026-12-15T16:00:58 EET" duration-ms="72" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4db5663b]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesExplicitRunnerId -->
        <test-method signature="scopedEmptySuiteStillFailsEvenWithForeignOutbox(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="scopedEmptySuiteStillFailsEvenWithForeignOutbox" finished-at="2026-12-15T16:00:58 EET" duration-ms="7" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4db5663b]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- scopedEmptySuiteStillFailsEvenWithForeignOutbox -->
        <test-method signature="sequentialSuitesUseDistinctIdsAndOnlyCurrentResults(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="sequentialSuitesUseDistinctIdsAndOnlyCurrentResults" finished-at="2026-12-15T16:00:58 EET" duration-ms="39" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4db5663b]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sequentialSuitesUseDistinctIdsAndOnlyCurrentResults -->
        <test-method is-config="true" signature="stopLocalTcm()[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@10f60e36]" started-at="2026-12-15T16:00:58 EET" name="stopLocalTcm" finished-at="2026-12-15T16:00:58 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- stopLocalTcm -->
      </class> <!-- com.erp.tests.framework.TcmReportListenerTest -->
      <class name="com.erp.tests.framework.BusinessRoleCatalogTest">
        <test-method signature="businessUnitOwnerNeedsNoAdditionalGrant()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="businessUnitOwnerNeedsNoAdditionalGrant" finished-at="2026-12-15T16:00:58 EET" duration-ms="95" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- businessUnitOwnerNeedsNoAdditionalGrant -->
        <test-method signature="catalogDefinesEveryBusinessRole()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="catalogDefinesEveryBusinessRole" finished-at="2026-12-15T16:00:58 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- catalogDefinesEveryBusinessRole -->
        <test-method signature="orderAdminMappingUsesExactDevRoleName()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="orderAdminMappingUsesExactDevRoleName" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- orderAdminMappingUsesExactDevRoleName -->
        <test-method signature="productionGroupDirectorUsesExactRole()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="productionGroupDirectorUsesExactRole" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- productionGroupDirectorUsesExactRole -->
        <test-method signature="projectOwnerMappingUsesGranularPermissions()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="projectOwnerMappingUsesGranularPermissions" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- projectOwnerMappingUsesGranularPermissions -->
        <test-method signature="regularActorsReceiveLocationHeadBeforeAdditionalRoles()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="regularActorsReceiveLocationHeadBeforeAdditionalRoles" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- regularActorsReceiveLocationHeadBeforeAdditionalRoles -->
        <test-method signature="resourceViewerMappingUsesGlobalTrackerRoleOnly()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="resourceViewerMappingUsesGlobalTrackerRoleOnly" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- resourceViewerMappingUsesGlobalTrackerRoleOnly -->
        <test-method signature="testCaseMetadataCarriesBusinessRoles()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="testCaseMetadataCarriesBusinessRoles" finished-at="2026-12-15T16:00:58 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testCaseMetadataCarriesBusinessRoles -->
        <test-method signature="unitKomirnikMappingIsCentralized()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@78141c58]" started-at="2026-12-15T16:00:58 EET" name="unitKomirnikMappingIsCentralized" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unitKomirnikMappingIsCentralized -->
      </class> <!-- com.erp.tests.framework.BusinessRoleCatalogTest -->
      <class name="com.erp.tests.framework.ForBossReportContractTest">
        <test-method signature="deltaRejectsCancelledContributionAndChangesToUnrelatedGroups()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@4ae93e38]" started-at="2026-12-15T16:01:07 EET" name="deltaRejectsCancelledContributionAndChangesToUnrelatedGroups" finished-at="2026-12-15T16:01:09 EET" duration-ms="2471" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- deltaRejectsCancelledContributionAndChangesToUnrelatedGroups -->
        <test-method signature="excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@4ae93e38]" started-at="2026-12-15T16:01:09 EET" name="excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas" finished-at="2026-12-15T16:01:10 EET" duration-ms="555" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas -->
        <test-method signature="snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@4ae93e38]" started-at="2026-12-15T16:01:10 EET" name="snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero" finished-at="2026-12-15T16:01:10 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero -->
      </class> <!-- com.erp.tests.framework.ForBossReportContractTest -->
      <class name="com.erp.tests.framework.HttpClientInfrastructureTest">
        <test-method is-config="true" signature="startLocalServer()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:24 EET" name="startLocalServer" finished-at="2026-12-15T16:00:24 EET" duration-ms="96" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- startLocalServer -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:24 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T16:00:27 EET" duration-ms="3152" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[JSON]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRequestTypesRespectTheConfiguredTimeout -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:27 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T16:00:28 EET" duration-ms="1274" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[POST]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRequestTypesRespectTheConfiguredTimeout -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:28 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T16:00:29 EET" duration-ms="1055" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[PUT]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRequestTypesRespectTheConfiguredTimeout -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:29 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T16:00:30 EET" duration-ms="1064" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[FILE]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRequestTypesRespectTheConfiguredTimeout -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:30 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T16:00:31 EET" duration-ms="1042" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[JSON_FILE]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRequestTypesRespectTheConfiguredTimeout -->
        <test-method signature="enforcesBotGzipLimitOnDecodedBytes()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="enforcesBotGzipLimitOnDecodedBytes" finished-at="2026-12-15T16:00:31 EET" duration-ms="38" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enforcesBotGzipLimitOnDecodedBytes -->
        <test-method signature="masksEscapedJsonAndCaseInsensitiveHeaders()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="masksEscapedJsonAndCaseInsensitiveHeaders" finished-at="2026-12-15T16:00:31 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- masksEscapedJsonAndCaseInsensitiveHeaders -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T16:00:31 EET" duration-ms="25" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[JSON]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesJsonAndMultipartPayloads -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T16:00:31 EET" duration-ms="21" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[POST]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesJsonAndMultipartPayloads -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T16:00:31 EET" duration-ms="20" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[PUT]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesJsonAndMultipartPayloads -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:31 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T16:00:32 EET" duration-ms="21" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[FILE]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesJsonAndMultipartPayloads -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:32 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T16:00:32 EET" duration-ms="25" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[JSON_FILE]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesJsonAndMultipartPayloads -->
        <test-method signature="preservesRepeatedFilePartsAndUkrainianFilenames()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:32 EET" name="preservesRepeatedFilePartsAndUkrainianFilenames" finished-at="2026-12-15T16:00:32 EET" duration-ms="47" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesRepeatedFilePartsAndUkrainianFilenames -->
        <test-method signature="readsBotGzipResponseLargerThanTwentyMiB()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:32 EET" name="readsBotGzipResponseLargerThanTwentyMiB" finished-at="2026-12-15T16:00:32 EET" duration-ms="243" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsBotGzipResponseLargerThanTwentyMiB -->
        <test-method signature="readsBotRelocationsUsingPagedEndpointContract()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:32 EET" name="readsBotRelocationsUsingPagedEndpointContract" finished-at="2026-12-15T16:00:33 EET" duration-ms="1532" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsBotRelocationsUsingPagedEndpointContract -->
        <test-method signature="redactsArtifactsAndLogsWithoutChangingTheWire(boolean)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:33 EET" name="redactsArtifactsAndLogsWithoutChangingTheWire" data-provider="verbose" finished-at="2026-12-15T16:00:35 EET" duration-ms="1480" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[false]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- redactsArtifactsAndLogsWithoutChangingTheWire -->
        <test-method signature="redactsArtifactsAndLogsWithoutChangingTheWire(boolean)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:35 EET" name="redactsArtifactsAndLogsWithoutChangingTheWire" data-provider="verbose" finished-at="2026-12-15T16:00:35 EET" duration-ms="84" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[true]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- redactsArtifactsAndLogsWithoutChangingTheWire -->
        <test-method is-config="true" signature="stopLocalServer()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@5e643402]" started-at="2026-12-15T16:00:35 EET" name="stopLocalServer" finished-at="2026-12-15T16:00:35 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- stopLocalServer -->
      </class> <!-- com.erp.tests.framework.HttpClientInfrastructureTest -->
      <class name="com.erp.tests.framework.IntegrationPrerequisitesTest">
        <test-method signature="connectionFailureKeepsItsOriginalCause()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="connectionFailureKeepsItsOriginalCause" finished-at="2026-12-15T16:01:01 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- connectionFailureKeepsItsOriginalCause -->
        <test-method signature="enabledHealthyIntegrationRuns()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledHealthyIntegrationRuns" finished-at="2026-12-15T16:01:01 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledHealthyIntegrationRuns -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="7" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[403]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[{}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[404]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[{}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[500]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[{}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="2" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[201]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[{}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[<html>login</html>]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[not json]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T16:01:01 EET" duration-ms="2" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledIntegrationFailuresNeverBecomeSkips -->
        <test-method signature="explicitlyDisabledIntegrationDoesNotProbe()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="explicitlyDisabledIntegrationDoesNotProbe" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitlyDisabledIntegrationDoesNotProbe -->
        <test-method signature="htmlLoginPageIsAFailureForEveryJsonConsumer()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@19203ff3]" started-at="2026-12-15T16:01:01 EET" name="htmlLoginPageIsAFailureForEveryJsonConsumer" finished-at="2026-12-15T16:01:01 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- htmlLoginPageIsAFailureForEveryJsonConsumer -->
      </class> <!-- com.erp.tests.framework.IntegrationPrerequisitesTest -->
      <class name="com.erp.tests.framework.RemainderExportContractTest">
        <test-method signature="acceptsCorrectRowsWithReorderedColumns()[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:11 EET" name="acceptsCorrectRowsWithReorderedColumns" finished-at="2026-12-15T16:01:12 EET" duration-ms="462" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsCorrectRowsWithReorderedColumns -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="50" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[missing-header]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="44" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[duplicate-header]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="58" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[swapped-kind]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="91" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[swapped-affiliation]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="84" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[duplicate-row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="94" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[foreign-row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:12 EET" duration-ms="74" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[missing-row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:12 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:13 EET" duration-ms="93" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[text-amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@551bc2c6]" started-at="2026-12-15T16:01:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T16:01:13 EET" duration-ms="77" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong-amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptedExport -->
      </class> <!-- com.erp.tests.framework.RemainderExportContractTest -->
      <class name="com.erp.tests.framework.DefectExportContractTest">
        <test-method signature="acceptsDecimalsAndHeaderOnlyEmptyResult()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@71549247]" started-at="2026-12-15T16:01:10 EET" name="acceptsDecimalsAndHeaderOnlyEmptyResult" finished-at="2026-12-15T16:01:10 EET" duration-ms="98" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsDecimalsAndHeaderOnlyEmptyResult -->
        <test-method signature="acceptsGlobalExportAndChecksOwnedSubset()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@71549247]" started-at="2026-12-15T16:01:10 EET" name="acceptsGlobalExportAndChecksOwnedSubset" finished-at="2026-12-15T16:01:10 EET" duration-ms="71" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsGlobalExportAndChecksOwnedSubset -->
        <test-method signature="rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@71549247]" started-at="2026-12-15T16:01:10 EET" name="rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned" finished-at="2026-12-15T16:01:10 EET" duration-ms="41" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned -->
        <test-method signature="rejectsMissingDuplicateForeignOrStaleRows()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@71549247]" started-at="2026-12-15T16:01:10 EET" name="rejectsMissingDuplicateForeignOrStaleRows" finished-at="2026-12-15T16:01:11 EET" duration-ms="306" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingDuplicateForeignOrStaleRows -->
        <test-method signature="rejectsUnfilteredRowsInEmptyExport()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@71549247]" started-at="2026-12-15T16:01:11 EET" name="rejectsUnfilteredRowsInEmptyExport" finished-at="2026-12-15T16:01:11 EET" duration-ms="42" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsUnfilteredRowsInEmptyExport -->
      </class> <!-- com.erp.tests.framework.DefectExportContractTest -->
      <class name="com.erp.tests.framework.ProductionRunContractTest">
        <test-method signature="existingSingleOutputRequestUsesCurrentWireFields()[pri:0, instance:com.erp.tests.framework.ProductionRunContractTest@7c98bac0]" started-at="2026-12-15T16:01:02 EET" name="existingSingleOutputRequestUsesCurrentWireFields" finished-at="2026-12-15T16:01:02 EET" duration-ms="29" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- existingSingleOutputRequestUsesCurrentWireFields -->
        <test-method signature="outputProjectionPreservesRunCountForExistingSingleOutputChecks()[pri:0, instance:com.erp.tests.framework.ProductionRunContractTest@7c98bac0]" started-at="2026-12-15T16:01:02 EET" name="outputProjectionPreservesRunCountForExistingSingleOutputChecks" finished-at="2026-12-15T16:01:02 EET" duration-ms="25" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- outputProjectionPreservesRunCountForExistingSingleOutputChecks -->
      </class> <!-- com.erp.tests.framework.ProductionRunContractTest -->
      <class name="com.erp.tests.framework.UserMeResponsePermissionTest">
        <test-method signature="aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@9863ed5]" started-at="2026-12-15T16:00:58 EET" name="aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations" finished-at="2026-12-15T16:00:58 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations -->
        <test-method signature="explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@9863ed5]" started-at="2026-12-15T16:00:58 EET" name="explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind -->
        <test-method signature="legacyPerLocationPermissionsRemainSupported()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@9863ed5]" started-at="2026-12-15T16:00:58 EET" name="legacyPerLocationPermissionsRemainSupported" finished-at="2026-12-15T16:00:58 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- legacyPerLocationPermissionsRemainSupported -->
      </class> <!-- com.erp.tests.framework.UserMeResponsePermissionTest -->
      <class name="com.erp.tests.framework.BatchIdentityContractTest">
        <test-method signature="repeatedStockSeedingUsesDistinctNewExternalBatches()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@bc85538]" started-at="2026-12-15T16:01:02 EET" name="repeatedStockSeedingUsesDistinctNewExternalBatches" finished-at="2026-12-15T16:01:02 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- repeatedStockSeedingUsesDistinctNewExternalBatches -->
        <test-method signature="sendPreservesExistingBatchUuidAndRejectsMissingIdentity()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@bc85538]" started-at="2026-12-15T16:01:02 EET" name="sendPreservesExistingBatchUuidAndRejectsMissingIdentity" finished-at="2026-12-15T16:01:02 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sendPreservesExistingBatchUuidAndRejectsMissingIdentity -->
        <test-method signature="writeOffPreservesDistinctUuidsForBatchesWithTheSameName()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@bc85538]" started-at="2026-12-15T16:01:02 EET" name="writeOffPreservesDistinctUuidsForBatchesWithTheSameName" finished-at="2026-12-15T16:01:02 EET" duration-ms="37" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- writeOffPreservesDistinctUuidsForBatchesWithTheSameName -->
        <test-method signature="writeOffRejectsResponseThatLostBatchIdentity()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@bc85538]" started-at="2026-12-15T16:01:02 EET" name="writeOffRejectsResponseThatLostBatchIdentity" finished-at="2026-12-15T16:01:02 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- writeOffRejectsResponseThatLostBatchIdentity -->
      </class> <!-- com.erp.tests.framework.BatchIdentityContractTest -->
      <class name="com.erp.tests.framework.TechMapUpdateContractTest">
        <test-method signature="createForExplicitLocationEnablesAndBindsOnlyThatLocation()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:01 EET" name="createForExplicitLocationEnablesAndBindsOnlyThatLocation" finished-at="2026-12-15T16:01:01 EET" duration-ms="83" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createForExplicitLocationEnablesAndBindsOnlyThatLocation -->
        <test-method signature="createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest" finished-at="2026-12-15T16:01:02 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest -->
        <test-method signature="editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback" finished-at="2026-12-15T16:01:02 EET" duration-ms="52" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback -->
        <test-method signature="formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues" finished-at="2026-12-15T16:01:02 EET" duration-ms="15" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues -->
        <test-method signature="mapRequestsSerializeUsageWithoutInventoryFields()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="mapRequestsSerializeUsageWithoutInventoryFields" finished-at="2026-12-15T16:01:02 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mapRequestsSerializeUsageWithoutInventoryFields -->
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T16:01:02 EET" duration-ms="121" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[resourceId]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mutationStillRejectsBrokenBusinessFields -->
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T16:01:02 EET" duration-ms="18" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mutationStillRejectsBrokenBusinessFields -->
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T16:01:02 EET" duration-ms="13" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[defaultFlag]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mutationStillRejectsBrokenBusinessFields -->
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T16:01:02 EET" duration-ms="22" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[version]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mutationStillRejectsBrokenBusinessFields -->
        <test-method signature="readsStillRequirePopulatedMetadata()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="readsStillRequirePopulatedMetadata" finished-at="2026-12-15T16:01:02 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsStillRequirePopulatedMetadata -->
        <test-method signature="updateAcceptsResourceReferences()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@8829ecd]" started-at="2026-12-15T16:01:02 EET" name="updateAcceptsResourceReferences" finished-at="2026-12-15T16:01:02 EET" duration-ms="15" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- updateAcceptsResourceReferences -->
      </class> <!-- com.erp.tests.framework.TechMapUpdateContractTest -->
      <class name="com.erp.tests.framework.LocalParallelOAuthRecoveryTest">
        <test-method signature="doesNotRetryFastCallbackRejection()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@ff12b53]" started-at="2026-12-15T16:00:35 EET" name="doesNotRetryFastCallbackRejection" finished-at="2026-12-15T16:00:36 EET" duration-ms="712" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- doesNotRetryFastCallbackRejection -->
        <test-method signature="doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@ff12b53]" started-at="2026-12-15T16:00:36 EET" name="doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile" finished-at="2026-12-15T16:00:41 EET" duration-ms="5359" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile -->
        <test-method signature="preservesOAuthErrorWhenSecondCallbackAlsoFails()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@ff12b53]" started-at="2026-12-15T16:00:41 EET" name="preservesOAuthErrorWhenSecondCallbackAlsoFails" finished-at="2026-12-15T16:00:52 EET" duration-ms="11076" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesOAuthErrorWhenSecondCallbackAlsoFails -->
        <test-method signature="restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@ff12b53]" started-at="2026-12-15T16:00:52 EET" name="restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError" finished-at="2026-12-15T16:00:58 EET" duration-ms="5968" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError -->
      </class> <!-- com.erp.tests.framework.LocalParallelOAuthRecoveryTest -->
      <class name="com.erp.tests.framework.EquipmentCreateContractTest">
        <test-method signature="endpointMappingPreservesKitSpecifications()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="endpointMappingPreservesKitSpecifications" finished-at="2026-12-15T16:01:02 EET" duration-ms="21" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- endpointMappingPreservesKitSpecifications -->
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T16:01:02 EET" duration-ms="55" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupFixtureReadsUnitsFromTheCreationEnvelope -->
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T16:01:02 EET" duration-ms="27" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[,"kitSpecifications":[]]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupFixtureReadsUnitsFromTheCreationEnvelope -->
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T16:01:02 EET" duration-ms="29" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[,"kitSpecifications":[{"id":31,"version":2,"equipmentModelId":41,"stats":null}]]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupFixtureReadsUnitsFromTheCreationEnvelope -->
        <test-method signature="groupFixtureStillChecksTheRequestedCount()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="groupFixtureStillChecksTheRequestedCount" finished-at="2026-12-15T16:01:02 EET" duration-ms="33" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupFixtureStillChecksTheRequestedCount -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="21" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[[{"id":11,"name":"first"},{"id":12,"name":"second"}]]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="16" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"kitSpecifications":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="17" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":[],"kitSpecifications":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="19" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":null,"kitSpecifications":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="15" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":[{}],"kitSpecifications":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="22" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":null}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="21" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":{}}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T16:01:02 EET" duration-ms="20" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[{"equipments":[{"id":11,"name":"first"},{"id":12,"name":"second"}],"kitSpecifications":[{"id":31}]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMalformedCreationResponses -->
        <test-method signature="singleFixtureReadsTheCreatedUnit()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@6fc9c0cc]" started-at="2026-12-15T16:01:02 EET" name="singleFixtureReadsTheCreatedUnit" finished-at="2026-12-15T16:01:02 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- singleFixtureReadsTheCreatedUnit -->
      </class> <!-- com.erp.tests.framework.EquipmentCreateContractTest -->
      <class name="com.erp.tests.framework.RuntimeTestDataTest">
        <test-method signature="explicitActorBindingSurvives401WithoutProvisioningDefaultUsers()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="explicitActorBindingSurvives401WithoutProvisioningDefaultUsers" finished-at="2026-12-15T16:01:00 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitActorBindingSurvives401WithoutProvisioningDefaultUsers -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="reset" finished-at="2026-12-15T16:01:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="failedCreationIsNotCachedAsAUsableIdentity()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="failedCreationIsNotCachedAsAUsableIdentity" finished-at="2026-12-15T16:01:00 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failedCreationIsNotCachedAsAUsableIdentity -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="reset" finished-at="2026-12-15T16:01:00 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="legacyOverridesCannotSelectStandUsersOrLocations()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="legacyOverridesCannotSelectStandUsersOrLocations" finished-at="2026-12-15T16:01:00 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- legacyOverridesCannotSelectStandUsersOrLocations -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="reset" finished-at="2026-12-15T16:01:00 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:00 EET" name="locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation" finished-at="2026-12-15T16:01:01 EET" duration-ms="1255" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="reset" finished-at="2026-12-15T16:01:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="missingSetupFailsBeforeAnyStandFallback()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="missingSetupFailsBeforeAnyStandFallback" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- missingSetupFailsBeforeAnyStandFallback -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="reset" finished-at="2026-12-15T16:01:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="newSuiteDoesNotReusePreviousUsersOrLocationIds()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="newSuiteDoesNotReusePreviousUsersOrLocationIds" finished-at="2026-12-15T16:01:01 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- newSuiteDoesNotReusePreviousUsersOrLocationIds -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="reset" finished-at="2026-12-15T16:01:01 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="packagedProfilesContainOnlyAdminApplicationCredentials()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="packagedProfilesContainOnlyAdminApplicationCredentials" finished-at="2026-12-15T16:01:01 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- packagedProfilesContainOnlyAdminApplicationCredentials -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="reset" finished-at="2026-12-15T16:01:01 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="repeatedAndConcurrentAccessCreatesOneIdentityPerSlot()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="repeatedAndConcurrentAccessCreatesOneIdentityPerSlot" finished-at="2026-12-15T16:01:01 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- repeatedAndConcurrentAccessCreatesOneIdentityPerSlot -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@2fb171f5]" started-at="2026-12-15T16:01:01 EET" name="reset" finished-at="2026-12-15T16:01:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
      </class> <!-- com.erp.tests.framework.RuntimeTestDataTest -->
      <class name="com.erp.tests.framework.NonSeriesExportContractTest">
        <test-method signature="acceptsExactWorkbook()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="acceptsExactWorkbook" finished-at="2026-12-15T16:01:10 EET" duration-ms="70" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsExactWorkbook -->
        <test-method signature="rejectsForeignMaterials()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsForeignMaterials" finished-at="2026-12-15T16:01:10 EET" duration-ms="42" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsForeignMaterials -->
        <test-method signature="rejectsForeignProducts()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsForeignProducts" finished-at="2026-12-15T16:01:10 EET" duration-ms="40" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsForeignProducts -->
        <test-method signature="rejectsMissingPerUnitHeader()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsMissingPerUnitHeader" finished-at="2026-12-15T16:01:10 EET" duration-ms="36" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingPerUnitHeader -->
        <test-method signature="rejectsTextInsteadOfNumber()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsTextInsteadOfNumber" finished-at="2026-12-15T16:01:10 EET" duration-ms="33" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsTextInsteadOfNumber -->
        <test-method signature="rejectsUnmultipliedQuantity()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsUnmultipliedQuantity" finished-at="2026-12-15T16:01:10 EET" duration-ms="31" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsUnmultipliedQuantity -->
        <test-method signature="rejectsWrongDescription()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@6ddeeb78]" started-at="2026-12-15T16:01:10 EET" name="rejectsWrongDescription" finished-at="2026-12-15T16:01:10 EET" duration-ms="32" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsWrongDescription -->
      </class> <!-- com.erp.tests.framework.NonSeriesExportContractTest -->
      <class name="com.erp.tests.framework.LocationProfileCatalogTest">
        <test-method signature="battalionParentPoolUsesGeneratedLocations()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@763ddfc3]" started-at="2026-12-15T16:00:58 EET" name="battalionParentPoolUsesGeneratedLocations" finished-at="2026-12-15T16:00:58 EET" duration-ms="36" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- battalionParentPoolUsesGeneratedLocations -->
        <test-method signature="battalionUnitProfileDefinesLocationWithoutMilitaryType()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@763ddfc3]" started-at="2026-12-15T16:00:58 EET" name="battalionUnitProfileDefinesLocationWithoutMilitaryType" finished-at="2026-12-15T16:00:58 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- battalionUnitProfileDefinesLocationWithoutMilitaryType -->
        <test-method signature="tsukProfilesUseSharedParentPool()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@763ddfc3]" started-at="2026-12-15T16:00:58 EET" name="tsukProfilesUseSharedParentPool" finished-at="2026-12-15T16:00:58 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- tsukProfilesUseSharedParentPool -->
      </class> <!-- com.erp.tests.framework.LocationProfileCatalogTest -->
      <class name="com.erp.tests.framework.RegressionSuiteCompletenessTest">
        <test-method signature="allRunnableErpTestsAreRegisteredInRegressionSuite()[pri:0, instance:com.erp.tests.framework.RegressionSuiteCompletenessTest@51c660c8]" started-at="2026-12-15T16:01:01 EET" name="allRunnableErpTestsAreRegisteredInRegressionSuite" finished-at="2026-12-15T16:01:01 EET" duration-ms="233" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRunnableErpTestsAreRegisteredInRegressionSuite -->
      </class> <!-- com.erp.tests.framework.RegressionSuiteCompletenessTest -->
      <class name="com.erp.tests.framework.FaitaUsageOracleTest">
        <test-method signature="compositeUsesEachPartMultiplierAndOneInitiator()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="compositeUsesEachPartMultiplierAndOneInitiator" finished-at="2026-12-15T16:01:07 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- compositeUsesEachPartMultiplierAndOneInitiator -->
        <test-method signature="pmTakesPriorityOverItsSbsParent()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="pmTakesPriorityOverItsSbsParent" finished-at="2026-12-15T16:01:07 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- pmTakesPriorityOverItsSbsParent -->
        <test-method signature="sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside" finished-at="2026-12-15T16:01:07 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside -->
        <test-method signature="simpleUsesIdMappingAndIgnoresNameOnlyAliases()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="simpleUsesIdMappingAndIgnoresNameOnlyAliases" finished-at="2026-12-15T16:01:07 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- simpleUsesIdMappingAndIgnoresNameOnlyAliases -->
        <test-method signature="utcBoundaryUsesKyivCalendarDateInSummerAndWinter()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="utcBoundaryUsesKyivCalendarDateInSummerAndWinter" finished-at="2026-12-15T16:01:07 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- utcBoundaryUsesKyivCalendarDateInSummerAndWinter -->
        <test-method signature="zeroAndNullResourceMappingsDoNotCreatePhantomUsage()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@cbf9cc1]" started-at="2026-12-15T16:01:07 EET" name="zeroAndNullResourceMappingsDoNotCreatePhantomUsage" finished-at="2026-12-15T16:01:07 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- zeroAndNullResourceMappingsDoNotCreatePhantomUsage -->
      </class> <!-- com.erp.tests.framework.FaitaUsageOracleTest -->
      <class name="com.erp.tests.framework.PlanAnalyticsExportContractTest">
        <test-method signature="acceptsDecimalsZeroesAndSeparateUnits()[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:04 EET" name="acceptsDecimalsZeroesAndSeparateUnits" finished-at="2026-12-15T16:01:04 EET" duration-ms="170" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsDecimalsZeroesAndSeparateUnits -->
        <test-method signature="primaryUsageIsIndependentOfLiveStock()[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:04 EET" name="primaryUsageIsIndependentOfLiveStock" finished-at="2026-12-15T16:01:05 EET" duration-ms="175" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageIsIndependentOfLiveStock -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="171" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[missing row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="128" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[extra row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="132" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong usage total]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="126" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[text SBS number]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="112" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[swapped usage groups]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:05 EET" duration-ms="118" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong PM total]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:05 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="121" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong category]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageRejectsIncorrectCells -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="125" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[missing row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="106" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[extra row]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="115" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong total]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="108" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[text number]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="47" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[swapped sheets]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="116" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong category]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="129" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong resource amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:06 EET" duration-ms="105" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[swapped usage groups]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:06 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:07 EET" duration-ms="97" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[wrong PM total]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@1201c2f6]" started-at="2026-12-15T16:01:07 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T16:01:07 EET" duration-ms="76" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[text SBS number]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsBrokenExport -->
      </class> <!-- com.erp.tests.framework.PlanAnalyticsExportContractTest -->
      <class name="com.erp.utils.helpers.InventorySnapshotContractTest">
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="21" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[403]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[text/plain]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[Forbidden]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="5" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[404]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[application/json]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[{"content":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="5" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[500]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[text/html]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[<html>Unavailable</html>]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="4" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[500]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[application/json]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[{"content":[]}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="6" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[text/html]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[<html>Login</html>]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="42" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[application/json]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[{}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T16:01:13 EET" duration-ms="34" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[200]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[application/json]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[{"content":null}]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failuresCannotBecomeZeroStock -->
        <test-method signature="missingResponseIsAnError()[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="missingResponseIsAnError" finished-at="2026-12-15T16:01:13 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- missingResponseIsAnError -->
        <test-method signature="validEmptyPageRepresentsZeroStock()[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@6b6b4177]" started-at="2026-12-15T16:01:13 EET" name="validEmptyPageRepresentsZeroStock" finished-at="2026-12-15T16:01:13 EET" duration-ms="53" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- validEmptyPageRepresentsZeroStock -->
      </class> <!-- com.erp.utils.helpers.InventorySnapshotContractTest -->
      <class name="com.erp.tests.framework.XlsxColumnContractTest">
        <test-method signature="numericCountCannotHideTextAmountInAnyRow()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@21a09c5a]" started-at="2026-12-15T16:01:02 EET" name="numericCountCannotHideTextAmountInAnyRow" finished-at="2026-12-15T16:01:04 EET" duration-ms="1698" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- numericCountCannotHideTextAmountInAnyRow -->
        <test-method signature="readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@21a09c5a]" started-at="2026-12-15T16:01:04 EET" name="readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered" finished-at="2026-12-15T16:01:04 EET" duration-ms="100" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered -->
        <test-method signature="selectsNamedColumnAndChecksEveryAmount()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@21a09c5a]" started-at="2026-12-15T16:01:04 EET" name="selectsNamedColumnAndChecksEveryAmount" finished-at="2026-12-15T16:01:04 EET" duration-ms="61" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- selectsNamedColumnAndChecksEveryAmount -->
      </class> <!-- com.erp.tests.framework.XlsxColumnContractTest -->
      <class name="com.erp.tests.framework.DisassembleExportContractTest">
        <test-method signature="acceptsAgreedSixColumnsWithoutBatchOrTechMap()[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="acceptsAgreedSixColumnsWithoutBatchOrTechMap" finished-at="2026-12-15T16:01:11 EET" duration-ms="66" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsAgreedSixColumnsWithoutBatchOrTechMap -->
        <test-method signature="acceptsOptionalColumnsAlongsideRequiredBusinessData()[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="acceptsOptionalColumnsAlongsideRequiredBusinessData" finished-at="2026-12-15T16:01:11 EET" duration-ms="34" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsOptionalColumnsAlongsideRequiredBusinessData -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="31" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[empty]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="34" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[duplicate]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="31" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[date]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="32" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[location]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="33" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[resource]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="32" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[category]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="33" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="26" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[text amount]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="26" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[notes]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@26acbc9d]" started-at="2026-12-15T16:01:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T16:01:11 EET" duration-ms="25" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[missing header]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsCorruptOrUnfilteredExport -->
      </class> <!-- com.erp.tests.framework.DisassembleExportContractTest -->
      <class name="com.erp.utils.config.DotEnvLoaderTest">
        <test-method signature="mapsContainerEnvironmentWithoutOverridingCliProperties()[pri:0, instance:com.erp.utils.config.DotEnvLoaderTest@10fa270e]" started-at="2026-12-15T16:01:01 EET" name="mapsContainerEnvironmentWithoutOverridingCliProperties" finished-at="2026-12-15T16:01:01 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mapsContainerEnvironmentWithoutOverridingCliProperties -->
      </class> <!-- com.erp.utils.config.DotEnvLoaderTest -->
      <class name="com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases">
        <test-method signature="firstTestCreatesTwoStoragesThatCannotBeArchivedYet()[pri:10, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@327af731]" started-at="2026-12-15T16:01:13 EET" name="firstTestCreatesTwoStoragesThatCannotBeArchivedYet" finished-at="2026-12-15T16:01:13 EET" duration-ms="42" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- firstTestCreatesTwoStoragesThatCannotBeArchivedYet -->
        <test-method is-config="true" signature="cleanupAfterMethod()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@327af731]" started-at="2026-12-15T16:01:13 EET" name="cleanupAfterMethod" finished-at="2026-12-15T16:01:13 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAfterMethod -->
        <test-method signature="secondTestCreatesTwoStoragesThatCanBeArchived()[pri:20, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@327af731]" started-at="2026-12-15T16:01:13 EET" name="secondTestCreatesTwoStoragesThatCanBeArchived" finished-at="2026-12-15T16:01:13 EET" duration-ms="41" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- secondTestCreatesTwoStoragesThatCanBeArchived -->
        <test-method is-config="true" signature="cleanupAfterMethod()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@327af731]" started-at="2026-12-15T16:01:13 EET" name="cleanupAfterMethod" finished-at="2026-12-15T16:01:13 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAfterMethod -->
        <test-method is-config="true" signature="retryAfterClass()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@327af731]" started-at="2026-12-15T16:01:13 EET" name="retryAfterClass" finished-at="2026-12-15T16:01:13 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- retryAfterClass -->
      </class> <!-- com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases -->
      <class name="com.erp.tests.framework.CleanupIsolationTest">
        <test-method signature="cleanupCannotClaimAnExistingStorageOrTouchItsStock()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:58 EET" name="cleanupCannotClaimAnExistingStorageOrTouchItsStock" finished-at="2026-12-15T16:00:58 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupCannotClaimAnExistingStorageOrTouchItsStock -->
        <test-method signature="concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:58 EET" name="concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership" finished-at="2026-12-15T16:00:59 EET" duration-ms="704" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership -->
        <test-method signature="holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:59 EET" name="holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage" finished-at="2026-12-15T16:00:59 EET" duration-ms="168" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage -->
        <test-method signature="onlySuccessfulCreatesConferOwnershipAcrossExecutors()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:59 EET" name="onlySuccessfulCreatesConferOwnershipAcrossExecutors" finished-at="2026-12-15T16:00:59 EET" duration-ms="23" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- onlySuccessfulCreatesConferOwnershipAcrossExecutors -->
        <test-method signature="overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:59 EET" name="overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry" finished-at="2026-12-15T16:00:59 EET" duration-ms="89" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry -->
        <test-method signature="prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:00:59 EET" name="prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions" finished-at="2026-12-15T16:01:00 EET" duration-ms="26" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions -->
        <test-method signature="queryParameterExecutionAlsoTracksSuccessfulCreates()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="queryParameterExecutionAlsoTracksSuccessfulCreates" finished-at="2026-12-15T16:01:00 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- queryParameterExecutionAlsoTracksSuccessfulCreates -->
        <test-method signature="rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership" finished-at="2026-12-15T16:01:00 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership -->
        <test-method signature="regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch" finished-at="2026-12-15T16:01:00 EET" duration-ms="32" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch -->
        <test-method signature="storageSweepUsesRegisteredIdsAndRetriesFailures()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="storageSweepUsesRegisteredIdsAndRetriesFailures" finished-at="2026-12-15T16:01:00 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- storageSweepUsesRegisteredIdsAndRetriesFailures -->
        <test-method signature="trackedCleanupArchivesChildBeforeItsParent()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="trackedCleanupArchivesChildBeforeItsParent" finished-at="2026-12-15T16:01:00 EET" duration-ms="46" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- trackedCleanupArchivesChildBeforeItsParent -->
        <test-method signature="visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@8ad182c]" started-at="2026-12-15T16:01:00 EET" name="visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched" finished-at="2026-12-15T16:01:00 EET" duration-ms="84" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched -->
      </class> <!-- com.erp.tests.framework.CleanupIsolationTest -->
      <class name="com.erp.tests.framework.TcmResultOutboxTest">
        <test-method signature="concurrentAppendsProduceCompleteRecords()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:23 EET" name="concurrentAppendsProduceCompleteRecords" finished-at="2026-12-15T16:00:23 EET" duration-ms="720" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentAppendsProduceCompleteRecords -->
        <test-method signature="defaultPathsAreIsolatedByRunId()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:23 EET" name="defaultPathsAreIsolatedByRunId" finished-at="2026-12-15T16:00:23 EET" duration-ms="21" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- defaultPathsAreIsolatedByRunId -->
        <test-method signature="deliveryMarkerBelongsToItsRun()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:23 EET" name="deliveryMarkerBelongsToItsRun" finished-at="2026-12-15T16:00:23 EET" duration-ms="30" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- deliveryMarkerBelongsToItsRun -->
        <test-method signature="filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:24 EET" name="filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused" finished-at="2026-12-15T16:00:24 EET" duration-ms="27" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused -->
        <test-method signature="roundTripsControlCharactersAndRecoversCompleteRecords()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:24 EET" name="roundTripsControlCharactersAndRecoversCompleteRecords" finished-at="2026-12-15T16:00:24 EET" duration-ms="23" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- roundTripsControlCharactersAndRecoversCompleteRecords -->
        <test-method signature="runnerCanForwardResultRowsToStrictTcmDto()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@4529048e]" started-at="2026-12-15T16:00:24 EET" name="runnerCanForwardResultRowsToStrictTcmDto" finished-at="2026-12-15T16:00:24 EET" duration-ms="94" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- runnerCanForwardResultRowsToStrictTcmDto -->
      </class> <!-- com.erp.tests.framework.TcmResultOutboxTest -->
      <class name="com.erp.tests.framework.LowValueWriteOffExportContractTest">
        <test-method signature="acceptsExactDecimalAndEmptyWorkbooks()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="acceptsExactDecimalAndEmptyWorkbooks" finished-at="2026-12-15T16:01:11 EET" duration-ms="64" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsExactDecimalAndEmptyWorkbooks -->
        <test-method signature="comparesReasonAndOptionalNotesIndependently()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="comparesReasonAndOptionalNotesIndependently" finished-at="2026-12-15T16:01:11 EET" duration-ms="71" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- comparesReasonAndOptionalNotesIndependently -->
        <test-method signature="rejectsMissingAndDuplicateOperations()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="rejectsMissingAndDuplicateOperations" finished-at="2026-12-15T16:01:11 EET" duration-ms="58" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingAndDuplicateOperations -->
        <test-method signature="rejectsTextInsteadOfNumericAmount()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="rejectsTextInsteadOfNumericAmount" finished-at="2026-12-15T16:01:11 EET" duration-ms="34" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsTextInsteadOfNumericAmount -->
        <test-method signature="rejectsWrongDecimalAndForeignResource()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="rejectsWrongDecimalAndForeignResource" finished-at="2026-12-15T16:01:11 EET" duration-ms="75" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsWrongDecimalAndForeignResource -->
        <test-method signature="requiresExactColumnNamesAndOrder()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@7e047d85]" started-at="2026-12-15T16:01:11 EET" name="requiresExactColumnNamesAndOrder" finished-at="2026-12-15T16:01:11 EET" duration-ms="69" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- requiresExactColumnNamesAndOrder -->
      </class> <!-- com.erp.tests.framework.LowValueWriteOffExportContractTest -->
    </test> <!-- HTTP clients and TCM reporting -->
  </suite> <!-- Framework infrastructure -->
</testng-results>

```

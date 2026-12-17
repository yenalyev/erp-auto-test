# Framework verification

`mvn test -Denv=dev -Dsuite=framework`

TestNG: `{'ignored': '0', 'total': '192', 'passed': '192', 'failed': '0', 'skipped': '0'}`

RegressionSuiteCompletenessTest: `[('com.erp.tests.framework.RegressionSuiteCompletenessTest', 'allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="192" passed="192" failed="0" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T15:53:25 EET" name="Framework infrastructure" finished-at="2026-12-15T15:54:13 EET" duration-ms="48298">
    <groups>
    </groups>
    <test started-at="2026-12-15T15:53:25 EET" name="HTTP clients and TCM reporting" finished-at="2026-12-15T15:54:13 EET" duration-ms="48298">
      <class name="com.erp.tests.framework.TcmReportListenerTest">
        <test-method is-config="true" signature="startLocalTcm()[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:00 EET" name="startLocalTcm" finished-at="2026-12-15T15:54:00 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- startLocalTcm -->
        <test-method signature="emptyNewSuiteDoesNotImportOldPass(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:00 EET" name="emptyNewSuiteDoesNotImportOldPass" finished-at="2026-12-15T15:54:00 EET" duration-ms="17" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4a31924e]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- emptyNewSuiteDoesNotImportOldPass -->
        <test-method signature="preservesExplicitRunnerId(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:00 EET" name="preservesExplicitRunnerId" finished-at="2026-12-15T15:54:01 EET" duration-ms="86" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4a31924e]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesExplicitRunnerId -->
        <test-method signature="scopedEmptySuiteStillFailsEvenWithForeignOutbox(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:01 EET" name="scopedEmptySuiteStillFailsEvenWithForeignOutbox" finished-at="2026-12-15T15:54:01 EET" duration-ms="8" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4a31924e]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- scopedEmptySuiteStillFailsEvenWithForeignOutbox -->
        <test-method signature="sequentialSuitesUseDistinctIdsAndOnlyCurrentResults(org.testng.ITestContext)[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:01 EET" name="sequentialSuitesUseDistinctIdsAndOnlyCurrentResults" finished-at="2026-12-15T15:54:01 EET" duration-ms="48" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[org.testng.TestRunner@4a31924e]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sequentialSuitesUseDistinctIdsAndOnlyCurrentResults -->
        <test-method is-config="true" signature="stopLocalTcm()[pri:0, instance:com.erp.tests.framework.TcmReportListenerTest@78141c58]" started-at="2026-12-15T15:54:01 EET" name="stopLocalTcm" finished-at="2026-12-15T15:54:01 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- stopLocalTcm -->
      </class> <!-- com.erp.tests.framework.TcmReportListenerTest -->
      <class name="com.erp.tests.framework.BusinessRoleCatalogTest">
        <test-method signature="businessUnitOwnerNeedsNoAdditionalGrant()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="businessUnitOwnerNeedsNoAdditionalGrant" finished-at="2026-12-15T15:54:00 EET" duration-ms="114" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- businessUnitOwnerNeedsNoAdditionalGrant -->
        <test-method signature="catalogDefinesEveryBusinessRole()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="catalogDefinesEveryBusinessRole" finished-at="2026-12-15T15:54:00 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- catalogDefinesEveryBusinessRole -->
        <test-method signature="orderAdminMappingUsesExactDevRoleName()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="orderAdminMappingUsesExactDevRoleName" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- orderAdminMappingUsesExactDevRoleName -->
        <test-method signature="productionGroupDirectorUsesExactRole()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="productionGroupDirectorUsesExactRole" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- productionGroupDirectorUsesExactRole -->
        <test-method signature="projectOwnerMappingUsesGranularPermissions()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="projectOwnerMappingUsesGranularPermissions" finished-at="2026-12-15T15:54:00 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- projectOwnerMappingUsesGranularPermissions -->
        <test-method signature="regularActorsReceiveLocationHeadBeforeAdditionalRoles()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="regularActorsReceiveLocationHeadBeforeAdditionalRoles" finished-at="2026-12-15T15:54:00 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- regularActorsReceiveLocationHeadBeforeAdditionalRoles -->
        <test-method signature="resourceViewerMappingUsesGlobalTrackerRoleOnly()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="resourceViewerMappingUsesGlobalTrackerRoleOnly" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- resourceViewerMappingUsesGlobalTrackerRoleOnly -->
        <test-method signature="testCaseMetadataCarriesBusinessRoles()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="testCaseMetadataCarriesBusinessRoles" finished-at="2026-12-15T15:54:00 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testCaseMetadataCarriesBusinessRoles -->
        <test-method signature="unitKomirnikMappingIsCentralized()[pri:0, instance:com.erp.tests.framework.BusinessRoleCatalogTest@6406b84d]" started-at="2026-12-15T15:54:00 EET" name="unitKomirnikMappingIsCentralized" finished-at="2026-12-15T15:54:00 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unitKomirnikMappingIsCentralized -->
      </class> <!-- com.erp.tests.framework.BusinessRoleCatalogTest -->
      <class name="com.erp.tests.framework.ForBossReportContractTest">
        <test-method signature="deltaRejectsCancelledContributionAndChangesToUnrelatedGroups()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@14ca4b4d]" started-at="2026-12-15T15:54:09 EET" name="deltaRejectsCancelledContributionAndChangesToUnrelatedGroups" finished-at="2026-12-15T15:54:11 EET" duration-ms="1667" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- deltaRejectsCancelledContributionAndChangesToUnrelatedGroups -->
        <test-method signature="excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@14ca4b4d]" started-at="2026-12-15T15:54:11 EET" name="excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas" finished-at="2026-12-15T15:54:11 EET" duration-ms="338" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- excelReadsIndependentBlocksAndRejectsCancelledAmountsInFormulas -->
        <test-method signature="snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero()[pri:0, instance:com.erp.tests.framework.ForBossReportContractTest@14ca4b4d]" started-at="2026-12-15T15:54:11 EET" name="snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero" finished-at="2026-12-15T15:54:11 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- snapshotsRejectMissingFieldsAndDuplicateRowsInsteadOfTreatingThemAsZero -->
      </class> <!-- com.erp.tests.framework.ForBossReportContractTest -->
      <class name="com.erp.tests.framework.HttpClientInfrastructureTest">
        <test-method is-config="true" signature="startLocalServer()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:26 EET" name="startLocalServer" finished-at="2026-12-15T15:53:26 EET" duration-ms="83" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- startLocalServer -->
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:26 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T15:53:29 EET" duration-ms="2867" status="PASS">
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
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:29 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T15:53:30 EET" duration-ms="1413" status="PASS">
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
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:30 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T15:53:31 EET" duration-ms="1072" status="PASS">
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
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:31 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T15:53:33 EET" duration-ms="1107" status="PASS">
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
        <test-method signature="allRequestTypesRespectTheConfiguredTimeout(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:33 EET" name="allRequestTypesRespectTheConfiguredTimeout" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="1060" status="PASS">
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
        <test-method signature="enforcesBotGzipLimitOnDecodedBytes()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="enforcesBotGzipLimitOnDecodedBytes" finished-at="2026-12-15T15:53:34 EET" duration-ms="59" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enforcesBotGzipLimitOnDecodedBytes -->
        <test-method signature="masksEscapedJsonAndCaseInsensitiveHeaders()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="masksEscapedJsonAndCaseInsensitiveHeaders" finished-at="2026-12-15T15:53:34 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- masksEscapedJsonAndCaseInsensitiveHeaders -->
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="43" status="PASS">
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
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="39" status="PASS">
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
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="43" status="PASS">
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
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="47" status="PASS">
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
        <test-method signature="preservesJsonAndMultipartPayloads(java.lang.String)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesJsonAndMultipartPayloads" data-provider="requestKinds" finished-at="2026-12-15T15:53:34 EET" duration-ms="47" status="PASS">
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
        <test-method signature="preservesRepeatedFilePartsAndUkrainianFilenames()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="preservesRepeatedFilePartsAndUkrainianFilenames" finished-at="2026-12-15T15:53:34 EET" duration-ms="123" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesRepeatedFilePartsAndUkrainianFilenames -->
        <test-method signature="readsBotGzipResponseLargerThanTwentyMiB()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="readsBotGzipResponseLargerThanTwentyMiB" finished-at="2026-12-15T15:53:34 EET" duration-ms="287" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsBotGzipResponseLargerThanTwentyMiB -->
        <test-method signature="readsBotRelocationsUsingPagedEndpointContract()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:34 EET" name="readsBotRelocationsUsingPagedEndpointContract" finished-at="2026-12-15T15:53:36 EET" duration-ms="1294" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsBotRelocationsUsingPagedEndpointContract -->
        <test-method signature="redactsArtifactsAndLogsWithoutChangingTheWire(boolean)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:36 EET" name="redactsArtifactsAndLogsWithoutChangingTheWire" data-provider="verbose" finished-at="2026-12-15T15:53:37 EET" duration-ms="1537" status="PASS">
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
        <test-method signature="redactsArtifactsAndLogsWithoutChangingTheWire(boolean)[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:37 EET" name="redactsArtifactsAndLogsWithoutChangingTheWire" data-provider="verbose" finished-at="2026-12-15T15:53:37 EET" duration-ms="65" status="PASS">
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
        <test-method is-config="true" signature="stopLocalServer()[pri:0, instance:com.erp.tests.framework.HttpClientInfrastructureTest@4fc84c92]" started-at="2026-12-15T15:53:37 EET" name="stopLocalServer" finished-at="2026-12-15T15:53:37 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- stopLocalServer -->
      </class> <!-- com.erp.tests.framework.HttpClientInfrastructureTest -->
      <class name="com.erp.tests.framework.IntegrationPrerequisitesTest">
        <test-method signature="connectionFailureKeepsItsOriginalCause()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="connectionFailureKeepsItsOriginalCause" finished-at="2026-12-15T15:54:04 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- connectionFailureKeepsItsOriginalCause -->
        <test-method signature="enabledHealthyIntegrationRuns()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledHealthyIntegrationRuns" finished-at="2026-12-15T15:54:04 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- enabledHealthyIntegrationRuns -->
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="7" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="3" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="3" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="3" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="3" status="PASS">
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
        <test-method signature="enabledIntegrationFailuresNeverBecomeSkips(int,java.lang.String)[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="enabledIntegrationFailuresNeverBecomeSkips" data-provider="failedProbes" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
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
        <test-method signature="explicitlyDisabledIntegrationDoesNotProbe()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="explicitlyDisabledIntegrationDoesNotProbe" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitlyDisabledIntegrationDoesNotProbe -->
        <test-method signature="htmlLoginPageIsAFailureForEveryJsonConsumer()[pri:0, instance:com.erp.tests.framework.IntegrationPrerequisitesTest@a479c0c]" started-at="2026-12-15T15:54:04 EET" name="htmlLoginPageIsAFailureForEveryJsonConsumer" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- htmlLoginPageIsAFailureForEveryJsonConsumer -->
      </class> <!-- com.erp.tests.framework.IntegrationPrerequisitesTest -->
      <class name="com.erp.tests.framework.RemainderExportContractTest">
        <test-method signature="acceptsCorrectRowsWithReorderedColumns()[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:12 EET" name="acceptsCorrectRowsWithReorderedColumns" finished-at="2026-12-15T15:54:13 EET" duration-ms="398" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsCorrectRowsWithReorderedColumns -->
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="20" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="21" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="25" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="33" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="41" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="32" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="42" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="37" status="PASS">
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
        <test-method signature="rejectsCorruptedExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.RemainderExportContractTest@7e047d85]" started-at="2026-12-15T15:54:13 EET" name="rejectsCorruptedExport" data-provider="corruptions" finished-at="2026-12-15T15:54:13 EET" duration-ms="28" status="PASS">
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
        <test-method signature="acceptsDecimalsAndHeaderOnlyEmptyResult()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@1201c2f6]" started-at="2026-12-15T15:54:11 EET" name="acceptsDecimalsAndHeaderOnlyEmptyResult" finished-at="2026-12-15T15:54:11 EET" duration-ms="40" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsDecimalsAndHeaderOnlyEmptyResult -->
        <test-method signature="acceptsGlobalExportAndChecksOwnedSubset()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@1201c2f6]" started-at="2026-12-15T15:54:11 EET" name="acceptsGlobalExportAndChecksOwnedSubset" finished-at="2026-12-15T15:54:11 EET" duration-ms="34" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsGlobalExportAndChecksOwnedSubset -->
        <test-method signature="rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@1201c2f6]" started-at="2026-12-15T15:54:11 EET" name="rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned" finished-at="2026-12-15T15:54:11 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsGlobalRowsOutsidePeriodEvenIfTheyAreNotOwned -->
        <test-method signature="rejectsMissingDuplicateForeignOrStaleRows()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@1201c2f6]" started-at="2026-12-15T15:54:11 EET" name="rejectsMissingDuplicateForeignOrStaleRows" finished-at="2026-12-15T15:54:11 EET" duration-ms="93" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingDuplicateForeignOrStaleRows -->
        <test-method signature="rejectsUnfilteredRowsInEmptyExport()[pri:0, instance:com.erp.tests.framework.DefectExportContractTest@1201c2f6]" started-at="2026-12-15T15:54:11 EET" name="rejectsUnfilteredRowsInEmptyExport" finished-at="2026-12-15T15:54:11 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsUnfilteredRowsInEmptyExport -->
      </class> <!-- com.erp.tests.framework.DefectExportContractTest -->
      <class name="com.erp.tests.framework.ProductionRunContractTest">
        <test-method signature="existingSingleOutputRequestUsesCurrentWireFields()[pri:0, instance:com.erp.tests.framework.ProductionRunContractTest@3a72b2c9]" started-at="2026-12-15T15:54:05 EET" name="existingSingleOutputRequestUsesCurrentWireFields" finished-at="2026-12-15T15:54:05 EET" duration-ms="35" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- existingSingleOutputRequestUsesCurrentWireFields -->
        <test-method signature="outputProjectionPreservesRunCountForExistingSingleOutputChecks()[pri:0, instance:com.erp.tests.framework.ProductionRunContractTest@3a72b2c9]" started-at="2026-12-15T15:54:05 EET" name="outputProjectionPreservesRunCountForExistingSingleOutputChecks" finished-at="2026-12-15T15:54:05 EET" duration-ms="30" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- outputProjectionPreservesRunCountForExistingSingleOutputChecks -->
      </class> <!-- com.erp.tests.framework.ProductionRunContractTest -->
      <class name="com.erp.tests.framework.UserMeResponsePermissionTest">
        <test-method signature="aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@5274acd1]" started-at="2026-12-15T15:54:00 EET" name="aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations" finished-at="2026-12-15T15:54:00 EET" duration-ms="11" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- aggregatePermissionsUseGrantScopeToSeparateFullAndReadOnlyLocations -->
        <test-method signature="explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@5274acd1]" started-at="2026-12-15T15:54:00 EET" name="explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitLocationGrantIsAuthoritativeWhenAllowedStorageIdsLagsBehind -->
        <test-method signature="legacyPerLocationPermissionsRemainSupported()[pri:0, instance:com.erp.tests.framework.UserMeResponsePermissionTest@5274acd1]" started-at="2026-12-15T15:54:00 EET" name="legacyPerLocationPermissionsRemainSupported" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- legacyPerLocationPermissionsRemainSupported -->
      </class> <!-- com.erp.tests.framework.UserMeResponsePermissionTest -->
      <class name="com.erp.tests.framework.BatchIdentityContractTest">
        <test-method signature="repeatedStockSeedingUsesDistinctNewExternalBatches()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@269a37bc]" started-at="2026-12-15T15:54:05 EET" name="repeatedStockSeedingUsesDistinctNewExternalBatches" finished-at="2026-12-15T15:54:05 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- repeatedStockSeedingUsesDistinctNewExternalBatches -->
        <test-method signature="sendPreservesExistingBatchUuidAndRejectsMissingIdentity()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@269a37bc]" started-at="2026-12-15T15:54:05 EET" name="sendPreservesExistingBatchUuidAndRejectsMissingIdentity" finished-at="2026-12-15T15:54:05 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sendPreservesExistingBatchUuidAndRejectsMissingIdentity -->
        <test-method signature="writeOffPreservesDistinctUuidsForBatchesWithTheSameName()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@269a37bc]" started-at="2026-12-15T15:54:05 EET" name="writeOffPreservesDistinctUuidsForBatchesWithTheSameName" finished-at="2026-12-15T15:54:05 EET" duration-ms="33" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- writeOffPreservesDistinctUuidsForBatchesWithTheSameName -->
        <test-method signature="writeOffRejectsResponseThatLostBatchIdentity()[pri:0, instance:com.erp.tests.framework.BatchIdentityContractTest@269a37bc]" started-at="2026-12-15T15:54:05 EET" name="writeOffRejectsResponseThatLostBatchIdentity" finished-at="2026-12-15T15:54:05 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- writeOffRejectsResponseThatLostBatchIdentity -->
      </class> <!-- com.erp.tests.framework.BatchIdentityContractTest -->
      <class name="com.erp.tests.framework.TechMapUpdateContractTest">
        <test-method signature="createForExplicitLocationEnablesAndBindsOnlyThatLocation()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="createForExplicitLocationEnablesAndBindsOnlyThatLocation" finished-at="2026-12-15T15:54:05 EET" duration-ms="85" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createForExplicitLocationEnablesAndBindsOnlyThatLocation -->
        <test-method signature="createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest" finished-at="2026-12-15T15:54:05 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createWithoutLocationsBindsRuntimePrimaryAndPreservesCallerRequest -->
        <test-method signature="editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback" finished-at="2026-12-15T15:54:05 EET" duration-ms="46" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editSnapshotRetainsIndependentWeightSpecsWithoutMutatingReadback -->
        <test-method signature="formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues" finished-at="2026-12-15T15:54:05 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- formPayloadOmitsDatabaseRowIdsAndKeepsBusinessValues -->
        <test-method signature="mapRequestsSerializeUsageWithoutInventoryFields()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="mapRequestsSerializeUsageWithoutInventoryFields" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mapRequestsSerializeUsageWithoutInventoryFields -->
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T15:54:05 EET" duration-ms="159" status="PASS">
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
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T15:54:05 EET" duration-ms="27" status="PASS">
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
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T15:54:05 EET" duration-ms="16" status="PASS">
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
        <test-method signature="mutationStillRejectsBrokenBusinessFields(java.lang.String)[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="mutationStillRejectsBrokenBusinessFields" data-provider="invalidMutations" finished-at="2026-12-15T15:54:05 EET" duration-ms="27" status="PASS">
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
        <test-method signature="readsStillRequirePopulatedMetadata()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="readsStillRequirePopulatedMetadata" finished-at="2026-12-15T15:54:05 EET" duration-ms="31" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsStillRequirePopulatedMetadata -->
        <test-method signature="updateAcceptsResourceReferences()[pri:0, instance:com.erp.tests.framework.TechMapUpdateContractTest@10fa270e]" started-at="2026-12-15T15:54:05 EET" name="updateAcceptsResourceReferences" finished-at="2026-12-15T15:54:05 EET" duration-ms="22" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- updateAcceptsResourceReferences -->
      </class> <!-- com.erp.tests.framework.TechMapUpdateContractTest -->
      <class name="com.erp.tests.framework.LocalParallelOAuthRecoveryTest">
        <test-method signature="doesNotRetryFastCallbackRejection()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@5f7bd970]" started-at="2026-12-15T15:53:37 EET" name="doesNotRetryFastCallbackRejection" finished-at="2026-12-15T15:53:38 EET" duration-ms="568" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- doesNotRetryFastCallbackRejection -->
        <test-method signature="doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@5f7bd970]" started-at="2026-12-15T15:53:38 EET" name="doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile" finished-at="2026-12-15T15:53:43 EET" duration-ms="5342" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- doesNotRetrySlowCallbackRejectionOutsideLocalParallelProfile -->
        <test-method signature="preservesOAuthErrorWhenSecondCallbackAlsoFails()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@5f7bd970]" started-at="2026-12-15T15:53:43 EET" name="preservesOAuthErrorWhenSecondCallbackAlsoFails" finished-at="2026-12-15T15:53:54 EET" duration-ms="11048" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- preservesOAuthErrorWhenSecondCallbackAlsoFails -->
        <test-method signature="restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError()[pri:0, instance:com.erp.tests.framework.LocalParallelOAuthRecoveryTest@5f7bd970]" started-at="2026-12-15T15:53:54 EET" name="restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError" finished-at="2026-12-15T15:54:00 EET" duration-ms="5902" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- restartsLocalAuthorizationWithNewCookiesAndCodeAfterSlowCallbackError -->
      </class> <!-- com.erp.tests.framework.LocalParallelOAuthRecoveryTest -->
      <class name="com.erp.tests.framework.EquipmentCreateContractTest">
        <test-method signature="endpointMappingPreservesKitSpecifications()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="endpointMappingPreservesKitSpecifications" finished-at="2026-12-15T15:54:05 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- endpointMappingPreservesKitSpecifications -->
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T15:54:05 EET" duration-ms="23" status="PASS">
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
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T15:54:05 EET" duration-ms="12" status="PASS">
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
        <test-method signature="groupFixtureReadsUnitsFromTheCreationEnvelope(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="groupFixtureReadsUnitsFromTheCreationEnvelope" data-provider="kitSpecifications" finished-at="2026-12-15T15:54:05 EET" duration-ms="11" status="PASS">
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
        <test-method signature="groupFixtureStillChecksTheRequestedCount()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="groupFixtureStillChecksTheRequestedCount" finished-at="2026-12-15T15:54:05 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupFixtureStillChecksTheRequestedCount -->
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="8" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="7" status="PASS">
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
        <test-method signature="rejectsMalformedCreationResponses(java.lang.String)[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="rejectsMalformedCreationResponses" data-provider="invalidEnvelopes" finished-at="2026-12-15T15:54:05 EET" duration-ms="9" status="PASS">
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
        <test-method signature="singleFixtureReadsTheCreatedUnit()[pri:0, instance:com.erp.tests.framework.EquipmentCreateContractTest@106e816c]" started-at="2026-12-15T15:54:05 EET" name="singleFixtureReadsTheCreatedUnit" finished-at="2026-12-15T15:54:05 EET" duration-ms="19" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- singleFixtureReadsTheCreatedUnit -->
      </class> <!-- com.erp.tests.framework.EquipmentCreateContractTest -->
      <class name="com.erp.tests.framework.RuntimeTestDataTest">
        <test-method signature="explicitActorBindingSurvives401WithoutProvisioningDefaultUsers()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="explicitActorBindingSurvives401WithoutProvisioningDefaultUsers" finished-at="2026-12-15T15:54:03 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- explicitActorBindingSurvives401WithoutProvisioningDefaultUsers -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="reset" finished-at="2026-12-15T15:54:03 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="failedCreationIsNotCachedAsAUsableIdentity()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="failedCreationIsNotCachedAsAUsableIdentity" finished-at="2026-12-15T15:54:03 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- failedCreationIsNotCachedAsAUsableIdentity -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="reset" finished-at="2026-12-15T15:54:03 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="legacyOverridesCannotSelectStandUsersOrLocations()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="legacyOverridesCannotSelectStandUsersOrLocations" finished-at="2026-12-15T15:54:03 EET" duration-ms="21" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- legacyOverridesCannotSelectStandUsersOrLocations -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="reset" finished-at="2026-12-15T15:54:03 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:03 EET" name="locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation" finished-at="2026-12-15T15:54:04 EET" duration-ms="1525" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- locationProvisioningUsesAdminResponsesAndTracksEveryCreatedLocation -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="reset" finished-at="2026-12-15T15:54:04 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="missingSetupFailsBeforeAnyStandFallback()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="missingSetupFailsBeforeAnyStandFallback" finished-at="2026-12-15T15:54:04 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- missingSetupFailsBeforeAnyStandFallback -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="reset" finished-at="2026-12-15T15:54:04 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="newSuiteDoesNotReusePreviousUsersOrLocationIds()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="newSuiteDoesNotReusePreviousUsersOrLocationIds" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- newSuiteDoesNotReusePreviousUsersOrLocationIds -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="reset" finished-at="2026-12-15T15:54:04 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="packagedProfilesContainOnlyAdminApplicationCredentials()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="packagedProfilesContainOnlyAdminApplicationCredentials" finished-at="2026-12-15T15:54:04 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- packagedProfilesContainOnlyAdminApplicationCredentials -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="reset" finished-at="2026-12-15T15:54:04 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
        <test-method signature="repeatedAndConcurrentAccessCreatesOneIdentityPerSlot()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="repeatedAndConcurrentAccessCreatesOneIdentityPerSlot" finished-at="2026-12-15T15:54:04 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- repeatedAndConcurrentAccessCreatesOneIdentityPerSlot -->
        <test-method is-config="true" signature="reset()[pri:0, instance:com.erp.tests.framework.RuntimeTestDataTest@3ca43e5d]" started-at="2026-12-15T15:54:04 EET" name="reset" finished-at="2026-12-15T15:54:04 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- reset -->
      </class> <!-- com.erp.tests.framework.RuntimeTestDataTest -->
      <class name="com.erp.tests.framework.NonSeriesExportContractTest">
        <test-method signature="acceptsExactWorkbook()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="acceptsExactWorkbook" finished-at="2026-12-15T15:54:11 EET" duration-ms="43" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsExactWorkbook -->
        <test-method signature="rejectsForeignMaterials()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsForeignMaterials" finished-at="2026-12-15T15:54:11 EET" duration-ms="30" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsForeignMaterials -->
        <test-method signature="rejectsForeignProducts()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsForeignProducts" finished-at="2026-12-15T15:54:11 EET" duration-ms="23" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsForeignProducts -->
        <test-method signature="rejectsMissingPerUnitHeader()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsMissingPerUnitHeader" finished-at="2026-12-15T15:54:11 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingPerUnitHeader -->
        <test-method signature="rejectsTextInsteadOfNumber()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsTextInsteadOfNumber" finished-at="2026-12-15T15:54:11 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsTextInsteadOfNumber -->
        <test-method signature="rejectsUnmultipliedQuantity()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsUnmultipliedQuantity" finished-at="2026-12-15T15:54:11 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsUnmultipliedQuantity -->
        <test-method signature="rejectsWrongDescription()[pri:0, instance:com.erp.tests.framework.NonSeriesExportContractTest@31b2c451]" started-at="2026-12-15T15:54:11 EET" name="rejectsWrongDescription" finished-at="2026-12-15T15:54:11 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsWrongDescription -->
      </class> <!-- com.erp.tests.framework.NonSeriesExportContractTest -->
      <class name="com.erp.tests.framework.LocationProfileCatalogTest">
        <test-method signature="battalionParentPoolUsesGeneratedLocations()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@5fd5d6d1]" started-at="2026-12-15T15:54:00 EET" name="battalionParentPoolUsesGeneratedLocations" finished-at="2026-12-15T15:54:00 EET" duration-ms="51" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- battalionParentPoolUsesGeneratedLocations -->
        <test-method signature="battalionUnitProfileDefinesLocationWithoutMilitaryType()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@5fd5d6d1]" started-at="2026-12-15T15:54:00 EET" name="battalionUnitProfileDefinesLocationWithoutMilitaryType" finished-at="2026-12-15T15:54:00 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- battalionUnitProfileDefinesLocationWithoutMilitaryType -->
        <test-method signature="tsukProfilesUseSharedParentPool()[pri:0, instance:com.erp.tests.framework.LocationProfileCatalogTest@5fd5d6d1]" started-at="2026-12-15T15:54:00 EET" name="tsukProfilesUseSharedParentPool" finished-at="2026-12-15T15:54:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- tsukProfilesUseSharedParentPool -->
      </class> <!-- com.erp.tests.framework.LocationProfileCatalogTest -->
      <class name="com.erp.tests.framework.RegressionSuiteCompletenessTest">
        <test-method signature="allRunnableErpTestsAreRegisteredInRegressionSuite()[pri:0, instance:com.erp.tests.framework.RegressionSuiteCompletenessTest@2fb171f5]" started-at="2026-12-15T15:54:04 EET" name="allRunnableErpTestsAreRegisteredInRegressionSuite" finished-at="2026-12-15T15:54:05 EET" duration-ms="174" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- allRunnableErpTestsAreRegisteredInRegressionSuite -->
      </class> <!-- com.erp.tests.framework.RegressionSuiteCompletenessTest -->
      <class name="com.erp.tests.framework.FaitaUsageOracleTest">
        <test-method signature="compositeUsesEachPartMultiplierAndOneInitiator()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="compositeUsesEachPartMultiplierAndOneInitiator" finished-at="2026-12-15T15:54:09 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- compositeUsesEachPartMultiplierAndOneInitiator -->
        <test-method signature="pmTakesPriorityOverItsSbsParent()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="pmTakesPriorityOverItsSbsParent" finished-at="2026-12-15T15:54:09 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- pmTakesPriorityOverItsSbsParent -->
        <test-method signature="sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside" finished-at="2026-12-15T15:54:09 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sbsIncludesDirectChildrenAndLeavesGrandchildrenAndUnknownOutside -->
        <test-method signature="simpleUsesIdMappingAndIgnoresNameOnlyAliases()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="simpleUsesIdMappingAndIgnoresNameOnlyAliases" finished-at="2026-12-15T15:54:09 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- simpleUsesIdMappingAndIgnoresNameOnlyAliases -->
        <test-method signature="utcBoundaryUsesKyivCalendarDateInSummerAndWinter()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="utcBoundaryUsesKyivCalendarDateInSummerAndWinter" finished-at="2026-12-15T15:54:09 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- utcBoundaryUsesKyivCalendarDateInSummerAndWinter -->
        <test-method signature="zeroAndNullResourceMappingsDoNotCreatePhantomUsage()[pri:0, instance:com.erp.tests.framework.FaitaUsageOracleTest@3f04349b]" started-at="2026-12-15T15:54:09 EET" name="zeroAndNullResourceMappingsDoNotCreatePhantomUsage" finished-at="2026-12-15T15:54:09 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- zeroAndNullResourceMappingsDoNotCreatePhantomUsage -->
      </class> <!-- com.erp.tests.framework.FaitaUsageOracleTest -->
      <class name="com.erp.tests.framework.PlanAnalyticsExportContractTest">
        <test-method signature="acceptsDecimalsZeroesAndSeparateUnits()[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:07 EET" name="acceptsDecimalsZeroesAndSeparateUnits" finished-at="2026-12-15T15:54:07 EET" duration-ms="132" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsDecimalsZeroesAndSeparateUnits -->
        <test-method signature="primaryUsageIsIndependentOfLiveStock()[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:07 EET" name="primaryUsageIsIndependentOfLiveStock" finished-at="2026-12-15T15:54:07 EET" duration-ms="139" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- primaryUsageIsIndependentOfLiveStock -->
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:07 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:07 EET" duration-ms="154" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:07 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="100" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="112" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="113" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="97" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="91" status="PASS">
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
        <test-method signature="primaryUsageRejectsIncorrectCells(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="primaryUsageRejectsIncorrectCells" data-provider="primaryRegressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="69" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="57" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="55" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="66" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="76" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="36" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:08 EET" duration-ms="82" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:08 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:09 EET" duration-ms="116" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:09 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:09 EET" duration-ms="100" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:09 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:09 EET" duration-ms="70" status="PASS">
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
        <test-method signature="rejectsBrokenExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.PlanAnalyticsExportContractTest@3d41881]" started-at="2026-12-15T15:54:09 EET" name="rejectsBrokenExport" data-provider="regressions" finished-at="2026-12-15T15:54:09 EET" duration-ms="60" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="9" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="2" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="2" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="3" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="3" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="29" status="PASS">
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
        <test-method signature="failuresCannotBecomeZeroStock(int,java.lang.String,java.lang.String)[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="failuresCannotBecomeZeroStock" data-provider="failedResponses" finished-at="2026-12-15T15:54:13 EET" duration-ms="16" status="PASS">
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
        <test-method signature="missingResponseIsAnError()[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="missingResponseIsAnError" finished-at="2026-12-15T15:54:13 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- missingResponseIsAnError -->
        <test-method signature="validEmptyPageRepresentsZeroStock()[pri:0, instance:com.erp.utils.helpers.InventorySnapshotContractTest@3d306fd5]" started-at="2026-12-15T15:54:13 EET" name="validEmptyPageRepresentsZeroStock" finished-at="2026-12-15T15:54:13 EET" duration-ms="33" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- validEmptyPageRepresentsZeroStock -->
      </class> <!-- com.erp.utils.helpers.InventorySnapshotContractTest -->
      <class name="com.erp.tests.framework.XlsxColumnContractTest">
        <test-method signature="numericCountCannotHideTextAmountInAnyRow()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@53d3ae89]" started-at="2026-12-15T15:54:05 EET" name="numericCountCannotHideTextAmountInAnyRow" finished-at="2026-12-15T15:54:07 EET" duration-ms="1470" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- numericCountCannotHideTextAmountInAnyRow -->
        <test-method signature="readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@53d3ae89]" started-at="2026-12-15T15:54:07 EET" name="readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered" finished-at="2026-12-15T15:54:07 EET" duration-ms="60" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readsTwoReportMetricsByHeaderEvenWhenTheirColumnsAreReordered -->
        <test-method signature="selectsNamedColumnAndChecksEveryAmount()[pri:0, instance:com.erp.tests.framework.XlsxColumnContractTest@53d3ae89]" started-at="2026-12-15T15:54:07 EET" name="selectsNamedColumnAndChecksEveryAmount" finished-at="2026-12-15T15:54:07 EET" duration-ms="35" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- selectsNamedColumnAndChecksEveryAmount -->
      </class> <!-- com.erp.tests.framework.XlsxColumnContractTest -->
      <class name="com.erp.tests.framework.DisassembleExportContractTest">
        <test-method signature="acceptsAgreedSixColumnsWithoutBatchOrTechMap()[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="acceptsAgreedSixColumnsWithoutBatchOrTechMap" finished-at="2026-12-15T15:54:11 EET" duration-ms="41" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsAgreedSixColumnsWithoutBatchOrTechMap -->
        <test-method signature="acceptsOptionalColumnsAlongsideRequiredBusinessData()[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="acceptsOptionalColumnsAlongsideRequiredBusinessData" finished-at="2026-12-15T15:54:11 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsOptionalColumnsAlongsideRequiredBusinessData -->
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:11 EET" duration-ms="21" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:11 EET" duration-ms="23" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:11 EET" duration-ms="25" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:11 EET" duration-ms="24" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:11 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="24" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:12 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="25" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:12 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="24" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:12 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="24" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:12 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="25" status="PASS">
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
        <test-method signature="rejectsCorruptOrUnfilteredExport(java.lang.String)[pri:0, instance:com.erp.tests.framework.DisassembleExportContractTest@3bfbe2a6]" started-at="2026-12-15T15:54:12 EET" name="rejectsCorruptOrUnfilteredExport" data-provider="corruptExports" finished-at="2026-12-15T15:54:12 EET" duration-ms="28" status="PASS">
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
        <test-method signature="mapsContainerEnvironmentWithoutOverridingCliProperties()[pri:0, instance:com.erp.utils.config.DotEnvLoaderTest@33d75081]" started-at="2026-12-15T15:54:04 EET" name="mapsContainerEnvironmentWithoutOverridingCliProperties" finished-at="2026-12-15T15:54:04 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mapsContainerEnvironmentWithoutOverridingCliProperties -->
      </class> <!-- com.erp.utils.config.DotEnvLoaderTest -->
      <class name="com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases">
        <test-method signature="firstTestCreatesTwoStoragesThatCannotBeArchivedYet()[pri:10, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@100235c7]" started-at="2026-12-15T15:54:13 EET" name="firstTestCreatesTwoStoragesThatCannotBeArchivedYet" finished-at="2026-12-15T15:54:13 EET" duration-ms="35" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- firstTestCreatesTwoStoragesThatCannotBeArchivedYet -->
        <test-method is-config="true" signature="cleanupAfterMethod()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@100235c7]" started-at="2026-12-15T15:54:13 EET" name="cleanupAfterMethod" finished-at="2026-12-15T15:54:13 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAfterMethod -->
        <test-method signature="secondTestCreatesTwoStoragesThatCanBeArchived()[pri:20, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@100235c7]" started-at="2026-12-15T15:54:13 EET" name="secondTestCreatesTwoStoragesThatCanBeArchived" finished-at="2026-12-15T15:54:13 EET" duration-ms="27" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- secondTestCreatesTwoStoragesThatCanBeArchived -->
        <test-method is-config="true" signature="cleanupAfterMethod()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@100235c7]" started-at="2026-12-15T15:54:13 EET" name="cleanupAfterMethod" finished-at="2026-12-15T15:54:13 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAfterMethod -->
        <test-method is-config="true" signature="retryAfterClass()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases@100235c7]" started-at="2026-12-15T15:54:13 EET" name="retryAfterClass" finished-at="2026-12-15T15:54:13 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- retryAfterClass -->
      </class> <!-- com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases -->
      <class name="com.erp.tests.framework.CleanupIsolationTest">
        <test-method signature="cleanupCannotClaimAnExistingStorageOrTouchItsStock()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:01 EET" name="cleanupCannotClaimAnExistingStorageOrTouchItsStock" finished-at="2026-12-15T15:54:01 EET" duration-ms="28" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupCannotClaimAnExistingStorageOrTouchItsStock -->
        <test-method signature="concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:01 EET" name="concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership" finished-at="2026-12-15T15:54:01 EET" duration-ms="808" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentRegistrationsAreRetainedAndMalformedCreatesCannotClaimOwnership -->
        <test-method signature="holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:01 EET" name="holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage" finished-at="2026-12-15T15:54:02 EET" duration-ms="293" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- holdCleanupSkipsForeignOrdersAndFindsOwnedOrdersBeyondFirstPage -->
        <test-method signature="onlySuccessfulCreatesConferOwnershipAcrossExecutors()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="onlySuccessfulCreatesConferOwnershipAcrossExecutors" finished-at="2026-12-15T15:54:02 EET" duration-ms="96" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- onlySuccessfulCreatesConferOwnershipAcrossExecutors -->
        <test-method signature="overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry" finished-at="2026-12-15T15:54:02 EET" duration-ms="281" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- overriddenAfterMethodDefersFailedArchivesUntilTheClassRetry -->
        <test-method signature="prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions" finished-at="2026-12-15T15:54:02 EET" duration-ms="92" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prefixPurgeCannotDeleteOtherRunsIdenticallyNamedRegions -->
        <test-method signature="queryParameterExecutionAlsoTracksSuccessfulCreates()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="queryParameterExecutionAlsoTracksSuccessfulCreates" finished-at="2026-12-15T15:54:02 EET" duration-ms="42" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- queryParameterExecutionAlsoTracksSuccessfulCreates -->
        <test-method signature="rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership" finished-at="2026-12-15T15:54:02 EET" duration-ms="50" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rawDeleteAndUnarchiveUpdatePendingCleanupWithoutLosingOwnership -->
        <test-method signature="regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch" finished-at="2026-12-15T15:54:02 EET" duration-ms="87" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- regionCleanupRetainsFailuresAndDoesNotNeedCatalogSearch -->
        <test-method signature="storageSweepUsesRegisteredIdsAndRetriesFailures()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:02 EET" name="storageSweepUsesRegisteredIdsAndRetriesFailures" finished-at="2026-12-15T15:54:03 EET" duration-ms="43" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- storageSweepUsesRegisteredIdsAndRetriesFailures -->
        <test-method signature="trackedCleanupArchivesChildBeforeItsParent()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:03 EET" name="trackedCleanupArchivesChildBeforeItsParent" finished-at="2026-12-15T15:54:03 EET" duration-ms="77" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- trackedCleanupArchivesChildBeforeItsParent -->
        <test-method signature="visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched()[pri:0, instance:com.erp.tests.framework.CleanupIsolationTest@9863ed5]" started-at="2026-12-15T15:54:03 EET" name="visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched" finished-at="2026-12-15T15:54:03 EET" duration-ms="120" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilityPurgeLeavesForeignMembershipsAndGrantsUntouched -->
      </class> <!-- com.erp.tests.framework.CleanupIsolationTest -->
      <class name="com.erp.tests.framework.TcmResultOutboxTest">
        <test-method signature="concurrentAppendsProduceCompleteRecords()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:25 EET" name="concurrentAppendsProduceCompleteRecords" finished-at="2026-12-15T15:53:26 EET" duration-ms="652" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentAppendsProduceCompleteRecords -->
        <test-method signature="defaultPathsAreIsolatedByRunId()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:26 EET" name="defaultPathsAreIsolatedByRunId" finished-at="2026-12-15T15:53:26 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- defaultPathsAreIsolatedByRunId -->
        <test-method signature="deliveryMarkerBelongsToItsRun()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:26 EET" name="deliveryMarkerBelongsToItsRun" finished-at="2026-12-15T15:53:26 EET" duration-ms="29" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- deliveryMarkerBelongsToItsRun -->
        <test-method signature="filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:26 EET" name="filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused" finished-at="2026-12-15T15:53:26 EET" duration-ms="23" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- filtersForeignAndLegacyResultsWhenAnExplicitPathIsReused -->
        <test-method signature="roundTripsControlCharactersAndRecoversCompleteRecords()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:26 EET" name="roundTripsControlCharactersAndRecoversCompleteRecords" finished-at="2026-12-15T15:53:26 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- roundTripsControlCharactersAndRecoversCompleteRecords -->
        <test-method signature="runnerCanForwardResultRowsToStrictTcmDto()[pri:0, instance:com.erp.tests.framework.TcmResultOutboxTest@1db5de29]" started-at="2026-12-15T15:53:26 EET" name="runnerCanForwardResultRowsToStrictTcmDto" finished-at="2026-12-15T15:53:26 EET" duration-ms="99" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- runnerCanForwardResultRowsToStrictTcmDto -->
      </class> <!-- com.erp.tests.framework.TcmResultOutboxTest -->
      <class name="com.erp.tests.framework.LowValueWriteOffExportContractTest">
        <test-method signature="acceptsExactDecimalAndEmptyWorkbooks()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="acceptsExactDecimalAndEmptyWorkbooks" finished-at="2026-12-15T15:54:12 EET" duration-ms="60" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- acceptsExactDecimalAndEmptyWorkbooks -->
        <test-method signature="comparesReasonAndOptionalNotesIndependently()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="comparesReasonAndOptionalNotesIndependently" finished-at="2026-12-15T15:54:12 EET" duration-ms="94" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- comparesReasonAndOptionalNotesIndependently -->
        <test-method signature="rejectsMissingAndDuplicateOperations()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="rejectsMissingAndDuplicateOperations" finished-at="2026-12-15T15:54:12 EET" duration-ms="114" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsMissingAndDuplicateOperations -->
        <test-method signature="rejectsTextInsteadOfNumericAmount()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="rejectsTextInsteadOfNumericAmount" finished-at="2026-12-15T15:54:12 EET" duration-ms="62" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsTextInsteadOfNumericAmount -->
        <test-method signature="rejectsWrongDecimalAndForeignResource()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="rejectsWrongDecimalAndForeignResource" finished-at="2026-12-15T15:54:12 EET" duration-ms="128" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectsWrongDecimalAndForeignResource -->
        <test-method signature="requiresExactColumnNamesAndOrder()[pri:0, instance:com.erp.tests.framework.LowValueWriteOffExportContractTest@275ff5f8]" started-at="2026-12-15T15:54:12 EET" name="requiresExactColumnNamesAndOrder" finished-at="2026-12-15T15:54:12 EET" duration-ms="80" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- requiresExactColumnNamesAndOrder -->
      </class> <!-- com.erp.tests.framework.LowValueWriteOffExportContractTest -->
    </test> <!-- HTTP clients and TCM reporting -->
  </suite> <!-- Framework infrastructure -->
</testng-results>

```

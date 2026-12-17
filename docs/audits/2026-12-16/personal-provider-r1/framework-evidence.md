# Framework verification

TestNG summary: `{'ignored': '0', 'total': '193', 'passed': '193', 'failed': '0', 'skipped': '0'}`. Configuration failures/skips: 0.

Run: `mvn -o -f target-personal-provider.pom.xml test -Denv=dev -Dsuite=framework`; output under `target/personal-provider-framework-r2`.

Temporary POM adds only `<testExcludes><testExclude>**/EquipmentServiceRequestApiTest.java</testExclude></testExcludes>` to compiler configuration. Standard build limitation is recorded in report.md.

| Class | Actual results |
|---|---|
| `com.erp.tests.framework.BatchIdentityContractTest` | `{'PASS': 4}` |
| `com.erp.tests.framework.BusinessRoleCatalogTest` | `{'PASS': 9}` |
| `com.erp.tests.framework.CleanupIsolationTest` | `{'PASS': 12}` |
| `com.erp.tests.framework.CleanupIsolationTest$CleanupLifecycleCases` | `{'PASS': 2}` |
| `com.erp.tests.framework.DefectExportContractTest` | `{'PASS': 5}` |
| `com.erp.tests.framework.DisassembleExportContractTest` | `{'PASS': 12}` |
| `com.erp.tests.framework.EquipmentCreateContractTest` | `{'PASS': 14}` |
| `com.erp.tests.framework.FaitaUsageOracleTest` | `{'PASS': 6}` |
| `com.erp.tests.framework.ForBossReportContractTest` | `{'PASS': 3}` |
| `com.erp.tests.framework.HttpClientInfrastructureTest` | `{'PASS': 17}` |
| `com.erp.tests.framework.IntegrationPrerequisitesTest` | `{'PASS': 11}` |
| `com.erp.tests.framework.LocalParallelOAuthRecoveryTest` | `{'PASS': 4}` |
| `com.erp.tests.framework.LocationProfileCatalogTest` | `{'PASS': 3}` |
| `com.erp.tests.framework.LowValueWriteOffExportContractTest` | `{'PASS': 6}` |
| `com.erp.tests.framework.NonSeriesExportContractTest` | `{'PASS': 7}` |
| `com.erp.tests.framework.PlanAnalyticsExportContractTest` | `{'PASS': 19}` |
| `com.erp.tests.framework.ProductionRunContractTest` | `{'PASS': 2}` |
| `com.erp.tests.framework.RegressionSuiteCompletenessTest` | `{'PASS': 1}` |
| `com.erp.tests.framework.RemainderExportContractTest` | `{'PASS': 10}` |
| `com.erp.tests.framework.RuntimeTestDataTest` | `{'PASS': 8}` |
| `com.erp.tests.framework.TcmReportListenerTest` | `{'PASS': 4}` |
| `com.erp.tests.framework.TcmResultOutboxTest` | `{'PASS': 6}` |
| `com.erp.tests.framework.TechMapUpdateContractTest` | `{'PASS': 11}` |
| `com.erp.tests.framework.UserMeResponsePermissionTest` | `{'PASS': 3}` |
| `com.erp.tests.framework.XlsxColumnContractTest` | `{'PASS': 4}` |
| `com.erp.utils.config.DotEnvLoaderTest` | `{'PASS': 1}` |
| `com.erp.utils.helpers.InventorySnapshotContractTest` | `{'PASS': 9}` |

Regression completeness: `[('com.erp.tests.framework.RegressionSuiteCompletenessTest', 'allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]`.

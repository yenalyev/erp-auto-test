# Framework verification with the standard POM

Actual TestNG summary: `{'ignored': '0', 'total': '193', 'passed': '193', 'failed': '0', 'skipped': '0'}`. Non-PASS configuration fixtures: 0.

Command: `mvn -o test -Denv=dev -Dsuite=framework -Dtest.output.directory=target/personal-provider-standard-build`. Original `pom.xml`; no test excludes/includes or skip flags.

Full compilation succeeded: **704 main and 524 test sources**, including `EquipmentServiceRequestApiTest`. Its class SHA-256: `a86d3c9009e2842cd5be25b3af019199700077fff7aa919e80c9969194eefbb7`.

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

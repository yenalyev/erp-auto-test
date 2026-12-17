Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::staticFieldBase has been called by com.google.inject.internal.aop.HiddenClassDefiner (file:/C:/Program%20Files/JetBrains/IntelliJ%20IDEA%202025.3/plugins/maven/lib/maven3/lib/guice-5.1.0-classes.jar)
WARNING: Please consider reporting this to the maintainers of class com.google.inject.internal.aop.HiddenClassDefiner
WARNING: sun.misc.Unsafe::staticFieldBase will be removed in a future release
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------------------< com.erp:erp-test >--------------------------
[INFO] Building ERP Test 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 311 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 520 source files with javac [debug parameters target 21] to target\test-classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Recompile with -Xlint:unchecked for details.
[INFO] 
[INFO] --- surefire:3.5.2:test (default-test) @ erp-test ---
[INFO] Using auto detected provider org.apache.maven.surefire.testng.TestNGProvider
[WARNING] System property [env] overwritten by user properties from Maven session
[WARNING] The system property console.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property sun.stdout.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property stderr.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property sun.stderr.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[WARNING] The system property stdout.encoding is configured twice! The property appears in <argLine/> and any of <systemPropertyVariables/>, <systemProperties/> or user property.
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::objectFieldOffset has been called by org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor (file:/C:/Users/gigam/.m2/repository/org/aspectj/aspectjweaver/1.9.25/aspectjweaver-1.9.25.jar)
WARNING: Please consider reporting this to the maintainers of class org.aspectj.weaver.loadtime.ClassLoaderWeavingAdaptor
WARNING: sun.misc.Unsafe::objectFieldOffset will be removed in a future release
[INFO] Running TestSuite
11:02:19.464 [main] INFO  com.erp.utils.config.ConfigProvider - Loading configuration for environment: dev
11:02:19.488 [main] INFO  com.erp.utils.config.DotEnvLoader - Loaded 5 entries from C:\Users\gigam\IdeaProjects\erp-auto-test\.env.dev
11:02:19.591 [main] INFO  com.erp.utils.config.ConfigProvider - ✅ Configuration loaded successfully
11:02:19.616 [main] INFO  com.erp.utils.config.ConfigProvider - Base URL (frontend): https://dev.cukerochka.sbs
11:02:19.617 [main] INFO  com.erp.utils.config.ConfigProvider - Backend URL (API): https://dev.cukerochka.sbs/server
11:02:19.618 [main] INFO  com.erp.utils.config.ConfigProvider - Keycloak URL: http://localhost:8090
11:02:19.619 [main] INFO  com.erp.utils.config.ConfigProvider - Auth Username: vector
11:02:19.621 [main] INFO  com.erp.utils.config.ConfigProvider - Bot OAuth: tokenUrl=https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/token, clientId=inventory-bot, secretConfigured=true
11:02:19.631 [main] INFO  com.erp.listeners.TcmReportListener - TCM listener initialized for suite: Equipment assignment history migrations remoteRunId=equipment-assignment-migrations-20261216-r1 (outbox=C:\Users\gigam\AppData\Local\Temp\tcm-autotest\equipment-assignment-migrations-20261216-r1\tcm-results.jsonl)
11:02:19.845 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-MIG-001
11:02:20.964 [main] INFO  c.erp.listeners.TestCaseIdListener - 🏷️  Test Case ID: TC-EQ-AH-MIG-002
[ERROR] Tests run: 2, Failures: 2, Errors: 0, Skipped: 0, Time elapsed: 5.390 s <<< FAILURE! -- in TestSuite
[ERROR] com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.backfillPreservesEveryAssignmentExactlyOnce -- Time elapsed: 1.209 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
[test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d
File C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\test-equipment-assignment-backfill.ps1 cannot be loaded because 
running scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.c
om/fwlink/?LinkID=135170.
    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : UnauthorizedAccess
] 
expected: 0
 but was: 1
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.runMigration(EquipmentAssignmentMigrationTest.java:59)
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.lambda$backfillPreservesEveryAssignmentExactlyOnce$0(EquipmentAssignmentMigrationTest.java:27)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.backfillPreservesEveryAssignmentExactlyOnce(EquipmentAssignmentMigrationTest.java:26)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
	at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
	at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
	at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at org.testng.TestRunner.privateRun(TestRunner.java:739)
	at org.testng.TestRunner.run(TestRunner.java:614)
	at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
	at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
	at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
	at org.testng.SuiteRunner.run(SuiteRunner.java:312)
	at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
	at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
	at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
	at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
	at org.testng.TestNG.runSuites(TestNG.java:1112)
	at org.testng.TestNG.run(TestNG.java:1079)
	at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
	at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[ERROR] com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.dropPreservesUnifiedHistoryAndSiblings -- Time elapsed: 0.534 s <<< FAILURE!
org.opentest4j.AssertionFailedError: 
[test-equipment-assignment-drop.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d
File C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\test-equipment-assignment-drop.ps1 cannot be loaded because runn
ing scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.com/f
wlink/?LinkID=135170.
    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : UnauthorizedAccess
] 
expected: 0
 but was: 1
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.runMigration(EquipmentAssignmentMigrationTest.java:59)
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.lambda$dropPreservesUnifiedHistoryAndSiblings$0(EquipmentAssignmentMigrationTest.java:37)
	at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
	at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
	at io.qameta.allure.Allure.step(Allure.java:181)
	at io.qameta.allure.Allure.step(Allure.java:125)
	at io.qameta.allure.Allure.step(Allure.java:112)
	at com.erp.tests.functional.equipment.EquipmentAssignmentMigrationTest.dropPreservesUnifiedHistoryAndSiblings(EquipmentAssignmentMigrationTest.java:36)
	at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
	at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
	at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
	at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
	at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
	at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
	at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at org.testng.TestRunner.privateRun(TestRunner.java:739)
	at org.testng.TestRunner.run(TestRunner.java:614)
	at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
	at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
	at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
	at org.testng.SuiteRunner.run(SuiteRunner.java:312)
	at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
	at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
	at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
	at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
	at org.testng.TestNG.runSuites(TestNG.java:1112)
	at org.testng.TestNG.run(TestNG.java:1079)
	at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
	at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
	at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
	at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
	at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
	at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
	at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   EquipmentAssignmentMigrationTest.backfillPreservesEveryAssignmentExactlyOnce:26->lambda$backfillPreservesEveryAssignmentExactlyOnce$0:27->runMigration:59 [test-equipment-assignment-backfill.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d
File C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\test-equipment-assignment-backfill.ps1 cannot be loaded because 
running scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.c
om/fwlink/?LinkID=135170.
    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : UnauthorizedAccess
] 
expected: 0
 but was: 1
[ERROR]   EquipmentAssignmentMigrationTest.dropPreservesUnifiedHistoryAndSiblings:36->lambda$dropPreservesUnifiedHistoryAndSiblings$0:37->runMigration:59 [test-equipment-assignment-drop.ps1 at c81ebdd93f574d3ef46a4e7b40e164648de0fa8d
File C:\Users\gigam\IdeaProjects\erp-auto-test\scripts\test-equipment-assignment-drop.ps1 cannot be loaded because runn
ing scripts is disabled on this system. For more information, see about_Execution_Policies at https:/go.microsoft.com/f
wlink/?LinkID=135170.
    + CategoryInfo          : SecurityError: (:) [], ParentContainsErrorRecordException
    + FullyQualifiedErrorId : UnauthorizedAccess
] 
expected: 0
 but was: 1
[INFO] 
[ERROR] Tests run: 2, Failures: 2, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  49.020 s
[INFO] Finished at: 2026-12-16T11:02:21+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.2:test (default-test) on project erp-test: There are test failures.
[ERROR] 
[ERROR] See C:\Users\gigam\IdeaProjects\erp-auto-test\docs\audits\2026-12-16\equipment-assignment-history-r1\migrations\surefire for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

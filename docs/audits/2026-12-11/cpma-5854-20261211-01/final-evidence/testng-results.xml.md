```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="9" passed="7" failed="2" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-11T17:28:40 EET" name="Equipment bulk edit" finished-at="2026-12-11T17:33:01 EET" duration-ms="260075">
    <groups>
      <group name="equipment-bulk-edit">
        <method signature="EquipmentBulkEditApiTest.changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" name="changesOnlyProviderForEverySelectedUnit" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" name="concurrentBatchesPreserveAtomicProvider" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" name="invalidRequestChangesNoUnits" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" name="scopedPermissionsRejectEntireMixedSelection" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditUiTest.commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" name="commonProviderPrefillAndDirtyState" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" name="groupedCountCollapsedListScrollAndReopen" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" name="mixedProvidersSaveAndPreserveFiltersAndSort" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" name="readerCannotSeeBulkEditAction" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
      </group> <!-- equipment-bulk-edit -->
    </groups>
    <test started-at="2026-12-11T17:28:40 EET" name="Bulk edit API and UI" finished-at="2026-12-11T17:33:01 EET" duration-ms="260075">
      <class name="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:33 EET" name="globalSetup" finished-at="2026-12-11T17:28:40 EET" duration-ms="7266" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:41 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:28:41 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:41 EET" name="setupFunctionalContext" finished-at="2026-12-11T17:28:41 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:41 EET" name="testSetup" finished-at="2026-12-11T17:28:41 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:41 EET" name="arrange" finished-at="2026-12-11T17:28:51 EET" duration-ms="10161" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:28:51 EET" name="changesOnlyProviderForEverySelectedUnit" finished-at="2026-12-11T17:29:04 EET" duration-ms="13256" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- changesOnlyProviderForEverySelectedUnit -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:04 EET" name="cleanup" finished-at="2026-12-11T17:29:17 EET" duration-ms="12339" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:17 EET" name="testTeardown" finished-at="2026-12-11T17:29:17 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:17 EET" name="testSetup" finished-at="2026-12-11T17:29:17 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:17 EET" name="arrange" finished-at="2026-12-11T17:29:18 EET" duration-ms="1710" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:18 EET" name="concurrentBatchesPreserveAtomicProvider" finished-at="2026-12-11T17:29:26 EET" duration-ms="8145" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentBatchesPreserveAtomicProvider -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:26 EET" name="cleanup" finished-at="2026-12-11T17:29:37 EET" duration-ms="10059" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:37 EET" name="testTeardown" finished-at="2026-12-11T17:29:37 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:37 EET" name="testSetup" finished-at="2026-12-11T17:29:37 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:37 EET" name="arrange" finished-at="2026-12-11T17:29:38 EET" duration-ms="1886" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:38 EET" name="invalidRequestChangesNoUnits" finished-at="2026-12-11T17:29:47 EET" duration-ms="8144" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- invalidRequestChangesNoUnits -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:47 EET" name="cleanup" finished-at="2026-12-11T17:29:56 EET" duration-ms="9021" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:56 EET" name="testTeardown" finished-at="2026-12-11T17:29:56 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:56 EET" name="testSetup" finished-at="2026-12-11T17:29:56 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:56 EET" name="arrange" finished-at="2026-12-11T17:29:57 EET" duration-ms="1720" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:29:57 EET" name="scopedPermissionsRejectEntireMixedSelection" finished-at="2026-12-11T17:30:28 EET" duration-ms="30221" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- scopedPermissionsRejectEntireMixedSelection -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:30:28 EET" name="cleanup" finished-at="2026-12-11T17:30:41 EET" duration-ms="13130" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:30:41 EET" name="testTeardown" finished-at="2026-12-11T17:30:41 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:30:41 EET" name="classTeardown" finished-at="2026-12-11T17:30:41 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@4a1a256d]" started-at="2026-12-11T17:33:01 EET" name="globalTeardown" finished-at="2026-12-11T17:33:01 EET" duration-ms="128" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.equipment.EquipmentBulkEditApiTest -->
      <class name="com.erp.tests.ui.EquipmentBulkEditUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:30:41 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:30:41 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:30:41 EET" name="testSetup" finished-at="2026-12-11T17:30:41 EET" duration-ms="73" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:30:41 EET" name="arrange" finished-at="2026-12-11T17:30:43 EET" duration-ms="2498" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:30:43 EET" name="commonProviderPrefillAndDirtyState" finished-at="2026-12-11T17:30:58 EET" duration-ms="14610" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- commonProviderPrefillAndDirtyState -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:30:58 EET" name="cleanup" finished-at="2026-12-11T17:31:08 EET" duration-ms="9677" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:08 EET" name="uiTestTeardown" finished-at="2026-12-11T17:31:08 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:08 EET" name="testTeardown" finished-at="2026-12-11T17:31:08 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:08 EET" name="testSetup" finished-at="2026-12-11T17:31:08 EET" duration-ms="85" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:08 EET" name="arrange" finished-at="2026-12-11T17:31:10 EET" duration-ms="1724" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:10 EET" name="groupedCountCollapsedListScrollAndReopen" finished-at="2026-12-11T17:31:38 EET" duration-ms="28135" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
[Довга назва й кількість залишаються всередині модалки] 
Expecting actual:
  1428.0625
to be less than or equal to:
  864.0 
at EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:69)
-- failure 2 --
[Бейджі залишаються всередині модалки] 
Expecting actual:
  1441.0625
to be less than or equal to:
  864.0 
at EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:72)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
[Довга назва й кількість залишаються всередині модалки] 
Expecting actual:
  1428.0625
to be less than or equal to:
  864.0 
at EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:69)
-- failure 2 --
[Бейджі залишаються всередині модалки] 
Expecting actual:
  1441.0625
to be less than or equal to:
  864.0 
at EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:72)
at com.erp.tests.ui.EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:82)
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
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupedCountCollapsedListScrollAndReopen -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:38 EET" name="cleanup" finished-at="2026-12-11T17:31:55 EET" duration-ms="16928" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:55 EET" name="uiTestTeardown" finished-at="2026-12-11T17:31:55 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:55 EET" name="testTeardown" finished-at="2026-12-11T17:31:55 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:55 EET" name="testSetup" finished-at="2026-12-11T17:31:55 EET" duration-ms="59" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:55 EET" name="arrange" finished-at="2026-12-11T17:31:56 EET" duration-ms="1554" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:31:56 EET" name="mixedProvidersSaveAndPreserveFiltersAndSort" finished-at="2026-12-11T17:32:05 EET" duration-ms="8945" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[
expected: "page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CDESC%2Cignorecase"
 but was: "page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CASC%2Cignorecase"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: 
expected: "page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CDESC%2Cignorecase"
 but was: "page=0&size=100&name=eqqty-3fc9d264-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16109&nonSeries=false&sort=name%2CASC%2Cignorecase"
at com.erp.tests.ui.EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort(EquipmentBulkEditUiTest.java:141)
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
]]>
            </full-stacktrace>
          </exception> <!-- org.opentest4j.AssertionFailedError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mixedProvidersSaveAndPreserveFiltersAndSort -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:05 EET" name="cleanup" finished-at="2026-12-11T17:32:15 EET" duration-ms="9979" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:15 EET" name="uiTestTeardown" finished-at="2026-12-11T17:32:15 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:15 EET" name="testTeardown" finished-at="2026-12-11T17:32:15 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:15 EET" name="testSetup" finished-at="2026-12-11T17:32:16 EET" duration-ms="61" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:16 EET" name="arrange" finished-at="2026-12-11T17:32:17 EET" duration-ms="1639" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:17 EET" name="readerCannotSeeBulkEditAction" finished-at="2026-12-11T17:32:31 EET" duration-ms="13839" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readerCannotSeeBulkEditAction -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:31 EET" name="cleanup" finished-at="2026-12-11T17:32:42 EET" duration-ms="10895" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:42 EET" name="uiTestTeardown" finished-at="2026-12-11T17:32:42 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:42 EET" name="testTeardown" finished-at="2026-12-11T17:32:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:42 EET" name="testSetup" finished-at="2026-12-11T17:32:42 EET" duration-ms="80" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:42 EET" name="arrange" finished-at="2026-12-11T17:32:44 EET" duration-ms="1585" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:44 EET" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" finished-at="2026-12-11T17:32:51 EET" duration-ms="7527" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectedSaveKeepsDialogSelectionAndSupportsRetry -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:32:51 EET" name="cleanup" finished-at="2026-12-11T17:33:01 EET" duration-ms="9241" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:33:01 EET" name="uiTestTeardown" finished-at="2026-12-11T17:33:01 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:33:01 EET" name="testTeardown" finished-at="2026-12-11T17:33:01 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@79e7188e]" started-at="2026-12-11T17:33:01 EET" name="classTeardown" finished-at="2026-12-11T17:33:01 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.EquipmentBulkEditUiTest -->
    </test> <!-- Bulk edit API and UI -->
  </suite> <!-- Equipment bulk edit -->
</testng-results>

```

```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="9" passed="5" failed="4" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-11T17:16:50 EET" name="Equipment bulk edit" finished-at="2026-12-11T17:20:07 EET" duration-ms="196590">
    <groups>
      <group name="equipment-bulk-edit">
        <method signature="EquipmentBulkEditApiTest.changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" name="changesOnlyProviderForEverySelectedUnit" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" name="concurrentBatchesPreserveAtomicProvider" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" name="invalidRequestChangesNoUnits" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" name="scopedPermissionsRejectEntireMixedSelection" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditUiTest.commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" name="commonProviderPrefillAndDirtyState" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" name="groupedCountCollapsedListScrollAndReopen" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" name="mixedProvidersSaveAndPreserveFiltersAndSort" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" name="readerCannotSeeBulkEditAction" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
      </group> <!-- equipment-bulk-edit -->
    </groups>
    <test started-at="2026-12-11T17:16:50 EET" name="Bulk edit API and UI" finished-at="2026-12-11T17:20:07 EET" duration-ms="196590">
      <class name="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:16:36 EET" name="globalSetup" finished-at="2026-12-11T17:16:50 EET" duration-ms="14308" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:16:50 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:16:50 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:16:50 EET" name="setupFunctionalContext" finished-at="2026-12-11T17:16:50 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:16:50 EET" name="testSetup" finished-at="2026-12-11T17:16:50 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:16:51 EET" name="arrange" finished-at="2026-12-11T17:17:05 EET" duration-ms="14003" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:05 EET" name="changesOnlyProviderForEverySelectedUnit" finished-at="2026-12-11T17:17:17 EET" duration-ms="12256" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- changesOnlyProviderForEverySelectedUnit -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:17 EET" name="cleanup" finished-at="2026-12-11T17:17:29 EET" duration-ms="11724" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:29 EET" name="testTeardown" finished-at="2026-12-11T17:17:29 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:29 EET" name="testSetup" finished-at="2026-12-11T17:17:29 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:29 EET" name="arrange" finished-at="2026-12-11T17:17:30 EET" duration-ms="1354" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:30 EET" name="concurrentBatchesPreserveAtomicProvider" finished-at="2026-12-11T17:17:36 EET" duration-ms="5862" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentBatchesPreserveAtomicProvider -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:36 EET" name="cleanup" finished-at="2026-12-11T17:17:45 EET" duration-ms="9121" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:45 EET" name="testTeardown" finished-at="2026-12-11T17:17:45 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:45 EET" name="testSetup" finished-at="2026-12-11T17:17:45 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:45 EET" name="arrange" finished-at="2026-12-11T17:17:47 EET" duration-ms="1618" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:47 EET" name="invalidRequestChangesNoUnits" finished-at="2026-12-11T17:17:52 EET" duration-ms="5482" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- invalidRequestChangesNoUnits -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:17:52 EET" name="cleanup" finished-at="2026-12-11T17:18:01 EET" duration-ms="9161" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:01 EET" name="testTeardown" finished-at="2026-12-11T17:18:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:01 EET" name="testSetup" finished-at="2026-12-11T17:18:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:01 EET" name="arrange" finished-at="2026-12-11T17:18:03 EET" duration-ms="1600" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:03 EET" name="scopedPermissionsRejectEntireMixedSelection" finished-at="2026-12-11T17:18:10 EET" duration-ms="6696" status="FAIL">
          <exception class="java.lang.IllegalArgumentException">
            <message>
              <![CDATA[Unknown canonical permission keys: [storage.read]]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.IllegalArgumentException: Unknown canonical permission keys: [storage.read]
at com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:172)
at com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:133)
at com.erp.fixtures.EquipmentBulkEditFixture.bindActor(EquipmentBulkEditFixture.java:84)
at com.erp.tests.functional.equipment.EquipmentBulkEditApiTest.scopedPermissionsRejectEntireMixedSelection(EquipmentBulkEditApiTest.java:71)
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
          </exception> <!-- java.lang.IllegalArgumentException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- scopedPermissionsRejectEntireMixedSelection -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:10 EET" name="cleanup" finished-at="2026-12-11T17:18:18 EET" duration-ms="8377" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:18 EET" name="testTeardown" finished-at="2026-12-11T17:18:18 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:18:18 EET" name="classTeardown" finished-at="2026-12-11T17:18:18 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@29896529]" started-at="2026-12-11T17:20:07 EET" name="globalTeardown" finished-at="2026-12-11T17:20:07 EET" duration-ms="136" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.equipment.EquipmentBulkEditApiTest -->
      <class name="com.erp.tests.ui.EquipmentBulkEditUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:18 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:18:18 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:18 EET" name="testSetup" finished-at="2026-12-11T17:18:18 EET" duration-ms="77" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:18 EET" name="arrange" finished-at="2026-12-11T17:18:20 EET" duration-ms="2364" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:20 EET" name="commonProviderPrefillAndDirtyState" finished-at="2026-12-11T17:18:26 EET" duration-ms="5409" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- commonProviderPrefillAndDirtyState -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:26 EET" name="cleanup" finished-at="2026-12-11T17:18:34 EET" duration-ms="7676" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:34 EET" name="uiTestTeardown" finished-at="2026-12-11T17:18:34 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:34 EET" name="testTeardown" finished-at="2026-12-11T17:18:34 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:34 EET" name="testSetup" finished-at="2026-12-11T17:18:34 EET" duration-ms="88" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:34 EET" name="arrange" finished-at="2026-12-11T17:18:35 EET" duration-ms="1298" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:35 EET" name="groupedCountCollapsedListScrollAndReopen" finished-at="2026-12-11T17:18:36 EET" duration-ms="599" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[
expected: "eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна "
 but was: "eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: 
expected: "eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна "
 but was: "eqqty-5a38c187-А-Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна Довга назва майна"
at com.erp.fixtures.EquipmentQuantityFixture.assertCreated(EquipmentQuantityFixture.java:109)
at com.erp.fixtures.EquipmentBulkEditFixture.create(EquipmentBulkEditFixture.java:39)
at com.erp.tests.ui.EquipmentBulkEditUiTest.create(EquipmentBulkEditUiTest.java:37)
at com.erp.tests.ui.EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen(EquipmentBulkEditUiTest.java:46)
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
        </test-method> <!-- groupedCountCollapsedListScrollAndReopen -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:36 EET" name="cleanup" finished-at="2026-12-11T17:18:43 EET" duration-ms="7676" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:43 EET" name="uiTestTeardown" finished-at="2026-12-11T17:18:43 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:43 EET" name="testTeardown" finished-at="2026-12-11T17:18:43 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:43 EET" name="testSetup" finished-at="2026-12-11T17:18:44 EET" duration-ms="86" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:44 EET" name="arrange" finished-at="2026-12-11T17:18:45 EET" duration-ms="1549" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:18:45 EET" name="mixedProvidersSaveAndPreserveFiltersAndSort" finished-at="2026-12-11T17:19:22 EET" duration-ms="37285" status="FAIL">
          <exception class="com.microsoft.playwright.TimeoutError">
            <message>
              <![CDATA[Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first().getByRole(AriaRole.BUTTON)
]]>
            </message>
            <full-stacktrace>
              <![CDATA[com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first().getByRole(AriaRole.BUTTON)

at com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)
at com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)
at com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)
at com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)
at com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)
at com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)
at com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)
at com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)
at com.microsoft.playwright.Locator.click(Locator.java:2493)
at com.erp.tests.ui.EquipmentBulkEditUiTest.lambda$mixedProvidersSaveAndPreserveFiltersAndSort$2(EquipmentBulkEditUiTest.java:105)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:128)
at com.microsoft.playwright.impl.PageImpl.waitForEventWithTimeout(PageImpl.java:535)
at com.microsoft.playwright.impl.PageImpl.waitForResponseImpl(PageImpl.java:1584)
at com.microsoft.playwright.impl.PageImpl.lambda$waitForResponse$94(PageImpl.java:1576)
at com.microsoft.playwright.impl.WaitForEventLogger.lambda$get$0(WaitForEventLogger.java:50)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
at com.microsoft.playwright.impl.WaitForEventLogger.get(WaitForEventLogger.java:41)
at com.microsoft.playwright.impl.ChannelOwner.withWaitLogging(ChannelOwner.java:87)
at com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1570)
at com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1566)
at com.microsoft.playwright.Page.waitForResponse(Page.java:8220)
at com.erp.tests.ui.EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort(EquipmentBulkEditUiTest.java:105)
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
Caused by: com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-17483308666610846855\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first().getByRole(AriaRole.BUTTON)

at com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)
at com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)
... 55 more
]]>
            </full-stacktrace>
          </exception> <!-- com.microsoft.playwright.TimeoutError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mixedProvidersSaveAndPreserveFiltersAndSort -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:22 EET" name="cleanup" finished-at="2026-12-11T17:19:32 EET" duration-ms="9817" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:32 EET" name="uiTestTeardown" finished-at="2026-12-11T17:19:32 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:32 EET" name="testTeardown" finished-at="2026-12-11T17:19:32 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:32 EET" name="testSetup" finished-at="2026-12-11T17:19:32 EET" duration-ms="66" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:32 EET" name="arrange" finished-at="2026-12-11T17:19:34 EET" duration-ms="1635" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:34 EET" name="readerCannotSeeBulkEditAction" finished-at="2026-12-11T17:19:41 EET" duration-ms="6521" status="FAIL">
          <exception class="java.lang.IllegalArgumentException">
            <message>
              <![CDATA[Unknown canonical permission keys: [storage.read]]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.IllegalArgumentException: Unknown canonical permission keys: [storage.read]
at com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:172)
at com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:133)
at com.erp.fixtures.EquipmentBulkEditFixture.bindActor(EquipmentBulkEditFixture.java:84)
at com.erp.tests.ui.EquipmentBulkEditUiTest.readerCannotSeeBulkEditAction(EquipmentBulkEditUiTest.java:145)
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
          </exception> <!-- java.lang.IllegalArgumentException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readerCannotSeeBulkEditAction -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:41 EET" name="cleanup" finished-at="2026-12-11T17:19:50 EET" duration-ms="9357" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:50 EET" name="uiTestTeardown" finished-at="2026-12-11T17:19:50 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:50 EET" name="testTeardown" finished-at="2026-12-11T17:19:50 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:50 EET" name="testSetup" finished-at="2026-12-11T17:19:50 EET" duration-ms="75" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:50 EET" name="arrange" finished-at="2026-12-11T17:19:52 EET" duration-ms="1657" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:52 EET" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" finished-at="2026-12-11T17:19:58 EET" duration-ms="6115" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectedSaveKeepsDialogSelectionAndSupportsRetry -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:19:58 EET" name="cleanup" finished-at="2026-12-11T17:20:07 EET" duration-ms="8884" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:20:07 EET" name="uiTestTeardown" finished-at="2026-12-11T17:20:07 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:20:07 EET" name="testTeardown" finished-at="2026-12-11T17:20:07 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@3cdc7b09]" started-at="2026-12-11T17:20:07 EET" name="classTeardown" finished-at="2026-12-11T17:20:07 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.EquipmentBulkEditUiTest -->
    </test> <!-- Bulk edit API and UI -->
  </suite> <!-- Equipment bulk edit -->
</testng-results>

```

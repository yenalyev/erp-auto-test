```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="1" passed="0" failed="1" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-11T17:37:51 EET" name="Surefire suite" finished-at="2026-12-11T17:38:24 EET" duration-ms="33204">
    <groups>
      <group name="equipment-bulk-edit">
        <method signature="EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" name="mixedProvidersSaveAndPreserveFiltersAndSort" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
      </group> <!-- equipment-bulk-edit -->
    </groups>
    <test started-at="2026-12-11T17:37:51 EET" name="Surefire test" finished-at="2026-12-11T17:38:24 EET" duration-ms="33204">
      <class name="com.erp.tests.ui.EquipmentBulkEditUiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:37:43 EET" name="globalSetup" finished-at="2026-12-11T17:37:51 EET" duration-ms="8052" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:37:51 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:37:51 EET" duration-ms="51" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:37:51 EET" name="testSetup" finished-at="2026-12-11T17:37:51 EET" duration-ms="109" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:37:51 EET" name="arrange" finished-at="2026-12-11T17:38:01 EET" duration-ms="10359" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:01 EET" name="mixedProvidersSaveAndPreserveFiltersAndSort" finished-at="2026-12-11T17:38:14 EET" duration-ms="12168" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[
expected: "page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CDESC%2Cignorecase"
 but was: "page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CASC%2Cignorecase"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: 
expected: "page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CDESC%2Cignorecase"
 but was: "page=0&size=100&name=eqqty-4931831e-mixed&statuses=AVAILABLE&statuses=ASSIGNED&statuses=IN_REPAIR&statuses=IN_MODIFICATION&storageIds=16121&nonSeries=false&sort=name%2CASC%2Cignorecase"
at com.erp.tests.ui.EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort(EquipmentBulkEditUiTest.java:144)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeSingleClass(TestNGDirectoryTestSuite.java:102)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:91)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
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
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:14 EET" name="cleanup" finished-at="2026-12-11T17:38:24 EET" duration-ms="10131" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:24 EET" name="uiTestTeardown" finished-at="2026-12-11T17:38:24 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:24 EET" name="testTeardown" finished-at="2026-12-11T17:38:24 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:24 EET" name="classTeardown" finished-at="2026-12-11T17:38:24 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@7a583586]" started-at="2026-12-11T17:38:24 EET" name="globalTeardown" finished-at="2026-12-11T17:38:24 EET" duration-ms="118" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.ui.EquipmentBulkEditUiTest -->
    </test> <!-- Surefire test -->
  </suite> <!-- Surefire suite -->
</testng-results>

```

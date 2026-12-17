```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="1" passed="0" failed="1" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T14:28:49 EET" name="Surefire suite" finished-at="2026-12-15T14:29:17 EET" duration-ms="28438">
    <groups>
    </groups>
    <test started-at="2026-12-15T14:28:49 EET" name="Surefire test" finished-at="2026-12-15T14:29:17 EET" duration-ms="28438">
      <class name="com.erp.tests.ui.DefectAttachmentsUiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:28:41 EET" name="globalSetup" finished-at="2026-12-15T14:28:49 EET" duration-ms="7229" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:28:49 EET" name="baseTestClassSetup" finished-at="2026-12-15T14:28:49 EET" duration-ms="56" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:28:49 EET" name="prepareAttachments" finished-at="2026-12-15T14:29:07 EET" duration-ms="18422" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:07 EET" name="testSetup" finished-at="2026-12-15T14:29:07 EET" duration-ms="93" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:07 EET" name="prepareSession" finished-at="2026-12-15T14:29:07 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="migratedLegacyAttachmentIsVisibleAndDownloadable()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:07 EET" name="migratedLegacyAttachmentIsVisibleAndDownloadable" finished-at="2026-12-15T14:29:09 EET" duration-ms="1220" status="FAIL">
          <exception class="java.lang.IllegalStateException">
            <message>
              <![CDATA[Read-only legacy attachment discovery failed]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.IllegalStateException: Read-only legacy attachment discovery failed
at com.erp.fixtures.DefectAttachmentFixture.discoverLegacyAttachment(DefectAttachmentFixture.java:168)
at com.erp.tests.ui.DefectAttachmentsUiTest.migratedLegacyAttachmentIsVisibleAndDownloadable(DefectAttachmentsUiTest.java:223)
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
Caused by: org.postgresql.util.PSQLException: ERROR: column s.active does not exist
  Hint: Perhaps you meant to reference the column "s.is_active".
  Position: 320
at org.postgresql.core.v3.QueryExecutorImpl.receiveErrorResponse(QueryExecutorImpl.java:2733)
at org.postgresql.core.v3.QueryExecutorImpl.processResults(QueryExecutorImpl.java:2420)
at org.postgresql.core.v3.QueryExecutorImpl.execute(QueryExecutorImpl.java:372)
at org.postgresql.jdbc.PgStatement.executeInternal(PgStatement.java:517)
at org.postgresql.jdbc.PgStatement.execute(PgStatement.java:434)
at org.postgresql.jdbc.PgStatement.executeWithFlags(PgStatement.java:356)
at org.postgresql.jdbc.PgStatement.executeCachedSql(PgStatement.java:341)
at org.postgresql.jdbc.PgStatement.executeWithFlags(PgStatement.java:317)
at org.postgresql.jdbc.PgStatement.executeQuery(PgStatement.java:266)
at com.erp.fixtures.DefectAttachmentFixture.discoverLegacyAttachment(DefectAttachmentFixture.java:142)
... 32 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.IllegalStateException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- migratedLegacyAttachmentIsVisibleAndDownloadable -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:09 EET" name="uiTestTeardown" finished-at="2026-12-15T14:29:09 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:09 EET" name="testTeardown" finished-at="2026-12-15T14:29:09 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:09 EET" name="cleanupAttachments" finished-at="2026-12-15T14:29:17 EET" duration-ms="8288" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:17 EET" name="classTeardown" finished-at="2026-12-15T14:29:17 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53c6f96d]" started-at="2026-12-15T14:29:17 EET" name="globalTeardown" finished-at="2026-12-15T14:29:17 EET" duration-ms="127" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.ui.DefectAttachmentsUiTest -->
    </test> <!-- Surefire test -->
  </suite> <!-- Surefire suite -->
</testng-results>

```

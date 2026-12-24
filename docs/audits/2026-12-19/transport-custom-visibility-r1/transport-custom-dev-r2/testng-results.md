# Raw TestNG results

```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="22" passed="9" failed="13" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-19T12:28:13 EET" name="Transport request selector visibility" finished-at="2026-12-19T12:34:38 EET" duration-ms="385047">
    <groups>
    </groups>
    <test started-at="2026-12-19T12:28:13 EET" name="Transport request visibility API and UI" finished-at="2026-12-19T12:34:38 EET" duration-ms="385047">
      <class name="com.erp.tests.ui.TransportRequestUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:15 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:31:15 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="arrangeTransportUi()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:15 EET" name="arrangeTransportUi" finished-at="2026-12-19T12:31:23 EET" duration-ms="7573" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeTransportUi -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:23 EET" name="testSetup" finished-at="2026-12-19T12:31:23 EET" duration-ms="169" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="session()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:23 EET" name="session" finished-at="2026-12-19T12:31:23 EET" duration-ms="34" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- session -->
        <test-method signature="missingFieldsAreHighlightedWithoutSubmitting()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:23 EET" name="missingFieldsAreHighlightedWithoutSubmitting" finished-at="2026-12-19T12:31:32 EET" duration-ms="9151" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[Locator expected to have attribute 'aria-invalid': true
Received: null

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"logistics-form-date\"]")
    9 × locator resolved to <button type="button" data-slot="button" data-size="default" data-state="closed" aria-expanded="false" data-variant="outline" aria-haspopup="dialog" aria-controls="radix-_r_1d_" data-testid="logistics-form-date" class="cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>
      - unexpected value "null"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: Locator expected to have attribute 'aria-invalid': true
Received: null

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"logistics-form-date\"]")
    9 × locator resolved to <button type="button" data-slot="button" data-size="default" data-state="closed" aria-expanded="false" data-variant="outline" aria-haspopup="dialog" aria-controls="radix-_r_1d_" data-testid="logistics-form-date" class="cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border bg-clip-padding text-sm focus-visible:ring-[3px] aria-i…>…</button>
      - unexpected value "null"
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.hasAttribute(LocatorAssertionsImpl.java:164)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.hasAttribute(LocatorAssertionsImpl.java:144)
at com.microsoft.playwright.assertions.LocatorAssertions.hasAttribute(LocatorAssertions.java:1403)
at com.erp.tests.ui.TransportRequestUiTest.missingFieldsAreHighlightedWithoutSubmitting(TransportRequestUiTest.java:32)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- missingFieldsAreHighlightedWithoutSubmitting -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:34 EET" name="uiTestTeardown" finished-at="2026-12-19T12:31:34 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:34 EET" name="testTeardown" finished-at="2026-12-19T12:31:34 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupTransportUi()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:34 EET" name="cleanupTransportUi" finished-at="2026-12-19T12:31:44 EET" duration-ms="10402" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupTransportUi -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestUiTest@310b2b6f]" started-at="2026-12-19T12:31:44 EET" name="classTeardown" finished-at="2026-12-19T12:31:44 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.TransportRequestUiTest -->
      <class name="com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:28:03 EET" name="globalSetup" finished-at="2026-12-19T12:28:13 EET" duration-ms="10046" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:28:13 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:28:13 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="arrangeVisibility()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:28:13 EET" name="arrangeVisibility" finished-at="2026-12-19T12:29:12 EET" duration-ms="59313" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeVisibility -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:28:13 EET" name="setupFunctionalContext" finished-at="2026-12-19T12:28:13 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:12 EET" name="testSetup" finished-at="2026-12-19T12:29:12 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="cargoSearchAndPaginationHonorResourceRegions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:13 EET" name="cargoSearchAndPaginationHonorResourceRegions" finished-at="2026-12-19T12:29:18 EET" duration-ms="4945" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)
-- failure 2 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)
-- failure 3 --
Expecting empty but was: [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)
-- failure 2 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)
-- failure 3 --
Expecting empty but was: [19099L]
at TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- cargoSearchAndPaginationHonorResourceRegions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="testTeardown" finished-at="2026-12-19T12:29:18 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="testSetup" finished-at="2026-12-19T12:29:18 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="cargoWithoutDepartureHonorsActorScope()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="cargoWithoutDepartureHonorsActorScope" finished-at="2026-12-19T12:29:18 EET" duration-ms="343" status="FAIL">
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]
]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19099L]
but found
  [19099L]

at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:48)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
          </exception> <!-- java.lang.AssertionError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cargoWithoutDepartureHonorsActorScope -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="testTeardown" finished-at="2026-12-19T12:29:18 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method signature="customHiddenNamesAndMixedRequestsPersistWithoutBinding()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="customHiddenNamesAndMixedRequestsPersistWithoutBinding" finished-at="2026-12-19T12:29:42 EET" duration-ms="24052" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- customHiddenNamesAndMixedRequestsPersistWithoutBinding -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:18 EET" name="testSetup" finished-at="2026-12-19T12:29:18 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:42 EET" name="testTeardown" finished-at="2026-12-19T12:29:42 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method signature="customPayloadRetainsValidation()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:42 EET" name="customPayloadRetainsValidation" finished-at="2026-12-19T12:29:48 EET" duration-ms="5670" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
[missing loadingDate] 
expected: 400
 but was: 200
at TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)
-- failure 2 --
[missing loadingTime] 
expected: 400
 but was: 200
at TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
[missing loadingDate] 
expected: 400
 but was: 200
at TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)
-- failure 2 --
[missing loadingTime] 
expected: 400
 but was: 200
at TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:112)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.customPayloadRetainsValidation(TransportRequestVisibilityApiTest.java:119)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- customPayloadRetainsValidation -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:42 EET" name="testSetup" finished-at="2026-12-19T12:29:42 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="testTeardown" finished-at="2026-12-19T12:29:48 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="testSetup" finished-at="2026-12-19T12:29:48 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="fullAccessAndAdminRetainEligibleOptions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="fullAccessAndAdminRetainEligibleOptions" finished-at="2026-12-19T12:29:48 EET" duration-ms="754" status="FAIL">
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting ArrayList:
  [20281L]
to contain:
  [20280L, 20282L, 20283L, 20284L]
but could not find the following element(s):
  [20280L, 20282L, 20283L, 20284L]
]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting ArrayList:
  [20281L]
to contain:
  [20280L, 20282L, 20283L, 20284L]
but could not find the following element(s):
  [20280L, 20282L, 20283L, 20284L]

at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:82)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
          </exception> <!-- java.lang.AssertionError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- fullAccessAndAdminRetainEligibleOptions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="testTeardown" finished-at="2026-12-19T12:29:48 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="testSetup" finished-at="2026-12-19T12:29:48 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="hiddenLocationStockCannotBeReadThroughCargoOptions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:48 EET" name="hiddenLocationStockCannotBeReadThroughCargoOptions" finished-at="2026-12-19T12:29:49 EET" duration-ms="365" status="FAIL">
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting
  [19099L]
not to contain
  [19099L]
but found
  [19099L]
]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting
  [19099L]
not to contain
  [19099L]
but found
  [19099L]

at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.hiddenLocationStockCannotBeReadThroughCargoOptions(TransportRequestVisibilityApiTest.java:55)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
          </exception> <!-- java.lang.AssertionError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- hiddenLocationStockCannotBeReadThroughCargoOptions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:49 EET" name="testTeardown" finished-at="2026-12-19T12:29:49 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method signature="locationPaginationAndAliasesHonorRegions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:49 EET" name="locationPaginationAndAliasesHonorRegions" finished-at="2026-12-19T12:29:52 EET" duration-ms="2801" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]
not to contain
  [20283L, 20284L]
but found
  [20283L, 20284L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:141)
-- failure 2 --
Expecting UnmodifiableList:
  []
to contain:
  [20282L]
but could not find the following element(s):
  [20282L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:142)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]
not to contain
  [20283L, 20284L]
but found
  [20283L, 20284L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:141)
-- failure 2 --
Expecting UnmodifiableList:
  []
to contain:
  [20282L]
but could not find the following element(s):
  [20282L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:142)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:143)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- locationPaginationAndAliasesHonorRegions -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:49 EET" name="testSetup" finished-at="2026-12-19T12:29:49 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:52 EET" name="testTeardown" finished-at="2026-12-19T12:29:52 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:52 EET" name="testSetup" finished-at="2026-12-19T12:29:52 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="locationSearchHonorsRegions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:52 EET" name="locationSearchHonorsRegions" finished-at="2026-12-19T12:29:53 EET" duration-ms="1005" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]
not to contain
  [20283L, 20284L]
but found
  [20283L, 20284L]
at TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)
-- failure 2 --
Expecting empty but was: [20283L]
at TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [20284L, 20281L, 20283L, 20280L, 20279L, 20282L]
not to contain
  [20283L, 20284L]
but found
  [20283L, 20284L]
at TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)
-- failure 2 --
Expecting empty but was: [20283L]
at TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- locationSearchHonorsRegions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="testTeardown" finished-at="2026-12-19T12:29:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="testSetup" finished-at="2026-12-19T12:29:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="locationTreeHonorsRegions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="locationTreeHonorsRegions" finished-at="2026-12-19T12:29:53 EET" duration-ms="772" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- locationTreeHonorsRegions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="testTeardown" finished-at="2026-12-19T12:29:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="testSetup" finished-at="2026-12-19T12:29:53 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="revokedLocationDisappearsButCustomTextStillSaves()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:53 EET" name="revokedLocationDisappearsButCustomTextStillSaves" finished-at="2026-12-19T12:29:57 EET" duration-ms="3330" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
Expecting empty but was: [20282L]
at TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting empty but was: [20282L]
at TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:127)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.revokedLocationDisappearsButCustomTextStillSaves(TransportRequestVisibilityApiTest.java:130)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- revokedLocationDisappearsButCustomTextStillSaves -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:57 EET" name="testTeardown" finished-at="2026-12-19T12:29:57 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:57 EET" name="testSetup" finished-at="2026-12-19T12:29:57 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="revokedResourceDisappearsOnRepeatedSearch()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:57 EET" name="revokedResourceDisappearsOnRepeatedSearch" finished-at="2026-12-19T12:29:59 EET" duration-ms="1899" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting empty but was: [19098L]
at TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)
-- failure 2 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19098L, 19099L]
but found
  [19098L, 19099L]
at TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting empty but was: [19098L]
at TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)
-- failure 2 --
Expecting
  [19097L, 19099L, 19098L]
not to contain
  [19098L, 19099L]
but found
  [19098L, 19099L]
at TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:68)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- revokedResourceDisappearsOnRepeatedSearch -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:59 EET" name="testTeardown" finished-at="2026-12-19T12:29:59 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:59 EET" name="testSetup" finished-at="2026-12-19T12:29:59 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="selectorReadsDoNotChangeRequestsOrInventory()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:29:59 EET" name="selectorReadsDoNotChangeRequestsOrInventory" finished-at="2026-12-19T12:30:07 EET" duration-ms="8694" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- selectorReadsDoNotChangeRequestsOrInventory -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:30:07 EET" name="testTeardown" finished-at="2026-12-19T12:30:07 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupVisibility()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:30:07 EET" name="cleanupVisibility" finished-at="2026-12-19T12:30:42 EET" duration-ms="35025" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupVisibility -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:30:42 EET" name="classTeardown" finished-at="2026-12-19T12:30:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@776015fc]" started-at="2026-12-19T12:34:38 EET" name="globalTeardown" finished-at="2026-12-19T12:34:38 EET" duration-ms="244" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest -->
      <class name="com.erp.tests.ui.TransportRequestVisibilityUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:31:44 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:31:44 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="arrangeVisibilityUi()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:31:44 EET" name="arrangeVisibilityUi" finished-at="2026-12-19T12:32:23 EET" duration-ms="38993" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeVisibilityUi -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:23 EET" name="testSetup" finished-at="2026-12-19T12:32:24 EET" duration-ms="171" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:24 EET" name="visibilitySession" finished-at="2026-12-19T12:32:24 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="cargoPickerHidesOutsideRegionResource()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:24 EET" name="cargoPickerHidesOutsideRegionResource" finished-at="2026-12-19T12:32:33 EET" duration-ms="9537" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[Locator expected to have count: 0
Received: 1

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("[data-testid^='logistics-cargo-'][data-testid$='-option-19104']")
    9 × locator resolved to 1 element
      - unexpected value "1"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: Locator expected to have count: 0
Received: 1

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("[data-testid^='logistics-cargo-'][data-testid$='-option-19104']")
    9 × locator resolved to 1 element
      - unexpected value "1"
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.hasCount(LocatorAssertionsImpl.java:209)
at com.microsoft.playwright.assertions.LocatorAssertions.hasCount(LocatorAssertions.java:1634)
at com.erp.tests.ui.TransportRequestVisibilityUiTest.cargoPickerHidesOutsideRegionResource(TransportRequestVisibilityUiTest.java:41)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- cargoPickerHidesOutsideRegionResource -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:33 EET" name="uiTestTeardown" finished-at="2026-12-19T12:32:33 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:33 EET" name="testTeardown" finished-at="2026-12-19T12:32:33 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:33 EET" name="testSetup" finished-at="2026-12-19T12:32:34 EET" duration-ms="123" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:34 EET" name="visibilitySession" finished-at="2026-12-19T12:32:34 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="cargoPickerRefreshesAfterResourceRevocation()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:34 EET" name="cargoPickerRefreshesAfterResourceRevocation" finished-at="2026-12-19T12:32:42 EET" duration-ms="7931" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[[Revoked resource must disappear from cargo suggestions] 
Expecting value to be true but was false]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: [Revoked resource must disappear from cargo suggestions] 
Expecting value to be true but was false
at com.erp.tests.ui.TransportRequestVisibilityUiTest.cargoPickerRefreshesAfterResourceRevocation(TransportRequestVisibilityUiTest.java:56)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- cargoPickerRefreshesAfterResourceRevocation -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:43 EET" name="uiTestTeardown" finished-at="2026-12-19T12:32:43 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:43 EET" name="testTeardown" finished-at="2026-12-19T12:32:43 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:43 EET" name="testSetup" finished-at="2026-12-19T12:32:43 EET" duration-ms="148" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:43 EET" name="visibilitySession" finished-at="2026-12-19T12:32:43 EET" duration-ms="27" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="cargoUsesWorkspaceThenSelectedDeparture()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:43 EET" name="cargoUsesWorkspaceThenSelectedDeparture" finished-at="2026-12-19T12:32:48 EET" duration-ms="5413" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [19102L, 19104L, 19103L]
not to contain
  [19104L]
but found
  [19104L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)
-- failure 2 --
Expecting
  [19102L, 19104L, 19103L]
not to contain
  [19104L]
but found
  [19104L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [19102L, 19104L, 19103L]
not to contain
  [19104L]
but found
  [19104L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)
-- failure 2 --
Expecting
  [19102L, 19104L, 19103L]
not to contain
  [19104L]
but found
  [19104L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)
at com.erp.tests.ui.TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:113)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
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
        </test-method> <!-- cargoUsesWorkspaceThenSelectedDeparture -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:49 EET" name="uiTestTeardown" finished-at="2026-12-19T12:32:49 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:49 EET" name="testTeardown" finished-at="2026-12-19T12:32:49 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:49 EET" name="testSetup" finished-at="2026-12-19T12:32:49 EET" duration-ms="164" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:49 EET" name="visibilitySession" finished-at="2026-12-19T12:32:49 EET" duration-ms="25" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="dictionaryAndMixedFieldsSubmitAndReopen()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:32:49 EET" name="dictionaryAndMixedFieldsSubmitAndReopen" finished-at="2026-12-19T12:33:24 EET" duration-ms="35105" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- dictionaryAndMixedFieldsSubmitAndReopen -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:26 EET" name="uiTestTeardown" finished-at="2026-12-19T12:33:26 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:26 EET" name="testTeardown" finished-at="2026-12-19T12:33:26 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:26 EET" name="testSetup" finished-at="2026-12-19T12:33:26 EET" duration-ms="113" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:26 EET" name="visibilitySession" finished-at="2026-12-19T12:33:26 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="fromPickerHidesOutsideRegionLocation()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:26 EET" name="fromPickerHidesOutsideRegionLocation" finished-at="2026-12-19T12:33:29 EET" duration-ms="2979" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- fromPickerHidesOutsideRegionLocation -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:29 EET" name="uiTestTeardown" finished-at="2026-12-19T12:33:29 EET" duration-ms="11" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:29 EET" name="testTeardown" finished-at="2026-12-19T12:33:29 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:29 EET" name="testSetup" finished-at="2026-12-19T12:33:29 EET" duration-ms="116" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:29 EET" name="visibilitySession" finished-at="2026-12-19T12:33:29 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="hiddenNamesCanBeTypedWithoutBindingAndReopened()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:33:29 EET" name="hiddenNamesCanBeTypedWithoutBindingAndReopened" finished-at="2026-12-19T12:33:59 EET" duration-ms="29259" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- hiddenNamesCanBeTypedWithoutBindingAndReopened -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:01 EET" name="uiTestTeardown" finished-at="2026-12-19T12:34:01 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:01 EET" name="testTeardown" finished-at="2026-12-19T12:34:01 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:01 EET" name="testSetup" finished-at="2026-12-19T12:34:01 EET" duration-ms="123" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:01 EET" name="visibilitySession" finished-at="2026-12-19T12:34:01 EET" duration-ms="19" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="locationRevocationKeepsCustomInputAvailable()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:01 EET" name="locationRevocationKeepsCustomInputAvailable" finished-at="2026-12-19T12:34:06 EET" duration-ms="4998" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- locationRevocationKeepsCustomInputAvailable -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:08 EET" name="uiTestTeardown" finished-at="2026-12-19T12:34:08 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:08 EET" name="testTeardown" finished-at="2026-12-19T12:34:08 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:08 EET" name="testSetup" finished-at="2026-12-19T12:34:08 EET" duration-ms="122" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:08 EET" name="visibilitySession" finished-at="2026-12-19T12:34:08 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="toPickerHidesOutsideRegionLocation()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:08 EET" name="toPickerHidesOutsideRegionLocation" finished-at="2026-12-19T12:34:11 EET" duration-ms="2873" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- toPickerHidesOutsideRegionLocation -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:11 EET" name="uiTestTeardown" finished-at="2026-12-19T12:34:11 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:11 EET" name="testTeardown" finished-at="2026-12-19T12:34:11 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupVisibilityUi()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:11 EET" name="cleanupVisibilityUi" finished-at="2026-12-19T12:34:38 EET" duration-ms="26849" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupVisibilityUi -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@315c081]" started-at="2026-12-19T12:34:38 EET" name="classTeardown" finished-at="2026-12-19T12:34:38 EET" duration-ms="7" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.TransportRequestVisibilityUiTest -->
      <class name="com.erp.tests.functional.logistics.TransportRequestApiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:42 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:30:42 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:42 EET" name="setupFunctionalContext" finished-at="2026-12-19T12:30:42 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="arrangeTransport()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:42 EET" name="arrangeTransport" finished-at="2026-12-19T12:30:52 EET" duration-ms="9344" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeTransport -->
        <test-method signature="concurrentCreatesHaveUniqueNumbersAndNoStockEffects()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:52 EET" name="concurrentCreatesHaveUniqueNumbersAndNoStockEffects" finished-at="2026-12-19T12:30:59 EET" duration-ms="7486" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentCreatesHaveUniqueNumbersAndNoStockEffects -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:52 EET" name="testSetup" finished-at="2026-12-19T12:30:52 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:59 EET" name="testTeardown" finished-at="2026-12-19T12:30:59 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupTransport()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:30:59 EET" name="cleanupTransport" finished-at="2026-12-19T12:31:15 EET" duration-ms="15657" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupTransport -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestApiTest@17d2b075]" started-at="2026-12-19T12:31:15 EET" name="classTeardown" finished-at="2026-12-19T12:31:15 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.functional.logistics.TransportRequestApiTest -->
    </test> <!-- Transport request visibility API and UI -->
  </suite> <!-- Transport request selector visibility -->
</testng-results>

```

# Raw TestNG results

```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="4" passed="0" failed="4" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-19T12:37:15 EET" name="Surefire suite" finished-at="2026-12-19T12:40:05 EET" duration-ms="169311">
    <groups>
    </groups>
    <test started-at="2026-12-19T12:37:15 EET" name="Surefire test" finished-at="2026-12-19T12:40:05 EET" duration-ms="169311">
      <class name="com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:37:07 EET" name="globalSetup" finished-at="2026-12-19T12:37:15 EET" duration-ms="8520" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:37:15 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:37:15 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="arrangeVisibility()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:37:15 EET" name="arrangeVisibility" finished-at="2026-12-19T12:38:06 EET" duration-ms="50850" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeVisibility -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:37:15 EET" name="setupFunctionalContext" finished-at="2026-12-19T12:37:15 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:06 EET" name="testSetup" finished-at="2026-12-19T12:38:06 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="cargoWithoutDepartureHonorsActorScope()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:06 EET" name="cargoWithoutDepartureHonorsActorScope" finished-at="2026-12-19T12:38:09 EET" duration-ms="2632" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [19105L, 19107L, 19106L]
not to contain
  [19107L]
but found
  [19107L]
at TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)
-- failure 2 --
[Before departure, current home stock is 9] 
Expecting actual not to be null
at TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting
  [19105L, 19107L, 19106L]
not to contain
  [19107L]
but found
  [19107L]
at TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:51)
-- failure 2 --
[Before departure, current home stock is 9] 
Expecting actual not to be null
at TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:54)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.cargoWithoutDepartureHonorsActorScope(TransportRequestVisibilityApiTest.java:56)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cargoWithoutDepartureHonorsActorScope -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:09 EET" name="testTeardown" finished-at="2026-12-19T12:38:09 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:09 EET" name="testSetup" finished-at="2026-12-19T12:38:09 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="fullAccessAndAdminRetainEligibleOptions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:09 EET" name="fullAccessAndAdminRetainEligibleOptions" finished-at="2026-12-19T12:38:21 EET" duration-ms="11522" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
[Logistics tree DYNAMIC_GLOBAL_ACTOR] 
Expecting ArrayList:
  [20302L]
to contain:
  [20301L, 20303L, 20304L, 20305L]
but could not find the following element(s):
  [20301L, 20303L, 20304L, 20305L]
at TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
[Logistics tree DYNAMIC_GLOBAL_ACTOR] 
Expecting ArrayList:
  [20302L]
to contain:
  [20301L, 20303L, 20304L, 20305L]
but could not find the following element(s):
  [20301L, 20303L, 20304L, 20305L]
at TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:93)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.fullAccessAndAdminRetainEligibleOptions(TransportRequestVisibilityApiTest.java:97)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- fullAccessAndAdminRetainEligibleOptions -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:21 EET" name="testTeardown" finished-at="2026-12-19T12:38:21 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:21 EET" name="testSetup" finished-at="2026-12-19T12:38:21 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="locationPaginationAndAliasesHonorRegions()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:21 EET" name="locationPaginationAndAliasesHonorRegions" finished-at="2026-12-19T12:38:27 EET" duration-ms="6088" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (5 failures)
-- failure 1 --
Expecting
  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]
not to contain
  [20304L, 20305L]
but found
  [20304L, 20305L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)
-- failure 2 --
Expecting UnmodifiableList:
  []
to contain:
  [20303L]
but could not find the following element(s):
  [20303L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)
-- failure 3 --
Expecting actual:
  "[{"code":"CUKRARNIA","name":"Цукрарня","locations":[]},{"code":"ПМ 414","name":"ПМ 414","locations":[]},{"code":"СБС без ПМ 414","name":"СБС без ПМ 414","locations":[]},{"code":"EXTERNAL","name":"Зовнішні","locations":[{"id":20306,"name":"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]},{"id":20301,"name":"tr-vis-b97bf9ad-home-loc_1797676646853_T1","relation":"INTERNAL","features":["EQUIPMENT","RELOCATIONS"],"addresses":[],"children":[]},{"id":20303,"name":"tr-vis-b97bf9ad-visible-loc_1797676647753_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]}]}]"
to contain:
  ["tr-vis-b97bf9ad-visible-alias",
    "tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1"]
but could not find:
  ["tr-vis-b97bf9ad-visible-alias",
    "tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1"]
 
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)
-- failure 4 --
Expecting actual:
  "[{"code":"CUKRARNIA","name":"Цукрарня","locations":[]},{"code":"ПМ 414","name":"ПМ 414","locations":[]},{"code":"СБС без ПМ 414","name":"СБС без ПМ 414","locations":[]},{"code":"EXTERNAL","name":"Зовнішні","locations":[{"id":20306,"name":"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]},{"id":20301,"name":"tr-vis-b97bf9ad-home-loc_1797676646853_T1","relation":"INTERNAL","features":["EQUIPMENT","RELOCATIONS"],"addresses":[],"children":[]},{"id":20303,"name":"tr-vis-b97bf9ad-visible-loc_1797676647753_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]}]}]"
not to contain:
  ["tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1",
    "tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1"]
but found:
  ["tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1"]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)
-- failure 5 --
Expecting UnmodifiableList:
  []
to contain:
  [20306L]
but could not find the following element(s):
  [20306L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (5 failures)
-- failure 1 --
Expecting
  [20305L, 20302L, 20304L, 20301L, 20300L, 20303L]
not to contain
  [20304L, 20305L]
but found
  [20304L, 20305L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:152)
-- failure 2 --
Expecting UnmodifiableList:
  []
to contain:
  [20303L]
but could not find the following element(s):
  [20303L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:153)
-- failure 3 --
Expecting actual:
  "[{"code":"CUKRARNIA","name":"Цукрарня","locations":[]},{"code":"ПМ 414","name":"ПМ 414","locations":[]},{"code":"СБС без ПМ 414","name":"СБС без ПМ 414","locations":[]},{"code":"EXTERNAL","name":"Зовнішні","locations":[{"id":20306,"name":"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]},{"id":20301,"name":"tr-vis-b97bf9ad-home-loc_1797676646853_T1","relation":"INTERNAL","features":["EQUIPMENT","RELOCATIONS"],"addresses":[],"children":[]},{"id":20303,"name":"tr-vis-b97bf9ad-visible-loc_1797676647753_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]}]}]"
to contain:
  ["tr-vis-b97bf9ad-visible-alias",
    "tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1"]
but could not find:
  ["tr-vis-b97bf9ad-visible-alias",
    "tr-vis-b97bf9ad-region-alias-loc_1797676704545_T1"]
 
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)
-- failure 4 --
Expecting actual:
  "[{"code":"CUKRARNIA","name":"Цукрарня","locations":[]},{"code":"ПМ 414","name":"ПМ 414","locations":[]},{"code":"СБС без ПМ 414","name":"СБС без ПМ 414","locations":[]},{"code":"EXTERNAL","name":"Зовнішні","locations":[{"id":20306,"name":"tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]},{"id":20301,"name":"tr-vis-b97bf9ad-home-loc_1797676646853_T1","relation":"INTERNAL","features":["EQUIPMENT","RELOCATIONS"],"addresses":[],"children":[]},{"id":20303,"name":"tr-vis-b97bf9ad-visible-loc_1797676647753_T1","relation":"INTERNAL","features":["RELOCATIONS"],"addresses":[],"children":[]}]}]"
not to contain:
  ["tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1",
    "tr-vis-b97bf9ad-alias-inside-private-loc_1797676704211_T1"]
but found:
  ["tr-vis-b97bf9ad-alias-anchor-private-loc_1797676703813_T1"]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:157)
-- failure 5 --
Expecting UnmodifiableList:
  []
to contain:
  [20306L]
but could not find the following element(s):
  [20306L]
at TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)
at com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest.locationPaginationAndAliasesHonorRegions(TransportRequestVisibilityApiTest.java:158)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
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
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:27 EET" name="testTeardown" finished-at="2026-12-19T12:38:27 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupVisibility()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:27 EET" name="cleanupVisibility" finished-at="2026-12-19T12:38:52 EET" duration-ms="25803" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupVisibility -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:38:52 EET" name="classTeardown" finished-at="2026-12-19T12:38:52 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest@534e58b6]" started-at="2026-12-19T12:40:05 EET" name="globalTeardown" finished-at="2026-12-19T12:40:05 EET" duration-ms="310" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.logistics.TransportRequestVisibilityApiTest -->
      <class name="com.erp.tests.ui.TransportRequestVisibilityUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:38:52 EET" name="baseTestClassSetup" finished-at="2026-12-19T12:38:53 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="arrangeVisibilityUi()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:38:53 EET" name="arrangeVisibilityUi" finished-at="2026-12-19T12:39:36 EET" duration-ms="43327" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrangeVisibilityUi -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:36 EET" name="testSetup" finished-at="2026-12-19T12:39:36 EET" duration-ms="261" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="visibilitySession()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:36 EET" name="visibilitySession" finished-at="2026-12-19T12:39:36 EET" duration-ms="61" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- visibilitySession -->
        <test-method signature="cargoUsesWorkspaceThenSelectedDeparture()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:36 EET" name="cargoUsesWorkspaceThenSelectedDeparture" finished-at="2026-12-19T12:39:42 EET" duration-ms="6286" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting actual:
  [19108L, 19110L, 19109L]
to contain exactly in any order:
  [19108L, 19109L]
but the following elements were unexpected:
  [19110L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)
-- failure 2 --
Expecting
  [19108L, 19110L, 19109L]
not to contain
  [19110L]
but found
  [19110L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting actual:
  [19108L, 19110L, 19109L]
to contain exactly in any order:
  [19108L, 19109L]
but the following elements were unexpected:
  [19110L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)
-- failure 2 --
Expecting
  [19108L, 19110L, 19109L]
not to contain
  [19110L]
but found
  [19110L]
at TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:108)
at com.erp.tests.ui.TransportRequestVisibilityUiTest.cargoUsesWorkspaceThenSelectedDeparture(TransportRequestVisibilityUiTest.java:114)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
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
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:43 EET" name="uiTestTeardown" finished-at="2026-12-19T12:39:43 EET" duration-ms="22" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:43 EET" name="testTeardown" finished-at="2026-12-19T12:39:43 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupVisibilityUi()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:39:43 EET" name="cleanupVisibilityUi" finished-at="2026-12-19T12:40:05 EET" duration-ms="21397" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupVisibilityUi -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.TransportRequestVisibilityUiTest@503df2d0]" started-at="2026-12-19T12:40:05 EET" name="classTeardown" finished-at="2026-12-19T12:40:05 EET" duration-ms="30" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.TransportRequestVisibilityUiTest -->
    </test> <!-- Surefire test -->
  </suite> <!-- Surefire suite -->
</testng-results>

```

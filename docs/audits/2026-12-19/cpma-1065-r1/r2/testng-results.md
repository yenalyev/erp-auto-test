# Actual TestNG results: r2

```xml
<testng-results ignored="0" total="5" passed="1" failed="3" skipped="1">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-19T11:45:35 EET" name="Surefire suite" finished-at="2026-12-19T11:47:51 EET" duration-ms="135087">
    <groups>
    </groups>
    <test started-at="2026-12-19T11:45:35 EET" name="Surefire test" finished-at="2026-12-19T11:47:51 EET" duration-ms="135087">
      <class name="com.erp.tests.ui.ResourceViewerUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:46:53 EET" name="baseTestClassSetup" finished-at="2026-12-19T11:47:19 EET" duration-ms="25614" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:19 EET" name="testSetup" finished-at="2026-12-19T11:47:19 EET" duration-ms="269" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method signature="inventorySameDayMapIsVisibleByComponent()[pri:100, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:19 EET" name="inventorySameDayMapIsVisibleByComponent" finished-at="2026-12-19T11:47:30 EET" duration-ms="10960" status="FAIL">
          <exception class="com.microsoft.playwright.PlaywrightException">
            <message>
              Error {
  message='value: expected string, got undefined
  name='Error
  stack='Error: value: expected string, got undefined
    at tString (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:58:9)
    at C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:107:21
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\server\dispatchers\dispatcher.js:281:21)
    at transport.onmessage (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\cli\driver.js:52:57)
    at Immediate._onImmediate (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\transport.js:77:34)
    at process.processImmediate (node:internal/timers:491:21)
}
            </message>
            <full-stacktrace>
              com.microsoft.playwright.PlaywrightException: Error {
  message='value: expected string, got undefined
  name='Error
  stack='Error: value: expected string, got undefined
    at tString (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:58:9)
    at C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:107:21
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\server\dispatchers\dispatcher.js:281:21)
    at transport.onmessage (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\cli\driver.js:52:57)
    at Immediate._onImmediate (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\transport.js:77:34)
    at process.processImmediate (node:internal/timers:491:21)
}
at com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:56)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)
at com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)
at com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)
at com.microsoft.playwright.impl.FrameImpl.fillImpl(FrameImpl.java:335)
at com.microsoft.playwright.impl.FrameImpl.lambda$fill$14(FrameImpl.java:325)
at com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)
at com.microsoft.playwright.impl.FrameImpl.fill(FrameImpl.java:325)
at com.microsoft.playwright.impl.LocatorImpl.fill(LocatorImpl.java:250)
at com.microsoft.playwright.Locator.fill(Locator.java:3072)
at com.erp.pages.ResourceRelocationViewerPage.addInvoice(ResourceRelocationViewerPage.java:85)
at com.erp.tests.ui.ResourceViewerUiTest.inventorySameDayMapIsVisibleByComponent(ResourceViewerUiTest.java:510)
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
Caused by: com.microsoft.playwright.impl.DriverException: Error {
  message='value: expected string, got undefined
  name='Error
  stack='Error: value: expected string, got undefined
    at tString (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:58:9)
    at C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\validatorPrimitives.js:107:21
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\server\dispatchers\dispatcher.js:281:21)
    at transport.onmessage (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\cli\driver.js:52:57)
    at Immediate._onImmediate (C:\Users\gigam\AppData\Local\Temp\playwright-java-1287182015033243548\package\lib\protocol\transport.js:77:34)
    at process.processImmediate (node:internal/timers:491:21)
}
at com.microsoft.playwright.impl.Connection.dispatch(Connection.java:259)
at com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)
... 44 more

            </full-stacktrace>
          </exception> 
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="cleanupInventoryBomScenario()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:31 EET" name="cleanupInventoryBomScenario" finished-at="2026-12-19T11:47:42 EET" duration-ms="11361" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:42 EET" name="uiTestTeardown" finished-at="2026-12-19T11:47:42 EET" duration-ms="14" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:42 EET" name="testTeardown" finished-at="2026-12-19T11:47:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="teardown()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:42 EET" name="teardown" finished-at="2026-12-19T11:47:51 EET" duration-ms="8426" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.ResourceViewerUiTest@31e130bf]" started-at="2026-12-19T11:47:51 EET" name="classTeardown" finished-at="2026-12-19T11:47:51 EET" duration-ms="11" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
      </class> 
      <class name="com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:45:27 EET" name="globalSetup" finished-at="2026-12-19T11:45:35 EET" duration-ms="8395" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:45:36 EET" name="baseTestClassSetup" finished-at="2026-12-19T11:45:59 EET" duration-ms="23517" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:45:59 EET" name="setupFunctionalContext" finished-at="2026-12-19T11:45:59 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="setupBomSuite()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:45:59 EET" name="setupBomSuite" finished-at="2026-12-19T11:46:11 EET" depends-on-methods="com.erp.tests.BaseTest.baseTestClassSetup" duration-ms="11971" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:11 EET" name="testSetup" finished-at="2026-12-19T11:46:11 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method signature="testDirectIssueOfTrackedResource()[pri:10, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:11 EET" name="testDirectIssueOfTrackedResource" finished-at="2026-12-19T11:46:16 EET" duration-ms="4286" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="cleanupInventoryBomScenario()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:16 EET" name="cleanupInventoryBomScenario" finished-at="2026-12-19T11:46:16 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:16 EET" name="testTeardown" finished-at="2026-12-19T11:46:16 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:16 EET" name="testSetup" finished-at="2026-12-19T11:46:16 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method signature="testSelfProducedProductWithTrackedComponent()[pri:20, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:16 EET" name="testSelfProducedProductWithTrackedComponent" finished-at="2026-12-19T11:46:20 EET" duration-ms="4877" status="FAIL">
          <exception class="java.lang.AssertionError">
            <message>
              [sum for resourceId=19064] 
Expecting actual:
  0.0
to be close to:
  8.0
by less than 0.001 but difference was 8.0.
(a difference of exactly 0.001 being considered valid)
            </message>
            <full-stacktrace>
              java.lang.AssertionError: [sum for resourceId=19064] 
Expecting actual:
  0.0
to be close to:
  8.0
by less than 0.001 but difference was 8.0.
(a difference of exactly 0.001 being considered valid)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.lambda$assertAmount$16(ResourceViewerBomApiTest.java:1050)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.assertAmount(ResourceViewerBomApiTest.java:1047)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.testSelfProducedProductWithTrackedComponent(ResourceViewerBomApiTest.java:251)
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

            </full-stacktrace>
          </exception> 
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="cleanupInventoryBomScenario()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:20 EET" name="cleanupInventoryBomScenario" finished-at="2026-12-19T11:46:20 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:20 EET" name="testTeardown" finished-at="2026-12-19T11:46:20 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:20 EET" name="testSetup" finished-at="2026-12-19T11:46:20 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method signature="testInventoryCreatedProductFallsBackToHistoricalTechMap()[pri:120, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:21 EET" name="testInventoryCreatedProductFallsBackToHistoricalTechMap" finished-at="2026-12-19T11:46:35 EET" duration-ms="14173" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              
Multiple Failures (1 failure)
-- failure 1 --
Expecting empty but was: [ResourceRelocationSumViewerResponse(resourceId=19068, resourceName=CPMA1065-2b20ebd5-unrelated_1797673584433_T1, shortName=шт, amount=0, groupedFrom=[])]
at InventoryBomFallbackFixture.assertViewer(InventoryBomFallbackFixture.java:100)
            </message>
            <full-stacktrace>
              org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting empty but was: [ResourceRelocationSumViewerResponse(resourceId=19068, resourceName=CPMA1065-2b20ebd5-unrelated_1797673584433_T1, shortName=шт, amount=0, groupedFrom=[])]
at InventoryBomFallbackFixture.assertViewer(InventoryBomFallbackFixture.java:100)
at com.erp.fixtures.InventoryBomFallbackFixture.assertViewer(InventoryBomFallbackFixture.java:104)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.verifyInventoryFallback(ResourceViewerBomApiTest.java:648)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.testInventoryCreatedProductFallsBackToHistoricalTechMap(ResourceViewerBomApiTest.java:616)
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

            </full-stacktrace>
          </exception> 
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="cleanupInventoryBomScenario()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:35 EET" name="cleanupInventoryBomScenario" finished-at="2026-12-19T11:46:46 EET" duration-ms="11670" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="testTeardown" finished-at="2026-12-19T11:46:46 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method signature="testInventoryFallbackWithThreeDayOldMap()[pri:121, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="testInventoryFallbackWithThreeDayOldMap" finished-at="2026-12-19T11:46:46 EET" duration-ms="7" status="SKIP">
          <exception class="org.testng.SkipException">
            <message>
              TC-RVW-BOM-038: контроль −3 дні потребує БД (use.database=true)
            </message>
            <full-stacktrace>
              org.testng.SkipException: TC-RVW-BOM-038: контроль −3 дні потребує БД (use.database=true)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.requireDatabase(ResourceViewerBomApiTest.java:983)
at com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest.testInventoryFallbackWithThreeDayOldMap(ResourceViewerBomApiTest.java:624)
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

            </full-stacktrace>
          </exception> 
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="testSetup" finished-at="2026-12-19T11:46:46 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="cleanupInventoryBomScenario()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="cleanupInventoryBomScenario" finished-at="2026-12-19T11:46:46 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="testTeardown" finished-at="2026-12-19T11:46:46 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="teardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:46 EET" name="teardown" finished-at="2026-12-19T11:46:52 EET" duration-ms="5143" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:46:52 EET" name="classTeardown" finished-at="2026-12-19T11:46:53 EET" duration-ms="1731" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.resource_viewer.ResourceViewerBomApiTest@633cc6b5]" started-at="2026-12-19T11:47:51 EET" name="globalTeardown" finished-at="2026-12-19T11:48:00 EET" duration-ms="9716" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> 
      </class> 
    </test> 
  </suite> 
</testng-results>
```

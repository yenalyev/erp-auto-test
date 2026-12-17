# relocation-quick-fill-dev-r3-allure

```json
{
  "results": [
    {
      "name": "[TC-REL-QF-UI-004] confirmedQuickFillPersistsExactBatchesAndStock",
      "status": "broken",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false,
        "message": "Timeout 30000ms exceeded",
        "trace": "com.microsoft.playwright.TimeoutError: Timeout 30000ms exceeded\r\n\tat com.microsoft.playwright.impl.WaitableTimeout.get(WaitableTimeout.java:41)\r\n\tat com.microsoft.playwright.impl.WaitableRace.get(WaitableRace.java:46)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForEventWithTimeout(PageImpl.java:535)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponseImpl(PageImpl.java:1584)\r\n\tat com.microsoft.playwright.impl.PageImpl.lambda$waitForResponse$94(PageImpl.java:1576)\r\n\tat com.microsoft.playwright.impl.WaitForEventLogger.lambda$get$0(WaitForEventLogger.java:50)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.WaitForEventLogger.get(WaitForEventLogger.java:41)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withWaitLogging(ChannelOwner.java:87)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1570)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1566)\r\n\tat com.microsoft.playwright.Page.waitForResponse(Page.java:8220)\r\n\tat com.erp.tests.ui.RelocationBatchQuickFillUiTest.confirmedQuickFillPersistsExactBatchesAndStock(RelocationBatchQuickFillUiTest.java:105)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n"
      }
    },
    {
      "name": "[TC-REL-QF-UI-002] nextBatchFillsOnlyPreviousEmptyValues",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    },
    {
      "name": "[TC-REL-QF-UI-001] maximumFillsOnlyTargetBatchAndRecalculatesTotal",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    },
    {
      "name": "[TC-REL-QF-UI-003] collapseRemovalAndOverLimitPreserveValues",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    },
    {
      "name": "[TC-REL-QF-API-003] batchPayloadHonorsCreatedLocationPermissions",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    },
    {
      "name": "[TC-REL-QF-API-001] concurrentMaximumCannotDoubleSpendBatch",
      "status": "failed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false,
        "message": "\r\n[List check single element] (1 failure)\r\n-- failure 1 --\r\nExpecting actual:\r\n  500\r\nto be in:\r\n  [400, 409, 412]\r\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:45)",
        "trace": "org.assertj.core.error.AssertJMultipleFailuresError: \r\n[List check single element] (1 failure)\r\n-- failure 1 --\r\nExpecting actual:\r\n  500\r\nto be in:\r\n  [400, 409, 412]\r\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$2(RelocationBatchQuickFillApiTest.java:45)\r\n\tat com.erp.tests.functional.relocation.RelocationBatchQuickFillApiTest.concurrentMaximumCannotDoubleSpendBatch(RelocationBatchQuickFillApiTest.java:45)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n"
      }
    },
    {
      "name": "cleanupQuickFill",
      "status": "failed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false,
        "message": "Quick-fill cleanup failed",
        "trace": "java.lang.AssertionError: Quick-fill cleanup failed\r\n\tat com.erp.fixtures.RelocationBatchQuickFillFixture.cleanupQuickFill(RelocationBatchQuickFillFixture.java:53)\r\n\tat com.erp.tests.ui.RelocationBatchQuickFillUiTest.cleanupQuickFill(RelocationBatchQuickFillUiTest.java:35)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeAfterClassConfigurations(TestMethodWorker.java:238)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeAfterClassMethods(TestMethodWorker.java:223)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:137)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n\tSuppressed: java.lang.AssertionError: Receipt cleanup failed\r\n\t\tat com.erp.fixtures.ReceivedDateFixture.cleanupOwned(ReceivedDateFixture.java:114)\r\n\t\tat com.erp.fixtures.RelocationBatchQuickFillFixture.cleanupQuickFill(RelocationBatchQuickFillFixture.java:51)\r\n\t\t... 30 more\r\n\t\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\t\tat com.erp.fixtures.ReceivedDateFixture.lambda$cleanupOwned$3(ReceivedDateFixture.java:107)\r\n\t\t\tat com.erp.fixtures.ReceivedDateFixture.attempt(ReceivedDateFixture.java:118)\r\n\t\t\tat com.erp.fixtures.ReceivedDateFixture.cleanupOwned(ReceivedDateFixture.java:107)\r\n\t\t\t... 31 more\r\n"
      }
    },
    {
      "name": "[TC-REL-QF-API-002] compatibleConcurrentBatchIssuesBothPersist",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    }
  ],
  "evidence": [
    {
      "name": "TC-REL-QF-UI-004 — before real confirmation",
      "path": "relocation-quick-fill-dev-r3-fd9c8e1b-6e27-44bb-a307-627b1431fb66-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-004 - failure",
      "path": "relocation-quick-fill-dev-r3-9346b0e5-e883-4ced-bb6e-7fcdcbe9d203-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-002 — two empty predecessors filled",
      "path": "relocation-quick-fill-dev-r3-ad2260a5-b6a5-43a4-92e3-92a456e1b31a-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-002 - final state",
      "path": "relocation-quick-fill-dev-r3-99de5a5d-b998-44c1-8e3e-0af1c629875d-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-001 — fractional maximum",
      "path": "relocation-quick-fill-dev-r3-95c6649c-111c-4f8f-8484-9e48079d6b17-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-001 - final state",
      "path": "relocation-quick-fill-dev-r3-26ced10e-09e5-4ff3-bf7b-293b74b81bd9-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-003 — deselection recalculates total",
      "path": "relocation-quick-fill-dev-r3-c65d8a41-14ec-43de-9dcf-514f59d1db0c-attachment.png"
    },
    {
      "name": "TC-REL-QF-UI-003 - final state",
      "path": "relocation-quick-fill-dev-r3-31b371c1-dcdc-4dec-bf69-7a2520b60f7f-attachment.png"
    },
    {
      "name": "Owned receipt data",
      "path": "relocation-quick-fill-dev-r3-0b6017a1-41df-4723-b7c3-4b1deed592ca-attachment.txt.md"
    },
    {
      "name": "Owned quick-fill batches",
      "path": "relocation-quick-fill-dev-r3-19d9bc6a-148e-47a7-8ca5-b64777359a5d-attachment.txt.md"
    },
    {
      "name": "Receipt cleanup verified",
      "path": "relocation-quick-fill-dev-r3-0e9beef5-7ded-441e-bfad-ab3ed320025e-attachment.txt.md"
    },
    {
      "name": "Concurrent client intervals",
      "path": "relocation-quick-fill-dev-r3-1a72e8cd-984b-4659-a5b5-f74eccc6c935-attachment.txt.md"
    },
    {
      "name": "Concurrent batch GET verification",
      "path": "relocation-quick-fill-dev-r3-ac7e333d-b454-4ef4-b3eb-dc29e95a1a9f-attachment.txt.md"
    },
    {
      "name": "Concurrent client intervals",
      "path": "relocation-quick-fill-dev-r3-c87ffad2-afe5-40cd-8fa4-9fcff28dc22e-attachment.txt.md"
    },
    {
      "name": "Concurrent batch GET verification",
      "path": "relocation-quick-fill-dev-r3-3ca768e7-78dd-4246-9a46-b24658bca0e3-attachment.txt.md"
    },
    {
      "name": "Owned receipt data",
      "path": "relocation-quick-fill-dev-r3-f91bd837-e470-490b-946e-83d12d5388f1-attachment.txt.md"
    },
    {
      "name": "Owned quick-fill batches",
      "path": "relocation-quick-fill-dev-r3-d2800be3-e5ae-472f-ac98-61685868e912-attachment.txt.md"
    },
    {
      "name": "Receipt cleanup verified",
      "path": "relocation-quick-fill-dev-r3-e74f4b58-9efa-49c5-807f-70cc112f2a3f-attachment.txt.md"
    }
  ]
}
```

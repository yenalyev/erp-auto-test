# TCM evidence

```json
{
  "id": 729,
  "name": "AUTO equipment-responsibility-contract-dev-r9",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 132,
  "testPlanName": "AUTO TP REQ-EQU-RESP",
  "startedAt": "2026-12-17T12:41:17.064076",
  "completedAt": "2026-12-17T12:41:17.248253",
  "createdAt": "2026-12-17T12:41:17.064257",
  "items": [
    {
      "id": 22549,
      "testId": "TC-EQU-RESP-API-005",
      "title": "Зняття позначки служби зберігає обох осіб",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-005",
      "executedAt": "2026-12-17T14:37:17"
    },
    {
      "id": 22550,
      "testId": "TC-EQU-RESP-UI-002",
      "title": "Bulk керівника не показує відповідального і не змінює збережене призначення",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-002",
      "executedAt": "2026-12-17T14:38:36"
    },
    {
      "id": 22551,
      "testId": "TC-EQU-RESP-UI-009",
      "title": "Керівник через bulk видає та знімає тимчасове використання непозначеного майна",
      "status": "FAIL",
      "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").getByText(\"У тимчасовому використанні\", new Locator.GetByTextOptions().setExact(true))\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").getByText(\"У тимчасовому використанні\", new Locator.GetByTextOptions().setExact(true))\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\nat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.ownerBulkAssignsAndClearsTemporaryUse(EquipmentResponsibilityUiTest.java:73)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-009",
      "executedAt": "2026-12-17T14:37:42"
    }
  ]
}
```

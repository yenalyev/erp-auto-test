# CPMA-6637 TCM evidence

```json
{
  "TC-EQU-SCAT-API-007": {
    "testId": "TC-EQU-SCAT-API-007",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 746,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 22616,
        "status": "FAIL",
        "actualResult": "[Access Denied] \nexpected: 201\n but was: 403\n            \n            \n              org.opentest4j.AssertionFailedError: [Access Denied] \nexpected: 201\n but was: 403\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate(ServiceCategoryApiTest.java:94)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T16:55:17"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-001": {
    "testId": "TC-EQU-SCAT-UI-001",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 746,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 22618,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T16:56:55"
      }
    ],
    "manualResults": []
  }
}
```

# TCM evidence

```json
{
  "remoteRunId": "equipment-state-dev-r1",
  "runName": "equipment-state-dev-r1",
  "environment": "dev",
  "suite": "equipment-state",
  "featureId": 170,
  "results": [
    {
      "testCaseId": "TC-EQS-UI-001",
      "status": "PASS",
      "durationMs": 41323,
      "errorMessage": null,
      "executedAt": "2026-12-17T17:03:27"
    },
    {
      "testCaseId": "TC-EQS-UI-002",
      "status": "PASS",
      "durationMs": 18831,
      "errorMessage": null,
      "executedAt": "2026-12-17T17:04:29"
    },
    {
      "testCaseId": "TC-EQS-API-004",
      "status": "PASS",
      "durationMs": 32021,
      "errorMessage": null,
      "executedAt": "2026-12-17T17:00:38"
    },
    {
      "testCaseId": "TC-EQS-API-005",
      "status": "FAIL",
      "durationMs": 5420,
      "errorMessage": "[{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\n            \n            \n              org.opentest4j.AssertionFailedError: [{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\nat com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform(EquipmentStateApiTest.java:75)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "executedAt": "2026-12-17T17:01:29"
    },
    {
      "testCaseId": "TC-EQS-API-003",
      "status": "FAIL",
      "durationMs": 4750,
      "errorMessage": "[{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\n            \n            \n              org.opentest4j.AssertionFailedError: [{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\nat com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut(EquipmentStateApiTest.java:52)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "executedAt": "2026-12-17T17:01:50"
    },
    {
      "testCaseId": "TC-EQS-API-002",
      "status": "PASS",
      "durationMs": 22712,
      "errorMessage": null,
      "executedAt": "2026-12-17T17:02:12"
    },
    {
      "testCaseId": "TC-EQS-API-001",
      "status": "FAIL",
      "durationMs": 4549,
      "errorMessage": "Expecting actual:\n  []\nto contain exactly (and in same order):\n  [4328L]\nbut could not find the following elements:\n  [4328L]\n\n            \n            \n              org.opentest4j.AssertionFailedError: \nExpecting actual:\n  []\nto contain exactly (and in same order):\n  [4328L]\nbut could not find the following elements:\n  [4328L]\n\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters(EquipmentStateApiTest.java:26)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "executedAt": "2026-12-17T17:03:04"
    }
  ]
}
```

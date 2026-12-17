# TCM evidence

```json
{
  "id": 750,
  "name": "AUTO equipment-state-dev-r1",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 136,
  "testPlanName": "AUTO TP REQ-EQU-STATE",
  "startedAt": "2026-12-17T15:07:00.417397",
  "completedAt": "2026-12-17T15:07:00.805714",
  "createdAt": "2026-12-17T15:07:00.417488",
  "items": [
    {
      "id": 22636,
      "testId": "TC-EQS-API-001",
      "title": "На складі → В дорозі → Видано; точні фільтри й незмінний контроль",
      "status": "FAIL",
      "actualResult": "Expecting actual:\n  []\nto contain exactly (and in same order):\n  [4328L]\nbut could not find the following elements:\n  [4328L]\n\n            \n            \n              org.opentest4j.AssertionFailedError: \nExpecting actual:\n  []\nto contain exactly (and in same order):\n  [4328L]\nbut could not find the following elements:\n  [4328L]\n\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters(EquipmentStateApiTest.java:26)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-API-001",
      "executedAt": "2026-12-17T17:03:04"
    },
    {
      "id": 22637,
      "testId": "TC-EQS-API-002",
      "title": "Ремонт, списання й відновлення на службі та на локації",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-API-002",
      "executedAt": "2026-12-17T17:02:12"
    },
    {
      "id": 22638,
      "testId": "TC-EQS-API-003",
      "title": "Єдиний стан комплекту; виймання дозволяє окремий ремонт складової",
      "status": "FAIL",
      "actualResult": "[{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\n            \n            \n              org.opentest4j.AssertionFailedError: [{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\nat com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut(EquipmentStateApiTest.java:52)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-API-003",
      "executedAt": "2026-12-17T17:01:50"
    },
    {
      "id": 22639,
      "testId": "TC-EQS-API-004",
      "title": "Неавторизована зміна стану відхилена без побічних змін",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-API-004",
      "executedAt": "2026-12-17T17:00:38"
    },
    {
      "id": 22640,
      "testId": "TC-EQS-API-005",
      "title": "Одночасний ремонт комплекту та включеної складової зберігає єдиний стан",
      "status": "FAIL",
      "actualResult": "[{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\n            \n            \n              org.opentest4j.AssertionFailedError: [{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}] \nexpected: 201\n but was: 400\nat com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)\nat com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform(EquipmentStateApiTest.java:75)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-API-005",
      "executedAt": "2026-12-17T17:01:29"
    },
    {
      "id": 22641,
      "testId": "TC-EQS-UI-001",
      "title": "UI показує нові стани та фільтрує майно після reload",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-UI-001",
      "executedAt": "2026-12-17T17:03:27"
    },
    {
      "id": 22642,
      "testId": "TC-EQS-UI-002",
      "title": "UI колонки Локація: напрямок у дорозі та отримувач після приймання",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQS-UI-002",
      "executedAt": "2026-12-17T17:04:29"
    }
  ]
}
```

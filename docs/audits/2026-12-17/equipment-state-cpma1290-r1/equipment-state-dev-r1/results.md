# equipment-state-dev-r1

Фактичні результати TestNG: {'PASS': 5, 'FAIL': 3}.
Configuration failures: 0.

| Class / method | Status | Duration ms |
| --- | --- | --- |
| com.erp.tests.ui.EquipmentStateUiTest.stateLabelsAndFiltersPersist | PASS | 41323 |
| com.erp.tests.ui.EquipmentStateUiTest.transitLocationShowsRouteThenRecipient | PASS | 18831 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.anonymousCannotChangeState | PASS | 32021 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform | FAIL | 5420 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut | FAIL | 4750 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 10762 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 11950 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters | FAIL | 4549 |

## concurrentKitAndPartRepairStayUniform — FAIL

```text
[{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}] 
expected: 201
 but was: 400
            
            
              org.opentest4j.AssertionFailedError: [{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}] 
expected: 201
 but was: 400
at com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)
at com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform(EquipmentStateApiTest.java:75)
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
```

## kitRepairRequiresTakingPartOut — FAIL

```text
[{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}] 
expected: 201
 but was: 400
            
            
              org.opentest4j.AssertionFailedError: [{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}] 
expected: 201
 but was: 400
at com.erp.fixtures.EquipmentStateFixture.kit(EquipmentStateFixture.java:54)
at com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut(EquipmentStateApiTest.java:52)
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
```

## stockTransitReceiptAndIssuedFilters — FAIL

```text
Expecting actual:
  []
to contain exactly (and in same order):
  [4328L]
but could not find the following elements:
  [4328L]

            
            
              org.opentest4j.AssertionFailedError: 
Expecting actual:
  []
to contain exactly (and in same order):
  [4328L]
but could not find the following elements:
  [4328L]

at com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters(EquipmentStateApiTest.java:26)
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
```

## Configuration / cleanup

```json
[
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "34",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:03:22 EET",
    "finished": "2026-12-17T17:03:22 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "336",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:03:22 EET",
    "finished": "2026-12-17T17:03:23 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "4385",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:03:23 EET",
    "finished": "2026-12-17T17:03:27 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "16198",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:10 EET",
    "finished": "2026-12-17T17:04:26 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "19",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:26 EET",
    "finished": "2026-12-17T17:04:26 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:26 EET",
    "finished": "2026-12-17T17:04:26 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "182",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:26 EET",
    "finished": "2026-12-17T17:04:26 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2535",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:26 EET",
    "finished": "2026-12-17T17:04:29 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13242",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:04:49 EET",
    "finished": "2026-12-17T17:05:02 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "15",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:05:02 EET",
    "finished": "2026-12-17T17:05:02 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "3",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:05:02 EET",
    "finished": "2026-12-17T17:05:02 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "45",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:05:02 EET",
    "finished": "2026-12-17T17:05:02 EET"
  },
  {
    "name": "globalSetup",
    "status": "PASS",
    "duration": "15885",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T16:59:57 EET",
    "finished": "2026-12-17T17:00:13 EET"
  },
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "10",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:00:13 EET",
    "finished": "2026-12-17T17:00:13 EET"
  },
  {
    "name": "setupFunctionalContext",
    "status": "PASS",
    "duration": "14",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:00:13 EET",
    "finished": "2026-12-17T17:00:13 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:00:13 EET",
    "finished": "2026-12-17T17:00:13 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "24394",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:00:14 EET",
    "finished": "2026-12-17T17:00:38 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "16076",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:10 EET",
    "finished": "2026-12-17T17:01:26 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "3",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:26 EET",
    "finished": "2026-12-17T17:01:26 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:26 EET",
    "finished": "2026-12-17T17:01:26 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2404",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:26 EET",
    "finished": "2026-12-17T17:01:29 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13613",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:34 EET",
    "finished": "2026-12-17T17:01:48 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:48 EET",
    "finished": "2026-12-17T17:01:48 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:48 EET",
    "finished": "2026-12-17T17:01:48 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2741",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:48 EET",
    "finished": "2026-12-17T17:01:50 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "14528",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:01:55 EET",
    "finished": "2026-12-17T17:02:10 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:10 EET",
    "finished": "2026-12-17T17:02:10 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:10 EET",
    "finished": "2026-12-17T17:02:10 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2299",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:10 EET",
    "finished": "2026-12-17T17:02:12 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13057",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:23 EET",
    "finished": "2026-12-17T17:02:36 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:36 EET",
    "finished": "2026-12-17T17:02:36 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:36 EET",
    "finished": "2026-12-17T17:02:36 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2253",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:36 EET",
    "finished": "2026-12-17T17:02:38 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "11803",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:02:50 EET",
    "finished": "2026-12-17T17:03:02 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:02 EET",
    "finished": "2026-12-17T17:03:02 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:02 EET",
    "finished": "2026-12-17T17:03:02 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2230",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:02 EET",
    "finished": "2026-12-17T17:03:04 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13677",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:09 EET",
    "finished": "2026-12-17T17:03:22 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:22 EET",
    "finished": "2026-12-17T17:03:22 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "18",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:03:22 EET",
    "finished": "2026-12-17T17:03:22 EET"
  },
  {
    "name": "globalTeardown",
    "status": "PASS",
    "duration": "543",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:02 EET",
    "finished": "2026-12-17T17:05:03 EET"
  }
]
```

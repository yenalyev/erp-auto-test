# equipment-state-dev-r2

Фактичні результати TestNG: {'PASS': 7, 'FAIL': 1}.
Configuration failures: 0.

| Class / method | Status | Duration ms |
| --- | --- | --- |
| com.erp.tests.ui.EquipmentStateUiTest.stateLabelsAndFiltersPersist | PASS | 33628 |
| com.erp.tests.ui.EquipmentStateUiTest.transitLocationShowsRouteThenRecipient | PASS | 16317 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.anonymousCannotChangeState | PASS | 19298 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.concurrentKitAndPartRepairStayUniform | PASS | 8322 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.kitRepairRequiresTakingPartOut | PASS | 13111 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 15518 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | PASS | 13003 |
| com.erp.tests.functional.equipment.EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters | FAIL | 6449 |

## stockTransitReceiptAndIssuedFilters — FAIL

```text
Expecting actual:
  []
to contain exactly (and in same order):
  [4360L]
but could not find the following elements:
  [4360L]

            
            
              org.opentest4j.AssertionFailedError: 
Expecting actual:
  []
to contain exactly (and in same order):
  [4360L]
but could not find the following elements:
  [4360L]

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
    "duration": "26",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:07:59 EET",
    "finished": "2026-12-17T17:07:59 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "212",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:07:59 EET",
    "finished": "2026-12-17T17:07:59 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "3418",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:07:59 EET",
    "finished": "2026-12-17T17:08:02 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13988",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:08:37 EET",
    "finished": "2026-12-17T17:08:51 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "14",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:08:51 EET",
    "finished": "2026-12-17T17:08:51 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "126",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:08:51 EET",
    "finished": "2026-12-17T17:08:51 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:08:51 EET",
    "finished": "2026-12-17T17:08:51 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2373",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:08:51 EET",
    "finished": "2026-12-17T17:08:53 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13993",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:09:11 EET",
    "finished": "2026-12-17T17:09:25 EET"
  },
  {
    "name": "uiTestTeardown",
    "status": "PASS",
    "duration": "10",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:09:25 EET",
    "finished": "2026-12-17T17:09:25 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:09:25 EET",
    "finished": "2026-12-17T17:09:25 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "34",
    "cls": "com.erp.tests.ui.EquipmentStateUiTest",
    "started": "2026-12-17T17:09:25 EET",
    "finished": "2026-12-17T17:09:25 EET"
  },
  {
    "name": "globalSetup",
    "status": "PASS",
    "duration": "9448",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:04:31 EET",
    "finished": "2026-12-17T17:04:41 EET"
  },
  {
    "name": "baseTestClassSetup",
    "status": "PASS",
    "duration": "5",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:04:41 EET",
    "finished": "2026-12-17T17:04:41 EET"
  },
  {
    "name": "setupFunctionalContext",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:04:41 EET",
    "finished": "2026-12-17T17:04:41 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:04:41 EET",
    "finished": "2026-12-17T17:04:41 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "13607",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:04:41 EET",
    "finished": "2026-12-17T17:04:55 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "14622",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:14 EET",
    "finished": "2026-12-17T17:05:28 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:28 EET",
    "finished": "2026-12-17T17:05:28 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:29 EET",
    "finished": "2026-12-17T17:05:29 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2814",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:29 EET",
    "finished": "2026-12-17T17:05:31 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "15748",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:40 EET",
    "finished": "2026-12-17T17:05:55 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:55 EET",
    "finished": "2026-12-17T17:05:55 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:55 EET",
    "finished": "2026-12-17T17:05:55 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2900",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:05:55 EET",
    "finished": "2026-12-17T17:05:58 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "20335",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:06:11 EET",
    "finished": "2026-12-17T17:06:32 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "2",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:06:32 EET",
    "finished": "2026-12-17T17:06:32 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:06:32 EET",
    "finished": "2026-12-17T17:06:32 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "3681",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:06:32 EET",
    "finished": "2026-12-17T17:06:35 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "16488",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:06:51 EET",
    "finished": "2026-12-17T17:07:07 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:07 EET",
    "finished": "2026-12-17T17:07:07 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "3420",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:07 EET",
    "finished": "2026-12-17T17:07:11 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:07 EET",
    "finished": "2026-12-17T17:07:07 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "13668",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:24 EET",
    "finished": "2026-12-17T17:07:38 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:38 EET",
    "finished": "2026-12-17T17:07:38 EET"
  },
  {
    "name": "testSetup",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:38 EET",
    "finished": "2026-12-17T17:07:38 EET"
  },
  {
    "name": "arrange",
    "status": "PASS",
    "duration": "2723",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:38 EET",
    "finished": "2026-12-17T17:07:40 EET"
  },
  {
    "name": "cleanup",
    "status": "PASS",
    "duration": "11962",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:47 EET",
    "finished": "2026-12-17T17:07:59 EET"
  },
  {
    "name": "testTeardown",
    "status": "PASS",
    "duration": "0",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:59 EET",
    "finished": "2026-12-17T17:07:59 EET"
  },
  {
    "name": "classTeardown",
    "status": "PASS",
    "duration": "1",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:07:59 EET",
    "finished": "2026-12-17T17:07:59 EET"
  },
  {
    "name": "globalTeardown",
    "status": "PASS",
    "duration": "357",
    "cls": "com.erp.tests.functional.equipment.EquipmentStateApiTest",
    "started": "2026-12-17T17:09:25 EET",
    "finished": "2026-12-17T17:09:26 EET"
  }
]
```

# CPMA-6637 latest actual results

```json
{
  "featureLatest": {
    "PASS": 17,
    "FAIL": 7
  },
  "regressionLatest": {
    "PASS": 3
  },
  "historicalExecutions": {
    "PASS": 21,
    "FAIL": 11
  },
  "cleanupPassed": 32,
  "configurationFailures": 0,
  "framework": {
    "PASS": 193
  },
  "latest": {
    "TC-EQU-SCAT-API-008": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUniqueNamesStayUniqueAndDistinctNamesPersist",
      "status": "PASS",
      "durationMs": 2548,
      "startedAt": "2026-12-17T16:52:41 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-008",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-006": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "foreignServiceCannotReadOrMutateCategory",
      "status": "FAIL",
      "durationMs": 18281,
      "startedAt": "2026-12-17T16:53:00 EET",
      "error": "[{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:87)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-006",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-005": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "locationEditorCannotReadServiceCategoryDirectory",
      "status": "FAIL",
      "durationMs": 14670,
      "startedAt": "2026-12-17T16:53:37 EET",
      "error": "[{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-005",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-003": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "mixedAssignAndClearOnlyTouchMarkedUnits",
      "status": "PASS",
      "durationMs": 9712,
      "startedAt": "2026-12-17T16:54:08 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-003",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-001": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices",
      "status": "PASS",
      "durationMs": 4282,
      "startedAt": "2026-12-17T16:54:35 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-001",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-002": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "renameAndDeleteKeepMarkAndNeighboringEquipment",
      "status": "PASS",
      "durationMs": 7758,
      "startedAt": "2026-12-17T16:54:54 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-002",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-007": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate",
      "status": "FAIL",
      "durationMs": 10931,
      "startedAt": "2026-12-17T16:55:17 EET",
      "error": "[Access Denied] \nexpected: 201\n but was: 403\n            \n            \n              org.opentest4j.AssertionFailedError: [Access Denied] \nexpected: 201\n but was: 403\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate(ServiceCategoryApiTest.java:94)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-007",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-004": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "unmarkAndRemarkNeverRestoreCategory",
      "status": "PASS",
      "durationMs": 7617,
      "startedAt": "2026-12-17T16:55:44 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-004",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-002": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "blankDuplicateRenameAndCancel",
      "status": "PASS",
      "durationMs": 6236,
      "startedAt": "2026-12-17T16:56:09 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-002",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-010": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "countLinkOpensServiceAssetsFilteredByCategory",
      "status": "FAIL",
      "durationMs": 5701,
      "startedAt": "2026-12-17T16:56:31 EET",
      "error": "Expecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:123)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-010",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-001": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "createSearchAndZeroCount",
      "status": "PASS",
      "durationMs": 4952,
      "startedAt": "2026-12-17T16:56:55 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-001",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-005": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteEmptyCategoryWithoutConfirmation",
      "status": "PASS",
      "durationMs": 6814,
      "startedAt": "2026-12-17T16:57:16 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-005",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-004": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteUsedCategoryWithConfirmation",
      "status": "PASS",
      "durationMs": 12646,
      "startedAt": "2026-12-17T17:03:37 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-004",
      "run": "cpma-6637-confirm-r2"
    },
    "TC-EQU-SCAT-UI-011": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "downloadedExcelContainsServiceCategoryAndValue",
      "status": "FAIL",
      "durationMs": 10399,
      "startedAt": "2026-12-17T16:58:19 EET",
      "error": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:132)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-011",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-008": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCreateSelectsAndAssignsCategory",
      "status": "PASS",
      "durationMs": 14168,
      "startedAt": "2026-12-17T16:59:43 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-008",
      "run": "cpma-6637-bulk-r2"
    },
    "TC-EQU-SCAT-UI-007": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "keepDefaultAndExplicitClear",
      "status": "PASS",
      "durationMs": 17282,
      "startedAt": "2026-12-17T17:00:18 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-007",
      "run": "cpma-6637-bulk-r2"
    },
    "TC-EQU-SCAT-UI-012": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "locationEditorCannotSeePrivateServiceCategory",
      "status": "PASS",
      "durationMs": 16631,
      "startedAt": "2026-12-17T17:00:35 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-012",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-006": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "mixedBulkShowsWarningAndChangesOnlyTwo",
      "status": "PASS",
      "durationMs": 12600,
      "startedAt": "2026-12-17T17:12:45 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-006",
      "run": "cpma-6637-bulk-r3"
    },
    "TC-EQU-SCAT-UI-003": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "renameAppearsOnServiceAsset",
      "status": "FAIL",
      "durationMs": 12679,
      "startedAt": "2026-12-17T17:02:07 EET",
      "error": "Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:57)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-003",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-UI-009": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceAssetsColumnAndCombinedCategoryFilters",
      "status": "FAIL",
      "durationMs": 10981,
      "startedAt": "2026-12-17T17:02:36 EET",
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\nat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:110)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-009",
      "run": "cpma-6637-dev-r1"
    },
    "TC-EQU-SCAT-API-009": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory",
      "status": "PASS",
      "durationMs": 6977,
      "startedAt": "2026-12-17T17:01:32 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-009",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SCAT-UI-013": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCategoryValidatesBlankDuplicateAndCancel",
      "status": "PASS",
      "durationMs": 9281,
      "startedAt": "2026-12-17T17:02:01 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-013",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SCAT-UI-014": {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceBDirectoryShowsOnlyOwnCategories",
      "status": "PASS",
      "durationMs": 13408,
      "startedAt": "2026-12-17T17:02:26 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-014",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SREQ-API-010": {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "status": "PASS",
      "durationMs": 32817,
      "startedAt": "2026-12-17T16:59:05 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-010",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SREQ-API-012": {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "status": "PASS",
      "durationMs": 7707,
      "startedAt": "2026-12-17T16:59:57 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-012",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SREQ-API-011": {
      "className": "com.erp.tests.functional.equipment.EquipmentServiceRequestApiTest",
      "method": "onlyMarkingServiceCanRemoveItsMark",
      "status": "PASS",
      "durationMs": 46622,
      "startedAt": "2026-12-17T17:00:22 EET",
      "error": null,
      "testId": "TC-EQU-SREQ-API-011",
      "run": "cpma-6637-supplement-r1"
    },
    "TC-EQU-SCAT-API-010": {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate",
      "status": "PASS",
      "durationMs": 40831,
      "startedAt": "2026-12-17T17:20:07 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-010",
      "run": "cpma-6637-service-ownership-r1"
    }
  },
  "tcm": {
    "production": {
      "endpoint": "http://tcm.local",
      "featureId": 239,
      "runs": {
        "cpma-6637-dev-r1": 746,
        "cpma-6637-supplement-r1": 747,
        "cpma-6637-bulk-r2": 752,
        "cpma-6637-confirm-r2": 755,
        "cpma-6637-bulk-r3": 756,
        "cpma-6637-service-ownership-r1": 757,
        "cpma-6637-supplement-r1-regression": 751
      }
    },
    "stage": {
      "endpoint": "http://localhost:18100",
      "featureId": 169,
      "runs": {
        "cpma-6637-dev-r1": 418,
        "cpma-6637-supplement-r1": 419,
        "cpma-6637-bulk-r2": 422,
        "cpma-6637-confirm-r2": 426,
        "cpma-6637-bulk-r3": 428,
        "cpma-6637-service-ownership-r1": 429,
        "cpma-6637-supplement-r1-regression": 421
      }
    }
  }
}
```

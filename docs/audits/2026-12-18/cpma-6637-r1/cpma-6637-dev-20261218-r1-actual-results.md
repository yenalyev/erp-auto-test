# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-dev-20261218-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "25",
    "passed": "18",
    "failed": "7",
    "skipped": "0"
  },
  "counts": {
    "PASS": 18,
    "FAIL": 7
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUniqueNamesStayUniqueAndDistinctNamesPersist",
      "status": "PASS",
      "durationMs": 3480,
      "startedAt": "2026-12-18T10:58:57 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-008"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory",
      "status": "PASS",
      "durationMs": 7303,
      "startedAt": "2026-12-18T10:59:20 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-009"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "foreignServiceCannotReadOrMutateCategory",
      "status": "FAIL",
      "durationMs": 37399,
      "startedAt": "2026-12-18T10:59:46 EET",
      "error": "Multiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":61,\"name\":\"eqqty-f6759949-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T08:59:46.764558Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":61,\"name\":\"eqqty-f6759949-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T08:59:46.764558Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:88)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-006"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "locationEditorCannotReadServiceCategoryDirectory",
      "status": "FAIL",
      "durationMs": 22369,
      "startedAt": "2026-12-18T11:00:42 EET",
      "error": "[{\"categories\":[{\"id\":62,\"name\":\"eqqty-025dea28-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T09:00:42.264811Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":62,\"name\":\"eqqty-025dea28-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T09:00:42.264811Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-005"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate",
      "status": "PASS",
      "durationMs": 42018,
      "startedAt": "2026-12-18T11:01:22 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-010"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "mixedAssignAndClearOnlyTouchMarkedUnits",
      "status": "PASS",
      "durationMs": 8077,
      "startedAt": "2026-12-18T11:02:25 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-003"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices",
      "status": "PASS",
      "durationMs": 3049,
      "startedAt": "2026-12-18T11:02:51 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-001"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "renameAndDeleteKeepMarkAndNeighboringEquipment",
      "status": "PASS",
      "durationMs": 6364,
      "startedAt": "2026-12-18T11:03:08 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-002"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "serviceLocationHeadCanMaintainOwnCategories",
      "status": "PASS",
      "durationMs": 25543,
      "startedAt": "2026-12-18T11:03:32 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-007"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "unmarkAndRemarkNeverRestoreCategory",
      "status": "PASS",
      "durationMs": 6745,
      "startedAt": "2026-12-18T11:04:16 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-004"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "administratorSeesServiceCategoryColumnAndFilters",
      "status": "FAIL",
      "durationMs": 12191,
      "startedAt": "2026-12-18T11:04:43 EET",
      "error": "Multiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.verifyServiceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.administratorSeesServiceCategoryColumnAndFilters(ServiceCategoryUiTest.java:117)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-015"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "blankDuplicateRenameAndCancel",
      "status": "PASS",
      "durationMs": 7606,
      "startedAt": "2026-12-18T11:05:17 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-002"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "countLinkOpensServiceAssetsFilteredByCategory",
      "status": "FAIL",
      "durationMs": 33522,
      "startedAt": "2026-12-18T11:05:43 EET",
      "error": "Multiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:145)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-010"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "createSearchAndZeroCount",
      "status": "PASS",
      "durationMs": 28810,
      "startedAt": "2026-12-18T11:06:38 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-001"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteEmptyCategoryWithoutConfirmation",
      "status": "PASS",
      "durationMs": 6968,
      "startedAt": "2026-12-18T11:07:25 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-005"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteUsedCategoryWithConfirmation",
      "status": "PASS",
      "durationMs": 11629,
      "startedAt": "2026-12-18T11:07:50 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-004"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "downloadedExcelContainsServiceCategoryAndValue",
      "status": "FAIL",
      "durationMs": 36234,
      "startedAt": "2026-12-18T11:08:20 EET",
      "error": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:154)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-011"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCategoryValidatesBlankDuplicateAndCancel",
      "status": "PASS",
      "durationMs": 10810,
      "startedAt": "2026-12-18T11:09:15 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-013"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCreateSelectsAndAssignsCategory",
      "status": "PASS",
      "durationMs": 16664,
      "startedAt": "2026-12-18T11:09:47 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-008"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "keepDefaultAndExplicitClear",
      "status": "PASS",
      "durationMs": 24213,
      "startedAt": "2026-12-18T11:10:30 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-007"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "locationEditorCannotSeePrivateServiceCategory",
      "status": "PASS",
      "durationMs": 27480,
      "startedAt": "2026-12-18T11:11:14 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-012"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "mixedBulkShowsWarningAndChangesOnlyTwo",
      "status": "PASS",
      "durationMs": 17283,
      "startedAt": "2026-12-18T11:12:02 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-006"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "renameAppearsOnServiceAsset",
      "status": "FAIL",
      "durationMs": 33381,
      "startedAt": "2026-12-18T11:12:37 EET",
      "error": "Locator expected to contain text: eqqty-bf85a04e-Stock\nReceived: EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4580\\\"]\")\n    8 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4580\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-bf85a04e-Stock\nReceived: EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4580\\\"]\")\n    8 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4580\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:58)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-003"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceAssetsColumnAndCombinedCategoryFilters",
      "status": "FAIL",
      "durationMs": 25963,
      "startedAt": "2026-12-18T11:13:35 EET",
      "error": "Multiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.verifyServiceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:111)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-009"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceBDirectoryShowsOnlyOwnCategories",
      "status": "PASS",
      "durationMs": 21970,
      "startedAt": "2026-12-18T11:14:19 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-014"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 16223,
      "startedAt": "2026-12-18T10:59:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15748,
      "startedAt": "2026-12-18T10:59:27 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15571,
      "startedAt": "2026-12-18T11:00:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15128,
      "startedAt": "2026-12-18T11:01:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 19266,
      "startedAt": "2026-12-18T11:02:04 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14893,
      "startedAt": "2026-12-18T11:02:33 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11175,
      "startedAt": "2026-12-18T11:02:54 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14315,
      "startedAt": "2026-12-18T11:03:15 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15735,
      "startedAt": "2026-12-18T11:03:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15775,
      "startedAt": "2026-12-18T11:04:23 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 17024,
      "startedAt": "2026-12-18T11:04:57 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12574,
      "startedAt": "2026-12-18T11:05:26 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15802,
      "startedAt": "2026-12-18T11:06:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15189,
      "startedAt": "2026-12-18T11:07:07 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12608,
      "startedAt": "2026-12-18T11:07:34 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12815,
      "startedAt": "2026-12-18T11:08:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14364,
      "startedAt": "2026-12-18T11:08:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14429,
      "startedAt": "2026-12-18T11:09:28 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 20442,
      "startedAt": "2026-12-18T11:10:05 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14538,
      "startedAt": "2026-12-18T11:10:56 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 16536,
      "startedAt": "2026-12-18T11:11:42 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13976,
      "startedAt": "2026-12-18T11:12:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 18901,
      "startedAt": "2026-12-18T11:13:12 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15177,
      "startedAt": "2026-12-18T11:14:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13494,
      "startedAt": "2026-12-18T11:14:42 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-003 — renamed service category in assets",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1b3a2c4c-ce0d-4cb8-9679-a71d740d1688-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-003 - failure",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/bdcfe364-9f95-4e84-8ffe-208188cde365-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e1b45e09-6273-4e12-940d-7a772ad1bc13-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a2bc9024-8aa8-48a3-8de9-80648afa191a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/87c0e392-29f4-4e7b-9838-497d35afb144-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/fff78d24-3b9a-40ba-86ff-1fd71ba6d112-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/18a73201-262c-4e2a-9193-38c24efc633c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ad6f57a2-a19b-4749-9581-e3fece8ae4f5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 — location editor directory",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/af2b1421-80bc-4fcd-b4bd-1679cf82e77b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e6f7878a-861c-492d-a207-8454d8862ceb-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ec054d62-99e8-4943-9fed-02aff22fcc23-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/22161257-8c39-460a-8395-047a46db3751-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/dc483f7c-eaf1-47a2-893b-e76b53a0f52e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2a38e869-c2ab-4042-95a6-87ea986c73cf-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 — actual service assets columns and filters",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f0bf7feb-dd8e-46d5-b07e-3290bba2578f-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 - failure",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/9a90979d-d8cd-440b-9491-020c62617048-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Service category columns and filters",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b5436730-c7d4-4079-a2fb-834f2f6339d2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/9437fda3-3889-4fa7-a6d8-aef7a0c649f4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2ace9945-6e3d-4b38-95e0-c2e2a76b58de-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/cf54ce2c-9a06-4c55-8f7a-121ac7401614-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a116fa33-d539-4909-8fcf-77d0e1417f99-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0cffda3f-0e53-46c1-bfbc-708d8890faed-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 — inline required name error",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ee3ad9f1-90fd-4125-a080-6c764643816d-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-013 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/cac08721-abe3-4a44-a50c-d34f95a89c2e-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/76aec564-ce93-4d4d-bcda-e7bdfae3f831-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 — new inline category selected",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/10579193-eb2b-4e1d-985c-f87d75188141-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8ed57e66-0bfe-4aba-8a55-9c5c66b8c808-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/666b91b5-b6dc-45c3-910c-17ab9ce02a2c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0b512345-32c8-4261-a403-5baf4a9f99ed-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2f087e14-8aab-46d3-83b1-f3b9c9796b0e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Conflicting HTTP intervals",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/96e0475b-afe0-418d-a580-41da089c8779-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Compatible HTTP intervals",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/9e82bc9d-0fa1-4359-a966-fe8bad1da21c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0e9fc74e-caa0-4574-a949-0c1f4b496301-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0fa169d4-9ca1-4a98-8f15-1d0587ea790a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/36915916-b0cd-4f68-a23f-f91751c41e77-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2777db14-c365-43b4-8920-47f28ca377a9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/711d40b3-e931-4bf5-bd05-330ef7b24458-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/109a6ba0-0c3b-42fb-a0fe-b0912097332b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c80f202b-8dc9-45f4-a5e0-1470540d14ba-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Foreign service category access responses",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/6815972f-6bbc-4112-9c5c-7a6bd73a619d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/17b09c09-4423-430f-a8fc-f936b2c3ef23-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ab6d8973-9ebc-4d7c-96b5-dbc8c0271ab9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/7bcc4a9d-c1f2-4e03-bd10-d94f5a383de0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/55925a69-17ef-403f-9beb-9b1d9cb21818-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3965b300-f590-4fb3-bd81-ca152786ba27-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category count drilldown",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/247d3cf4-a4e1-42cd-90bd-b7dac568795a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-010 — count drilldown destination",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0ea7a352-4d08-4af9-8b05-615484860dac-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-010 - failure",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f0b46a7d-2771-4894-9136-76052bd3b699-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/061d0552-4267-4100-bb09-4c48f5a86bec-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/395dca36-521a-474e-b178-25e694bd5a28-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e3ac4e3a-4aaa-4de0-8ef4-8363444f595e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b08aa0fa-a2ef-4a33-9c94-29cc95fdc59a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3aee4784-8539-44e1-b7de-6289335509d7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 — export service assets",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c85a781c-40d5-4d22-b7e8-d31489a4a354-attachment.png",
      "type": "image/png"
    },
    {
      "name": "CPMA-6637 downloaded Excel",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/dbef191b-a46f-4cd1-9299-2b88812f583b-attachment.xlsx",
      "type": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    },
    {
      "name": "Workbook headers",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/110c4bb8-cabd-4600-ae8f-823e1410cb3d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 - failure",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/7b7d03d5-93d5-4230-b14f-8c25131b5c5a-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/19f80086-0679-43af-bf03-4605ca2ed176-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d1b6c890-1dc0-4167-a249-91d33f0a7444-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/156d51d1-e90d-447e-87eb-4f71495cb5d7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a5b467fc-f46d-4de7-9b92-5cdaa2636b0a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/743197ab-9b38-4c24-8139-b27cd6e3e359-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 — required name error",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aec7031e-2c6f-4c6b-b44e-cc3d61f843d8-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1ff88c63-487b-47cf-8408-4f0717396fb3-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f370ec4d-fcfe-4d04-99fd-7b5a91115b53-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0ac0a8e1-3d80-4206-a050-7b2f47943b3b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1c613041-a497-4fbb-94d8-6fc575416256-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0e59c6d0-30fb-4f66-9e7c-5e6869462a6d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/42114bbc-6271-4fb9-88ab-e02393f4700f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1e3526fe-a087-4a21-a8f4-87ad4e84e255-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1eb769c3-2bc1-4fd6-8ae8-71fc6d8587c1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ae80fcf7-e66f-4658-8bd6-86820cde74bc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ea338a20-cedd-4eb2-864b-08d9159668e3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/96902e6e-f95a-43d8-9db6-443530c9533b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1ad9628d-bcbc-4124-b8a2-3e0ea915b830-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1de6ca5a-7a84-4f86-a104-9687609f7f18-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/bf17e32b-34b8-4b1f-b0bd-f68646ac2cd9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/338e90fe-8101-4b72-9124-43d14105cc8d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/36539c4c-ac3e-4210-b2bc-27350e2bf076-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-001 — created zero-count category",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1b67e613-3544-437e-8b81-dcfcdf6a7f5f-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-001 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aa0495d2-bf83-4d1b-ae78-677e34b8348c-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f95cc671-b139-4b9d-9e4a-e497c1144cd5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2d8efa98-dba8-4235-a64f-811a183f528b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/361ec383-68f4-4942-9560-e174303b2da7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 — mixed eligibility before save",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4acc46f1-f8a9-40a0-981d-f4ea4cb8d35b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/681ef44f-8c19-4201-8f54-b0e507efa362-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/35324496-b377-4f70-b01a-c102a9f5efc3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/da66c35b-c7c0-40fc-8555-c23ff1b6836d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c14924cc-0e9e-4187-b1f1-556c74f439e4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-014 — service B isolated category directory",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/be691032-9489-43a0-b6cd-b7094416ceba-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-014 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d25c6d62-7ef2-42ae-b723-1a2208b6169b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3700d38a-29fc-48e3-b2da-44ab6f54f28d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/588ecdc2-d23e-49a9-8f1a-7f7c6f8acd75-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2a55f7ed-4ac8-48a1-b910-3299c616625f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d2464996-5b61-4a6e-8feb-02d11c228284-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/08e38e52-4526-4569-b83a-e1e3c02275d3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Foreign service cannot categorize marked A equipment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/545ccfd7-3d6a-47fb-b1bd-4abe78e146f5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3dbd9fa0-4690-4a57-90bb-4699a3929f03-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/31298918-9a01-4f50-8efd-045c809cbe34-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5dfdf577-e2a5-482c-b2a9-60504a8d2642-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/86b66f70-6ab6-44b5-91a6-edd8caa4d502-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f9f4f364-3e24-4457-bac7-22d3b9878335-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1671c83d-2363-4de1-a076-349a60e69f28-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3a3d890e-beb2-42e4-83d7-50bd88150239-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3d9ead4e-502b-4474-ad3f-1f16db1b1ed2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/db80abe5-7141-4fb4-8550-6cfbc23adee6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/06fe5838-1da8-4554-9e3a-2c0ccc3a4bdc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/20866753-b226-4531-b9a2-d5b0ceca4633-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8532859b-4221-4d74-8513-b38c92589ed5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-015 — actual service assets columns and filters",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ed436db0-0c04-4a2b-b1be-ce2722b67dfb-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-015 - failure",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b659a219-93ef-407d-8922-7bd1dbe27a55-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Service category columns and filters",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/679c099e-bd87-4fe2-b97b-6e23d6be6b1c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8f0a9a50-1f89-4a63-b66b-0c4a2e64b668-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/cc13af44-0c7d-41bf-b19e-8fd886a07dd8-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/7bdbe3f4-6fc4-4347-a213-5469e8af35f5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/16de25f9-8de6-41d6-8785-f06f8bf59244-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8b85ecbe-77b2-4055-9f50-b5d5e18f0e8f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/854d7908-23c4-4390-bdd7-3b82497c11f3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/bb12562a-ec52-4a8e-8a5b-14952c8ffea0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Forbidden category directory",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c7179e3d-03f5-4614-8b1d-ed8ada0efd22-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/378a46f9-aeac-4446-930e-62d1666310a8-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f26ea716-d904-462d-83b9-8d5f46e47e55-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1e06c85f-7e8e-4564-9e5f-e0f9eef5a65f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e331786d-762f-4587-b663-17d83513e9d2-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/44a8f740-7b45-4559-a5e6-8a23bb75c158-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 — keep while changing provider",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a2998731-7cee-44cb-b190-0828933d62f4-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ceccf747-eaae-4e21-bd01-c9b790f64e1c-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/607027c3-8280-4c05-8e74-a6ed9e3f2bbd-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5b0a7922-6a45-4293-bee3-0f932e546c1a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/bd95e1bd-24fc-42c0-991a-55e1f2b960fd-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3664349b-cb2a-4b8a-b15b-d3a80d386366-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c42a7809-c169-4226-a996-2f462316e9a0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/97f59ddb-3b78-48d3-ac52-9e8200a3141d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Unmark assignment race intervals",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/618530b0-c6f3-44c5-a044-a42e87f608b6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Unmark assignment persisted state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aee70334-3aad-47a7-b423-461584706bd4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/06cfa7ba-43fe-4bd8-af48-5fe61f25f831-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e81f171a-1da2-4296-b2f9-7be47a13198c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 — used category confirmation",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e7421238-0d33-43c3-b993-5a0e77e76508-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2841545a-4f17-4d25-8034-0224b74cba83-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4f8adebb-dbb7-4f34-9500-72eef5be7270-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/f1727530-53cf-419d-b0a8-155563a97a5f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ada4f6f6-0b6f-4556-ade1-0c2bc70c8a85-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 — empty category deleted immediately",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2b8532e9-cfff-4d3b-ae1d-37ac65dbc3ce-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 - final state",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4a3f7eb1-2c2d-490d-9f7a-d019504a90ea-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ddc54457-dfbb-4c26-a40c-9834557808b6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/9fc7d219-1ee7-4240-9823-e4a778313d07-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/df7867d6-ad2b-4e98-a319-5a2346f59554-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3a6177b6-e889-47f9-b655-8a2cf0d380aa-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c53ad08c-db91-47aa-93db-6ca80aa39ac7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/83cc2187-ca5c-473b-913a-930b000e0eb7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8543eb10-1162-4879-ae54-b05aade1d9cf-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5da75bb0-994f-4fb7-a3ac-31a108a3821b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0c72d379-5d61-4dca-a3f5-655c48044d71-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8d38d09e-7c64-4751-b2af-d00fb49f1217-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b5a0d2fe-2a27-46bc-b208-bfa1d123af59-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/807682ba-5c5d-4706-8698-9f04b0ed397c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/511e962c-4f18-49c0-bf55-965fec361b20-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/7706e065-111f-4541-a6d6-5dcafcd4fb9e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5209eb0b-2af3-4edc-bc48-db6549aa13da-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b9cb1b26-886b-4ddf-a62b-7b555d19056f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b9a71ae8-0361-439e-ab92-bcda2f538040-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/91867aa7-51f2-4f02-a8f5-970594276ac3-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/92b58fa4-b762-4236-9c0e-7956f6d8f28d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d3d395bd-72a3-4493-ad3a-8114f17ee8c1-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/fba4e68a-d401-490c-83ed-acf342f445fc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a8c964ad-cb0b-4437-a8ec-e2890d95b14f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/75fb1996-e261-46a0-a7f5-6fb6eb0be8fb-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d819f4ed-d6cc-4383-ba52-a6bd15316927-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e2b416b8-22e4-446a-b325-2f2e8bcf1b85-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/afdb9e72-5a12-44a0-8218-6d8ae0faf536-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/707206a1-0976-4e7a-a4e2-8915c39b138c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/535c1054-6983-41a3-b101-d2e37494b214-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4fa55a7b-96e0-480d-9a1d-dd51ae02d33e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ebf6c84a-9bac-4a66-8b0e-405c31f0fd8a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1c658529-fda8-4b07-8813-790397652812-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e2327da6-ff57-426c-9e96-1479ab9bf0a8-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c990a7ab-aaab-46e9-b066-399ee978b9bb-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/05f91844-3a56-4502-9d74-492d4e3d2ba9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/79a9328c-c2c5-4de1-a8db-5d00f251ae2f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3aa08132-6ba4-449d-af1d-aedd3754dbf9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a625c5b9-0b2d-45f0-bfe4-a6493b4ef09c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e1364980-5f39-43a0-9f51-fa872f6f6747-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/69df0844-018e-4aed-8249-393f7348fcd6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/3f948bd1-fabd-4407-82d0-ce19f0200e20-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8c8b42d8-eb56-4454-878a-f564950d63cb-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/fd72c29f-d072-47cd-b3a3-093106df67ff-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ac2261e3-f9a8-4429-beae-c16e2d90fa67-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/882d2293-1276-4e4b-bd76-0f9392208267-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4a42af80-1dca-4e2a-95ce-53abef82048d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/04ff96cd-09cf-474d-a957-47ccfdbb9d81-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5811eceb-f03c-4a23-8b1b-98bc5ec9d96a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/117d3d6c-0197-4559-897c-a848e5f71d12-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4f7ebe97-4574-43aa-a701-e630316d8117-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e72a992b-bf25-4515-9cae-109839d0823b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/e73c85bc-8be8-404c-bd6a-1380e074d5d8-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c89bf9e0-8d73-4268-a251-822772021e26-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/281bb7e1-db4c-4223-b667-242c18459ff0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d36d4c16-ed88-4715-acaf-257b22f8e29f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/de46eda5-958f-40e9-a1ce-6ae25aa5f5ae-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aa498aca-dad4-4135-8222-b6d303d84c83-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/7ee3972b-60d8-4c59-b7e6-cec9145ce084-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/75cdf4d4-c71b-463e-b357-c3ff13e74db5-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/62546d58-dff0-4640-af75-16f9d4de004a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/95427dc5-47e2-43a0-a872-c37b65013c15-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/55a9ecf3-5bee-4aab-9d48-b633d45fa808-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/dd964858-5ade-4649-9e72-ea5efe5d8594-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8aa8b348-53e8-4abe-acca-9e1c3f06ad23-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2bda2113-65ac-49e1-872e-80c5b3550e65-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5dccf9c8-82e4-4f3b-b453-82fafefd03a0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/750e851b-6e19-48d8-8212-782e568764ed-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/58f4c882-6181-439b-bf18-d421fad607ad-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/25aa1b61-454d-4e47-aa42-4a0ae5407fec-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/57b17454-7bf4-4110-8f6b-3363c8c0f866-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aa1ced2d-4bcd-48ed-81bd-59847598bdb9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d3daf046-89e7-47f2-be7a-3dfa28837e28-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/46c9645e-0c2a-4d38-b32c-dc02f073dc1e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d450e578-4164-46e2-8f8e-299aa6237f58-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b8df5e2b-9611-4819-9ee7-389a88c444e9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/347d15ea-109b-42d4-ae51-074f625b96f4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/22fb9aec-569a-4cd0-b63b-bdc38ae73f71-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0be0bd4a-4e4d-4613-aebd-ce2588d125ec-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1443acc8-0f43-45f8-8c83-63ecace603c2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c2c7cde7-e151-4701-94d4-fb323b24845d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/9dc24193-0d78-4ae5-b39a-b792c93eadf2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/be4d381c-52d3-49c5-879c-84ecaf201050-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/aa43f498-4627-45da-a701-871d815e4f6a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/885db17f-f5db-4a17-948b-33b09708e7f7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/79056a1b-d1fa-47ac-bfa9-eefd3a3401ba-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/57e396f0-afa5-4b9c-ba1a-a396c231ea8c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c23413c9-8b1b-4bd6-b366-a746761b72f2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/4249f1a8-5eba-4b8c-a12f-3fd2383e9d44-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/04cd54cb-843f-4359-8450-22410e2974cf-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0d26da58-d2ab-4874-90d2-c31efa3ae5ed-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/615bfb4c-ed7d-4462-800c-dd4ba649f532-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/a35e2ec8-861d-4268-b358-82c4b2d32576-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/42712995-bbe0-438f-bc43-8cdf27553f90-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/1a889b49-08e0-4be3-9da9-f1e2483f2bc9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/dd1b7771-a6b5-4d76-99af-ba17779f8fb9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/0c1135e0-4f49-46fa-bdec-52670ea42198-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/cf1b8665-db93-4f85-8777-f68afc88c256-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/6a33af23-e9ae-4467-b617-aff53e79cb23-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/06bfe78b-e0f4-4cad-a342-6a69a996ab94-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8fc6b1dd-f77c-43c2-a0e1-dd57236c3427-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/07346e5d-c8ee-4f38-9a0d-bcd7bed91831-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/2a8e931e-41b1-4c00-9309-7a824920cc2d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d0b5a87e-53b0-4b6c-b639-b2fe847d2002-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b58449e9-52fb-4069-90fe-c11d24e67316-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/ef8fcb0e-bd18-41a7-a8c0-864c44777b31-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/d0fd20a2-1cf6-4d8e-8e8e-0f1b1e4c9c49-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/8e9de167-3efb-456e-8b98-ae45b7742345-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/b18c9f5c-8cca-46d2-af84-6563cd3ef35e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5f5392c5-3047-4baa-9981-e3f751fc9c9b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/38197b40-f3fd-4d25-9661-4d543f5c02cd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/5cfd0749-bc85-436a-8236-7ea6fe05bba0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-18/cpma-6637-r1/evidence/cpma-6637-dev-20261218-r1/c72be825-5a0c-40f1-8268-4763937074c2-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

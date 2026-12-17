# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-dev-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "20",
    "passed": "9",
    "failed": "11",
    "skipped": "0"
  },
  "counts": {
    "PASS": 9,
    "FAIL": 11
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "concurrentUniqueNamesStayUniqueAndDistinctNamesPersist",
      "status": "PASS",
      "durationMs": 2548,
      "startedAt": "2026-12-17T16:52:41 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-008"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "foreignServiceCannotReadOrMutateCategory",
      "status": "FAIL",
      "durationMs": 18281,
      "startedAt": "2026-12-17T16:53:00 EET",
      "error": "[{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:87)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-006"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "locationEditorCannotReadServiceCategoryDirectory",
      "status": "FAIL",
      "durationMs": 14670,
      "startedAt": "2026-12-17T16:53:37 EET",
      "error": "[{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-005"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "mixedAssignAndClearOnlyTouchMarkedUnits",
      "status": "PASS",
      "durationMs": 9712,
      "startedAt": "2026-12-17T16:54:08 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-003"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices",
      "status": "PASS",
      "durationMs": 4282,
      "startedAt": "2026-12-17T16:54:35 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-001"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "renameAndDeleteKeepMarkAndNeighboringEquipment",
      "status": "PASS",
      "durationMs": 7758,
      "startedAt": "2026-12-17T16:54:54 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-002"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate",
      "status": "FAIL",
      "durationMs": 10931,
      "startedAt": "2026-12-17T16:55:17 EET",
      "error": "[Access Denied] \nexpected: 201\n but was: 403\n            \n            \n              org.opentest4j.AssertionFailedError: [Access Denied] \nexpected: 201\n but was: 403\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate(ServiceCategoryApiTest.java:94)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-007"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "unmarkAndRemarkNeverRestoreCategory",
      "status": "PASS",
      "durationMs": 7617,
      "startedAt": "2026-12-17T16:55:44 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-API-004"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "blankDuplicateRenameAndCancel",
      "status": "PASS",
      "durationMs": 6236,
      "startedAt": "2026-12-17T16:56:09 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-002"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "countLinkOpensServiceAssetsFilteredByCategory",
      "status": "FAIL",
      "durationMs": 5701,
      "startedAt": "2026-12-17T16:56:31 EET",
      "error": "Expecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:123)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-010"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "createSearchAndZeroCount",
      "status": "PASS",
      "durationMs": 4952,
      "startedAt": "2026-12-17T16:56:55 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-001"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteEmptyCategoryWithoutConfirmation",
      "status": "PASS",
      "durationMs": 6814,
      "startedAt": "2026-12-17T16:57:16 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-005"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "deleteUsedCategoryWithConfirmation",
      "status": "FAIL",
      "durationMs": 12177,
      "startedAt": "2026-12-17T16:57:44 EET",
      "error": "Locator expected to contain text: Видалити категорію «eqqty-e388cd9a-Reserve»?\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: Видалити категорію «eqqty-e388cd9a-Reserve»?\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.DIALOG)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.deleteUsedCategoryWithConfirmation(ServiceCategoryUiTest.java:65)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-004"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "downloadedExcelContainsServiceCategoryAndValue",
      "status": "FAIL",
      "durationMs": 10399,
      "startedAt": "2026-12-17T16:58:19 EET",
      "error": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:132)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-011"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "inlineCreateSelectsAndAssignsCategory",
      "status": "FAIL",
      "durationMs": 37637,
      "startedAt": "2026-12-17T16:58:46 EET",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-6061bb8a-inline\")).first() to be visible\n\n            \n            \n              com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-6061bb8a-inline\")).first() to be visible\n\nat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\nat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\nat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\nat com.microsoft.playwright.impl.FrameImpl.waitForSelectorImpl(FrameImpl.java:1060)\nat com.microsoft.playwright.impl.LocatorImpl.lambda$waitForImpl$8(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\nat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\nat com.microsoft.playwright.impl.LocatorImpl.waitForImpl(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LocatorImpl.waitFor(LocatorImpl.java:630)\nat com.erp.pages.EquipmentListPage.selectGroupByName(EquipmentListPage.java:158)\nat com.erp.tests.ui.ServiceCategoryUiTest.bulk(ServiceCategoryUiTest.java:26)\nat com.erp.tests.ui.ServiceCategoryUiTest.inlineCreateSelectsAndAssignsCategory(ServiceCategoryUiTest.java:101)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-6061bb8a-inline\")).first() to be visible\n\nat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\nat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\n... 41 more",
      "testId": "TC-EQU-SCAT-UI-008"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "keepDefaultAndExplicitClear",
      "status": "FAIL",
      "durationMs": 38042,
      "startedAt": "2026-12-17T16:59:40 EET",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-53449206-different\")).first() to be visible\n\n            \n            \n              com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-53449206-different\")).first() to be visible\n\nat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\nat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\nat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\nat com.microsoft.playwright.impl.FrameImpl.waitForSelectorImpl(FrameImpl.java:1060)\nat com.microsoft.playwright.impl.LocatorImpl.lambda$waitForImpl$8(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\nat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\nat com.microsoft.playwright.impl.LocatorImpl.waitForImpl(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LocatorImpl.waitFor(LocatorImpl.java:630)\nat com.erp.pages.EquipmentListPage.selectGroupByName(EquipmentListPage.java:158)\nat com.erp.tests.ui.ServiceCategoryUiTest.bulk(ServiceCategoryUiTest.java:26)\nat com.erp.tests.ui.ServiceCategoryUiTest.keepDefaultAndExplicitClear(ServiceCategoryUiTest.java:91)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-53449206-different\")).first() to be visible\n\nat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\nat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\n... 41 more",
      "testId": "TC-EQU-SCAT-UI-007"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "locationEditorCannotSeePrivateServiceCategory",
      "status": "PASS",
      "durationMs": 16631,
      "startedAt": "2026-12-17T17:00:35 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-012"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "mixedBulkShowsWarningAndChangesOnlyTwo",
      "status": "FAIL",
      "durationMs": 37642,
      "startedAt": "2026-12-17T17:01:13 EET",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\n            \n            \n              com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\nat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\nat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\nat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\nat com.microsoft.playwright.impl.FrameImpl.waitForSelectorImpl(FrameImpl.java:1060)\nat com.microsoft.playwright.impl.LocatorImpl.lambda$waitForImpl$8(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\nat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\nat com.microsoft.playwright.impl.LocatorImpl.waitForImpl(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LocatorImpl.waitFor(LocatorImpl.java:630)\nat com.erp.pages.EquipmentListPage.selectGroupByName(EquipmentListPage.java:158)\nat com.erp.tests.ui.ServiceCategoryUiTest.bulk(ServiceCategoryUiTest.java:26)\nat com.erp.tests.ui.ServiceCategoryUiTest.mixedBulkShowsWarningAndChangesOnlyTwo(ServiceCategoryUiTest.java:81)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\nat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\nat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\n... 41 more",
      "testId": "TC-EQU-SCAT-UI-006"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "renameAppearsOnServiceAsset",
      "status": "FAIL",
      "durationMs": 12679,
      "startedAt": "2026-12-17T17:02:07 EET",
      "error": "Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:57)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-003"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceAssetsColumnAndCombinedCategoryFilters",
      "status": "FAIL",
      "durationMs": 10981,
      "startedAt": "2026-12-17T17:02:36 EET",
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\nat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:110)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-009"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14181,
      "startedAt": "2026-12-17T16:52:44 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15247,
      "startedAt": "2026-12-17T16:53:19 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14222,
      "startedAt": "2026-12-17T16:53:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14643,
      "startedAt": "2026-12-17T16:54:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11943,
      "startedAt": "2026-12-17T16:54:39 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13710,
      "startedAt": "2026-12-17T16:55:01 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12859,
      "startedAt": "2026-12-17T16:55:28 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13520,
      "startedAt": "2026-12-17T16:55:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11775,
      "startedAt": "2026-12-17T16:56:16 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13815,
      "startedAt": "2026-12-17T16:56:38 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12624,
      "startedAt": "2026-12-17T16:57:00 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 16483,
      "startedAt": "2026-12-17T16:57:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 18136,
      "startedAt": "2026-12-17T16:57:58 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12594,
      "startedAt": "2026-12-17T16:58:31 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12854,
      "startedAt": "2026-12-17T16:59:24 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14435,
      "startedAt": "2026-12-17T17:00:18 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 17847,
      "startedAt": "2026-12-17T17:00:52 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13790,
      "startedAt": "2026-12-17T17:01:51 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11972,
      "startedAt": "2026-12-17T17:02:22 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 11921,
      "startedAt": "2026-12-17T17:02:49 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-010 — count drilldown destination",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/067f1a6d-e29b-43a3-9e32-e471789043b7-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-010 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/39d6774d-39f9-4902-af20-fdccfea594bc-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/0a7bbaa4-585b-4505-9ce5-6f4a693f0b0a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3908b9f1-70cb-4cb3-a67c-f67accde09b4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Forbidden category directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2d3cdc77-2150-40af-908f-ec32e881e184-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/cc7665fa-6f11-4f97-b487-6c3173cf7838-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e9e633ef-990b-4fe9-8308-2fb1f1547966-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/dec96e85-d075-457f-b1ec-c9562ec5fdb0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/d92d114d-dc78-4a7f-bd69-070ae3e3635e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/44c0b180-e7d7-49df-8ce0-23c561fbe5f3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5eb38896-0b5b-4b05-aafb-d7bd0c218331-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b543c6e5-de7e-4d92-9d6a-f42fa12b25d4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3f7ec8bd-0dc1-41bb-b447-d2b545a1facd-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 — used category confirmation",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/cc8de890-7022-4f10-b1d5-9d501ac73ee9-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-004 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/d812e859-09dd-44ba-8939-eb102e802c75-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/6d81f7bd-7514-4657-857a-7f4a5b04697f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/0fd3cd95-e3c0-41bb-ab4c-96a6effe3550-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 — export service assets",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/76703bcc-acaf-4cac-8d87-24f7c9215488-attachment.png",
      "type": "image/png"
    },
    {
      "name": "CPMA-6637 downloaded Excel",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/86d13cda-0748-4b33-b6b6-52e07f9ff272-attachment.xlsx",
      "type": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    },
    {
      "name": "Workbook headers",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/52816192-f418-4025-bd82-f33ae59e1e44-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9099e65c-1dad-4577-8abf-1a9453582224-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5a47712c-693f-45ac-b5ba-4707799bd5c1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e0218807-723f-4e00-9d55-99990536376d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b1596693-75b0-4b89-bd11-f6f37722b551-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/196881af-4cc2-431c-a0bd-9bb886fc7ae1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 — empty category deleted immediately",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2916bc15-7842-402e-b161-908ef81b544e-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-005 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9067264b-de45-44eb-8ca9-34ac05ff0b7b-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9a6efbc5-a4a8-454f-95e8-d1159bbdc65f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/abbedf73-312b-4717-bf0f-5ed20d167045-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f3d1f03a-1274-418d-9485-3517d2c8c340-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1b6fe108-1bd0-4c53-a9ab-b34d8fa4b7b7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7782afac-1c01-4032-a3a3-0a1a5bbaf5ab-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/42899b97-8ca4-4420-ad62-e51ab140f77f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1d0d0403-a681-4ad1-aaf4-7a01fa6af79b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 — actual service assets columns and filters",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7972ad9f-cb2d-4033-a7a6-4d48ad5918c5-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c5bb3bed-2638-4e3e-ae2f-aed47172914e-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2ffe1be9-08a6-41c0-a1d5-e5b34b390ed3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/dd5ddc41-707b-4cad-b743-fe23e1c46a4a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b278786d-a43c-4e86-8ac3-adb4b168e0ac-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/175b61ed-2ab3-4413-9936-610baca8aa4e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7987d3ee-8aa0-479d-b94c-aa91b219a344-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/726b1363-ef98-4be9-bf42-1b1e181723e3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/14a172df-83d8-4be4-922b-712670a72e37-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/999e1b58-b33f-4abe-b6ba-7d70a4aa2232-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/8eea0353-a0d4-48a4-b41d-7c2671bee349-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e9a855b0-5160-4d4d-8bbe-e7f848ec86db-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-003 — renamed service category in assets",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/8640e788-7a10-455a-87ac-bdc4a54c0266-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-003 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/52fd3647-bcda-4aae-9549-13e2c9ab9b98-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/06d46250-acd2-44b8-a216-7ce58a14e0df-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/d84b4e6c-0bff-4f1d-a64f-db35c7ba2b94-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/59f11a56-c211-4520-a72a-18365a64d2b3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/61910667-109b-48af-b4a3-f35698f7decb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9c2be710-e4f7-48f5-b3cf-3b22382ac9b4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/0f97a6bf-5fe8-4daa-9e74-62087adeed61-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c91c63cd-ad9c-4104-adf9-aeb8427d8daf-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b3f3196c-b864-4287-ab9d-878547872bc7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/d9efce6d-3419-4a7a-9eee-836deafdaa41-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/93478ea6-5c17-4ba8-aa96-842249396144-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-001 — created zero-count category",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7c4ada84-7d33-4b8b-b9f6-6f37132c76cb-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-001 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1ef0b633-5b5a-4e30-8a82-9a022ea8c27f-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-008 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/0d48f9a2-1be7-4e3d-aa9a-538857865445-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-006 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/90aa66bd-58c7-43de-9e8b-bb7ce985c1e5-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3eba1f17-bcce-4b8d-b37d-197a3923b3b1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-007 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3a8f7e42-3d2f-4a0c-a36f-f6f4b07f956c-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3c8fce60-c9f9-4514-824e-81ce06d6770b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/fe746c12-8279-4baa-89d9-1c39d5b23ab8-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/bbcaa447-72ee-4ded-8c58-d9c0024f29a9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/476d3cee-a421-4381-8c3f-1f65a1e456cf-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Conflicting HTTP intervals",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/52d7dded-d66d-4205-8e5c-7a5f080447e7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Compatible HTTP intervals",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/909e2c49-af36-4556-ad22-59c65b235131-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5394d756-3cf1-4369-941d-a27d6099da01-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/50cd0f96-cb51-4a6b-ac58-c18fe1a29ccc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/963ac0a4-6b30-43dd-9984-15a1d8111261-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/676c3991-b5b0-4d51-af33-f67f7cf81139-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/19eee62f-3ec4-47b6-81c9-da2af309352c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 — location editor directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/bf80092e-804b-4a19-9873-c17ec4a6152d-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/06fff65a-2e30-40aa-a002-3f5c677be4ff-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/85a22417-1fa1-460e-ae78-b7dff74d6359-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/defcfd3f-78de-4436-8e47-be55e8d0ad96-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 — required name error",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/8d094678-e309-40da-8a40-24d65be20f9f-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-002 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/fd0efb0f-efb0-4274-a2ee-2028fd968224-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/27b40e72-6262-439f-bf54-849467057ae6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e5885c34-7ddc-49c6-9b33-ab8a0d78565b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/8f877ad3-d759-474f-996f-b55431b31e9c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/70d213a7-4523-4e41-a8ae-4e1f53f86a8f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/ab628164-81bf-47cc-9708-f16861436f08-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b744a6da-2026-48b4-9ff4-ceaf5f715f9e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2725a720-cae2-4891-9f5b-6758ba79c26b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/df8ea367-fdcd-449b-8ae4-905aee9e9860-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f8657048-4e18-4f3a-b75c-4a9da7c0fce6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/60e199b1-6b70-4dcd-94a7-4120b5d96786-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/bc483ee2-007e-4b8f-952b-76e92206e039-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5767143d-a3a8-42fb-b5eb-d478fb8cc5aa-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/d58f6d42-a9a2-4746-9e79-3c19afd94212-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/80e7818c-22b0-4aac-8ad0-b444c5e1e375-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9cf0cfbd-bada-4060-aa6f-f6eede9da5ed-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5005eebf-4520-4f61-bd33-d9c0a73a1278-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/ca58cca5-fa2f-421e-9b7a-879a4d10d027-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/6f0c9073-3197-4064-83e4-a9d96abad684-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7fbf027d-8f50-42a1-a99b-d450076bcac2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/66e8e4b8-5d17-4129-bf87-e384abee4d0a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/467961bb-5e55-4627-a795-56c775c3654f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/a8e0d6c9-b746-4ec3-9311-643753a0e4cd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c6f8b8cb-1329-4dec-939d-68fdff2c9a22-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/39dcf0d5-21ed-4f23-b7b6-e444660e5570-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/11313856-2e9d-4c9e-8e37-9986109fd070-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f2fcd7ec-e963-428c-a3b7-dee6ecb75032-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/05ff1f94-aa0e-42dc-a27c-b00cad38f2ad-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3f55e715-f5f7-4411-b91c-fe9e14c76f15-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/a30bba35-cbbf-4ceb-8e3e-a408961e85c3-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7831ac07-4e74-4895-ad1e-16ab090a6b7c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/78f59a0b-3377-4eb3-b0c5-4c9e8e934673-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b5ed974c-790a-4600-ae2d-546566a0d9e8-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/81ca7c54-ad01-4459-afc0-b07abe3f98be-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3a9e1472-8bd0-492c-a339-b56d8ddc3e21-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/95bce06e-9934-4973-9776-65dc42c9dae9-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/a80a5baa-bdfa-4395-a9d0-0169f824ed07-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1a738228-c00a-4872-b4b7-0961bcf99b40-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/73c8e844-5c90-44e3-9a51-a66da28020ae-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c63e105f-59a7-46f0-b19c-67a173fa7c9b-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/7b290b81-cd76-475d-8973-46bfbea714da-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2f800e60-4dab-4215-9981-0b7d7f5ce2bb-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/a49f3c93-50d1-4ba3-abb6-f306b819d52f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2c23194b-0c00-45bd-b4e1-793db9062abd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/2f9f4158-09a6-48c1-b59d-5a4649516f2c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1990e934-4dfd-4a85-9308-a1586a64d091-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e4cc6e62-eef0-4b32-8e51-818f0e4ce09c-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/3ae4414e-a5a6-456c-a7f8-8f0c7185cb88-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/24e69a76-451f-4e63-8806-e7ee8156e441-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/48f35500-f5b9-46db-a66f-ebfe85f03ecc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/ee4e9c37-a221-4478-be09-b862e05891ec-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/36ae5408-27ba-45e0-8e28-d5ee9c7423db-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/16c127ca-7dc6-4b06-bd38-58f22ecb98c0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/9e053c0d-d359-40a9-a90c-bce6c853913f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/0556f66e-ac88-4b1f-b0fe-5d81d48d37d2-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/8b69f27a-e575-4459-9a05-2c97c6dbd978-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f6cfb41d-2418-4332-a4de-89985fb5e468-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/cdf5a754-edaf-4cea-b5ac-42607fb1da42-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f492aa13-548a-415e-aaac-b266be7acc76-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e37107eb-ae1a-46a0-9a3b-2f38715644c4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/fdfc5df8-4cba-4b32-94ad-ebff75afb852-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b7b38f50-96f4-4243-8255-90db05bbc047-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e69ba4eb-18a6-498b-8912-8586700f4a86-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/4a215afe-17a3-42b8-ab98-d7c563a53744-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c3f15a93-5b71-4e98-90b1-ac84d8e9c658-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/4b2e9db9-fee6-4c84-a3ba-6486eb64b0c1-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/5438f37f-dd10-4f37-8f1f-5fec76b3bca7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/33937da4-b5da-4da6-afe0-f5fa2a5537e0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/261d06b4-113e-4129-b309-fbfcecad3350-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/1db5f739-d715-4af5-8561-571ebf7d1ae8-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f0de7714-e596-45c4-9730-6a9fde1270cc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/46539115-9472-4d0b-ac43-1d2229e335f6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/6574f771-0ec3-483e-baf3-064ed8391162-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/fb960b8c-aefd-4538-a912-00e2c487eabe-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f8093b9b-4b65-42b4-82ed-83f25970f72d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/ed1f49cb-a8a7-4f04-bfd2-28a9294f32d0-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/f6c09f43-7447-4581-8217-7f38235871f4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/6c0d80d8-a988-4a13-aa8a-045c828473be-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/297a254d-2827-4ab2-98aa-754d1081bd0f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/c4b73468-8b6c-483e-920e-ada208c07a7d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/e48c8cdc-de8a-4f21-8414-6a8e2074c9b6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/b7bf509c-5407-471a-8775-95369a835853-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-service-categories-r1/evidence/cpma-6637-dev-r1/adcaa511-8f68-41d0-8aff-ae01659e8059-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

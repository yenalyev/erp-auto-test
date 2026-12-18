# CPMA-6637 actual execution

```json
{
  "run": "cpma-6637-remaining-head-r1",
  "xmlSummary": {
    "ignored": "0",
    "total": "8",
    "passed": "2",
    "failed": "6",
    "skipped": "0"
  },
  "counts": {
    "FAIL": 6,
    "PASS": 2
  },
  "rows": [
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "foreignServiceCannotReadOrMutateCategory",
      "status": "FAIL",
      "durationMs": 31257,
      "startedAt": "2026-12-17T18:03:58 EET",
      "error": "Multiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":46,\"name\":\"eqqty-63e53ac8-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:03:59.090466Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":46,\"name\":\"eqqty-63e53ac8-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:03:59.090466Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:88)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-006"
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "locationEditorCannotReadServiceCategoryDirectory",
      "status": "FAIL",
      "durationMs": 17480,
      "startedAt": "2026-12-17T18:04:48 EET",
      "error": "[{\"categories\":[{\"id\":47,\"name\":\"eqqty-37ec95ac-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:04:48.622950Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":47,\"name\":\"eqqty-37ec95ac-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T16:04:48.622950Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-API-005"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "countLinkOpensServiceAssetsFilteredByCategory",
      "status": "FAIL",
      "durationMs": 21762,
      "startedAt": "2026-12-17T18:05:22 EET",
      "error": "Multiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:132)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:132)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:132)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:132)\nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:132)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-010"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "downloadedExcelContainsServiceCategoryAndValue",
      "status": "FAIL",
      "durationMs": 23249,
      "startedAt": "2026-12-17T18:06:03 EET",
      "error": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:141)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-011"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "locationEditorCannotSeePrivateServiceCategory",
      "status": "PASS",
      "durationMs": 16355,
      "startedAt": "2026-12-17T18:06:46 EET",
      "error": null,
      "testId": "TC-EQU-SCAT-UI-012"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "renameAppearsOnServiceAsset",
      "status": "FAIL",
      "durationMs": 21828,
      "startedAt": "2026-12-17T18:07:18 EET",
      "error": "Locator expected to contain text: eqqty-183c8ca5-Stock\nReceived: EQ-2026-2687eqqty-183c8ca5-renamedeqqty-183c8ca5eqqty-183c8ca5-target-loc_1797523636644_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4400\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4400\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2687eqqty-183c8ca5-renamedeqqty-183c8ca5eqqty-183c8ca5-target-loc_1797523636644_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-183c8ca5-Stock\nReceived: EQ-2026-2687eqqty-183c8ca5-renamedeqqty-183c8ca5eqqty-183c8ca5-target-loc_1797523636644_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4400\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4400\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2687eqqty-183c8ca5-renamedeqqty-183c8ca5eqqty-183c8ca5-target-loc_1797523636644_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:58)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-003"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceAssetsColumnAndCombinedCategoryFilters",
      "status": "FAIL",
      "durationMs": 20797,
      "startedAt": "2026-12-17T18:07:57 EET",
      "error": "Multiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$serviceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:113)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$serviceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:113)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$serviceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:113)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$serviceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:113)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:113)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\nat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testId": "TC-EQU-SCAT-UI-009"
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "serviceBDirectoryShowsOnlyOwnCategories",
      "status": "PASS",
      "durationMs": 13246,
      "startedAt": "2026-12-17T18:08:38 EET",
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
      "durationMs": 15760,
      "startedAt": "2026-12-17T18:04:30 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.functional.equipment.ServiceCategoryApiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12691,
      "startedAt": "2026-12-17T18:05:06 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14285,
      "startedAt": "2026-12-17T18:05:45 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 15929,
      "startedAt": "2026-12-17T18:06:28 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 12203,
      "startedAt": "2026-12-17T18:07:03 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13267,
      "startedAt": "2026-12-17T18:07:42 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 14674,
      "startedAt": "2026-12-17T18:08:20 EET",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.ServiceCategoryUiTest",
      "method": "cleanup",
      "status": "PASS",
      "durationMs": 13681,
      "startedAt": "2026-12-17T18:08:51 EET",
      "error": null
    }
  ],
  "artifacts": [
    {
      "name": "TC-EQU-SCAT-UI-014 — service B isolated category directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/1bd63ef5-4159-4eb2-9269-00a5941c0641-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-014 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/8ea34659-85b4-4768-9e68-f9412f14dde0-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/832c4c0b-28a9-4711-bcee-3f616aa27986-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/cbaea676-b839-4cb5-80da-1340208de423-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/f1010f5f-e1d5-4c2a-879e-9ee055431735-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/cf320889-8164-464a-bb9f-a296dc2e735d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/f016fd30-8b82-4cdc-88c5-4077e0d0edba-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/4289aa27-90e8-430e-bce3-26aa9a89778e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category rename",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/88059826-5a72-4941-bcdc-7bb7ba13ca1c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Foreign service category access responses",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/d09e35db-aabe-48d5-987a-5f5c18a43644-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/972306cc-727d-447a-b0a3-d13ff2eaa9a4-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/a1e2fae9-a8a7-4f4a-a333-49e271d248e6-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/2d3cf9ed-be91-4dfd-9793-22a967d3019f-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/a90dc903-6957-494b-9f9d-473e593175b0-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/c3e3c7d6-4693-4bb2-bfc4-7ce49e22c3df-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category count drilldown",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/d9d277d2-cdeb-49e2-9ffb-e4896c932df5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-010 — count drilldown destination",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/aeaa2ef8-e458-4b4d-9eab-910f88c17bb3-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-010 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e163e48e-8a8b-4fd0-982e-bbd738a2c4e1-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/99572c07-39fc-4f1d-9610-0187c601f9c7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e02b118b-afb5-4b21-a03d-15a87946c335-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/4da4eda1-3a31-4157-b98e-1cc8362fb398-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/fd345e42-ebca-4fe7-80d4-624e053f2474-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/9c262a2c-9d3a-4210-bca2-90862637aa02-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-003 — renamed service category in assets",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/445850c6-6ac5-445f-a775-24e85fc3a1e2-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-003 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/161a81fa-97a0-4580-a8ec-1aeba4514077-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b038ff12-9019-4977-b436-bc56c0759f1a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b462523d-0354-4ec5-aba5-a78e93ed2d6d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e8685747-99b7-420c-b1ce-c471faa015a3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/355614b7-fcfd-4f89-9a43-04f050a50b03-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/69268e6f-0b99-4276-b963-f1d3745efd8b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Persisted category and business fields",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/a4c64dae-7f22-4ef6-a208-5e61ba673c67-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Forbidden category directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/8d28d6fb-8761-4c6d-ab24-e52d0cef451e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/c24a0bdc-83b1-4e82-b4b9-8dc4d43e7e9c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/f31509c4-87b3-497f-a77c-52f6fba31375-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/8fd68e03-2bd8-4027-a397-7af6363ec2a3-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/ed0f586b-cca4-42c6-a2a0-f254b550b281-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/93acae7d-0f58-4e66-bbec-eb9fd6b34cfc-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 — export service assets",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/36a87dba-d395-4f3d-8d91-6c71216d7bf2-attachment.png",
      "type": "image/png"
    },
    {
      "name": "CPMA-6637 downloaded Excel",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/d78c11c7-ca33-44b3-9eef-651256556db3-attachment.xlsx",
      "type": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    },
    {
      "name": "Workbook headers",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/9cabe094-826a-4225-97a5-1d1e11426538-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "TC-EQU-SCAT-UI-011 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/620ceb83-a69a-4014-a027-ce9948c23d9d-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/cbeca560-f9a1-4725-85dd-2d2b17e0cc20-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/4cd132fc-0457-40c8-ac2c-07af677d522d-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/f69e5fb4-9ab4-4512-833a-f5b7842bcff1-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/fb670043-38cd-47b8-9076-73ec3144d9e5-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/3e636fa9-04a4-4a05-8073-00f02cc61bc9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 — actual service assets columns and filters",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/019e381a-46c2-4432-b383-60cdc145cda8-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Service category columns and filters",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b93a344e-2083-45c4-9f68-936a19dff35e-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-009 - failure",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/ca3829bf-4284-4618-a8b2-42b8ca3a5e20-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/7fd94525-aeca-4cc1-b31b-2f8361b706e9-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Category assignment",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/519b14e0-7912-4406-8a8c-b5e2e536301a-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/97ff835a-1f5c-4f93-932c-3a5927d7d602-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/18ee8e36-eba5-4e7c-bc2c-680b86952254-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/45516bc3-a6f9-4bc4-8c75-8789ca0f2d8b-attachment.json",
      "type": "application/json"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 — location editor directory",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/14e3a294-6727-40ac-bae3-1dd6b70545c6-attachment.png",
      "type": "image/png"
    },
    {
      "name": "TC-EQU-SCAT-UI-012 - final state",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/74fca636-1112-45a4-8ebf-17886965e024-attachment.png",
      "type": "image/png"
    },
    {
      "name": "Category create",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/4ecbf1de-6136-4c49-bfc7-369b241baceb-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Location head role and grants",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/fc0a0226-965d-46dd-8648-b4be704d8c3c-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/56a1a448-534d-4ad5-8f42-c991e1583dd7-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Role prerequisites",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/a069ad2e-bbe6-41aa-9513-2091541693ad-attachment.json",
      "type": "application/json"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/9db4dc55-7bee-44de-82fa-3ae91e5a1ddd-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/de747ac6-3249-4638-bd91-9feb2eb3b4bc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/7e462113-d1cb-4bef-85c5-51fc1834b451-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/72bd4f19-3215-4c67-a7cf-bacd874f6ed4-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/8f14e072-b924-4caf-b7ac-9a060a8f461d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e7c22688-5385-429d-bdde-1e47eab14095-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e798f1f3-8aac-4086-9b7a-5172ff51947d-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/3e9e6b85-89eb-4233-8673-5897a2c84d84-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/ec7877a2-49f1-4262-aeed-bce149b1b45e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/e3b901f5-cb7d-4744-a1bb-419327c70292-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b08fd86e-9fdd-4ef5-bbb6-c80ecce074b5-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/2dade8a4-bcbf-435e-98d8-e7fc6fd371f6-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/bc1b0474-a839-42ac-ae66-1900c369c9df-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/bdfba543-9710-45ea-b016-0588bd7b53bc-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/9694c937-d621-4eb9-b9b0-75109d2f4513-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/f6eb42cb-3d00-44b0-a8cf-e859fd256254-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b81dc757-a7f6-4469-9135-b85255666340-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/880dd9a8-3db9-4aad-9209-bca0fea2294f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/08b0c378-ffa0-4b48-9465-03d35c05cb47-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/32c8740a-c655-4e33-a7e6-2737cbdbd04a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/122dc4ee-d8c6-40e0-94e8-7c9edf856012-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/7cb4776b-2052-44e1-8ade-41ce606580fa-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/822677ec-ff68-442c-88da-e1282bce3700-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/b013fae0-32a3-4781-84ab-945d13483e39-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/d3f44eb2-a958-42b4-8936-978320d7746e-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/4d043ba7-22f0-4439-946b-27455919afda-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/c7ad5029-51ec-4cb3-b7d7-cdc69cc40470-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/1f060d85-6f0f-4e3c-8b7a-b4ddd4be576a-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/a6bca93d-e66d-42b0-813e-31240989d9b7-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service category cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/40859d14-fda5-41bd-916d-5be16274e92f-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Service request cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/074528c7-4cde-47c7-8928-a05cc36e3485-attachment.txt",
      "type": "text/plain"
    },
    {
      "name": "Equipment quantity cleanup",
      "path": "docs/audits/2026-12-17/CPMA-6637-remaining-head-r1/evidence/cpma-6637-remaining-head-r1/c8240c0f-36f7-4caf-803d-94fd2f3f952c-attachment.txt",
      "type": "text/plain"
    }
  ]
}
```

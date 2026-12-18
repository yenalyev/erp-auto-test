# CPMA-6637 TCM evidence

```json
{
  "TC-EQU-SCAT-API-005": {
    "testId": "TC-EQU-SCAT-API-005",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18627,
        "status": "FAIL",
        "actualResult": "[{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":11,\"name\":\"eqqty-d9e631f4-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:37.245692Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T16:53:37"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-API-006": {
    "testId": "TC-EQU-SCAT-API-006",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18628,
        "status": "FAIL",
        "actualResult": "[{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":10,\"name\":\"eqqty-165adc8a-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-17T14:53:00.855499Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:87)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T16:53:00"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-003": {
    "testId": "TC-EQU-SCAT-UI-003",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18633,
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-a6f8d589-Stock\nReceived: EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4317\\\"]\")\n    9 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4317\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2614eqqty-a6f8d589-renamedeqqty-a6f8d589eqqty-a6f8d589-target-loc_1797519725591_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:57)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T17:02:07"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-009": {
    "testId": "TC-EQU-SCAT-UI-009",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18639,
        "status": "FAIL",
        "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Категорія служби\").setExact(true))\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\nat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:110)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T17:02:36"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-010": {
    "testId": "TC-EQU-SCAT-UI-010",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18640,
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  \"https://dev.cukerochka.sbs/equipment?serviceCategory=20\"\nto contain:\n  \"/equipment/service/assets\" \nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:123)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T16:56:31"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-011": {
    "testId": "TC-EQU-SCAT-UI-011",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18641,
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:132)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "executedAt": "2026-12-17T16:58:19"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-012": {
    "testId": "TC-EQU-SCAT-UI-012",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 418,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 18642,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T17:00:35"
      }
    ],
    "manualResults": []
  },
  "TC-EQU-SCAT-UI-014": {
    "testId": "TC-EQU-SCAT-UI-014",
    "currentExecutionStatus": "PASS",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 419,
        "runName": "AUTO CPMA-6637 cpma-6637-supplement-r1",
        "itemId": 18645,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T17:02:26"
      }
    ],
    "manualResults": []
  }
}
```

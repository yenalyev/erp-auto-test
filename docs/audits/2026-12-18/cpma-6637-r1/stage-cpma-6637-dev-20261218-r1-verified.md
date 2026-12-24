# CPMA-6637 TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 461,
    "name": "AUTO CPMA-6637 cpma-6637-dev-20261218-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 76,
    "testPlanName": "AUTO TP REQ-EQU-SCAT",
    "startedAt": "2026-12-18T09:15:31.468012",
    "completedAt": "2026-12-18T09:15:34.212336",
    "createdAt": "2026-12-18T09:15:31.46839",
    "items": [
      {
        "id": 18861,
        "testId": "TC-EQU-SCAT-API-001",
        "title": "Обов’язкова назва, унікальність у службі та незалежність A/B",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-001",
        "executedAt": "2026-12-18T11:02:51"
      },
      {
        "id": 18862,
        "testId": "TC-EQU-SCAT-API-002",
        "title": "Перейменування/видалення зберігає позначку й інші бізнес-поля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-002",
        "executedAt": "2026-12-18T11:03:08"
      },
      {
        "id": 18863,
        "testId": "TC-EQU-SCAT-API-003",
        "title": "Змішане призначення та очищення змінює лише позначені одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-003",
        "executedAt": "2026-12-18T11:02:25"
      },
      {
        "id": 18864,
        "testId": "TC-EQU-SCAT-API-004",
        "title": "Зняття й повторна позначка не відновлює категорію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-004",
        "executedAt": "2026-12-18T11:04:16"
      },
      {
        "id": 18865,
        "testId": "TC-EQU-SCAT-API-005",
        "title": "Погоджене API читання категорій чужої служби керівником локації",
        "status": "FAIL",
        "actualResult": "[{\"categories\":[{\"id\":62,\"name\":\"eqqty-025dea28-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T09:00:42.264811Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\n            \n            \n              java.lang.AssertionError: [{\"categories\":[{\"id\":62,\"name\":\"eqqty-025dea28-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T09:00:42.264811Z\"}],\"withoutCategory\":0}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\n\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.locationEditorCannotReadServiceCategoryDirectory(ServiceCategoryApiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-005",
        "executedAt": "2026-12-18T11:00:42"
      },
      {
        "id": 18866,
        "testId": "TC-EQU-SCAT-API-006",
        "title": "Керівник служби Б читає категорії А, але не змінює їх",
        "status": "FAIL",
        "actualResult": "Multiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":61,\"name\":\"eqqty-f6759949-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T08:59:46.764558Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (1 failure)\n-- failure 1 --\n[{\"categories\":[{\"id\":61,\"name\":\"eqqty-f6759949-private\",\"equipmentCount\":0,\"createdAt\":\"2026-12-18T08:59:46.764558Z\"}],\"withoutCategory\":1}] \nExpecting actual:\n  200\nto be in:\n  [403, 404]\nat ServiceCategoryApiTest.lambda$foreignServiceCannotReadOrMutateCategory$1(ServiceCategoryApiTest.java:88)\nat com.erp.tests.functional.equipment.ServiceCategoryApiTest.foreignServiceCannotReadOrMutateCategory(ServiceCategoryApiTest.java:88)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-006",
        "executedAt": "2026-12-18T10:59:46"
      },
      {
        "id": 18867,
        "testId": "TC-EQU-SCAT-API-007",
        "title": "Керівник локації (служби) підтримує власні категорії зі стандартною роллю",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-007",
        "executedAt": "2026-12-18T11:03:32"
      },
      {
        "id": 18868,
        "testId": "TC-EQU-SCAT-API-008",
        "title": "Конкурентна унікальність назв і збереження сумісних створень",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-008",
        "executedAt": "2026-12-18T10:58:57"
      },
      {
        "id": 18869,
        "testId": "TC-EQU-SCAT-API-009",
        "title": "Одночасне зняття позначки та категоризація не відновлює службу чи категорію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-009",
        "executedAt": "2026-12-18T10:59:20"
      },
      {
        "id": 18870,
        "testId": "TC-EQU-SCAT-API-010",
        "title": "Уточнення: служба категоризує лише своєю категорією позначене нею майно без update фізичної локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-API-010",
        "executedAt": "2026-12-18T11:01:22"
      },
      {
        "id": 18871,
        "testId": "TC-EQU-SCAT-UI-001",
        "title": "UI створення, пошук, нульова кількість та повторне читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-001",
        "executedAt": "2026-12-18T11:06:38"
      },
      {
        "id": 18872,
        "testId": "TC-EQU-SCAT-UI-002",
        "title": "UI порожня/дубльована назва, inline помилка та скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-002",
        "executedAt": "2026-12-18T11:05:17"
      },
      {
        "id": 18873,
        "testId": "TC-EQU-SCAT-UI-003",
        "title": "Перейменування через UI оновлює бейдж на майні служби",
        "status": "FAIL",
        "actualResult": "Locator expected to contain text: eqqty-bf85a04e-Stock\nReceived: EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4580\\\"]\")\n    8 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4580\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\"\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to contain text: eqqty-bf85a04e-Stock\nReceived: EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"service-assets-row-4580\\\"]\")\n    8 × locator resolved to <tr data-state=\"false\" data-slot=\"table-row\" data-testid=\"service-assets-row-4580\" class=\"data-[state=selected]:bg-muted border-b transition-colors hover:bg-gray-50 cursor-pointer bg-white\">…</tr>\n      - unexpected value \"EQ-2026-2864eqqty-bf85a04e-renamedeqqty-bf85a04eeqqty-bf85a04e-target-loc_1797585155622_T1—Видано\"\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\nat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\nat com.erp.tests.ui.ServiceCategoryUiTest.renameAppearsOnServiceAsset(ServiceCategoryUiTest.java:58)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-003",
        "executedAt": "2026-12-18T11:12:37"
      },
      {
        "id": 18874,
        "testId": "TC-EQU-SCAT-UI-004",
        "title": "Видалення використаної категорії з підтвердженням і скасуванням",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-004",
        "executedAt": "2026-12-18T11:07:50"
      },
      {
        "id": 18875,
        "testId": "TC-EQU-SCAT-UI-005",
        "title": "Порожня категорія видаляється без підтвердження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-005",
        "executedAt": "2026-12-18T11:07:25"
      },
      {
        "id": 18876,
        "testId": "TC-EQU-SCAT-UI-006",
        "title": "Масове редагування 2 із 3 із попередженням до збереження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-006",
        "executedAt": "2026-12-18T11:12:02"
      },
      {
        "id": 18877,
        "testId": "TC-EQU-SCAT-UI-007",
        "title": "Не змінювати та явне очищення категорій через UI",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-007",
        "executedAt": "2026-12-18T11:10:30"
      },
      {
        "id": 18878,
        "testId": "TC-EQU-SCAT-UI-008",
        "title": "Нова категорія у bulk одразу вибрана і зберігається на майні",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-008",
        "executedAt": "2026-12-18T11:09:47"
      },
      {
        "id": 18879,
        "testId": "TC-EQU-SCAT-UI-009",
        "title": "Колонка та фільтри категорії: керівник служби",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.verifyServiceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.serviceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:111)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-009",
        "executedAt": "2026-12-18T11:13:35"
      },
      {
        "id": 18880,
        "testId": "TC-EQU-SCAT-UI-010",
        "title": "Кількість у довіднику веде на відфільтровану вітрину",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Count opens service assets] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\n-- failure 2 --\n[Remote marked equipment is visible] \nExpecting value to be true but was false\nat ServiceCategoryUiTest.lambda$countLinkOpensServiceAssetsFilteredByCategory$2(ServiceCategoryUiTest.java:145)\nat com.erp.tests.ui.ServiceCategoryUiTest.countLinkOpensServiceAssetsFilteredByCategory(ServiceCategoryUiTest.java:145)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-010",
        "executedAt": "2026-12-18T11:05:43"
      },
      {
        "id": 18881,
        "testId": "TC-EQU-SCAT-UI-011",
        "title": "Excel вітрини містить категорію та правильне значення",
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"Категорія служби\"\nat com.erp.tests.ui.ServiceCategoryUiTest.downloadedExcelContainsServiceCategoryAndValue(ServiceCategoryUiTest.java:154)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-011",
        "executedAt": "2026-12-18T11:08:20"
      },
      {
        "id": 18882,
        "testId": "TC-EQU-SCAT-UI-012",
        "title": "UI керівника локації приховує внутрішні категорії служби",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-012",
        "executedAt": "2026-12-18T11:11:14"
      },
      {
        "id": 18883,
        "testId": "TC-EQU-SCAT-UI-013",
        "title": "Нова категорія у bulk відхиляє порожню/дубльовану назву й підтримує скасування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-013",
        "executedAt": "2026-12-18T11:09:15"
      },
      {
        "id": 18884,
        "testId": "TC-EQU-SCAT-UI-014",
        "title": "Довідник служби Б у UI не показує категорії А",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-014",
        "executedAt": "2026-12-18T11:14:19"
      },
      {
        "id": 18885,
        "testId": "TC-EQU-SCAT-UI-015",
        "title": "ADMIN бачить колонку, бейдж і комбінує фільтри категорії служби",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n            \n            \n              org.assertj.core.error.AssertJMultipleFailuresError: \nMultiple Failures (2 failures)\n-- failure 1 --\n[Категорія служби column] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\n-- failure 2 --\n[Категорія служби filter] \nexpected: 1\n but was: 0\nat ServiceCategoryUiTest.lambda$verifyServiceAssetsColumnAndCombinedCategoryFilters$0(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.verifyServiceAssetsColumnAndCombinedCategoryFilters(ServiceCategoryUiTest.java:125)\nat com.erp.tests.ui.ServiceCategoryUiTest.administratorSeesServiceCategoryColumnAndFilters(ServiceCategoryUiTest.java:117)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-SCAT-UI-015",
        "executedAt": "2026-12-18T11:04:43"
      }
    ]
  },
  "readbackVerified": true
}
```

# CPMA-6637 TCM evidence

```json
{
  "case": {
    "id": 3044,
    "testId": "TC-EQU-SCAT-UI-006",
    "title": "Масове редагування 2 із 3 із попередженням до збереження",
    "description": "CPMA-6637; REQ-EQU-SCAT/AC-07; src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java#mixedBulkShowsWarningAndChangesOnlyTwo. Поведінка з погодженого опису; assert не узгоджується з дефектом. Додаткові зв’язки AC у звіті.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev. ADMIN готує власні локації/служби/майно; scoped actors для перевірки прав.",
    "testData": null,
    "expectedResult": "Масове редагування 2 із 3 із попередженням до збереження",
    "tags": null,
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-SCAT-UI-006"
    ],
    "parameterized": false,
    "executionStatus": "FAIL",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-17T17:01:13",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1334,
    "acId": "AC-07",
    "featureDbId": 239,
    "featureId": "REQ-EQU-SCAT",
    "featureTitle": "CPMA-6637: Категорії служби для позначеного майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Підготувати ізольовані дані та виконати mixedBulkShowsWarningAndChangesOnlyTwo",
        "expectedText": "Масове редагування 2 із 3 із попередженням до збереження"
      },
      {
        "stepOrder": 2,
        "actionText": "Перевірити повторні GET, контроль та cleanup.",
        "expectedText": "Правильна категорія; сторонні поля/сутності незмінні; власні дані прибрані, локації архівовані."
      }
    ],
    "createdAt": "2026-12-17T14:50:01.225273",
    "updatedAt": "2026-12-17T15:05:10.765859"
  },
  "history": {
    "testId": "TC-EQU-SCAT-UI-006",
    "currentExecutionStatus": "FAIL",
    "executionStatusComment": null,
    "runResults": [
      {
        "runId": 746,
        "runName": "AUTO CPMA-6637 cpma-6637-dev-r1",
        "itemId": 22623,
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\n            \n            \n              com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\nat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\nat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\nat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\nat com.microsoft.playwright.impl.FrameImpl.waitForSelectorImpl(FrameImpl.java:1060)\nat com.microsoft.playwright.impl.LocatorImpl.lambda$waitForImpl$8(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\nat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\nat com.microsoft.playwright.impl.LocatorImpl.waitForImpl(LocatorImpl.java:634)\nat com.microsoft.playwright.impl.LocatorImpl.waitFor(LocatorImpl.java:630)\nat com.erp.pages.EquipmentListPage.selectGroupByName(EquipmentListPage.java:158)\nat com.erp.tests.ui.ServiceCategoryUiTest.bulk(ServiceCategoryUiTest.java:26)\nat com.erp.tests.ui.ServiceCategoryUiTest.mixedBulkShowsWarningAndChangesOnlyTwo(ServiceCategoryUiTest.java:81)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-5224225048197910371\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"[data-slot='table-container']\").first().locator(\"tbody tr\").filter(new Locator.FilterOptions().setHasText(\"eqqty-04d42d3a-mixed\")).first() to be visible\n\nat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\nat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\n... 41 more",
        "comment": null,
        "executedAt": "2026-12-17T17:01:13"
      },
      {
        "runId": 752,
        "runName": "AUTO CPMA-6637 cpma-6637-bulk-r2",
        "itemId": 22646,
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "executedAt": "2026-12-17T17:01:02"
      }
    ],
    "manualResults": []
  },
  "verifiedRunId": 752
}
```

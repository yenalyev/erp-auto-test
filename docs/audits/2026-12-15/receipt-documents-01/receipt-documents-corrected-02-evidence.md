# receipt-documents-corrected-02 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '6', 'passed': '4', 'failed': '2', 'skipped': '0'}`. Cases: `{'FAIL': 2, 'PASS': 4}`. Configuration failures: 0.

## TC-REL-DOCS-API-001 — PASS

[TC-REL-DOCS-API-001] fiveFilesRoundTrip

- [Receipt save result](receipt-documents-corrected-02/8cbc2d85-c100-49f3-8cc4-9c97a6e06b67-attachment.md)

## TC-REL-DOCS-API-004 — PASS

[TC-REL-DOCS-API-004] editRespectsCountAndRemovals

- [Receipt save result](receipt-documents-corrected-02/21a119d0-ff4f-4185-b578-eaeb9c3966a8-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/c01a6895-7a4e-481d-b6fe-f24ba339e757-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/a0ef1ad7-a267-4992-9de9-7d7edb091504-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/f196a029-372e-4297-9f54-23e549ae8c92-attachment.md)

## TC-REL-DOCS-API-007 — PASS

[TC-REL-DOCS-API-007] concurrentEditsPreserveLimit

- [Receipt save result](receipt-documents-corrected-02/80402eed-094d-4bde-8c39-f42903a8e0bc-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/1b306e7c-aaee-417a-ba4d-5091811e940b-attachment.md)
- [Receipt document race](receipt-documents-corrected-02/d9335f36-a32d-4173-8a7a-6648c395a4c5-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/7a66261a-ae9e-4cef-a287-669f5e9b4750-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/eb182c55-08ed-4876-a1ee-a8771b7ea9d0-attachment.md)
- [Receipt document race](receipt-documents-corrected-02/973bd5ce-4600-4ace-b384-908f6c16efbf-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/cf2ccd8b-02f7-418e-8963-6dd31f5b65ed-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/43ecfcaa-143f-478f-950f-8b6593bafb7b-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/3bff2d25-4897-4e7f-a822-4aa54d99743f-attachment.md)

## TC-REL-DOCS-UI-006 — PASS

[TC-REL-DOCS-UI-006] uiCreatePersistsSupportedFormats

- [TC-REL-DOCS-UI-006 — four supported files ready](receipt-documents-corrected-02/b46a837d-bb1e-474a-821b-78eb85a84d15-attachment.png)
- [TC-REL-DOCS-UI-006 - final state](receipt-documents-corrected-02/5628cc99-6ca9-45d4-9f83-75b28c71d739-attachment.png)

## TC-REL-DOCS-UI-008 — FAIL

[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll

```
TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.

Expecting actual:
  "about:blank"
to start with:
  "blob:"

```

- [TC-REL-DOCS-UI-008 — documents popup](receipt-documents-corrected-02/53fa6b85-fb7b-491e-a309-38a1da03497d-attachment.png)
- [TC-REL-DOCS-UI-008 - failure](receipt-documents-corrected-02/c7e09eb6-d87a-4553-b6b1-f405ee81e60a-attachment.png)
- [Receipt save result](receipt-documents-corrected-02/443fbfa4-930b-448e-a7c9-153cbf41bca8-attachment.md)

## TC-REL-DOCS-UI-009 — FAIL

[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves

```
TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-14920432352559502851\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-14920432352559502851\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-14920432352559502851\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-14920432352559502851\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-14920432352559502851\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))

```

- [TC-REL-DOCS-UI-009 - failure](receipt-documents-corrected-02/4b803925-02d6-4090-8134-e9cc9cd7946b-attachment.png)
- [Receipt save result](receipt-documents-corrected-02/bfcc8fe2-9a71-468e-b81e-6bec4cab8722-attachment.md)
- [Receipt save result](receipt-documents-corrected-02/c21fb308-3b3f-458d-a6a3-61280e275aba-attachment.md)

## Cleanup та конфігурації

befores / prepareDocuments: **passed**

- [Owned receipt IDs](receipt-documents-corrected-02/130238cc-b38b-4e8d-956f-3b7a6a79c98a-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-corrected-02/710dea61-8a77-4225-8f3e-4fdd278c9dba-attachment.md)

befores / baseTestClassSetup: **passed**

- [Owned receipt IDs](receipt-documents-corrected-02/b9beb4b1-63d1-40a0-98bb-3d43ca88d83e-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-corrected-02/5559931b-84af-4a18-87b7-8c8eccac6765-attachment.md)

```json
{
  "testng": {
    "ignored": "0",
    "total": "6",
    "passed": "4",
    "failed": "2",
    "skipped": "0"
  },
  "counts": {
    "FAIL": 2,
    "PASS": 4
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-REL-DOCS-UI-008",
      "name": "[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll",
      "status": "FAIL",
      "error": "TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.\n\r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n",
      "trace": "java.lang.AssertionError: \r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.popupOpensAndDownloadsAll(ReceiptDocumentsUiTest.java:110)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-008 — documents popup](receipt-documents-corrected-02/53fa6b85-fb7b-491e-a309-38a1da03497d-attachment.png)",
        "[TC-REL-DOCS-UI-008 - failure](receipt-documents-corrected-02/c7e09eb6-d87a-4553-b6b1-f405ee81e60a-attachment.png)",
        "[Receipt save result](receipt-documents-corrected-02/443fbfa4-930b-448e-a7c9-153cbf41bca8-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-001",
      "name": "[TC-REL-DOCS-API-001] fiveFilesRoundTrip",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-corrected-02/8cbc2d85-c100-49f3-8cc4-9c97a6e06b67-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-006",
      "name": "[TC-REL-DOCS-UI-006] uiCreatePersistsSupportedFormats",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-006 — four supported files ready](receipt-documents-corrected-02/b46a837d-bb1e-474a-821b-78eb85a84d15-attachment.png)",
        "[TC-REL-DOCS-UI-006 - final state](receipt-documents-corrected-02/5628cc99-6ca9-45d4-9f83-75b28c71d739-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-009",
      "name": "[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves",
      "status": "FAIL",
      "error": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.uiEditAddsAndRemoves(ReceiptDocumentsUiTest.java:121)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-14920432352559502851\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n\r\n\tat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\r\n\tat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\r\n\t... 43 more\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-009 - failure](receipt-documents-corrected-02/4b803925-02d6-4090-8134-e9cc9cd7946b-attachment.png)",
        "[Receipt save result](receipt-documents-corrected-02/bfcc8fe2-9a71-468e-b81e-6bec4cab8722-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/c21fb308-3b3f-458d-a6a3-61280e275aba-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-007",
      "name": "[TC-REL-DOCS-API-007] concurrentEditsPreserveLimit",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-corrected-02/80402eed-094d-4bde-8c39-f42903a8e0bc-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/1b306e7c-aaee-417a-ba4d-5091811e940b-attachment.md)",
        "[Receipt document race](receipt-documents-corrected-02/d9335f36-a32d-4173-8a7a-6648c395a4c5-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/7a66261a-ae9e-4cef-a287-669f5e9b4750-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/eb182c55-08ed-4876-a1ee-a8771b7ea9d0-attachment.md)",
        "[Receipt document race](receipt-documents-corrected-02/973bd5ce-4600-4ace-b384-908f6c16efbf-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/cf2ccd8b-02f7-418e-8963-6dd31f5b65ed-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/43ecfcaa-143f-478f-950f-8b6593bafb7b-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/3bff2d25-4897-4e7f-a822-4aa54d99743f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-004",
      "name": "[TC-REL-DOCS-API-004] editRespectsCountAndRemovals",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-corrected-02/21a119d0-ff4f-4185-b578-eaeb9c3966a8-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/c01a6895-7a4e-481d-b6fe-f24ba339e757-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/a0ef1ad7-a267-4992-9de9-7d7edb091504-attachment.md)",
        "[Receipt save result](receipt-documents-corrected-02/f196a029-372e-4297-9f54-23e549ae8c92-attachment.md)"
      ]
    }
  ],
  "fixtures": [
    {
      "phase": "befores",
      "name": "prepareDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-corrected-02/130238cc-b38b-4e8d-956f-3b7a6a79c98a-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-corrected-02/710dea61-8a77-4225-8f3e-4fdd278c9dba-attachment.md)"
      ]
    },
    {
      "phase": "befores",
      "name": "baseTestClassSetup",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-corrected-02/b9beb4b1-63d1-40a0-98bb-3d43ca88d83e-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-corrected-02/5559931b-84af-4a18-87b7-8c8eccac6765-attachment.md)"
      ]
    }
  ]
}
```

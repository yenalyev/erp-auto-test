# receipt-documents-popup-04 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '1', 'passed': '0', 'failed': '1', 'skipped': '0'}`. Cases: `{'FAIL': 1}`. Configuration failures: 0.

## TC-REL-DOCS-UI-008 — FAIL

[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll

```
[The requested name action opens XLSX in a new tab] 
Expected size: 1 but was: 0 in:
[]
```

- [TC-REL-DOCS-UI-008 — documents popup](receipt-documents-popup-04/7e69a6b9-b8b5-4b24-a59d-faaccdc4be93-attachment.png)
- [Receipt XLSX name click](receipt-documents-popup-04/7750bc5f-b097-49df-9792-eb2e0ef1c535-attachment.md)
- [TC-REL-DOCS-UI-008 — XLSX name click after verified separate downloads and ZIP](receipt-documents-popup-04/92a8d6af-5107-41eb-99d1-e1d4371f7fc1-attachment.png)
- [TC-REL-DOCS-UI-008 - failure](receipt-documents-popup-04/8d515d0b-0583-4216-85f6-83c9d90965ff-attachment.png)
- [Receipt save result](receipt-documents-popup-04/fe368ead-6103-4beb-8d20-837185fd0087-attachment.md)

## Cleanup та конфігурації

befores / baseTestClassSetup: **passed**

- [Owned receipt IDs](receipt-documents-popup-04/2de2eead-6543-4f84-acef-50fe97fbecce-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-popup-04/a4a4ab99-4324-45fb-93c0-03042031581d-attachment.md)

```json
{
  "testng": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "counts": {
    "FAIL": 1
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-REL-DOCS-UI-008",
      "name": "[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll",
      "status": "FAIL",
      "error": "[The requested name action opens XLSX in a new tab] \r\nExpected size: 1 but was: 0 in:\r\n[]",
      "trace": "java.lang.AssertionError: [The requested name action opens XLSX in a new tab] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.popupOpensAndDownloadsAll(ReceiptDocumentsUiTest.java:130)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeSingleClass(TestNGDirectoryTestSuite.java:102)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:91)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-008 — documents popup](receipt-documents-popup-04/7e69a6b9-b8b5-4b24-a59d-faaccdc4be93-attachment.png)",
        "[Receipt XLSX name click](receipt-documents-popup-04/7750bc5f-b097-49df-9792-eb2e0ef1c535-attachment.md)",
        "[TC-REL-DOCS-UI-008 — XLSX name click after verified separate downloads and ZIP](receipt-documents-popup-04/92a8d6af-5107-41eb-99d1-e1d4371f7fc1-attachment.png)",
        "[TC-REL-DOCS-UI-008 - failure](receipt-documents-popup-04/8d515d0b-0583-4216-85f6-83c9d90965ff-attachment.png)",
        "[Receipt save result](receipt-documents-popup-04/fe368ead-6103-4beb-8d20-837185fd0087-attachment.md)"
      ]
    }
  ],
  "fixtures": [
    {
      "phase": "befores",
      "name": "baseTestClassSetup",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-popup-04/2de2eead-6543-4f84-acef-50fe97fbecce-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-popup-04/a4a4ab99-4324-45fb-93c0-03042031581d-attachment.md)"
      ]
    }
  ]
}
```

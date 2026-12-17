# receipt-documents-final-03 — фактичне виконання

Уточнення 2026-12-16 для `TC-REL-DOCS-UI-010`: користувач підтвердив копіювання dev-бази без файлів. Поточна класифікація — **BLOCKED середовищем**, не дефект продукту. Сирі результати нижче збережені без змін. [Перевірена корекція TCM](../../2026-12-16/receipt-documents-environment-classification-01/report.md).

TestNG: `{'ignored': '0', 'total': '5', 'passed': '4', 'failed': '1', 'skipped': '0'}`. Cases: `{'PASS': 4, 'FAIL': 1}`. Configuration failures: 0.

## TC-REL-DOCS-API-009 — PASS

[TC-REL-DOCS-API-009] concurrentEditsPreserveTotalBytes

- [Receipt save result](receipt-documents-final-03/4e3b9c93-ec18-4021-84f5-736bf89a0a50-attachment.md)
- [Receipt save result](receipt-documents-final-03/942a81a4-ec80-4e2f-87dd-3ff856362caf-attachment.md)
- [Receipt document race](receipt-documents-final-03/e70e060b-0dd7-411d-8ada-bd3dabc74076-attachment.md)
- [Persisted race files](receipt-documents-final-03/01c2134e-4982-47b1-bf17-74b0132493d4-attachment.md)
- [Receipt save result](receipt-documents-final-03/9c8777d8-9e6f-494a-b63a-17eb12765443-attachment.md)

## TC-REL-DOCS-UI-005 — PASS

[TC-REL-DOCS-UI-005] overflowBlocksUntilRemoved

- [TC-REL-DOCS-UI-005 — 51 MB overflow](receipt-documents-final-03/81bc97ce-b62c-4b83-bd50-7ade6de46cb2-attachment.png)
- [TC-REL-DOCS-UI-005 - final state](receipt-documents-final-03/deeff374-68ea-4c69-93a2-42012930191f-attachment.png)
- [Receipt save result](receipt-documents-final-03/59756ad4-b220-44be-96fb-2c95b9434084-attachment.md)

## TC-REL-DOCS-UI-008 — PASS

[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll

- [TC-REL-DOCS-UI-008 — documents popup](receipt-documents-final-03/20138740-fb91-43ce-a45a-527dfcb897d4-attachment.png)
- [TC-REL-DOCS-UI-008 - final state](receipt-documents-final-03/816a0a56-27f5-40ff-a4e6-96765add6ce4-attachment.png)
- [Receipt save result](receipt-documents-final-03/1c3d1b2b-e492-485b-b130-105b1f664a3f-attachment.md)

## TC-REL-DOCS-UI-009 — PASS

[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves

- [TC-REL-DOCS-UI-009 — edit replacement ready](receipt-documents-final-03/e170ec97-be7e-430f-9954-3c5f99527d13-attachment.png)
- [TC-REL-DOCS-UI-009 - final state](receipt-documents-final-03/2c0cb6f5-05ea-4073-80a1-871f2bbbec70-attachment.png)
- [Receipt save result](receipt-documents-final-03/87ac32f7-aecb-4c02-9986-44bcebb9f15e-attachment.md)
- [Receipt save result](receipt-documents-final-03/9bfa1792-9971-4783-ad9a-c0803eeafeaa-attachment.md)

## TC-REL-DOCS-UI-010 — FAIL

[TC-REL-DOCS-UI-010] actualPreMigrationReceiptDownloads

```
DATA AVAILABILITY / BLOCKED: усі 20 відібраних незмінених історичних файлів (created/updated до V251, size NULL) повернули 404; доступність фізичних об’єктів до міграції невідома. Причина не встановлена; це не доказ регресії саме V251. Фактичний TestNG статус FAIL збережений.
[An actual pre-V251 file must be available for the UI migration check] 

Expecting actual not to be null
```

- [Historical receipt availability](receipt-documents-final-03/001eb30e-950b-497c-aed3-6f63b926684f-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/7341c30f-f84b-4830-85af-0af6b9906749-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/145b6c00-4ccc-4e5d-8f6d-bed8f3d3980d-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/66834198-150b-4b71-89e8-edf3e23f1cc4-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/b73951de-cdcc-4759-901d-94004e04a2be-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/4dac35c4-78a3-44fe-8e7a-79481b88ae33-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/2bb38c69-166d-4d89-92f2-6df149ac4c9d-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/48cdb91c-258b-42a4-9f00-50c1eec18c1f-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/b5682e3e-bc6a-40c1-bf5e-7f742b5a848b-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/9854fdbe-167d-4d36-91a8-9e190de26dfe-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/18d186df-ddf9-4a7a-9cab-e1b3010e80f2-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/6f0db2e5-5208-4c64-90a9-6c0e692c38c9-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/34c53afe-d311-41aa-9dec-c2d2d2207e16-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/8ee60374-1c5e-4f95-ad75-1d96f5ffdd6a-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/a1a844e9-268e-45fc-9a18-f8ae77c24faf-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/1f963a15-fcbb-4d45-b9f0-e67dcad93f07-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/732660b8-1ab9-4f2d-9280-2fad543adefa-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/a636da52-0ae5-4718-a809-119009fc9f19-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/831b3858-f84c-4498-9097-c4ebf4f80d7d-attachment.md)
- [Historical receipt availability](receipt-documents-final-03/d8f599aa-ab20-442e-bc6c-a4c9b413ce1b-attachment.md)
- [TC-REL-DOCS-UI-010 - failure](receipt-documents-final-03/bfb5ad5d-897c-42da-a000-67ade254a4e9-attachment.png)
- [Historical receipt candidates](receipt-documents-final-03/6ac39432-0d5d-41e0-ba78-9b68b27d532b-attachment.md)

## Cleanup та конфігурації

befores / prepareDocuments: **passed**

- [Owned receipt IDs](receipt-documents-final-03/f8b54bf1-e2c1-474b-ab7c-22a7f083b5e4-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-final-03/3db42eb5-592d-4485-9f09-4e61783cc7a9-attachment.md)

befores / baseTestClassSetup: **passed**

- [Owned receipt IDs](receipt-documents-final-03/0c0fee0c-1671-470f-975d-cc552f834fed-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-final-03/b328e4e3-a49e-41f2-b427-49f68b9b416a-attachment.md)

```json
{
  "testng": {
    "ignored": "0",
    "total": "5",
    "passed": "4",
    "failed": "1",
    "skipped": "0"
  },
  "counts": {
    "PASS": 4,
    "FAIL": 1
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-REL-DOCS-UI-009",
      "name": "[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-009 — edit replacement ready](receipt-documents-final-03/e170ec97-be7e-430f-9954-3c5f99527d13-attachment.png)",
        "[TC-REL-DOCS-UI-009 - final state](receipt-documents-final-03/2c0cb6f5-05ea-4073-80a1-871f2bbbec70-attachment.png)",
        "[Receipt save result](receipt-documents-final-03/87ac32f7-aecb-4c02-9986-44bcebb9f15e-attachment.md)",
        "[Receipt save result](receipt-documents-final-03/9bfa1792-9971-4783-ad9a-c0803eeafeaa-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-008",
      "name": "[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-008 — documents popup](receipt-documents-final-03/20138740-fb91-43ce-a45a-527dfcb897d4-attachment.png)",
        "[TC-REL-DOCS-UI-008 - final state](receipt-documents-final-03/816a0a56-27f5-40ff-a4e6-96765add6ce4-attachment.png)",
        "[Receipt save result](receipt-documents-final-03/1c3d1b2b-e492-485b-b130-105b1f664a3f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-005",
      "name": "[TC-REL-DOCS-UI-005] overflowBlocksUntilRemoved",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-005 — 51 MB overflow](receipt-documents-final-03/81bc97ce-b62c-4b83-bd50-7ade6de46cb2-attachment.png)",
        "[TC-REL-DOCS-UI-005 - final state](receipt-documents-final-03/deeff374-68ea-4c69-93a2-42012930191f-attachment.png)",
        "[Receipt save result](receipt-documents-final-03/59756ad4-b220-44be-96fb-2c95b9434084-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-010",
      "name": "[TC-REL-DOCS-UI-010] actualPreMigrationReceiptDownloads",
      "status": "FAIL",
      "error": "DATA AVAILABILITY / BLOCKED: усі 20 відібраних незмінених історичних файлів (created/updated до V251, size NULL) повернули 404; доступність фізичних об’єктів до міграції невідома. Причина не встановлена; це не доказ регресії саме V251. Фактичний TestNG статус FAIL збережений.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
      "trace": "java.lang.AssertionError: [An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.actualPreMigrationReceiptDownloads(ReceiptDocumentsUiTest.java:141)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[Historical receipt availability](receipt-documents-final-03/001eb30e-950b-497c-aed3-6f63b926684f-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/7341c30f-f84b-4830-85af-0af6b9906749-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/145b6c00-4ccc-4e5d-8f6d-bed8f3d3980d-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/66834198-150b-4b71-89e8-edf3e23f1cc4-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/b73951de-cdcc-4759-901d-94004e04a2be-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/4dac35c4-78a3-44fe-8e7a-79481b88ae33-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/2bb38c69-166d-4d89-92f2-6df149ac4c9d-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/48cdb91c-258b-42a4-9f00-50c1eec18c1f-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/b5682e3e-bc6a-40c1-bf5e-7f742b5a848b-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/9854fdbe-167d-4d36-91a8-9e190de26dfe-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/18d186df-ddf9-4a7a-9cab-e1b3010e80f2-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/6f0db2e5-5208-4c64-90a9-6c0e692c38c9-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/34c53afe-d311-41aa-9dec-c2d2d2207e16-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/8ee60374-1c5e-4f95-ad75-1d96f5ffdd6a-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/a1a844e9-268e-45fc-9a18-f8ae77c24faf-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/1f963a15-fcbb-4d45-b9f0-e67dcad93f07-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/732660b8-1ab9-4f2d-9280-2fad543adefa-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/a636da52-0ae5-4718-a809-119009fc9f19-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/831b3858-f84c-4498-9097-c4ebf4f80d7d-attachment.md)",
        "[Historical receipt availability](receipt-documents-final-03/d8f599aa-ab20-442e-bc6c-a4c9b413ce1b-attachment.md)",
        "[TC-REL-DOCS-UI-010 - failure](receipt-documents-final-03/bfb5ad5d-897c-42da-a000-67ade254a4e9-attachment.png)",
        "[Historical receipt candidates](receipt-documents-final-03/6ac39432-0d5d-41e0-ba78-9b68b27d532b-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-009",
      "name": "[TC-REL-DOCS-API-009] concurrentEditsPreserveTotalBytes",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-final-03/4e3b9c93-ec18-4021-84f5-736bf89a0a50-attachment.md)",
        "[Receipt save result](receipt-documents-final-03/942a81a4-ec80-4e2f-87dd-3ff856362caf-attachment.md)",
        "[Receipt document race](receipt-documents-final-03/e70e060b-0dd7-411d-8ada-bd3dabc74076-attachment.md)",
        "[Persisted race files](receipt-documents-final-03/01c2134e-4982-47b1-bf17-74b0132493d4-attachment.md)",
        "[Receipt save result](receipt-documents-final-03/9c8777d8-9e6f-494a-b63a-17eb12765443-attachment.md)"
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
        "[Owned receipt IDs](receipt-documents-final-03/f8b54bf1-e2c1-474b-ab7c-22a7f083b5e4-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-final-03/3db42eb5-592d-4485-9f09-4e61783cc7a9-attachment.md)"
      ]
    },
    {
      "phase": "befores",
      "name": "baseTestClassSetup",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-final-03/0c0fee0c-1671-470f-975d-cc552f834fed-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-final-03/b328e4e3-a49e-41f2-b427-49f68b9b416a-attachment.md)"
      ]
    }
  ]
}
```

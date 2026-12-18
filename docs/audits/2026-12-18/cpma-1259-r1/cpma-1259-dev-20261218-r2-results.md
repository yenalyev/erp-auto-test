# Фактичні результати TestNG та cleanup

```json
{
  "runId": "cpma-1259-dev-20261218-r2",
  "counts": {
    "PASS": 2,
    "FAIL": 1
  },
  "testngTotals": {
    "ignored": "0",
    "total": "3",
    "passed": "2",
    "failed": "1",
    "skipped": "0"
  },
  "results": [
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
      "status": "PASS",
      "durationMs": 26507,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-006",
      "evidence": [
        {
          "name": "STORAGE_PUT_UPDATE",
          "path": "cpma-1259-dev-20261218-r2/c3372ee8-5843-4c60-a1e7-092e1421c54e-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 — filtered own receipt before opening",
          "path": "cpma-1259-dev-20261218-r2/bcae44fb-0b0b-4dae-bc21-728d5a363cb3-attachment.png"
        },
        {
          "name": "Control receipt details response",
          "path": "cpma-1259-dev-20261218-r2/4024e23e-202b-4e87-a91e-03422918e2c9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/8ba80ae4-e917-436d-85c8-3a367aa9db9d-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 — loaded duplicate preview from control entry",
          "path": "cpma-1259-dev-20261218-r2/6d6b77bc-0c60-40a4-a400-52d3da93614d-attachment.png"
        },
        {
          "name": "TC-SIF-UI-006 — receipt documents popup",
          "path": "cpma-1259-dev-20261218-r2/55d27748-00cf-4666-8ffe-5abb754cb269-attachment.png"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r2/2108521b-305f-40c8-bb08-c2b06b6aae61-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 - final state",
          "path": "cpma-1259-dev-20261218-r2/30832b38-8020-44ab-8810-2d0d8d863eec-attachment.png"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r2/c5ae5c2e-6c24-431b-98fe-daaca1f8897c-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r2/d55a28be-5220-4d03-b926-37260653b217-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/d3d44a7a-b850-4afd-b0b9-9855033307e1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r2/1b19cc93-89ff-4d0c-af4d-f6a34387d2bc-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/4cbcc16b-dc65-4f97-a7d8-0800f7f6e82e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r2/bfe99994-809c-4777-ae7f-14e21187ccd5-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/a67b6c94-fe2b-4620-b71c-ecfd9858fe84-attachment.md"
        },
        {
          "name": "Cleanup resource 18908",
          "path": "cpma-1259-dev-20261218-r2/8f651637-a05f-48f5-8be1-522a304ceecf-attachment.md"
        },
        {
          "name": "Cleanup resource 18909",
          "path": "cpma-1259-dev-20261218-r2/c0057869-22fa-4e0e-9bc0-4fb6703050b2-attachment.md"
        },
        {
          "name": "Cleanup storage 19399",
          "path": "cpma-1259-dev-20261218-r2/1892f19e-bf5e-46f1-9054-34ec64260858-attachment.md"
        },
        {
          "name": "Cleanup storage 19400",
          "path": "cpma-1259-dev-20261218-r2/5b373b8d-6e30-4fc8-b52b-46537e101757-attachment.md"
        },
        {
          "name": "Cleanup storage 19401",
          "path": "cpma-1259-dev-20261218-r2/48055bf8-73d6-428b-80c1-da1d67b0d1a1-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
      "status": "FAIL",
      "durationMs": 12381,
      "errorMessage": "Error {\n  message='Error: Not an input element\n  name='Error\n  stack='Error: Error: Not an input element\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\javascript.js:229:12)\n    at async Frame._expectInternal (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1344:9)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1271:18\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\progress.js:79:22)\n    at async Frame._expectImpl (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1270:31)\n    at async Frame.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1241:20)\n    at async FrameDispatcher.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\dispatchers\\frameDispatcher.js:281:20)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n}\nCall log:\n-   - Locator.expect with timeout 5000ms\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-invoice-date\\\"]\")",
      "errorTrace": "com.microsoft.playwright.PlaywrightException: Error {\n  message='Error: Not an input element\n  name='Error\n  stack='Error: Error: Not an input element\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\javascript.js:229:12)\n    at async Frame._expectInternal (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1344:9)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1271:18\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\progress.js:79:22)\n    at async Frame._expectImpl (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1270:31)\n    at async Frame.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1241:20)\n    at async FrameDispatcher.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\dispatchers\\frameDispatcher.js:281:20)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n}\nCall log:\n-   - Locator.expect with timeout 5000ms\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-invoice-date\\\"]\")\n\nat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:56)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\nat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\nat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\nat com.microsoft.playwright.impl.LocatorImpl.expectImpl(LocatorImpl.java:671)\nat com.microsoft.playwright.impl.LocatorImpl.lambda$expect$9(LocatorImpl.java:657)\nat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\nat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\nat com.microsoft.playwright.impl.LocatorImpl.expect(LocatorImpl.java:657)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:61)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.hasValue(LocatorAssertionsImpl.java:321)\nat com.microsoft.playwright.assertions.LocatorAssertions.hasValue(LocatorAssertions.java:2187)\nat com.erp.tests.ui.SupplierInvoiceFlowUiTest.equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation(SupplierInvoiceFlowUiTest.java:468)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\nat java.base/java.lang.reflect.Method.invoke(Method.java:565)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: com.microsoft.playwright.impl.DriverException: Error {\n  message='Error: Not an input element\n  name='Error\n  stack='Error: Error: Not an input element\n    at CRExecutionContext.evaluateWithArguments (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\chromium\\crExecutionContext.js:79:33)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n    at async evaluateExpression (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\javascript.js:229:12)\n    at async Frame._expectInternal (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1344:9)\n    at async C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1271:18\n    at async ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\progress.js:79:22)\n    at async Frame._expectImpl (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1270:31)\n    at async Frame.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\frames.js:1241:20)\n    at async FrameDispatcher.expect (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\server\\dispatchers\\frameDispatcher.js:281:20)\n    at async LongStandingScope._race (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-18330798484476106462\\package\\lib\\utils\\manualPromise.js:96:14)\n}\nCall log:\n-   - Locator.expect with timeout 5000ms\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-invoice-date\\\"]\")\n\nat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:259)\nat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\nat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\n... 43 more",
      "testCaseId": "TC-SIF-UI-004",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r2/f5f6ed2a-c412-4df2-b6e1-1743a513f4c6-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r2/a5bbcb46-d1cf-4cdd-af88-f83faa99e088-attachment.md"
        },
        {
          "name": "TC-SIF-UI-004 - failure",
          "path": "cpma-1259-dev-20261218-r2/242fe6c2-b5c4-4fc7-a9de-f07ee224256b-attachment.png"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r2/e252d669-4ced-46cb-b104-781b4ee736da-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r2/d192cc2a-ac61-4f31-8580-c642997f5be2-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r2/d577a8c3-3625-400e-9f03-3e2454a1fe5c-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r2/bff5cf23-5a29-4b8d-8795-b7c0158942b8-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r2/ae3f898e-362d-4a91-a655-de61bcf91b75-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r2/87ea095e-4697-451a-a6af-270530d36429-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r2/b56bf1f2-c177-47e2-b4ff-df8640da8422-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/0fd2d3f7-8c9a-45de-bddf-d3d673f1e495-attachment.md"
        },
        {
          "name": "Cleanup resource 18910",
          "path": "cpma-1259-dev-20261218-r2/0cd9dddf-9868-40e6-8adc-a63047aebc85-attachment.md"
        },
        {
          "name": "Cleanup resource 18911",
          "path": "cpma-1259-dev-20261218-r2/5032c28d-d26e-4d8f-8fe3-7d1fccb6c8d1-attachment.md"
        },
        {
          "name": "Cleanup storage 19403",
          "path": "cpma-1259-dev-20261218-r2/12b7e983-7748-478e-bed8-929eeedbdc3c-attachment.md"
        },
        {
          "name": "Cleanup storage 19404",
          "path": "cpma-1259-dev-20261218-r2/1d5658cb-6198-4da8-9eb2-dfc30c5f1506-attachment.md"
        },
        {
          "name": "Cleanup storage 19405",
          "path": "cpma-1259-dev-20261218-r2/bb9fb0fd-227c-4be3-9623-2becb8a97f5d-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#excelPreviewAndReceiveSaveInvoiceTogether",
      "status": "PASS",
      "durationMs": 17665,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-002",
      "evidence": [
        {
          "name": "TC-SIF-UI-002 — Excel preview",
          "path": "cpma-1259-dev-20261218-r2/29b9bcb8-76aa-4d22-8a39-9844628ca7e6-attachment.png"
        },
        {
          "name": "TC-SIF-UI-002 — imported invoice in receive form",
          "path": "cpma-1259-dev-20261218-r2/f768912e-2128-472a-b708-01d92a3d1861-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/03a06635-3716-46ba-8f27-0383b82b1f69-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r2/4b110177-3089-4420-be55-5376c84ee289-attachment.md"
        },
        {
          "name": "TC-SIF-UI-002 - final state",
          "path": "cpma-1259-dev-20261218-r2/3745e0bf-cd04-4e53-9eec-089f0b5a26af-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/1a2f3647-1ae7-45cb-ae2f-8501229d3f0b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r2/88a63855-a5d2-4a43-ae94-f4e9650a4062-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r2/4de0cb97-7fc3-48f9-ba46-d2c222a25245-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r2/584ab858-d9bb-468c-a413-9fed0ba9c9d2-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r2/1beddb5b-a975-40f0-958a-673ff9a9a574-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/f6032d38-7b80-4fb0-80a4-9bb19c9ce4c8-attachment.md"
        },
        {
          "name": "Cleanup resource 18912",
          "path": "cpma-1259-dev-20261218-r2/9e1de2da-d2c1-4994-917b-fd5b993d3b93-attachment.md"
        },
        {
          "name": "Cleanup resource 18913",
          "path": "cpma-1259-dev-20261218-r2/6a3fa73e-a3cf-40b1-8487-767d346b0239-attachment.md"
        },
        {
          "name": "Cleanup storage 19407",
          "path": "cpma-1259-dev-20261218-r2/dd9c42f4-3955-433b-9130-31ec25618021-attachment.md"
        },
        {
          "name": "Cleanup storage 19408",
          "path": "cpma-1259-dev-20261218-r2/e8c07435-0037-435a-addc-e2f312edb2ae-attachment.md"
        },
        {
          "name": "Cleanup storage 19409",
          "path": "cpma-1259-dev-20261218-r2/52d672c3-a339-4f1e-ad1a-58cb15113894-attachment.md"
        }
      ]
    }
  ],
  "selectedTestCaseIds": [
    "TC-SIF-UI-002",
    "TC-SIF-UI-004",
    "TC-SIF-UI-006"
  ],
  "missing": [],
  "configurationFailures": [],
  "cleanup": [
    {
      "testCaseIds": [
        "TC-SIF-UI-004"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/0fd2d3f7-8c9a-45de-bddf-d3d673f1e495-attachment.md"
        },
        {
          "name": "Cleanup resource 18910",
          "path": "cpma-1259-dev-20261218-r2/0cd9dddf-9868-40e6-8adc-a63047aebc85-attachment.md"
        },
        {
          "name": "Cleanup resource 18911",
          "path": "cpma-1259-dev-20261218-r2/5032c28d-d26e-4d8f-8fe3-7d1fccb6c8d1-attachment.md"
        },
        {
          "name": "Cleanup storage 19403",
          "path": "cpma-1259-dev-20261218-r2/12b7e983-7748-478e-bed8-929eeedbdc3c-attachment.md"
        },
        {
          "name": "Cleanup storage 19404",
          "path": "cpma-1259-dev-20261218-r2/1d5658cb-6198-4da8-9eb2-dfc30c5f1506-attachment.md"
        },
        {
          "name": "Cleanup storage 19405",
          "path": "cpma-1259-dev-20261218-r2/bb9fb0fd-227c-4be3-9623-2becb8a97f5d-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-006"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/a67b6c94-fe2b-4620-b71c-ecfd9858fe84-attachment.md"
        },
        {
          "name": "Cleanup resource 18908",
          "path": "cpma-1259-dev-20261218-r2/8f651637-a05f-48f5-8be1-522a304ceecf-attachment.md"
        },
        {
          "name": "Cleanup resource 18909",
          "path": "cpma-1259-dev-20261218-r2/c0057869-22fa-4e0e-9bc0-4fb6703050b2-attachment.md"
        },
        {
          "name": "Cleanup storage 19399",
          "path": "cpma-1259-dev-20261218-r2/1892f19e-bf5e-46f1-9054-34ec64260858-attachment.md"
        },
        {
          "name": "Cleanup storage 19400",
          "path": "cpma-1259-dev-20261218-r2/5b373b8d-6e30-4fc8-b52b-46537e101757-attachment.md"
        },
        {
          "name": "Cleanup storage 19401",
          "path": "cpma-1259-dev-20261218-r2/48055bf8-73d6-428b-80c1-da1d67b0d1a1-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-002"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r2/f6032d38-7b80-4fb0-80a4-9bb19c9ce4c8-attachment.md"
        },
        {
          "name": "Cleanup resource 18912",
          "path": "cpma-1259-dev-20261218-r2/9e1de2da-d2c1-4994-917b-fd5b993d3b93-attachment.md"
        },
        {
          "name": "Cleanup resource 18913",
          "path": "cpma-1259-dev-20261218-r2/6a3fa73e-a3cf-40b1-8487-767d346b0239-attachment.md"
        },
        {
          "name": "Cleanup storage 19407",
          "path": "cpma-1259-dev-20261218-r2/dd9c42f4-3955-433b-9130-31ec25618021-attachment.md"
        },
        {
          "name": "Cleanup storage 19408",
          "path": "cpma-1259-dev-20261218-r2/e8c07435-0037-435a-addc-e2f312edb2ae-attachment.md"
        },
        {
          "name": "Cleanup storage 19409",
          "path": "cpma-1259-dev-20261218-r2/52d672c3-a339-4f1e-ad1a-58cb15113894-attachment.md"
        }
      ]
    }
  ]
}
```

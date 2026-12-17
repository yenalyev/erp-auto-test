# supplier-invoice-flow-adjacent-dev-20261208-r1 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '15', 'passed': '10', 'failed': '0', 'skipped': '5'}`. Allure test counts: `{'PASS': 10, 'SKIPPED': 5}`. Configuration failures: 6.

## TC-REL-IP-API-006 — PASS

[TC-REL-IP-API-006] emptyWorkbookIsRejected



## TC-REL-IP-API-009 — PASS

[TC-REL-IP-API-009] unknownTemplateReturnsUnrecognizedRows



## TC-REL-IP-API-001 — PASS

[TC-REL-IP-API-001] xlsxPreservesInvoiceValues



## TC-REL-IP-API-005 — PASS

[TC-REL-IP-API-005] brokenWorkbookIsRejected



## TC-REL-IP-UI-001 — SKIPPED

[TC-REL-IP-UI-001] uploadPreviewAndCancel

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-REL-IP-UI-003 — SKIPPED

[TC-REL-IP-UI-003] invalidUploadDoesNotCallParser

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-REL-IP-API-007 — PASS

[TC-REL-IP-API-007] recipientPermissionIsEnforced



## TC-REL-IP-UI-004 — SKIPPED

[TC-REL-IP-UI-004] rememberedMappingAndReceiptPersist

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-REL-IP-API-002 — PASS

[TC-REL-IP-API-002] xlsPreservesInvoiceValues



## TC-REL-IP-API-004 — PASS

[TC-REL-IP-API-004] unsupportedFileIsRejected



## TC-REL-IP-UI-005 — SKIPPED

[TC-REL-IP-UI-005] unknownTemplateHasNoApplicableRows

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-REL-IP-API-003 — PASS

[TC-REL-IP-API-003] partialRowsRemainAvailable



## TC-REL-IP-UI-002 — SKIPPED

[TC-REL-IP-UI-002] resolveRowsAndApplyToForm

```
Cannot invoke "com.microsoft.playwright.BrowserContext.newPage()" because "this.browserContext" is null
```



## TC-REL-IP-API-008 — PASS

[TC-REL-IP-API-008] accountingAliasOverridesNameSuggestions



## TC-REL-IP-API-010 — PASS

[TC-REL-IP-API-010] concurrentAccountingMappingsStayUnique



## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "15",
    "passed": "10",
    "failed": "0",
    "skipped": "5"
  },
  "counts": {
    "PASS": 10,
    "SKIPPED": 5
  },
  "configurationFailures": [
    {
      "name": "baseTestClassSetup",
      "status": "FAIL",
      "error": "com/erp/tests/ui/BrowserTimezone"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    },
    {
      "name": "testSetup",
      "status": "FAIL",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null"
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-REL-IP-API-006",
      "name": "[TC-REL-IP-API-006] emptyWorkbookIsRejected",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15507 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17614 на складі 15507",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17615 на складі 15507",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17614 на складі 15508",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17615 на складі 15508",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-009",
      "name": "[TC-REL-IP-API-009] unknownTemplateReturnsUnrecognizedRows",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice unknown.xlsx for recipient 15521 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17622 на складі 15521",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17623 на складі 15521",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17622 на складі 15522",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17623 на складі 15522",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-001",
      "name": "[TC-REL-IP-API-001] xlsxPreservesInvoiceValues",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15530 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17628 на складі 15530",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17629 на складі 15530",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17628 на складі 15531",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17629 на складі 15531",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-005",
      "name": "[TC-REL-IP-API-005] brokenWorkbookIsRejected",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15494 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17606 на складі 15494",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17607 на складі 15494",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17606 на складі 15495",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17607 на складі 15495",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-UI-001",
      "name": "[TC-REL-IP-UI-001] uploadPreviewAndCancel",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "trace": "java.lang.NullPointerException: Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null\r\n\tat com.erp.tests.ui.BaseUITest.testSetup(BaseUITest.java:95)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-UI-003",
      "name": "[TC-REL-IP-UI-003] invalidUploadDoesNotCallParser",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "trace": "java.lang.NullPointerException: Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null\r\n\tat com.erp.tests.ui.BaseUITest.testSetup(BaseUITest.java:95)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-007",
      "name": "[TC-REL-IP-API-007] recipientPermissionIsEnforced",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create isolated location head with rights only to the recipient",
          "status": "passed"
        },
        {
          "name": "FIXTURE: створити актора BUSINESS_UNIT_OWNER на тестових локаціях",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/users [CREATE] → OneTimeUserCredentialsResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/{id} [default] → UserModelResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure access grants for user 368996fd-2696-4b20-b4fd-5f3ad7e1c713",
          "status": "passed"
        },
        {
          "name": "Ensure kind-filtered access grants for user 368996fd-2696-4b20-b4fd-5f3ad7e1c713",
          "status": "passed"
        },
        {
          "name": "Get access roles",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/access/roles [default] → List<AccessRoleResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Get canonical permission catalog",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/access/catalog [default] → List<AccessPermissionResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Get access grants for user 368996fd-2696-4b20-b4fd-5f3ad7e1c713",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/access/users/{id}/grants [default] → List<AccessGrantResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/access/users/{id}/grants [GRANT_ACCESS] → List<AccessGrantResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Get access grants for user 368996fd-2696-4b20-b4fd-5f3ad7e1c713",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/access/users/{id}/grants [default] → List<AccessGrantResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: GET /users/me роллю DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15518 as DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15519 as DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17620 на складі 15518",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17621 на складі 15518",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17620 на складі 15519",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17621 на складі 15519",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-UI-004",
      "name": "[TC-REL-IP-UI-004] rememberedMappingAndReceiptPersist",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "trace": "java.lang.NullPointerException: Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null\r\n\tat com.erp.tests.ui.BaseUITest.testSetup(BaseUITest.java:95)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-002",
      "name": "[TC-REL-IP-API-002] xlsPreservesInvoiceValues",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xls for recipient 15527 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17626 на складі 15527",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17627 на складі 15527",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17626 на складі 15528",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17627 на складі 15528",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-004",
      "name": "[TC-REL-IP-API-004] unsupportedFileIsRejected",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.pdf for recipient 15524 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17624 на складі 15524",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17625 на складі 15524",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17624 на складі 15525",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17625 на складі 15525",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-UI-005",
      "name": "[TC-REL-IP-UI-005] unknownTemplateHasNoApplicableRows",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "trace": "java.lang.NullPointerException: Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null\r\n\tat com.erp.tests.ui.BaseUITest.testSetup(BaseUITest.java:95)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-003",
      "name": "[TC-REL-IP-API-003] partialRowsRemainAvailable",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15514 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17618 на складі 15514",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17619 на складі 15514",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17618 на складі 15515",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17619 на складі 15515",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-UI-002",
      "name": "[TC-REL-IP-UI-002] resolveRowsAndApplyToForm",
      "status": "SKIPPED",
      "error": "Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null",
      "trace": "java.lang.NullPointerException: Cannot invoke \"com.microsoft.playwright.BrowserContext.newPage()\" because \"this.browserContext\" is null\r\n\tat com.erp.tests.ui.BaseUITest.testSetup(BaseUITest.java:95)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-008",
      "name": "[TC-REL-IP-API-008] accountingAliasOverridesNameSuggestions",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15483 as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET readback: parse/cancel не створює переміщень і не змінює ресурси чи залишки",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17601",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Звірити каталог після збереження бухгалтерських відповідностей",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15483 as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15483",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17600 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17601 на складі 15484",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-REL-IP-API-010",
      "name": "[TC-REL-IP-API-010] concurrentAccountingMappingsStayUnique",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Прогріти обидва клієнти до barrier та перевірити порожній спільний snapshot",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Конкурентні POST зі спільного snapshot IP8aedc201910d-same",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17610",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17611",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Повторити той самий snapshot після збереження: той самий ID і жодних змін запису",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17610",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Конкурентні POST зі спільного snapshot IP8aedc201910d-shared",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources/reconciliations [CREATE] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17610",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17611",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Звірити каталог після збереження бухгалтерських відповідностей",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17610 на складі 15501",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17611 на складі 15501",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17610 на складі 15502",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17611 на складі 15502",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": []
    }
  ]
}
```

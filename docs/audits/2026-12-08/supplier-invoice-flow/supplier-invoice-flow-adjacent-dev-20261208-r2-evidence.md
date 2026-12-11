# supplier-invoice-flow-adjacent-dev-20261208-r2 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '15', 'passed': '11', 'failed': '1', 'skipped': '3'}`. Allure test counts: `{'PASS': 11, 'FAIL': 1, 'SKIPPED': 3}`. Configuration failures: 1.

## TC-REL-IP-API-008 — PASS

[TC-REL-IP-API-008] accountingAliasOverridesNameSuggestions



## TC-REL-IP-API-002 — PASS

[TC-REL-IP-API-002] xlsPreservesInvoiceValues



## TC-REL-IP-API-007 — PASS

[TC-REL-IP-API-007] recipientPermissionIsEnforced



## TC-REL-IP-UI-004 — FAIL

[TC-REL-IP-UI-004] rememberedMappingAndReceiptPersist

```

expected: true
 but was: false
```

- [TC-REL-IP-UI-004 — manual candidate and remember](supplier-invoice-flow-adjacent-dev-20261208-r2/3b237e73-5c4b-41dc-849c-8c2a016e02f9-attachment.png)
- [TC-REL-IP-UI-004 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/e37fb860-0bd4-49f4-999e-f71bdbc12e6e-attachment.png)

## TC-REL-IP-API-001 — PASS

[TC-REL-IP-API-001] xlsxPreservesInvoiceValues



## TC-REL-IP-API-006 — PASS

[TC-REL-IP-API-006] emptyWorkbookIsRejected



## TC-REL-IP-API-010 — PASS

[TC-REL-IP-API-010] concurrentAccountingMappingsStayUnique



## TC-REL-IP-UI-001 — SKIPPED

[TC-REL-IP-UI-001] uploadPreviewAndCancel

```
Invoice import cleanup failed
```

- [TC-REL-IP-UI-001 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/bdee93a6-41b6-4282-947c-69e5ef7b5f7a-attachment.png)

## TC-REL-IP-UI-002 — SKIPPED

[TC-REL-IP-UI-002] resolveRowsAndApplyToForm

```
Invoice import cleanup failed
```

- [TC-REL-IP-UI-002 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/1cc3dc3f-fa5c-416e-adf3-c1a9b7146113-attachment.png)

## TC-REL-IP-API-009 — PASS

[TC-REL-IP-API-009] unknownTemplateReturnsUnrecognizedRows



## TC-REL-IP-API-005 — PASS

[TC-REL-IP-API-005] brokenWorkbookIsRejected



## TC-REL-IP-UI-003 — PASS

[TC-REL-IP-UI-003] invalidUploadDoesNotCallParser

- [TC-REL-IP-UI-003 — invalid file rejected locally](supplier-invoice-flow-adjacent-dev-20261208-r2/e2ba719b-2eba-46cd-83c6-1a21098ffe24-attachment.png)
- [TC-REL-IP-UI-003 - final state](supplier-invoice-flow-adjacent-dev-20261208-r2/b7f8397a-7272-479d-9075-5a64dee77e37-attachment.png)

## TC-REL-IP-UI-005 — SKIPPED

[TC-REL-IP-UI-005] unknownTemplateHasNoApplicableRows

```
Invoice import cleanup failed
```

- [TC-REL-IP-UI-005 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/91c52035-fe4e-4d7f-b8e6-79b1d5a4884f-attachment.png)

## TC-REL-IP-API-003 — PASS

[TC-REL-IP-API-003] partialRowsRemainAvailable



## TC-REL-IP-API-004 — PASS

[TC-REL-IP-API-004] unsupportedFileIsRejected



## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "15",
    "passed": "11",
    "failed": "1",
    "skipped": "3"
  },
  "counts": {
    "PASS": 11,
    "FAIL": 1,
    "SKIPPED": 3
  },
  "configurationFailures": [
    {
      "name": "cleanupImport",
      "status": "FAIL",
      "error": "Invoice import cleanup failed"
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-REL-IP-API-008",
      "name": "[TC-REL-IP-API-008] accountingAliasOverridesNameSuggestions",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15545 as ADMIN",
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
          "name": "API: Залишок ресурсу 17636 на складі 15545",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15545",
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
          "name": "API: Залишок ресурсу 17636 на складі 15546",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15546",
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
          "name": "GET ACCOUNTING mappings ресурсу 17637",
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
          "name": "API: Залишок ресурсу 17636 на складі 15545",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15545",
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
          "name": "API: Залишок ресурсу 17636 на складі 15546",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15546",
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
          "name": "API: parse invoice invoice.xlsx for recipient 15545 as ADMIN",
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
          "name": "API: Залишок ресурсу 17636 на складі 15545",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15545",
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
          "name": "API: Залишок ресурсу 17636 на складі 15546",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17637 на складі 15546",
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
      "testCaseId": "TC-REL-IP-API-002",
      "name": "[TC-REL-IP-API-002] xlsPreservesInvoiceValues",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xls for recipient 15596 as ADMIN",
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
          "name": "API: Залишок ресурсу 17666 на складі 15596",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17667 на складі 15596",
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
          "name": "API: Залишок ресурсу 17666 на складі 15597",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17667 на складі 15597",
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
          "name": "Ensure access grants for user 60c65940-99fe-4416-85f1-b6698437f155",
          "status": "passed"
        },
        {
          "name": "Ensure kind-filtered access grants for user 60c65940-99fe-4416-85f1-b6698437f155",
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
          "name": "Get access grants for user 60c65940-99fe-4416-85f1-b6698437f155",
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
          "name": "Get access grants for user 60c65940-99fe-4416-85f1-b6698437f155",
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
          "name": "API: parse invoice invoice.xlsx for recipient 15576 as DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15577 as DYNAMIC_LOCATION_OWNER",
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
          "name": "API: Залишок ресурсу 17654 на складі 15576",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17655 на складі 15576",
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
          "name": "API: Залишок ресурсу 17654 на складі 15577",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17655 на складі 15577",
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
      "status": "FAIL",
      "error": "\r\nexpected: true\r\n but was: false",
      "trace": "org.opentest4j.AssertionFailedError: \r\nexpected: true\r\n but was: false\r\n\tat com.erp.tests.ui.InvoiceImportUiTest.rememberedMappingAndReceiptPersist(InvoiceImportUiTest.java:144)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Arrange: власні parent/recipient/control локації та два ресурси",
          "status": "passed"
        },
        {
          "name": "API: створити ізольовану батьківську локацію «invoice-import-parent»",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити дочірню локацію parentId=15616, prefix=invoice-import-recipient",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити EXTERNAL дочірню локацію parentId=15616, prefix=invoice-import-control",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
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
          "name": "API: Залишок ресурсу 17678 на складі 15617",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15617",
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
          "name": "API: Залишок ресурсу 17678 на складі 15618",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15618",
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
          "name": "UI: open real receive form and upload invoice via file input",
          "status": "passed"
        },
        {
          "name": "UI: select own source in the import dialog",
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
          "name": "API: Залишок ресурсу 17678 на складі 15617",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15617",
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
          "name": "API: Залишок ресурсу 17678 на складі 15618",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15618",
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
          "name": "API: Залишок ресурсу 17678 на складі 15617",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15617",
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
          "name": "API: Залишок ресурсу 17678 на складі 15618",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15618",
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
          "name": "API: parse invoice invoice.xlsx for recipient 15617 as ADMIN",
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
          "name": "API: Залишок ресурсу 17678 на складі 15617",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15617",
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
          "name": "API: Залишок ресурсу 17678 на складі 15618",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17679 на складі 15618",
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
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-REL-IP-UI-004 — manual candidate and remember](supplier-invoice-flow-adjacent-dev-20261208-r2/3b237e73-5c4b-41dc-849c-8c2a016e02f9-attachment.png)",
        "[TC-REL-IP-UI-004 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/e37fb860-0bd4-49f4-999e-f71bdbc12e6e-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-IP-API-001",
      "name": "[TC-REL-IP-API-001] xlsxPreservesInvoiceValues",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15603 as ADMIN",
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
          "name": "API: Залишок ресурсу 17670 на складі 15603",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17671 на складі 15603",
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
          "name": "API: Залишок ресурсу 17670 на складі 15604",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17671 на складі 15604",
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
      "testCaseId": "TC-REL-IP-API-006",
      "name": "[TC-REL-IP-API-006] emptyWorkbookIsRejected",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15566 as ADMIN",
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
          "name": "API: Залишок ресурсу 17648 на складі 15566",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17649 на складі 15566",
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
          "name": "API: Залишок ресурсу 17648 на складі 15567",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17649 на складі 15567",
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
          "name": "Конкурентні POST зі спільного snapshot IP2df7529784a3-same",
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
          "name": "GET ACCOUNTING mappings ресурсу 17644",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17645",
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
          "name": "GET ACCOUNTING mappings ресурсу 17644",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Конкурентні POST зі спільного snapshot IP2df7529784a3-shared",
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
          "name": "GET ACCOUNTING mappings ресурсу 17644",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/reconciliations/{resourceId}?source={source} [default] → List<ResourceReconciliationResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET ACCOUNTING mappings ресурсу 17645",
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
          "name": "API: Залишок ресурсу 17644 на складі 15559",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17645 на складі 15559",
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
          "name": "API: Залишок ресурсу 17644 на складі 15560",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17645 на складі 15560",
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
      "error": "Invoice import cleanup failed",
      "trace": "java.lang.AssertionError: Invoice import cleanup failed\r\n\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:224)\r\n\tat com.erp.tests.ui.InvoiceImportUiTest.cleanupImport(InvoiceImportUiTest.java:28)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.runAfterConfigurations(TestInvoker.java:802)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:778)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$6(InvoiceImportFixture.java:203)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:202)\r\n\t\t... 36 more\r\n\tSuppressed: org.opentest4j.AssertionFailedError: \r\nexpected: 0.0\r\n but was: 1234.5\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertNoStockOrRelocations(InvoiceImportFixture.java:179)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:148)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:143)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:213)\r\n\t\t... 36 more\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$8(InvoiceImportFixture.java:215)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:214)\r\n\t\t... 36 more\r\n",
      "steps": [],
      "evidence": [
        "[TC-REL-IP-UI-001 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/bdee93a6-41b6-4282-947c-69e5ef7b5f7a-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-IP-UI-002",
      "name": "[TC-REL-IP-UI-002] resolveRowsAndApplyToForm",
      "status": "SKIPPED",
      "error": "Invoice import cleanup failed",
      "trace": "java.lang.AssertionError: Invoice import cleanup failed\r\n\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:224)\r\n\tat com.erp.tests.ui.InvoiceImportUiTest.cleanupImport(InvoiceImportUiTest.java:28)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.runAfterConfigurations(TestInvoker.java:802)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:778)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$6(InvoiceImportFixture.java:203)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:202)\r\n\t\t... 36 more\r\n\tSuppressed: org.opentest4j.AssertionFailedError: \r\nexpected: 0.0\r\n but was: 1234.5\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertNoStockOrRelocations(InvoiceImportFixture.java:179)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:148)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:143)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:213)\r\n\t\t... 36 more\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$8(InvoiceImportFixture.java:215)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:214)\r\n\t\t... 36 more\r\n",
      "steps": [],
      "evidence": [
        "[TC-REL-IP-UI-002 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/1cc3dc3f-fa5c-416e-adf3-c1a9b7146113-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-IP-API-009",
      "name": "[TC-REL-IP-API-009] unknownTemplateReturnsUnrecognizedRows",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice unknown.xlsx for recipient 15586 as ADMIN",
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
          "name": "API: Залишок ресурсу 17660 на складі 15586",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17661 на складі 15586",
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
          "name": "API: Залишок ресурсу 17660 на складі 15587",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17661 на складі 15587",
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
          "name": "API: parse invoice invoice.xlsx for recipient 15552 as ADMIN",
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
          "name": "API: Залишок ресурсу 17640 на складі 15552",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17641 на складі 15552",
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
          "name": "API: Залишок ресурсу 17640 на складі 15553",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17641 на складі 15553",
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
      "testCaseId": "TC-REL-IP-UI-003",
      "name": "[TC-REL-IP-UI-003] invalidUploadDoesNotCallParser",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Arrange: власні parent/recipient/control локації та два ресурси",
          "status": "passed"
        },
        {
          "name": "API: створити ізольовану батьківську локацію «invoice-import-parent»",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити дочірню локацію parentId=15606, prefix=invoice-import-recipient",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: створити EXTERNAL дочірню локацію parentId=15606, prefix=invoice-import-control",
          "status": "passed"
        },
        {
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Ensure realistic Measurement Units exist",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/measurement-unit [default] → List<MeasurementUnitResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Fetch Shared Resource Category",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/categories [default] → List<ResourceCategoryResponse> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/resources [CREATE] → ResourceResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/resources/{id} [default] → ResourceResponse as ADMIN",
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
          "name": "API: Залишок ресурсу 17672 на складі 15607",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17673 на складі 15607",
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
          "name": "API: Залишок ресурсу 17672 на складі 15608",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17673 на складі 15608",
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
          "name": "UI: open real receive form and upload invoice via file input",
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
          "name": "API: Залишок ресурсу 17672 на складі 15607",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17673 на складі 15607",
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
          "name": "API: Залишок ресурсу 17672 на складі 15608",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17673 на складі 15608",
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
      "evidence": [
        "[TC-REL-IP-UI-003 — invalid file rejected locally](supplier-invoice-flow-adjacent-dev-20261208-r2/e2ba719b-2eba-46cd-83c6-1a21098ffe24-attachment.png)",
        "[TC-REL-IP-UI-003 - final state](supplier-invoice-flow-adjacent-dev-20261208-r2/b7f8397a-7272-479d-9075-5a64dee77e37-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-IP-UI-005",
      "name": "[TC-REL-IP-UI-005] unknownTemplateHasNoApplicableRows",
      "status": "SKIPPED",
      "error": "Invoice import cleanup failed",
      "trace": "java.lang.AssertionError: Invoice import cleanup failed\r\n\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:224)\r\n\tat com.erp.tests.ui.InvoiceImportUiTest.cleanupImport(InvoiceImportUiTest.java:28)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.runAfterConfigurations(TestInvoker.java:802)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:778)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$6(InvoiceImportFixture.java:203)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:202)\r\n\t\t... 36 more\r\n\tSuppressed: org.opentest4j.AssertionFailedError: \r\nexpected: 0.0\r\n but was: 1234.5\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertNoStockOrRelocations(InvoiceImportFixture.java:179)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:148)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.assertUnchanged(InvoiceImportFixture.java:143)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:213)\r\n\t\t... 36 more\r\n\tSuppressed: java.lang.AssertionError: \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.lambda$cleanup$8(InvoiceImportFixture.java:215)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.attempt(InvoiceImportFixture.java:226)\r\n\t\tat com.erp.fixtures.InvoiceImportFixture.cleanup(InvoiceImportFixture.java:214)\r\n\t\t... 36 more\r\n",
      "steps": [],
      "evidence": [
        "[TC-REL-IP-UI-005 - failure](supplier-invoice-flow-adjacent-dev-20261208-r2/91c52035-fe4e-4d7f-b8e6-79b1d5a4884f-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-IP-API-003",
      "name": "[TC-REL-IP-API-003] partialRowsRemainAvailable",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "API: parse invoice invoice.xlsx for recipient 15572 as ADMIN",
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
          "name": "API: Залишок ресурсу 17652 на складі 15572",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17653 на складі 15572",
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
          "name": "API: Залишок ресурсу 17652 на складі 15573",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17653 на складі 15573",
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
          "name": "API: parse invoice invoice.pdf for recipient 15590 as ADMIN",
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
          "name": "API: Залишок ресурсу 17662 на складі 15590",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17663 на складі 15590",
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
          "name": "API: Залишок ресурсу 17662 на складі 15591",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17663 на складі 15591",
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

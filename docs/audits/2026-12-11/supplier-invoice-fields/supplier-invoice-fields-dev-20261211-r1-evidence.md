# supplier-invoice-fields-dev-20261211-r1 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '8', 'passed': '5', 'failed': '3', 'skipped': '0'}`. Allure test counts: `{'PASS': 5, 'FAIL': 3}`. Configuration failures: 0.

## TC-SIF-UI-011 — PASS

[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi

- [TC-SIF-UI-011 — optional fields left blank](supplier-invoice-fields-dev-20261211-r1/f0a9ece6-486d-4200-99b9-8e675fe8f891-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/bfefeb6a-2ba3-474e-92c9-ac42973e8e4f-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/a6c38f08-2037-49ca-b145-995efdb64c9d-attachment.md)
- [TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-fields-dev-20261211-r1/dd4b406b-4466-416e-8e2c-584b17aa8ab9-attachment.png)
- [TC-SIF-UI-011 - final state](supplier-invoice-fields-dev-20261211-r1/9464145a-3eae-4cf7-afbe-07e5fa3b2470-attachment.png)

## TC-SIF-UI-010 — FAIL

[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog

```
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Сума, грн").setExact(true))
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/fa8865e3-ecbc-4dec-8974-4c80e5e77813-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/fb1e119c-40de-400d-bc25-49401a13c914-attachment.md)
- [TC-SIF-UI-010 - failure](supplier-invoice-fields-dev-20261211-r1/e55ef558-0bbf-4639-8d18-54c1a21c3543-attachment.png)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/179f6c3e-2fda-4274-8025-0322c9172b82-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261211-r1/f4ba4f64-bf8c-4a90-b0bb-112d9993fb8e-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/78086329-2274-43ba-b629-5b282efde1ba-attachment.md)

## TC-SIF-API-016 — PASS

[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/801f9d0a-f89f-4879-a445-518e0631ce34-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/ea795a40-1de8-4930-a2cd-79f128b87e03-attachment.md)

## TC-SIF-API-017 — FAIL

[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated

```
[manually entered sum must persist independently of amount × price] 
expected: 99.99
 but was: 20.5
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/e244e826-6a86-46d2-9b74-99732b6078aa-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/36c0147c-6a79-4037-b9ea-5336e577cb4c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/54266fe4-1e6a-40e8-a471-b4a0943a578d-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/a3d455fb-4456-4ee3-be45-6f4e6891dad2-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/800bb778-c288-4a7b-a178-d47ffa86b1da-attachment.md)

## TC-SIF-API-018 — PASS

[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/4992f085-2fe9-46de-a14b-d99c137227ac-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/b077ee18-4974-4cb2-8af2-dab6d438699e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/b65301d9-1cb7-4d5a-b446-d5d2da489b43-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/56b738b0-8691-4f0e-8afd-75a679f388d6-attachment.md)
- [SUPPLIER_INVOICE_POSITIONS](supplier-invoice-fields-dev-20261211-r1/b7474385-19d6-4898-aa41-8648d5dfda44-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/eb5a51f9-e5c1-4462-8b0e-8868b3c2a04e-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r1/d6e251d7-fa31-487d-97d0-51b9a3f9529c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/9493871c-0374-469a-ac1a-e03a986f4897-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/9b572bf9-1dd0-40c1-b460-bddc92e78ec7-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261211-r1/b406a777-758f-4019-8c2a-73d333d60e86-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/f6b2a7cc-8678-4417-be61-f4dd07ffac2b-attachment.md)

## TC-SIF-API-020 — PASS

[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/c1facc16-a525-4228-93de-f104c9a495ed-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/29e63354-ead3-4125-bf46-4a82a6190b76-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/35af147d-d235-460d-a6fc-7a0622f96f57-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/28fa5f22-5671-4875-9817-d609995fadb5-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/d4c9132b-587a-41ba-8381-0d6dcd55c558-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/b1df5529-1833-4d08-85b6-9c7fb6773f1c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/c4d90212-ee6c-46fb-b841-9bb19eca33d9-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/c12ea47d-fb1f-4f7f-9150-9ec39256807d-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/d59b6683-cdb6-4f2a-b490-9bdf70642266-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/33bd3368-e1c5-4153-9614-4de6f779606d-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/2b82e564-8b0d-4dee-905e-3831bc9f2d24-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/94624c3e-a779-4517-9736-4dcc4b30b52a-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r1/031ea2b8-461f-4aef-8a0b-43b313038cb3-attachment.md)
- [Receive resource](supplier-invoice-fields-dev-20261211-r1/9d169876-c565-4c4a-9d86-6f717ad75426-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/aa6ecde1-4659-4f76-adc6-cb28d527280c-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/d34fca77-714f-4f41-8c83-5c4ea4276e44-attachment.md)

## TC-SIF-API-019 — PASS

[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid

- [SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/a6c0bba6-4e0b-4535-9541-068eb92de587-attachment.md)
- [Create invoice](supplier-invoice-fields-dev-20261211-r1/e0ca7815-ed0a-4145-a2e5-7634c8f4e27f-attachment.md)

## TC-SIF-UI-009 — FAIL

[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen

```
Locator expected to have count: 1
Received: 0

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-line-0-sum\"]").and(locator("input, textarea, [contenteditable='true']"))
    9 × locator resolved to 0 elements
      - unexpected value "0"
```

- [TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-fields-dev-20261211-r1/6c944237-61a2-4447-b9b6-2d5b0333baf2-attachment.png)
- [TC-SIF-UI-009 - failure](supplier-invoice-fields-dev-20261211-r1/8821574f-b984-4bf0-bcc5-a031e3eb8a2e-attachment.png)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "8",
    "passed": "5",
    "failed": "3",
    "skipped": "0"
  },
  "counts": {
    "PASS": 5,
    "FAIL": 3
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-011",
      "name": "[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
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
          "name": "API: створити дочірню локацію parentId=15968, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15968, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17877 на складі 15969",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17878 на складі 15969",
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
          "name": "API: Залишок ресурсу 17877 на складі 15970",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17878 на складі 15970",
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
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17877 на складі 15969",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17878 на складі 15969",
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
          "name": "API: Залишок ресурсу 17877 на складі 15970",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17878 на складі 15970",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17878 на складі 15969",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17877 на складі 15970",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-011 — optional fields left blank](supplier-invoice-fields-dev-20261211-r1/f0a9ece6-486d-4200-99b9-8e675fe8f891-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/bfefeb6a-2ba3-474e-92c9-ac42973e8e4f-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/a6c38f08-2037-49ca-b145-995efdb64c9d-attachment.md)",
        "[TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-fields-dev-20261211-r1/dd4b406b-4466-416e-8e2c-584b17aa8ab9-attachment.png)",
        "[TC-SIF-UI-011 - final state](supplier-invoice-fields-dev-20261211-r1/9464145a-3eae-4cf7-afbe-07e5fa3b2470-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-010",
      "name": "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "status": "FAIL",
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Сума, грн\").setExact(true))",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Сума, грн\").setExact(true))\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.documentFieldsRenderAndCanBeEditedThroughPositionsDialog(SupplierInvoiceFlowUiTest.java:63)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:565)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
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
          "name": "API: створити дочірню локацію parentId=15972, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15972, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17879 на складі 15973",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17880 на складі 15973",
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
          "name": "API: Залишок ресурсу 17879 на складі 15974",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17880 на складі 15974",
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
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/fa8865e3-ecbc-4dec-8974-4c80e5e77813-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/fb1e119c-40de-400d-bc25-49401a13c914-attachment.md)",
        "[TC-SIF-UI-010 - failure](supplier-invoice-fields-dev-20261211-r1/e55ef558-0bbf-4639-8d18-54c1a21c3543-attachment.png)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/179f6c3e-2fda-4274-8025-0322c9172b82-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261211-r1/f4ba4f64-bf8c-4a90-b0bb-112d9993fb8e-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/78086329-2274-43ba-b629-5b282efde1ba-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-016",
      "name": "[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17869 на складі 15953",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17870 на складі 15953",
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
          "name": "API: Залишок ресурсу 17869 на складі 15954",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17870 на складі 15954",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17870 на складі 15953",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17869 на складі 15954",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/801f9d0a-f89f-4879-a445-518e0631ce34-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/ea795a40-1de8-4930-a2cd-79f128b87e03-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-017",
      "name": "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated",
      "status": "FAIL",
      "error": "[manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5",
      "trace": "org.opentest4j.AssertionFailedError: [manually entered sum must persist independently of amount × price] \r\nexpected: 99.99\r\n but was: 20.5\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.manualSumIsPersistedInsteadOfRecalculated(SupplierInvoiceFlowApiTest.java:53)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:565)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17873 на складі 15961",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17874 на складі 15961",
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
          "name": "API: Залишок ресурсу 17873 на складі 15962",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17874 на складі 15962",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17874 на складі 15961",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17873 на складі 15962",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/e244e826-6a86-46d2-9b74-99732b6078aa-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/36c0147c-6a79-4037-b9ea-5336e577cb4c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/54266fe4-1e6a-40e8-a471-b4a0943a578d-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/a3d455fb-4456-4ee3-be45-6f4e6891dad2-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/800bb778-c288-4a7b-a178-d47ffa86b1da-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-018",
      "name": "[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17871 на складі 15957",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17872 на складі 15957",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17871 на складі 15958",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/4992f085-2fe9-46de-a14b-d99c137227ac-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/b077ee18-4974-4cb2-8af2-dab6d438699e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/b65301d9-1cb7-4d5a-b446-d5d2da489b43-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/56b738b0-8691-4f0e-8afd-75a679f388d6-attachment.md)",
        "[SUPPLIER_INVOICE_POSITIONS](supplier-invoice-fields-dev-20261211-r1/b7474385-19d6-4898-aa41-8648d5dfda44-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/eb5a51f9-e5c1-4462-8b0e-8868b3c2a04e-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r1/d6e251d7-fa31-487d-97d0-51b9a3f9529c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/9493871c-0374-469a-ac1a-e03a986f4897-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/9b572bf9-1dd0-40c1-b460-bddc92e78ec7-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261211-r1/b406a777-758f-4019-8c2a-73d333d60e86-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/f6b2a7cc-8678-4417-be61-f4dd07ffac2b-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-020",
      "name": "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Receive resource with the real multipart payload and optional invoice reference",
          "status": "passed"
        },
        {
          "name": "API Request: POST /relocations/receive as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/reopen [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17867 на складі 15949",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17868 на складі 15949",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17867 на складі 15950",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/c1facc16-a525-4228-93de-f104c9a495ed-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-fields-dev-20261211-r1/29e63354-ead3-4125-bf46-4a82a6190b76-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/35af147d-d235-460d-a6fc-7a0622f96f57-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/28fa5f22-5671-4875-9817-d609995fadb5-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/d4c9132b-587a-41ba-8381-0d6dcd55c558-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/b1df5529-1833-4d08-85b6-9c7fb6773f1c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/c4d90212-ee6c-46fb-b841-9bb19eca33d9-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/c12ea47d-fb1f-4f7f-9150-9ec39256807d-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/d59b6683-cdb6-4f2a-b490-9bdf70642266-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/33bd3368-e1c5-4153-9614-4de6f779606d-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/2b82e564-8b0d-4dee-905e-3831bc9f2d24-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/94624c3e-a779-4517-9736-4dcc4b30b52a-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-fields-dev-20261211-r1/031ea2b8-461f-4aef-8a0b-43b313038cb3-attachment.md)",
        "[Receive resource](supplier-invoice-fields-dev-20261211-r1/9d169876-c565-4c4a-9d86-6f717ad75426-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/aa6ecde1-4659-4f76-adc6-cb28d527280c-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/d34fca77-714f-4f41-8c83-5c4ea4276e44-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-019",
      "name": "[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17875 на складі 15965",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17876 на складі 15965",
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
          "name": "API: Залишок ресурсу 17875 на складі 15966",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17876 на складі 15966",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17876 на складі 15965",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17875 на складі 15966",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-fields-dev-20261211-r1/a6c0bba6-4e0b-4535-9541-068eb92de587-attachment.md)",
        "[Create invoice](supplier-invoice-fields-dev-20261211-r1/e0ca7815-ed0a-4145-a2e5-7634c8f4e27f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-009",
      "name": "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "status": "FAIL",
      "error": "Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to have count: 1\nReceived: 0\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-line-0-sum\\\"]\").and(locator(\"input, textarea, [contenteditable='true']\"))\n    9 × locator resolved to 0 elements\n      - unexpected value \"0\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.hasCount(LocatorAssertionsImpl.java:209)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.hasCount(LocatorAssertions.java:1634)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.manualSumCanBeEnteredAndSurvivesSaveAndReopen(SupplierInvoiceFlowUiTest.java:37)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:565)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Arrange: isolated supplier, recipient, service, control resource",
          "status": "passed"
        },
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
          "name": "API: створити дочірню локацію parentId=15976, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15976, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17881 на складі 15977",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17882 на складі 15977",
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
          "name": "API: Залишок ресурсу 17881 на складі 15978",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17882 на складі 15978",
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
          "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/storages [CREATE_STORAGE] → StorageResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/users/me [default] → UserMeResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-fields-dev-20261211-r1/6c944237-61a2-4447-b9b6-2d5b0333baf2-attachment.png)",
        "[TC-SIF-UI-009 - failure](supplier-invoice-fields-dev-20261211-r1/8821574f-b984-4bf0-bcc5-a031e3eb8a2e-attachment.png)"
      ]
    }
  ]
}
```

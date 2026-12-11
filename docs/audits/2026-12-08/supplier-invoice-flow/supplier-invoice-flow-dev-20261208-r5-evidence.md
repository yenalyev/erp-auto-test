# supplier-invoice-flow-dev-20261208-r5 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '2', 'passed': '0', 'failed': '2', 'skipped': '0'}`. Allure test counts: `{'FAIL': 2}`. Configuration failures: 0.

## TC-SIF-API-015 — FAIL

[TC-SIF-API-015] ambiguousEquipmentRequiresUserConfirmationBeforeMatching

```
[Ambiguous model-only candidates require explicit selection] 
expected: 0.0
 but was: 1.0
```

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r5/244e8196-4c18-4819-aac3-9a1a57226a56-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r5/260fc0c4-87b5-42cf-aa5f-48f605ca3c9c-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r5/b954f7a2-0290-418a-b814-1a26b075f0be-attachment.md)

## TC-SIF-UI-008 — FAIL

[TC-SIF-UI-008] kitCompositionPopupReturnsAndLatePartClosesInvoice

```
Locator expected to contain text: IP92eb3e262c0d Живлення
Received: Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"receipt-documents-dialog\"]")
    9 × locator resolved to <div role="dialog" tabindex="-1" id="radix-_r_1v_" data-state="open" aria-labelledby="radix-_r_20_" aria-describedby="radix-_r_21_" data-testid="receipt-documents-dialog" class="fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[st…>…</div>
      - unexpected value "Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose"
```

- [KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r5/50159e0c-2731-408c-9c28-c387ebf8276a-attachment.md)
- [Equipment receipt](supplier-invoice-flow-dev-20261208-r5/f3f9a2e3-8e29-4b4c-87b8-8b28ee6a3ff6-attachment.md)
- [TC-SIF-UI-008 - failure](supplier-invoice-flow-dev-20261208-r5/f5f30999-a90d-48ef-b9df-720c388c55ef-attachment.png)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "2",
    "passed": "0",
    "failed": "2",
    "skipped": "0"
  },
  "counts": {
    "FAIL": 2
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-API-015",
      "name": "[TC-SIF-API-015] ambiguousEquipmentRequiresUserConfirmationBeforeMatching",
      "status": "FAIL",
      "error": "[Ambiguous model-only candidates require explicit selection] \r\nexpected: 0.0\r\n but was: 1.0",
      "trace": "org.opentest4j.AssertionFailedError: [Ambiguous model-only candidates require explicit selection] \r\nexpected: 0.0\r\n but was: 1.0\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.ambiguousEquipmentRequiresUserConfirmationBeforeMatching(SupplierInvoiceFlowApiTest.java:301)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: receive equipment and kits with invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/equipment/models [default] → EquipmentModelPageResponse as ADMIN with query params",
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
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r5/244e8196-4c18-4819-aac3-9a1a57226a56-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r5/260fc0c4-87b5-42cf-aa5f-48f605ca3c9c-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r5/b954f7a2-0290-418a-b814-1a26b075f0be-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-008",
      "name": "[TC-SIF-UI-008] kitCompositionPopupReturnsAndLatePartClosesInvoice",
      "status": "FAIL",
      "error": "Locator expected to contain text: IP92eb3e262c0d Живлення\nReceived: Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"receipt-documents-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1v_\" data-state=\"open\" aria-labelledby=\"radix-_r_20_\" aria-describedby=\"radix-_r_21_\" data-testid=\"receipt-documents-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[st…>…</div>\n      - unexpected value \"Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to contain text: IP92eb3e262c0d Живлення\nReceived: Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"receipt-documents-dialog\\\"]\")\n    9 × locator resolved to <div role=\"dialog\" tabindex=\"-1\" id=\"radix-_r_1v_\" data-state=\"open\" aria-labelledby=\"radix-_r_20_\" aria-describedby=\"radix-_r_21_\" data-testid=\"receipt-documents-dialog\" class=\"fixed left-[50%] top-[50%] z-50 grid w-full translate-x-[-50%] translate-y-[-50%] gap-4 border bg-background p-6 shadow-lg duration-200 data-[state=open]:animate-in data-[state=closed]:animate-out data-[state=closed]:fade-out-0 data-[state=open]:fade-in-0 data-[state=closed]:zoom-out-95 data-[state=open]:zoom-in-95 data-[st…>…</div>\n      - unexpected value \"Документи надходження П-32402Закрито за документамиinvoice-import-control-loc_1796719691697_T1 · invoice-import-recipient-loc_1796719691370_T1 · 08.12.2026 · № накладної IP92eb3e262c0d-equipmentФактично прийнятоIP92eb3e262c0d ui kitМайно · комплект · Інв. № KIT-2026-0014 · S/N IP92eb3e262c0d-KIT · 1 шт.1 з 1 покритоПрийняти складовуШаблон «IP92eb3e262c0d ui kit» · версія 1Модуль · IP92eb3e262c0d Модуль · Інв. № EQ-2026-1819 · S/N IP92eb3e262c0d-MПрийнятоЖивленняОчікуєтьсяПов’язані накладніIP92eb3e262c0d-ui-kitВнесеноClose\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.kitCompositionPopupReturnsAndLatePartClosesInvoice(SupplierInvoiceFlowUiTest.java:211)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15723, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15723, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17734 на складі 15724",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17735 на складі 15724",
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
          "name": "API: Залишок ресурсу 17734 на складі 15725",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17735 на складі 15725",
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
          "name": "API Request: POST /api/v1/equipment/kits/specifications [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: receive equipment and kits with invoice as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r5/50159e0c-2731-408c-9c28-c387ebf8276a-attachment.md)",
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r5/f3f9a2e3-8e29-4b4c-87b8-8b28ee6a3ff6-attachment.md)",
        "[TC-SIF-UI-008 - failure](supplier-invoice-flow-dev-20261208-r5/f5f30999-a90d-48ef-b9df-720c388c55ef-attachment.png)"
      ]
    }
  ]
}
```

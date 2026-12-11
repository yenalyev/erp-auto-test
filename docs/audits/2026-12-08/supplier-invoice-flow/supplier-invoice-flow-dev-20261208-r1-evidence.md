# supplier-invoice-flow-dev-20261208-r1 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '18', 'passed': '7', 'failed': '11', 'skipped': '0'}`. Allure test counts: `{'PASS': 7, 'FAIL': 11}`. Configuration failures: 0.

## TC-SIF-UI-003 — PASS

[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/60773033-4e4d-484f-8256-b55429ff8a5d-attachment.md)
- [TC-SIF-UI-003 — adding to reopened invoice](supplier-invoice-flow-dev-20261208-r1/9b026813-4dce-403c-ac3e-6c6929b4869d-attachment.png)
- [TC-SIF-UI-003 — deleted matched position releases quantity](supplier-invoice-flow-dev-20261208-r1/2e0056c4-b910-4f5f-93d6-97f9ecf7655b-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/a7d27c98-a978-4f98-8298-33a5454c2eaf-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/5e087875-61e8-4a92-93d6-aea09a418fb2-attachment.md)
- [TC-SIF-UI-003 - final state](supplier-invoice-flow-dev-20261208-r1/1c8e44a4-7a87-4310-a230-8a60d2ac6af4-attachment.png)
- [Receive resource](supplier-invoice-flow-dev-20261208-r1/18bd4c82-f5b2-46bb-8b4a-1eb7fd715f47-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/fabc1ee6-f039-401b-9673-9bd80fac95b5-attachment.md)

## TC-SIF-API-012 — FAIL

[TC-SIF-API-012] kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart

```
TEST ERROR у первинній підготовці: [Response: Something went wrong] 
Expecting actual:
  500
to be between:
  [200, 299]

```



## TC-SIF-API-011 — FAIL

[TC-SIF-API-011] kitUsesReceivedTemplateVersionAndClosesAfterLatePart

```
TEST ERROR у первинній підготовці: [Response: Something went wrong] 
Expecting actual:
  500
to be between:
  [200, 299]

```

- [KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r1/2c5056aa-0b73-4cee-abd4-a9bad26f5aa8-attachment.md)

## TC-SIF-API-007 — FAIL

[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Receive resource](supplier-invoice-flow-dev-20261208-r1/b6c3f19b-79a0-479d-ac0c-9bf4a8804321-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/69cb539f-985c-4f93-9782-0ad6b9780cf0-attachment.md)

## TC-SIF-UI-002 — PASS

[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether

- [TC-SIF-UI-002 — Excel preview](supplier-invoice-flow-dev-20261208-r1/929e393d-a302-4c12-ae23-21f476d71df4-attachment.png)
- [TC-SIF-UI-002 — imported invoice in receive form](supplier-invoice-flow-dev-20261208-r1/1de1a1d2-93dd-4ba7-a350-1192afa5f02e-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/8b4dda75-4556-4996-81af-b5d19fe6dbb8-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/cf833d66-fce1-473a-a4cf-47af2b5384be-attachment.md)
- [TC-SIF-UI-002 - final state](supplier-invoice-flow-dev-20261208-r1/c4b40347-ce25-4983-905b-71e7f28b9320-attachment.png)

## TC-SIF-UI-005 — FAIL

[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r1/96f4e047-ddf6-4017-9186-c9d084f66e00-attachment.png)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/5d90f63f-f225-400c-b168-a30572cce511-attachment.md)

## TC-SIF-API-013 — PASS

[TC-SIF-API-013] concurrentDuplicateCreationHasOnePersistedInvoice

- [Duplicate creation race](supplier-invoice-flow-dev-20261208-r1/a41d5221-bf67-4678-adaa-8f5af194fccb-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/f8cdd0ad-c1ba-4e77-8201-a463926fb174-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/5ddb9033-0fad-42cc-82e4-acbbb4d83fa0-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r1/1e43cb25-1b13-42d2-b03d-d1e10a284a58-attachment.md)

## TC-SIF-API-005 — FAIL

[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Receive resource](supplier-invoice-flow-dev-20261208-r1/1491c640-0562-4f77-ba40-1d4d9ba7f48e-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/e3a1b49f-7f3a-40d7-86bf-c19651a008f1-attachment.md)

## TC-SIF-API-004 — FAIL

[TC-SIF-API-004] duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Create invoice](supplier-invoice-flow-dev-20261208-r1/841c1bf0-665a-4c0d-9c01-389ad8ca41a5-attachment.md)

## TC-SIF-UI-004 — FAIL

[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation

```
TEST ERROR у первинній підготовці: [Response: Something went wrong] 
Expecting actual:
  500
to be between:
  [200, 299]

```

- [TC-SIF-UI-004 - failure](supplier-invoice-flow-dev-20261208-r1/5c126b63-4b53-4c63-8fbd-9e0177454d65-attachment.png)

## TC-SIF-API-002 — PASS

[TC-SIF-API-002] invoiceFromReceiptClosesBothImmediately

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/56a619e0-8fa7-4626-9f94-449dfe7848f6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/6538ad2b-d511-4a9e-85f0-9fc8a0b234a5-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/f61dab2e-e0a0-4036-a9cd-0898fe1af9ec-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r1/be0bed3e-d6ff-43db-89d1-af4eef971d67-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/8e4b8597-c37d-4a9d-a111-27a482018988-attachment.md)

## TC-SIF-API-006 — PASS

[TC-SIF-API-006] receiptAndInvoiceCloseIndependently

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/9955e44c-b1fc-4b85-9d03-fd99c6d410ad-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/1a1b8a1a-6780-491b-a0f6-1ea07a152ebf-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/e796fb49-2af2-4225-8e42-768b4e8dd3cf-attachment.md)
- [SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r1/f8277d57-2a46-472c-9f7c-caa12bda5dde-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/917e4a3a-fee6-4e9e-b8f0-e60bdd1bf033-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r1/44808b95-9d60-4c47-9b97-fe0a261d748d-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/3cf86b0d-0a83-4363-9286-451f11451c3d-attachment.md)

## TC-SIF-UI-001 — PASS

[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry

- [TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r1/b5101416-f107-413a-b636-834c420d663d-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/898ba8cf-f103-4403-84af-b7620534aea6-attachment.md)
- [TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r1/4ecc7e49-3421-481e-9518-5e1c7ffc6df5-attachment.png)
- [TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r1/c23a8ced-af3c-492d-8523-16ce7cb88d81-attachment.png)

## TC-SIF-API-010 — FAIL

[TC-SIF-API-010] equipmentSerialAndAccountingNamePersistWithInvoice

```
TEST ERROR у первинній підготовці: [Response: Something went wrong] 
Expecting actual:
  500
to be between:
  [200, 299]

```



## TC-SIF-API-003 — FAIL

[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Create invoice](supplier-invoice-flow-dev-20261208-r1/6224403e-587e-4d36-b3f7-02d59560ab99-attachment.md)

## TC-SIF-API-008 — FAIL

[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Receive resource](supplier-invoice-flow-dev-20261208-r1/fca69562-4bda-43a3-81f9-18c105ca7f36-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/6435c857-9502-45bf-9b67-636f197f90a2-attachment.md)

## TC-SIF-API-009 — FAIL

[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity

```
TEST ERROR у первинній підготовці: [Response: {"errors":[{"field":null,"messages":["Допустимі формати: PDF, JPG, JPEG, PNG."]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Receive resource](supplier-invoice-flow-dev-20261208-r1/e434a29b-cddf-4e22-86be-df4cc469ba58-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r1/22072d48-06bd-419f-9e31-7e557fa9f833-attachment.md)

## TC-SIF-API-001 — PASS

[TC-SIF-API-001] goodsAndInvoiceAreSavedTogether

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/6d9c75db-36e0-49a1-9a63-32254be252c1-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/573bbe2b-c3b4-4b95-bcd7-5e516e6f916c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/af7c4892-013c-4b93-9a84-2dc35f3c2dc5-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/09e99f88-e91d-4a4b-8681-c6391e6ffddc-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r1/7001922c-c1c4-4520-a932-bc9e77b512ec-attachment.md)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "18",
    "passed": "7",
    "failed": "11",
    "skipped": "0"
  },
  "counts": {
    "PASS": 7,
    "FAIL": 11
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-003",
      "name": "[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions",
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
          "name": "API: створити дочірню локацію parentId=15510, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15510, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17616 на складі 15511",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17617 на складі 15511",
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
          "name": "API: Залишок ресурсу 17616 на складі 15512",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17617 на складі 15512",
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
        },
        {
          "name": "UI: reopen invoice with required reason",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17617 на складі 15511",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17616 на складі 15512",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/60773033-4e4d-484f-8256-b55429ff8a5d-attachment.md)",
        "[TC-SIF-UI-003 — adding to reopened invoice](supplier-invoice-flow-dev-20261208-r1/9b026813-4dce-403c-ac3e-6c6929b4869d-attachment.png)",
        "[TC-SIF-UI-003 — deleted matched position releases quantity](supplier-invoice-flow-dev-20261208-r1/2e0056c4-b910-4f5f-93d6-97f9ecf7655b-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/a7d27c98-a978-4f98-8298-33a5454c2eaf-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/5e087875-61e8-4a92-93d6-aea09a418fb2-attachment.md)",
        "[TC-SIF-UI-003 - final state](supplier-invoice-flow-dev-20261208-r1/1c8e44a4-7a87-4310-a230-8a60d2ac6af4-attachment.png)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/18bd4c82-f5b2-46bb-8b4a-1eb7fd715f47-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/fabc1ee6-f039-401b-9673-9bd80fac95b5-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-012",
      "name": "[TC-SIF-API-012] kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.category(SupplierInvoiceFlowFixture.java:55)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kit(SupplierInvoiceFlowApiTest.java:263)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart(SupplierInvoiceFlowApiTest.java:216)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-SIF-API-011",
      "name": "[TC-SIF-API-011] kitUsesReceivedTemplateVersionAndClosesAfterLatePart",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.category(SupplierInvoiceFlowFixture.java:55)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kit(SupplierInvoiceFlowApiTest.java:263)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitUsesReceivedTemplateVersionAndClosesAfterLatePart(SupplierInvoiceFlowApiTest.java:195)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "API Request: POST /api/v1/equipment/kits/specifications [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r1/2c5056aa-0b73-4cee-abd4-a9bad26f5aa8-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-007",
      "name": "[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory(SupplierInvoiceFlowApiTest.java:100)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
        }
      ],
      "evidence": [
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/b6c3f19b-79a0-479d-ac0c-9bf4a8804321-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/69cb539f-985c-4f93-9782-0ad6b9780cf0-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-002",
      "name": "[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether",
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
          "name": "API: створити дочірню локацію parentId=15496, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15496, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17608 на складі 15497",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17609 на складі 15497",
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
          "name": "API: Залишок ресурсу 17608 на складі 15498",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17609 на складі 15498",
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
          "name": "UI: open real receive form and upload invoice via file input",
          "status": "passed"
        },
        {
          "name": "UI: select own source in the import dialog",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17609 на складі 15497",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17608 на складі 15498",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-002 — Excel preview](supplier-invoice-flow-dev-20261208-r1/929e393d-a302-4c12-ae23-21f476d71df4-attachment.png)",
        "[TC-SIF-UI-002 — imported invoice in receive form](supplier-invoice-flow-dev-20261208-r1/1de1a1d2-93dd-4ba7-a350-1192afa5f02e-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/8b4dda75-4556-4996-81af-b5d19fe6dbb8-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/cf833d66-fce1-473a-a4cf-47af2b5384be-attachment.md)",
        "[TC-SIF-UI-002 - final state](supplier-invoice-flow-dev-20261208-r1/c4b40347-ce25-4983-905b-71e7f28b9320-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-005",
      "name": "[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.receivingFromInvoicePrefillsOnlyOutstandingQuantity(SupplierInvoiceFlowUiTest.java:117)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15503, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15503, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17612 на складі 15504",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17613 на складі 15504",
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
          "name": "API: Залишок ресурсу 17612 на складі 15505",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17613 на складі 15505",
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
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r1/96f4e047-ddf6-4017-9186-c9d084f66e00-attachment.png)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/5d90f63f-f225-400c-b168-a30572cce511-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-013",
      "name": "[TC-SIF-API-013] concurrentDuplicateCreationHasOnePersistedInvoice",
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
          "name": "API Request: GET /api/v1/supplier-invoices/duplicate [default] → Map<String, Object> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/duplicate [default] → Map<String, Object> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices [default] → Map<String, Object> as ADMIN with query params",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17579 на складі 15439",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17578 на складі 15440",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Duplicate creation race](supplier-invoice-flow-dev-20261208-r1/a41d5221-bf67-4678-adaa-8f5af194fccb-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/f8cdd0ad-c1ba-4e77-8201-a463926fb174-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/5ddb9033-0fad-42cc-82e4-acbbb4d83fa0-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/1e43cb25-1b13-42d2-b03d-d1e10a284a58-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-005",
      "name": "[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability(SupplierInvoiceFlowApiTest.java:72)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
        }
      ],
      "evidence": [
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/1491c640-0562-4f77-ba40-1d4d9ba7f48e-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/e3a1b49f-7f3a-40d7-86bf-c19651a008f1-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-004",
      "name": "[TC-SIF-API-004] duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice(SupplierInvoiceFlowApiTest.java:61)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/841c1bf0-665a-4c0d-9c01-389ad8ca41a5-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-004",
      "name": "[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.category(SupplierInvoiceFlowFixture.java:55)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation(SupplierInvoiceFlowUiTest.java:90)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15489, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15489, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17604 на складі 15490",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17605 на складі 15490",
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
          "name": "API: Залишок ресурсу 17604 на складі 15491",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17605 на складі 15491",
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
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-004 - failure](supplier-invoice-flow-dev-20261208-r1/5c126b63-4b53-4c63-8fbd-9e0177454d65-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-002",
      "name": "[TC-SIF-API-002] invoiceFromReceiptClosesBothImmediately",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17589 на складі 15459",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17588 на складі 15460",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/56a619e0-8fa7-4626-9f94-449dfe7848f6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/6538ad2b-d511-4a9e-85f0-9fc8a0b234a5-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/f61dab2e-e0a0-4036-a9cd-0898fe1af9ec-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/be0bed3e-d6ff-43db-89d1-af4eef971d67-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/8e4b8597-c37d-4a9d-a111-27a482018988-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-006",
      "name": "[TC-SIF-API-006] receiptAndInvoiceCloseIndependently",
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
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/close [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17595 на складі 15471",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17594 на складі 15472",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/9955e44c-b1fc-4b85-9d03-fd99c6d410ad-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/1a1b8a1a-6780-491b-a0f6-1ea07a152ebf-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/e796fb49-2af2-4225-8e42-768b4e8dd3cf-attachment.md)",
        "[SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r1/f8277d57-2a46-472c-9f7c-caa12bda5dde-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/917e4a3a-fee6-4e9e-b8f0-e60bdd1bf033-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/44808b95-9d60-4c47-9b97-fe0a261d748d-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/3cf86b0d-0a83-4363-9286-451f11451c3d-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-001",
      "name": "[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry",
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
          "name": "API: створити дочірню локацію parentId=15485, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15485, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17602 на складі 15486",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17603 на складі 15486",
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
          "name": "API: Залишок ресурсу 17602 на складі 15487",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17603 на складі 15487",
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
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17603 на складі 15486",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17602 на складі 15487",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r1/b5101416-f107-413a-b636-834c420d663d-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/898ba8cf-f103-4403-84af-b7620534aea6-attachment.md)",
        "[TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r1/4ecc7e49-3421-481e-9518-5e1c7ffc6df5-attachment.png)",
        "[TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r1/c23a8ced-af3c-492d-8523-16ce7cb88d81-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-010",
      "name": "[TC-SIF-API-010] equipmentSerialAndAccountingNamePersistWithInvoice",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: Something went wrong] \r\nExpecting actual:\r\n  500\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.category(SupplierInvoiceFlowFixture.java:55)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.equipmentSerialAndAccountingNamePersistWithInvoice(SupplierInvoiceFlowApiTest.java:172)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "API Request: POST /api/v1/equipment-categories [CREATE_EQUIPMENT_CATEGORY] → EquipmentCategoryResponse as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": []
    },
    {
      "testCaseId": "TC-SIF-API-003",
      "name": "[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.draftIsReadBackAndCoversReceiptsOnDifferentDays(SupplierInvoiceFlowApiTest.java:45)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
        {
          "name": "Create supplier invoice and register its ID before assertions",
          "status": "passed"
        },
        {
          "name": "API: create supplier invoice as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/6224403e-587e-4d36-b3f7-02d59560ab99-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-008",
      "name": "[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt(SupplierInvoiceFlowApiTest.java:117)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
        }
      ],
      "evidence": [
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/fca69562-4bda-43a3-81f9-18c105ca7f36-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/6435c857-9502-45bf-9b67-636f197f90a2-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-009",
      "name": "[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity",
      "status": "FAIL",
      "error": "TEST ERROR у первинній підготовці: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":null,\"messages\":[\"Допустимі формати: PDF, JPG, JPEG, PNG.\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:142)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.create(SupplierInvoiceFlowFixture.java:101)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity(SupplierInvoiceFlowApiTest.java:128)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
        }
      ],
      "evidence": [
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/e434a29b-cddf-4e22-86be-df4cc469ba58-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r1/22072d48-06bd-419f-9e31-7e557fa9f833-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-001",
      "name": "[TC-SIF-API-001] goodsAndInvoiceAreSavedTogether",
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
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17586 на складі 15455",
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
          "name": "API: Залишок ресурсу 17587 на складі 15455",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17586 на складі 15456",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/6d9c75db-36e0-49a1-9a63-32254be252c1-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/573bbe2b-c3b4-4b95-bcd7-5e516e6f916c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r1/af7c4892-013c-4b93-9a84-2dc35f3c2dc5-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r1/09e99f88-e91d-4a4b-8681-c6391e6ffddc-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r1/7001922c-c1c4-4520-a932-bc9e77b512ec-attachment.md)"
      ]
    }
  ]
}
```

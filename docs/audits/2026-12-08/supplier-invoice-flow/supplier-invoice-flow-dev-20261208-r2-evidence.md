# supplier-invoice-flow-dev-20261208-r2 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '21', 'passed': '11', 'failed': '10', 'skipped': '0'}`. Allure test counts: `{'FAIL': 10, 'PASS': 11}`. Configuration failures: 0.

## TC-SIF-UI-006 — FAIL

[TC-SIF-UI-006] controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview

```
Locator expected to contain text: уже існує
Received: <element(s) not found>

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-form-receipt-duplicates\"]")
```

- [TC-SIF-UI-006 - failure](supplier-invoice-flow-dev-20261208-r2/84533d74-0376-4a1a-b501-7fc9bafc9bca-attachment.png)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/0c3ca5b0-4449-4bce-be4f-bc332358266a-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/f8963a9a-0730-4e27-882c-4e80944989d1-attachment.md)

## TC-SIF-API-009 — FAIL

[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity

```

expected: 1L
 but was: 0L
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2592b554-3a74-450a-9a62-37860401e25b-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f1c678a7-236b-44d7-be2e-d71800cfa686-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/fb4b6859-e287-4ea3-87ae-8b675937f95d-attachment.md)
- [Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r2/44745623-94d3-4d35-9427-4545c2f8d199-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/a07b8ab2-cb5f-44e9-8dad-69af13b4289d-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/c6a9d26e-d45c-47f7-b36a-7aa69b0462b2-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/23a4a0ed-2325-4ed7-9745-2b5372b029f1-attachment.md)

## TC-SIF-API-011 — PASS

[TC-SIF-API-011] kitUsesReceivedTemplateVersionAndClosesAfterLatePart

- [KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r2/61a31c82-c52b-4e1f-a92b-0b1b01e97ca5-attachment.md)
- [Equipment receipt](supplier-invoice-flow-dev-20261208-r2/6f10a377-e9e1-4c54-8453-90a35ee83515-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/87bf10fb-6be6-412b-ae69-a23f710a737c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f9898a14-aa14-46b2-810d-a73ab0592705-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/d5b22dcb-7221-4725-be74-32b5ecef97d6-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/3e93987e-97b9-4bce-939a-ca6fc07290ac-attachment.md)
- [KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r2/dcf567d4-8b1e-4fca-90ee-4798c35604fe-attachment.md)
- [KIT_RECEIVE_PENDING_PART](supplier-invoice-flow-dev-20261208-r2/2b4218bf-46bc-42af-938e-de6592179875-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/78a90276-15b3-429d-a7e3-84b656feac32-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/c22f7f3b-b970-4724-8b29-48da1daaa599-attachment.md)
- [SUPPLIER_INVOICE_HISTORY](supplier-invoice-flow-dev-20261208-r2/a25c2c96-9b44-4b1e-bdde-c2aedbe4b492-attachment.md)

## TC-SIF-UI-007 — FAIL

[TC-SIF-UI-007] registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow

```
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-list-create\"]")
    - waiting for" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices" navigation to finish...
    - navigated to "https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=p9qWNzoK_ibQkvRIKJUOg453sRifkoE_TWWYzHyF6q4%3D&…"
```

- [SUPPLIER_INVOICE_CANCEL](supplier-invoice-flow-dev-20261208-r2/21da8d21-7b58-4d9b-b92b-a44a48ab2d7c-attachment.md)
- [TC-SIF-UI-007 - failure](supplier-invoice-flow-dev-20261208-r2/888f6855-9b32-479a-a06d-401732671a0a-attachment.png)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/6e3fc2f2-451b-40ec-8a7e-69a50b8492df-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/5e9cbfbd-cd16-4dbb-80f8-fb9aef582e46-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/b9070c25-925b-436c-aa75-1eeff92e3391-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/f6f3d52c-2a33-4462-b30d-06a167833452-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/ea6ae74a-311c-4988-b731-c7fd0774f8a8-attachment.md)

## TC-SIF-UI-002 — FAIL

[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether

```
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\progress.js:75:26)
    at Frame.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\frames.js:628:23)
    at FrameDispatcher.waitForSelector (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\frameDispatcher.js:107:103)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Отримано")) to be visible
-     - waiting for" https://dev.cukerochka.sbs/server/login?redirect=%2Frelocation%2Fcreate-input" navigation to finish...
-     - navigated to "https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=3ITsD7R2lpxmnywKGXJErjjLvtcKF7SqFqV_qspPCaA%3D&…"

```

- [TC-SIF-UI-002 - failure](supplier-invoice-flow-dev-20261208-r2/ec76c363-0dbb-44fd-97ab-9ba99e4a41ca-attachment.png)

## TC-SIF-API-004 — PASS

[TC-SIF-API-004] duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/037cec0d-880a-43cb-aac8-5e19818e1729-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f5ebd2d5-a6fe-434d-b561-2d8af4809c4e-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/2927e1d3-756a-4f6e-a851-2d4b275e21be-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/3bb12a11-b214-4b40-84a4-42e82de028b6-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/547c97c3-14a1-48b1-9eb8-f148be113b1b-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/76e21248-3c1c-4053-8055-2fa9358f12b8-attachment.md)

## TC-SIF-UI-005 — FAIL

[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity

```
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-receive-resources\"]")
-     - waiting for" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F35" navigation to finish...
-     - navigated to "https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=gZBda1Kf0SVh4CeQtU3mC243G020PyNfYdcmpPkKQbA%3D&…"

```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/9af96766-1332-4ab2-b7d1-6bfea42d40f4-attachment.md)
- [TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r2/caad867b-6e5f-4427-accb-7331687d37af-attachment.png)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/4141ab0f-6c4b-47f2-ae36-e4f9437f8beb-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/5869f74c-f383-4a24-87e3-22ed422927f1-attachment.md)

## TC-SIF-API-001 — PASS

[TC-SIF-API-001] goodsAndInvoiceAreSavedTogether

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/b1e0ad14-bb6a-41ec-a112-b772ec32d4b6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/de2424cb-1c3f-4925-aa23-79e264e4cd7f-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/29c8f59b-7412-45bd-890d-e0f783284a1e-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/33d1d40e-a952-477d-a9d0-9aed04f1db60-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/447a023f-2bfa-429d-badf-799d8bf4061f-attachment.md)

## TC-SIF-UI-003 — FAIL

[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions

```
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-reopen\"]")
-     - waiting for" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F40" navigation to finish...
-     - navigated to "https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=drUNPVAOAGhLEFKfE-Vl2IDHJgxc1UXMdqQAzj9voTU%3D&…"

```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f9ee0410-3131-48c5-bdd3-3e63970c893e-attachment.md)
- [TC-SIF-UI-003 - failure](supplier-invoice-flow-dev-20261208-r2/3e9a0fdc-901a-4ef5-8024-334d4d86cf67-attachment.png)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/563bf07b-27ac-4865-8798-239a17330a9c-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/622bb0ec-1c65-40c9-aa22-d4eb2b4e5529-attachment.md)

## TC-SIF-UI-001 — PASS

[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry

- [TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r2/ef6096d7-6b26-42e8-8d3a-b4cd9bb9bbfc-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/49547842-2e16-42f8-a07c-50f182ac6541-attachment.md)
- [TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r2/d2fb11a1-ad0f-4aaa-9d77-17c745fa9327-attachment.png)
- [TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r2/ed3f77db-8da4-425e-928e-fe39461cfa26-attachment.png)

## TC-SIF-UI-004 — FAIL

[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation

```
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-11225591096060639853\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"equipment-create-submit\"]")
-     - locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти й зіставити</button>
-   - attempting click action
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-     - waiting 20ms
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-       - waiting 100ms
-     58 × waiting for element to be visible, enabled and stable
-        - element is not enabled
-      - retrying click action
-        - waiting 500ms

```

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r2/d07a3b30-44a7-4b32-8cec-562b68be6f32-attachment.md)
- [TC-SIF-UI-004 — equipment Excel preview before confirmation](supplier-invoice-flow-dev-20261208-r2/6be3caf5-c5f8-4c18-8da6-a5c651e20b8b-attachment.png)
- [TC-SIF-UI-004 - failure](supplier-invoice-flow-dev-20261208-r2/ab8e1b58-255b-4f6f-affb-4f9e2c8a29f8-attachment.png)

## TC-SIF-API-002 — PASS

[TC-SIF-API-002] invoiceFromReceiptClosesBothImmediately

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/a7ea221e-69b1-444a-97ee-c00c736a64c3-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/d984fda1-348d-45b6-965e-951958d2ae2a-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/ab964ae7-0315-4606-a2ea-69ba79623c26-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/612ce847-d036-4de5-aa39-1d739d3db824-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/ae75bc25-57c5-43cb-bb91-ec74d63213cb-attachment.md)

## TC-SIF-API-012 — FAIL

[TC-SIF-API-012] kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart

```
[Response: {"errors":[{"field":"kits[0].kits[0].parts[1].received","messages":["Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть"]}]}] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r2/4ed60ec0-aee6-4b4c-befc-c149e611aaee-attachment.md)

## TC-SIF-API-010 — PASS

[TC-SIF-API-010] equipmentSerialAndAccountingNamePersistWithInvoice

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r2/a219131b-3bcd-4f14-9704-6cfc45114b27-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/82f06cd8-cbe5-479b-9486-dfc5efa6a47a-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/2de546f9-f74e-4f10-95a9-b6964e056075-attachment.md)

## TC-SIF-API-014 — PASS

[TC-SIF-API-014] serialSelectsOnlyTheRequestedPreviouslyReceivedUnit

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r2/6773ddf3-45ec-4fe5-bcd3-cbc7e1d60de6-attachment.md)
- [SUPPLIER_INVOICE_SUGGESTIONS](supplier-invoice-flow-dev-20261208-r2/17e4381f-f84d-46be-9c2c-2b94c8e4feb7-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/fcbb4585-4ce6-4109-8250-42f88d48ef09-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/3ac48bc4-96a8-4b76-a8b0-495a85d19421-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/a7194a9d-cd18-4caf-873d-efa67a78007e-attachment.md)

## TC-SIF-API-006 — PASS

[TC-SIF-API-006] receiptAndInvoiceCloseIndependently

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/588b52b9-0747-4965-8535-75bbcf003e6c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2fa93a05-0c38-47ca-b115-07dabafe2329-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/70a70c55-2a59-47ca-8ef2-3f28d8b49493-attachment.md)
- [SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r2/48d81eab-3d1e-4701-8fd3-cfa237749a61-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/86945378-3591-4d37-b46f-93e6f5eaabfb-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/5f0ed4d3-4eb3-4706-8377-cef122b6343d-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/2f02da8e-d8d9-4c77-ae04-79f80dbce8f2-attachment.md)

## TC-SIF-API-005 — FAIL

[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability

```
[Response: ] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/698ff9a5-d2dd-44b9-9c84-7ce79d0cbc98-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/6a38dee4-bef8-4bac-8f5b-56082732ac20-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/e21eda6f-2617-4b8c-a4cd-780942cc36da-attachment.md)
- [SUPPLIER_INVOICE_IDENTIFY](supplier-invoice-flow-dev-20261208-r2/d2d58e8b-d1b0-44e5-864b-e35002a5b5ba-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/98ef74d5-71a9-4f1d-a41c-dd7144cac9e5-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/e276682d-0f0d-4210-9fa1-dd021081aaf6-attachment.md)
- [SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r2/25abc8d9-d891-4aa8-9ea1-bd8a670c55db-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/f97fd0dc-c7db-4795-8d9c-0019ee021d8e-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/3ee100be-e681-4cf5-a7f2-c61f76e09169-attachment.md)

## TC-SIF-API-007 — FAIL

[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory

```
[Response: ] 
Expecting actual:
  400
to be between:
  [200, 299]

```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/87ae1d12-93d1-49b0-9d14-486dc8cbb024-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/e5d9c8ff-f1db-4919-be32-2cc36bfa27c2-attachment.md)
- [SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r2/2e37b2e1-703c-4076-a30b-25b41f0aa7d8-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/2fc30351-7e31-4c1a-aeef-efb9a595317f-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/b5035f14-2ab3-4ad4-9526-fdaac10d5593-attachment.md)

## TC-SIF-API-003 — PASS

[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/e5d3ec5e-bfec-4c0a-a9da-b8d51fa473bf-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/92f77a26-858f-46b4-a42b-b37a1e1fffdc-attachment.md)
- [SUPPLIER_INVOICE_ENTER](supplier-invoice-flow-dev-20261208-r2/4c4d962a-475e-46fb-ab19-4ac0d53908d6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/b8aab791-c825-452f-b297-6ee3ad5bc24c-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/ea1e3d5f-7680-44e0-bcea-a4ae9801489e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2e82cbba-6edc-49cb-80ef-cc03a59c2494-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/f7b8386c-82d1-4aad-b7ff-8cb0bd972a43-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/5124b3a7-7f6a-4c22-a78e-ee2ecf6128ba-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/4a86ea98-5186-4903-b4f9-499090729477-attachment.md)

## TC-SIF-API-008 — PASS

[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/1892113d-0ac4-400b-be77-1c10f233ffa2-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/5dabb6d3-5a58-4895-ba1e-761f177b3811-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/4a25a036-c3f8-49e9-acdc-5df1893a8c49-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/df8aa27f-a1e1-40a1-bd7d-1cf0e20c5896-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r2/22440254-74aa-4216-a3ab-4c669dccc4bd-attachment.md)

## TC-SIF-API-013 — PASS

[TC-SIF-API-013] concurrentDuplicateCreationHasOnePersistedInvoice

- [Duplicate creation race](supplier-invoice-flow-dev-20261208-r2/02e827be-eef4-4934-be84-54d05c10c9f5-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/88484a7b-2ee8-44d4-a87a-b10cd7d8dc5c-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/f2f80863-161a-4373-86cc-c803a12c88fc-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r2/83da5a93-82f6-4a50-9a09-f03f10ab98bb-attachment.md)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "21",
    "passed": "11",
    "failed": "10",
    "skipped": "0"
  },
  "counts": {
    "FAIL": 10,
    "PASS": 11
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-006",
      "name": "[TC-SIF-UI-006] controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
      "status": "FAIL",
      "error": "Locator expected to contain text: уже існує\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-receipt-duplicates\\\"]\")",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to contain text: уже існує\nReceived: <element(s) not found>\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-form-receipt-duplicates\\\"]\")\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:74)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:42)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.containsText(LocatorAssertionsImpl.java:49)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.containsText(LocatorAssertions.java:901)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview(SupplierInvoiceFlowUiTest.java:150)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15624, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15624, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17682 на складі 15625",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17683 на складі 15625",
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
          "name": "API: Залишок ресурсу 17682 на складі 15626",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17683 на складі 15626",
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
          "name": "API Request: PUT /api/v1/storages/{id} [UPDATE_STORAGE] → StorageResponse as ADMIN",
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
        }
      ],
      "evidence": [
        "[TC-SIF-UI-006 - failure](supplier-invoice-flow-dev-20261208-r2/84533d74-0376-4a1a-b501-7fc9bafc9bca-attachment.png)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/0c3ca5b0-4449-4bce-be4f-bc332358266a-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/f8963a9a-0730-4e27-882c-4e80944989d1-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-009",
      "name": "[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity",
      "status": "FAIL",
      "error": "\r\nexpected: 1L\r\n but was: 0L",
      "trace": "org.opentest4j.AssertionFailedError: \r\nexpected: 1L\r\n but was: 0L\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity(SupplierInvoiceFlowApiTest.java:134)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id}/lines/{lineId}/candidates [default] → List<Map> as ADMIN",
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
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2592b554-3a74-450a-9a62-37860401e25b-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f1c678a7-236b-44d7-be2e-d71800cfa686-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/fb4b6859-e287-4ea3-87ae-8b675937f95d-attachment.md)",
        "[Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r2/44745623-94d3-4d35-9427-4545c2f8d199-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/a07b8ab2-cb5f-44e9-8dad-69af13b4289d-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/c6a9d26e-d45c-47f7-b36a-7aa69b0462b2-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/23a4a0ed-2325-4ed7-9745-2b5372b029f1-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-011",
      "name": "[TC-SIF-API-011] kitUsesReceivedTemplateVersionAndClosesAfterLatePart",
      "status": "PASS",
      "error": "",
      "trace": "",
      "steps": [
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
          "name": "API Request: POST /api/v1/equipment/kits/specifications [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/equipment/kits/{id}/pending-parts/{partId}/receive [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id}/history [default] → List<Map> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17659 на складі 15583",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17658 на складі 15584",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r2/61a31c82-c52b-4e1f-a92b-0b1b01e97ca5-attachment.md)",
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r2/6f10a377-e9e1-4c54-8453-90a35ee83515-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/87bf10fb-6be6-412b-ae69-a23f710a737c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f9898a14-aa14-46b2-810d-a73ab0592705-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/d5b22dcb-7221-4725-be74-32b5ecef97d6-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/3e93987e-97b9-4bce-939a-ca6fc07290ac-attachment.md)",
        "[KIT_SPECIFICATION_CREATE_VERSION](supplier-invoice-flow-dev-20261208-r2/dcf567d4-8b1e-4fca-90ee-4798c35604fe-attachment.md)",
        "[KIT_RECEIVE_PENDING_PART](supplier-invoice-flow-dev-20261208-r2/2b4218bf-46bc-42af-938e-de6592179875-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/78a90276-15b3-429d-a7e3-84b656feac32-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/c22f7f3b-b970-4724-8b29-48da1daaa599-attachment.md)",
        "[SUPPLIER_INVOICE_HISTORY](supplier-invoice-flow-dev-20261208-r2/a25c2c96-9b44-4b1e-bdde-c2aedbe4b492-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-007",
      "name": "[TC-SIF-UI-007] registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow",
      "status": "FAIL",
      "error": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-list-create\\\"]\")\n    - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices\" navigation to finish...\n    - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=p9qWNzoK_ibQkvRIKJUOg453sRifkoE_TWWYzHyF6q4%3D&…\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-list-create\\\"]\")\n    - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices\" navigation to finish...\n    - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=p9qWNzoK_ibQkvRIKJUOg453sRifkoE_TWWYzHyF6q4%3D&…\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\r\n\tat com.erp.pages.SupplierInvoiceFlowPage.registry(SupplierInvoiceFlowPage.java:14)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow(SupplierInvoiceFlowUiTest.java:170)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15644, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15644, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17692 на складі 15645",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17693 на складі 15645",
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
          "name": "API: Залишок ресурсу 17692 на складі 15646",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17693 на складі 15646",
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
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/cancel [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI: open supplier invoice registry",
          "status": "failed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_CANCEL](supplier-invoice-flow-dev-20261208-r2/21da8d21-7b58-4d9b-b92b-a44a48ab2d7c-attachment.md)",
        "[TC-SIF-UI-007 - failure](supplier-invoice-flow-dev-20261208-r2/888f6855-9b32-479a-a06d-401732671a0a-attachment.png)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/6e3fc2f2-451b-40ec-8a7e-69a50b8492df-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/5e9cbfbd-cd16-4dbb-80f8-fb9aef582e46-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/b9070c25-925b-436c-aa75-1eeff92e3391-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/f6f3d52c-2a33-4462-b30d-06a167833452-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/ea6ae74a-311c-4988-b731-c7fd0774f8a8-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-002",
      "name": "[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether",
      "status": "FAIL",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Отримано\")) to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Frelocation%2Fcreate-input\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=3ITsD7R2lpxmnywKGXJErjjLvtcKF7SqFqV_qspPCaA%3D&…\"\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:628:23)\n    at FrameDispatcher.waitForSelector (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:107:103)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Отримано\")) to be visible\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Frelocation%2Fcreate-input\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=3ITsD7R2lpxmnywKGXJErjjLvtcKF7SqFqV_qspPCaA%3D&…\"\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.waitForSelectorImpl(FrameImpl.java:1060)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.lambda$waitForImpl$8(LocatorImpl.java:634)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.waitForImpl(LocatorImpl.java:634)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.waitFor(LocatorImpl.java:630)\r\n\tat com.microsoft.playwright.Locator.waitFor(Locator.java:5381)\r\n\tat com.erp.pages.RelocationCreateInputPage.waitForLoaded(RelocationCreateInputPage.java:31)\r\n\tat com.erp.pages.InvoiceImportPage.open(InvoiceImportPage.java:14)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.excelPreviewAndReceiveSaveInvoiceTogether(SupplierInvoiceFlowUiTest.java:48)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressContro",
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
          "name": "API: створити дочірню локацію parentId=15636, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15636, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17688 на складі 15637",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17689 на складі 15637",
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
          "name": "API: Залишок ресурсу 17688 на складі 15638",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17689 на складі 15638",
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
          "status": "broken"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-002 - failure](supplier-invoice-flow-dev-20261208-r2/ec76c363-0dbb-44fd-97ab-9ba99e4a41ca-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-004",
      "name": "[TC-SIF-API-004] duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice",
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
          "name": "API Request: GET /api/v1/supplier-invoices/duplicate [default] → Map<String, Object> as ADMIN with query params",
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
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17643 на складі 15555",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17642 на складі 15556",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/037cec0d-880a-43cb-aac8-5e19818e1729-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f5ebd2d5-a6fe-434d-b561-2d8af4809c4e-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/2927e1d3-756a-4f6e-a851-2d4b275e21be-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/3bb12a11-b214-4b40-84a4-42e82de028b6-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/547c97c3-14a1-48b1-9eb8-f148be113b1b-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/76e21248-3c1c-4053-8055-2fa9358f12b8-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-005",
      "name": "[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity",
      "status": "FAIL",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-receive-resources\\\"]\")\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F35\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=gZBda1Kf0SVh4CeQtU3mC243G020PyNfYdcmpPkKQbA%3D&…\"\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-receive-resources\\\"]\")\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F35\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=gZBda1Kf0SVh4CeQtU3mC243G020PyNfYdcmpPkKQbA%3D&…\"\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.receivingFromInvoicePrefillsOnlyOutstandingQuantity(SupplierInvoiceFlowUiTest.java:119)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Tem",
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
          "name": "API: створити дочірню локацію parentId=15640, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15640, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17690 на складі 15641",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17691 на складі 15641",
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
          "name": "API: Залишок ресурсу 17690 на складі 15642",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17691 на складі 15642",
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
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/9af96766-1332-4ab2-b7d1-6bfea42d40f4-attachment.md)",
        "[TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r2/caad867b-6e5f-4427-accb-7331687d37af-attachment.png)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/4141ab0f-6c4b-47f2-ae36-e4f9437f8beb-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/5869f74c-f383-4a24-87e3-22ed422927f1-attachment.md)"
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
          "name": "API: Залишок ресурсу 17650 на складі 15569",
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
          "name": "API: Залишок ресурсу 17651 на складі 15569",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17650 на складі 15570",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/b1e0ad14-bb6a-41ec-a112-b772ec32d4b6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/de2424cb-1c3f-4925-aa23-79e264e4cd7f-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/29c8f59b-7412-45bd-890d-e0f783284a1e-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/33d1d40e-a952-477d-a9d0-9aed04f1db60-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/447a023f-2bfa-429d-badf-799d8bf4061f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-003",
      "name": "[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions",
      "status": "FAIL",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-reopen\\\"]\")\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F40\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=drUNPVAOAGhLEFKfE-Vl2IDHJgxc1UXMdqQAzj9voTU%3D&…\"\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-reopen\\\"]\")\n-     - waiting for\" https://dev.cukerochka.sbs/server/login?redirect=%2Fsupplier-invoices%2F40\" navigation to finish...\n-     - navigated to \"https://auth.dev.faita.army/realms/cukerochka/protocol/openid-connect/auth?response_type=code&client_id=cukerochka-backend&scope=openid%20profile&state=drUNPVAOAGhLEFKfE-Vl2IDHJgxc1UXMdqQAzj9voTU%3D&…\"\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.pages.SupplierInvoiceFlowPage.reopen(SupplierInvoiceFlowPage.java:23)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.reopenedCardSupportsAddingAndRemovingPositions(SupplierInvoiceFlowUiTest.java:72)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceede",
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
          "name": "API: створити дочірню локацію parentId=15648, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15648, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17694 на складі 15649",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17695 на складі 15649",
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
          "name": "API: Залишок ресурсу 17694 на складі 15650",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17695 на складі 15650",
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
          "status": "broken"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/f9ee0410-3131-48c5-bdd3-3e63970c893e-attachment.md)",
        "[TC-SIF-UI-003 - failure](supplier-invoice-flow-dev-20261208-r2/3e9a0fdc-901a-4ef5-8024-334d4d86cf67-attachment.png)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/563bf07b-27ac-4865-8798-239a17330a9c-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/622bb0ec-1c65-40c9-aa22-d4eb2b4e5529-attachment.md)"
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
          "name": "API: створити дочірню локацію parentId=15628, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15628, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17684 на складі 15629",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17685 на складі 15629",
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
          "name": "API: Залишок ресурсу 17684 на складі 15630",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17685 на складі 15630",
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
          "name": "API: Залишок ресурсу 17685 на складі 15629",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17684 на складі 15630",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r2/ef6096d7-6b26-42e8-8d3a-b4cd9bb9bbfc-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/49547842-2e16-42f8-a07c-50f182ac6541-attachment.md)",
        "[TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r2/d2fb11a1-ad0f-4aaa-9d77-17c745fa9327-attachment.png)",
        "[TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r2/ed3f77db-8da4-425e-928e-fe39461cfa26-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-004",
      "name": "[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
      "status": "FAIL",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-submit\\\"]\")\n-     - locator resolved to <button disabled type=\"submit\" data-testid=\"equipment-create-submit\" class=\"flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500\">Зберегти й зіставити</button>\n-   - attempting click action\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-       - waiting 100ms\n-     58 × waiting for element to be visible, enabled and stable\n-        - element is not enabled\n-      - retrying click action\n-        - waiting 500ms\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-11225591096060639853\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-create-submit\\\"]\")\n-     - locator resolved to <button disabled type=\"submit\" data-testid=\"equipment-create-submit\" class=\"flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500\">Зберегти й зіставити</button>\n-   - attempting click action\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-       - waiting 100ms\n-     58 × waiting for element to be visible, enabled and stable\n-        - element is not enabled\n-      - retrying click action\n-        - waiting 500ms\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.lambda$equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation$5(SupplierInvoiceFlowUiTest.java:105)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:128)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForEventWithTimeout(PageImpl.java:535)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponseImpl(PageImpl.java:1584)\r\n\tat com.microsoft.playwright.impl.PageImpl.lambda$waitForResponse$94(PageImpl.java:1576)\r\n\tat com.microsoft.playwright.impl.WaitForEventLogger.lambda$get$0(WaitForEventLogger.java:50)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.WaitForEventLogger.get(WaitForEventLogger.java:41)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withWaitLogging(ChannelOwner.java:87)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1570)\r\n\tat com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1566)\r\n\tat com.microsoft.playwright.Page.waitForResponse(Page.java:8220)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation(SupplierInvoiceFlowUiTest.java:104)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEac",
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
          "name": "API: створити дочірню локацію parentId=15632, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15632, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17686 на складі 15633",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17687 на складі 15633",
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
          "name": "API: Залишок ресурсу 17686 на складі 15634",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17687 на складі 15634",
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
        },
        {
          "name": "API: receive equipment and kits with invoice as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r2/d07a3b30-44a7-4b32-8cec-562b68be6f32-attachment.md)",
        "[TC-SIF-UI-004 — equipment Excel preview before confirmation](supplier-invoice-flow-dev-20261208-r2/6be3caf5-c5f8-4c18-8da6-a5c651e20b8b-attachment.png)",
        "[TC-SIF-UI-004 - failure](supplier-invoice-flow-dev-20261208-r2/ab8e1b58-255b-4f6f-affb-4f9e2c8a29f8-attachment.png)"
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
          "name": "API: Залишок ресурсу 17657 на складі 15579",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17656 на складі 15580",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/a7ea221e-69b1-444a-97ee-c00c736a64c3-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/d984fda1-348d-45b6-965e-951958d2ae2a-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/ab964ae7-0315-4606-a2ea-69ba79623c26-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/612ce847-d036-4de5-aa39-1d739d3db824-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/ae75bc25-57c5-43cb-bb91-ec74d63213cb-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-012",
      "name": "[TC-SIF-API-012] kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart",
      "status": "FAIL",
      "error": "[Response: {\"errors\":[{\"field\":\"kits[0].kits[0].parts[1].received\",\"messages\":[\"Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":\"kits[0].kits[0].parts[1].received\",\"messages\":[\"Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть\"]}]}] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:144)\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.equipmentReceipt(SupplierInvoiceFlowFixture.java:88)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart(SupplierInvoiceFlowApiTest.java:219)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "steps": [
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
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r2/4ed60ec0-aee6-4b4c-befc-c149e611aaee-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-010",
      "name": "[TC-SIF-API-010] equipmentSerialAndAccountingNamePersistWithInvoice",
      "status": "PASS",
      "error": "",
      "trace": "",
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
          "name": "API: Залишок ресурсу 17647 на складі 15562",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17646 на складі 15563",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r2/a219131b-3bcd-4f14-9704-6cfc45114b27-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/82f06cd8-cbe5-479b-9486-dfc5efa6a47a-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/2de546f9-f74e-4f10-95a9-b6964e056075-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-014",
      "name": "[TC-SIF-API-014] serialSelectsOnlyTheRequestedPreviouslyReceivedUnit",
      "status": "PASS",
      "error": "",
      "trace": "",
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
          "name": "API Request: GET /api/v1/equipment/models [default] → EquipmentModelPageResponse as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/suggestions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations [default] → PagedRelocationResponse as ADMIN with query params",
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
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17677 на складі 15614",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17676 на складі 15615",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r2/6773ddf3-45ec-4fe5-bcd3-cbc7e1d60de6-attachment.md)",
        "[SUPPLIER_INVOICE_SUGGESTIONS](supplier-invoice-flow-dev-20261208-r2/17e4381f-f84d-46be-9c2c-2b94c8e4feb7-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/fcbb4585-4ce6-4109-8250-42f88d48ef09-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/3ac48bc4-96a8-4b76-a8b0-495a85d19421-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/a7194a9d-cd18-4caf-873d-efa67a78007e-attachment.md)"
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
          "name": "API: Залишок ресурсу 17669 на складі 15600",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17668 на складі 15601",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/588b52b9-0747-4965-8535-75bbcf003e6c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2fa93a05-0c38-47ca-b115-07dabafe2329-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/70a70c55-2a59-47ca-8ef2-3f28d8b49493-attachment.md)",
        "[SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r2/48d81eab-3d1e-4701-8fd3-cfa237749a61-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/86945378-3591-4d37-b46f-93e6f5eaabfb-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/5f0ed4d3-4eb3-4706-8377-cef122b6343d-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/2f02da8e-d8d9-4c77-ae04-79f80dbce8f2-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-005",
      "name": "[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability",
      "status": "FAIL",
      "error": "[Response: ] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: ] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:144)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability(SupplierInvoiceFlowApiTest.java:78)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/item [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id}/lines/{lineId}/candidates [default] → List<Map> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/698ff9a5-d2dd-44b9-9c84-7ce79d0cbc98-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/6a38dee4-bef8-4bac-8f5b-56082732ac20-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/e21eda6f-2617-4b8c-a4cd-780942cc36da-attachment.md)",
        "[SUPPLIER_INVOICE_IDENTIFY](supplier-invoice-flow-dev-20261208-r2/d2d58e8b-d1b0-44e5-864b-e35002a5b5ba-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/98ef74d5-71a9-4f1d-a41c-dd7144cac9e5-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/e276682d-0f0d-4210-9fa1-dd021081aaf6-attachment.md)",
        "[SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r2/25abc8d9-d891-4aa8-9ea1-bd8a670c55db-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/f97fd0dc-c7db-4795-8d9c-0019ee021d8e-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/3ee100be-e681-4cf5-a7f2-c61f76e09169-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-007",
      "name": "[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "status": "FAIL",
      "error": "[Response: ] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n",
      "trace": "java.lang.AssertionError: [Response: ] \r\nExpecting actual:\r\n  400\r\nto be between:\r\n  [200, 299]\r\n\r\n\tat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:144)\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory(SupplierInvoiceFlowApiTest.java:102)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id}/lines/{lineId}/candidates [default] → List<Map> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/87ae1d12-93d1-49b0-9d14-486dc8cbb024-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r2/e5d9c8ff-f1db-4919-be32-2cc36bfa27c2-attachment.md)",
        "[SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r2/2e37b2e1-703c-4076-a30b-25b41f0aa7d8-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/2fc30351-7e31-4c1a-aeef-efb9a595317f-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/b5035f14-2ab3-4ad4-9526-fdaac10d5593-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-003",
      "name": "[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/enter [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17638 на складі 15548",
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
          "name": "API: Залишок ресурсу 17639 на складі 15548",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17638 на складі 15549",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/e5d3ec5e-bfec-4c0a-a9da-b8d51fa473bf-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/92f77a26-858f-46b4-a42b-b37a1e1fffdc-attachment.md)",
        "[SUPPLIER_INVOICE_ENTER](supplier-invoice-flow-dev-20261208-r2/4c4d962a-475e-46fb-ab19-4ac0d53908d6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/b8aab791-c825-452f-b297-6ee3ad5bc24c-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/ea1e3d5f-7680-44e0-bcea-a4ae9801489e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/2e82cbba-6edc-49cb-80ef-cc03a59c2494-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/f7b8386c-82d1-4aad-b7ff-8cb0bd972a43-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/5124b3a7-7f6a-4c22-a78e-ee2ecf6128ba-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/4a86ea98-5186-4903-b4f9-499090729477-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-008",
      "name": "[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ANONYMOUS",
          "status": "passed"
        },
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
          "name": "Ensure access grants for user 1e7cfc61-d7d3-4827-91f8-b7a2b431ccf3",
          "status": "passed"
        },
        {
          "name": "Ensure kind-filtered access grants for user 1e7cfc61-d7d3-4827-91f8-b7a2b431ccf3",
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
          "name": "Get access grants for user 1e7cfc61-d7d3-4827-91f8-b7a2b431ccf3",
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
          "name": "Get access grants for user 1e7cfc61-d7d3-4827-91f8-b7a2b431ccf3",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/cancel [default] → Map<String, Object> as DYNAMIC_LOCATION_OWNER",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/1892113d-0ac4-400b-be77-1c10f233ffa2-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/5dabb6d3-5a58-4895-ba1e-761f177b3811-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/4a25a036-c3f8-49e9-acdc-5df1893a8c49-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/df8aa27f-a1e1-40a1-bd7d-1cf0e20c5896-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r2/22440254-74aa-4216-a3ab-4c669dccc4bd-attachment.md)"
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
          "name": "API: Залишок ресурсу 17635 на складі 15541",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17634 на складі 15542",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Duplicate creation race](supplier-invoice-flow-dev-20261208-r2/02e827be-eef4-4934-be84-54d05c10c9f5-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r2/88484a7b-2ee8-44d4-a87a-b10cd7d8dc5c-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r2/f2f80863-161a-4373-86cc-c803a12c88fc-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r2/83da5a93-82f6-4a50-9a09-f03f10ab98bb-attachment.md)"
      ]
    }
  ]
}
```

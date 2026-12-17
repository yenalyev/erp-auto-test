# supplier-invoice-manual-sum-dev-20261214-r1 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '14', 'passed': '13', 'failed': '1', 'skipped': '0'}`. Allure test counts: `{'PASS': 13, 'FAIL': 1}`. Configuration failures: 0.

## TC-SIF-UI-013 — PASS

[TC-SIF-UI-013] automaticSumRecalculatesThroughUiAndAfterReopen

- [TC-SIF-UI-013 — automatic sum after quantity change](supplier-invoice-manual-sum-dev-20261214-r1/306429a4-554f-4bbe-ba72-6ed36864a037-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/f1fe02f3-6d50-4dff-ab8f-5056f17fdb96-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d972cf1c-e5a6-4fa1-8054-a52367521e9b-attachment.md)
- [TC-SIF-UI-013 — automatic mode retained after reopen](supplier-invoice-manual-sum-dev-20261214-r1/3bd1a8f5-bc3e-4ec2-b80c-dd368a715326-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/c6b41391-a7fd-44b9-a7ac-e57678e2b4a7-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/c73bfe19-59e0-476c-bdfe-2ec9d1b3c293-attachment.md)
- [TC-SIF-UI-013 - final state](supplier-invoice-manual-sum-dev-20261214-r1/122e393e-20a9-4ecb-a814-73dae7238dc9-attachment.png)

## TC-SIF-API-017 — PASS

[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/da3321e8-dad7-40ce-b09a-906cff7992ab-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/8e524fd4-70a6-4960-88c1-a4a6b85ae0d2-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ee9a7380-7eaa-493f-8ed6-8673c53c5cd0-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/b82e92b0-b15c-446b-b71a-1c33d14f7013-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/865cb0d7-0995-40da-86a7-dfbf62327404-attachment.md)

## TC-SIF-UI-014 — FAIL

[TC-SIF-UI-014] positionsDialogSavesManualSumWithoutPrice

```
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-12744112705855170818\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12744112705855170818\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12744112705855170818\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-12744112705855170818\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-12744112705855170818\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for locator("internal:attr=[data-testid=\"supplier-invoice-edit-lines\"]")

```

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/4e449c10-af82-40a5-80d1-5c871d9ddc8f-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/3dfc19d1-a8ae-49ec-9e5b-ddb0dd656dc4-attachment.md)
- [TC-SIF-UI-014 - failure](supplier-invoice-manual-sum-dev-20261214-r1/8744e866-a3d0-4732-963a-02d4fbd3920c-attachment.png)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/e422bced-7f8c-475e-8c35-97c0496d0628-attachment.md)

## TC-SIF-API-021 — PASS

[TC-SIF-API-021] manualSumWithoutPriceSurvivesCreateAndFullEdit

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7f7106fc-cf0e-418a-9730-c77d54700a34-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/5dc28b7f-3ff9-490b-8f67-00ab14c34397-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/86d89985-d160-4598-9cb7-763e24d00fd4-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9048b011-5699-4f6c-b537-aa796c0f3ee2-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/df9a3e4f-f4e6-4cd4-bd6e-656dbcc6e0ac-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/60d405f9-63f5-40a0-92a7-b918efeefe03-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9d21a26c-9801-4744-85c5-4e95c873c245-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/87c662bd-da4d-41bf-a861-77e82188517e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/e392fa2b-be58-4449-8f61-0fae65d1ea4c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/803ea7b7-7377-473d-9756-ffd9d8f2729b-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/4efe79d1-d1b7-4366-8dec-d3ead380717c-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/e59a17da-4c87-41da-aebb-0e67119f83da-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/868c6e43-4385-462b-a5b2-f40e04a5932f-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/d211990a-8cb7-450c-85da-ce356f805692-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0760a196-3a70-46a9-b9e7-53c2b63f6ad8-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/6ef885ec-72a7-4e41-a869-8369be812a7f-attachment.md)

## TC-SIF-API-020 — PASS

[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/f4f32e83-74e6-4f17-90a4-b297afcd31bb-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/61466e47-251d-4275-bf5c-4aabb7f29694-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0416fe02-e47f-4d70-a6c9-510b4436df2e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/3eb617b6-68c9-415e-bd2a-65501c6b0f97-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/2e743c4c-2799-4d09-85bc-d9d873387d10-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b4a1f48e-754d-489f-aea2-2f98cf733366-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ce89a102-7496-436d-b0fa-d632e3b3562e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b947783c-0d36-44b6-99a5-13872b2853c6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/221b4de2-b395-43e9-956b-0a9f05150b14-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/a872e42b-bf98-4641-815d-024a493ba685-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/a4cf0f0d-256b-4ad7-9972-e2e608ce8f54-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/beb9e180-bcec-4354-a8ca-f050a8623ce2-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0a193942-7ce1-4c47-aecf-c2cfdbc690c1-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/86d2111d-be1d-4bf7-8a4d-1ad8b19ddd24-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d32a2cc7-bae0-4118-98d9-d5913a588dc2-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/81c49e96-5934-4082-b6e7-2f39eb56f3bd-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/1f1616c2-b431-4f9e-84ac-cad6bf2ad7e7-attachment.md)
- [Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/51bc627d-cbc9-45e8-b6ab-e45498f32c25-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/44471c96-9d24-460b-b898-880ff564f4e6-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d46081a4-3484-45bb-bf82-61218dad6797-attachment.md)

## TC-SIF-API-019 — PASS

[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/43642948-8054-4c2e-a1ff-6d17c1c49eb8-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/43461566-2631-481d-b897-116e850960ad-attachment.md)

## TC-SIF-UI-010 — PASS

[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/551c0090-2e7b-4663-8866-da4a463c4bdc-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/472a7732-937a-4157-93c9-4b3bbda6191c-attachment.md)
- [TC-SIF-UI-010 — document columns before editing](supplier-invoice-manual-sum-dev-20261214-r1/9587c606-8491-4b01-87db-6a2fb62395d2-attachment.png)
- [TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-manual-sum-dev-20261214-r1/2615e080-8af9-4cad-9699-e6e55260416c-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/07dcdbb4-9f74-44ac-9659-4565cf7c8c8b-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/4ea77664-53e4-470e-b516-e526502d2219-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/b9f32d24-c150-48ab-b8d3-8e3d8d6fa693-attachment.md)
- [TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-manual-sum-dev-20261214-r1/05b27c80-a87d-4f1c-9807-173eabac9e19-attachment.png)
- [TC-SIF-UI-010 - final state](supplier-invoice-manual-sum-dev-20261214-r1/66d87337-d316-4bd5-98fc-0de588b76799-attachment.png)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d2240c82-80f1-4723-acda-8743e28da2cb-attachment.md)
- [Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/b72120f5-2bac-4553-ada7-10f5f1d58737-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/8f87ab0a-dd3d-48ac-b35e-f3f0e5bc536a-attachment.md)

## TC-SIF-UI-009 — PASS

[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen

- [TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-manual-sum-dev-20261214-r1/40dc90a7-2883-4ac4-98da-91d8f38fc4fd-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b154886a-802d-4e00-865d-f8d91505c2fe-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/97362ed1-edf9-41c2-bf30-90f335a73beb-attachment.md)
- [TC-SIF-UI-009 — manually entered sum after reopening](supplier-invoice-manual-sum-dev-20261214-r1/ba7e4084-4b46-42c3-a76c-2cfd61377914-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/62adeb60-bb93-4527-b41e-8748672cdd34-attachment.md)
- [TC-SIF-UI-009 — manual priority after persisted replay](supplier-invoice-manual-sum-dev-20261214-r1/31eae5d5-e1dc-483d-9de3-a771dfa66a60-attachment.png)
- [TC-SIF-UI-009 - final state](supplier-invoice-manual-sum-dev-20261214-r1/f820378a-9353-4f4c-be3a-9132247c5a91-attachment.png)

## TC-SIF-UI-012 — PASS

[TC-SIF-UI-012] manualSumWithoutPricePersistsAcrossUiCreateAndEdit

- [TC-SIF-UI-012 — manual sum without price before create](supplier-invoice-manual-sum-dev-20261214-r1/ca37ab65-6d00-40a1-ace8-b56f7ea7919d-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/368292a8-a963-4334-96a5-a3e4537dfca0-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/5e1a3c43-7abb-467c-a86d-6533f67638dd-attachment.md)
- [TC-SIF-UI-012 — edit manual sum with price still empty](supplier-invoice-manual-sum-dev-20261214-r1/b02925a5-338f-415b-b80d-ee0ad24f56a5-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/651da81d-885d-4dcc-abda-74ee03690c1e-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/896466e3-e0a7-4d00-9928-d215f2de5427-attachment.md)
- [TC-SIF-UI-012 — reopened edit preserves empty price and manual sum](supplier-invoice-manual-sum-dev-20261214-r1/453ebba0-8c12-4a6b-ab7a-478cf5ae1e59-attachment.png)
- [TC-SIF-UI-012 - final state](supplier-invoice-manual-sum-dev-20261214-r1/d8916b2f-e5d1-4a62-808f-2ba4328a5e78-attachment.png)

## TC-SIF-API-023 — PASS

[TC-SIF-API-023] positionsManualSumWithoutPricePreservesCoverageAndSibling

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/dca92e5e-cf48-4a22-8c3b-f1e2470babe7-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/a88b6d20-fbec-4d94-8a46-82dd95ff0b2b-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7747fce9-a98c-4f8d-b52e-6fc7a37c940c-attachment.md)
- [SUPPLIER_INVOICE_POSITIONS](supplier-invoice-manual-sum-dev-20261214-r1/7c4fbb21-a233-4bc6-a605-7eb4b8d795ad-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/55bc4a70-bb5a-4e48-a47f-a8d142b6e27c-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/da44f8a5-bafe-40d8-86d4-b97da9029e12-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/275eaa44-7a39-4c87-ac8d-c0033b2cd93f-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/0c07813d-5f84-424e-a12f-f8e7cf4a9be8-attachment.md)
- [Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/425a9224-0043-427c-bd16-0eeca4c36a6b-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/57f5005d-90b3-4c13-900e-da75ea724290-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/09300e31-504e-4401-9f54-02922ffc6a1b-attachment.md)

## TC-SIF-API-016 — PASS

[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0c954677-529f-4662-952d-f293e9f78093-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/fe5317c2-8e5f-4323-9f57-376ed490e520-attachment.md)

## TC-SIF-API-018 — PASS

[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/06fd79fe-a7be-4b5b-91e8-70f6c40f9cd2-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/0fc1c9e2-8a1b-45b7-bad5-a873ffe56086-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/50a3a7fa-73be-4b20-92da-a26e16b4bcf7-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/2f093e64-213d-4035-b0dc-4efa93611edc-attachment.md)
- [SUPPLIER_INVOICE_POSITIONS](supplier-invoice-manual-sum-dev-20261214-r1/416d7c42-292e-41e7-b655-6e414c711b2b-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/cc0f1301-2282-4863-b15d-51e9bb9d932a-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/7997b2c0-09d6-43f9-830f-d860781d8d30-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/11eeb897-758e-4cec-9bf9-4780d445abe8-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/ebde8159-55c3-4a15-848e-3c3682284bf6-attachment.md)
- [Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/fdfcc7ac-3ecf-4e72-80a2-9a5e7b0ae9b2-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d0af6d52-0636-4dce-a237-1bf5a4e7a786-attachment.md)

## TC-SIF-UI-011 — PASS

[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi

- [TC-SIF-UI-011 — optional fields left blank](supplier-invoice-manual-sum-dev-20261214-r1/60e315e9-80de-4569-96ec-bb318411f8d3-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7a6cdcdf-13d5-4af9-8840-e5c2c6e88bdd-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ed8e2d0a-1df0-4a16-b017-a4de80453730-attachment.md)
- [TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-manual-sum-dev-20261214-r1/f652a539-5533-46bc-8b99-fe0f91f5e0e9-attachment.png)
- [TC-SIF-UI-011 - final state](supplier-invoice-manual-sum-dev-20261214-r1/4aff36a6-1670-4496-96f3-1468463a8f25-attachment.png)

## TC-SIF-API-022 — PASS

[TC-SIF-API-022] automaticSumUpdatesUntilManualOverrideIsSaved

- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/66af62ba-dfe0-4a51-8be1-8690bc7e6768-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7aae80c6-05ba-4482-a477-a5c99b592bf9-attachment.md)
- [Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/c842559b-ba70-40f2-bf30-2b613bb951e6-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/f466bc1c-cbba-4230-9a3c-939cc10c9131-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/ce92eadf-6ef3-4cbe-bdaf-8f8d5481d875-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/16f214b7-007a-4544-b6fc-cf8e37d24625-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d3d1fb9d-d4d2-4d8b-a613-bb183e73ea81-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/c2970abc-eff5-4819-bcc0-aba94a04c6a1-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9bd34b86-4049-470c-b0e4-9899bd8024e2-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/1e3a4c47-62f8-4bf0-990a-4f2d48795d57-attachment.md)
- [SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/782c1cc6-13e2-4197-b3b8-5996e0497d1f-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/fab49992-e863-46a5-999e-38315338c4bd-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/8c4af68a-d773-4d3b-9dd5-378ebe50b257-attachment.md)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "14",
    "passed": "13",
    "failed": "1",
    "skipped": "0"
  },
  "counts": {
    "PASS": 13,
    "FAIL": 1
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-013",
      "name": "[TC-SIF-UI-013] automaticSumRecalculatesThroughUiAndAfterReopen",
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
          "name": "API: створити дочірню локацію parentId=16298, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16298, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18018 на складі 16299",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18019 на складі 16299",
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
          "name": "API: Залишок ресурсу 18018 на складі 16300",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18019 на складі 16300",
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
          "name": "UI save edited invoice, wait for successful response and editor close",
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
          "name": "API: Залишок ресурсу 18018 на складі 16299",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18019 на складі 16299",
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
          "name": "API: Залишок ресурсу 18018 на складі 16300",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18019 на складі 16300",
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
          "name": "API: Залишок ресурсу 18019 на складі 16299",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18018 на складі 16300",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-013 — automatic sum after quantity change](supplier-invoice-manual-sum-dev-20261214-r1/306429a4-554f-4bbe-ba72-6ed36864a037-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/f1fe02f3-6d50-4dff-ab8f-5056f17fdb96-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d972cf1c-e5a6-4fa1-8054-a52367521e9b-attachment.md)",
        "[TC-SIF-UI-013 — automatic mode retained after reopen](supplier-invoice-manual-sum-dev-20261214-r1/3bd1a8f5-bc3e-4ec2-b80c-dd368a715326-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/c6b41391-a7fd-44b9-a7ac-e57678e2b4a7-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/c73bfe19-59e0-476c-bdfe-2ec9d1b3c293-attachment.md)",
        "[TC-SIF-UI-013 - final state](supplier-invoice-manual-sum-dev-20261214-r1/122e393e-20a9-4ecb-a814-73dae7238dc9-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-017",
      "name": "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated",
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
          "name": "API: Залишок ресурсу 18010 на складі 16283",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18011 на складі 16283",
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
          "name": "API: Залишок ресурсу 18010 на складі 16284",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18011 на складі 16284",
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
          "name": "API: Залишок ресурсу 18011 на складі 16283",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18010 на складі 16284",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/da3321e8-dad7-40ce-b09a-906cff7992ab-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/8e524fd4-70a6-4960-88c1-a4a6b85ae0d2-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ee9a7380-7eaa-493f-8ed6-8673c53c5cd0-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/b82e92b0-b15c-446b-b71a-1c33d14f7013-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/865cb0d7-0995-40da-86a7-dfbf62327404-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-014",
      "name": "[TC-SIF-UI-014] positionsDialogSavesManualSumWithoutPrice",
      "status": "FAIL",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-edit-lines\\\"]\")\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"supplier-invoice-edit-lines\\\"]\")\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.positionsDialogSavesManualSumWithoutPrice(SupplierInvoiceFlowUiTest.java:97)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-12744112705855170818\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30",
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
          "name": "API: створити дочірню локацію parentId=16318, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16318, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18028 на складі 16319",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18029 на складі 16319",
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
          "name": "API: Залишок ресурсу 18028 на складі 16320",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18029 на складі 16320",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/4e449c10-af82-40a5-80d1-5c871d9ddc8f-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/3dfc19d1-a8ae-49ec-9e5b-ddb0dd656dc4-attachment.md)",
        "[TC-SIF-UI-014 - failure](supplier-invoice-manual-sum-dev-20261214-r1/8744e866-a3d0-4732-963a-02d4fbd3920c-attachment.png)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/e422bced-7f8c-475e-8c35-97c0496d0628-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-021",
      "name": "[TC-SIF-API-021] manualSumWithoutPriceSurvivesCreateAndFullEdit",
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
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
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
          "name": "API: Залишок ресурсу 18012 на складі 16287",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18013 на складі 16287",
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
          "name": "API: Залишок ресурсу 18012 на складі 16288",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18013 на складі 16288",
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
          "name": "API: Залишок ресурсу 18013 на складі 16287",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18012 на складі 16288",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7f7106fc-cf0e-418a-9730-c77d54700a34-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/5dc28b7f-3ff9-490b-8f67-00ab14c34397-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/86d89985-d160-4598-9cb7-763e24d00fd4-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9048b011-5699-4f6c-b537-aa796c0f3ee2-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/df9a3e4f-f4e6-4cd4-bd6e-656dbcc6e0ac-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/60d405f9-63f5-40a0-92a7-b918efeefe03-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9d21a26c-9801-4744-85c5-4e95c873c245-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/87c662bd-da4d-41bf-a861-77e82188517e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/e392fa2b-be58-4449-8f61-0fae65d1ea4c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/803ea7b7-7377-473d-9756-ffd9d8f2729b-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/4efe79d1-d1b7-4366-8dec-d3ead380717c-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/e59a17da-4c87-41da-aebb-0e67119f83da-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/868c6e43-4385-462b-a5b2-f40e04a5932f-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/d211990a-8cb7-450c-85da-ce356f805692-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0760a196-3a70-46a9-b9e7-53c2b63f6ad8-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/6ef885ec-72a7-4e41-a869-8369be812a7f-attachment.md)"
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
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18004 на складі 16271",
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
          "name": "API: Залишок ресурсу 18005 на складі 16271",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18004 на складі 16272",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/f4f32e83-74e6-4f17-90a4-b297afcd31bb-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/61466e47-251d-4275-bf5c-4aabb7f29694-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0416fe02-e47f-4d70-a6c9-510b4436df2e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/3eb617b6-68c9-415e-bd2a-65501c6b0f97-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/2e743c4c-2799-4d09-85bc-d9d873387d10-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b4a1f48e-754d-489f-aea2-2f98cf733366-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ce89a102-7496-436d-b0fa-d632e3b3562e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b947783c-0d36-44b6-99a5-13872b2853c6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/221b4de2-b395-43e9-956b-0a9f05150b14-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/a872e42b-bf98-4641-815d-024a493ba685-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/a4cf0f0d-256b-4ad7-9972-e2e608ce8f54-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/beb9e180-bcec-4354-a8ca-f050a8623ce2-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0a193942-7ce1-4c47-aecf-c2cfdbc690c1-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/86d2111d-be1d-4bf7-8a4d-1ad8b19ddd24-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d32a2cc7-bae0-4118-98d9-d5913a588dc2-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/81c49e96-5934-4082-b6e7-2f39eb56f3bd-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/1f1616c2-b431-4f9e-84ac-cad6bf2ad7e7-attachment.md)",
        "[Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/51bc627d-cbc9-45e8-b6ab-e45498f32c25-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/44471c96-9d24-460b-b898-880ff564f4e6-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d46081a4-3484-45bb-bf82-61218dad6797-attachment.md)"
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
          "name": "API: Залишок ресурсу 18014 на складі 16291",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18015 на складі 16291",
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
          "name": "API: Залишок ресурсу 18014 на складі 16292",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18015 на складі 16292",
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
          "name": "API: Залишок ресурсу 18015 на складі 16291",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18014 на складі 16292",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/43642948-8054-4c2e-a1ff-6d17c1c49eb8-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/43461566-2631-481d-b897-116e850960ad-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-010",
      "name": "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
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
          "name": "API: створити дочірню локацію parentId=16306, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16306, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18022 на складі 16307",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18023 на складі 16307",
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
          "name": "API: Залишок ресурсу 18022 на складі 16308",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18023 на складі 16308",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18022 на складі 16307",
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
          "name": "API: Залишок ресурсу 18023 на складі 16307",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18022 на складі 16308",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/551c0090-2e7b-4663-8866-da4a463c4bdc-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/472a7732-937a-4157-93c9-4b3bbda6191c-attachment.md)",
        "[TC-SIF-UI-010 — document columns before editing](supplier-invoice-manual-sum-dev-20261214-r1/9587c606-8491-4b01-87db-6a2fb62395d2-attachment.png)",
        "[TC-SIF-UI-010 — document fields edited through UI](supplier-invoice-manual-sum-dev-20261214-r1/2615e080-8af9-4cad-9699-e6e55260416c-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/07dcdbb4-9f74-44ac-9659-4565cf7c8c8b-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/4ea77664-53e4-470e-b516-e526502d2219-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/b9f32d24-c150-48ab-b8d3-8e3d8d6fa693-attachment.md)",
        "[TC-SIF-UI-010 — persisted document fields after reload](supplier-invoice-manual-sum-dev-20261214-r1/05b27c80-a87d-4f1c-9807-173eabac9e19-attachment.png)",
        "[TC-SIF-UI-010 - final state](supplier-invoice-manual-sum-dev-20261214-r1/66d87337-d316-4bd5-98fc-0de588b76799-attachment.png)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d2240c82-80f1-4723-acda-8743e28da2cb-attachment.md)",
        "[Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/b72120f5-2bac-4553-ada7-10f5f1d58737-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/8f87ab0a-dd3d-48ac-b35e-f3f0e5bc536a-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-009",
      "name": "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen",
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
          "name": "API: створити дочірню локацію parentId=16310, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16310, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18024 на складі 16311",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18025 на складі 16311",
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
          "name": "API: Залишок ресурсу 18024 на складі 16312",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18025 на складі 16312",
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
          "name": "UI: open supplier invoice registry",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "UI save edited invoice, wait for successful response and editor close",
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
          "name": "API: Залишок ресурсу 18024 на складі 16311",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18025 на складі 16311",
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
          "name": "API: Залишок ресурсу 18024 на складі 16312",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18025 на складі 16312",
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
          "name": "API: Залишок ресурсу 18025 на складі 16311",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18024 на складі 16312",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-009 — all fields before manual sum entry](supplier-invoice-manual-sum-dev-20261214-r1/40dc90a7-2883-4ac4-98da-91d8f38fc4fd-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/b154886a-802d-4e00-865d-f8d91505c2fe-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/97362ed1-edf9-41c2-bf30-90f335a73beb-attachment.md)",
        "[TC-SIF-UI-009 — manually entered sum after reopening](supplier-invoice-manual-sum-dev-20261214-r1/ba7e4084-4b46-42c3-a76c-2cfd61377914-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/62adeb60-bb93-4527-b41e-8748672cdd34-attachment.md)",
        "[TC-SIF-UI-009 — manual priority after persisted replay](supplier-invoice-manual-sum-dev-20261214-r1/31eae5d5-e1dc-483d-9de3-a771dfa66a60-attachment.png)",
        "[TC-SIF-UI-009 - final state](supplier-invoice-manual-sum-dev-20261214-r1/f820378a-9353-4f4c-be3a-9132247c5a91-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-012",
      "name": "[TC-SIF-UI-012] manualSumWithoutPricePersistsAcrossUiCreateAndEdit",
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
          "name": "API: створити дочірню локацію parentId=16314, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16314, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18026 на складі 16315",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18027 на складі 16315",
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
          "name": "API: Залишок ресурсу 18026 на складі 16316",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18027 на складі 16316",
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
          "name": "UI save edited invoice, wait for successful response and editor close",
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
          "name": "API: Залишок ресурсу 18026 на складі 16315",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18027 на складі 16315",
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
          "name": "API: Залишок ресурсу 18026 на складі 16316",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18027 на складі 16316",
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
          "name": "API: Залишок ресурсу 18027 на складі 16315",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18026 на складі 16316",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-012 — manual sum without price before create](supplier-invoice-manual-sum-dev-20261214-r1/ca37ab65-6d00-40a1-ace8-b56f7ea7919d-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/368292a8-a963-4334-96a5-a3e4537dfca0-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/5e1a3c43-7abb-467c-a86d-6533f67638dd-attachment.md)",
        "[TC-SIF-UI-012 — edit manual sum with price still empty](supplier-invoice-manual-sum-dev-20261214-r1/b02925a5-338f-415b-b80d-ee0ad24f56a5-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/651da81d-885d-4dcc-abda-74ee03690c1e-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/896466e3-e0a7-4d00-9928-d215f2de5427-attachment.md)",
        "[TC-SIF-UI-012 — reopened edit preserves empty price and manual sum](supplier-invoice-manual-sum-dev-20261214-r1/453ebba0-8c12-4a6b-ab7a-478cf5ae1e59-attachment.png)",
        "[TC-SIF-UI-012 - final state](supplier-invoice-manual-sum-dev-20261214-r1/d8916b2f-e5d1-4a62-808f-2ba4328a5e78-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-023",
      "name": "[TC-SIF-API-023] positionsManualSumWithoutPricePreservesCoverageAndSibling",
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
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/positions [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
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
          "name": "API: Залишок ресурсу 18016 на складі 16295",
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
          "name": "API: Залишок ресурсу 18017 на складі 16295",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18016 на складі 16296",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/dca92e5e-cf48-4a22-8c3b-f1e2470babe7-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/a88b6d20-fbec-4d94-8a46-82dd95ff0b2b-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7747fce9-a98c-4f8d-b52e-6fc7a37c940c-attachment.md)",
        "[SUPPLIER_INVOICE_POSITIONS](supplier-invoice-manual-sum-dev-20261214-r1/7c4fbb21-a233-4bc6-a605-7eb4b8d795ad-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/55bc4a70-bb5a-4e48-a47f-a8d142b6e27c-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/da44f8a5-bafe-40d8-86d4-b97da9029e12-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/275eaa44-7a39-4c87-ac8d-c0033b2cd93f-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/0c07813d-5f84-424e-a12f-f8e7cf4a9be8-attachment.md)",
        "[Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/425a9224-0043-427c-bd16-0eeca4c36a6b-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/57f5005d-90b3-4c13-900e-da75ea724290-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/09300e31-504e-4401-9f54-02922ffc6a1b-attachment.md)"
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
          "name": "API: Залишок ресурсу 18006 на складі 16275",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18007 на складі 16275",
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
          "name": "API: Залишок ресурсу 18006 на складі 16276",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18007 на складі 16276",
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
          "name": "API: Залишок ресурсу 18007 на складі 16275",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18006 на складі 16276",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/0c954677-529f-4662-952d-f293e9f78093-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/fe5317c2-8e5f-4323-9f57-376ed490e520-attachment.md)"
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
          "name": "API: Залишок ресурсу 18008 на складі 16279",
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
          "name": "API: Залишок ресурсу 18009 на складі 16279",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18008 на складі 16280",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/06fd79fe-a7be-4b5b-91e8-70f6c40f9cd2-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-manual-sum-dev-20261214-r1/0fc1c9e2-8a1b-45b7-bad5-a873ffe56086-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/50a3a7fa-73be-4b20-92da-a26e16b4bcf7-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/2f093e64-213d-4035-b0dc-4efa93611edc-attachment.md)",
        "[SUPPLIER_INVOICE_POSITIONS](supplier-invoice-manual-sum-dev-20261214-r1/416d7c42-292e-41e7-b655-6e414c711b2b-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/cc0f1301-2282-4863-b15d-51e9bb9d932a-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-manual-sum-dev-20261214-r1/7997b2c0-09d6-43f9-830f-d860781d8d30-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/11eeb897-758e-4cec-9bf9-4780d445abe8-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/ebde8159-55c3-4a15-848e-3c3682284bf6-attachment.md)",
        "[Receive resource](supplier-invoice-manual-sum-dev-20261214-r1/fdfcc7ac-3ecf-4e72-80a2-9a5e7b0ae9b2-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/d0af6d52-0636-4dce-a237-1bf5a4e7a786-attachment.md)"
      ]
    },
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
          "name": "API: створити дочірню локацію parentId=16302, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=16302, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 18020 на складі 16303",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18021 на складі 16303",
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
          "name": "API: Залишок ресурсу 18020 на складі 16304",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18021 на складі 16304",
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
          "name": "API: Залишок ресурсу 18020 на складі 16303",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18021 на складі 16303",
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
          "name": "API: Залишок ресурсу 18020 на складі 16304",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18021 на складі 16304",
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
          "name": "API: Залишок ресурсу 18021 на складі 16303",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18020 на складі 16304",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-011 — optional fields left blank](supplier-invoice-manual-sum-dev-20261214-r1/60e315e9-80de-4569-96ec-bb318411f8d3-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7a6cdcdf-13d5-4af9-8840-e5c2c6e88bdd-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/ed8e2d0a-1df0-4a16-b017-a4de80453730-attachment.md)",
        "[TC-SIF-UI-011 — reopened invoice with empty optional fields](supplier-invoice-manual-sum-dev-20261214-r1/f652a539-5533-46bc-8b99-fe0f91f5e0e9-attachment.png)",
        "[TC-SIF-UI-011 - final state](supplier-invoice-manual-sum-dev-20261214-r1/4aff36a6-1670-4496-96f3-1468463a8f25-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-022",
      "name": "[TC-SIF-API-022] automaticSumUpdatesUntilManualOverrideIsSaved",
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
          "name": "GET verifies automatic sum and absence of manual override",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies automatic sum and absence of manual override",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "Edit invoice using the full UI-shaped snapshot and verify accepted response",
          "status": "passed"
        },
        {
          "name": "Restore full editable invoice snapshot from GET, retaining manual sum and nullable price",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET verifies persisted manual sum=99.99 and expected nullable price",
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
          "name": "API: Залишок ресурсу 18002 на складі 16267",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18003 на складі 16267",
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
          "name": "API: Залишок ресурсу 18002 на складі 16268",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18003 на складі 16268",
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
          "name": "API: Залишок ресурсу 18003 на складі 16267",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 18002 на складі 16268",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/66af62ba-dfe0-4a51-8be1-8690bc7e6768-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/7aae80c6-05ba-4482-a477-a5c99b592bf9-attachment.md)",
        "[Create invoice](supplier-invoice-manual-sum-dev-20261214-r1/c842559b-ba70-40f2-bf30-2b613bb951e6-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/f466bc1c-cbba-4230-9a3c-939cc10c9131-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/ce92eadf-6ef3-4cbe-bdaf-8f8d5481d875-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/16f214b7-007a-4544-b6fc-cf8e37d24625-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/d3d1fb9d-d4d2-4d8b-a613-bb183e73ea81-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/c2970abc-eff5-4819-bcc0-aba94a04c6a1-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/9bd34b86-4049-470c-b0e4-9899bd8024e2-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/1e3a4c47-62f8-4bf0-990a-4f2d48795d57-attachment.md)",
        "[SUPPLIER_INVOICE_UPDATE](supplier-invoice-manual-sum-dev-20261214-r1/782c1cc6-13e2-4197-b3b8-5996e0497d1f-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/fab49992-e863-46a5-999e-38315338c4bd-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-manual-sum-dev-20261214-r1/8c4af68a-d773-4d3b-9dd5-378ebe50b257-attachment.md)"
      ]
    }
  ]
}
```

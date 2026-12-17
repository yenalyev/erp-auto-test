# supplier-invoice-flow-dev-20261208-r3 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '10', 'passed': '8', 'failed': '2', 'skipped': '0'}`. Allure test counts: `{'PASS': 8, 'FAIL': 2}`. Configuration failures: 0.

## TC-SIF-UI-004 — PASS

[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation

- [Equipment receipt](supplier-invoice-flow-dev-20261208-r3/29073759-5751-451a-8cb8-a5e1497d85b3-attachment.md)
- [TC-SIF-UI-004 — equipment Excel preview before confirmation](supplier-invoice-flow-dev-20261208-r3/a7cd871c-0a20-4c9c-87a3-0a40cef2f070-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/6ea58401-6685-4d5c-9ae1-af123cc0be2f-attachment.md)
- [TC-SIF-UI-004 - final state](supplier-invoice-flow-dev-20261208-r3/9a916f56-70d5-46e0-8545-2b130c4a72ee-attachment.png)

## TC-SIF-UI-003 — PASS

[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/8274b605-2532-4439-80b5-0ab1e4c8575c-attachment.md)
- [TC-SIF-UI-003 — adding to reopened invoice](supplier-invoice-flow-dev-20261208-r3/4c2f3298-ad2f-4ed7-b08e-ed21e5a4115a-attachment.png)
- [TC-SIF-UI-003 — deleted matched position releases quantity](supplier-invoice-flow-dev-20261208-r3/b39b3dde-6748-4d28-b66f-49083883d73a-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/e1792372-c126-4269-922b-54ffc885b9fa-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/f8c136d5-6d0f-41a7-8b79-58c68447c584-attachment.md)
- [TC-SIF-UI-003 - final state](supplier-invoice-flow-dev-20261208-r3/7a6d9b84-92da-4060-af41-d27946f7fda7-attachment.png)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/c352e600-0905-42d1-b797-d9e1123362ad-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/d3b5b83f-4135-43e8-9a15-18b14909c104-attachment.md)

## TC-SIF-API-005 — PASS

[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/801f7be2-c7e9-4025-b339-337912b98d1d-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/45dd8ce4-f950-4b72-b0eb-f632c25ec4ff-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/2c979a2c-8ad9-4d32-991e-9c0b9e11ab24-attachment.md)
- [SUPPLIER_INVOICE_IDENTIFY](supplier-invoice-flow-dev-20261208-r3/86f3625a-e1dd-4902-89d9-2edce3a9459a-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/51f6e783-090f-426b-851b-957c90ec4cc7-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/0a83595c-d16e-4f7d-8e63-7e13d4972c95-attachment.md)
- [SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/4e74fd46-b1a7-4760-b65a-a817ad912afb-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9801c7be-1679-42cf-a6e4-fd03a81af6ce-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/375fbef0-98c1-481b-9ade-d57e3c9dd811-attachment.md)
- [SUPPLIER_INVOICE_UNLINK](supplier-invoice-flow-dev-20261208-r3/3c5f0b96-ac83-4702-b16d-541e1429e871-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9d6c6a47-aea2-4b55-864c-da4743afc68e-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/efc1c0ab-c818-422a-aa86-782ebed087f8-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/712943ad-182d-4ef3-99dc-e77a38b9cb72-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/76f22a2d-e265-4032-81af-5e279250557b-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/1a2c0a33-f677-41f9-afd2-fa458fd52bdb-attachment.md)

## TC-SIF-UI-005 — FAIL

[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity

```
Locator expected to be disabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"relocation-input-source\"]")
    9 × locator resolved to <input type="text" role="combobox" data-disabled="" autocorrect="off" autocomplete="off" spellcheck="false" id="base-ui-_r_2e_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" placeholder="Оберіть склад..." data-slot="input-group-control" data-testid="relocation-input-source" value="invoice-import-control-loc_1796719208343_T1" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring fo…/>
      - unexpected value "enabled"
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/b72cba85-a747-4867-8939-64ae1d0ff705-attachment.md)
- [TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r3/910eb0e1-d7b0-46f5-b355-7807c9bcfdcd-attachment.png)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/1d9c9908-5ef4-4997-bef1-3941fe2ad109-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/3b9d198b-ef3c-4ee0-a4bd-5b5a1d04422f-attachment.md)

## TC-SIF-UI-001 — PASS

[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry

- [TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r3/4840ff0b-1b2d-492d-b646-b5e306e353cb-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/d6147a8d-ed83-4303-9c76-fb40796054a5-attachment.md)
- [TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r3/dbfffb10-a2e6-4b5b-adcf-ad794486881b-attachment.png)
- [TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r3/542d4a83-8fca-46b0-bca1-48f0e86289fa-attachment.png)

## TC-SIF-API-007 — FAIL

[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory

```
TEST ERROR: receiptCovered є загальним обчисленим покриттям і має змінитися 5→3; стабільні поля match незмінні. 
expected: [{"amount"=3.0f, "batchId"="97c61d99-006c-4c53-8f09-3085708b3d2f", "batchName"="IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2", "date"="2026-12-08", "equipmentId"=null, "id"=25, "inventoryNumber"=null, "lineId"=45, "receiptCovered"=5.0f, "receiptReceived"=5.0f, "recipient"={"id"=15657, "name"="invoice-import-recipient-loc_1796719039732_T1"}, "relocationId"=32387}]
 but was: [{"amount"=3.0f, "batchId"="97c61d99-006c-4c53-8f09-3085708b3d2f", "batchName"="IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2", "date"="2026-12-08", "equipmentId"=null, "id"=25, "inventoryNumber"=null, "lineId"=45, "receiptCovered"=3.0f, "receiptReceived"=5.0f, "recipient"={"id"=15657, "name"="invoice-import-recipient-loc_1796719039732_T1"}, "relocationId"=32387}]
```

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/e80a8fd3-cfb3-467e-bc2d-767cd5d07207-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/32576e69-3799-4a00-aab9-8c4b85d65630-attachment.md)
- [SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/a0d7c928-2977-4e97-8f0b-de9dd3fb69fe-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/cc6b9d99-450b-478d-9922-5fbcc798278d-attachment.md)
- [SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/084a3e5c-f881-49c2-8e43-fa8dafb2a029-attachment.md)
- [SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r3/e4ee2c84-b96e-400b-8401-a3e761ea9ff8-attachment.md)
- [SUPPLIER_INVOICE_REOPEN](supplier-invoice-flow-dev-20261208-r3/5f489b52-db8e-4df9-bfa2-52fd5cac94a8-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/f5e6d5a9-df8d-4c33-8902-3eb273971973-attachment.md)
- [SUPPLIER_INVOICE_POSITIONS](supplier-invoice-flow-dev-20261208-r3/a8068b73-a9d1-4f22-a480-3b793f4d1acd-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/986cbc3a-81e2-4d12-a2ea-90f1fa15c56e-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/b180f8c1-cb66-4c1d-9fa6-39d980b2bce4-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/6173d045-12da-4e31-bdc8-1ddc92b52f2f-attachment.md)

## TC-SIF-API-009 — PASS

[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity

- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/808f5d4d-164f-4d68-98d3-6018da57a558-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/b5f51d45-7222-459e-8ab9-2ac50faec4c8-attachment.md)
- [SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/e5137e12-47f5-4c65-a060-613d10d6a4f6-attachment.md)
- [Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r3/4acc6e9a-a685-4be9-9f7b-514e4aa2e16c-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/578e8aee-06d3-489a-b5c5-4581c0dee891-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/c608b917-b548-4c0b-9949-ae99f1548c6d-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9e86a1c5-2aed-47c5-bd5d-92c0cac4812d-attachment.md)
- [SUPPLIER_INVOICE_UNLINK](supplier-invoice-flow-dev-20261208-r3/fb9d48b6-22d7-49ff-959d-1f07f4669f98-attachment.md)
- [Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r3/9ccb3163-c878-4268-91ec-c151c17d04f5-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/a76e1fdc-4509-4200-8695-370eba90c782-attachment.md)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/2fc99e60-d31c-442d-b800-f8f20c0f2aa7-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/6b80f667-bb22-44fe-9195-0d7d9c3d7462-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/354f99d0-936c-46f8-bb5e-e9c9fe477328-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/a717ec05-6619-40d6-bceb-f081d9f744d6-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/52c4f170-815d-4a9f-94b3-585f837a00cd-attachment.md)

## TC-SIF-UI-006 — PASS

[TC-SIF-UI-006] controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview

- [TC-SIF-UI-006 — filtered own receipt before opening](supplier-invoice-flow-dev-20261208-r3/7df2a392-f2bb-469e-b5c8-460107662d7c-attachment.png)
- [TC-SIF-UI-006 — duplicate preview from control entry](supplier-invoice-flow-dev-20261208-r3/11554df6-0a18-43a4-8c99-8f4ad0d506cc-attachment.png)
- [TC-SIF-UI-006 — receipt documents popup](supplier-invoice-flow-dev-20261208-r3/5aea31a9-69a5-4e8f-b760-165375b87e38-attachment.png)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/fa16bdb9-b587-4f57-b7a7-782dfe994a2f-attachment.md)
- [TC-SIF-UI-006 - final state](supplier-invoice-flow-dev-20261208-r3/c1177ed0-6971-4acf-9d02-03e1fe93053a-attachment.png)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/df7878aa-da0b-47cb-937e-3d9cf692377d-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/621e041e-d247-4cea-a5b8-a8db16bb6b73-attachment.md)

## TC-SIF-UI-007 — PASS

[TC-SIF-UI-007] registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow

- [SUPPLIER_INVOICE_CANCEL](supplier-invoice-flow-dev-20261208-r3/c0500199-5a79-4813-84be-e353e9cfdbb7-attachment.md)
- [TC-SIF-UI-007 — four statuses and attention reason](supplier-invoice-flow-dev-20261208-r3/044fa6b6-af02-4b6b-9aad-6ece999690e1-attachment.png)
- [TC-SIF-UI-007 - final state](supplier-invoice-flow-dev-20261208-r3/37dc0620-baf3-4893-b97d-f8a6a86d892c-attachment.png)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/af033a48-83b1-4320-98de-14e7bd7a328a-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/d240ab96-535e-42f9-b900-4b8fffa02e91-attachment.md)
- [Receive resource](supplier-invoice-flow-dev-20261208-r3/6b9c37a8-c686-4a67-a8f2-5ef405e3b33e-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/b6e7db7b-b5c8-4917-ae9a-2b80747e333d-attachment.md)
- [Create invoice](supplier-invoice-flow-dev-20261208-r3/e293ae02-7639-4266-b046-6ccf55b5fc0b-attachment.md)

## TC-SIF-UI-002 — PASS

[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether

- [TC-SIF-UI-002 — Excel preview](supplier-invoice-flow-dev-20261208-r3/0dae05bc-b10d-4945-a4c6-42caa195cdb3-attachment.png)
- [TC-SIF-UI-002 — imported invoice in receive form](supplier-invoice-flow-dev-20261208-r3/a032d42d-af10-4b92-99fb-4ec1115ca98e-attachment.png)
- [SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/90adcbf3-4ea3-41e4-91e5-78e2a8bebf89-attachment.md)
- [SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/2c5a4c50-ec09-4231-b463-b45a89980ece-attachment.md)
- [TC-SIF-UI-002 - final state](supplier-invoice-flow-dev-20261208-r3/37c648db-792c-4674-bc9d-7ae16e1a6db4-attachment.png)

## Деталі та конфігурації

```json
{
  "testng": {
    "ignored": "0",
    "total": "10",
    "passed": "8",
    "failed": "2",
    "skipped": "0"
  },
  "counts": {
    "PASS": 8,
    "FAIL": 2
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-SIF-UI-004",
      "name": "[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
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
          "name": "API: створити дочірню локацію parentId=15672, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15672, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17706 на складі 15673",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17707 на складі 15673",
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
          "name": "API: Залишок ресурсу 17706 на складі 15674",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17707 на складі 15674",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17707 на складі 15673",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17706 на складі 15674",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[Equipment receipt](supplier-invoice-flow-dev-20261208-r3/29073759-5751-451a-8cb8-a5e1497d85b3-attachment.md)",
        "[TC-SIF-UI-004 — equipment Excel preview before confirmation](supplier-invoice-flow-dev-20261208-r3/a7cd871c-0a20-4c9c-87a3-0a40cef2f070-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/6ea58401-6685-4d5c-9ae1-af123cc0be2f-attachment.md)",
        "[TC-SIF-UI-004 - final state](supplier-invoice-flow-dev-20261208-r3/9a916f56-70d5-46e0-8545-2b130c4a72ee-attachment.png)"
      ]
    },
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
          "name": "API: створити дочірню локацію parentId=15688, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15688, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17714 на складі 15689",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17715 на складі 15689",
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
          "name": "API: Залишок ресурсу 17714 на складі 15690",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17715 на складі 15690",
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
          "name": "API: Залишок ресурсу 17715 на складі 15689",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17714 на складі 15690",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/8274b605-2532-4439-80b5-0ab1e4c8575c-attachment.md)",
        "[TC-SIF-UI-003 — adding to reopened invoice](supplier-invoice-flow-dev-20261208-r3/4c2f3298-ad2f-4ed7-b08e-ed21e5a4115a-attachment.png)",
        "[TC-SIF-UI-003 — deleted matched position releases quantity](supplier-invoice-flow-dev-20261208-r3/b39b3dde-6748-4d28-b66f-49083883d73a-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/e1792372-c126-4269-922b-54ffc885b9fa-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/f8c136d5-6d0f-41a7-8b79-58c68447c584-attachment.md)",
        "[TC-SIF-UI-003 - final state](supplier-invoice-flow-dev-20261208-r3/7a6d9b84-92da-4060-af41-d27946f7fda7-attachment.png)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/c352e600-0905-42d1-b797-d9e1123362ad-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/d3b5b83f-4135-43e8-9a15-18b14909c104-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-005",
      "name": "[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability",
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
          "name": "API Request: DELETE /api/v1/supplier-invoices/{id}/matches/{matchId} [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17701 на складі 15661",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17700 на складі 15662",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/801f7be2-c7e9-4025-b339-337912b98d1d-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/45dd8ce4-f950-4b72-b0eb-f632c25ec4ff-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/2c979a2c-8ad9-4d32-991e-9c0b9e11ab24-attachment.md)",
        "[SUPPLIER_INVOICE_IDENTIFY](supplier-invoice-flow-dev-20261208-r3/86f3625a-e1dd-4902-89d9-2edce3a9459a-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/51f6e783-090f-426b-851b-957c90ec4cc7-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/0a83595c-d16e-4f7d-8e63-7e13d4972c95-attachment.md)",
        "[SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/4e74fd46-b1a7-4760-b65a-a817ad912afb-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9801c7be-1679-42cf-a6e4-fd03a81af6ce-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/375fbef0-98c1-481b-9ade-d57e3c9dd811-attachment.md)",
        "[SUPPLIER_INVOICE_UNLINK](supplier-invoice-flow-dev-20261208-r3/3c5f0b96-ac83-4702-b16d-541e1429e871-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9d6c6a47-aea2-4b55-864c-da4743afc68e-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/efc1c0ab-c818-422a-aa86-782ebed087f8-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/712943ad-182d-4ef3-99dc-e77a38b9cb72-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/76f22a2d-e265-4032-81af-5e279250557b-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/1a2c0a33-f677-41f9-afd2-fa458fd52bdb-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-005",
      "name": "[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity",
      "status": "FAIL",
      "error": "Locator expected to be disabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"relocation-input-source\\\"]\")\n    9 × locator resolved to <input type=\"text\" role=\"combobox\" data-disabled=\"\" autocorrect=\"off\" autocomplete=\"off\" spellcheck=\"false\" id=\"base-ui-_r_2e_\" autocapitalize=\"none\" aria-expanded=\"false\" aria-haspopup=\"listbox\" aria-autocomplete=\"list\" placeholder=\"Оберіть склад...\" data-slot=\"input-group-control\" data-testid=\"relocation-input-source\" value=\"invoice-import-control-loc_1796719208343_T1\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring fo…/>\n      - unexpected value \"enabled\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to be disabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"relocation-input-source\\\"]\")\n    9 × locator resolved to <input type=\"text\" role=\"combobox\" data-disabled=\"\" autocorrect=\"off\" autocomplete=\"off\" spellcheck=\"false\" id=\"base-ui-_r_2e_\" autocapitalize=\"none\" aria-expanded=\"false\" aria-haspopup=\"listbox\" aria-autocomplete=\"list\" placeholder=\"Оберіть склад...\" data-slot=\"input-group-control\" data-testid=\"relocation-input-source\" value=\"invoice-import-control-loc_1796719208343_T1\" class=\"w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring fo…/>\n      - unexpected value \"enabled\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.isDisabled(LocatorAssertionsImpl.java:392)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.isDisabled(LocatorAssertions.java:626)\r\n\tat com.erp.tests.ui.SupplierInvoiceFlowUiTest.receivingFromInvoicePrefillsOnlyOutstandingQuantity(SupplierInvoiceFlowUiTest.java:128)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
          "name": "API: створити дочірню локацію parentId=15680, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15680, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17710 на складі 15681",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17711 на складі 15681",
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
          "name": "API: Залишок ресурсу 17710 на складі 15682",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17711 на складі 15682",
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
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/b72cba85-a747-4867-8939-64ae1d0ff705-attachment.md)",
        "[TC-SIF-UI-005 - failure](supplier-invoice-flow-dev-20261208-r3/910eb0e1-d7b0-46f5-b355-7807c9bcfdcd-attachment.png)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/1d9c9908-5ef4-4997-bef1-3941fe2ad109-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/3b9d198b-ef3c-4ee0-a4bd-5b5a1d04422f-attachment.md)"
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
          "name": "API: створити дочірню локацію parentId=15668, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15668, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17704 на складі 15669",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17705 на складі 15669",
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
          "name": "API: Залишок ресурсу 17704 на складі 15670",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17705 на складі 15670",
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
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17705 на складі 15669",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17704 на складі 15670",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-001 — draft before saving](supplier-invoice-flow-dev-20261208-r3/4840ff0b-1b2d-492d-b646-b5e306e353cb-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/d6147a8d-ed83-4303-9c76-fb40796054a5-attachment.md)",
        "[TC-SIF-UI-001 — reopened draft from registry](supplier-invoice-flow-dev-20261208-r3/dbfffb10-a2e6-4b5b-adcf-ad794486881b-attachment.png)",
        "[TC-SIF-UI-001 - final state](supplier-invoice-flow-dev-20261208-r3/542d4a83-8fca-46b0-bca1-48f0e86289fa-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-007",
      "name": "[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "status": "FAIL",
      "error": "TEST ERROR: receiptCovered є загальним обчисленим покриттям і має змінитися 5→3; стабільні поля match незмінні. \r\nexpected: [{\"amount\"=3.0f, \"batchId\"=\"97c61d99-006c-4c53-8f09-3085708b3d2f\", \"batchName\"=\"IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2\", \"date\"=\"2026-12-08\", \"equipmentId\"=null, \"id\"=25, \"inventoryNumber\"=null, \"lineId\"=45, \"receiptCovered\"=5.0f, \"receiptReceived\"=5.0f, \"recipient\"={\"id\"=15657, \"name\"=\"invoice-import-recipient-loc_1796719039732_T1\"}, \"relocationId\"=32387}]\r\n but was: [{\"amount\"=3.0f, \"batchId\"=\"97c61d99-006c-4c53-8f09-3085708b3d2f\", \"batchName\"=\"IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2\", \"date\"=\"2026-12-08\", \"equipmentId\"=null, \"id\"=25, \"inventoryNumber\"=null, \"lineId\"=45, \"receiptCovered\"=3.0f, \"receiptReceived\"=5.0f, \"recipient\"={\"id\"=15657, \"name\"=\"invoice-import-recipient-loc_1796719039732_T1\"}, \"relocationId\"=32387}]",
      "trace": "org.opentest4j.AssertionFailedError: \r\nexpected: [{\"amount\"=3.0f, \"batchId\"=\"97c61d99-006c-4c53-8f09-3085708b3d2f\", \"batchName\"=\"IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2\", \"date\"=\"2026-12-08\", \"equipmentId\"=null, \"id\"=25, \"inventoryNumber\"=null, \"lineId\"=45, \"receiptCovered\"=5.0f, \"receiptReceived\"=5.0f, \"recipient\"={\"id\"=15657, \"name\"=\"invoice-import-recipient-loc_1796719039732_T1\"}, \"relocationId\"=32387}]\r\n but was: [{\"amount\"=3.0f, \"batchId\"=\"97c61d99-006c-4c53-8f09-3085708b3d2f\", \"batchName\"=\"IP710191cdfe2d-c744430c-acbb-433e-888b-a294bc4df2c2\", \"date\"=\"2026-12-08\", \"equipmentId\"=null, \"id\"=25, \"inventoryNumber\"=null, \"lineId\"=45, \"receiptCovered\"=3.0f, \"receiptReceived\"=5.0f, \"recipient\"={\"id\"=15657, \"name\"=\"invoice-import-recipient-loc_1796719039732_T1\"}, \"relocationId\"=32387}]\r\n\tat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory(SupplierInvoiceFlowApiTest.java:108)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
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
        },
        {
          "name": "API Request: GET /api/v1/supplier-invoices/{id}/lines/{lineId}/candidates [default] → List<Map> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: POST /api/v1/supplier-invoices/{id}/close [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: GET /api/v1/supplier-invoices/{id} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/e80a8fd3-cfb3-467e-bc2d-767cd5d07207-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/32576e69-3799-4a00-aab9-8c4b85d65630-attachment.md)",
        "[SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/a0d7c928-2977-4e97-8f0b-de9dd3fb69fe-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/cc6b9d99-450b-478d-9922-5fbcc798278d-attachment.md)",
        "[SUPPLIER_INVOICE_MATCH](supplier-invoice-flow-dev-20261208-r3/084a3e5c-f881-49c2-8e43-fa8dafb2a029-attachment.md)",
        "[SUPPLIER_INVOICE_CLOSE](supplier-invoice-flow-dev-20261208-r3/e4ee2c84-b96e-400b-8401-a3e761ea9ff8-attachment.md)",
        "[SUPPLIER_INVOICE_REOPEN](supplier-invoice-flow-dev-20261208-r3/5f489b52-db8e-4df9-bfa2-52fd5cac94a8-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/f5e6d5a9-df8d-4c33-8902-3eb273971973-attachment.md)",
        "[SUPPLIER_INVOICE_POSITIONS](supplier-invoice-flow-dev-20261208-r3/a8068b73-a9d1-4f22-a480-3b793f4d1acd-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/986cbc3a-81e2-4d12-a2ea-90f1fa15c56e-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/b180f8c1-cb66-4c1d-9fa6-39d980b2bce4-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/6173d045-12da-4e31-bdc8-1ddc92b52f2f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-API-009",
      "name": "[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity",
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
        },
        {
          "name": "API Request: GET /api/v1/relocations/{id}/documents [default] → Map<String, Object> as ADMIN",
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
          "name": "API Request: DELETE /api/v1/supplier-invoices/{id}/matches/{matchId} [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
          "status": "passed"
        },
        {
          "name": "API Request: PUT /api/v1/supplier-invoices/{id}/lines/{lineId}/matches [default] → Map<String, Object> as ADMIN",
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
          "name": "API: Залишок ресурсу 17696 на складі 15653",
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
          "name": "API: Залишок ресурсу 17697 на складі 15653",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17696 на складі 15654",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/808f5d4d-164f-4d68-98d3-6018da57a558-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/b5f51d45-7222-459e-8ab9-2ac50faec4c8-attachment.md)",
        "[SUPPLIER_INVOICE_CANDIDATES](supplier-invoice-flow-dev-20261208-r3/e5137e12-47f5-4c65-a060-613d10d6a4f6-attachment.md)",
        "[Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r3/4acc6e9a-a685-4be9-9f7b-514e4aa2e16c-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/578e8aee-06d3-489a-b5c5-4581c0dee891-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/c608b917-b548-4c0b-9949-ae99f1548c6d-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/9e86a1c5-2aed-47c5-bd5d-92c0cac4812d-attachment.md)",
        "[SUPPLIER_INVOICE_UNLINK](supplier-invoice-flow-dev-20261208-r3/fb9d48b6-22d7-49ff-959d-1f07f4669f98-attachment.md)",
        "[Concurrent invoice matches](supplier-invoice-flow-dev-20261208-r3/9ccb3163-c878-4268-91ec-c151c17d04f5-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/a76e1fdc-4509-4200-8695-370eba90c782-attachment.md)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/2fc99e60-d31c-442d-b800-f8f20c0f2aa7-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/6b80f667-bb22-44fe-9195-0d7d9c3d7462-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/354f99d0-936c-46f8-bb5e-e9c9fe477328-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/a717ec05-6619-40d6-bceb-f081d9f744d6-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/52c4f170-815d-4a9f-94b3-585f837a00cd-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-006",
      "name": "[TC-SIF-UI-006] controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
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
          "name": "API: створити дочірню локацію parentId=15664, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15664, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17702 на складі 15665",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17703 на складі 15665",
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
          "name": "API: Залишок ресурсу 17702 на складі 15666",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17703 на складі 15666",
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
          "name": "API: Залишок ресурсу 17703 на складі 15665",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17702 на складі 15666",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-006 — filtered own receipt before opening](supplier-invoice-flow-dev-20261208-r3/7df2a392-f2bb-469e-b5c8-460107662d7c-attachment.png)",
        "[TC-SIF-UI-006 — duplicate preview from control entry](supplier-invoice-flow-dev-20261208-r3/11554df6-0a18-43a4-8c99-8f4ad0d506cc-attachment.png)",
        "[TC-SIF-UI-006 — receipt documents popup](supplier-invoice-flow-dev-20261208-r3/5aea31a9-69a5-4e8f-b760-165375b87e38-attachment.png)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/fa16bdb9-b587-4f57-b7a7-782dfe994a2f-attachment.md)",
        "[TC-SIF-UI-006 - final state](supplier-invoice-flow-dev-20261208-r3/c1177ed0-6971-4acf-9d02-03e1fe93053a-attachment.png)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/df7878aa-da0b-47cb-937e-3d9cf692377d-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/621e041e-d247-4cea-a5b8-a8db16bb6b73-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-SIF-UI-007",
      "name": "[TC-SIF-UI-007] registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow",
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
          "name": "API: створити дочірню локацію parentId=15684, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15684, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17712 на складі 15685",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17713 на складі 15685",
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
          "name": "API: Залишок ресурсу 17712 на складі 15686",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17713 на складі 15686",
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
          "status": "passed"
        },
        {
          "name": "GET isolation: sibling resource and supplier stock remain zero",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17713 на складі 15685",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17712 на складі 15686",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[SUPPLIER_INVOICE_CANCEL](supplier-invoice-flow-dev-20261208-r3/c0500199-5a79-4813-84be-e353e9cfdbb7-attachment.md)",
        "[TC-SIF-UI-007 — four statuses and attention reason](supplier-invoice-flow-dev-20261208-r3/044fa6b6-af02-4b6b-9aad-6ece999690e1-attachment.png)",
        "[TC-SIF-UI-007 - final state](supplier-invoice-flow-dev-20261208-r3/37dc0620-baf3-4893-b97d-f8a6a86d892c-attachment.png)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/af033a48-83b1-4320-98de-14e7bd7a328a-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/d240ab96-535e-42f9-b900-4b8fffa02e91-attachment.md)",
        "[Receive resource](supplier-invoice-flow-dev-20261208-r3/6b9c37a8-c686-4a67-a8f2-5ef405e3b33e-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/b6e7db7b-b5c8-4917-ae9a-2b80747e333d-attachment.md)",
        "[Create invoice](supplier-invoice-flow-dev-20261208-r3/e293ae02-7639-4266-b046-6ccf55b5fc0b-attachment.md)"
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
          "name": "API: створити дочірню локацію parentId=15676, prefix=invoice-import-recipient",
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
          "name": "API: створити EXTERNAL дочірню локацію parentId=15676, prefix=invoice-import-control",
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
          "name": "API: Залишок ресурсу 17708 на складі 15677",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17709 на складі 15677",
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
          "name": "API: Залишок ресурсу 17708 на складі 15678",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17709 на складі 15678",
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
          "name": "API: Залишок ресурсу 17709 на складі 15677",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        },
        {
          "name": "API: Залишок ресурсу 17708 на складі 15678",
          "status": "passed"
        },
        {
          "name": "API Request: GET /api/v1/storages/inventory [default] → List<MultiLocationStorageItemResponse> as ADMIN with query params",
          "status": "passed"
        }
      ],
      "evidence": [
        "[TC-SIF-UI-002 — Excel preview](supplier-invoice-flow-dev-20261208-r3/0dae05bc-b10d-4945-a4c6-42caa195cdb3-attachment.png)",
        "[TC-SIF-UI-002 — imported invoice in receive form](supplier-invoice-flow-dev-20261208-r3/a032d42d-af10-4b92-99fb-4ec1115ca98e-attachment.png)",
        "[SUPPLIER_INVOICE_GET](supplier-invoice-flow-dev-20261208-r3/90adcbf3-4ea3-41e4-91e5-78e2a8bebf89-attachment.md)",
        "[SUPPLIER_RECEIPT_DOCUMENTS](supplier-invoice-flow-dev-20261208-r3/2c5a4c50-ec09-4231-b463-b45a89980ece-attachment.md)",
        "[TC-SIF-UI-002 - final state](supplier-invoice-flow-dev-20261208-r3/37c648db-792c-4674-bc9d-7ae16e1a6db4-attachment.png)"
      ]
    }
  ]
}
```

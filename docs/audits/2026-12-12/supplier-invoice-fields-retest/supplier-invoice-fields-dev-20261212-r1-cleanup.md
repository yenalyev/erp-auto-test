# supplier-invoice-fields-dev-20261212-r1 — cleanup та конкурентні запити

## [TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

```json
{
  "test": "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
  "phase": "test evidence",
  "evidence": [
    "[Concurrent document edits](supplier-invoice-fields-dev-20261212-r1/90e54146-7ee1-44eb-bd58-52deb9eac6f0-attachment.md)",
    "[Concurrent document edits](supplier-invoice-fields-dev-20261212-r1/c8b6583a-600e-415c-bb24-7d962f368c05-attachment.md)"
  ]
}
```

- [Concurrent document edits](supplier-invoice-fields-dev-20261212-r1/90e54146-7ee1-44eb-bd58-52deb9eac6f0-attachment.md)
- [Concurrent document edits](supplier-invoice-fields-dev-20261212-r1/c8b6583a-600e-415c-bb24-7d962f368c05-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/d41d7772-9aeb-43a3-981b-5fc8bb7783b6-attachment.md)",
    "[Cleanup resource 17901](supplier-invoice-fields-dev-20261212-r1/85949793-4c63-4876-8108-b776a9cd7e22-attachment.md)",
    "[Cleanup resource 17902](supplier-invoice-fields-dev-20261212-r1/a9b46de6-8c56-4d0d-83b1-79f4b08c45ae-attachment.md)",
    "[Cleanup storage 16157](supplier-invoice-fields-dev-20261212-r1/a955f2b7-a0ee-4f04-8e03-edd7e5fda630-attachment.md)",
    "[Cleanup storage 16158](supplier-invoice-fields-dev-20261212-r1/980247c2-ef10-422b-b148-d6de6f8b76a9-attachment.md)",
    "[Cleanup storage 16159](supplier-invoice-fields-dev-20261212-r1/901177a2-62a8-4d84-a28f-f4a6e5eb6fc8-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/d41d7772-9aeb-43a3-981b-5fc8bb7783b6-attachment.md)
- [Cleanup resource 17901](supplier-invoice-fields-dev-20261212-r1/85949793-4c63-4876-8108-b776a9cd7e22-attachment.md)
- [Cleanup resource 17902](supplier-invoice-fields-dev-20261212-r1/a9b46de6-8c56-4d0d-83b1-79f4b08c45ae-attachment.md)
- [Cleanup storage 16157](supplier-invoice-fields-dev-20261212-r1/a955f2b7-a0ee-4f04-8e03-edd7e5fda630-attachment.md)
- [Cleanup storage 16158](supplier-invoice-fields-dev-20261212-r1/980247c2-ef10-422b-b148-d6de6f8b76a9-attachment.md)
- [Cleanup storage 16159](supplier-invoice-fields-dev-20261212-r1/901177a2-62a8-4d84-a28f-f4a6e5eb6fc8-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/e7582af2-4f04-4374-9057-8b1f5b4ce340-attachment.md)",
    "[Cleanup resource 17907](supplier-invoice-fields-dev-20261212-r1/7531222f-c268-4498-8045-5f16e27df801-attachment.md)",
    "[Cleanup resource 17908](supplier-invoice-fields-dev-20261212-r1/7d302e37-3ca4-4a08-9344-007e4aed696a-attachment.md)",
    "[Cleanup storage 16169](supplier-invoice-fields-dev-20261212-r1/19650e7f-2e97-4acc-b263-0f7f7f956ebf-attachment.md)",
    "[Cleanup storage 16170](supplier-invoice-fields-dev-20261212-r1/11593762-562b-465a-b983-30b299267d0a-attachment.md)",
    "[Cleanup storage 16171](supplier-invoice-fields-dev-20261212-r1/71d0627b-d144-4216-8d8a-8f161c7c59a1-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/e7582af2-4f04-4374-9057-8b1f5b4ce340-attachment.md)
- [Cleanup resource 17907](supplier-invoice-fields-dev-20261212-r1/7531222f-c268-4498-8045-5f16e27df801-attachment.md)
- [Cleanup resource 17908](supplier-invoice-fields-dev-20261212-r1/7d302e37-3ca4-4a08-9344-007e4aed696a-attachment.md)
- [Cleanup storage 16169](supplier-invoice-fields-dev-20261212-r1/19650e7f-2e97-4acc-b263-0f7f7f956ebf-attachment.md)
- [Cleanup storage 16170](supplier-invoice-fields-dev-20261212-r1/11593762-562b-465a-b983-30b299267d0a-attachment.md)
- [Cleanup storage 16171](supplier-invoice-fields-dev-20261212-r1/71d0627b-d144-4216-8d8a-8f161c7c59a1-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/a868c5ce-567a-4046-a9c7-1d60c95f190a-attachment.md)",
    "[Cleanup resource 17905](supplier-invoice-fields-dev-20261212-r1/feaeb64e-0a12-4f3c-a4b8-971bbb72ac8f-attachment.md)",
    "[Cleanup resource 17906](supplier-invoice-fields-dev-20261212-r1/87810f86-ba20-4e13-a8bd-20e53476bb8d-attachment.md)",
    "[Cleanup storage 16165](supplier-invoice-fields-dev-20261212-r1/cc258b5d-7cde-41f5-b4d6-7191ed323bff-attachment.md)",
    "[Cleanup storage 16166](supplier-invoice-fields-dev-20261212-r1/b7ec90cd-0650-4236-8719-f11b80cb9db1-attachment.md)",
    "[Cleanup storage 16167](supplier-invoice-fields-dev-20261212-r1/116620c4-2db2-4ef5-801b-5cdeaa182fd5-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/a868c5ce-567a-4046-a9c7-1d60c95f190a-attachment.md)
- [Cleanup resource 17905](supplier-invoice-fields-dev-20261212-r1/feaeb64e-0a12-4f3c-a4b8-971bbb72ac8f-attachment.md)
- [Cleanup resource 17906](supplier-invoice-fields-dev-20261212-r1/87810f86-ba20-4e13-a8bd-20e53476bb8d-attachment.md)
- [Cleanup storage 16165](supplier-invoice-fields-dev-20261212-r1/cc258b5d-7cde-41f5-b4d6-7191ed323bff-attachment.md)
- [Cleanup storage 16166](supplier-invoice-fields-dev-20261212-r1/b7ec90cd-0650-4236-8719-f11b80cb9db1-attachment.md)
- [Cleanup storage 16167](supplier-invoice-fields-dev-20261212-r1/116620c4-2db2-4ef5-801b-5cdeaa182fd5-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/bb23a02b-801a-4a7b-b2a9-8db0e20e4ece-attachment.md)",
    "[Cleanup resource 17911](supplier-invoice-fields-dev-20261212-r1/87903b1a-c9aa-4c10-9733-be1c082ee835-attachment.md)",
    "[Cleanup resource 17912](supplier-invoice-fields-dev-20261212-r1/5e4d7488-5f69-4128-bcf8-b38c31798f5e-attachment.md)",
    "[Cleanup storage 16177](supplier-invoice-fields-dev-20261212-r1/1bf3f362-092a-4398-8599-fdac38149c12-attachment.md)",
    "[Cleanup storage 16178](supplier-invoice-fields-dev-20261212-r1/d84c3c2d-c624-4411-bc3b-d25e8113da13-attachment.md)",
    "[Cleanup storage 16179](supplier-invoice-fields-dev-20261212-r1/20037a8e-77ed-4279-804c-8ee49f3baa31-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/bb23a02b-801a-4a7b-b2a9-8db0e20e4ece-attachment.md)
- [Cleanup resource 17911](supplier-invoice-fields-dev-20261212-r1/87903b1a-c9aa-4c10-9733-be1c082ee835-attachment.md)
- [Cleanup resource 17912](supplier-invoice-fields-dev-20261212-r1/5e4d7488-5f69-4128-bcf8-b38c31798f5e-attachment.md)
- [Cleanup storage 16177](supplier-invoice-fields-dev-20261212-r1/1bf3f362-092a-4398-8599-fdac38149c12-attachment.md)
- [Cleanup storage 16178](supplier-invoice-fields-dev-20261212-r1/d84c3c2d-c624-4411-bc3b-d25e8113da13-attachment.md)
- [Cleanup storage 16179](supplier-invoice-fields-dev-20261212-r1/20037a8e-77ed-4279-804c-8ee49f3baa31-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/731c70e6-0f1b-4510-adb6-556099641f78-attachment.md)",
    "[Cleanup resource 17903](supplier-invoice-fields-dev-20261212-r1/91778d58-dffe-4fea-a0b9-d71f31984119-attachment.md)",
    "[Cleanup resource 17904](supplier-invoice-fields-dev-20261212-r1/d31f0d40-1c6d-4b08-98cc-3576ace75e75-attachment.md)",
    "[Cleanup storage 16161](supplier-invoice-fields-dev-20261212-r1/6a9fa0b0-ca45-44ac-80ee-d6c33ba6d269-attachment.md)",
    "[Cleanup storage 16162](supplier-invoice-fields-dev-20261212-r1/be97d167-57d2-486e-9b4b-eb6650ab7e0d-attachment.md)",
    "[Cleanup storage 16163](supplier-invoice-fields-dev-20261212-r1/02dc1184-eb8b-48cc-9053-9f062fe97ce5-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/731c70e6-0f1b-4510-adb6-556099641f78-attachment.md)
- [Cleanup resource 17903](supplier-invoice-fields-dev-20261212-r1/91778d58-dffe-4fea-a0b9-d71f31984119-attachment.md)
- [Cleanup resource 17904](supplier-invoice-fields-dev-20261212-r1/d31f0d40-1c6d-4b08-98cc-3576ace75e75-attachment.md)
- [Cleanup storage 16161](supplier-invoice-fields-dev-20261212-r1/6a9fa0b0-ca45-44ac-80ee-d6c33ba6d269-attachment.md)
- [Cleanup storage 16162](supplier-invoice-fields-dev-20261212-r1/be97d167-57d2-486e-9b4b-eb6650ab7e0d-attachment.md)
- [Cleanup storage 16163](supplier-invoice-fields-dev-20261212-r1/02dc1184-eb8b-48cc-9053-9f062fe97ce5-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/176cd020-f7a9-4e29-b5ec-0200a739a5cf-attachment.md)",
    "[Cleanup resource 17909](supplier-invoice-fields-dev-20261212-r1/281a1eee-b606-4e45-9800-a05625778a97-attachment.md)",
    "[Cleanup resource 17910](supplier-invoice-fields-dev-20261212-r1/704fc04a-0762-4a67-be20-e44c1b3542aa-attachment.md)",
    "[Cleanup storage 16173](supplier-invoice-fields-dev-20261212-r1/ad15a505-df37-48c9-bbfe-c80c4aa211e9-attachment.md)",
    "[Cleanup storage 16174](supplier-invoice-fields-dev-20261212-r1/7bdb4500-c4c6-4005-96db-38614ae1d844-attachment.md)",
    "[Cleanup storage 16175](supplier-invoice-fields-dev-20261212-r1/741cfeb8-e6eb-4f97-92b5-776e2c4ac5f2-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/176cd020-f7a9-4e29-b5ec-0200a739a5cf-attachment.md)
- [Cleanup resource 17909](supplier-invoice-fields-dev-20261212-r1/281a1eee-b606-4e45-9800-a05625778a97-attachment.md)
- [Cleanup resource 17910](supplier-invoice-fields-dev-20261212-r1/704fc04a-0762-4a67-be20-e44c1b3542aa-attachment.md)
- [Cleanup storage 16173](supplier-invoice-fields-dev-20261212-r1/ad15a505-df37-48c9-bbfe-c80c4aa211e9-attachment.md)
- [Cleanup storage 16174](supplier-invoice-fields-dev-20261212-r1/7bdb4500-c4c6-4005-96db-38614ae1d844-attachment.md)
- [Cleanup storage 16175](supplier-invoice-fields-dev-20261212-r1/741cfeb8-e6eb-4f97-92b5-776e2c4ac5f2-attachment.md)

## cleanupInvoiceFlow

```json
{
  "tests": [
    "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices"
  ],
  "phase": "afters",
  "name": "cleanupInvoiceFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/a2c360ba-f154-485d-be62-789094a1bfcd-attachment.md)",
    "[Cleanup resource 17899](supplier-invoice-fields-dev-20261212-r1/77769125-31a4-4ade-96f4-7627ddef6386-attachment.md)",
    "[Cleanup resource 17900](supplier-invoice-fields-dev-20261212-r1/6dfbd915-7c2b-4446-992d-fda81a6a6132-attachment.md)",
    "[Cleanup storage 16153](supplier-invoice-fields-dev-20261212-r1/affe5aeb-88bc-42f0-b3a7-b231b177fbfe-attachment.md)",
    "[Cleanup storage 16154](supplier-invoice-fields-dev-20261212-r1/acf39bee-4644-4def-8c0a-eead141bea87-attachment.md)",
    "[Cleanup storage 16155](supplier-invoice-fields-dev-20261212-r1/722d4027-069e-4e15-b89f-b29cbe00f7fd-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/a2c360ba-f154-485d-be62-789094a1bfcd-attachment.md)
- [Cleanup resource 17899](supplier-invoice-fields-dev-20261212-r1/77769125-31a4-4ade-96f4-7627ddef6386-attachment.md)
- [Cleanup resource 17900](supplier-invoice-fields-dev-20261212-r1/6dfbd915-7c2b-4446-992d-fda81a6a6132-attachment.md)
- [Cleanup storage 16153](supplier-invoice-fields-dev-20261212-r1/affe5aeb-88bc-42f0-b3a7-b231b177fbfe-attachment.md)
- [Cleanup storage 16154](supplier-invoice-fields-dev-20261212-r1/acf39bee-4644-4def-8c0a-eead141bea87-attachment.md)
- [Cleanup storage 16155](supplier-invoice-fields-dev-20261212-r1/722d4027-069e-4e15-b89f-b29cbe00f7fd-attachment.md)

## cleanupFlow

```json
{
  "tests": [
    "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen"
  ],
  "phase": "afters",
  "name": "cleanupFlow",
  "status": "passed",
  "error": null,
  "evidence": [
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/dff8d3b1-eb82-4f23-9c55-536e5d5d4f3d-attachment.md)",
    "[Cleanup resource 17915](supplier-invoice-fields-dev-20261212-r1/6bb5146b-f8c8-40ac-ba33-0d11b2073933-attachment.md)",
    "[Cleanup resource 17916](supplier-invoice-fields-dev-20261212-r1/b87186b9-5d26-4c4e-8ebb-bb0adfa98c43-attachment.md)",
    "[Cleanup storage 16185](supplier-invoice-fields-dev-20261212-r1/9aaa201f-4ab3-4568-9ce8-0307da829163-attachment.md)",
    "[Cleanup storage 16186](supplier-invoice-fields-dev-20261212-r1/e6cdbdfa-8a04-4321-98ed-87cd15e9be27-attachment.md)",
    "[Cleanup storage 16187](supplier-invoice-fields-dev-20261212-r1/2af2078f-c5e0-4ee3-b507-319d25e427ab-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261212-r1/dff8d3b1-eb82-4f23-9c55-536e5d5d4f3d-attachment.md)
- [Cleanup resource 17915](supplier-invoice-fields-dev-20261212-r1/6bb5146b-f8c8-40ac-ba33-0d11b2073933-attachment.md)
- [Cleanup resource 17916](supplier-invoice-fields-dev-20261212-r1/b87186b9-5d26-4c4e-8ebb-bb0adfa98c43-attachment.md)
- [Cleanup storage 16185](supplier-invoice-fields-dev-20261212-r1/9aaa201f-4ab3-4568-9ce8-0307da829163-attachment.md)
- [Cleanup storage 16186](supplier-invoice-fields-dev-20261212-r1/e6cdbdfa-8a04-4321-98ed-87cd15e9be27-attachment.md)
- [Cleanup storage 16187](supplier-invoice-fields-dev-20261212-r1/2af2078f-c5e0-4ee3-b507-319d25e427ab-attachment.md)


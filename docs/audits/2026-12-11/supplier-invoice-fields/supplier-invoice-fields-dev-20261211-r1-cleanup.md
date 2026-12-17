# supplier-invoice-fields-dev-20261211-r1 — cleanup та конкурентні запити

## [TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices

```json
{
  "test": "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
  "phase": "test evidence",
  "evidence": [
    "[Concurrent document edits](supplier-invoice-fields-dev-20261211-r1/335fc756-f968-41a9-b5cb-fb59a676dbbc-attachment.md)",
    "[Concurrent document edits](supplier-invoice-fields-dev-20261211-r1/7d7dbbea-b64b-4ac2-b560-8ac5c4e4f33d-attachment.md)"
  ]
}
```

- [Concurrent document edits](supplier-invoice-fields-dev-20261211-r1/335fc756-f968-41a9-b5cb-fb59a676dbbc-attachment.md)
- [Concurrent document edits](supplier-invoice-fields-dev-20261211-r1/7d7dbbea-b64b-4ac2-b560-8ac5c4e4f33d-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/91e64ba3-a662-4c02-8277-23c21d1e5372-attachment.md)",
    "[Cleanup resource 17881](supplier-invoice-fields-dev-20261211-r1/a2aacef0-99e3-4e1f-bc3b-0d5fccc8e375-attachment.md)",
    "[Cleanup resource 17882](supplier-invoice-fields-dev-20261211-r1/fe1722fc-913a-4c3b-ab03-97e91b2503b0-attachment.md)",
    "[Cleanup storage 15976](supplier-invoice-fields-dev-20261211-r1/1966c5c0-6c8a-4ad3-a041-e4794280ae56-attachment.md)",
    "[Cleanup storage 15977](supplier-invoice-fields-dev-20261211-r1/ef91ba8c-64e8-4926-9884-3918c7b36e9b-attachment.md)",
    "[Cleanup storage 15978](supplier-invoice-fields-dev-20261211-r1/802273a9-2cc2-4ad8-b317-5988875d2b9e-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/91e64ba3-a662-4c02-8277-23c21d1e5372-attachment.md)
- [Cleanup resource 17881](supplier-invoice-fields-dev-20261211-r1/a2aacef0-99e3-4e1f-bc3b-0d5fccc8e375-attachment.md)
- [Cleanup resource 17882](supplier-invoice-fields-dev-20261211-r1/fe1722fc-913a-4c3b-ab03-97e91b2503b0-attachment.md)
- [Cleanup storage 15976](supplier-invoice-fields-dev-20261211-r1/1966c5c0-6c8a-4ad3-a041-e4794280ae56-attachment.md)
- [Cleanup storage 15977](supplier-invoice-fields-dev-20261211-r1/ef91ba8c-64e8-4926-9884-3918c7b36e9b-attachment.md)
- [Cleanup storage 15978](supplier-invoice-fields-dev-20261211-r1/802273a9-2cc2-4ad8-b317-5988875d2b9e-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/2c1a3850-8308-4858-956c-ba0e34173799-attachment.md)",
    "[Cleanup resource 17873](supplier-invoice-fields-dev-20261211-r1/aee595ff-c3de-4b69-baa4-430201853363-attachment.md)",
    "[Cleanup resource 17874](supplier-invoice-fields-dev-20261211-r1/4190c39f-2e0d-49b1-b29c-3c7570e4375b-attachment.md)",
    "[Cleanup storage 15960](supplier-invoice-fields-dev-20261211-r1/ca2ae7d6-3b86-4e82-8745-47d4c6dc36bf-attachment.md)",
    "[Cleanup storage 15961](supplier-invoice-fields-dev-20261211-r1/5e062a14-476d-4f05-9690-7ff0c67243b6-attachment.md)",
    "[Cleanup storage 15962](supplier-invoice-fields-dev-20261211-r1/61029d9a-ce26-4e89-902b-d3e03aff275a-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/2c1a3850-8308-4858-956c-ba0e34173799-attachment.md)
- [Cleanup resource 17873](supplier-invoice-fields-dev-20261211-r1/aee595ff-c3de-4b69-baa4-430201853363-attachment.md)
- [Cleanup resource 17874](supplier-invoice-fields-dev-20261211-r1/4190c39f-2e0d-49b1-b29c-3c7570e4375b-attachment.md)
- [Cleanup storage 15960](supplier-invoice-fields-dev-20261211-r1/ca2ae7d6-3b86-4e82-8745-47d4c6dc36bf-attachment.md)
- [Cleanup storage 15961](supplier-invoice-fields-dev-20261211-r1/5e062a14-476d-4f05-9690-7ff0c67243b6-attachment.md)
- [Cleanup storage 15962](supplier-invoice-fields-dev-20261211-r1/61029d9a-ce26-4e89-902b-d3e03aff275a-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/cae944f2-b385-4be5-b45c-1d4e1ad29fb5-attachment.md)",
    "[Cleanup resource 17877](supplier-invoice-fields-dev-20261211-r1/d5c3db1f-f9d2-4eee-ad01-78880ea4b659-attachment.md)",
    "[Cleanup resource 17878](supplier-invoice-fields-dev-20261211-r1/c1dec7ad-1813-47ad-a2f7-90a817bf8149-attachment.md)",
    "[Cleanup storage 15968](supplier-invoice-fields-dev-20261211-r1/9b4b2f57-9205-4ce8-bedf-5d2553449f37-attachment.md)",
    "[Cleanup storage 15969](supplier-invoice-fields-dev-20261211-r1/3c2efa5c-0d2f-482f-9d0a-af5e6893b584-attachment.md)",
    "[Cleanup storage 15970](supplier-invoice-fields-dev-20261211-r1/6e3f9539-abd6-4598-be16-8b299e6fb569-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/cae944f2-b385-4be5-b45c-1d4e1ad29fb5-attachment.md)
- [Cleanup resource 17877](supplier-invoice-fields-dev-20261211-r1/d5c3db1f-f9d2-4eee-ad01-78880ea4b659-attachment.md)
- [Cleanup resource 17878](supplier-invoice-fields-dev-20261211-r1/c1dec7ad-1813-47ad-a2f7-90a817bf8149-attachment.md)
- [Cleanup storage 15968](supplier-invoice-fields-dev-20261211-r1/9b4b2f57-9205-4ce8-bedf-5d2553449f37-attachment.md)
- [Cleanup storage 15969](supplier-invoice-fields-dev-20261211-r1/3c2efa5c-0d2f-482f-9d0a-af5e6893b584-attachment.md)
- [Cleanup storage 15970](supplier-invoice-fields-dev-20261211-r1/6e3f9539-abd6-4598-be16-8b299e6fb569-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/621d7065-fdf1-4fe8-bdf7-f43090de01bb-attachment.md)",
    "[Cleanup resource 17869](supplier-invoice-fields-dev-20261211-r1/3cf755ce-df75-4307-942b-5fb856ae6da0-attachment.md)",
    "[Cleanup resource 17870](supplier-invoice-fields-dev-20261211-r1/41595a1b-5370-468c-84ce-1777eba63bfd-attachment.md)",
    "[Cleanup storage 15952](supplier-invoice-fields-dev-20261211-r1/2782a34c-f375-47dc-be60-e27ee81adeb4-attachment.md)",
    "[Cleanup storage 15953](supplier-invoice-fields-dev-20261211-r1/9c40dc00-6094-4bec-af56-d43aaf694418-attachment.md)",
    "[Cleanup storage 15954](supplier-invoice-fields-dev-20261211-r1/ff5311ea-7f3b-4ced-b18d-da9cc0dfa741-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/621d7065-fdf1-4fe8-bdf7-f43090de01bb-attachment.md)
- [Cleanup resource 17869](supplier-invoice-fields-dev-20261211-r1/3cf755ce-df75-4307-942b-5fb856ae6da0-attachment.md)
- [Cleanup resource 17870](supplier-invoice-fields-dev-20261211-r1/41595a1b-5370-468c-84ce-1777eba63bfd-attachment.md)
- [Cleanup storage 15952](supplier-invoice-fields-dev-20261211-r1/2782a34c-f375-47dc-be60-e27ee81adeb4-attachment.md)
- [Cleanup storage 15953](supplier-invoice-fields-dev-20261211-r1/9c40dc00-6094-4bec-af56-d43aaf694418-attachment.md)
- [Cleanup storage 15954](supplier-invoice-fields-dev-20261211-r1/ff5311ea-7f3b-4ced-b18d-da9cc0dfa741-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/e2c74813-21ff-46f6-b14f-2dab15832f2e-attachment.md)",
    "[Cleanup resource 17871](supplier-invoice-fields-dev-20261211-r1/939c2841-27c0-4fae-aafc-d1078da3ecff-attachment.md)",
    "[Cleanup resource 17872](supplier-invoice-fields-dev-20261211-r1/27dad495-2aa3-4c91-8d5a-417e0a467a77-attachment.md)",
    "[Cleanup storage 15956](supplier-invoice-fields-dev-20261211-r1/781b7a39-c1f3-45cd-88c2-a9c2682dc332-attachment.md)",
    "[Cleanup storage 15957](supplier-invoice-fields-dev-20261211-r1/f9f8f9f8-541f-4826-9224-a13bf02db6af-attachment.md)",
    "[Cleanup storage 15958](supplier-invoice-fields-dev-20261211-r1/c92336cc-dc6f-4f51-a8ea-7b018c351d8f-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/e2c74813-21ff-46f6-b14f-2dab15832f2e-attachment.md)
- [Cleanup resource 17871](supplier-invoice-fields-dev-20261211-r1/939c2841-27c0-4fae-aafc-d1078da3ecff-attachment.md)
- [Cleanup resource 17872](supplier-invoice-fields-dev-20261211-r1/27dad495-2aa3-4c91-8d5a-417e0a467a77-attachment.md)
- [Cleanup storage 15956](supplier-invoice-fields-dev-20261211-r1/781b7a39-c1f3-45cd-88c2-a9c2682dc332-attachment.md)
- [Cleanup storage 15957](supplier-invoice-fields-dev-20261211-r1/f9f8f9f8-541f-4826-9224-a13bf02db6af-attachment.md)
- [Cleanup storage 15958](supplier-invoice-fields-dev-20261211-r1/c92336cc-dc6f-4f51-a8ea-7b018c351d8f-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/9503ee18-5217-43b0-b54d-4ad01948114b-attachment.md)",
    "[Cleanup resource 17879](supplier-invoice-fields-dev-20261211-r1/23abc629-8e51-4ae6-85a1-cf58dde5ce74-attachment.md)",
    "[Cleanup resource 17880](supplier-invoice-fields-dev-20261211-r1/48bd53ad-9243-4968-af7d-5e8f4549a233-attachment.md)",
    "[Cleanup storage 15972](supplier-invoice-fields-dev-20261211-r1/db954ee4-0db6-46fb-b532-87f9c61501d1-attachment.md)",
    "[Cleanup storage 15973](supplier-invoice-fields-dev-20261211-r1/65319036-71c3-47fa-b753-aade08aa9cef-attachment.md)",
    "[Cleanup storage 15974](supplier-invoice-fields-dev-20261211-r1/7cc4ff04-4039-46f1-a6d2-9b3bf33d49ee-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/9503ee18-5217-43b0-b54d-4ad01948114b-attachment.md)
- [Cleanup resource 17879](supplier-invoice-fields-dev-20261211-r1/23abc629-8e51-4ae6-85a1-cf58dde5ce74-attachment.md)
- [Cleanup resource 17880](supplier-invoice-fields-dev-20261211-r1/48bd53ad-9243-4968-af7d-5e8f4549a233-attachment.md)
- [Cleanup storage 15972](supplier-invoice-fields-dev-20261211-r1/db954ee4-0db6-46fb-b532-87f9c61501d1-attachment.md)
- [Cleanup storage 15973](supplier-invoice-fields-dev-20261211-r1/65319036-71c3-47fa-b753-aade08aa9cef-attachment.md)
- [Cleanup storage 15974](supplier-invoice-fields-dev-20261211-r1/7cc4ff04-4039-46f1-a6d2-9b3bf33d49ee-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/039bdc4d-3d50-4709-9468-16051df187ab-attachment.md)",
    "[Cleanup resource 17875](supplier-invoice-fields-dev-20261211-r1/8a14ffd3-a169-41c4-9b76-b021fa1a9c7d-attachment.md)",
    "[Cleanup resource 17876](supplier-invoice-fields-dev-20261211-r1/4c4362fb-8afd-467e-9942-4fcd2d066961-attachment.md)",
    "[Cleanup storage 15964](supplier-invoice-fields-dev-20261211-r1/41d1ab0d-b524-4ff3-9726-01509b901681-attachment.md)",
    "[Cleanup storage 15965](supplier-invoice-fields-dev-20261211-r1/395f144c-2eb6-4ddd-84a6-0813b480c7e6-attachment.md)",
    "[Cleanup storage 15966](supplier-invoice-fields-dev-20261211-r1/9b0377f1-5643-4dad-8a5c-3bdf3e79a3de-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/039bdc4d-3d50-4709-9468-16051df187ab-attachment.md)
- [Cleanup resource 17875](supplier-invoice-fields-dev-20261211-r1/8a14ffd3-a169-41c4-9b76-b021fa1a9c7d-attachment.md)
- [Cleanup resource 17876](supplier-invoice-fields-dev-20261211-r1/4c4362fb-8afd-467e-9942-4fcd2d066961-attachment.md)
- [Cleanup storage 15964](supplier-invoice-fields-dev-20261211-r1/41d1ab0d-b524-4ff3-9726-01509b901681-attachment.md)
- [Cleanup storage 15965](supplier-invoice-fields-dev-20261211-r1/395f144c-2eb6-4ddd-84a6-0813b480c7e6-attachment.md)
- [Cleanup storage 15966](supplier-invoice-fields-dev-20261211-r1/9b0377f1-5643-4dad-8a5c-3bdf3e79a3de-attachment.md)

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
    "[Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/ff19e870-100e-477c-9801-da7f09ea3e4e-attachment.md)",
    "[Cleanup resource 17867](supplier-invoice-fields-dev-20261211-r1/61b975f6-e9e1-44d5-9768-75bacdc9d3cb-attachment.md)",
    "[Cleanup resource 17868](supplier-invoice-fields-dev-20261211-r1/db119a9d-808a-4b58-a89e-b81762fe592c-attachment.md)",
    "[Cleanup storage 15948](supplier-invoice-fields-dev-20261211-r1/f639cdf1-a0ec-4834-849c-72ac6e578bef-attachment.md)",
    "[Cleanup storage 15949](supplier-invoice-fields-dev-20261211-r1/231ec5dd-141d-4f81-9de7-78efe43bcd1d-attachment.md)",
    "[Cleanup storage 15950](supplier-invoice-fields-dev-20261211-r1/f3cd02ca-e84a-4a7b-a890-3fba0e9f6f28-attachment.md)"
  ]
}
```

- [Supplier flow cleanup](supplier-invoice-fields-dev-20261211-r1/ff19e870-100e-477c-9801-da7f09ea3e4e-attachment.md)
- [Cleanup resource 17867](supplier-invoice-fields-dev-20261211-r1/61b975f6-e9e1-44d5-9768-75bacdc9d3cb-attachment.md)
- [Cleanup resource 17868](supplier-invoice-fields-dev-20261211-r1/db119a9d-808a-4b58-a89e-b81762fe592c-attachment.md)
- [Cleanup storage 15948](supplier-invoice-fields-dev-20261211-r1/f639cdf1-a0ec-4834-849c-72ac6e578bef-attachment.md)
- [Cleanup storage 15949](supplier-invoice-fields-dev-20261211-r1/231ec5dd-141d-4f81-9de7-78efe43bcd1d-attachment.md)
- [Cleanup storage 15950](supplier-invoice-fields-dev-20261211-r1/f3cd02ca-e84a-4a7b-a890-3fba0e9f6f28-attachment.md)


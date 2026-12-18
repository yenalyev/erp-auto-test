# Фактичні результати TestNG та cleanup

```json
{
  "runId": "cpma-1259-dev-20261218-r1",
  "counts": {
    "PASS": 47,
    "FAIL": 3
  },
  "testngTotals": {
    "ignored": "0",
    "total": "50",
    "passed": "47",
    "failed": "3",
    "skipped": "0"
  },
  "results": [
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#automaticSumRecalculatesThroughUiAndAfterReopen",
      "status": "PASS",
      "durationMs": 21111,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-013",
      "evidence": [
        {
          "name": "TC-SIF-UI-013 — automatic sum after quantity change",
          "path": "cpma-1259-dev-20261218-r1/579470f7-3dd5-42db-bc38-6d2da5c120c4-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/84ffd4bd-97c3-421c-8ee9-c8479e111018-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a488eb12-1f57-463e-95db-e128f9bc32b3-attachment.md"
        },
        {
          "name": "TC-SIF-UI-013 — automatic mode retained after reopen",
          "path": "cpma-1259-dev-20261218-r1/4ad86aee-1073-409f-98a3-ff90a6895a6e-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/932f1645-4428-4f4b-a845-05c61bf4f743-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f1b71cb8-3fc5-4d00-b4ba-745048958870-attachment.md"
        },
        {
          "name": "TC-SIF-UI-013 - final state",
          "path": "cpma-1259-dev-20261218-r1/12d06fe4-38cc-4265-94e0-bea9c8b446d8-attachment.png"
        },
        {
          "name": "Edited invoice UI response",
          "path": "cpma-1259-dev-20261218-r1/321c2506-6bd3-4167-8edb-8e8166d2cd54-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ecb8ece5-4780-4e09-863d-050256805ec8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/b7cc44a7-5657-46d2-b9a0-ad66d11e43b3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e235ecf4-cd0c-4af8-989c-f4204712254c-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/e4f28111-52c2-4cfa-9c43-bf779fca94ae-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/d1635626-519f-4194-ad7b-7e9bcdcdd2e1-attachment.md"
        },
        {
          "name": "Cleanup resource 18863",
          "path": "cpma-1259-dev-20261218-r1/490ac21c-62f5-4856-ae89-38cb74269e37-attachment.md"
        },
        {
          "name": "Cleanup resource 18864",
          "path": "cpma-1259-dev-20261218-r1/1020cac4-7464-4e5d-8565-87b72b8e61de-attachment.md"
        },
        {
          "name": "Cleanup storage 19304",
          "path": "cpma-1259-dev-20261218-r1/4e133f1d-546b-4fc5-aee1-a27c162314d6-attachment.md"
        },
        {
          "name": "Cleanup storage 19305",
          "path": "cpma-1259-dev-20261218-r1/eea693c1-174a-4382-8ddc-a849be24ef0e-attachment.md"
        },
        {
          "name": "Cleanup storage 19306",
          "path": "cpma-1259-dev-20261218-r1/7fab6c54-ce54-4825-af68-ce5cb66976c3-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#blankOptionalDocumentFieldsCanBeSavedThroughUi",
      "status": "PASS",
      "durationMs": 18428,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-011",
      "evidence": [
        {
          "name": "TC-SIF-UI-011 — optional fields left blank",
          "path": "cpma-1259-dev-20261218-r1/22e3d3fc-6498-458e-af82-92751be90df8-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5ca6867a-e9df-4793-93d2-060ec1b53146-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c9334ff1-8def-4586-b1ea-94f83af5a886-attachment.md"
        },
        {
          "name": "TC-SIF-UI-011 — reopened invoice with empty optional fields",
          "path": "cpma-1259-dev-20261218-r1/b74f06e9-b8f8-4929-8bb6-11465f4941ab-attachment.png"
        },
        {
          "name": "TC-SIF-UI-011 - final state",
          "path": "cpma-1259-dev-20261218-r1/f67ac6f4-7786-4fc8-96e8-19d9176d5804-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/18fdd0af-1588-4e2c-a51e-19684367dddd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/381af00c-d6f0-40aa-9594-db213eeb3bf4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ff1ba6d0-b203-4fe7-a2e8-b0194c17f3d4-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/cc4cd914-8c77-4dd9-813a-87e5d3ed4047-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/094c9b31-eeca-4013-ab74-8cf8a962ef2b-attachment.md"
        },
        {
          "name": "Cleanup resource 18865",
          "path": "cpma-1259-dev-20261218-r1/d395a2f9-8679-40e0-b677-c69ae65e77b7-attachment.md"
        },
        {
          "name": "Cleanup resource 18866",
          "path": "cpma-1259-dev-20261218-r1/6b29cad6-8e97-435c-8624-ce202026bcea-attachment.md"
        },
        {
          "name": "Cleanup storage 19308",
          "path": "cpma-1259-dev-20261218-r1/7719049c-421c-4535-86ea-04f1f8f9080d-attachment.md"
        },
        {
          "name": "Cleanup storage 19309",
          "path": "cpma-1259-dev-20261218-r1/2db72c54-5949-49e3-aa00-605dec5e6674-attachment.md"
        },
        {
          "name": "Cleanup storage 19310",
          "path": "cpma-1259-dev-20261218-r1/cf1525f8-8ea0-4cb6-902c-fd7b11f30745-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable",
      "status": "PASS",
      "durationMs": 33868,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-016",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/93760a9d-0bb8-4e3c-9fc5-854ec84ea3a8-attachment.md"
        },
        {
          "name": "TC-SIF-UI-016 — pending model before cancel",
          "path": "cpma-1259-dev-20261218-r1/c740e29d-5ea4-4226-aeb4-35af3361c529-attachment.png"
        },
        {
          "name": "TC-SIF-UI-016 — existing model selected without duplicate",
          "path": "cpma-1259-dev-20261218-r1/7311e442-8a4c-40f1-a899-9ade592eed56-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3f0f388b-aebc-4f6b-87b1-315d705cdef2-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a7d6ea16-396a-4024-b973-d84e97a48e93-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b0b3e60c-7ba9-411c-9535-b0be1570d040-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5d0d696c-838c-4251-836a-65b04a0c643e-attachment.md"
        },
        {
          "name": "TC-SIF-UI-016 - final state",
          "path": "cpma-1259-dev-20261218-r1/201546b8-6632-4ddd-ba64-fae9665ea0a6-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/79ea071f-810d-4091-ae0e-4fbe72b8210e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d90f7759-7289-4fc9-8e46-f748a213fd2f-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/0b4bac27-356f-4ef2-be7e-ad37111ebdd8-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/0d6113fa-ef4e-4415-a8dd-5c7a7d1b59cf-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6ec69a88-d4b8-4311-ab57-33c8f6d3ca9b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a331a603-713d-439f-a3bb-684d9c7981da-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/0192cb87-982f-474e-8ac0-f186ca23067e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/65bdef54-6bc5-4e83-bba2-9f1828a7a4df-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6c1cf79b-10cb-4f91-b6d3-1cf7bf32b3a4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/a5319ea1-1239-40a5-94f8-bb0efa2b72dd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/836c34da-3054-439c-8bef-b03ccc4149d3-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/df72e554-6a0f-433c-adcb-c74dc5c0c435-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/c59b93a2-7fc6-4f24-823f-f1d222aefc91-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8e91d376-429b-47ef-ace9-fe1caeef2af4-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/e9eba339-6280-4a66-89b9-74358079bbeb-attachment.md"
        },
        {
          "name": "Cleanup resource 18867",
          "path": "cpma-1259-dev-20261218-r1/8b4efea4-5501-4b55-960f-5de99cc95320-attachment.md"
        },
        {
          "name": "Cleanup resource 18868",
          "path": "cpma-1259-dev-20261218-r1/41e75016-d3c2-49e0-9037-3a86b5352534-attachment.md"
        },
        {
          "name": "Cleanup storage 19312",
          "path": "cpma-1259-dev-20261218-r1/b46d4b93-1339-452d-a668-ec24d526c873-attachment.md"
        },
        {
          "name": "Cleanup storage 19313",
          "path": "cpma-1259-dev-20261218-r1/d45c85fb-44bc-4f35-8a33-8d0b1f94ad3c-attachment.md"
        },
        {
          "name": "Cleanup storage 19314",
          "path": "cpma-1259-dev-20261218-r1/2e2da716-8e96-43c1-b18b-bbe385b7ee0b-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview",
      "status": "PASS",
      "durationMs": 21697,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-006",
      "evidence": [
        {
          "name": "STORAGE_PUT_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/c452929a-2bd5-46d0-8607-4001f6ce1a3a-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 — filtered own receipt before opening",
          "path": "cpma-1259-dev-20261218-r1/45806c5a-d1aa-4424-b701-1f0d5900f113-attachment.png"
        },
        {
          "name": "Control receipt details response",
          "path": "cpma-1259-dev-20261218-r1/6db12031-1975-495b-bfcf-b85af539c21f-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 — duplicate preview from control entry",
          "path": "cpma-1259-dev-20261218-r1/9d274f0d-54f1-4f9e-b1da-3fab81922bb1-attachment.png"
        },
        {
          "name": "TC-SIF-UI-006 — receipt documents popup",
          "path": "cpma-1259-dev-20261218-r1/fdab3a8b-7fd1-4141-9c18-984fb7a501c9-attachment.png"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/cd89c0dd-2ee7-4578-a01c-193d64d13b34-attachment.md"
        },
        {
          "name": "TC-SIF-UI-006 - final state",
          "path": "cpma-1259-dev-20261218-r1/97848ad0-0ad7-49b1-8187-cc036744843f-attachment.png"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/8ee8aa86-ddeb-4e01-8cd2-f3cff6b23b20-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/7ff5326c-4c9c-4d6d-a5a4-9bbb4cfd4eb8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e112293d-5824-432c-9416-2df238d28367-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/6ce03607-463b-4ef0-86b4-988b4a879ec1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/05cc40ff-717c-4358-8bfd-a0d3e3a7ab50-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/4fccbac7-11d9-483f-a10f-5a54d45be22f-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/9c0413a7-e60a-4bf6-aac6-e6864041cc66-attachment.md"
        },
        {
          "name": "Cleanup resource 18869",
          "path": "cpma-1259-dev-20261218-r1/69b8f83a-10de-4c3e-94a5-edc175cde956-attachment.md"
        },
        {
          "name": "Cleanup resource 18870",
          "path": "cpma-1259-dev-20261218-r1/0ebf75e7-7a17-4154-a32b-cc52739211f6-attachment.md"
        },
        {
          "name": "Cleanup storage 19316",
          "path": "cpma-1259-dev-20261218-r1/6601e4b0-a902-446b-a31a-71fcd4e2742e-attachment.md"
        },
        {
          "name": "Cleanup storage 19317",
          "path": "cpma-1259-dev-20261218-r1/3268dc5b-38e3-4ce1-a8c3-505a2f02568b-attachment.md"
        },
        {
          "name": "Cleanup storage 19318",
          "path": "cpma-1259-dev-20261218-r1/c519c68f-74e6-4684-91f0-a1e19a0c0d51-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#documentFieldsRenderAndCanBeEditedThroughPositionsDialog",
      "status": "PASS",
      "durationMs": 24793,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-010",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/920c721e-00aa-4f0c-890b-4770251c4eb8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/101937ee-daa2-49f8-b087-79daf77e5bf4-attachment.md"
        },
        {
          "name": "TC-SIF-UI-010 — document columns before editing",
          "path": "cpma-1259-dev-20261218-r1/240e18ee-de9c-4ef5-ab3b-6d82477f5fdf-attachment.png"
        },
        {
          "name": "TC-SIF-UI-010 — document fields edited through UI",
          "path": "cpma-1259-dev-20261218-r1/0c3e4d51-d487-45a3-932f-72a76cc77953-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a533cc88-e917-4128-bef9-c07f86909904-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4ec06c25-764f-4eba-857b-cc6ca151deeb-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/57dbc04f-63aa-4a51-9b61-ff9a96211cbf-attachment.md"
        },
        {
          "name": "TC-SIF-UI-010 — persisted document fields after reload",
          "path": "cpma-1259-dev-20261218-r1/e172ec67-d562-46c8-bd54-3cb872b64a80-attachment.png"
        },
        {
          "name": "TC-SIF-UI-010 - final state",
          "path": "cpma-1259-dev-20261218-r1/4b1980b9-2d53-49f4-bf67-08c2fd252f4a-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/a347272a-08d0-44f2-8cfe-806ae6cccd02-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/3db65d93-edc8-40d4-86bc-bffdf4e49163-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/9ea124b8-8cad-4a4f-a10e-5f923cebf80b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/12c0d638-d831-4319-9233-f3dd52df769a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/9d6487f6-1106-4c97-9d6f-f4a0dc935ce6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/601bf3af-9f26-4384-95e3-b6e84a1115c5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7df276b8-f1ff-4624-bfd7-07611b063969-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/7604ceac-1def-425c-a510-6a37360ab0ef-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/16da3e7a-0688-4cd9-9305-8fe3de25e007-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/333d083c-7d80-4af2-9a4f-53dbf63fd2bc-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/bb29692d-1229-43b7-b61d-5e9ba6b94a76-attachment.md"
        },
        {
          "name": "Cleanup resource 18871",
          "path": "cpma-1259-dev-20261218-r1/e2c48726-ab81-472b-8daa-1de05e0bc271-attachment.md"
        },
        {
          "name": "Cleanup resource 18872",
          "path": "cpma-1259-dev-20261218-r1/a289f139-27a9-4b88-9898-7aeed66e6131-attachment.md"
        },
        {
          "name": "Cleanup storage 19320",
          "path": "cpma-1259-dev-20261218-r1/019763df-ddd8-4841-ae9e-5cacbe6ec1b8-attachment.md"
        },
        {
          "name": "Cleanup storage 19321",
          "path": "cpma-1259-dev-20261218-r1/27ecdfea-fb9d-4c49-8caf-147f3e69ef47-attachment.md"
        },
        {
          "name": "Cleanup storage 19322",
          "path": "cpma-1259-dev-20261218-r1/c5a981fb-0fb4-4d08-8dd8-40f6196cd194-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#draftCreatedThroughUiReopensFromRegistry",
      "status": "PASS",
      "durationMs": 20865,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-001",
      "evidence": [
        {
          "name": "TC-SIF-UI-001 — draft before saving",
          "path": "cpma-1259-dev-20261218-r1/b3efc02e-0650-454e-90d2-280da9a2c973-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/18cea48a-0070-44fd-896c-ea518599c717-attachment.md"
        },
        {
          "name": "TC-SIF-UI-001 — reopened draft from registry",
          "path": "cpma-1259-dev-20261218-r1/a2ce4364-e1d7-4f36-bbfe-a8a2128cc9b8-attachment.png"
        },
        {
          "name": "TC-SIF-UI-001 - final state",
          "path": "cpma-1259-dev-20261218-r1/9f55dfd9-b4dc-4f90-ad46-cff1eef81b16-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cd44377c-4421-4a79-b7d2-290c6f8f9f41-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/15e9fd0a-7c10-4f85-9299-4d4a099a6134-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/704bbcea-09bf-473e-a69f-ca62bd421859-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/0842ed83-065a-4899-ab65-8d1b2694db4c-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/92bfc925-47e6-44c8-b50b-5e58b0d4d319-attachment.md"
        },
        {
          "name": "Cleanup resource 18873",
          "path": "cpma-1259-dev-20261218-r1/384afd85-8590-44da-a34c-8557c0e854c8-attachment.md"
        },
        {
          "name": "Cleanup resource 18874",
          "path": "cpma-1259-dev-20261218-r1/32789eb0-6b8c-42cb-a0ac-f4449d50046f-attachment.md"
        },
        {
          "name": "Cleanup storage 19324",
          "path": "cpma-1259-dev-20261218-r1/ab5704c2-2972-430e-bb28-f62456fca492-attachment.md"
        },
        {
          "name": "Cleanup storage 19325",
          "path": "cpma-1259-dev-20261218-r1/7e1bec84-c3a5-4d8c-8808-316dccbe937f-attachment.md"
        },
        {
          "name": "Cleanup storage 19326",
          "path": "cpma-1259-dev-20261218-r1/1911a2e9-aaf5-4df1-be79-5883a4818e4e-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#editNewModelThroughInvoiceUi",
      "status": "PASS",
      "durationMs": 21673,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-017",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e724450f-e22d-4b1c-9d56-952d526d7884-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/20492eae-4ce4-416c-928b-e1c06d211a1d-attachment.md"
        },
        {
          "name": "TC-SIF-UI-017 — new model in invoice editor",
          "path": "cpma-1259-dev-20261218-r1/0d7275ae-fef5-43f1-b654-5932e016aca0-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/766290bf-6545-440d-a4bb-852e07af8f43-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c362be7e-7db9-4eac-b2b7-adbb22778a59-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c7245c9c-e494-4793-a7bf-45de06bb9ee7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/11f7fad1-ad8e-4930-a387-0e5138daeb25-attachment.md"
        },
        {
          "name": "TC-SIF-UI-017 — saved model and accounting name after reload",
          "path": "cpma-1259-dev-20261218-r1/73175449-5b6a-4dc9-860f-1ee8ddc7398a-attachment.png"
        },
        {
          "name": "TC-SIF-UI-017 — reopened editor retains model and sibling",
          "path": "cpma-1259-dev-20261218-r1/f86ce9c4-a4d7-4f72-b927-d611f1c41504-attachment.png"
        },
        {
          "name": "TC-SIF-UI-017 - final state",
          "path": "cpma-1259-dev-20261218-r1/e95aa0ef-23af-4cc3-b27e-d51488089b14-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/00002fdc-39d0-49cd-9da4-356930872d8e-attachment.md"
        },
        {
          "name": "Edited invoice UI response",
          "path": "cpma-1259-dev-20261218-r1/0e475d43-b0b0-4456-9c66-9bfcc81ee8e2-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/71756882-4987-45f2-b957-ea6dc87bf5e7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/11e8c248-0961-4ec2-8305-1539e7ed9a7a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/792db293-818f-4433-bf19-9aec08e910ed-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3f092ffb-ab4f-4077-beff-ad7ab6d92aa3-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/b3743f24-f953-452f-9e98-ec205d9b42b6-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/e8b5640e-4ea0-4e1d-95c0-d838c7283f39-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/e07b9e83-37b2-4d64-87d3-8bfdaafb6640-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/03321a0f-4363-4eaf-aedd-76aa3297bfc9-attachment.md"
        },
        {
          "name": "Cleanup resource 18875",
          "path": "cpma-1259-dev-20261218-r1/fada489d-a46f-4b1d-83c4-ab5f715bc761-attachment.md"
        },
        {
          "name": "Cleanup resource 18876",
          "path": "cpma-1259-dev-20261218-r1/356897cf-4edc-42b1-92e0-c50751508db2-attachment.md"
        },
        {
          "name": "Cleanup storage 19331",
          "path": "cpma-1259-dev-20261218-r1/0885cb9b-4069-4425-87c9-b7bc60db41b7-attachment.md"
        },
        {
          "name": "Cleanup storage 19332",
          "path": "cpma-1259-dev-20261218-r1/598e6318-d599-4716-8ad6-097476360e72-attachment.md"
        },
        {
          "name": "Cleanup storage 19333",
          "path": "cpma-1259-dev-20261218-r1/0c07bc49-3f39-4792-9834-a46e168fe2e7-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation",
      "status": "PASS",
      "durationMs": 19120,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-004",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/6917ba99-4cfb-4ebc-befa-de6ed53177c2-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/647bf0f8-c0ce-4c2b-8d34-f6e94eb273d0-attachment.md"
        },
        {
          "name": "TC-SIF-UI-004 — equipment Excel preview before confirmation",
          "path": "cpma-1259-dev-20261218-r1/4ddb5f3e-3364-4d64-9541-a2f2caf617b5-attachment.png"
        },
        {
          "name": "Equipment UI receive response",
          "path": "cpma-1259-dev-20261218-r1/68dbb226-3a6c-451a-9c8c-c2deb8d95132-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1de68110-969c-4f80-8f95-03a0b7ba3d16-attachment.md"
        },
        {
          "name": "TC-SIF-UI-004 - final state",
          "path": "cpma-1259-dev-20261218-r1/66540510-74e8-4669-9da5-115a6a221530-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/efd25d95-0c00-4861-987c-5dbadb019139-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/70ff3ea4-f580-41d6-aa0f-900c7e35e089-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/8be2b95e-37be-4b6d-a2d9-a89be8162bf5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/21e8b54a-246e-443e-a22b-c89933c8646c-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/31904121-145e-41b1-98c4-cbf8b6ec121d-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/08216a75-8537-449e-878f-88bc1465d73f-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/b339a37f-e634-4f72-9928-5f0ac38725a6-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/107a0159-a571-40de-9a58-55178e1be00a-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/acfaa823-34d3-4fe6-81fc-0823d73ebdd9-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/564fbf91-f89c-42f4-a5bc-6272fe297873-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/8eda90c3-9d45-4065-9092-3d080086724b-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/6dd3ebda-f6fd-4883-9c4d-8e11d1125aea-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/406dfe6c-8e6d-4947-97e5-aec4e52f6b7a-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/df922053-0387-4234-abe6-d218d5df9bd3-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/1c77c13f-9304-42d4-9b0b-1f33b4d32cc4-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/e5fe101a-b45a-41f0-a74d-4826878ff965-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/9a462693-ae66-4bcd-99a3-caa1f810331b-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/2d325ce2-da61-4f75-bb89-29bef52c9b4e-attachment.md"
        },
        {
          "name": "Cleanup resource 18878",
          "path": "cpma-1259-dev-20261218-r1/882e248c-91b0-44ff-9c3f-6b98b936eec7-attachment.md"
        },
        {
          "name": "Cleanup resource 18879",
          "path": "cpma-1259-dev-20261218-r1/a8d77f75-1c29-4ace-905d-a621fc8b8155-attachment.md"
        },
        {
          "name": "Cleanup storage 19338",
          "path": "cpma-1259-dev-20261218-r1/fef85605-e08a-4d44-88b9-8f915bb9b5e1-attachment.md"
        },
        {
          "name": "Cleanup storage 19339",
          "path": "cpma-1259-dev-20261218-r1/b53a20e3-561e-4270-9e78-09ce77f60740-attachment.md"
        },
        {
          "name": "Cleanup storage 19340",
          "path": "cpma-1259-dev-20261218-r1/2d171abb-5b71-4e57-a4f1-8d8ff16527fa-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#excelPreviewAndReceiveSaveInvoiceTogether",
      "status": "FAIL",
      "durationMs": 7589,
      "errorMessage": "com/erp/pages/InvoiceImportPage",
      "errorTrace": "java.lang.NoClassDefFoundError: com/erp/pages/InvoiceImportPage\nat com.erp.tests.ui.SupplierInvoiceFlowUiTest.excelPreviewAndReceiveSaveInvoiceTogether(SupplierInvoiceFlowUiTest.java:414)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\nat java.base/java.lang.reflect.Method.invoke(Method.java:565)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\nCaused by: java.lang.ClassNotFoundException: com.erp.pages.InvoiceImportPage\nat java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:580)\nat java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:490)\n... 31 more",
      "testCaseId": "TC-SIF-UI-002",
      "evidence": [
        {
          "name": "TC-SIF-UI-002 - failure",
          "path": "cpma-1259-dev-20261218-r1/ec0a1232-57be-40c5-923b-0b51e7f0eb73-attachment.png"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/55816888-87f5-4773-901d-1751cbabc6db-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6f200354-4eb7-44f8-9905-8778c3518b93-attachment.md"
        },
        {
          "name": "Cleanup resource 18882",
          "path": "cpma-1259-dev-20261218-r1/91cf0e34-bfb6-4e52-85e1-ebb8153bbc2b-attachment.md"
        },
        {
          "name": "Cleanup resource 18883",
          "path": "cpma-1259-dev-20261218-r1/adb3baf5-6661-49eb-b415-30cf34c30b67-attachment.md"
        },
        {
          "name": "Cleanup storage 19348",
          "path": "cpma-1259-dev-20261218-r1/10507944-60c3-4a45-80cc-daf1496b5ea5-attachment.md"
        },
        {
          "name": "Cleanup storage 19349",
          "path": "cpma-1259-dev-20261218-r1/0e7f0065-9813-4694-9d1a-4ff26be86080-attachment.md"
        },
        {
          "name": "Cleanup storage 19350",
          "path": "cpma-1259-dev-20261218-r1/5d2aaae5-464a-4e18-a2fa-1dc8a0e23174-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#identifyNewModelThroughInvoiceUi",
      "status": "PASS",
      "durationMs": 20079,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-018",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/575a3ed0-6735-4c37-95b4-877f700e3cd0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/133d9772-1abc-4f9e-89cc-7c7095b715ee-attachment.md"
        },
        {
          "name": "TC-SIF-UI-018 — new model during identification",
          "path": "cpma-1259-dev-20261218-r1/a8f72385-83ad-45c9-8e8b-bca409c3f66f-attachment.png"
        },
        {
          "name": "Identify model UI response",
          "path": "cpma-1259-dev-20261218-r1/f32c3716-b225-41b5-adf7-c51ad9142c99-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f0137658-22eb-4ef4-a171-134cfa0cf3ca-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5534d68b-e6da-491e-a227-f7bb551b0971-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/761dfe2b-9253-4152-a7f1-4b4f58b2acf3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cf3da6ad-ea5f-450d-9e4f-cf19c0c8298a-attachment.md"
        },
        {
          "name": "TC-SIF-UI-018 — identified model after reload",
          "path": "cpma-1259-dev-20261218-r1/f7d7b4af-36a5-4e9f-80a3-ca07eab09ee2-attachment.png"
        },
        {
          "name": "TC-SIF-UI-018 - final state",
          "path": "cpma-1259-dev-20261218-r1/849c2098-9fc1-4e8d-a06d-d90f6637814a-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/9658c6af-84cb-4c89-87e2-64bf383f86f4-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/b988255a-49e1-4024-ba54-8f08ee58c059-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/75c05d50-5e29-4a02-9134-176849db0544-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9d2517cd-5fba-41e1-adc0-bf01b47e13dc-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/b1d19ca9-1954-4434-bb9b-15f2065ff429-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/34921e92-bb7a-435b-93f6-59322a5f466b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b4204159-bc48-4afd-9e2d-93a8ea659d86-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/9f9dad0a-39ec-47d3-b0e4-05c87a841fc1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/37ff5f33-a1ad-4486-97f4-7f072acbf53e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/ab318abf-6534-44f1-8c74-8230f3727f83-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/c060cf48-67fe-413c-9e8b-bc81c6a0db3d-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6f65a6e6-5e60-4da1-96af-d023bb1e47ef-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/cda964a4-1d7f-4007-a201-106e05f9b16d-attachment.md"
        },
        {
          "name": "Cleanup resource 18884",
          "path": "cpma-1259-dev-20261218-r1/faeedea7-7a33-4ce3-be54-90ac0c4d7792-attachment.md"
        },
        {
          "name": "Cleanup resource 18885",
          "path": "cpma-1259-dev-20261218-r1/b569be87-4f9a-4616-a42a-ec2732bd2ed8-attachment.md"
        },
        {
          "name": "Cleanup storage 19352",
          "path": "cpma-1259-dev-20261218-r1/87b33b4f-a68c-4064-a880-f41a1ab7df4b-attachment.md"
        },
        {
          "name": "Cleanup storage 19353",
          "path": "cpma-1259-dev-20261218-r1/201eb7fa-ae03-4400-97b4-72d50a2c32e9-attachment.md"
        },
        {
          "name": "Cleanup storage 19354",
          "path": "cpma-1259-dev-20261218-r1/90c4bbff-2b59-4efe-ba20-857ea7399aee-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#kitCompositionPopupReturnsAndLatePartClosesInvoice",
      "status": "PASS",
      "durationMs": 14944,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-008",
      "evidence": [
        {
          "name": "KIT_SPECIFICATION_CREATE_VERSION",
          "path": "cpma-1259-dev-20261218-r1/21882f3a-4ae6-4093-9270-bea7771145f9-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/f9209de1-c07b-4f97-bbdf-8bb089f6352b-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/8a9d50ed-7310-41c8-87af-677f9694f142-attachment.md"
        },
        {
          "name": "TC-SIF-UI-008 — frozen kit composition in receipt popup",
          "path": "cpma-1259-dev-20261218-r1/1a5dded4-52ad-4ada-a59d-580f1fa0f15d-attachment.png"
        },
        {
          "name": "TC-SIF-UI-008 — late part confirmation",
          "path": "cpma-1259-dev-20261218-r1/b2339778-86b2-43e2-a416-2ae64e746544-attachment.png"
        },
        {
          "name": "UI late kit part response",
          "path": "cpma-1259-dev-20261218-r1/ff8749df-367d-475b-8bd3-16f647d362c6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/89b26b3d-949d-49ab-a36f-21ef5e52741a-attachment.md"
        },
        {
          "name": "TC-SIF-UI-008 - final state",
          "path": "cpma-1259-dev-20261218-r1/1ac5c3b3-f505-4f05-9fe7-6aefabedabee-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8124ef11-c9da-47bc-86c2-842d020efb60-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/dfdf778b-d9d5-4db1-8f7a-8f56e15b5f9a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/9715403c-b527-484e-a27f-3ae31728c73a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/626a5318-49fe-4b98-8bd5-5dd828b6a1af-attachment.md"
        },
        {
          "name": "EQUIPMENT_KIT_UNGROUP",
          "path": "cpma-1259-dev-20261218-r1/7e3c1c63-27de-44c9-bba3-7ba35dfa1d69-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/8f95796a-440a-4dc7-920a-45a6404d1c24-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/fa4677d4-a9d7-4ba2-aef8-4d93918410c6-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/8d63694a-0ad4-4777-9731-129a1130dd3b-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/388d24d0-1e6a-4992-8d37-558608e3161d-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/af08e149-834c-4008-afed-b44deea1980f-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/0905b093-b879-413d-9538-9f7f697b2141-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/2060fc3f-aaed-4e8a-843b-dedab1b3bd59-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/aa0f298f-e60e-4126-91cf-1d85e63ccc29-attachment.md"
        },
        {
          "name": "KIT_SPECIFICATION_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/c3bb0d78-414f-45b2-bf10-2fe4db909c0f-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/e34b9580-39df-4e15-97e0-c4d65f9683fa-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/1c36c39f-b153-45f1-80c7-e4005a580d7e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8a8d6e65-b04e-4bc9-8602-b5635efae2fd-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/40b65810-4638-45fc-8b31-a950b915b35d-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/4caf98e0-d049-438d-a036-1dfa3ba7a1d0-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/0731e3cf-6907-4468-bc4c-6bc15de801d3-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/c103faec-077d-4967-a0b7-a888a79dc1b8-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/7a6f35e7-916f-4191-a2df-105452546563-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/56565b57-f4ae-4708-8777-83f936758842-attachment.md"
        },
        {
          "name": "Cleanup resource 18886",
          "path": "cpma-1259-dev-20261218-r1/17d1b6e3-1425-472e-848a-9aeec0b7e0d9-attachment.md"
        },
        {
          "name": "Cleanup resource 18887",
          "path": "cpma-1259-dev-20261218-r1/3804c6c3-984a-4d30-942a-aeedff57bf49-attachment.md"
        },
        {
          "name": "Cleanup storage 19356",
          "path": "cpma-1259-dev-20261218-r1/1e20056f-5fab-48b5-942c-cdc82b3a5378-attachment.md"
        },
        {
          "name": "Cleanup storage 19357",
          "path": "cpma-1259-dev-20261218-r1/a5c87178-e5f3-438c-b189-84454f948fef-attachment.md"
        },
        {
          "name": "Cleanup storage 19358",
          "path": "cpma-1259-dev-20261218-r1/0dff771a-1379-4ba4-9151-3198d95c172e-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#longNamesAndMultiplePositionsFitInvoiceDialog",
      "status": "PASS",
      "durationMs": 40070,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-020",
      "evidence": [
        {
          "name": "TC-SIF-UI-020 — 1083x834 before footer",
          "path": "cpma-1259-dev-20261218-r1/be02b3ae-3d09-4b4c-b155-97d2307b079d-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 1083x834 footer",
          "path": "cpma-1259-dev-20261218-r1/e72364b9-a4cb-45b4-8485-a29cf0f81f17-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 768x900 before footer",
          "path": "cpma-1259-dev-20261218-r1/26ade160-0713-49c2-a695-730c29a78a40-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 768x900 footer",
          "path": "cpma-1259-dev-20261218-r1/b79f18e9-3b86-4c50-9825-7fc36fcbc238-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 1366x900 before footer",
          "path": "cpma-1259-dev-20261218-r1/7fcf4a6b-99aa-4eec-8d75-0294965a5903-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 1366x900 footer",
          "path": "cpma-1259-dev-20261218-r1/d57ef253-5c5f-4759-bf0f-ef4a4843dc10-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 - final state",
          "path": "cpma-1259-dev-20261218-r1/85f0707c-d08f-4bb5-8d57-0b9e57c85fd3-attachment.png"
        },
        {
          "name": "TC-SIF-UI-020 — 1083x834 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/a6e042f7-6413-450d-9fb9-af8b92adc8d8-attachment.md"
        },
        {
          "name": "TC-SIF-UI-020 — 1083x834 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/edd616da-28d8-4da0-bca4-533e4f6c5d07-attachment.md"
        },
        {
          "name": "TC-SIF-UI-020 — 768x900 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/5bc46476-2088-485b-a991-b711dc02e36f-attachment.md"
        },
        {
          "name": "TC-SIF-UI-020 — 768x900 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/2d93ae06-52e4-4675-b0e9-026ea307356c-attachment.md"
        },
        {
          "name": "TC-SIF-UI-020 — 1366x900 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/b03aecc4-5c1f-424c-828c-7443f6d489ab-attachment.md"
        },
        {
          "name": "TC-SIF-UI-020 — 1366x900 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/160546b0-3d9c-46ce-9f3d-1ce818ce610b-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/fbef67e8-472f-446a-9042-facc221a31b8-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/453b3506-8583-428e-bff0-9fcfe670c5ff-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/a4dd5c8d-8dc8-4ed1-97ee-5d48de34760f-attachment.md"
        },
        {
          "name": "Cleanup resource 18888",
          "path": "cpma-1259-dev-20261218-r1/38efea0c-d5da-4a2b-a38a-8115d4ee3ca7-attachment.md"
        },
        {
          "name": "Cleanup resource 18889",
          "path": "cpma-1259-dev-20261218-r1/bee8e76d-e2a4-4d37-a2bc-564cb57ebacd-attachment.md"
        },
        {
          "name": "Cleanup storage 19360",
          "path": "cpma-1259-dev-20261218-r1/86c093e6-8a37-4fea-8bcf-6c204c0687f5-attachment.md"
        },
        {
          "name": "Cleanup storage 19361",
          "path": "cpma-1259-dev-20261218-r1/98977051-db80-4fbb-850c-b8a65f7b0a25-attachment.md"
        },
        {
          "name": "Cleanup storage 19362",
          "path": "cpma-1259-dev-20261218-r1/563fb832-593b-4969-b087-a036175de2f1-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#manualSumCanBeEnteredAndSurvivesSaveAndReopen",
      "status": "PASS",
      "durationMs": 22509,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-009",
      "evidence": [
        {
          "name": "TC-SIF-UI-009 — all fields before manual sum entry",
          "path": "cpma-1259-dev-20261218-r1/a1e285b7-efb1-47cb-b0eb-22c948071811-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/062a8a1e-0fdd-4133-b52b-827947785151-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8c62546b-19d6-49f2-bd24-80d605900e2f-attachment.md"
        },
        {
          "name": "TC-SIF-UI-009 — manually entered sum after reopening",
          "path": "cpma-1259-dev-20261218-r1/949f8cb3-68bb-4f62-8b47-62709583cdb3-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4f19f932-8769-46b7-afc9-17f11cb6b66e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a745171f-8a00-4d6a-bcc9-91fa46ee9a1d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2535757a-5909-4d25-aa6b-1653bc196d71-attachment.md"
        },
        {
          "name": "TC-SIF-UI-009 — manual priority after persisted replay",
          "path": "cpma-1259-dev-20261218-r1/12555056-1dcd-4282-8e07-2984bccde423-attachment.png"
        },
        {
          "name": "TC-SIF-UI-009 - final state",
          "path": "cpma-1259-dev-20261218-r1/f5f03f4d-d2dc-4b3c-be2b-d245300fdd56-attachment.png"
        },
        {
          "name": "Edited invoice UI response",
          "path": "cpma-1259-dev-20261218-r1/2a5e10fb-70aa-443e-a5cd-68f1d4124188-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/145f7a99-c690-4928-8246-47dbb4cf9ae0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/69dc08d6-542f-403a-aae8-6683657ff379-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b5101fcb-8711-4e1c-8022-3c28c0beba7e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/1b8457fb-a35a-4872-ba27-fd299c5d8ca3-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/11c27a98-c3c3-4068-8151-2cc84fdf838a-attachment.md"
        },
        {
          "name": "Cleanup resource 18890",
          "path": "cpma-1259-dev-20261218-r1/100cc36f-5eb5-4cca-ac50-337c4f950bf4-attachment.md"
        },
        {
          "name": "Cleanup resource 18891",
          "path": "cpma-1259-dev-20261218-r1/af649acf-46b7-40a1-ba90-cc7f0b904149-attachment.md"
        },
        {
          "name": "Cleanup storage 19364",
          "path": "cpma-1259-dev-20261218-r1/b58d52c4-4d28-476f-a274-50e28ad19aa4-attachment.md"
        },
        {
          "name": "Cleanup storage 19365",
          "path": "cpma-1259-dev-20261218-r1/a6d64c91-3429-48db-8077-efb0de0065dc-attachment.md"
        },
        {
          "name": "Cleanup storage 19366",
          "path": "cpma-1259-dev-20261218-r1/214107c0-a315-4fdb-a4a3-31079758d1e8-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#manualSumWithoutPricePersistsAcrossUiCreateAndEdit",
      "status": "PASS",
      "durationMs": 28739,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-012",
      "evidence": [
        {
          "name": "TC-SIF-UI-012 — manual sum without price before create",
          "path": "cpma-1259-dev-20261218-r1/191c0e35-a1b6-4d73-9a7e-261d4f0d7e95-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/57a0ae2c-a322-41b7-b310-fd27815a1836-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c66ffd16-4ecf-4612-94d4-e84226a76898-attachment.md"
        },
        {
          "name": "TC-SIF-UI-012 — first price entry preserves manual 99.99",
          "path": "cpma-1259-dev-20261218-r1/b73e1919-0ccf-40ee-9033-668de960d5b3-attachment.png"
        },
        {
          "name": "TC-SIF-UI-012 — edit manual sum with price still empty",
          "path": "cpma-1259-dev-20261218-r1/a8492800-13b9-4fcd-af02-0d544ac153b0-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3b54d9af-6f4a-4af5-ab07-622a4978fa00-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8e18a097-985b-42f9-96ae-74433f1f4eaf-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/918ed3f2-f257-40a4-92e8-f3b2a7a00bfb-attachment.md"
        },
        {
          "name": "TC-SIF-UI-012 — reopened edit preserves empty price and manual sum",
          "path": "cpma-1259-dev-20261218-r1/fe2f041b-cf0d-49c0-a099-23ae8d6e93ec-attachment.png"
        },
        {
          "name": "TC-SIF-UI-012 - final state",
          "path": "cpma-1259-dev-20261218-r1/1604db17-1b52-49eb-aa9c-c3e9cd0060c0-attachment.png"
        },
        {
          "name": "Edited invoice UI response",
          "path": "cpma-1259-dev-20261218-r1/c58b2329-a21a-4308-a9ec-dd73644f548c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e236fbb1-fa8f-42fe-9a8b-1beffe5b7011-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/4ea1eef5-fcea-41ec-90ca-aa6fbddb32df-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/72058747-79f9-40c8-a609-62b01705b00a-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/1a9d352f-ffe7-4ff6-b957-25c04330aac2-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/3e899a1d-7012-4e66-9b29-e22690fd2c15-attachment.md"
        },
        {
          "name": "Cleanup resource 18892",
          "path": "cpma-1259-dev-20261218-r1/2715177d-75df-46ab-b976-e2981bb1581a-attachment.md"
        },
        {
          "name": "Cleanup resource 18893",
          "path": "cpma-1259-dev-20261218-r1/af8bce3b-c482-4a5e-ab8c-915561470176-attachment.md"
        },
        {
          "name": "Cleanup storage 19368",
          "path": "cpma-1259-dev-20261218-r1/10143809-4746-49eb-b036-af0229b9139d-attachment.md"
        },
        {
          "name": "Cleanup storage 19369",
          "path": "cpma-1259-dev-20261218-r1/a1ba89c5-0f19-4783-89a5-3469b38d0406-attachment.md"
        },
        {
          "name": "Cleanup storage 19370",
          "path": "cpma-1259-dev-20261218-r1/74c03097-75e8-41a6-b48c-9869982d18ae-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#newModelCanBeCreatedAndReopenedThroughInvoiceUi",
      "status": "PASS",
      "durationMs": 26315,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-015",
      "evidence": [
        {
          "name": "TC-SIF-UI-015 — new model selected before persistence",
          "path": "cpma-1259-dev-20261218-r1/ae61e0a0-91ba-44ed-ac9c-9475c6bedf85-attachment.png"
        },
        {
          "name": "Create model UI response",
          "path": "cpma-1259-dev-20261218-r1/7b69ce02-03f0-412a-ad58-d423a00d52d7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/96c80a66-78c5-4e61-ba3f-63b07e17ad7e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f84a69a2-bc73-4684-b003-710b4a565fb6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f9b1103f-75fb-49c4-be7d-7fa3665554dd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2312c441-5b79-4c1e-a918-dd73a9d0dae1-attachment.md"
        },
        {
          "name": "TC-SIF-UI-015 — persisted model on reopened invoice",
          "path": "cpma-1259-dev-20261218-r1/b51a8060-3edd-4644-a802-35281a37b6d2-attachment.png"
        },
        {
          "name": "TC-SIF-UI-015 — model and document data in reopened editor",
          "path": "cpma-1259-dev-20261218-r1/2e2ac470-89ab-4c07-87c3-33b94a3fdc9b-attachment.png"
        },
        {
          "name": "TC-SIF-UI-015 - final state",
          "path": "cpma-1259-dev-20261218-r1/939b513b-6878-4f31-9a12-b66286c739fc-attachment.png"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/78c32b51-3939-4e06-9634-9eae50ec29f9-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8c25bfb8-2422-4fa3-99ec-c0f60930e622-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/04ab3f82-6fc4-47d9-95e2-d4270455c613-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/02acbb99-3195-4ea5-ae1f-d1b1eb59c7b5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7b610d4f-cad0-4087-a10f-618cbde264c5-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6dc575af-f00f-4673-aa5f-7d48a8bd0e48-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/8b02f43a-1996-4177-b475-9bc5b0339a54-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/82624dce-515d-450f-8eed-9c0e424c6689-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/8a392a92-cc9d-4455-9c6d-c549a281b566-attachment.md"
        },
        {
          "name": "Cleanup resource 18894",
          "path": "cpma-1259-dev-20261218-r1/e2244064-7201-447a-b180-b84db6bb0c7e-attachment.md"
        },
        {
          "name": "Cleanup resource 18895",
          "path": "cpma-1259-dev-20261218-r1/b8ea28f3-6379-4a36-ae91-86092562b126-attachment.md"
        },
        {
          "name": "Cleanup storage 19372",
          "path": "cpma-1259-dev-20261218-r1/a4640e05-6535-4a21-bc45-9fb75628a5fa-attachment.md"
        },
        {
          "name": "Cleanup storage 19373",
          "path": "cpma-1259-dev-20261218-r1/7c28ca99-b918-4349-9165-bd3de94a7b54-attachment.md"
        },
        {
          "name": "Cleanup storage 19374",
          "path": "cpma-1259-dev-20261218-r1/333295ca-9ce2-45b2-b52a-09ee35a8c427-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#positionsDialogSavesManualSumWithoutPrice",
      "status": "PASS",
      "durationMs": 17443,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-014",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a656d8f8-98e7-4668-a8b0-f1a996b5f3b8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ffe7107b-c881-4604-801f-807ddda597f4-attachment.md"
        },
        {
          "name": "TC-SIF-UI-014 — entered line sum edited without price",
          "path": "cpma-1259-dev-20261218-r1/206814e2-3ea5-4fe8-94ab-ca11bf194e8d-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c75dcfb6-6588-4239-8fad-0bc6be5add15-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f0116ef0-afc7-4970-a1c2-df49b897ad1e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/64a29578-5af2-4319-842a-d2481c5d4c82-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/f6c96e5b-13a0-44b0-82c3-86318c6b18f7-attachment.md"
        },
        {
          "name": "TC-SIF-UI-014 — reopened positions retains manual sum",
          "path": "cpma-1259-dev-20261218-r1/3befcbfa-5956-4c0f-a214-a0e549ec75e3-attachment.png"
        },
        {
          "name": "TC-SIF-UI-014 - final state",
          "path": "cpma-1259-dev-20261218-r1/982571f7-6442-476c-8a1b-9455e4e71d79-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/12db1748-aafe-4adf-afd7-b4f0484a4a80-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/11935b5c-bf5f-45f5-adea-d86926da62b5-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/aa403d6d-d295-4539-99bd-b5815d217bd1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/750e8552-0b50-4d19-ac56-c1fb4034b379-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/0d778944-7a40-42b8-bfd9-e9683c3e080b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/bdeb4beb-7fd8-4f8d-9b0e-831d402db39a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f978ea6b-89e0-478c-a73c-7a136e4d4e30-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/139a4b2e-6293-4d64-96e5-afb0aca4c13c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ab709a50-d577-4614-b886-f44ec4a82d7b-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/2363e86e-5911-42cd-b5e4-40f0b77188af-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/39f8fedf-b72d-4868-8aa8-0cd4b69eecb4-attachment.md"
        },
        {
          "name": "Cleanup resource 18896",
          "path": "cpma-1259-dev-20261218-r1/18e9e462-b801-483f-8610-055a838cfd80-attachment.md"
        },
        {
          "name": "Cleanup resource 18897",
          "path": "cpma-1259-dev-20261218-r1/149747da-2460-4802-a3a2-a0889dd63bde-attachment.md"
        },
        {
          "name": "Cleanup storage 19376",
          "path": "cpma-1259-dev-20261218-r1/925e1528-51a7-4810-b287-d2ca650914ad-attachment.md"
        },
        {
          "name": "Cleanup storage 19377",
          "path": "cpma-1259-dev-20261218-r1/b4d4a533-4cfc-47d4-8a1b-fb11b9670f44-attachment.md"
        },
        {
          "name": "Cleanup storage 19378",
          "path": "cpma-1259-dev-20261218-r1/27ae8275-b42b-45ea-9f38-a6acd3722b80-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#receiptInvoiceDialogFitsWithoutHorizontalScroll",
      "status": "PASS",
      "durationMs": 22155,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-019",
      "evidence": [
        {
          "name": "STORAGE_PUT_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/7390be01-6bfc-499d-88ef-74bab323f6b0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4e5af26b-aae4-4ed4-8145-8eb0f7b868db-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/f1d3b498-79c2-43b4-ac4d-974fdb25c8ae-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 1083x834 before footer",
          "path": "cpma-1259-dev-20261218-r1/9b785e74-66de-481e-82f5-063d37d57741-attachment.png"
        },
        {
          "name": "TC-SIF-UI-019 — 1083x834 footer",
          "path": "cpma-1259-dev-20261218-r1/1da81a51-30f3-415c-9bcb-cf2f685ff8a1-attachment.png"
        },
        {
          "name": "TC-SIF-UI-019 — 768x900 before footer",
          "path": "cpma-1259-dev-20261218-r1/0b557ac8-e57f-496e-a379-63651310119b-attachment.png"
        },
        {
          "name": "TC-SIF-UI-019 — 768x900 footer",
          "path": "cpma-1259-dev-20261218-r1/59c65c92-1aa2-45cc-a7ed-c4e2eec8850a-attachment.png"
        },
        {
          "name": "TC-SIF-UI-019 — 1366x900 before footer",
          "path": "cpma-1259-dev-20261218-r1/b2b04ff5-7dc4-4604-b109-2e86f30f6ee0-attachment.png"
        },
        {
          "name": "TC-SIF-UI-019 — 1366x900 footer",
          "path": "cpma-1259-dev-20261218-r1/df3b7acf-5378-4618-b12d-6ff13c482ee3-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2aa0cc5c-b523-4f1e-8aee-f09b05d8024c-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/5f5c3480-f922-44a0-b923-89688c2cb210-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 - final state",
          "path": "cpma-1259-dev-20261218-r1/853211ab-6048-4a6f-bd3b-c9c1639bc972-attachment.png"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/96dc689c-100c-4555-b53f-497d3b976a69-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/49b430f8-aaa5-4bc3-826a-767d7c55548a-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 1083x834 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/31337392-62d2-45a1-92e3-8220adef5123-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 1083x834 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/38fb802a-4006-466d-958e-fcb8e588ce82-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 768x900 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/361d5396-4c1d-4fa1-8677-c428763c57ea-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 768x900 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/04120eb3-1004-4c1a-940b-99e896bd5866-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 1366x900 initial bounds",
          "path": "cpma-1259-dev-20261218-r1/9213d2f4-ad4b-46d0-8fca-cb090f86397f-attachment.md"
        },
        {
          "name": "TC-SIF-UI-019 — 1366x900 footer bounds",
          "path": "cpma-1259-dev-20261218-r1/60b3554f-d3f1-4195-95cb-52f009d1bf5d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5bd6cedd-b747-4f79-b825-fb17b72c8b63-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/094b8406-3dc0-4182-8896-74c8eb022cf9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/958dd951-985e-4532-8906-c937be11e508-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/058faaa7-1142-41d1-a211-f4d7aa40cff4-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/0b8cea3a-6145-4d4b-b83a-b82382028096-attachment.md"
        },
        {
          "name": "Cleanup resource 18898",
          "path": "cpma-1259-dev-20261218-r1/beeb0e16-0073-4921-a3f9-3485d85e215d-attachment.md"
        },
        {
          "name": "Cleanup resource 18899",
          "path": "cpma-1259-dev-20261218-r1/cb173259-9a12-4adb-9725-0ffce489e8c1-attachment.md"
        },
        {
          "name": "Cleanup resource 18900",
          "path": "cpma-1259-dev-20261218-r1/2a0830d5-d388-4bf5-975a-07f083d73686-attachment.md"
        },
        {
          "name": "Cleanup storage 19380",
          "path": "cpma-1259-dev-20261218-r1/4e83ac47-9d61-4c04-91eb-dff6af43b61f-attachment.md"
        },
        {
          "name": "Cleanup storage 19381",
          "path": "cpma-1259-dev-20261218-r1/924d024b-95cc-4630-b0c1-5e8ee73bef3e-attachment.md"
        },
        {
          "name": "Cleanup storage 19382",
          "path": "cpma-1259-dev-20261218-r1/b537c4c2-51a3-40c7-8107-70f61b21a6a1-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#receivingFromInvoicePrefillsOnlyOutstandingQuantity",
      "status": "PASS",
      "durationMs": 15743,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-005",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9bdfa749-c701-4a3c-af1d-fc5aecd88070-attachment.md"
        },
        {
          "name": "TC-SIF-UI-005 — remaining quantity and invoice header",
          "path": "cpma-1259-dev-20261218-r1/c820947f-04a3-4118-9c5a-433d99c72650-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/64554d56-6ecb-4b1b-be1f-0f8b5da54750-attachment.md"
        },
        {
          "name": "TC-SIF-UI-005 - final state",
          "path": "cpma-1259-dev-20261218-r1/3a9581b6-7f6f-4d8d-bbd1-4ee6eab71590-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/a3d577cd-4620-4137-be84-3d9aa82466bb-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/5c5deb25-d1d3-4bd3-94a3-ab3efc05af5b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/10b47721-c6a4-46eb-bd53-f88fb871d217-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/2c3b2db3-8e04-41c8-ab1e-1822eafdc1cd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/1839a148-83a2-4479-8f7c-c8c7db41579d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2974c7a4-aa79-442c-a108-d4f9bec42211-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6f51b0b0-2b95-458e-b3a6-b3482fcd4635-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/23c67ad2-5b34-4400-8996-28cb7f315ae0-attachment.md"
        },
        {
          "name": "Cleanup resource 18902",
          "path": "cpma-1259-dev-20261218-r1/86ca7135-3f1f-4537-bdde-f1d1f996a9a6-attachment.md"
        },
        {
          "name": "Cleanup resource 18903",
          "path": "cpma-1259-dev-20261218-r1/5f6f74bd-22ea-4e9e-b6ab-f783c3811489-attachment.md"
        },
        {
          "name": "Cleanup storage 19387",
          "path": "cpma-1259-dev-20261218-r1/32da894f-d47a-4345-8598-c1743494f879-attachment.md"
        },
        {
          "name": "Cleanup storage 19388",
          "path": "cpma-1259-dev-20261218-r1/db451e22-c5ff-450f-81b7-d4516373b7c2-attachment.md"
        },
        {
          "name": "Cleanup storage 19389",
          "path": "cpma-1259-dev-20261218-r1/091c4f3c-6e35-4780-89da-dcba52e155e3-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow",
      "status": "PASS",
      "durationMs": 14726,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-007",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/cad8322d-8b92-493f-bee1-c15fa77829e8-attachment.md"
        },
        {
          "name": "TC-SIF-UI-007 — four statuses and attention reason",
          "path": "cpma-1259-dev-20261218-r1/5a9dfcc4-f274-42e4-957e-ac2f5e1e836e-attachment.png"
        },
        {
          "name": "TC-SIF-UI-007 - final state",
          "path": "cpma-1259-dev-20261218-r1/f8b687a3-fa8e-420f-9a9b-0930f828b42d-attachment.png"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/aa6f9a73-4430-4c3a-ba37-eceb2aabade4-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/ebac35c9-1098-48b0-89f3-2c4b5ee5208b-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/5e37a982-511b-4314-9cde-5980186e546a-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/fcbaa039-d889-464a-995e-c91d254e7b8a-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/d6a6ae9f-7d24-4e07-b66d-613797e7a075-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d6c86ce4-056f-47ac-b293-73c96ce20ef4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/67d682e2-5ff1-47a8-8dbf-ace86db69f0e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/fb1b8967-0961-4b37-b75b-3a4ef52cc861-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/19a78435-11a1-4e70-b380-37e9284a4915-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/399f9636-42d2-4892-af2b-883be1322159-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7f588335-3543-49b3-a4a4-0450befb496d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d6516e11-805f-4823-bb83-d81a75bfb632-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/6cc22f30-85ee-495e-a315-1eb95c464852-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/05d3d0b7-e440-4d34-b6a7-695fc9abbf28-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/404759f9-04d0-49c3-854d-8cfc3bd9438c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f2fc6f45-7f02-470d-8d23-48505c79e20d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ed22cb32-9e87-4dbc-811e-3344839fb02d-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8024a083-a705-491d-9364-64bceb728400-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b06281a4-ab42-43d5-a2b7-02ccdb4f1981-attachment.md"
        },
        {
          "name": "Cleanup resource 18904",
          "path": "cpma-1259-dev-20261218-r1/d1776d2b-b1ed-4cf1-82ab-a1c9da4a60e1-attachment.md"
        },
        {
          "name": "Cleanup resource 18905",
          "path": "cpma-1259-dev-20261218-r1/e099bf3f-8296-4d23-84d1-30f40dd119e8-attachment.md"
        },
        {
          "name": "Cleanup storage 19391",
          "path": "cpma-1259-dev-20261218-r1/b1da40e7-2a19-47c7-993f-e5f313340204-attachment.md"
        },
        {
          "name": "Cleanup storage 19392",
          "path": "cpma-1259-dev-20261218-r1/5f930211-402a-4424-a1e4-5413bf906931-attachment.md"
        },
        {
          "name": "Cleanup storage 19393",
          "path": "cpma-1259-dev-20261218-r1/fd06ed94-6fdf-4d9b-ac9b-2352e7fec004-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.ui.SupplierInvoiceFlowUiTest#reopenedCardSupportsAddingAndRemovingPositions",
      "status": "PASS",
      "durationMs": 17986,
      "errorMessage": null,
      "testCaseId": "TC-SIF-UI-003",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e4c978b0-6a2a-4b3a-a5d5-6faab7a3b5ca-attachment.md"
        },
        {
          "name": "TC-SIF-UI-003 — adding to reopened invoice",
          "path": "cpma-1259-dev-20261218-r1/1bb90c47-f48d-4b9c-94ce-e36e5a252fab-attachment.png"
        },
        {
          "name": "TC-SIF-UI-003 — deleted matched position releases quantity",
          "path": "cpma-1259-dev-20261218-r1/faa315fa-3a95-4798-ae8c-e08783717547-attachment.png"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a57950d1-78d1-48b2-83e8-a2110f93922d-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/065e396f-2732-4c45-8245-7cb14d2f8eed-attachment.md"
        },
        {
          "name": "TC-SIF-UI-003 - final state",
          "path": "cpma-1259-dev-20261218-r1/4f0d988c-6bfa-4a3d-89ef-d455645c83f8-attachment.png"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/ba34bf48-2d1e-455c-8d48-01571d193dbf-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/243b5704-f34f-493e-9ee5-44d814fad47a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ae16bd6e-8799-4cf8-ab89-c6b3d1b80d96-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/ee53be89-fe4e-4568-81c4-79fea6562440-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cbccdf25-8acf-4cb6-830b-9fa0fbeef1ea-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/5619eaca-5c7a-4770-aec4-b90fa6d2d73e-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/69b83487-11d9-49cc-adc5-47605c3a6b92-attachment.md"
        },
        {
          "name": "Cleanup resource 18906",
          "path": "cpma-1259-dev-20261218-r1/e4ad224a-51a4-4e6b-a209-cd11e3bee640-attachment.md"
        },
        {
          "name": "Cleanup resource 18907",
          "path": "cpma-1259-dev-20261218-r1/67876be9-b10d-4d10-a99d-ffc288616ede-attachment.md"
        },
        {
          "name": "Cleanup storage 19395",
          "path": "cpma-1259-dev-20261218-r1/2d410b1e-2ea2-45f9-95d3-3f463acff31b-attachment.md"
        },
        {
          "name": "Cleanup storage 19396",
          "path": "cpma-1259-dev-20261218-r1/e97fcc53-b6a8-4530-be5d-f59b0077ac16-attachment.md"
        },
        {
          "name": "Cleanup storage 19397",
          "path": "cpma-1259-dev-20261218-r1/ffff0e34-ccb7-47cd-8eb0-6f1fc0df8b25-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#ambiguousEquipmentRequiresUserConfirmationBeforeMatching",
      "status": "FAIL",
      "durationMs": 3670,
      "errorMessage": "[Ambiguous model-only candidates require explicit selection] \nexpected: 0.0\n but was: 1.0",
      "errorTrace": "org.opentest4j.AssertionFailedError: [Ambiguous model-only candidates require explicit selection] \nexpected: 0.0\n but was: 1.0\nat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.ambiguousEquipmentRequiresUserConfirmationBeforeMatching(SupplierInvoiceFlowApiTest.java:707)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\nat java.base/java.lang.reflect.Method.invoke(Method.java:565)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testCaseId": "TC-SIF-API-015",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/9871e28b-77c0-4341-b348-18e53dcddbed-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/53578b9d-52e6-4f65-a4e3-3ef2a46a739d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/989ced3d-7b38-434d-b120-307620646650-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/79a6fb50-3e03-432b-9424-300d290e39b8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b606cce1-d1ac-432d-a3b7-6add6b3a14d6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/c30c4f0d-dc8a-4101-ad2c-0550c2e6b109-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/1e6741bc-2f38-44d5-a28d-cfa5cd377802-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/36c11301-33aa-43f7-a23e-20f34bcef090-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/2b5c98c2-d80a-490a-8b44-cc40500f49a9-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/849d72db-8e66-4eda-8314-11a47c73b1ca-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/6f5d4b35-b96a-4cf4-9815-606940bc502e-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/34327383-e60b-40c1-9962-54db6fe365ee-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/9f642540-c791-470e-bbc1-de9dc374461a-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/a1687786-4c11-459f-8fdf-f7ec6f2790cb-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d837fc51-2d2c-404f-93a0-6cea484997d7-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/dfa71fb2-0fc8-4908-98d6-e7e92d798f9a-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/9bf7844c-8ade-43a5-9b90-997f89d7cfd8-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/b77639b5-2f89-4055-8a05-6b394470b141-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/38a61a7c-4021-4dde-9952-a169bba4c2b8-attachment.md"
        },
        {
          "name": "Cleanup resource 18803",
          "path": "cpma-1259-dev-20261218-r1/989e8141-2b02-4a4d-9104-9d2add001934-attachment.md"
        },
        {
          "name": "Cleanup resource 18804",
          "path": "cpma-1259-dev-20261218-r1/9ec71234-9052-42af-84b9-ef6f7b007b2f-attachment.md"
        },
        {
          "name": "Cleanup storage 19180",
          "path": "cpma-1259-dev-20261218-r1/afa59ebf-d412-4532-b711-93ecf11cd970-attachment.md"
        },
        {
          "name": "Cleanup storage 19181",
          "path": "cpma-1259-dev-20261218-r1/1cbc2a52-920c-4944-9080-e31d546f87cf-attachment.md"
        },
        {
          "name": "Cleanup storage 19182",
          "path": "cpma-1259-dev-20261218-r1/d7cdffd6-8087-4f50-84ef-e6f3cec3653a-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt",
      "status": "PASS",
      "durationMs": 13419,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-008",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/782712cd-b971-4e05-bb6e-1c9ec241f221-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/38d87d47-211a-4ec0-a6b9-84043d435592-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/9889c542-0d70-48c2-9dc7-cc34f56916e4-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/1a3ce700-aff7-4067-a910-291a639ed919-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/c4bcd82b-0765-4b57-9867-4db72d954141-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/650ff1f7-700c-44ed-8234-e5d454cac301-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b3f12bcb-f49e-444e-9caa-817df9a7363f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/8c8aa5b0-10cb-4f88-8809-f1a54dfcfce9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5ff611f8-3635-48a1-afef-248778662995-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/4bd61d4f-4851-4485-962a-3ab3b2962ea4-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/4ce9bf80-7eca-4c8f-be0a-a9d50fe6ad6b-attachment.md"
        },
        {
          "name": "Cleanup actor 04266c75-15a2-45f7-94a8-5c739615a08b",
          "path": "cpma-1259-dev-20261218-r1/c518b8f3-aa62-44e4-a219-49655ce61505-attachment.md"
        },
        {
          "name": "Cleanup resource 18805",
          "path": "cpma-1259-dev-20261218-r1/000ceb3c-2da4-44ae-b941-ac7bc1921711-attachment.md"
        },
        {
          "name": "Cleanup resource 18806",
          "path": "cpma-1259-dev-20261218-r1/844e28de-a3bc-4fb8-bf8b-ee1a3ef22b9e-attachment.md"
        },
        {
          "name": "Cleanup storage 19184",
          "path": "cpma-1259-dev-20261218-r1/7e96d829-87d1-4eff-9f6d-f196df8de2bf-attachment.md"
        },
        {
          "name": "Cleanup storage 19185",
          "path": "cpma-1259-dev-20261218-r1/aa609119-50c6-4d83-bd56-bb0455eb8682-attachment.md"
        },
        {
          "name": "Cleanup storage 19186",
          "path": "cpma-1259-dev-20261218-r1/4edb3d2d-0e15-4b94-9606-0d841ba2d62f-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#automaticSumUpdatesUntilManualOverrideIsSaved",
      "status": "PASS",
      "durationMs": 8919,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-022",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/56a206ee-985d-43fd-8711-977d0d27b698-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/aea7c434-f953-48c2-a0b8-37dd6a0b08f3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b5d466bc-3044-406f-be9f-8384873453d3-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/91a0486f-6ab9-40c9-b67d-317b21f9a4d1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cc456cdc-f5af-40c0-9685-dc01c818b55d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/21952fc9-90cc-4838-a94f-eefc47688eb3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7ba743f5-1bda-4a40-a320-ad8d17be6dcd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8ad2657b-f3db-4ca0-8585-a6e04c39d23c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/91a8d6f8-b702-4995-937e-776dff14c5fb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5251ba4d-6292-49da-a3e4-649f323ef09b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d4a55d31-7eb3-45f0-8e0a-c08d5a512607-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/06a9040b-0e31-43ad-9489-f534735ba94a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a628648d-ec40-44aa-b765-11a3ad31cf8f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5194de2f-4eea-49e7-ad8c-c37c8c47c7f9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6d3699fb-c724-4588-91aa-f97581939219-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/454a30f6-d159-4459-bbc8-90e2a6ca6920-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cf36b303-8fda-4dc5-8aa8-868a1eb1bf58-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/a63e889c-12b7-40ae-af64-d9c7c37c7c1b-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/8c35756b-eec1-4ad0-befd-0cda947148d7-attachment.md"
        },
        {
          "name": "Cleanup resource 18807",
          "path": "cpma-1259-dev-20261218-r1/1d40522a-fdf0-4155-80ab-8d2a5bf3fc3b-attachment.md"
        },
        {
          "name": "Cleanup resource 18808",
          "path": "cpma-1259-dev-20261218-r1/253d4321-23b3-4d0f-be9e-d8d983d16aba-attachment.md"
        },
        {
          "name": "Cleanup storage 19188",
          "path": "cpma-1259-dev-20261218-r1/683b5c8e-0183-4981-b8ab-651e626e702e-attachment.md"
        },
        {
          "name": "Cleanup storage 19189",
          "path": "cpma-1259-dev-20261218-r1/1e343f99-56fc-4171-959c-9a4867b21cf3-attachment.md"
        },
        {
          "name": "Cleanup storage 19190",
          "path": "cpma-1259-dev-20261218-r1/1169a456-7fd4-47cc-913a-b6dd1557d2aa-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity",
      "status": "PASS",
      "durationMs": 9130,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-009",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cdeccf3b-8aa1-418c-8887-74e92a9b381b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f72a7113-67ee-4d55-8e73-af8388fd17aa-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/52fe014d-b295-4876-8224-fe0ae85730ce-attachment.md"
        },
        {
          "name": "Concurrent invoice matches",
          "path": "cpma-1259-dev-20261218-r1/5be79a18-2e4a-43f3-9d0c-8e8fc75c4e6e-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/a9bbd455-4111-4c63-8ad7-e5b27e013ea5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b44dbf00-9925-4596-bcf3-698103bcee33-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/eae635a8-9afa-462c-a850-3b5905526e84-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UNLINK",
          "path": "cpma-1259-dev-20261218-r1/a9abb252-316e-4d08-bca9-f53297368c03-attachment.md"
        },
        {
          "name": "Concurrent invoice matches",
          "path": "cpma-1259-dev-20261218-r1/5e486c1d-f3cf-450c-bbbc-87dca10782d5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/079d59da-eeea-44d2-9722-825ad371fff6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/af22bdb2-b94a-4c52-81b3-bc8f91fc6672-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/e0bd4b27-6e27-4feb-bd2f-faf0ac34ecad-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/dc8650cd-b71a-4c0f-9e88-02196f335a5d-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/c1d724c1-39ee-46cd-94d9-a422a98b8282-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/4d679668-6e69-473c-a485-4cfb0220dc4c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7055c5e7-3e69-406c-aa1e-bcc754112012-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/afd075e0-dab8-4c28-ad3f-3669d98a4232-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e115ff35-c18a-471e-b574-425d6c6a30fc-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/88091efe-767c-49bc-9fb9-b03185e90fc6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/ab61c23a-65d3-4775-8d9b-14e7afb565be-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9d09758f-0c44-4a6d-8935-028ab6ab58f1-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/c02d2af7-c4e9-431e-8015-d52ce62e4a39-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/3828df72-cbb7-45de-b31b-71bda4671196-attachment.md"
        },
        {
          "name": "Cleanup resource 18809",
          "path": "cpma-1259-dev-20261218-r1/fe2a919e-3953-4d6a-bbfe-c555cca0afdb-attachment.md"
        },
        {
          "name": "Cleanup resource 18810",
          "path": "cpma-1259-dev-20261218-r1/ff41c936-f227-4979-92af-dddcd4a4a114-attachment.md"
        },
        {
          "name": "Cleanup storage 19192",
          "path": "cpma-1259-dev-20261218-r1/0b254c97-a5f8-4d0d-a389-a6fade3d47d2-attachment.md"
        },
        {
          "name": "Cleanup storage 19193",
          "path": "cpma-1259-dev-20261218-r1/22b31af0-e0d9-431a-85d4-f0d051e8f183-attachment.md"
        },
        {
          "name": "Cleanup storage 19194",
          "path": "cpma-1259-dev-20261218-r1/093af767-9461-4a71-9e50-cf491cec99ef-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices",
      "status": "PASS",
      "durationMs": 11479,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-020",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/7812ae1c-4c95-4f4b-84ea-077fa0c5a2cb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/9e2eed0e-b8a7-4115-997b-bdbc46a55a2c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3dc50dbf-1d4f-442d-918d-644d8858527d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b91f8fa4-d6b4-486f-9b92-ae6eeae83f11-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4790b789-c8e2-4e07-b01f-8ce6ff6c0961-attachment.md"
        },
        {
          "name": "Concurrent document edits",
          "path": "cpma-1259-dev-20261218-r1/2bbeb9b5-3a0e-42f6-ad7d-aab5b9e299aa-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d24be5ea-b741-47b4-a94e-c27a2126ed18-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f27e358c-7e53-424d-8f52-9812878be930-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/35272e04-f9d8-4811-8f85-f5cd19ff4893-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/37a40e11-49ec-4dc1-b45c-8067a71ffa20-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/568f5213-383d-44f6-9b54-0ffbc3cdf0d1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/95a02926-15d0-45fd-b4ee-110fd10a8acd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ddf115ec-22d1-4ea2-a0fa-70393680e395-attachment.md"
        },
        {
          "name": "Concurrent document edits",
          "path": "cpma-1259-dev-20261218-r1/03acff4c-e170-4190-bce8-e12cecdcdd31-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7b62ef1b-b7c4-4e0d-b8a6-21dce6687492-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/78f2692b-43d4-42b9-a24c-eaa4d840b8fd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1df82775-969e-40cd-8504-7687174ce27e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/14374edd-39b3-45e6-8e56-b8d459b53d30-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/3387840c-7972-4bd1-98fa-1e1ef1ac1033-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/a39fee1b-6b77-4ee2-90f8-f1f465dc08d0-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/24515c5f-574c-4f8a-a827-8c544253e9f6-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/43d9fa35-c4c1-4aa2-83f5-af127673ea24-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/86d4c0d1-5a3c-49f1-bcf0-857544824c7f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/08a12c15-4e36-4049-81ac-cfc5a853e7a6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4e76d894-c415-4e5b-ac4e-0dbe776ca046-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d7895778-a4d2-44a7-962d-9d37fc1d8f0c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/b5a56bf0-ba89-4cc0-9785-226618f96208-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f1b2a346-1a10-4d2f-b480-60c21ed2c884-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/376a5077-276d-42fe-951d-53263edee5c4-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/18ba412c-9a3d-40be-9f27-817d454cf1d9-attachment.md"
        },
        {
          "name": "Cleanup resource 18811",
          "path": "cpma-1259-dev-20261218-r1/96572377-1487-4bc3-914b-72bc06c5993e-attachment.md"
        },
        {
          "name": "Cleanup resource 18812",
          "path": "cpma-1259-dev-20261218-r1/22001c48-e82e-4509-aaa0-c9acf567a4ea-attachment.md"
        },
        {
          "name": "Cleanup storage 19196",
          "path": "cpma-1259-dev-20261218-r1/2949153d-8806-470e-925d-6764217dbb6c-attachment.md"
        },
        {
          "name": "Cleanup storage 19197",
          "path": "cpma-1259-dev-20261218-r1/84bb8819-c87e-469e-8b58-19df11cd6404-attachment.md"
        },
        {
          "name": "Cleanup storage 19198",
          "path": "cpma-1259-dev-20261218-r1/7c5b1382-c62e-4585-93b2-1cae94644aa2-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#concurrentDuplicateCreationHasOnePersistedInvoice",
      "status": "PASS",
      "durationMs": 5781,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-013",
      "evidence": [
        {
          "name": "Duplicate creation race",
          "path": "cpma-1259-dev-20261218-r1/6e276578-b555-4f3d-800d-2c2e907a5b44-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/183e5e1a-ef92-4612-b40e-08f36b1b81d2-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/40ad4a69-b426-448c-9879-ae21fab32d2e-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/5801f4de-244e-4c67-b3c6-9e3f26561ed8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1a78d411-0a25-43a0-8894-5e7f496b25c6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/a779c397-e71a-4460-9de9-0cb26881fcfb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/55345926-fc16-4435-a20a-321e97de8993-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/eab8975b-40f6-487c-afdf-494997df5703-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/73bd558e-09b0-48df-aee4-61d3a2d7e869-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c4fca950-709c-4e99-9c6f-f3884eaaaf16-attachment.md"
        },
        {
          "name": "Cleanup resource 18813",
          "path": "cpma-1259-dev-20261218-r1/4aedf4ce-237a-4058-9994-37646946438b-attachment.md"
        },
        {
          "name": "Cleanup resource 18814",
          "path": "cpma-1259-dev-20261218-r1/882f4618-94d9-4364-890f-5837bbf173b7-attachment.md"
        },
        {
          "name": "Cleanup storage 19200",
          "path": "cpma-1259-dev-20261218-r1/b171d61d-23ad-431e-a036-5acad9a74df6-attachment.md"
        },
        {
          "name": "Cleanup storage 19201",
          "path": "cpma-1259-dev-20261218-r1/5808edfa-9d91-4eb8-8c79-2da1fb0688b3-attachment.md"
        },
        {
          "name": "Cleanup storage 19202",
          "path": "cpma-1259-dev-20261218-r1/8087d7f0-3555-4415-a3fd-9719f2300a61-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#concurrentNewModelNamesRemainUniqueAndIsolated",
      "status": "PASS",
      "durationMs": 20303,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-027",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2d328b46-fb04-4a61-92fa-92954e1e9e68-attachment.md"
        },
        {
          "name": "Concurrent invoice model creation",
          "path": "cpma-1259-dev-20261218-r1/ce70d4e9-ec8f-49fb-9547-fc5f4f051f75-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7d5bfc36-716d-42ad-b237-dc999aeb9bb8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/373d239b-a283-4c32-b30c-012aef69dc7d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/0715afc7-3fe3-493c-a8ba-82093c85e900-attachment.md"
        },
        {
          "name": "Concurrent invoice model creation",
          "path": "cpma-1259-dev-20261218-r1/8e2638b2-b9c9-4a5c-ab61-b8a47f95ed9e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c92f96f4-fb71-4d1a-9a54-55d2c5d0471e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/287810a2-0e20-4395-92c0-9f3ba4c92219-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/0786cd51-8f5e-4141-be65-f7b3cacaadc9-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/6171c685-a7d7-45db-9410-6e6bb642284b-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/bc590ccd-1f95-4f0e-8dd0-7db483a8ebd1-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/7566af11-58ca-4f1c-ad9b-48c55480973c-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8c71be63-7178-4a78-8520-c4e553e5e4e4-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/20e176a0-246b-42a3-89ea-21f089064f17-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/8ce6b331-05b6-4d75-94c6-6a3557a70e76-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/3805dd77-fb65-49c2-aa00-e4880a915443-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/fac53824-d7a2-4ce6-bc26-44f2e8b7412e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/edb24363-c6a6-4041-897b-b03f6fed5868-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5b7c37d3-e7b5-4eac-98bb-033fa7e8e080-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/e6d8d103-dd57-4e7d-af4c-d78e1c935941-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/06b163c9-d8a4-43e9-9166-7524cd996bb7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/bd606f9a-4d72-4386-a562-c0bd3507a32b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/f6397748-1ed4-420c-892a-6479c1063a3e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/66a3b9df-3fd6-4ee5-983b-37a4ee9855b7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9fb5920e-6709-40ee-90a8-05ad203bdf9a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/2cfbb519-f221-4522-a4e5-b33fc9e27735-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a0d17b15-471b-4da6-9781-875d2ff1468c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8c44e22f-a145-4070-869b-1b3137438f97-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/f9151219-7196-48d4-9217-fb708d92b436-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4fe07431-9305-4c4d-aed7-225be854ac41-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d54d07a8-6d8d-4f4c-ad35-f2467ef6d8d9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/12d3b491-2d47-4578-924d-918d2edfad19-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7e594470-3d4f-4332-b25b-2c82cc761539-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/7e1c9bf4-16a0-46c0-9565-5176f2d9081b-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/acbea332-3a20-44fd-a02d-d12f157be6e7-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/a65be297-81a8-490c-a6dd-879d61336e83-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/97fa7751-3593-4342-a586-2cbed030c64c-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/87adf5a5-1106-4e1f-892d-0ed71acf6b75-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/cad08abc-0925-4295-a1e5-da85154c8415-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/afa4e6f3-d284-4bd7-bc98-1af14a95c3cc-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/17c39a78-c924-4a3e-8429-f5fef5647f52-attachment.md"
        },
        {
          "name": "Cleanup resource 18815",
          "path": "cpma-1259-dev-20261218-r1/c1d02c9b-89d1-419e-9039-f12de3314658-attachment.md"
        },
        {
          "name": "Cleanup resource 18816",
          "path": "cpma-1259-dev-20261218-r1/728eae01-e412-40de-981f-4dbd9f720525-attachment.md"
        },
        {
          "name": "Cleanup storage 19204",
          "path": "cpma-1259-dev-20261218-r1/f4f904ce-d54a-472b-8530-08e453b01f7e-attachment.md"
        },
        {
          "name": "Cleanup storage 19205",
          "path": "cpma-1259-dev-20261218-r1/5fcb41f1-6698-4559-8710-1bdc792aaf58-attachment.md"
        },
        {
          "name": "Cleanup storage 19206",
          "path": "cpma-1259-dev-20261218-r1/9a60a66b-a7ca-4005-9c15-a28c3db5007f-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#documentFieldsAndDecimalPricePersistWithoutChangingCatalogue",
      "status": "PASS",
      "durationMs": 4310,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-016",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5d600abd-78a0-4f05-94be-e54ca52f5772-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/7a4ee220-44f5-4386-975f-0bd262d8713c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3fd3708b-8aff-4e09-b9fe-42075bd40a5d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/5e104078-863a-474b-8c3d-3ed9dc3ebcef-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/af5744ed-d65e-4e6c-a9ad-4fe0fb31c663-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/4b0598d9-59e9-4f8a-93f4-67383d7929ca-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/db46ef83-e0be-47c6-ae0b-bcd7987b8f84-attachment.md"
        },
        {
          "name": "Cleanup resource 18817",
          "path": "cpma-1259-dev-20261218-r1/eadd5403-a959-4ed8-a808-6bde91330c8f-attachment.md"
        },
        {
          "name": "Cleanup resource 18818",
          "path": "cpma-1259-dev-20261218-r1/ac5106bf-af81-4ec4-91c6-334a6a5d259c-attachment.md"
        },
        {
          "name": "Cleanup storage 19208",
          "path": "cpma-1259-dev-20261218-r1/37b54e3d-5f19-40b7-a7e3-831dc0eec6d0-attachment.md"
        },
        {
          "name": "Cleanup storage 19209",
          "path": "cpma-1259-dev-20261218-r1/a1e0f839-a1a9-4a29-bfa4-372d2062c608-attachment.md"
        },
        {
          "name": "Cleanup storage 19210",
          "path": "cpma-1259-dev-20261218-r1/ea0c0380-c42a-47bc-99fa-f69204489045-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#draftIsReadBackAndCoversReceiptsOnDifferentDays",
      "status": "PASS",
      "durationMs": 4865,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-003",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ebd042cb-c5a8-4151-8fc8-e43afb27f875-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/51cfbc9d-715b-4ef9-b91f-1e02499055af-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_ENTER",
          "path": "cpma-1259-dev-20261218-r1/a36ed157-ab27-41e2-96d9-e208ac6bdf2b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/27deef7c-473a-434b-a4d2-0bc6cdb9e2be-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/9ad18043-ca1d-432f-ba93-9aa40dc8137d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ca38ddc6-328a-4ccc-8918-a6266a016c0c-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/0c2e7f03-544f-4445-9aec-bc3a7ed9d621-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/8cca3870-ea86-4314-8f03-0e2e82a04a35-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/d6b0383d-88ae-49f8-a9eb-978b9cd2baad-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8619fab8-de3e-4ef6-bfcf-ac4c99b2bc7c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/d0a86e89-1035-483e-a0a3-941da07adf56-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/c95ef365-00ee-453d-a6b6-11a91bc462e4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ebcc1541-c784-4135-ae2e-ec1cf39594f8-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6c72d9b4-82b7-4dab-a3e4-5405593e676c-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7c0760dc-7b2c-4c0b-bbbc-dea19b969de8-attachment.md"
        },
        {
          "name": "Cleanup resource 18819",
          "path": "cpma-1259-dev-20261218-r1/a412b80d-da7f-4178-9fcc-1caf8946c0b7-attachment.md"
        },
        {
          "name": "Cleanup resource 18820",
          "path": "cpma-1259-dev-20261218-r1/1246996c-42bd-4344-a5dd-bf555e581704-attachment.md"
        },
        {
          "name": "Cleanup storage 19212",
          "path": "cpma-1259-dev-20261218-r1/4c80cc6c-1366-4ece-92ce-7922dc02c6cf-attachment.md"
        },
        {
          "name": "Cleanup storage 19213",
          "path": "cpma-1259-dev-20261218-r1/4e98aaac-7882-4720-ac59-37adf25d41a9-attachment.md"
        },
        {
          "name": "Cleanup storage 19214",
          "path": "cpma-1259-dev-20261218-r1/663a716a-7804-43aa-baa2-3e8c792ed4cd-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice",
      "status": "PASS",
      "durationMs": 3737,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-004",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/79fcbb8a-5b1d-4192-b447-7d20563abe87-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f675d68a-2994-44f7-bf47-7cea088fa94f-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/e6e961a6-f061-49df-8183-bc40e16ebaca-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/858341b0-ea49-415e-8a38-ec1bdfd785ea-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/e82f8a81-ea33-4534-8a82-ae15ac624e5f-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/b7b28abb-d6c0-48a0-9ed8-4dba165865a7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/41b137ab-e20c-4cf2-a1f3-82507cc23379-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/64ccf1b2-401d-48c8-abb4-13c2f6ed8f6a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8522a416-0c5a-46cd-a920-c2bd45feb3e4-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/2d077545-d97f-498a-bad4-60685bc1db26-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b9ed0524-ef00-403f-b734-0a7115c9e863-attachment.md"
        },
        {
          "name": "Cleanup resource 18821",
          "path": "cpma-1259-dev-20261218-r1/0e5a4f5a-4baa-41f3-9d25-f1a0c383aeeb-attachment.md"
        },
        {
          "name": "Cleanup resource 18822",
          "path": "cpma-1259-dev-20261218-r1/8f3c17c1-73ae-48ed-8150-57a588ec9421-attachment.md"
        },
        {
          "name": "Cleanup storage 19216",
          "path": "cpma-1259-dev-20261218-r1/47fcf176-37ae-487e-96c0-3a14dd17e935-attachment.md"
        },
        {
          "name": "Cleanup storage 19217",
          "path": "cpma-1259-dev-20261218-r1/7cdc0d55-80a1-41d4-af9c-0b25773bd7fd-attachment.md"
        },
        {
          "name": "Cleanup storage 19218",
          "path": "cpma-1259-dev-20261218-r1/b3f19b95-ba35-416b-99dc-322814410f5f-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#editCreatesNewModelWithoutChangingSiblings",
      "status": "PASS",
      "durationMs": 7382,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-026",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/56df9b91-9d21-41b7-8cc1-a5c406ac8738-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a1f8191f-7797-49d2-a6a6-25e1557eca34-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/a493ccf4-69cd-40a9-9497-41887313fa52-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3e20e46d-cd1e-43a3-a0b3-c3041d38dc33-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5dd59deb-a390-4fbe-ba84-7116fe310be4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f28390a3-06bd-4f90-97d8-12d3ae0eb154-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/6a533e8f-2bf8-4ef3-b760-67a98574fcb4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7e6e9e26-a78a-430a-80f1-5feb62e6c7b2-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/5d373e8e-d103-489f-bc0f-1dc24a2ed267-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ba10ebaa-53ff-47e6-ad77-9db51e92cf58-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/e2d44ab1-7e24-468e-a57a-854c989ea7ed-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cd81d96e-19be-4e6e-84c7-e5ba4c5a21a0-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/cd4ff278-5069-4a6a-8bc5-c04cf216b236-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/f6e1bcb2-7318-48f6-9833-d40ca409e2e8-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/811f99ed-4f4c-4adb-a427-371bbfffeb39-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6ec04af1-8c94-4f55-b9ab-518a97344e16-attachment.md"
        },
        {
          "name": "Cleanup resource 18823",
          "path": "cpma-1259-dev-20261218-r1/bd2e8d24-3918-4744-8646-58b0cf1ee4ab-attachment.md"
        },
        {
          "name": "Cleanup resource 18824",
          "path": "cpma-1259-dev-20261218-r1/ce42a681-f1f8-40d8-b052-078e723bafcc-attachment.md"
        },
        {
          "name": "Cleanup storage 19220",
          "path": "cpma-1259-dev-20261218-r1/950af428-c368-4366-8fc6-0e224d6791a8-attachment.md"
        },
        {
          "name": "Cleanup storage 19221",
          "path": "cpma-1259-dev-20261218-r1/b9df6b02-b30f-4d6a-83c3-6f0f3d86c19e-attachment.md"
        },
        {
          "name": "Cleanup storage 19222",
          "path": "cpma-1259-dev-20261218-r1/b5446d10-4dd3-48de-b923-952234a87308-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#editingDocumentFieldsPreservesMatchedReceiptAndSibling",
      "status": "PASS",
      "durationMs": 7397,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-018",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6d5d890d-7543-4198-a334-40463c0b6935-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/7402ff78-6a53-471a-a733-5c81aa0fa181-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8d662153-9dab-450c-a35b-134b25c3c3a7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ab374386-0525-4412-998a-5bfaa785ea4a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_POSITIONS",
          "path": "cpma-1259-dev-20261218-r1/0c993bf9-1633-457e-a2e8-da03e85f38d5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f5fa8063-4381-4b70-91c3-ea48e1880a28-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/2e6d9e2a-72d3-4fee-a2a1-b9749f1d0648-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1220dfe6-9c3b-4175-8c1c-a943d064af57-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/516994db-b183-49df-ad74-e0bc227c2c8e-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/8f8f3633-75ce-4035-867d-21cba82b7624-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/fdd9c2ea-2ef5-4f38-884c-83fce78824fb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ec16eca9-4f7b-4064-987a-ea04e39fd019-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/63575567-6847-412f-b188-d1d16821c73f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c08d54f1-4df3-4f51-8a71-ab13feaa7bf0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7cca6ef5-221e-4abc-a714-441aa1a8f548-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/ec6d9700-9369-4eed-94ed-e762738d9627-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/56700850-c642-4177-bca2-ac95746a16d5-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d53c6da1-7e6c-49f1-96dd-9a2eb35e3c89-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/01f46c70-6379-4b77-b5d4-434bdf2bdc19-attachment.md"
        },
        {
          "name": "Cleanup resource 18825",
          "path": "cpma-1259-dev-20261218-r1/d4c77025-c6b9-40ee-b97b-dd499124171c-attachment.md"
        },
        {
          "name": "Cleanup resource 18826",
          "path": "cpma-1259-dev-20261218-r1/8c217690-6749-4779-80d7-7b22a0041400-attachment.md"
        },
        {
          "name": "Cleanup storage 19224",
          "path": "cpma-1259-dev-20261218-r1/a49fc6d1-fe8e-48d8-8741-8686efc5aaed-attachment.md"
        },
        {
          "name": "Cleanup storage 19225",
          "path": "cpma-1259-dev-20261218-r1/e40db997-6686-43e8-be6a-c625c8354155-attachment.md"
        },
        {
          "name": "Cleanup storage 19226",
          "path": "cpma-1259-dev-20261218-r1/815e3d67-be26-4af5-aaf6-1b7f6804ef3b-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#equipmentSerialAndAccountingNamePersistWithInvoice",
      "status": "PASS",
      "durationMs": 2843,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-010",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/29dabd23-827c-48c4-a82b-ad6e3976b321-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/29a5def8-d8d8-4928-b6fc-c1d137525786-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f6918fc9-e8c0-48dc-8412-f89fa9835f46-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/5fd97dfa-bb8f-4b3c-b3a2-4d3bd6b661fb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a75bd583-b2da-45b2-955d-22850350bf61-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/35224974-5c52-4e48-ae11-0409943a498b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/e47acbb8-0a3d-40b0-aada-dac7e5d0ce0b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/04898f4d-a6bc-46de-8fe5-875392531c98-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/248980e9-5243-4eee-9ad8-879891c7dbf7-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/185b629b-7d0c-496e-9e43-86ea3a0a2e5e-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/75c5f881-2e22-4f79-8cb1-083b98df9028-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/a2af9257-b004-4b36-82bf-f52134f74703-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/6d282ab2-e2f6-4339-af7c-d50899152c7a-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/66a318fb-2846-4db5-9ab3-8c3d0779d364-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/27541ce5-766c-425f-b327-3fb579907e59-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c86f8b3c-9d3d-45ed-9d81-3153d7bbbb34-attachment.md"
        },
        {
          "name": "Cleanup resource 18827",
          "path": "cpma-1259-dev-20261218-r1/d91802e9-73b9-423e-95aa-fd71da3ee096-attachment.md"
        },
        {
          "name": "Cleanup resource 18828",
          "path": "cpma-1259-dev-20261218-r1/ff872818-6226-49e3-b582-c5baaca31b7d-attachment.md"
        },
        {
          "name": "Cleanup storage 19228",
          "path": "cpma-1259-dev-20261218-r1/f8a9fb6a-021a-4b07-9d93-4fb0dad33cff-attachment.md"
        },
        {
          "name": "Cleanup storage 19229",
          "path": "cpma-1259-dev-20261218-r1/332da1e0-5ea8-4430-8c9b-886be636da2c-attachment.md"
        },
        {
          "name": "Cleanup storage 19230",
          "path": "cpma-1259-dev-20261218-r1/a3a7cb0b-46a3-4c2d-846a-0da6582ee6df-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#goodsAndInvoiceAreSavedTogether",
      "status": "PASS",
      "durationMs": 3084,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-001",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/10ff1938-ee51-4dea-9640-37b93516f11b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/08776003-4077-497e-91c8-10c407fd50d8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6d52f11f-3dbb-4bda-9542-8ef846fcdcfc-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/a167e1f0-c76c-48f3-b043-5ac913727dbd-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/abaaf704-ee51-4874-b3ef-e4d6ff9bc819-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/58a01c15-351c-426b-bdec-18a46427e2e1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/61a18a73-962d-4675-95c5-c48ea4064a2a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/e0f12659-80dc-4945-9d88-7025d04d5a14-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9df3d2aa-2207-485d-9e6f-78227858eac3-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/851c7115-ffd1-4f7b-ac27-3a5217d8a2d6-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6588af6b-6df1-466a-92dc-862108cfb695-attachment.md"
        },
        {
          "name": "Cleanup resource 18829",
          "path": "cpma-1259-dev-20261218-r1/43649708-6d50-4f1c-88a6-fdaf05e3e6bc-attachment.md"
        },
        {
          "name": "Cleanup resource 18830",
          "path": "cpma-1259-dev-20261218-r1/3d2f9003-a405-4bae-abb8-2f6babe4d32e-attachment.md"
        },
        {
          "name": "Cleanup storage 19232",
          "path": "cpma-1259-dev-20261218-r1/4f424a74-fbbf-439f-981c-a4e19521f016-attachment.md"
        },
        {
          "name": "Cleanup storage 19233",
          "path": "cpma-1259-dev-20261218-r1/89add4fd-1eda-4d95-a325-e01beb885a72-attachment.md"
        },
        {
          "name": "Cleanup storage 19234",
          "path": "cpma-1259-dev-20261218-r1/e3b47ff7-3bfc-4c07-bdd7-75424d4284e7-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#identifyCreatesNewModelWithoutChangingControlInvoice",
      "status": "PASS",
      "durationMs": 7990,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-029",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/94ed3d53-000b-4ac4-ae50-68f47b9a149d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ccf3b4b9-76de-4bff-8cac-0d20596077e6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_IDENTIFY",
          "path": "cpma-1259-dev-20261218-r1/17ce75cd-c631-4ac8-9ef0-fb803b9cfa31-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/762ca531-c998-4e08-a107-a6bc59db4f83-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3aad3b67-c530-4db0-a40c-2043f8fa8e54-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/41a36230-5021-4d05-8523-4d3a944a65a4-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/eb8610b5-d87c-44e9-b92d-f0e02a8d4e4e-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/037b530d-3a14-4a04-b175-c7f179bb7ff7-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/31f29a56-38aa-46a7-a6d8-1c9fc81407c3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6ec71ee4-ad42-432c-a862-78e7fa89878e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/a6066a60-d409-4d7f-9a03-84fe6fcc2f44-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6a7945a6-cb22-4036-ae7d-551234d90264-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/496132b4-055f-43f3-835c-9a97be3b2753-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/37b9ae05-29c6-4c86-afaf-7d65dae96b7e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f4aa55db-3053-4dc0-a777-cdaddcc187f3-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/bc21e6f2-b3e8-4ff2-9112-947793fd9f0f-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/3e593762-c295-4a44-b2af-1ab1e238befc-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/f229ee64-a246-431d-a639-0538c896f296-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/65df954d-666b-4a14-8700-14b9ffd05422-attachment.md"
        },
        {
          "name": "Cleanup resource 18831",
          "path": "cpma-1259-dev-20261218-r1/9562e22c-72f6-4c2a-ac63-bb3bdb32be85-attachment.md"
        },
        {
          "name": "Cleanup resource 18832",
          "path": "cpma-1259-dev-20261218-r1/3d9f8971-7870-4663-b897-4a530ea70f97-attachment.md"
        },
        {
          "name": "Cleanup storage 19236",
          "path": "cpma-1259-dev-20261218-r1/480114fc-a2d9-4a59-b40a-9e508489a5f3-attachment.md"
        },
        {
          "name": "Cleanup storage 19237",
          "path": "cpma-1259-dev-20261218-r1/c23da155-e781-485d-b9d3-29145acd4c03-attachment.md"
        },
        {
          "name": "Cleanup storage 19238",
          "path": "cpma-1259-dev-20261218-r1/7acc6f3c-83d6-49f4-bf36-94b446e2a8b6-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#invalidNewModelRequestsAreAtomic",
      "status": "PASS",
      "durationMs": 9979,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-025",
      "evidence": [
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/150ba37f-29d8-44aa-82a6-4348501a3973-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/192cb179-4fd6-45dd-b460-ab16233e3a29-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e50401fa-1e24-4374-82ae-9434fdfcb743-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/795bfec5-3956-49fb-a604-076f7ec56c03-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a5785109-13e9-40cd-93bc-6bc5067be6fc-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/b5f8d92d-2cda-45bb-b735-77971f966939-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/3dbb5cc0-4082-4c11-a9f0-58d7732964cd-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/c2e681a2-fa1a-47b3-9997-5d5ca7c3f947-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d7b3b33c-8fc8-441c-95cc-9ad4eaa4ee16-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/296248f8-418e-41b7-8baa-c4196fe9cd2e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/6d2dbcc6-f1fc-4356-b370-bcf3187a7e32-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/1157dab0-b458-455b-9d5d-2b6c14a11e36-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/644a3b6f-4103-4978-ae57-f51a319a7aaa-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/dd007ef4-b690-4cef-afd1-aa6235445256-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9dc8d686-bd5c-466f-9c4c-9d42ac55cd71-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/e2917dba-6c8a-4f4c-a0e4-3ee39147c10c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1c9fd2ef-1280-40c4-92d0-b76e8d4e2a10-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d336e08a-a719-4231-88a1-f12058eb75b7-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/60f20f60-1317-40cf-b139-9c7fa36855b6-attachment.md"
        },
        {
          "name": "Cleanup resource 18833",
          "path": "cpma-1259-dev-20261218-r1/1b3dee0b-bbc6-46d6-9789-c8c2f242d087-attachment.md"
        },
        {
          "name": "Cleanup resource 18834",
          "path": "cpma-1259-dev-20261218-r1/713c3214-9cba-4d65-b86d-45c52bc57e54-attachment.md"
        },
        {
          "name": "Cleanup storage 19240",
          "path": "cpma-1259-dev-20261218-r1/5bd451d6-e578-468d-8a55-36e454e8a6b9-attachment.md"
        },
        {
          "name": "Cleanup storage 19241",
          "path": "cpma-1259-dev-20261218-r1/5efbd283-8d60-4e8b-829d-b1f0446a325d-attachment.md"
        },
        {
          "name": "Cleanup storage 19242",
          "path": "cpma-1259-dev-20261218-r1/9721c547-d038-4968-92b8-111c8bccc387-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#invoiceFromReceiptClosesBothImmediately",
      "status": "PASS",
      "durationMs": 2799,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-002",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/275d7edf-74ce-495d-b661-e73398ce436a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/bc472a2b-cd21-4c99-85e8-3f01a2f31ab8-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/432cf451-f8b8-4ecc-a371-fcb6e553bd4f-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/3b9f66ab-6552-4653-a91e-78186510b5e0-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/f2ddf852-fd37-4874-a18f-f6515494a421-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c2098aee-5c17-4eb1-92a0-a62bcb3e52f3-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/a7f0a73e-2fa0-48e9-ba7f-07e006016734-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/6f0d15aa-cfa8-4de1-847d-f2bd142638cc-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/db881d9e-27e9-4af8-a2f0-b85a4eda43cc-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/a2b83d17-4503-480c-ac66-e4fc30c100a2-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7976ed97-e880-4080-8163-9eb3400fb760-attachment.md"
        },
        {
          "name": "Cleanup resource 18835",
          "path": "cpma-1259-dev-20261218-r1/c79cb4c4-19c6-4a42-8ff5-18c4d1adaaea-attachment.md"
        },
        {
          "name": "Cleanup resource 18836",
          "path": "cpma-1259-dev-20261218-r1/39ca58ee-2705-4443-a5f9-2364781ab24e-attachment.md"
        },
        {
          "name": "Cleanup storage 19244",
          "path": "cpma-1259-dev-20261218-r1/7de9ceeb-2c20-41e5-ba21-4d2911cf6ff2-attachment.md"
        },
        {
          "name": "Cleanup storage 19245",
          "path": "cpma-1259-dev-20261218-r1/95ccad3a-c028-4347-b3d7-3b63a03520f3-attachment.md"
        },
        {
          "name": "Cleanup storage 19246",
          "path": "cpma-1259-dev-20261218-r1/8bf47e09-bd14-409f-89ac-e25f818bf6e3-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#kitUsesReceivedTemplateVersionAndClosesAfterLatePart",
      "status": "PASS",
      "durationMs": 7783,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-011",
      "evidence": [
        {
          "name": "KIT_SPECIFICATION_CREATE_VERSION",
          "path": "cpma-1259-dev-20261218-r1/65e4ca6f-e48a-4dec-961f-ce67d89df5b4-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/e83c1f60-09a6-445a-bb18-6b89ab384c32-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/65474373-cb0c-4219-9bbf-405ce3d43a62-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e4ecb43b-d569-4ab9-a9ed-1adc86a423a5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/efce4585-1706-4f65-bcff-f539b8d134e4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8e7d0672-3193-4b64-882c-cc9b069376e5-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/539e2101-7fd4-406d-843f-13d97d3795e1-attachment.md"
        },
        {
          "name": "KIT_SPECIFICATION_CREATE_VERSION",
          "path": "cpma-1259-dev-20261218-r1/709cde43-0119-413e-b0b4-c8f0740d27b3-attachment.md"
        },
        {
          "name": "KIT_RECEIVE_PENDING_PART",
          "path": "cpma-1259-dev-20261218-r1/8d5c4817-c76e-4141-b6c1-f6da4c0c15c9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/01800618-6060-40fe-ae95-26167e41da46-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/a0bb1fd8-862e-4b72-abf9-f20c73277278-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_HISTORY",
          "path": "cpma-1259-dev-20261218-r1/60c15b5e-a993-4bf1-89a1-c0f4afdde423-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9752908b-f7b0-4421-9386-4f016bb7d11d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/d300a7fc-feec-4f75-839a-cc6af752e31b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/6220ab9b-a7b2-4f53-ad40-d76e058421f4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c2b0a86e-dd33-4112-9067-64f563e7b62a-attachment.md"
        },
        {
          "name": "EQUIPMENT_KIT_UNGROUP",
          "path": "cpma-1259-dev-20261218-r1/75e6d672-a4af-48f9-81e5-1acd23bd22d2-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/36beb5c3-c41c-4b41-bca0-70469822b3b2-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/6454a747-9ba4-43a4-a76d-92490956b1fd-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/e9ce85d2-5547-4fd9-ae14-86374063006a-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/9df2e3ee-403a-4f1f-920f-9593c50ec761-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/f67a4568-494f-4ea4-afb3-7e085cbc9a90-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/220a7564-5c27-4400-949f-55d15b9ad34a-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/8d17ae77-aead-4636-a4ab-9d4a51818e3e-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/0a79e1b6-6391-41e4-9194-f33d5f329d0c-attachment.md"
        },
        {
          "name": "KIT_SPECIFICATION_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/0442ee7a-c030-4e28-9885-3801b2befb9f-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/ec5762cc-7403-495c-9304-f737083e915e-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/8c6ffbb7-25b6-41f9-a9c1-1d489b00776d-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/44d743e9-d38a-4002-b312-394cde8a66a2-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/60e778f0-11f2-4891-bad9-54f7ecc4e45b-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/ec429ca2-1a54-4d49-8b27-5d35c3b865b6-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/c9334ed2-7549-41df-b8fd-e25a1d9058b1-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/539f6cfe-c563-49c8-b726-215a8b12a8bf-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/dd3492cc-6f4f-4413-af3e-56aef8989571-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/a9c3792a-c543-425d-83f2-08346fd5305c-attachment.md"
        },
        {
          "name": "Cleanup resource 18837",
          "path": "cpma-1259-dev-20261218-r1/bf956a3e-6fba-4bdb-971b-0f9294276cbf-attachment.md"
        },
        {
          "name": "Cleanup resource 18838",
          "path": "cpma-1259-dev-20261218-r1/6f257e41-d8b8-4be4-9698-cb917fd6a591-attachment.md"
        },
        {
          "name": "Cleanup storage 19248",
          "path": "cpma-1259-dev-20261218-r1/a5c22457-9286-453b-813f-297ca490686d-attachment.md"
        },
        {
          "name": "Cleanup storage 19249",
          "path": "cpma-1259-dev-20261218-r1/f6de29a6-1eef-4616-94ab-432e000f9cbb-attachment.md"
        },
        {
          "name": "Cleanup storage 19250",
          "path": "cpma-1259-dev-20261218-r1/780fdc78-a836-42ae-8296-6618c7e4d833-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart",
      "status": "FAIL",
      "durationMs": 1178,
      "errorMessage": "[Response: {\"errors\":[{\"field\":\"kits[0].kits[0].parts[1].received\",\"messages\":[\"Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть\"]}]}] \nExpecting actual:\n  400\nto be between:\n  [200, 299]",
      "errorTrace": "java.lang.AssertionError: [Response: {\"errors\":[{\"field\":\"kits[0].kits[0].parts[1].received\",\"messages\":[\"Очікувати можна лише складову з шаблону комплекту. Прийміть її зараз або приберіть\"]}]}] \nExpecting actual:\n  400\nto be between:\n  [200, 299]\n\nat com.erp.fixtures.SupplierInvoiceFlowFixture.ok(SupplierInvoiceFlowFixture.java:204)\nat com.erp.fixtures.SupplierInvoiceFlowFixture.equipmentReceipt(SupplierInvoiceFlowFixture.java:100)\nat com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest.kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart(SupplierInvoiceFlowApiTest.java:629)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)\nat java.base/java.lang.reflect.Method.invoke(Method.java:565)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1604)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "testCaseId": "TC-SIF-API-012",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/f69a0a76-d14d-49b5-8033-95b55e8a1409-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/f62039b6-6b63-44a2-aa39-c4f88b714438-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/ba719601-37b3-49c3-ac35-b0727c960bde-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/07ce0b14-e898-446a-85b5-4547d2de56ad-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/ef93ecc9-291e-4085-b84b-dc1133b2f2ae-attachment.md"
        },
        {
          "name": "Cleanup resource 18839",
          "path": "cpma-1259-dev-20261218-r1/840d3ec2-8778-447d-8e36-93364d9d290b-attachment.md"
        },
        {
          "name": "Cleanup resource 18840",
          "path": "cpma-1259-dev-20261218-r1/74d26d15-a23d-4e1b-9b87-fed211de57e3-attachment.md"
        },
        {
          "name": "Cleanup storage 19252",
          "path": "cpma-1259-dev-20261218-r1/52e4ccd2-ddf3-4031-9988-005569ce4ecc-attachment.md"
        },
        {
          "name": "Cleanup storage 19253",
          "path": "cpma-1259-dev-20261218-r1/38886449-a0fc-43a2-9477-2c618c33a414-attachment.md"
        },
        {
          "name": "Cleanup storage 19254",
          "path": "cpma-1259-dev-20261218-r1/a6a17617-91c9-41ea-96ee-c4ffa3b8b5be-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#manualSumIsPersistedInsteadOfRecalculated",
      "status": "PASS",
      "durationMs": 5895,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-017",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/113b7754-ebed-4f82-a363-2a18d39339a2-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/95e75def-de47-48e4-aff9-b47bccbdaa92-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/95ed7261-58fb-420b-b053-3a93dfaec7cd-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/79fdf069-be33-464a-86bc-232bd4e645ef-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/472e31be-adf3-498f-bd17-863125b02db9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d5c4d20f-c5e8-448a-a5d3-d5cb492b2e79-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/d1efde0f-8d2a-4736-b1b6-192c8cec25ce-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/794b4929-5bc4-4704-9e85-dc28b3fb4f62-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4051c8af-fc07-4e20-8745-14d7bbbd2c8e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/a68c6d65-5847-4098-acc1-d9a1b14bb201-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d500c04b-f474-475e-94d8-9f3ad34277c2-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/c5fe149f-7deb-4735-88f6-ca71d6868d1d-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/0dfba8fb-17dd-4a67-995c-f224bae61f39-attachment.md"
        },
        {
          "name": "Cleanup resource 18841",
          "path": "cpma-1259-dev-20261218-r1/ffd4bc4b-cb46-4352-87f1-1a2d4a2ac29a-attachment.md"
        },
        {
          "name": "Cleanup resource 18842",
          "path": "cpma-1259-dev-20261218-r1/0d1c4a76-4369-419c-8c8d-6dfb62bb7d0a-attachment.md"
        },
        {
          "name": "Cleanup storage 19256",
          "path": "cpma-1259-dev-20261218-r1/b904ecec-bdd8-48d1-b820-99cfb65dea42-attachment.md"
        },
        {
          "name": "Cleanup storage 19257",
          "path": "cpma-1259-dev-20261218-r1/27a6186a-5403-4ed1-b6a9-7d42daa5a39e-attachment.md"
        },
        {
          "name": "Cleanup storage 19258",
          "path": "cpma-1259-dev-20261218-r1/21d3e51a-6c8d-49a3-a2e6-4c9ada4c1aa0-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#manualSumWithoutPriceSurvivesCreateAndFullEdit",
      "status": "PASS",
      "durationMs": 9377,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-021",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/2069629f-5d8b-4b8a-a7b6-9c960086c884-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/25f4e0c9-9f3e-4ae2-8005-b8857ebbb7ab-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4c089730-ea47-4912-80d2-804c7af3049f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/45f894db-a8ea-4cc5-aeab-42f106ad30d7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/cba94d8a-0cfe-46a2-9f0c-94ef1e67573a-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/0a56f568-f38d-4f68-a8ca-b3569b20074f-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/01af48a9-4c50-473b-b9d2-8e95a96748a7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9131b5e8-af19-446d-a24b-89b10518fc9b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/3cf12ef5-b9ef-4e12-a531-7590df063baf-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/964e7a97-44b4-49e3-a854-e2cc58631f6a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f082fa3f-7e8d-4e44-89b6-abcdc2347817-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/98a1069e-3271-4f85-b8cb-d8a4243b2f28-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ea599b9f-4600-4b0d-95fe-66055264dd02-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ea40b40e-d683-45d4-bedb-2d6b26bf871c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UPDATE",
          "path": "cpma-1259-dev-20261218-r1/6397f2aa-35ba-4224-9bdc-3fc7d7ca4edd-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a96c2c87-c783-4d50-8f29-a21e6d41b322-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3cc0ee98-8eb6-4e2b-9e18-2cd0dd2ab69a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7435e043-b508-495a-b93f-e6c35e629ee8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/a76fe9ff-1d8d-401c-a748-aa366c6a9bc7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/baeed302-8629-4911-b340-84b3f1019dd4-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d1b2740d-34d8-4c52-9bb0-b4c5e9b85c57-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/d6c97d4a-0e0b-4abc-8f68-1869c8c69533-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b97fc1f1-ba33-4c19-afbd-76235dc30103-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/98ed775a-84f4-461e-a619-277776220623-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/5fc9233f-2c14-438e-948b-8a7e01047780-attachment.md"
        },
        {
          "name": "Cleanup resource 18843",
          "path": "cpma-1259-dev-20261218-r1/4e85fc45-cd1e-4f95-81a5-7529a9d1bc71-attachment.md"
        },
        {
          "name": "Cleanup resource 18844",
          "path": "cpma-1259-dev-20261218-r1/8503a5c3-f9d4-445f-aef9-9f1d2c5da570-attachment.md"
        },
        {
          "name": "Cleanup storage 19260",
          "path": "cpma-1259-dev-20261218-r1/61a4ee42-cf8c-4183-a3f5-22c763c54065-attachment.md"
        },
        {
          "name": "Cleanup storage 19261",
          "path": "cpma-1259-dev-20261218-r1/8addf727-152b-40c4-b1e1-25755c30887e-attachment.md"
        },
        {
          "name": "Cleanup storage 19262",
          "path": "cpma-1259-dev-20261218-r1/a431b657-32bd-4b0a-b936-878484c0de04-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#newModelNameCannotBypassInvoicePermissions",
      "status": "PASS",
      "durationMs": 23612,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-028",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/38698fe5-ce8b-48f3-bfd7-110387a7d836-attachment.md"
        },
        {
          "name": "Unauthorized new model create ANONYMOUS",
          "path": "cpma-1259-dev-20261218-r1/f7201145-08c4-4a8e-b506-f851d9de4b13-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9b75bd40-6930-40b7-9de9-85e4c5edd51d-attachment.md"
        },
        {
          "name": "Unauthorized new model create DYNAMIC_LOCATION_OWNER",
          "path": "cpma-1259-dev-20261218-r1/84f0958a-ba7f-4e85-bdad-c15e612c6f26-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/47e6b90b-4fc6-4cc3-8996-8c51b4c56a67-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/02103435-6e8c-4b4d-b3ee-cd125332e816-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f7b13b32-9cfe-4683-a7ec-a89d00d757a2-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/49fe9f52-e242-4829-93a9-73cb1355660d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/268d6c0b-a273-4485-a6f7-70898475a901-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/5b1e635c-af65-4362-ba3d-799e879b2b3b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/7638924d-a6e5-410d-8ed6-97ed5790087f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/ef42e628-51ed-4c76-9501-ce24de34b01c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/783f9966-0a98-4d9b-bf00-90e1ee467e1b-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/7911f09a-bd5f-4c7c-a834-29fcd1bc2f94-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c4f802ce-8f71-4b00-8295-1dab3be25995-attachment.md"
        },
        {
          "name": "Cleanup actor 9477d0cd-d0f7-4d7f-8944-ea9d490aef70",
          "path": "cpma-1259-dev-20261218-r1/cce6b9e7-4815-4fb0-9230-f220ff447d7a-attachment.md"
        },
        {
          "name": "Cleanup resource 18845",
          "path": "cpma-1259-dev-20261218-r1/2c68c639-9c1d-4253-b1da-5488e23ee98b-attachment.md"
        },
        {
          "name": "Cleanup resource 18846",
          "path": "cpma-1259-dev-20261218-r1/a805d787-3be6-46df-801a-5e1634ceab06-attachment.md"
        },
        {
          "name": "Cleanup storage 19264",
          "path": "cpma-1259-dev-20261218-r1/b2e900f2-a84d-40c8-9fd0-13c6dcd37f91-attachment.md"
        },
        {
          "name": "Cleanup storage 19265",
          "path": "cpma-1259-dev-20261218-r1/7d2d1d89-877d-4b20-8f06-379d16013e39-attachment.md"
        },
        {
          "name": "Cleanup storage 19266",
          "path": "cpma-1259-dev-20261218-r1/6b7c2c75-183d-450e-93b5-c34e1a4e4621-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#newModelPersistsAndExistingNameIsReused",
      "status": "PASS",
      "durationMs": 7465,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-024",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d40e3c9d-15a6-4962-9b20-ccceb94d6cf5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/bd4666a0-71c5-4be9-bb63-50a1bee13faf-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/db6c820e-5013-4de3-ad8e-c1463fd4be84-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/92f7353b-1a31-4aa8-8bc1-5df3c47d4436-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3eca65c1-95b8-45d4-a0be-e2476bb59783-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/f27bcba3-0a86-44be-b76f-679a89067fea-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/ed87a0ee-e49a-4c4d-a8da-c8bb9afe56e4-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/3c37dbb4-60c8-4f8d-85c0-b89d662a4fe4-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/4aa76812-3d0c-4ea6-a3e5-51c8eb6601fb-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/cdfb6098-a106-420e-92c6-740a134cb101-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8ee519fb-0aa6-46c5-a0b6-54831244f82e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/b2746b79-913d-4c38-a43f-9242dc6c763c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6ec5ca1d-ead2-4623-aa6b-cd902a124366-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ef57dfc8-1540-40e2-84ae-56e6c82a18ea-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/3646e5a3-cb9d-4985-bf96-1703a721693a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/faf6a2c8-38d6-40cb-92ce-ce4d28521909-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/4764c194-58b2-449e-b267-8b60d3e1cbe3-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/b38fe312-3b24-4453-8604-2cd400ee5deb-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/27309ba2-629b-4d2c-be58-c32ea22b1992-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/2e3aff7f-ec7c-4281-84d9-cdf740c6ad63-attachment.md"
        },
        {
          "name": "Cleanup resource 18847",
          "path": "cpma-1259-dev-20261218-r1/7789c985-9b99-4628-bb63-6e436ec4337d-attachment.md"
        },
        {
          "name": "Cleanup resource 18848",
          "path": "cpma-1259-dev-20261218-r1/c598a5f8-f1c7-4955-8bf9-47fe852f598b-attachment.md"
        },
        {
          "name": "Cleanup storage 19268",
          "path": "cpma-1259-dev-20261218-r1/d82d9ae5-ea9b-460a-82e9-037144f22229-attachment.md"
        },
        {
          "name": "Cleanup storage 19269",
          "path": "cpma-1259-dev-20261218-r1/cfefedb0-c471-44c7-8a88-20b3b6557866-attachment.md"
        },
        {
          "name": "Cleanup storage 19270",
          "path": "cpma-1259-dev-20261218-r1/e4aec191-72ee-4ced-9c57-64410832e3c9-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#optionalDocumentFieldsAndZeroPriceRemainValid",
      "status": "PASS",
      "durationMs": 5448,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-019",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/77aa564d-e3c1-49a3-b1ff-b61952a7d72c-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/ce6befb8-30cf-4413-8d50-383d4a9a1f0e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/90ee38f4-14bb-4c38-9868-dba268a259ee-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/d6d751c3-7570-45df-8aff-dbc83844e4cf-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/b0862486-6abc-46d4-8f5c-8868b632c6b0-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/88d4fd85-e403-42f9-8d27-d5c48e032730-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/d2e87460-021d-4ac8-b893-b65775f404f8-attachment.md"
        },
        {
          "name": "Cleanup resource 18849",
          "path": "cpma-1259-dev-20261218-r1/20f4d1ca-2476-4ad7-8759-8981e0b91d60-attachment.md"
        },
        {
          "name": "Cleanup resource 18850",
          "path": "cpma-1259-dev-20261218-r1/902c7fe1-3174-4971-965f-aa36f427b5ce-attachment.md"
        },
        {
          "name": "Cleanup storage 19272",
          "path": "cpma-1259-dev-20261218-r1/f67e5d42-eb10-4d5c-9507-1d1ccdfbfaa7-attachment.md"
        },
        {
          "name": "Cleanup storage 19273",
          "path": "cpma-1259-dev-20261218-r1/cebad401-19f0-463c-988d-abc8b5853cec-attachment.md"
        },
        {
          "name": "Cleanup storage 19274",
          "path": "cpma-1259-dev-20261218-r1/29dab298-720a-4a0e-9d7e-41629eae6df2-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#positionsManualSumWithoutPricePreservesCoverageAndSibling",
      "status": "PASS",
      "durationMs": 6822,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-023",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/0148a713-3cb7-4f25-bd90-e77f05a43759-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/7f0950cc-eb52-40ea-91f8-c0a5e6325222-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6653c937-e676-4e69-995c-1df76f63b7b8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_POSITIONS",
          "path": "cpma-1259-dev-20261218-r1/884ee30c-b799-4d47-81cc-368ecbda5004-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/dfdc22fa-8557-4538-84e9-5a65f4e49e21-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/b8536165-35ac-4d48-b3c7-165715fbff7d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/c87da1e1-76ab-4f58-af4d-a9c59d359d64-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/4e25447e-7b6b-440c-a2c4-cabf4a69658e-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/3f28c8f2-af59-4de2-9c76-9777ca6941ec-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/e5be26eb-a477-409b-a3e5-fe0d2ebe76f8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/84fea4a3-5f6c-4ad5-ab84-801c98639454-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f3a9990c-75a9-40ad-8b74-99b7690b74b1-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_DELETE",
          "path": "cpma-1259-dev-20261218-r1/4e3cf245-79ce-428f-bf3d-7bc225788b15-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ede5101a-8cbd-4e6d-a8ed-fe1a639257bf-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/ee106d3f-3439-42ac-8d73-7b89c5026f93-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/e8b55003-2cb9-42d0-a718-fd2c15188d10-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1c73c5dd-4598-437c-9a2e-1a249a3e3c1e-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/a81e1863-db3e-4962-89f3-661852359962-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b09ecccd-ba35-48a2-94ae-a384c350916b-attachment.md"
        },
        {
          "name": "Cleanup resource 18851",
          "path": "cpma-1259-dev-20261218-r1/67d5ca91-9f33-4845-84e5-bdd2cb490124-attachment.md"
        },
        {
          "name": "Cleanup resource 18852",
          "path": "cpma-1259-dev-20261218-r1/f4a02549-5fa0-4458-bd9a-62f79caba2c2-attachment.md"
        },
        {
          "name": "Cleanup storage 19276",
          "path": "cpma-1259-dev-20261218-r1/47b5b07e-87a0-4756-b9a8-07cac64a2ffb-attachment.md"
        },
        {
          "name": "Cleanup storage 19277",
          "path": "cpma-1259-dev-20261218-r1/365c2a72-479c-43c4-aecd-d0353c0c5854-attachment.md"
        },
        {
          "name": "Cleanup storage 19278",
          "path": "cpma-1259-dev-20261218-r1/af284380-1dd7-49f0-9e90-04e1b0ade3ac-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#receiptAndInvoiceCloseIndependently",
      "status": "PASS",
      "durationMs": 3741,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-006",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6e181bd3-5308-4264-91bf-92610dce3bad-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d67243c5-b8db-4273-9376-16c822cf6b42-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/f31143bc-3af8-41f4-8b53-a09a57a77710-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CLOSE",
          "path": "cpma-1259-dev-20261218-r1/73716c4d-9ef6-4802-b141-a287a091fa46-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/12b3a49f-bcbd-4ee8-a231-992ab8d38176-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/f098c1fe-1915-426c-b374-d4fc1235b451-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/67e22bbe-b47a-4840-91bc-72d156b446ac-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/6d883f5d-6bbc-4f9f-b228-3e41513b6bc5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/3d3eb1a0-f878-42e7-b19c-66ef617c7e39-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/d7d79bad-1551-424a-b745-dc790b3ae15a-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/73fbde89-0f1a-421f-8609-6f155ee72e02-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7a72d274-39e5-41a1-83b9-51b6eb87017b-attachment.md"
        },
        {
          "name": "Cleanup resource 18853",
          "path": "cpma-1259-dev-20261218-r1/abc6f91c-4f31-4afa-b96e-9f50182e8c50-attachment.md"
        },
        {
          "name": "Cleanup resource 18854",
          "path": "cpma-1259-dev-20261218-r1/e78033e1-fb33-40b7-a061-10233bb785db-attachment.md"
        },
        {
          "name": "Cleanup storage 19280",
          "path": "cpma-1259-dev-20261218-r1/41cd4e64-0403-486b-9681-04aa368d84a1-attachment.md"
        },
        {
          "name": "Cleanup storage 19281",
          "path": "cpma-1259-dev-20261218-r1/34b0d267-c7f7-4804-b7f6-63484fcd8056-attachment.md"
        },
        {
          "name": "Cleanup storage 19282",
          "path": "cpma-1259-dev-20261218-r1/9b7ecb4a-d115-45e7-85a2-1f5ef04962e7-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory",
      "status": "PASS",
      "durationMs": 6854,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-007",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/679b9eb5-803d-4582-8523-854af2e209f5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/7af599a2-a504-4e29-989c-a57db5bbac64-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_MATCH",
          "path": "cpma-1259-dev-20261218-r1/d9d53eda-1fff-49ff-a86a-5536588e17f7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/aa876b78-6aea-488e-9ec1-1a912d91d415-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_MATCH",
          "path": "cpma-1259-dev-20261218-r1/4ed648e4-c1e5-42f0-a2b9-1d2bb756a38d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CLOSE",
          "path": "cpma-1259-dev-20261218-r1/9f5fecd4-2807-4380-94ad-4c52254eb496-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/f81ab487-530b-48be-bb08-043318f4e46e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/a14472ff-be6f-4ca7-922d-02d764e99413-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_POSITIONS",
          "path": "cpma-1259-dev-20261218-r1/c4a29dc0-0b6e-49c2-b695-9f8f98d2a574-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/8ac94ac1-1500-4147-9b87-318bf85cea77-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/15c5eda8-3410-4def-b7cd-cb74dd6f6030-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_HISTORY",
          "path": "cpma-1259-dev-20261218-r1/07648471-770a-4daa-9fba-84960cf71d6b-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/23146bc0-00f8-4a3e-85c9-92d54d71e36f-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/d95c847b-85fa-4245-8a08-c0c127697e46-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/471dfc0d-a28d-4ccd-a7e1-ff53a1e3bb2a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/d99400dd-1108-4c3a-8cf7-8f25743b8842-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/5346f598-6d8b-4eba-9a89-40e2bb5d688d-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/c3b314d1-6210-47a4-9ed0-58879279b84c-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/f18521ab-24e8-4744-a6f1-20f507607227-attachment.md"
        },
        {
          "name": "Cleanup resource 18855",
          "path": "cpma-1259-dev-20261218-r1/bf6de071-39ce-4ef0-b2e9-4995e4d14650-attachment.md"
        },
        {
          "name": "Cleanup resource 18856",
          "path": "cpma-1259-dev-20261218-r1/9c0e3535-7dcf-42b3-a913-7b7a0a49d558-attachment.md"
        },
        {
          "name": "Cleanup storage 19284",
          "path": "cpma-1259-dev-20261218-r1/12fccd2d-1775-4c1b-937e-0f6c69c3ec8b-attachment.md"
        },
        {
          "name": "Cleanup storage 19285",
          "path": "cpma-1259-dev-20261218-r1/be8f6150-9642-4e64-a69d-bfe7b876a309-attachment.md"
        },
        {
          "name": "Cleanup storage 19286",
          "path": "cpma-1259-dev-20261218-r1/8210abfb-92cf-4e3c-991e-63487f15c5d0-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#serialSelectsOnlyTheRequestedPreviouslyReceivedUnit",
      "status": "PASS",
      "durationMs": 3868,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-014",
      "evidence": [
        {
          "name": "EQUIPMENT_CATEGORY_POST_CREATE",
          "path": "cpma-1259-dev-20261218-r1/9af3925b-b210-41ec-974b-9e04cab88d9d-attachment.md"
        },
        {
          "name": "Equipment receipt",
          "path": "cpma-1259-dev-20261218-r1/a485f1c9-9234-420a-986c-c617b521722e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_SUGGESTIONS",
          "path": "cpma-1259-dev-20261218-r1/76c14b7f-2346-409a-a1b3-04b556a77492-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/986196ec-6f47-42a0-8057-0e34dd81b411-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/0e27495c-f551-4b4f-86c7-636a9a80193b-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/5aa2bdb7-8d3e-44df-b0f6-45b4497044e8-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/90e973dd-9155-46e1-87a0-0767d747077c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_REOPEN",
          "path": "cpma-1259-dev-20261218-r1/3424ae26-bf98-4b95-baea-d96e70c94af7-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/0842a3cc-f215-4c1b-938f-38bc5027e309-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/88ea0eec-5afa-46e4-b87d-6e27f5c13504-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/fd897fce-d6dc-45f9-a194-e72a46311c1e-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/6a0466a7-a72a-4eac-8f6d-8809d455bb52-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/c579831b-faac-45de-b858-d1eb2498d23e-attachment.md"
        },
        {
          "name": "EQUIPMENT_PUT_STATUS",
          "path": "cpma-1259-dev-20261218-r1/bb94b940-99bb-4d4b-943a-a6f85e64bfe1-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/56eb6ab5-636b-480c-b80a-f001abe78db0-attachment.md"
        },
        {
          "name": "EQUIPMENT_GET_BY_ID",
          "path": "cpma-1259-dev-20261218-r1/d8642a14-9ebf-489d-a725-0e4be124a629-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/d83f4aa8-88fd-494b-9fdb-1a3dfffb4af2-attachment.md"
        },
        {
          "name": "EQUIPMENT_MODEL_ARCHIVE",
          "path": "cpma-1259-dev-20261218-r1/07684b82-892e-4f0c-9759-d0117364f076-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/80338814-56c3-4e3c-875e-9e5a543345dd-attachment.md"
        },
        {
          "name": "EQUIPMENT_CATEGORY_DELETE",
          "path": "cpma-1259-dev-20261218-r1/1b174b48-efdf-47ef-9028-f8f12da9fbfc-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b63e0750-2b94-4f51-a234-5de08cac91cb-attachment.md"
        },
        {
          "name": "Cleanup resource 18857",
          "path": "cpma-1259-dev-20261218-r1/bdb42546-dd6a-45bf-8aee-d16e07aebc92-attachment.md"
        },
        {
          "name": "Cleanup resource 18858",
          "path": "cpma-1259-dev-20261218-r1/946ff175-543c-44be-ac0f-5ca1e308269e-attachment.md"
        },
        {
          "name": "Cleanup storage 19288",
          "path": "cpma-1259-dev-20261218-r1/166bc0e0-3a91-49e7-964f-0732bfb1ad3f-attachment.md"
        },
        {
          "name": "Cleanup storage 19289",
          "path": "cpma-1259-dev-20261218-r1/dfba3d80-218d-489e-b1d0-c8da75696a1e-attachment.md"
        },
        {
          "name": "Cleanup storage 19290",
          "path": "cpma-1259-dev-20261218-r1/47a40bfc-6904-49d0-852d-7880c1bb2ae7-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#supplierScopesDuplicateNumbersCandidatesAndMatches",
      "status": "PASS",
      "durationMs": 9501,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-030",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/88391c99-fe2d-40b4-b0a9-49d00def1900-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/32399a19-c3c5-4ebf-b598-b3f8ff40f650-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9ffe59d0-01d1-4574-aa7b-e83e0d49c61c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/9b9cebe9-4a76-4abf-aee0-9ce7c3928115-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/de2a9e02-9b3f-4dec-b142-6879d82b83f3-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/fee767ba-7ed1-4f58-bc8c-9c2ee7bed64e-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/5115fb74-1fff-45c4-a05b-3d9b8fe5a24f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_SUGGESTIONS",
          "path": "cpma-1259-dev-20261218-r1/cb302f5a-06ac-4251-9e87-ed473a3c6c8d-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_MATCH",
          "path": "cpma-1259-dev-20261218-r1/0126baec-533d-4bfc-9bf2-06b652c734b0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e483acb0-151b-435b-acdc-4398b862df24-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/fc3ee629-782d-43d3-8095-882c99009e22-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/638bdb3e-5997-4770-b532-c9bb390eb45f-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e65bd2ee-4ee7-4517-978f-5d672b97b3d2-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_MATCH",
          "path": "cpma-1259-dev-20261218-r1/d48aff61-68b1-46e5-94d9-ff8d71542eb9-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1f5639df-d740-49db-87b6-32b8e6f964db-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/9508e0b8-444c-4546-90df-eba8bc6c8dbc-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4554fa10-b03d-4cee-ae44-a7c6b9e58a85-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/c4ba7bff-1861-48b9-a521-42aa66035ca7-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/eede480b-ac27-4ddb-bf7d-894248881fde-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/240d1571-b329-4b18-b280-98869c4316ad-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f3b0e84a-cd05-48d4-bba6-19d10a47f1b5-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/8b01251c-a982-4279-b76b-9a0fd4d2a6ea-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/4e9af1e0-be8d-4ab8-8afb-8792752f1787-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/50bf14e3-9579-4ffd-9911-8b517e94e5e6-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/2ea49c45-29ec-45c9-b5fc-7839d746e1eb-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/e35101d8-3491-4566-8c5b-49267a26102c-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/ccdd47c2-ce3d-4b6e-b779-d5cd3cf87808-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/11ed5536-bf47-440f-8856-827d0504e5d4-attachment.md"
        },
        {
          "name": "Cleanup resource 18859",
          "path": "cpma-1259-dev-20261218-r1/67950cfa-c03c-45f1-8669-5716ecc7c9b2-attachment.md"
        },
        {
          "name": "Cleanup resource 18860",
          "path": "cpma-1259-dev-20261218-r1/3063815a-0334-407c-be15-4eda2db7f075-attachment.md"
        },
        {
          "name": "Cleanup storage 19295",
          "path": "cpma-1259-dev-20261218-r1/94e75b73-7077-4500-ae5a-460a9bf39244-attachment.md"
        },
        {
          "name": "Cleanup storage 19296",
          "path": "cpma-1259-dev-20261218-r1/352364f9-78b1-41ce-91de-f3b55b1ef77d-attachment.md"
        },
        {
          "name": "Cleanup storage 19297",
          "path": "cpma-1259-dev-20261218-r1/f8075a3e-2636-4ee4-81b2-7f2b984bbe2b-attachment.md"
        },
        {
          "name": "Cleanup storage 19299",
          "path": "cpma-1259-dev-20261218-r1/a81d1ffb-1db7-496b-8774-92baa1bc30c9-attachment.md"
        }
      ]
    },
    {
      "method": "com.erp.tests.functional.invoice.SupplierInvoiceFlowApiTest#unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability",
      "status": "PASS",
      "durationMs": 6513,
      "errorMessage": null,
      "testCaseId": "TC-SIF-API-005",
      "evidence": [
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/1247887e-1cad-4306-bc61-1ba3e176a380-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/adcb28d0-cf09-4094-b2ca-83ba95569e63-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/faaaee95-453c-409f-a6cb-16636a074c4b-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_IDENTIFY",
          "path": "cpma-1259-dev-20261218-r1/ff653569-ae1e-4686-b353-440b371785a0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/786c8448-78c6-4853-9139-3ae11994ce54-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/85046c8e-c351-4d2d-bbd0-3bc1ac6e1a7c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_MATCH",
          "path": "cpma-1259-dev-20261218-r1/dcfbe7b7-af68-4e8c-ba86-aeff5694c6ca-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/413c1aa5-df3e-4858-849e-de8d20094137-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/65d95b51-c7e3-4878-896e-b313a8d563e0-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_UNLINK",
          "path": "cpma-1259-dev-20261218-r1/08911900-265c-4244-965e-3363390da044-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/3fc5cbfc-4598-4c23-a533-89fca6dc8455-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANDIDATES",
          "path": "cpma-1259-dev-20261218-r1/273cbccb-4f3e-4157-a6ed-40e974e97d42-attachment.md"
        },
        {
          "name": "SUPPLIER_RECEIPT_DOCUMENTS",
          "path": "cpma-1259-dev-20261218-r1/9373a95c-543d-49d6-b44f-2f8a5502a5ed-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_HISTORY",
          "path": "cpma-1259-dev-20261218-r1/7ccef68a-8965-42a2-93e9-4583f1fe26d4-attachment.md"
        },
        {
          "name": "Receive resource",
          "path": "cpma-1259-dev-20261218-r1/0e8e9ed6-e995-4270-acc4-3d0bd842e698-attachment.md"
        },
        {
          "name": "Create invoice",
          "path": "cpma-1259-dev-20261218-r1/cd0d6092-8c77-4307-81ad-23c210c2808a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/f7d03db1-3468-40a6-8c88-4dac0f07437c-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_CANCEL",
          "path": "cpma-1259-dev-20261218-r1/34e35c2c-6fb1-4204-ad57-ff0ad4837b1a-attachment.md"
        },
        {
          "name": "SUPPLIER_INVOICE_GET",
          "path": "cpma-1259-dev-20261218-r1/04d58bf3-2b7e-4f46-810d-79248159e669-attachment.md"
        },
        {
          "name": "Equipment model catalogue readback",
          "path": "cpma-1259-dev-20261218-r1/9006af3a-cfee-48f2-a46c-97d51bcd1f8b-attachment.md"
        },
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/400b6dfb-b25a-45bb-a4e4-0abe8abe6e46-attachment.md"
        },
        {
          "name": "Cleanup resource 18861",
          "path": "cpma-1259-dev-20261218-r1/2b7f90b8-2e9b-4502-9a83-1478c0b014d3-attachment.md"
        },
        {
          "name": "Cleanup resource 18862",
          "path": "cpma-1259-dev-20261218-r1/1e30b1b2-f084-4237-82ea-12ec5b04cdb5-attachment.md"
        },
        {
          "name": "Cleanup storage 19300",
          "path": "cpma-1259-dev-20261218-r1/770d862a-9c3d-438c-8369-a9817aeb42ef-attachment.md"
        },
        {
          "name": "Cleanup storage 19301",
          "path": "cpma-1259-dev-20261218-r1/60110e06-77a4-49b5-abb6-bdadfe7dd875-attachment.md"
        },
        {
          "name": "Cleanup storage 19302",
          "path": "cpma-1259-dev-20261218-r1/247c6a27-1b91-4a04-9a82-d23a1c0b67f6-attachment.md"
        }
      ]
    }
  ],
  "selectedTestCaseIds": [
    "TC-SIF-API-001",
    "TC-SIF-API-002",
    "TC-SIF-API-003",
    "TC-SIF-API-004",
    "TC-SIF-API-005",
    "TC-SIF-API-006",
    "TC-SIF-API-007",
    "TC-SIF-API-008",
    "TC-SIF-API-009",
    "TC-SIF-API-010",
    "TC-SIF-API-011",
    "TC-SIF-API-012",
    "TC-SIF-API-013",
    "TC-SIF-API-014",
    "TC-SIF-API-015",
    "TC-SIF-API-016",
    "TC-SIF-API-017",
    "TC-SIF-API-018",
    "TC-SIF-API-019",
    "TC-SIF-API-020",
    "TC-SIF-API-021",
    "TC-SIF-API-022",
    "TC-SIF-API-023",
    "TC-SIF-API-024",
    "TC-SIF-API-025",
    "TC-SIF-API-026",
    "TC-SIF-API-027",
    "TC-SIF-API-028",
    "TC-SIF-API-029",
    "TC-SIF-API-030",
    "TC-SIF-UI-001",
    "TC-SIF-UI-002",
    "TC-SIF-UI-003",
    "TC-SIF-UI-004",
    "TC-SIF-UI-005",
    "TC-SIF-UI-006",
    "TC-SIF-UI-007",
    "TC-SIF-UI-008",
    "TC-SIF-UI-009",
    "TC-SIF-UI-010",
    "TC-SIF-UI-011",
    "TC-SIF-UI-012",
    "TC-SIF-UI-013",
    "TC-SIF-UI-014",
    "TC-SIF-UI-015",
    "TC-SIF-UI-016",
    "TC-SIF-UI-017",
    "TC-SIF-UI-018",
    "TC-SIF-UI-019",
    "TC-SIF-UI-020"
  ],
  "missing": [],
  "configurationFailures": [],
  "cleanup": [
    {
      "testCaseIds": [
        "TC-SIF-API-011"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/a9c3792a-c543-425d-83f2-08346fd5305c-attachment.md"
        },
        {
          "name": "Cleanup resource 18837",
          "path": "cpma-1259-dev-20261218-r1/bf956a3e-6fba-4bdb-971b-0f9294276cbf-attachment.md"
        },
        {
          "name": "Cleanup resource 18838",
          "path": "cpma-1259-dev-20261218-r1/6f257e41-d8b8-4be4-9698-cb917fd6a591-attachment.md"
        },
        {
          "name": "Cleanup storage 19248",
          "path": "cpma-1259-dev-20261218-r1/a5c22457-9286-453b-813f-297ca490686d-attachment.md"
        },
        {
          "name": "Cleanup storage 19249",
          "path": "cpma-1259-dev-20261218-r1/f6de29a6-1eef-4616-94ab-432e000f9cbb-attachment.md"
        },
        {
          "name": "Cleanup storage 19250",
          "path": "cpma-1259-dev-20261218-r1/780fdc78-a836-42ae-8296-6618c7e4d833-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-012"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/ef93ecc9-291e-4085-b84b-dc1133b2f2ae-attachment.md"
        },
        {
          "name": "Cleanup resource 18839",
          "path": "cpma-1259-dev-20261218-r1/840d3ec2-8778-447d-8e36-93364d9d290b-attachment.md"
        },
        {
          "name": "Cleanup resource 18840",
          "path": "cpma-1259-dev-20261218-r1/74d26d15-a23d-4e1b-9b87-fed211de57e3-attachment.md"
        },
        {
          "name": "Cleanup storage 19252",
          "path": "cpma-1259-dev-20261218-r1/52e4ccd2-ddf3-4031-9988-005569ce4ecc-attachment.md"
        },
        {
          "name": "Cleanup storage 19253",
          "path": "cpma-1259-dev-20261218-r1/38886449-a0fc-43a2-9477-2c618c33a414-attachment.md"
        },
        {
          "name": "Cleanup storage 19254",
          "path": "cpma-1259-dev-20261218-r1/a6a17617-91c9-41ea-96ee-c4ffa3b8b5be-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-006"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/9c0413a7-e60a-4bf6-aac6-e6864041cc66-attachment.md"
        },
        {
          "name": "Cleanup resource 18869",
          "path": "cpma-1259-dev-20261218-r1/69b8f83a-10de-4c3e-94a5-edc175cde956-attachment.md"
        },
        {
          "name": "Cleanup resource 18870",
          "path": "cpma-1259-dev-20261218-r1/0ebf75e7-7a17-4154-a32b-cc52739211f6-attachment.md"
        },
        {
          "name": "Cleanup storage 19316",
          "path": "cpma-1259-dev-20261218-r1/6601e4b0-a902-446b-a31a-71fcd4e2742e-attachment.md"
        },
        {
          "name": "Cleanup storage 19317",
          "path": "cpma-1259-dev-20261218-r1/3268dc5b-38e3-4ce1-a8c3-505a2f02568b-attachment.md"
        },
        {
          "name": "Cleanup storage 19318",
          "path": "cpma-1259-dev-20261218-r1/c519c68f-74e6-4684-91f0-a1e19a0c0d51-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-016"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/db46ef83-e0be-47c6-ae0b-bcd7987b8f84-attachment.md"
        },
        {
          "name": "Cleanup resource 18817",
          "path": "cpma-1259-dev-20261218-r1/eadd5403-a959-4ed8-a808-6bde91330c8f-attachment.md"
        },
        {
          "name": "Cleanup resource 18818",
          "path": "cpma-1259-dev-20261218-r1/ac5106bf-af81-4ec4-91c6-334a6a5d259c-attachment.md"
        },
        {
          "name": "Cleanup storage 19208",
          "path": "cpma-1259-dev-20261218-r1/37b54e3d-5f19-40b7-a7e3-831dc0eec6d0-attachment.md"
        },
        {
          "name": "Cleanup storage 19209",
          "path": "cpma-1259-dev-20261218-r1/a1e0f839-a1a9-4a29-bfa4-372d2062c608-attachment.md"
        },
        {
          "name": "Cleanup storage 19210",
          "path": "cpma-1259-dev-20261218-r1/ea0c0380-c42a-47bc-99fa-f69204489045-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-007"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b06281a4-ab42-43d5-a2b7-02ccdb4f1981-attachment.md"
        },
        {
          "name": "Cleanup resource 18904",
          "path": "cpma-1259-dev-20261218-r1/d1776d2b-b1ed-4cf1-82ab-a1c9da4a60e1-attachment.md"
        },
        {
          "name": "Cleanup resource 18905",
          "path": "cpma-1259-dev-20261218-r1/e099bf3f-8296-4d23-84d1-30f40dd119e8-attachment.md"
        },
        {
          "name": "Cleanup storage 19391",
          "path": "cpma-1259-dev-20261218-r1/b1da40e7-2a19-47c7-993f-e5f313340204-attachment.md"
        },
        {
          "name": "Cleanup storage 19392",
          "path": "cpma-1259-dev-20261218-r1/5f930211-402a-4424-a1e4-5413bf906931-attachment.md"
        },
        {
          "name": "Cleanup storage 19393",
          "path": "cpma-1259-dev-20261218-r1/fd06ed94-6fdf-4d9b-ac9b-2352e7fec004-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-009"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/11c27a98-c3c3-4068-8151-2cc84fdf838a-attachment.md"
        },
        {
          "name": "Cleanup resource 18890",
          "path": "cpma-1259-dev-20261218-r1/100cc36f-5eb5-4cca-ac50-337c4f950bf4-attachment.md"
        },
        {
          "name": "Cleanup resource 18891",
          "path": "cpma-1259-dev-20261218-r1/af649acf-46b7-40a1-ba90-cc7f0b904149-attachment.md"
        },
        {
          "name": "Cleanup storage 19364",
          "path": "cpma-1259-dev-20261218-r1/b58d52c4-4d28-476f-a274-50e28ad19aa4-attachment.md"
        },
        {
          "name": "Cleanup storage 19365",
          "path": "cpma-1259-dev-20261218-r1/a6d64c91-3429-48db-8077-efb0de0065dc-attachment.md"
        },
        {
          "name": "Cleanup storage 19366",
          "path": "cpma-1259-dev-20261218-r1/214107c0-a315-4fdb-a4a3-31079758d1e8-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-026"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6ec04af1-8c94-4f55-b9ab-518a97344e16-attachment.md"
        },
        {
          "name": "Cleanup resource 18823",
          "path": "cpma-1259-dev-20261218-r1/bd2e8d24-3918-4744-8646-58b0cf1ee4ab-attachment.md"
        },
        {
          "name": "Cleanup resource 18824",
          "path": "cpma-1259-dev-20261218-r1/ce42a681-f1f8-40d8-b052-078e723bafcc-attachment.md"
        },
        {
          "name": "Cleanup storage 19220",
          "path": "cpma-1259-dev-20261218-r1/950af428-c368-4366-8fc6-0e224d6791a8-attachment.md"
        },
        {
          "name": "Cleanup storage 19221",
          "path": "cpma-1259-dev-20261218-r1/b9df6b02-b30f-4d6a-83c3-6f0f3d86c19e-attachment.md"
        },
        {
          "name": "Cleanup storage 19222",
          "path": "cpma-1259-dev-20261218-r1/b5446d10-4dd3-48de-b923-952234a87308-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-024"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/2e3aff7f-ec7c-4281-84d9-cdf740c6ad63-attachment.md"
        },
        {
          "name": "Cleanup resource 18847",
          "path": "cpma-1259-dev-20261218-r1/7789c985-9b99-4628-bb63-6e436ec4337d-attachment.md"
        },
        {
          "name": "Cleanup resource 18848",
          "path": "cpma-1259-dev-20261218-r1/c598a5f8-f1c7-4955-8bf9-47fe852f598b-attachment.md"
        },
        {
          "name": "Cleanup storage 19268",
          "path": "cpma-1259-dev-20261218-r1/d82d9ae5-ea9b-460a-82e9-037144f22229-attachment.md"
        },
        {
          "name": "Cleanup storage 19269",
          "path": "cpma-1259-dev-20261218-r1/cfefedb0-c471-44c7-8a88-20b3b6557866-attachment.md"
        },
        {
          "name": "Cleanup storage 19270",
          "path": "cpma-1259-dev-20261218-r1/e4aec191-72ee-4ced-9c57-64410832e3c9-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-015"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/38a61a7c-4021-4dde-9952-a169bba4c2b8-attachment.md"
        },
        {
          "name": "Cleanup resource 18803",
          "path": "cpma-1259-dev-20261218-r1/989e8141-2b02-4a4d-9104-9d2add001934-attachment.md"
        },
        {
          "name": "Cleanup resource 18804",
          "path": "cpma-1259-dev-20261218-r1/9ec71234-9052-42af-84b9-ef6f7b007b2f-attachment.md"
        },
        {
          "name": "Cleanup storage 19180",
          "path": "cpma-1259-dev-20261218-r1/afa59ebf-d412-4532-b711-93ecf11cd970-attachment.md"
        },
        {
          "name": "Cleanup storage 19181",
          "path": "cpma-1259-dev-20261218-r1/1cbc2a52-920c-4944-9080-e31d546f87cf-attachment.md"
        },
        {
          "name": "Cleanup storage 19182",
          "path": "cpma-1259-dev-20261218-r1/d7cdffd6-8087-4f50-84ef-e6f3cec3653a-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-005"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/400b6dfb-b25a-45bb-a4e4-0abe8abe6e46-attachment.md"
        },
        {
          "name": "Cleanup resource 18861",
          "path": "cpma-1259-dev-20261218-r1/2b7f90b8-2e9b-4502-9a83-1478c0b014d3-attachment.md"
        },
        {
          "name": "Cleanup resource 18862",
          "path": "cpma-1259-dev-20261218-r1/1e30b1b2-f084-4237-82ea-12ec5b04cdb5-attachment.md"
        },
        {
          "name": "Cleanup storage 19300",
          "path": "cpma-1259-dev-20261218-r1/770d862a-9c3d-438c-8369-a9817aeb42ef-attachment.md"
        },
        {
          "name": "Cleanup storage 19301",
          "path": "cpma-1259-dev-20261218-r1/60110e06-77a4-49b5-abb6-bdadfe7dd875-attachment.md"
        },
        {
          "name": "Cleanup storage 19302",
          "path": "cpma-1259-dev-20261218-r1/247c6a27-1b91-4a04-9a82-d23a1c0b67f6-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-018"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/cda964a4-1d7f-4007-a201-106e05f9b16d-attachment.md"
        },
        {
          "name": "Cleanup resource 18884",
          "path": "cpma-1259-dev-20261218-r1/faeedea7-7a33-4ce3-be54-90ac0c4d7792-attachment.md"
        },
        {
          "name": "Cleanup resource 18885",
          "path": "cpma-1259-dev-20261218-r1/b569be87-4f9a-4616-a42a-ec2732bd2ed8-attachment.md"
        },
        {
          "name": "Cleanup storage 19352",
          "path": "cpma-1259-dev-20261218-r1/87b33b4f-a68c-4064-a880-f41a1ab7df4b-attachment.md"
        },
        {
          "name": "Cleanup storage 19353",
          "path": "cpma-1259-dev-20261218-r1/201eb7fa-ae03-4400-97b4-72d50a2c32e9-attachment.md"
        },
        {
          "name": "Cleanup storage 19354",
          "path": "cpma-1259-dev-20261218-r1/90c4bbff-2b59-4efe-ba20-857ea7399aee-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-013"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/d1635626-519f-4194-ad7b-7e9bcdcdd2e1-attachment.md"
        },
        {
          "name": "Cleanup resource 18863",
          "path": "cpma-1259-dev-20261218-r1/490ac21c-62f5-4856-ae89-38cb74269e37-attachment.md"
        },
        {
          "name": "Cleanup resource 18864",
          "path": "cpma-1259-dev-20261218-r1/1020cac4-7464-4e5d-8565-87b72b8e61de-attachment.md"
        },
        {
          "name": "Cleanup storage 19304",
          "path": "cpma-1259-dev-20261218-r1/4e133f1d-546b-4fc5-aee1-a27c162314d6-attachment.md"
        },
        {
          "name": "Cleanup storage 19305",
          "path": "cpma-1259-dev-20261218-r1/eea693c1-174a-4382-8ddc-a849be24ef0e-attachment.md"
        },
        {
          "name": "Cleanup storage 19306",
          "path": "cpma-1259-dev-20261218-r1/7fab6c54-ce54-4825-af68-ce5cb66976c3-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-002"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6f200354-4eb7-44f8-9905-8778c3518b93-attachment.md"
        },
        {
          "name": "Cleanup resource 18882",
          "path": "cpma-1259-dev-20261218-r1/91cf0e34-bfb6-4e52-85e1-ebb8153bbc2b-attachment.md"
        },
        {
          "name": "Cleanup resource 18883",
          "path": "cpma-1259-dev-20261218-r1/adb3baf5-6661-49eb-b415-30cf34c30b67-attachment.md"
        },
        {
          "name": "Cleanup storage 19348",
          "path": "cpma-1259-dev-20261218-r1/10507944-60c3-4a45-80cc-daf1496b5ea5-attachment.md"
        },
        {
          "name": "Cleanup storage 19349",
          "path": "cpma-1259-dev-20261218-r1/0e7f0065-9813-4694-9d1a-4ff26be86080-attachment.md"
        },
        {
          "name": "Cleanup storage 19350",
          "path": "cpma-1259-dev-20261218-r1/5d2aaae5-464a-4e18-a2fa-1dc8a0e23174-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-002"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7976ed97-e880-4080-8163-9eb3400fb760-attachment.md"
        },
        {
          "name": "Cleanup resource 18835",
          "path": "cpma-1259-dev-20261218-r1/c79cb4c4-19c6-4a42-8ff5-18c4d1adaaea-attachment.md"
        },
        {
          "name": "Cleanup resource 18836",
          "path": "cpma-1259-dev-20261218-r1/39ca58ee-2705-4443-a5f9-2364781ab24e-attachment.md"
        },
        {
          "name": "Cleanup storage 19244",
          "path": "cpma-1259-dev-20261218-r1/7de9ceeb-2c20-41e5-ba21-4d2911cf6ff2-attachment.md"
        },
        {
          "name": "Cleanup storage 19245",
          "path": "cpma-1259-dev-20261218-r1/95ccad3a-c028-4347-b3d7-3b63a03520f3-attachment.md"
        },
        {
          "name": "Cleanup storage 19246",
          "path": "cpma-1259-dev-20261218-r1/8bf47e09-bd14-409f-89ac-e25f818bf6e3-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-011"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/094c9b31-eeca-4013-ab74-8cf8a962ef2b-attachment.md"
        },
        {
          "name": "Cleanup resource 18865",
          "path": "cpma-1259-dev-20261218-r1/d395a2f9-8679-40e0-b677-c69ae65e77b7-attachment.md"
        },
        {
          "name": "Cleanup resource 18866",
          "path": "cpma-1259-dev-20261218-r1/6b29cad6-8e97-435c-8624-ce202026bcea-attachment.md"
        },
        {
          "name": "Cleanup storage 19308",
          "path": "cpma-1259-dev-20261218-r1/7719049c-421c-4535-86ea-04f1f8f9080d-attachment.md"
        },
        {
          "name": "Cleanup storage 19309",
          "path": "cpma-1259-dev-20261218-r1/2db72c54-5949-49e3-aa00-605dec5e6674-attachment.md"
        },
        {
          "name": "Cleanup storage 19310",
          "path": "cpma-1259-dev-20261218-r1/cf1525f8-8ea0-4cb6-902c-fd7b11f30745-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-006"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7a72d274-39e5-41a1-83b9-51b6eb87017b-attachment.md"
        },
        {
          "name": "Cleanup resource 18853",
          "path": "cpma-1259-dev-20261218-r1/abc6f91c-4f31-4afa-b96e-9f50182e8c50-attachment.md"
        },
        {
          "name": "Cleanup resource 18854",
          "path": "cpma-1259-dev-20261218-r1/e78033e1-fb33-40b7-a061-10233bb785db-attachment.md"
        },
        {
          "name": "Cleanup storage 19280",
          "path": "cpma-1259-dev-20261218-r1/41cd4e64-0403-486b-9681-04aa368d84a1-attachment.md"
        },
        {
          "name": "Cleanup storage 19281",
          "path": "cpma-1259-dev-20261218-r1/34b0d267-c7f7-4804-b7f6-63484fcd8056-attachment.md"
        },
        {
          "name": "Cleanup storage 19282",
          "path": "cpma-1259-dev-20261218-r1/9b7ecb4a-d115-45e7-85a2-1f5ef04962e7-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-013"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c4fca950-709c-4e99-9c6f-f3884eaaaf16-attachment.md"
        },
        {
          "name": "Cleanup resource 18813",
          "path": "cpma-1259-dev-20261218-r1/4aedf4ce-237a-4058-9994-37646946438b-attachment.md"
        },
        {
          "name": "Cleanup resource 18814",
          "path": "cpma-1259-dev-20261218-r1/882f4618-94d9-4364-890f-5837bbf173b7-attachment.md"
        },
        {
          "name": "Cleanup storage 19200",
          "path": "cpma-1259-dev-20261218-r1/b171d61d-23ad-431e-a036-5acad9a74df6-attachment.md"
        },
        {
          "name": "Cleanup storage 19201",
          "path": "cpma-1259-dev-20261218-r1/5808edfa-9d91-4eb8-8c79-2da1fb0688b3-attachment.md"
        },
        {
          "name": "Cleanup storage 19202",
          "path": "cpma-1259-dev-20261218-r1/8087d7f0-3555-4415-a3fd-9719f2300a61-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-022"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/8c35756b-eec1-4ad0-befd-0cda947148d7-attachment.md"
        },
        {
          "name": "Cleanup resource 18807",
          "path": "cpma-1259-dev-20261218-r1/1d40522a-fdf0-4155-80ab-8d2a5bf3fc3b-attachment.md"
        },
        {
          "name": "Cleanup resource 18808",
          "path": "cpma-1259-dev-20261218-r1/253d4321-23b3-4d0f-be9e-d8d983d16aba-attachment.md"
        },
        {
          "name": "Cleanup storage 19188",
          "path": "cpma-1259-dev-20261218-r1/683b5c8e-0183-4981-b8ab-651e626e702e-attachment.md"
        },
        {
          "name": "Cleanup storage 19189",
          "path": "cpma-1259-dev-20261218-r1/1e343f99-56fc-4171-959c-9a4867b21cf3-attachment.md"
        },
        {
          "name": "Cleanup storage 19190",
          "path": "cpma-1259-dev-20261218-r1/1169a456-7fd4-47cc-913a-b6dd1557d2aa-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-029"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/65df954d-666b-4a14-8700-14b9ffd05422-attachment.md"
        },
        {
          "name": "Cleanup resource 18831",
          "path": "cpma-1259-dev-20261218-r1/9562e22c-72f6-4c2a-ac63-bb3bdb32be85-attachment.md"
        },
        {
          "name": "Cleanup resource 18832",
          "path": "cpma-1259-dev-20261218-r1/3d9f8971-7870-4663-b897-4a530ea70f97-attachment.md"
        },
        {
          "name": "Cleanup storage 19236",
          "path": "cpma-1259-dev-20261218-r1/480114fc-a2d9-4a59-b40a-9e508489a5f3-attachment.md"
        },
        {
          "name": "Cleanup storage 19237",
          "path": "cpma-1259-dev-20261218-r1/c23da155-e781-485d-b9d3-29145acd4c03-attachment.md"
        },
        {
          "name": "Cleanup storage 19238",
          "path": "cpma-1259-dev-20261218-r1/7acc6f3c-83d6-49f4-bf36-94b446e2a8b6-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-019"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/0b8cea3a-6145-4d4b-b83a-b82382028096-attachment.md"
        },
        {
          "name": "Cleanup resource 18898",
          "path": "cpma-1259-dev-20261218-r1/beeb0e16-0073-4921-a3f9-3485d85e215d-attachment.md"
        },
        {
          "name": "Cleanup resource 18899",
          "path": "cpma-1259-dev-20261218-r1/cb173259-9a12-4adb-9725-0ffce489e8c1-attachment.md"
        },
        {
          "name": "Cleanup resource 18900",
          "path": "cpma-1259-dev-20261218-r1/2a0830d5-d388-4bf5-975a-07f083d73686-attachment.md"
        },
        {
          "name": "Cleanup storage 19380",
          "path": "cpma-1259-dev-20261218-r1/4e83ac47-9d61-4c04-91eb-dff6af43b61f-attachment.md"
        },
        {
          "name": "Cleanup storage 19381",
          "path": "cpma-1259-dev-20261218-r1/924d024b-95cc-4630-b0c1-5e8ee73bef3e-attachment.md"
        },
        {
          "name": "Cleanup storage 19382",
          "path": "cpma-1259-dev-20261218-r1/b537c4c2-51a3-40c7-8107-70f61b21a6a1-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-020"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/a4dd5c8d-8dc8-4ed1-97ee-5d48de34760f-attachment.md"
        },
        {
          "name": "Cleanup resource 18888",
          "path": "cpma-1259-dev-20261218-r1/38efea0c-d5da-4a2b-a38a-8115d4ee3ca7-attachment.md"
        },
        {
          "name": "Cleanup resource 18889",
          "path": "cpma-1259-dev-20261218-r1/bee8e76d-e2a4-4d37-a2bc-564cb57ebacd-attachment.md"
        },
        {
          "name": "Cleanup storage 19360",
          "path": "cpma-1259-dev-20261218-r1/86c093e6-8a37-4fea-8bcf-6c204c0687f5-attachment.md"
        },
        {
          "name": "Cleanup storage 19361",
          "path": "cpma-1259-dev-20261218-r1/98977051-db80-4fbb-850c-b8a65f7b0a25-attachment.md"
        },
        {
          "name": "Cleanup storage 19362",
          "path": "cpma-1259-dev-20261218-r1/563fb832-593b-4969-b087-a036175de2f1-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-023"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b09ecccd-ba35-48a2-94ae-a384c350916b-attachment.md"
        },
        {
          "name": "Cleanup resource 18851",
          "path": "cpma-1259-dev-20261218-r1/67d5ca91-9f33-4845-84e5-bdd2cb490124-attachment.md"
        },
        {
          "name": "Cleanup resource 18852",
          "path": "cpma-1259-dev-20261218-r1/f4a02549-5fa0-4458-bd9a-62f79caba2c2-attachment.md"
        },
        {
          "name": "Cleanup storage 19276",
          "path": "cpma-1259-dev-20261218-r1/47b5b07e-87a0-4756-b9a8-07cac64a2ffb-attachment.md"
        },
        {
          "name": "Cleanup storage 19277",
          "path": "cpma-1259-dev-20261218-r1/365c2a72-479c-43c4-aecd-d0353c0c5854-attachment.md"
        },
        {
          "name": "Cleanup storage 19278",
          "path": "cpma-1259-dev-20261218-r1/af284380-1dd7-49f0-9e90-04e1b0ade3ac-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-014"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/39f8fedf-b72d-4868-8aa8-0cd4b69eecb4-attachment.md"
        },
        {
          "name": "Cleanup resource 18896",
          "path": "cpma-1259-dev-20261218-r1/18e9e462-b801-483f-8610-055a838cfd80-attachment.md"
        },
        {
          "name": "Cleanup resource 18897",
          "path": "cpma-1259-dev-20261218-r1/149747da-2460-4802-a3a2-a0889dd63bde-attachment.md"
        },
        {
          "name": "Cleanup storage 19376",
          "path": "cpma-1259-dev-20261218-r1/925e1528-51a7-4810-b287-d2ca650914ad-attachment.md"
        },
        {
          "name": "Cleanup storage 19377",
          "path": "cpma-1259-dev-20261218-r1/b4d4a533-4cfc-47d4-8a1b-fb11b9670f44-attachment.md"
        },
        {
          "name": "Cleanup storage 19378",
          "path": "cpma-1259-dev-20261218-r1/27ae8275-b42b-45ea-9f38-a6acd3722b80-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-010"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/bb29692d-1229-43b7-b61d-5e9ba6b94a76-attachment.md"
        },
        {
          "name": "Cleanup resource 18871",
          "path": "cpma-1259-dev-20261218-r1/e2c48726-ab81-472b-8daa-1de05e0bc271-attachment.md"
        },
        {
          "name": "Cleanup resource 18872",
          "path": "cpma-1259-dev-20261218-r1/a289f139-27a9-4b88-9898-7aeed66e6131-attachment.md"
        },
        {
          "name": "Cleanup storage 19320",
          "path": "cpma-1259-dev-20261218-r1/019763df-ddd8-4841-ae9e-5cacbe6ec1b8-attachment.md"
        },
        {
          "name": "Cleanup storage 19321",
          "path": "cpma-1259-dev-20261218-r1/27ecdfea-fb9d-4c49-8caf-147f3e69ef47-attachment.md"
        },
        {
          "name": "Cleanup storage 19322",
          "path": "cpma-1259-dev-20261218-r1/c5a981fb-0fb4-4d08-8dd8-40f6196cd194-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-005"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/23c67ad2-5b34-4400-8996-28cb7f315ae0-attachment.md"
        },
        {
          "name": "Cleanup resource 18902",
          "path": "cpma-1259-dev-20261218-r1/86ca7135-3f1f-4537-bdde-f1d1f996a9a6-attachment.md"
        },
        {
          "name": "Cleanup resource 18903",
          "path": "cpma-1259-dev-20261218-r1/5f6f74bd-22ea-4e9e-b6ab-f783c3811489-attachment.md"
        },
        {
          "name": "Cleanup storage 19387",
          "path": "cpma-1259-dev-20261218-r1/32da894f-d47a-4345-8598-c1743494f879-attachment.md"
        },
        {
          "name": "Cleanup storage 19388",
          "path": "cpma-1259-dev-20261218-r1/db451e22-c5ff-450f-81b7-d4516373b7c2-attachment.md"
        },
        {
          "name": "Cleanup storage 19389",
          "path": "cpma-1259-dev-20261218-r1/091c4f3c-6e35-4780-89da-dcba52e155e3-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-015"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/8a392a92-cc9d-4455-9c6d-c549a281b566-attachment.md"
        },
        {
          "name": "Cleanup resource 18894",
          "path": "cpma-1259-dev-20261218-r1/e2244064-7201-447a-b180-b84db6bb0c7e-attachment.md"
        },
        {
          "name": "Cleanup resource 18895",
          "path": "cpma-1259-dev-20261218-r1/b8ea28f3-6379-4a36-ae91-86092562b126-attachment.md"
        },
        {
          "name": "Cleanup storage 19372",
          "path": "cpma-1259-dev-20261218-r1/a4640e05-6535-4a21-bc45-9fb75628a5fa-attachment.md"
        },
        {
          "name": "Cleanup storage 19373",
          "path": "cpma-1259-dev-20261218-r1/7c28ca99-b918-4349-9165-bd3de94a7b54-attachment.md"
        },
        {
          "name": "Cleanup storage 19374",
          "path": "cpma-1259-dev-20261218-r1/333295ca-9ce2-45b2-b52a-09ee35a8c427-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-018"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/01f46c70-6379-4b77-b5d4-434bdf2bdc19-attachment.md"
        },
        {
          "name": "Cleanup resource 18825",
          "path": "cpma-1259-dev-20261218-r1/d4c77025-c6b9-40ee-b97b-dd499124171c-attachment.md"
        },
        {
          "name": "Cleanup resource 18826",
          "path": "cpma-1259-dev-20261218-r1/8c217690-6749-4779-80d7-7b22a0041400-attachment.md"
        },
        {
          "name": "Cleanup storage 19224",
          "path": "cpma-1259-dev-20261218-r1/a49fc6d1-fe8e-48d8-8741-8686efc5aaed-attachment.md"
        },
        {
          "name": "Cleanup storage 19225",
          "path": "cpma-1259-dev-20261218-r1/e40db997-6686-43e8-be6a-c625c8354155-attachment.md"
        },
        {
          "name": "Cleanup storage 19226",
          "path": "cpma-1259-dev-20261218-r1/815e3d67-be26-4af5-aaf6-1b7f6804ef3b-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-003"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/7c0760dc-7b2c-4c0b-bbbc-dea19b969de8-attachment.md"
        },
        {
          "name": "Cleanup resource 18819",
          "path": "cpma-1259-dev-20261218-r1/a412b80d-da7f-4178-9fcc-1caf8946c0b7-attachment.md"
        },
        {
          "name": "Cleanup resource 18820",
          "path": "cpma-1259-dev-20261218-r1/1246996c-42bd-4344-a5dd-bf555e581704-attachment.md"
        },
        {
          "name": "Cleanup storage 19212",
          "path": "cpma-1259-dev-20261218-r1/4c80cc6c-1366-4ece-92ce-7922dc02c6cf-attachment.md"
        },
        {
          "name": "Cleanup storage 19213",
          "path": "cpma-1259-dev-20261218-r1/4e98aaac-7882-4720-ac59-37adf25d41a9-attachment.md"
        },
        {
          "name": "Cleanup storage 19214",
          "path": "cpma-1259-dev-20261218-r1/663a716a-7804-43aa-baa2-3e8c792ed4cd-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-008"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/56565b57-f4ae-4708-8777-83f936758842-attachment.md"
        },
        {
          "name": "Cleanup resource 18886",
          "path": "cpma-1259-dev-20261218-r1/17d1b6e3-1425-472e-848a-9aeec0b7e0d9-attachment.md"
        },
        {
          "name": "Cleanup resource 18887",
          "path": "cpma-1259-dev-20261218-r1/3804c6c3-984a-4d30-942a-aeedff57bf49-attachment.md"
        },
        {
          "name": "Cleanup storage 19356",
          "path": "cpma-1259-dev-20261218-r1/1e20056f-5fab-48b5-942c-cdc82b3a5378-attachment.md"
        },
        {
          "name": "Cleanup storage 19357",
          "path": "cpma-1259-dev-20261218-r1/a5c87178-e5f3-438c-b189-84454f948fef-attachment.md"
        },
        {
          "name": "Cleanup storage 19358",
          "path": "cpma-1259-dev-20261218-r1/0dff771a-1379-4ba4-9151-3198d95c172e-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-030"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/11ed5536-bf47-440f-8856-827d0504e5d4-attachment.md"
        },
        {
          "name": "Cleanup resource 18859",
          "path": "cpma-1259-dev-20261218-r1/67950cfa-c03c-45f1-8669-5716ecc7c9b2-attachment.md"
        },
        {
          "name": "Cleanup resource 18860",
          "path": "cpma-1259-dev-20261218-r1/3063815a-0334-407c-be15-4eda2db7f075-attachment.md"
        },
        {
          "name": "Cleanup storage 19295",
          "path": "cpma-1259-dev-20261218-r1/94e75b73-7077-4500-ae5a-460a9bf39244-attachment.md"
        },
        {
          "name": "Cleanup storage 19296",
          "path": "cpma-1259-dev-20261218-r1/352364f9-78b1-41ce-91de-f3b55b1ef77d-attachment.md"
        },
        {
          "name": "Cleanup storage 19297",
          "path": "cpma-1259-dev-20261218-r1/f8075a3e-2636-4ee4-81b2-7f2b984bbe2b-attachment.md"
        },
        {
          "name": "Cleanup storage 19299",
          "path": "cpma-1259-dev-20261218-r1/a81d1ffb-1db7-496b-8774-92baa1bc30c9-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-025"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/60f20f60-1317-40cf-b139-9c7fa36855b6-attachment.md"
        },
        {
          "name": "Cleanup resource 18833",
          "path": "cpma-1259-dev-20261218-r1/1b3dee0b-bbc6-46d6-9789-c8c2f242d087-attachment.md"
        },
        {
          "name": "Cleanup resource 18834",
          "path": "cpma-1259-dev-20261218-r1/713c3214-9cba-4d65-b86d-45c52bc57e54-attachment.md"
        },
        {
          "name": "Cleanup storage 19240",
          "path": "cpma-1259-dev-20261218-r1/5bd451d6-e578-468d-8a55-36e454e8a6b9-attachment.md"
        },
        {
          "name": "Cleanup storage 19241",
          "path": "cpma-1259-dev-20261218-r1/5efbd283-8d60-4e8b-829d-b1f0446a325d-attachment.md"
        },
        {
          "name": "Cleanup storage 19242",
          "path": "cpma-1259-dev-20261218-r1/9721c547-d038-4968-92b8-111c8bccc387-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-016"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/e9eba339-6280-4a66-89b9-74358079bbeb-attachment.md"
        },
        {
          "name": "Cleanup resource 18867",
          "path": "cpma-1259-dev-20261218-r1/8b4efea4-5501-4b55-960f-5de99cc95320-attachment.md"
        },
        {
          "name": "Cleanup resource 18868",
          "path": "cpma-1259-dev-20261218-r1/41e75016-d3c2-49e0-9037-3a86b5352534-attachment.md"
        },
        {
          "name": "Cleanup storage 19312",
          "path": "cpma-1259-dev-20261218-r1/b46d4b93-1339-452d-a668-ec24d526c873-attachment.md"
        },
        {
          "name": "Cleanup storage 19313",
          "path": "cpma-1259-dev-20261218-r1/d45c85fb-44bc-4f35-8a33-8d0b1f94ad3c-attachment.md"
        },
        {
          "name": "Cleanup storage 19314",
          "path": "cpma-1259-dev-20261218-r1/2e2da716-8e96-43c1-b18b-bbe385b7ee0b-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-009"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/3828df72-cbb7-45de-b31b-71bda4671196-attachment.md"
        },
        {
          "name": "Cleanup resource 18809",
          "path": "cpma-1259-dev-20261218-r1/fe2a919e-3953-4d6a-bbfe-c555cca0afdb-attachment.md"
        },
        {
          "name": "Cleanup resource 18810",
          "path": "cpma-1259-dev-20261218-r1/ff41c936-f227-4979-92af-dddcd4a4a114-attachment.md"
        },
        {
          "name": "Cleanup storage 19192",
          "path": "cpma-1259-dev-20261218-r1/0b254c97-a5f8-4d0d-a389-a6fade3d47d2-attachment.md"
        },
        {
          "name": "Cleanup storage 19193",
          "path": "cpma-1259-dev-20261218-r1/22b31af0-e0d9-431a-85d4-f0d051e8f183-attachment.md"
        },
        {
          "name": "Cleanup storage 19194",
          "path": "cpma-1259-dev-20261218-r1/093af767-9461-4a71-9e50-cf491cec99ef-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-010"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c86f8b3c-9d3d-45ed-9d81-3153d7bbbb34-attachment.md"
        },
        {
          "name": "Cleanup resource 18827",
          "path": "cpma-1259-dev-20261218-r1/d91802e9-73b9-423e-95aa-fd71da3ee096-attachment.md"
        },
        {
          "name": "Cleanup resource 18828",
          "path": "cpma-1259-dev-20261218-r1/ff872818-6226-49e3-b582-c5baaca31b7d-attachment.md"
        },
        {
          "name": "Cleanup storage 19228",
          "path": "cpma-1259-dev-20261218-r1/f8a9fb6a-021a-4b07-9d93-4fb0dad33cff-attachment.md"
        },
        {
          "name": "Cleanup storage 19229",
          "path": "cpma-1259-dev-20261218-r1/332da1e0-5ea8-4430-8c9b-886be636da2c-attachment.md"
        },
        {
          "name": "Cleanup storage 19230",
          "path": "cpma-1259-dev-20261218-r1/a3a7cb0b-46a3-4c2d-846a-0da6582ee6df-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-027"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/17c39a78-c924-4a3e-8429-f5fef5647f52-attachment.md"
        },
        {
          "name": "Cleanup resource 18815",
          "path": "cpma-1259-dev-20261218-r1/c1d02c9b-89d1-419e-9039-f12de3314658-attachment.md"
        },
        {
          "name": "Cleanup resource 18816",
          "path": "cpma-1259-dev-20261218-r1/728eae01-e412-40de-981f-4dbd9f720525-attachment.md"
        },
        {
          "name": "Cleanup storage 19204",
          "path": "cpma-1259-dev-20261218-r1/f4f904ce-d54a-472b-8530-08e453b01f7e-attachment.md"
        },
        {
          "name": "Cleanup storage 19205",
          "path": "cpma-1259-dev-20261218-r1/5fcb41f1-6698-4559-8710-1bdc792aaf58-attachment.md"
        },
        {
          "name": "Cleanup storage 19206",
          "path": "cpma-1259-dev-20261218-r1/9a60a66b-a7ca-4005-9c15-a28c3db5007f-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-012"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/3e899a1d-7012-4e66-9b29-e22690fd2c15-attachment.md"
        },
        {
          "name": "Cleanup resource 18892",
          "path": "cpma-1259-dev-20261218-r1/2715177d-75df-46ab-b976-e2981bb1581a-attachment.md"
        },
        {
          "name": "Cleanup resource 18893",
          "path": "cpma-1259-dev-20261218-r1/af8bce3b-c482-4a5e-ab8c-915561470176-attachment.md"
        },
        {
          "name": "Cleanup storage 19368",
          "path": "cpma-1259-dev-20261218-r1/10143809-4746-49eb-b036-af0229b9139d-attachment.md"
        },
        {
          "name": "Cleanup storage 19369",
          "path": "cpma-1259-dev-20261218-r1/a1ba89c5-0f19-4783-89a5-3469b38d0406-attachment.md"
        },
        {
          "name": "Cleanup storage 19370",
          "path": "cpma-1259-dev-20261218-r1/74c03097-75e8-41a6-b48c-9869982d18ae-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-014"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b63e0750-2b94-4f51-a234-5de08cac91cb-attachment.md"
        },
        {
          "name": "Cleanup resource 18857",
          "path": "cpma-1259-dev-20261218-r1/bdb42546-dd6a-45bf-8aee-d16e07aebc92-attachment.md"
        },
        {
          "name": "Cleanup resource 18858",
          "path": "cpma-1259-dev-20261218-r1/946ff175-543c-44be-ac0f-5ca1e308269e-attachment.md"
        },
        {
          "name": "Cleanup storage 19288",
          "path": "cpma-1259-dev-20261218-r1/166bc0e0-3a91-49e7-964f-0732bfb1ad3f-attachment.md"
        },
        {
          "name": "Cleanup storage 19289",
          "path": "cpma-1259-dev-20261218-r1/dfba3d80-218d-489e-b1d0-c8da75696a1e-attachment.md"
        },
        {
          "name": "Cleanup storage 19290",
          "path": "cpma-1259-dev-20261218-r1/47a40bfc-6904-49d0-852d-7880c1bb2ae7-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-001"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/92bfc925-47e6-44c8-b50b-5e58b0d4d319-attachment.md"
        },
        {
          "name": "Cleanup resource 18873",
          "path": "cpma-1259-dev-20261218-r1/384afd85-8590-44da-a34c-8557c0e854c8-attachment.md"
        },
        {
          "name": "Cleanup resource 18874",
          "path": "cpma-1259-dev-20261218-r1/32789eb0-6b8c-42cb-a0ac-f4449d50046f-attachment.md"
        },
        {
          "name": "Cleanup storage 19324",
          "path": "cpma-1259-dev-20261218-r1/ab5704c2-2972-430e-bb28-f62456fca492-attachment.md"
        },
        {
          "name": "Cleanup storage 19325",
          "path": "cpma-1259-dev-20261218-r1/7e1bec84-c3a5-4d8c-8808-316dccbe937f-attachment.md"
        },
        {
          "name": "Cleanup storage 19326",
          "path": "cpma-1259-dev-20261218-r1/1911a2e9-aaf5-4df1-be79-5883a4818e4e-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-004"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/b9ed0524-ef00-403f-b734-0a7115c9e863-attachment.md"
        },
        {
          "name": "Cleanup resource 18821",
          "path": "cpma-1259-dev-20261218-r1/0e5a4f5a-4baa-41f3-9d25-f1a0c383aeeb-attachment.md"
        },
        {
          "name": "Cleanup resource 18822",
          "path": "cpma-1259-dev-20261218-r1/8f3c17c1-73ae-48ed-8150-57a588ec9421-attachment.md"
        },
        {
          "name": "Cleanup storage 19216",
          "path": "cpma-1259-dev-20261218-r1/47fcf176-37ae-487e-96c0-3a14dd17e935-attachment.md"
        },
        {
          "name": "Cleanup storage 19217",
          "path": "cpma-1259-dev-20261218-r1/7cdc0d55-80a1-41d4-af9c-0b25773bd7fd-attachment.md"
        },
        {
          "name": "Cleanup storage 19218",
          "path": "cpma-1259-dev-20261218-r1/b3f19b95-ba35-416b-99dc-322814410f5f-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-004"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/2d325ce2-da61-4f75-bb89-29bef52c9b4e-attachment.md"
        },
        {
          "name": "Cleanup resource 18878",
          "path": "cpma-1259-dev-20261218-r1/882e248c-91b0-44ff-9c3f-6b98b936eec7-attachment.md"
        },
        {
          "name": "Cleanup resource 18879",
          "path": "cpma-1259-dev-20261218-r1/a8d77f75-1c29-4ace-905d-a621fc8b8155-attachment.md"
        },
        {
          "name": "Cleanup storage 19338",
          "path": "cpma-1259-dev-20261218-r1/fef85605-e08a-4d44-88b9-8f915bb9b5e1-attachment.md"
        },
        {
          "name": "Cleanup storage 19339",
          "path": "cpma-1259-dev-20261218-r1/b53a20e3-561e-4270-9e78-09ce77f60740-attachment.md"
        },
        {
          "name": "Cleanup storage 19340",
          "path": "cpma-1259-dev-20261218-r1/2d171abb-5b71-4e57-a4f1-8d8ff16527fa-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-001"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/6588af6b-6df1-466a-92dc-862108cfb695-attachment.md"
        },
        {
          "name": "Cleanup resource 18829",
          "path": "cpma-1259-dev-20261218-r1/43649708-6d50-4f1c-88a6-fdaf05e3e6bc-attachment.md"
        },
        {
          "name": "Cleanup resource 18830",
          "path": "cpma-1259-dev-20261218-r1/3d2f9003-a405-4bae-abb8-2f6babe4d32e-attachment.md"
        },
        {
          "name": "Cleanup storage 19232",
          "path": "cpma-1259-dev-20261218-r1/4f424a74-fbbf-439f-981c-a4e19521f016-attachment.md"
        },
        {
          "name": "Cleanup storage 19233",
          "path": "cpma-1259-dev-20261218-r1/89add4fd-1eda-4d95-a325-e01beb885a72-attachment.md"
        },
        {
          "name": "Cleanup storage 19234",
          "path": "cpma-1259-dev-20261218-r1/e3b47ff7-3bfc-4c07-bdd7-75424d4284e7-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-008"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/4ce9bf80-7eca-4c8f-be0a-a9d50fe6ad6b-attachment.md"
        },
        {
          "name": "Cleanup actor 04266c75-15a2-45f7-94a8-5c739615a08b",
          "path": "cpma-1259-dev-20261218-r1/c518b8f3-aa62-44e4-a219-49655ce61505-attachment.md"
        },
        {
          "name": "Cleanup resource 18805",
          "path": "cpma-1259-dev-20261218-r1/000ceb3c-2da4-44ae-b941-ac7bc1921711-attachment.md"
        },
        {
          "name": "Cleanup resource 18806",
          "path": "cpma-1259-dev-20261218-r1/844e28de-a3bc-4fb8-bf8b-ee1a3ef22b9e-attachment.md"
        },
        {
          "name": "Cleanup storage 19184",
          "path": "cpma-1259-dev-20261218-r1/7e96d829-87d1-4eff-9f6d-f196df8de2bf-attachment.md"
        },
        {
          "name": "Cleanup storage 19185",
          "path": "cpma-1259-dev-20261218-r1/aa609119-50c6-4d83-bd56-bb0455eb8682-attachment.md"
        },
        {
          "name": "Cleanup storage 19186",
          "path": "cpma-1259-dev-20261218-r1/4edb3d2d-0e15-4b94-9606-0d841ba2d62f-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-020"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/18ba412c-9a3d-40be-9f27-817d454cf1d9-attachment.md"
        },
        {
          "name": "Cleanup resource 18811",
          "path": "cpma-1259-dev-20261218-r1/96572377-1487-4bc3-914b-72bc06c5993e-attachment.md"
        },
        {
          "name": "Cleanup resource 18812",
          "path": "cpma-1259-dev-20261218-r1/22001c48-e82e-4509-aaa0-c9acf567a4ea-attachment.md"
        },
        {
          "name": "Cleanup storage 19196",
          "path": "cpma-1259-dev-20261218-r1/2949153d-8806-470e-925d-6764217dbb6c-attachment.md"
        },
        {
          "name": "Cleanup storage 19197",
          "path": "cpma-1259-dev-20261218-r1/84bb8819-c87e-469e-8b58-19df11cd6404-attachment.md"
        },
        {
          "name": "Cleanup storage 19198",
          "path": "cpma-1259-dev-20261218-r1/7c5b1382-c62e-4585-93b2-1cae94644aa2-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-019"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/d2e87460-021d-4ac8-b893-b65775f404f8-attachment.md"
        },
        {
          "name": "Cleanup resource 18849",
          "path": "cpma-1259-dev-20261218-r1/20f4d1ca-2476-4ad7-8759-8981e0b91d60-attachment.md"
        },
        {
          "name": "Cleanup resource 18850",
          "path": "cpma-1259-dev-20261218-r1/902c7fe1-3174-4971-965f-aa36f427b5ce-attachment.md"
        },
        {
          "name": "Cleanup storage 19272",
          "path": "cpma-1259-dev-20261218-r1/f67e5d42-eb10-4d5c-9507-1d1ccdfbfaa7-attachment.md"
        },
        {
          "name": "Cleanup storage 19273",
          "path": "cpma-1259-dev-20261218-r1/cebad401-19f0-463c-988d-abc8b5853cec-attachment.md"
        },
        {
          "name": "Cleanup storage 19274",
          "path": "cpma-1259-dev-20261218-r1/29dab298-720a-4a0e-9d7e-41629eae6df2-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-021"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/5fc9233f-2c14-438e-948b-8a7e01047780-attachment.md"
        },
        {
          "name": "Cleanup resource 18843",
          "path": "cpma-1259-dev-20261218-r1/4e85fc45-cd1e-4f95-81a5-7529a9d1bc71-attachment.md"
        },
        {
          "name": "Cleanup resource 18844",
          "path": "cpma-1259-dev-20261218-r1/8503a5c3-f9d4-445f-aef9-9f1d2c5da570-attachment.md"
        },
        {
          "name": "Cleanup storage 19260",
          "path": "cpma-1259-dev-20261218-r1/61a4ee42-cf8c-4183-a3f5-22c763c54065-attachment.md"
        },
        {
          "name": "Cleanup storage 19261",
          "path": "cpma-1259-dev-20261218-r1/8addf727-152b-40c4-b1e1-25755c30887e-attachment.md"
        },
        {
          "name": "Cleanup storage 19262",
          "path": "cpma-1259-dev-20261218-r1/a431b657-32bd-4b0a-b936-878484c0de04-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-028"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/c4f802ce-8f71-4b00-8295-1dab3be25995-attachment.md"
        },
        {
          "name": "Cleanup actor 9477d0cd-d0f7-4d7f-8944-ea9d490aef70",
          "path": "cpma-1259-dev-20261218-r1/cce6b9e7-4815-4fb0-9230-f220ff447d7a-attachment.md"
        },
        {
          "name": "Cleanup resource 18845",
          "path": "cpma-1259-dev-20261218-r1/2c68c639-9c1d-4253-b1da-5488e23ee98b-attachment.md"
        },
        {
          "name": "Cleanup resource 18846",
          "path": "cpma-1259-dev-20261218-r1/a805d787-3be6-46df-801a-5e1634ceab06-attachment.md"
        },
        {
          "name": "Cleanup storage 19264",
          "path": "cpma-1259-dev-20261218-r1/b2e900f2-a84d-40c8-9fd0-13c6dcd37f91-attachment.md"
        },
        {
          "name": "Cleanup storage 19265",
          "path": "cpma-1259-dev-20261218-r1/7d2d1d89-877d-4b20-8f06-379d16013e39-attachment.md"
        },
        {
          "name": "Cleanup storage 19266",
          "path": "cpma-1259-dev-20261218-r1/6b7c2c75-183d-450e-93b5-c34e1a4e4621-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-017"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/03321a0f-4363-4eaf-aedd-76aa3297bfc9-attachment.md"
        },
        {
          "name": "Cleanup resource 18875",
          "path": "cpma-1259-dev-20261218-r1/fada489d-a46f-4b1d-83c4-ab5f715bc761-attachment.md"
        },
        {
          "name": "Cleanup resource 18876",
          "path": "cpma-1259-dev-20261218-r1/356897cf-4edc-42b1-92e0-c50751508db2-attachment.md"
        },
        {
          "name": "Cleanup storage 19331",
          "path": "cpma-1259-dev-20261218-r1/0885cb9b-4069-4425-87c9-b7bc60db41b7-attachment.md"
        },
        {
          "name": "Cleanup storage 19332",
          "path": "cpma-1259-dev-20261218-r1/598e6318-d599-4716-8ad6-097476360e72-attachment.md"
        },
        {
          "name": "Cleanup storage 19333",
          "path": "cpma-1259-dev-20261218-r1/0c07bc49-3f39-4792-9834-a46e168fe2e7-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-017"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/0dfba8fb-17dd-4a67-995c-f224bae61f39-attachment.md"
        },
        {
          "name": "Cleanup resource 18841",
          "path": "cpma-1259-dev-20261218-r1/ffd4bc4b-cb46-4352-87f1-1a2d4a2ac29a-attachment.md"
        },
        {
          "name": "Cleanup resource 18842",
          "path": "cpma-1259-dev-20261218-r1/0d1c4a76-4369-419c-8c8d-6dfb62bb7d0a-attachment.md"
        },
        {
          "name": "Cleanup storage 19256",
          "path": "cpma-1259-dev-20261218-r1/b904ecec-bdd8-48d1-b820-99cfb65dea42-attachment.md"
        },
        {
          "name": "Cleanup storage 19257",
          "path": "cpma-1259-dev-20261218-r1/27a6186a-5403-4ed1-b6a9-7d42daa5a39e-attachment.md"
        },
        {
          "name": "Cleanup storage 19258",
          "path": "cpma-1259-dev-20261218-r1/21d3e51a-6c8d-49a3-a2e6-4c9ada4c1aa0-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-UI-003"
      ],
      "method": "cleanupFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/69b83487-11d9-49cc-adc5-47605c3a6b92-attachment.md"
        },
        {
          "name": "Cleanup resource 18906",
          "path": "cpma-1259-dev-20261218-r1/e4ad224a-51a4-4e6b-a209-cd11e3bee640-attachment.md"
        },
        {
          "name": "Cleanup resource 18907",
          "path": "cpma-1259-dev-20261218-r1/67876be9-b10d-4d10-a99d-ffc288616ede-attachment.md"
        },
        {
          "name": "Cleanup storage 19395",
          "path": "cpma-1259-dev-20261218-r1/2d410b1e-2ea2-45f9-95d3-3f463acff31b-attachment.md"
        },
        {
          "name": "Cleanup storage 19396",
          "path": "cpma-1259-dev-20261218-r1/e97fcc53-b6a8-4530-be5d-f59b0077ac16-attachment.md"
        },
        {
          "name": "Cleanup storage 19397",
          "path": "cpma-1259-dev-20261218-r1/ffff0e34-ccb7-47cd-8eb0-6f1fc0df8b25-attachment.md"
        }
      ]
    },
    {
      "testCaseIds": [
        "TC-SIF-API-007"
      ],
      "method": "cleanupInvoiceFlow",
      "status": "passed",
      "error": null,
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "path": "cpma-1259-dev-20261218-r1/f18521ab-24e8-4744-a6f1-20f507607227-attachment.md"
        },
        {
          "name": "Cleanup resource 18855",
          "path": "cpma-1259-dev-20261218-r1/bf6de071-39ce-4ef0-b2e9-4995e4d14650-attachment.md"
        },
        {
          "name": "Cleanup resource 18856",
          "path": "cpma-1259-dev-20261218-r1/9c0e3535-7dcf-42b3-a913-7b7a0a49d558-attachment.md"
        },
        {
          "name": "Cleanup storage 19284",
          "path": "cpma-1259-dev-20261218-r1/12fccd2d-1775-4c1b-937e-0f6c69c3ec8b-attachment.md"
        },
        {
          "name": "Cleanup storage 19285",
          "path": "cpma-1259-dev-20261218-r1/be8f6150-9642-4e64-a69d-bfe7b876a309-attachment.md"
        },
        {
          "name": "Cleanup storage 19286",
          "path": "cpma-1259-dev-20261218-r1/8210abfb-92cf-4e3c-991e-63487f15c5d0-attachment.md"
        }
      ]
    }
  ]
}
```

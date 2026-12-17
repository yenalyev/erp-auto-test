# Full suite cleanup readback

```json
{
  "tests": 47,
  "fixtures": 47,
  "verified": true,
  "details": [
    {
      "tests": [
        "[TC-SIF-API-014] serialSelectsOnlyTheRequestedPreviouslyReceivedUnit"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17319; errors=0"
        },
        {
          "name": "Cleanup resource 18415",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18416",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17316",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17317",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17318",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-013] concurrentDuplicateCreationHasOnePersistedInvoice"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[189]; service=17206; errors=0"
        },
        {
          "name": "Cleanup resource 18364",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18365",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17203",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17204",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17205",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-004] duplicateFromReceiptIgnoresDateAndPreservesExistingInvoice"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[198]; service=17239; errors=0"
        },
        {
          "name": "Cleanup resource 18377",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18378",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17236",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17237",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17238",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-008] anonymousCannotReadAndLocationOwnerCannotReadUnrelatedReceipt"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[183]; service=17182; errors=0"
        },
        {
          "name": "Cleanup actor 6482b515-d375-49d0-a29a-97bade7fc174",
          "value": "enabled=false"
        },
        {
          "name": "Cleanup resource 18354",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18355",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17179",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17180",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17181",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-028] newModelNameCannotBypassInvoicePermissions"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[212]; service=17295; errors=0"
        },
        {
          "name": "Cleanup actor 10ffcc9c-369d-4013-b439-2f8a608a02ec",
          "value": "enabled=false"
        },
        {
          "name": "Cleanup resource 18403",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18404",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17292",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17293",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17294",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-006] receiptAndInvoiceCloseIndependently"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[218]; service=17311; errors=0"
        },
        {
          "name": "Cleanup resource 18411",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18412",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17308",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17309",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17310",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-007] registryShowsAllStatusesAttentionAndOpenActionForEveryOwnedRow"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[239, 240, 241, 242]; service=17391; errors=0"
        },
        {
          "name": "Cleanup resource 18451",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18452",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17388",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17389",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17390",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-018] editingDocumentFieldsPreservesMatchedReceiptAndSibling"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[200, 201]; service=17255; errors=0"
        },
        {
          "name": "Cleanup resource 18381",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18383",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17249",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17251",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17253",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-025] invalidNewModelRequestsAreAtomic"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[205]; service=17271; errors=0"
        },
        {
          "name": "Cleanup resource 18391",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18392",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17268",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17269",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17270",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-021] manualSumWithoutPriceSurvivesCreateAndFullEdit"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[210, 211]; service=17291; errors=0"
        },
        {
          "name": "Cleanup resource 18401",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18402",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17288",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17289",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17290",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-011] blankOptionalDocumentFieldsCanBeSavedThroughUi"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[222]; service=17331; errors=0"
        },
        {
          "name": "Cleanup resource 18421",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18422",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17328",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17329",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17330",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-011] kitUsesReceivedTemplateVersionAndClosesAfterLatePart"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[207]; service=17279; errors=0"
        },
        {
          "name": "Cleanup resource 18395",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18396",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17276",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17277",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17278",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-010] equipmentSerialAndAccountingNamePersistWithInvoice"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17259; errors=0"
        },
        {
          "name": "Cleanup resource 18385",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18386",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17256",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17257",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17258",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-012] kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17283; errors=0"
        },
        {
          "name": "Cleanup resource 18397",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18398",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17280",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17281",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17282",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-009] manualSumCanBeEnteredAndSurvivesSaveAndReopen"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[233]; service=17371; errors=0"
        },
        {
          "name": "Cleanup resource 18441",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18442",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17368",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17369",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17370",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-029] identifyCreatesNewModelWithoutChangingControlInvoice"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[203, 204]; service=17267; errors=0"
        },
        {
          "name": "Cleanup resource 18389",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18390",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17264",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17265",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17266",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-024] newModelPersistsAndExistingNameIsReused"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[213, 214]; service=17299; errors=0"
        },
        {
          "name": "Cleanup resource 18405",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18406",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17296",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17297",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17298",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-006] controlEntryBlocksAnyDateDuplicateAndReturnsFromPreview"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[225]; service=17339; errors=0"
        },
        {
          "name": "Cleanup resource 18425",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18426",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17336",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17337",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17338",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-002] invoiceFromReceiptClosesBothImmediately"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[206]; service=17275; errors=0"
        },
        {
          "name": "Cleanup resource 18393",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18394",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17272",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17273",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17274",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-008] kitCompositionPopupReturnsAndLatePartClosesInvoice"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17367; errors=0"
        },
        {
          "name": "Cleanup resource 18439",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18440",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17364",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17365",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17366",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-012] manualSumWithoutPricePersistsAcrossUiCreateAndEdit"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[234]; service=17375; errors=0"
        },
        {
          "name": "Cleanup resource 18443",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18444",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17372",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17373",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17374",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[187, 188]; service=17202; errors=0"
        },
        {
          "name": "Cleanup resource 18362",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18363",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17199",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17200",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17201",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-013] automaticSumRecalculatesThroughUiAndAfterReopen"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[221]; service=17327; errors=0"
        },
        {
          "name": "Cleanup resource 18419",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18420",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17324",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17325",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17326",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-016] documentFieldsAndDecimalPricePersistWithoutChangingCatalogue"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[196]; service=17228; errors=0"
        },
        {
          "name": "Cleanup resource 18372",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18373",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17225",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17226",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17227",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-003] draftIsReadBackAndCoversReceiptsOnDifferentDays"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[197]; service=17235; errors=0"
        },
        {
          "name": "Cleanup resource 18374",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18376",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17229",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17230",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17232",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-022] automaticSumUpdatesUntilManualOverrideIsSaved"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[184]; service=17194; errors=0"
        },
        {
          "name": "Cleanup resource 18358",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18359",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17191",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17192",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17193",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-001] goodsAndInvoiceAreSavedTogether"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[202]; service=17263; errors=0"
        },
        {
          "name": "Cleanup resource 18387",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18388",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17260",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17261",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17262",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-017] manualSumIsPersistedInsteadOfRecalculated"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[208, 209]; service=17287; errors=0"
        },
        {
          "name": "Cleanup resource 18399",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18400",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17284",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17285",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17286",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-015] newModelCanBeCreatedAndReopenedThroughInvoiceUi"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[235]; service=17379; errors=0"
        },
        {
          "name": "Cleanup resource 18445",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18446",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17376",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17377",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17378",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-015] ambiguousEquipmentRequiresUserConfirmationBeforeMatching"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17178; errors=0"
        },
        {
          "name": "Cleanup resource 18352",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18353",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17175",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17176",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17177",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-016] cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[223, 224]; service=17335; errors=0"
        },
        {
          "name": "Cleanup resource 18423",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18424",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17332",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17333",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17334",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-003] reopenedCardSupportsAddingAndRemovingPositions"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[243]; service=17395; errors=0"
        },
        {
          "name": "Cleanup resource 18453",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18454",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17392",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17393",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17394",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-019] optionalDocumentFieldsAndZeroPriceRemainValid"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[215]; service=17303; errors=0"
        },
        {
          "name": "Cleanup resource 18407",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18408",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17300",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17301",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17302",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-002] excelPreviewAndReceiveSaveInvoiceTogether"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[230]; service=17359; errors=0"
        },
        {
          "name": "Cleanup resource 18435",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18436",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17356",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17357",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17358",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-023] positionsManualSumWithoutPricePreservesCoverageAndSibling"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[216, 217]; service=17307; errors=0"
        },
        {
          "name": "Cleanup resource 18409",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18410",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17304",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17305",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17306",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-027] concurrentNewModelNamesRemainUniqueAndIsolated"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[191, 192, 193, 194, 195]; service=17221; errors=0"
        },
        {
          "name": "Cleanup resource 18367",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18368",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17216",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17217",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17218",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-017] editNewModelThroughInvoiceUi"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[229]; service=17351; errors=0"
        },
        {
          "name": "Cleanup resource 18431",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18432",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17348",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17349",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17350",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-026] editCreatesNewModelWithoutChangingSiblings"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[199]; service=17243; errors=0"
        },
        {
          "name": "Cleanup resource 18379",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18380",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17240",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17241",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17242",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-007] reopenedPositionsReleaseOnlyDeletedLineAndRecordHistory"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[219]; service=17315; errors=0"
        },
        {
          "name": "Cleanup resource 18413",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18414",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17312",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17313",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17314",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-018] identifyNewModelThroughInvoiceUi"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[231, 232]; service=17363; errors=0"
        },
        {
          "name": "Cleanup resource 18437",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18438",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17360",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17361",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17362",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-004] equipmentExcelShowsSerialsAndAccountingNamesBeforeConfirmation"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[]; service=17355; errors=0"
        },
        {
          "name": "Cleanup resource 18433",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18434",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17352",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17353",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17354",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-014] positionsDialogSavesManualSumWithoutPrice"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[236, 237]; service=17383; errors=0"
        },
        {
          "name": "Cleanup resource 18447",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18448",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17380",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17381",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17382",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-009] concurrentConflictingAndCompatibleMatchesPreserveReceiptCapacity"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[185, 186]; service=17198; errors=0"
        },
        {
          "name": "Cleanup resource 18360",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18361",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17195",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17196",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17197",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-010] documentFieldsRenderAndCanBeEditedThroughPositionsDialog"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[226, 227]; service=17343; errors=0"
        },
        {
          "name": "Cleanup resource 18427",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18428",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17340",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17341",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17342",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-001] draftCreatedThroughUiReopensFromRegistry"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[228]; service=17347; errors=0"
        },
        {
          "name": "Cleanup resource 18429",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18430",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17344",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17345",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17346",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-UI-005] receivingFromInvoicePrefillsOnlyOutstandingQuantity"
      ],
      "fixture": "cleanupFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[238]; service=17387; errors=0"
        },
        {
          "name": "Cleanup resource 18449",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18450",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17384",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17385",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17386",
          "value": "active=false"
        }
      ]
    },
    {
      "tests": [
        "[TC-SIF-API-005] unknownNameSurvivesIdentificationAndUnlinkRestoresAvailability"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[220]; service=17323; errors=0"
        },
        {
          "name": "Cleanup resource 18417",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18418",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17320",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17321",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17322",
          "value": "active=false"
        }
      ]
    }
  ]
}
```

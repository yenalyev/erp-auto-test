# Cleanup readback

```json
{
  "tests": 10,
  "cleanupFixtures": 10,
  "verified": true,
  "details": [
    {
      "tests": [
        "[TC-SIF-API-027] concurrentNewModelNamesRemainUniqueAndIsolated"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[160, 161, 162, 164, 163]; service=17112; errors=0"
        },
        {
          "name": "Cleanup resource 18311",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18312",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17109",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17110",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17111",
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
          "value": "invoices=[174]; service=17140; errors=0"
        },
        {
          "name": "Cleanup resource 18325",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18326",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17137",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17138",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17139",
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
          "value": "invoices=[169]; service=17128; errors=0"
        },
        {
          "name": "Cleanup actor dfb46838-1f09-4211-8988-0f0227bb897b",
          "value": "enabled=false"
        },
        {
          "name": "Cleanup resource 18319",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18320",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17125",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17126",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17127",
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
          "value": "invoices=[170, 171]; service=17132; errors=0"
        },
        {
          "name": "Cleanup resource 18321",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18322",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17129",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17130",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17131",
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
          "value": "invoices=[165]; service=17116; errors=0"
        },
        {
          "name": "Cleanup resource 18313",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18314",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17113",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17114",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17115",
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
          "value": "invoices=[172, 173]; service=17136; errors=0"
        },
        {
          "name": "Cleanup resource 18323",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18324",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17133",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17134",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17135",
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
          "value": "invoices=[166, 167]; service=17120; errors=0"
        },
        {
          "name": "Cleanup resource 18315",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18316",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17117",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17118",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17119",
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
          "value": "invoices=[175, 176]; service=17144; errors=0"
        },
        {
          "name": "Cleanup resource 18327",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18328",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17141",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17142",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17143",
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
          "value": "invoices=[177]; service=17148; errors=0"
        },
        {
          "name": "Cleanup resource 18329",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18330",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17145",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17146",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17147",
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
          "value": "invoices=[168]; service=17124; errors=0"
        },
        {
          "name": "Cleanup resource 18317",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18318",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17121",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17122",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17123",
          "value": "active=false"
        }
      ]
    }
  ]
}
```

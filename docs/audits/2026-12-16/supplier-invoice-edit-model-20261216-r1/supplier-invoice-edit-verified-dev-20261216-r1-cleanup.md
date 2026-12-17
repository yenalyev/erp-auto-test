# Cleanup readback

```json
{
  "tests": 3,
  "cleanupFixtures": 3,
  "verified": true,
  "details": [
    {
      "tests": [
        "[TC-SIF-API-020] concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices"
      ],
      "fixture": "cleanupInvoiceFlow",
      "status": "passed",
      "evidence": [
        {
          "name": "Supplier flow cleanup",
          "value": "invoices=[178, 179]; service=17152; errors=0"
        },
        {
          "name": "Cleanup resource 18331",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18332",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17149",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17150",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17151",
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
          "value": "invoices=[180, 181]; service=17156; errors=0"
        },
        {
          "name": "Cleanup resource 18333",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18334",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17153",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17154",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17155",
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
          "value": "invoices=[182]; service=17160; errors=0"
        },
        {
          "name": "Cleanup resource 18335",
          "value": "active=false"
        },
        {
          "name": "Cleanup resource 18336",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17157",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17158",
          "value": "active=false"
        },
        {
          "name": "Cleanup storage 17159",
          "value": "active=false"
        }
      ]
    }
  ]
}
```

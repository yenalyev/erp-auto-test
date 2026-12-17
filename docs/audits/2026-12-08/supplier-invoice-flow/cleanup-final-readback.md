# Cleanup final readback

Після відновлення cleanup активних залишків і локацій немає. Надходження попереднього прогону залишено як історичний запис: видалення блокується подальшими inventory-операціями; накладну скасовано, зв’язки звільнено.

```json
{
  "cancelledInvoice" : {
    "id" : 31,
    "supplier" : {
      "id" : 15618,
      "name" : "invoice-import-control-loc_1796718554374_T1"
    },
    "number" : "IPe9b802caaf10",
    "documentDate" : "2026-11-05",
    "status" : "CANCELLED",
    "comment" : null,
    "services" : [ {
      "id" : 14895,
      "name" : "Служба зв'язку"
    } ],
    "lines" : [ {
      "id" : 32,
      "position" : 0,
      "kind" : "RESOURCE",
      "resourceId" : 17678,
      "equipmentModelId" : null,
      "itemName" : "IPe9b802caaf10 Alpha",
      "unit" : "шт",
      "accResourceId" : "IPe9b802caaf10 Alpha extra",
      "amount" : 1234.5,
      "unitPrice" : 2.5,
      "matched" : 0,
      "matches" : [ ],
      "units" : [ ]
    } ],
    "files" : [ ],
    "declared" : 1234.5,
    "matched" : 0,
    "unit" : "шт",
    "awaitingGoods" : false,
    "closedAt" : null,
    "closedBy" : null,
    "cancelledAt" : "2026-12-08T08:34:53.685532Z",
    "cancelledBy" : "vector",
    "createdAt" : "2026-12-08T08:29:28.901244Z",
    "createdBy" : "vector",
    "version" : 5,
    "operations" : [ ],
    "closeBlockedBy" : "FORBIDDEN",
    "reopened" : true,
    "sourceReceipt" : {
      "relocationId" : 32379,
      "date" : "2026-11-05",
      "documentStatus" : "OPTIONAL"
    },
    "review" : {
      "ready" : false,
      "attention" : [ ],
      "incompleteKits" : [ ]
    }
  },
  "retainedReceiptHistory" : {
    "relocationId" : 32379,
    "supplier" : {
      "id" : 15618,
      "name" : "invoice-import-control-loc_1796718554374_T1"
    },
    "recipient" : {
      "id" : 15617,
      "name" : "invoice-import-recipient-loc_1796718554045_T1"
    },
    "date" : "2026-11-05",
    "invoiceNumber" : "IPe9b802caaf10",
    "summary" : {
      "status" : "OPTIONAL",
      "docsRequired" : false,
      "covered" : 0,
      "received" : 1234.5,
      "links" : [ ]
    },
    "lines" : [ {
      "kind" : "RESOURCE",
      "batchId" : "1e8854fb-8b74-4c67-bd0c-d8234029f1e2",
      "batchName" : "05.11.2026-17678-1",
      "equipmentId" : null,
      "inventoryNumber" : null,
      "resourceId" : 17678,
      "equipmentModelId" : null,
      "itemName" : "IPe9b802caaf10 Alpha",
      "unit" : "шт",
      "received" : 1234.5,
      "covered" : 0,
      "links" : [ ],
      "serialNumber" : null,
      "accResourceId" : "IPe9b802caaf10-A",
      "kit" : null
    } ],
    "openInvoices" : [ ]
  },
  "resource17678" : {
    "accountingReconciliations" : [ ],
    "active" : false,
    "assetCategory" : "REGULAR",
    "category" : {
      "id" : 1,
      "name" : "Ресурс"
    },
    "id" : 17678,
    "imagePath" : null,
    "name" : "IPe9b802caaf10 Alpha",
    "nonSeries" : false,
    "notes" : null,
    "properties" : [ ],
    "resourceFaitaAlias" : null,
    "unit" : {
      "id" : 1,
      "name" : "штуки",
      "shortName" : "шт",
      "active" : true
    },
    "updatedAt" : "2026-12-08T08:37:41.396312Z"
  },
  "parent" : {
    "id" : 15616,
    "name" : "invoice-import-parent-loc_1796718553756_T1",
    "alias" : null,
    "items" : [ ],
    "parent" : null,
    "kind" : "LOCATION",
    "features" : [ "RELOCATIONS" ],
    "milUnitType" : null,
    "milUnitNumber" : null,
    "milInfo" : {
      "id" : 15616,
      "name" : "invoice-import-parent-loc_1796718553756_T1",
      "milUnitType" : null,
      "korpus" : null,
      "bryhada" : null,
      "polk" : null,
      "batalion" : null,
      "rota" : null,
      "vzvod" : null,
      "hrupa" : null
    },
    "relation" : "INTERNAL",
    "active" : false,
    "identifierNumber" : null,
    "accessMode" : "FULL_ACCESS",
    "nameForInvoices" : null,
    "docsTracking" : false,
    "docsTrackingFrom" : null,
    "docsWriteOffUncovered" : false,
    "updatedAt" : "2026-12-08T08:37:43.976521Z",
    "updatedBy" : "vector"
  },
  "recipient" : {
    "id" : 15617,
    "name" : "invoice-import-recipient-loc_1796718554045_T1",
    "alias" : null,
    "items" : [ {
      "id" : 22947,
      "resource" : {
        "accountingReconciliations" : null,
        "active" : false,
        "assetCategory" : "REGULAR",
        "category" : {
          "id" : 1,
          "name" : "Ресурс"
        },
        "id" : 17678,
        "imagePath" : null,
        "name" : "IPe9b802caaf10 Alpha",
        "nonSeries" : false,
        "notes" : null,
        "properties" : [ ],
        "resourceFaitaAlias" : null,
        "unit" : {
          "id" : 1,
          "name" : "штуки",
          "shortName" : "шт",
          "active" : true
        },
        "updatedAt" : "2026-12-08T08:37:41.396312Z"
      },
      "amount" : 0.0,
      "bookedAmount" : null,
      "weight" : 0,
      "alertLimit" : null,
      "version" : 4
    } ],
    "parent" : {
      "id" : 15616,
      "name" : "invoice-import-parent-loc_1796718553756_T1"
    },
    "kind" : "LOCATION",
    "features" : [ "EQUIPMENT", "RELOCATIONS" ],
    "milUnitType" : null,
    "milUnitNumber" : null,
    "milInfo" : {
      "id" : 15617,
      "name" : "invoice-import-recipient-loc_1796718554045_T1",
      "milUnitType" : null,
      "korpus" : null,
      "bryhada" : null,
      "polk" : null,
      "batalion" : null,
      "rota" : null,
      "vzvod" : null,
      "hrupa" : null
    },
    "relation" : "INTERNAL",
    "active" : false,
    "identifierNumber" : null,
    "accessMode" : "FULL_ACCESS",
    "nameForInvoices" : null,
    "docsTracking" : false,
    "docsTrackingFrom" : null,
    "docsWriteOffUncovered" : false,
    "updatedAt" : "2026-12-08T08:37:42.272501Z",
    "updatedBy" : "vector"
  },
  "supplier" : {
    "id" : 15618,
    "name" : "invoice-import-control-loc_1796718554374_T1",
    "alias" : null,
    "items" : [ ],
    "parent" : {
      "id" : 15616,
      "name" : "invoice-import-parent-loc_1796718553756_T1"
    },
    "kind" : "LOCATION",
    "features" : [ "EQUIPMENT", "RELOCATIONS" ],
    "milUnitType" : null,
    "milUnitNumber" : null,
    "milInfo" : {
      "id" : 15618,
      "name" : "invoice-import-control-loc_1796718554374_T1",
      "milUnitType" : null,
      "korpus" : null,
      "bryhada" : null,
      "polk" : null,
      "batalion" : null,
      "rota" : null,
      "vzvod" : null,
      "hrupa" : null
    },
    "relation" : "EXTERNAL",
    "active" : false,
    "identifierNumber" : null,
    "accessMode" : "FULL_ACCESS",
    "nameForInvoices" : null,
    "docsTracking" : false,
    "docsTrackingFrom" : null,
    "docsWriteOffUncovered" : false,
    "updatedAt" : "2026-12-08T08:37:43.135039Z",
    "updatedBy" : "vector"
  },
  "finalInventory" : [ {
    "id" : 22947,
    "resource" : {
      "id" : 17678,
      "name" : "IPe9b802caaf10 Alpha",
      "active" : false,
      "nonSeries" : false,
      "unit" : {
        "id" : 1,
        "name" : "штуки",
        "shortName" : "шт"
      },
      "category" : {
        "id" : 1,
        "name" : "Ресурс",
        "notes" : null
      },
      "imagePath" : null,
      "productWeight" : null,
      "productWeightSource" : null
    },
    "amount" : 0.0,
    "weight" : 0,
    "alertLimit" : null,
    "version" : 4
  } ],
  "r1UntrackedCategoryCount" : 0,
  "readbackVerified" : true
}
```

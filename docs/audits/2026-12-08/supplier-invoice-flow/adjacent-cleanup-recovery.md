# Owned cleanup recovery

```json
{
  "recipientBefore" : {
    "id" : 15617,
    "name" : "invoice-import-recipient-loc_1796718554045_T1",
    "alias" : null,
    "items" : [ {
      "id" : 22947,
      "resource" : {
        "accountingReconciliations" : null,
        "active" : true,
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
        "updatedAt" : "2026-12-08T08:29:15.286732Z"
      },
      "amount" : 0.0,
      "bookedAmount" : null,
      "weight" : 0,
      "alertLimit" : null,
      "version" : 2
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
    "updatedAt" : "2026-12-08T08:29:37.014821Z",
    "updatedBy" : "vector"
  },
  "supplierBefore" : {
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
    "updatedAt" : "2026-12-08T08:29:34.228814Z",
    "updatedBy" : "vector"
  },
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
  "deleteReceipt" : {
    "body" : "{\"errors\":[{\"field\":\"items[0].amount\",\"messages\":[\"Недостатньо залишку ресурсу 'IPe9b802caaf10 Alpha' у отримувача для скасування переміщення\"]}]}",
    "status" : 400
  },
  "archiveResource17678" : {
    "body" : "",
    "status" : 200
  }
}
```

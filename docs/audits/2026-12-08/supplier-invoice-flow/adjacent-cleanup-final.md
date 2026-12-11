# Owned cleanup final readback

```json
{
  "receiptBefore" : {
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
  "restoreOwnedBatch" : {
    "status" : 200,
    "body" : "{\"id\":15617,\"name\":\"invoice-import-recipient-loc_1796718554045_T1\",\"alias\":null,\"items\":[{\"id\":22947,\"resource\":{\"accountingReconciliations\":null,\"active\":true,\"assetCategory\":\"REGULAR\",\"category\":{\"id\":1,\"name\":\"Ресурс\"},\"id\":17678,\"imagePath\":null,\"name\":\"IPe9b802caaf10 Alpha\",\"nonSeries\":false,\"notes\":null,\"properties\":[],\"resourceFaitaAlias\":null,\"unit\":{\"id\":1,\"name\":\"штуки\",\"shortName\":\"шт\",\"active\":true},\"updatedAt\":\"2026-12-08T08:37:32.500448Z\"},\"amount\":1234.5,\"bookedAmount\":null,\"weight\":0,\"alertLimit\":null,\"version\":3}],\"parent\":{\"id\":15616,\"name\":\"invoice-import-parent-loc_1796718553756_T1\"},\"kind\":\"LOCATION\",\"features\":[\"EQUIPMENT\",\"RELOCATIONS\"],\"milUnitType\":null,\"milUnitNumber\":null,\"milInfo\":null,\"relation\":\"INTERNAL\",\"active\":true,\"identifierNumber\":null,\"accessMode\":\"FULL_ACCESS\",\"nameForInvoices\":null,\"docsTracking\":false,\"docsTrackingFrom\":null,\"docsWriteOffUncovered\":false,\"updatedAt\":\"2026-12-08T08:37:31.698774Z\",\"updatedBy\":\"vector\"}"
  },
  "deleteReceipt" : {
    "status" : 400,
    "body" : "{\"errors\":[{\"field\":\"items\",\"messages\":[\"Партію 05.11.2026-17678-1 ресурсу 'IPe9b802caaf10 Alpha' вже використано після поступлення (інвентаризація, списання або інші операції): спершу скасуйте ці операції\"]}]}"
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
  "storage15617" : {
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
  "storage15618" : {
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
  "storage15616" : {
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
  }
}
```

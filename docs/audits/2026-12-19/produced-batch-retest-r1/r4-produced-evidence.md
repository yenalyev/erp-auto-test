# TC-002 HTTP bodies and diagnostic snapshots: r4

## BOM-002 persisted production

```json
{
  "id" : 17502,
  "amount" : 10.0,
  "technologicalMap" : {
    "id" : 6329,
    "name" : "RVW-BOM-D1-1797674987453",
    "notes" : null
  },
  "product" : {
    "id" : 19089,
    "name" : "RVW-P-P-1797674986395_1797674986749_T1",
    "notes" : null
  },
  "storage" : {
    "id" : 20264,
    "name" : "tsuk-production--loc_1797674984268_T1",
    "notes" : null
  },
  "input" : [ {
    "resource" : {
      "id" : 19088,
      "name" : "RVW-ALC-P-1797674986395_1797674986398_T1",
      "active" : null,
      "nonSeries" : null,
      "unit" : {
        "id" : 1,
        "name" : "штуки",
        "shortName" : "шт"
      },
      "category" : null,
      "imagePath" : null,
      "productWeight" : null,
      "productWeightSource" : null,
      "responsibleUnit" : null
    },
    "amount" : 2.0,
    "totalAmount" : 20.0,
    "adjustableAmount" : false,
    "weightSpec" : null
  } ],
  "date" : [ 2026, 12, 19 ],
  "batchNumber" : "AT-0e84d7c0",
  "time" : null,
  "shift" : null,
  "notes" : null,
  "outputs" : [ {
    "resource" : {
      "id" : 19089,
      "name" : "RVW-P-P-1797674986395_1797674986749_T1",
      "notes" : null
    },
    "amount" : 1.0,
    "totalAmount" : 10.0,
    "batchNumber" : "AT-0e84d7c0"
  } ]
}
```

## BOM-002 persisted batch recipe

```json
{
  "techMapId" : 6329,
  "techMapName" : "RVW-BOM-D1-1797674987453",
  "techMapVersion" : 1,
  "selections" : [ ]
}
```

## BOM-002 produced batch movement

```json
{
  "id" : 34461,
  "type" : "RESOURCE",
  "state" : "CREATED",
  "description" : "erp-auto-test send with batch",
  "invoiceNumber" : null,
  "items" : [ {
    "resource" : {
      "id" : 19089,
      "name" : "RVW-P-P-1797674986395_1797674986749_T1",
      "active" : true,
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
      "productWeightSource" : null,
      "responsibleUnit" : "NONE"
    },
    "amount" : 4.0,
    "batches" : [ {
      "id" : 60532,
      "amount" : 4.0,
      "batchUuid" : "1586d390-257c-4366-a515-442b323de1f8",
      "batchNumber" : "AT-0e84d7c0",
      "isProduced" : true,
      "paidAmount" : null,
      "accResourceId" : null
    } ]
  } ],
  "equipmentItems" : [ ],
  "sender" : {
    "id" : 20264,
    "name" : "tsuk-production--loc_1797674984268_T1",
    "notes" : null
  },
  "recipient" : {
    "id" : 20266,
    "name" : "battalion--loc_1797674985337_T1",
    "notes" : null
  },
  "date" : [ 2026, 12, 19 ],
  "receivedAt" : null,
  "canGenerateInvoice" : true,
  "hasExternalInvoicePhoto" : null,
  "isPaidByCash" : null,
  "paidAmount" : null,
  "sendingPersonName" : null,
  "sendingPersonRank" : null,
  "receivingPersonName" : null,
  "receivingPersonRank" : null,
  "createdAt" : 1797674991.001803991,
  "orderId" : null,
  "version" : 0
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources

```json
{
  "accountingReconciliations": null,
  "active": true,
  "assetCategory": "REGULAR",
  "category": {
    "id": 1,
    "name": "Ресурс"
  },
  "id": 19088,
  "imagePath": null,
  "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
  "nonSeries": false,
  "notes": null,
  "properties": [],
  "resourceFaitaAlias": null,
  "responsibleUnit": "NONE",
  "unit": {
    "id": 1,
    "name": "штуки",
    "shortName": "шт",
    "active": true
  },
  "updatedAt": "2026-12-19T10:09:46.456999446Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources

```json
{
  "accountingReconciliations": null,
  "active": true,
  "assetCategory": "REGULAR",
  "category": {
    "id": 1,
    "name": "Ресурс"
  },
  "id": 19089,
  "imagePath": null,
  "name": "RVW-P-P-1797674986395_1797674986749_T1",
  "nonSeries": false,
  "notes": null,
  "properties": [],
  "resourceFaitaAlias": null,
  "responsibleUnit": "NONE",
  "unit": {
    "id": 1,
    "name": "штуки",
    "shortName": "шт",
    "active": true
  },
  "updatedAt": "2026-12-19T10:09:46.816347814Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources

```json
{
  "accountingReconciliations": null,
  "active": true,
  "assetCategory": "REGULAR",
  "category": {
    "id": 1,
    "name": "Ресурс"
  },
  "id": 19090,
  "imagePath": null,
  "name": "RVW-CTRL-P-1797674986395_1797674987111_T1",
  "nonSeries": false,
  "notes": null,
  "properties": [],
  "resourceFaitaAlias": null,
  "responsibleUnit": "NONE",
  "unit": {
    "id": 1,
    "name": "штуки",
    "shortName": "шт",
    "active": true
  },
  "updatedAt": "2026-12-19T10:09:47.147184179Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/technological-maps/mode

```json
{
  "storageId": 20264,
  "mode": "EDIT_ALLOWED"
}
```

## https://dev.cukerochka.sbs/server/api/v1/technological-maps

```json
{
  "id": 6329,
  "name": "RVW-BOM-D1-1797674987453",
  "type": "PRODUCTION",
  "version": 1,
  "groupId": "48263d7d-0784-4c7a-bbde-e92c0284312e",
  "dateTime": "2026-12-19T10:09:47.916609Z",
  "storages": [
    {
      "id": 20264,
      "name": "tsuk-production--loc_1797674984268_T1",
      "notes": null
    }
  ],
  "input": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": null,
        "assetCategory": "REGULAR",
        "category": null,
        "id": 19088,
        "imagePath": null,
        "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
        "nonSeries": false,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": null
      },
      "amount": 2.0,
      "totalAmount": null,
      "weightSpec": null,
      "adjustableAmount": false
    }
  ],
  "output": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": null,
        "assetCategory": "REGULAR",
        "category": null,
        "id": 19089,
        "imagePath": null,
        "name": "RVW-P-P-1797674986395_1797674986749_T1",
        "nonSeries": false,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": null
      },
      "amount": 1.0,
      "totalAmount": null,
      "weightSpec": null,
      "adjustableAmount": false
    }
  ],
  "groups": [],
  "attachments": []
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20264&resourceIds=19088

```json
{
  "content": [],
  "page": {
    "size": 1,
    "number": 0,
    "totalElements": 0,
    "totalPages": 0
  }
}
```

## https://dev.cukerochka.sbs/server/api/v1/relocations/receive

```json
{
  "id": 34460,
  "supplierInvoiceId": null,
  "version": 0,
  "type": "RESOURCE",
  "state": "AUTO_FINISHED",
  "description": "erp-auto-test: seed stock via relocation receive",
  "invoiceNumber": "erp-auto-test-seed",
  "items": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": true,
        "assetCategory": "REGULAR",
        "category": null,
        "id": 19088,
        "imagePath": null,
        "name": null,
        "nonSeries": false,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": null,
        "updatedAt": null
      },
      "amount": 200.0,
      "batches": [
        {
          "id": 60531,
          "amount": 200.0,
          "batchUuid": "47cf44b2-f3f4-431d-a334-9f6f02ff36bb",
          "batchNumber": "rel-batch-5570f059-142f-49c8-ac89-7e14b175be56",
          "isProduced": false,
          "paidAmount": null,
          "accResourceId": null
        }
      ]
    }
  ],
  "equipmentItems": [],
  "sender": {
    "id": 20262,
    "name": "autotest-supplier-loc_1797674981121_T1",
    "kind": "LOCATION",
    "features": [
      "EQUIPMENT",
      "RELOCATIONS"
    ],
    "parentId": null
  },
  "recipient": {
    "id": 20264,
    "name": "tsuk-production--loc_1797674984268_T1",
    "kind": "LOCATION",
    "features": [
      "EQUIPMENT",
      "PRODUCE",
      "RELOCATIONS"
    ],
    "parentId": 2151
  },
  "orderId": null,
  "parcelId": null,
  "relocationTaskId": null,
  "relocationTaskOrderId": null,
  "locationRequestId": null,
  "locationRequestShort": null,
  "documents": {
    "status": "OPTIONAL",
    "docsRequired": false,
    "covered": 0,
    "received": 200.0,
    "links": []
  },
  "date": "2026-12-19",
  "receivedAt": "2026-12-19T10:09:48.679791154Z",
  "canGenerateInvoice": false,
  "isPaidByCash": null,
  "paidAmount": null,
  "sendingPersonName": null,
  "sendingPersonRank": null,
  "receivingPersonName": null,
  "receivingPersonRank": null,
  "sendName": null,
  "receiveName": null,
  "files": [],
  "createdAt": "2026-12-19T10:09:48.679889874Z",
  "updatedAt": "2026-12-19T10:09:48.679889874Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20264&resourceIds=19088

```json
{
  "content": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": true,
        "assetCategory": "REGULAR",
        "category": {
          "id": 1,
          "name": "Ресурс"
        },
        "id": 19088,
        "imagePath": null,
        "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
        "nonSeries": false,
        "notes": null,
        "properties": [],
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": "2026-12-19T10:09:46.456999Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20264,
            "name": "tsuk-production--loc_1797674984268_T1"
          },
          "storageType": "PRODUCTION",
          "amount": 200.0,
          "bookedAmount": 0,
          "weight": 0,
          "alertLimit": null
        }
      ]
    }
  ],
  "page": {
    "size": 1,
    "number": 0,
    "totalElements": 1,
    "totalPages": 1
  }
}
```

## https://dev.cukerochka.sbs/server/api/v1/productions/20264

```json
[
  {
    "id": 17502,
    "technologicalMap": {
      "id": 6329,
      "name": "RVW-BOM-D1-1797674987453"
    },
    "storage": {
      "id": 20264,
      "name": "tsuk-production--loc_1797674984268_T1"
    },
    "outputs": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": null,
          "assetCategory": null,
          "category": null,
          "id": 19089,
          "imagePath": null,
          "name": "RVW-P-P-1797674986395_1797674986749_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": 1,
            "name": "штуки",
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "amount": 1.0,
        "totalAmount": 10.0,
        "batchNumber": "AT-0e84d7c0",
        "adjustableAmount": false
      }
    ],
    "input": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": null,
          "assetCategory": null,
          "category": null,
          "id": 19088,
          "imagePath": null,
          "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
          "nonSeries": null,
          "notes": null,
          "properties": null,
          "resourceFaitaAlias": null,
          "responsibleUnit": null,
          "unit": {
            "id": 1,
            "name": "штуки",
            "shortName": "шт",
            "active": null
          },
          "updatedAt": null
        },
        "amount": 2.0,
        "totalAmount": 20.0,
        "groupId": null,
        "adjustableAmount": false
      }
    ],
    "date": "2026-12-19",
    "time": null,
    "shift": null,
    "notes": null,
    "placeholder": false,
    "techMapRuns": 10.0
  }
]
```

## https://dev.cukerochka.sbs/server/api/v1/productions/17502?storageId=20264

```json
{
  "id": 17502,
  "technologicalMap": {
    "id": 6329,
    "name": "RVW-BOM-D1-1797674987453"
  },
  "storage": {
    "id": 20264,
    "name": "tsuk-production--loc_1797674984268_T1"
  },
  "outputs": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": null,
        "assetCategory": null,
        "category": null,
        "id": 19089,
        "imagePath": null,
        "name": "RVW-P-P-1797674986395_1797674986749_T1",
        "nonSeries": null,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": null,
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": null
        },
        "updatedAt": null
      },
      "amount": 1.0,
      "totalAmount": 10.0,
      "batchNumber": "AT-0e84d7c0",
      "adjustableAmount": false
    }
  ],
  "input": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": null,
        "assetCategory": null,
        "category": null,
        "id": 19088,
        "imagePath": null,
        "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
        "nonSeries": null,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": null,
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": null
        },
        "updatedAt": null
      },
      "amount": 2.0,
      "totalAmount": 20.0,
      "groupId": null,
      "adjustableAmount": false
    }
  ],
  "date": "2026-12-19",
  "time": null,
  "shift": null,
  "notes": null,
  "placeholder": false,
  "techMapRuns": 10.0
}
```

## https://dev.cukerochka.sbs/server/api/v1/productions/batch-recipe?storageId=20264&productId=19089&batchNumber=AT-0e84d7c0

```json
{
  "techMapId": 6329,
  "techMapName": "RVW-BOM-D1-1797674987453",
  "techMapVersion": 1,
  "selections": [],
  "rawBatches": []
}
```

## https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=20264&resourceId=19089&isProduced=true&batchNumber=AT-0e84d7c0

```json
[
  {
    "id": 62856,
    "amount": 10.0,
    "date": "2026-12-18T22:00:00Z",
    "batchUuid": "1586d390-257c-4366-a515-442b323de1f8",
    "batchNumber": "AT-0e84d7c0",
    "isProduced": true,
    "techmap": {
      "id": 6329,
      "name": "RVW-BOM-D1-1797674987453"
    },
    "storage": {
      "id": 20264,
      "name": "tsuk-production--loc_1797674984268_T1"
    },
    "accResourceId": null,
    "accResourceName": null,
    "unreconciledReceiptId": null
  }
]
```

## https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false

```json
{
  "id": 34461,
  "supplierInvoiceId": null,
  "version": 0,
  "type": "RESOURCE",
  "state": "CREATED",
  "description": "erp-auto-test send with batch",
  "invoiceNumber": null,
  "items": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": true,
        "assetCategory": "REGULAR",
        "category": {
          "id": 1,
          "name": "Ресурс"
        },
        "id": 19089,
        "imagePath": null,
        "name": "RVW-P-P-1797674986395_1797674986749_T1",
        "nonSeries": false,
        "notes": null,
        "properties": null,
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": null
      },
      "amount": 4.0,
      "batches": [
        {
          "id": 60532,
          "amount": 4.0,
          "batchUuid": "1586d390-257c-4366-a515-442b323de1f8",
          "batchNumber": "AT-0e84d7c0",
          "isProduced": true,
          "paidAmount": null,
          "accResourceId": null
        }
      ]
    }
  ],
  "equipmentItems": [],
  "sender": {
    "id": 20264,
    "name": "tsuk-production--loc_1797674984268_T1",
    "kind": "LOCATION",
    "features": [
      "EQUIPMENT",
      "PRODUCE",
      "RELOCATIONS"
    ],
    "parentId": 2151
  },
  "recipient": {
    "id": 20266,
    "name": "battalion--loc_1797674985337_T1",
    "kind": "LOCATION",
    "features": [
      "ORDERS",
      "RELOCATIONS"
    ],
    "parentId": 20265
  },
  "orderId": null,
  "parcelId": null,
  "relocationTaskId": null,
  "relocationTaskOrderId": null,
  "locationRequestId": null,
  "locationRequestShort": null,
  "documents": null,
  "date": "2026-12-19",
  "receivedAt": null,
  "canGenerateInvoice": true,
  "isPaidByCash": null,
  "paidAmount": null,
  "sendingPersonName": null,
  "sendingPersonRank": null,
  "receivingPersonName": null,
  "receivingPersonRank": null,
  "sendName": null,
  "receiveName": null,
  "files": [],
  "createdAt": "2026-12-19T10:09:51.001803991Z",
  "updatedAt": "2026-12-19T10:09:51.001803991Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20266&resourceIds=19088

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "1586d390-257c-4366-a515-442b323de1f8",
          "name": "AT-0e84d7c0"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
          "parts": [],
          "resourceId": 19088,
          "sharedWith": [],
          "totallyUsage": 8.0,
          "unit": "шт",
          "usage": 2
        }
      ],
      "invoiceNumber": null,
      "isProduct": true,
      "itemAmount": 4.0,
      "product": {
        "id": 19089,
        "name": "RVW-P-P-1797674986395_1797674986749_T1"
      },
      "recipient": {
        "id": 20266,
        "name": "battalion--loc_1797674985337_T1"
      },
      "relocationId": 34461,
      "sender": {
        "id": 20264,
        "name": "tsuk-production--loc_1797674984268_T1"
      },
      "state": "CREATED",
      "unit": "шт"
    }
  ],
  "page": {
    "number": 0,
    "size": 9999,
    "totalElements": 1,
    "totalPages": 1
  },
  "sums": [
    {
      "amount": 8.0,
      "groupedFrom": [],
      "parts": [],
      "resourceId": 19088,
      "resourceName": "RVW-ALC-P-1797674986395_1797674986398_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20266&relocationIds=34461&resourceIds=19088

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "1586d390-257c-4366-a515-442b323de1f8",
          "name": "AT-0e84d7c0"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
          "parts": [],
          "resourceId": 19088,
          "sharedWith": [],
          "totallyUsage": 8.0,
          "unit": "шт",
          "usage": 2
        }
      ],
      "invoiceNumber": null,
      "isProduct": true,
      "itemAmount": 4.0,
      "product": {
        "id": 19089,
        "name": "RVW-P-P-1797674986395_1797674986749_T1"
      },
      "recipient": {
        "id": 20266,
        "name": "battalion--loc_1797674985337_T1"
      },
      "relocationId": 34461,
      "sender": {
        "id": 20264,
        "name": "tsuk-production--loc_1797674984268_T1"
      },
      "state": "CREATED",
      "unit": "шт"
    }
  ],
  "page": {
    "number": 0,
    "size": 9999,
    "totalElements": 1,
    "totalPages": 1
  },
  "sums": [
    {
      "amount": 8.0,
      "groupedFrom": [],
      "parts": [],
      "resourceId": 19088,
      "resourceName": "RVW-ALC-P-1797674986395_1797674986398_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20266&relocationIds=34461&resourceIds=19089

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "1586d390-257c-4366-a515-442b323de1f8",
          "name": "AT-0e84d7c0"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-P-P-1797674986395_1797674986749_T1",
          "parts": null,
          "resourceId": 19089,
          "sharedWith": [],
          "totallyUsage": 4.0,
          "unit": "шт",
          "usage": 1
        }
      ],
      "invoiceNumber": null,
      "isProduct": false,
      "itemAmount": 4.0,
      "product": {
        "id": 19089,
        "name": "RVW-P-P-1797674986395_1797674986749_T1"
      },
      "recipient": {
        "id": 20266,
        "name": "battalion--loc_1797674985337_T1"
      },
      "relocationId": 34461,
      "sender": {
        "id": 20264,
        "name": "tsuk-production--loc_1797674984268_T1"
      },
      "state": "CREATED",
      "unit": "шт"
    }
  ],
  "page": {
    "number": 0,
    "size": 9999,
    "totalElements": 1,
    "totalPages": 1
  },
  "sums": [
    {
      "amount": 4.0,
      "groupedFrom": [],
      "parts": [],
      "resourceId": 19089,
      "resourceName": "RVW-P-P-1797674986395_1797674986749_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20266&resourceIds=19090

```json
{
  "content": [],
  "page": {
    "number": 0,
    "size": 9999,
    "totalElements": 0,
    "totalPages": 0
  },
  "sums": [
    {
      "amount": 0,
      "groupedFrom": [],
      "parts": [],
      "resourceId": 19090,
      "resourceName": "RVW-CTRL-P-1797674986395_1797674987111_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20264&resourceIds=19089

```json
{
  "content": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": true,
        "assetCategory": "REGULAR",
        "category": {
          "id": 1,
          "name": "Ресурс"
        },
        "id": 19089,
        "imagePath": null,
        "name": "RVW-P-P-1797674986395_1797674986749_T1",
        "nonSeries": false,
        "notes": null,
        "properties": [],
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": "2026-12-19T10:09:46.816348Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20264,
            "name": "tsuk-production--loc_1797674984268_T1"
          },
          "storageType": "PRODUCTION",
          "amount": 6.0,
          "bookedAmount": 0,
          "weight": 0,
          "alertLimit": null
        }
      ]
    }
  ],
  "page": {
    "size": 1,
    "number": 0,
    "totalElements": 1,
    "totalPages": 1
  }
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20264&resourceIds=19088

```json
{
  "content": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": true,
        "assetCategory": "REGULAR",
        "category": {
          "id": 1,
          "name": "Ресурс"
        },
        "id": 19088,
        "imagePath": null,
        "name": "RVW-ALC-P-1797674986395_1797674986398_T1",
        "nonSeries": false,
        "notes": null,
        "properties": [],
        "resourceFaitaAlias": null,
        "responsibleUnit": "NONE",
        "unit": {
          "id": 1,
          "name": "штуки",
          "shortName": "шт",
          "active": true
        },
        "updatedAt": "2026-12-19T10:09:46.456999Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20264,
            "name": "tsuk-production--loc_1797674984268_T1"
          },
          "storageType": "PRODUCTION",
          "amount": 180.0,
          "bookedAmount": 0,
          "weight": 0,
          "alertLimit": null
        }
      ]
    }
  ],
  "page": {
    "size": 1,
    "number": 0,
    "totalElements": 1,
    "totalPages": 1
  }
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20264&resourceIds=19090

```json
{
  "content": [],
  "page": {
    "size": 1,
    "number": 0,
    "totalElements": 0,
    "totalPages": 0
  }
}
```

# TC-002 HTTP bodies and diagnostic snapshots: r5

## BOM-002 produced batch movement

```json
{
  "id" : 34465,
  "type" : "RESOURCE",
  "state" : "CREATED",
  "description" : "erp-auto-test send with batch",
  "invoiceNumber" : null,
  "items" : [ {
    "resource" : {
      "id" : 19095,
      "name" : "RVW-P-P-1797675185160_1797675185565_T1",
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
      "id" : 60536,
      "amount" : 4.0,
      "batchUuid" : "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
      "batchNumber" : "AT-043a155d",
      "isProduced" : true,
      "paidAmount" : null,
      "accResourceId" : null
    } ]
  } ],
  "equipmentItems" : [ ],
  "sender" : {
    "id" : 20276,
    "name" : "tsuk-production--loc_1797675183234_T1",
    "notes" : null
  },
  "recipient" : {
    "id" : 20278,
    "name" : "battalion--loc_1797675184135_T1",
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
  "createdAt" : 1797675189.266490467,
  "orderId" : null,
  "version" : 0
}
```

## BOM-002 persisted production

```json
{
  "id" : 17503,
  "amount" : 10.0,
  "technologicalMap" : {
    "id" : 6331,
    "name" : "RVW-BOM-D1-1797675186379",
    "notes" : null
  },
  "product" : {
    "id" : 19095,
    "name" : "RVW-P-P-1797675185160_1797675185565_T1",
    "notes" : null
  },
  "storage" : {
    "id" : 20276,
    "name" : "tsuk-production--loc_1797675183234_T1",
    "notes" : null
  },
  "input" : [ {
    "resource" : {
      "id" : 19094,
      "name" : "RVW-ALC-P-1797675185160_1797675185174_T1",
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
  "batchNumber" : "AT-043a155d",
  "time" : null,
  "shift" : null,
  "notes" : null,
  "outputs" : [ {
    "resource" : {
      "id" : 19095,
      "name" : "RVW-P-P-1797675185160_1797675185565_T1",
      "notes" : null
    },
    "amount" : 1.0,
    "totalAmount" : 10.0,
    "batchNumber" : "AT-043a155d"
  } ]
}
```

## BOM-002 persisted batch recipe

```json
{
  "techMapId" : 6331,
  "techMapName" : "RVW-BOM-D1-1797675186379",
  "techMapVersion" : 1,
  "selections" : [ ]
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
  "id": 19094,
  "imagePath": null,
  "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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
  "updatedAt": "2026-12-19T10:13:05.252374412Z"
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
  "id": 19095,
  "imagePath": null,
  "name": "RVW-P-P-1797675185160_1797675185565_T1",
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
  "updatedAt": "2026-12-19T10:13:05.636720470Z"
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
  "id": 19096,
  "imagePath": null,
  "name": "RVW-CTRL-P-1797675185160_1797675185951_T1",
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
  "updatedAt": "2026-12-19T10:13:06.036812946Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/technological-maps/mode

```json
{
  "storageId": 20276,
  "mode": "EDIT_ALLOWED"
}
```

## https://dev.cukerochka.sbs/server/api/v1/technological-maps

```json
{
  "id": 6331,
  "name": "RVW-BOM-D1-1797675186379",
  "type": "PRODUCTION",
  "version": 1,
  "groupId": "1e9f2152-e5d6-4030-a86f-865ab91907d4",
  "dateTime": "2026-12-19T10:13:06.878468Z",
  "storages": [
    {
      "id": 20276,
      "name": "tsuk-production--loc_1797675183234_T1",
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
        "id": 19094,
        "imagePath": null,
        "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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
        "id": 19095,
        "imagePath": null,
        "name": "RVW-P-P-1797675185160_1797675185565_T1",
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

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?resourceIds=19094&locations=20276&size=1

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
  "id": 34464,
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
        "id": 19094,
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
          "id": 60535,
          "amount": 200.0,
          "batchUuid": "5db788bf-04dd-4865-9fa6-1589563cf18c",
          "batchNumber": "rel-batch-ce84acd5-0392-4b1d-8458-cb4fd32bb7c8",
          "isProduced": false,
          "paidAmount": null,
          "accResourceId": null
        }
      ]
    }
  ],
  "equipmentItems": [],
  "sender": {
    "id": 20274,
    "name": "autotest-supplier-loc_1797675180119_T1",
    "kind": "LOCATION",
    "features": [
      "EQUIPMENT",
      "RELOCATIONS"
    ],
    "parentId": null
  },
  "recipient": {
    "id": 20276,
    "name": "tsuk-production--loc_1797675183234_T1",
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
  "receivedAt": "2026-12-19T10:13:07.602912754Z",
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
  "createdAt": "2026-12-19T10:13:07.603043964Z",
  "updatedAt": "2026-12-19T10:13:07.603043964Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?resourceIds=19094&locations=20276&size=1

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
        "id": 19094,
        "imagePath": null,
        "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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
        "updatedAt": "2026-12-19T10:13:05.252374Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20276,
            "name": "tsuk-production--loc_1797675183234_T1"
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

## https://dev.cukerochka.sbs/server/api/v1/productions/20276

```json
[
  {
    "id": 17503,
    "technologicalMap": {
      "id": 6331,
      "name": "RVW-BOM-D1-1797675186379"
    },
    "storage": {
      "id": 20276,
      "name": "tsuk-production--loc_1797675183234_T1"
    },
    "outputs": [
      {
        "resource": {
          "accountingReconciliations": null,
          "active": null,
          "assetCategory": null,
          "category": null,
          "id": 19095,
          "imagePath": null,
          "name": "RVW-P-P-1797675185160_1797675185565_T1",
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
        "batchNumber": "AT-043a155d",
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
          "id": 19094,
          "imagePath": null,
          "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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

## https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=20276&resourceId=19095&isProduced=true&batchNumber=AT-043a155d

```json
[
  {
    "id": 62862,
    "amount": 10.0,
    "date": "2026-12-18T22:00:00Z",
    "batchUuid": "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
    "batchNumber": "AT-043a155d",
    "isProduced": true,
    "techmap": {
      "id": 6331,
      "name": "RVW-BOM-D1-1797675186379"
    },
    "storage": {
      "id": 20276,
      "name": "tsuk-production--loc_1797675183234_T1"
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
  "id": 34465,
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
        "id": 19095,
        "imagePath": null,
        "name": "RVW-P-P-1797675185160_1797675185565_T1",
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
          "id": 60536,
          "amount": 4.0,
          "batchUuid": "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
          "batchNumber": "AT-043a155d",
          "isProduced": true,
          "paidAmount": null,
          "accResourceId": null
        }
      ]
    }
  ],
  "equipmentItems": [],
  "sender": {
    "id": 20276,
    "name": "tsuk-production--loc_1797675183234_T1",
    "kind": "LOCATION",
    "features": [
      "EQUIPMENT",
      "PRODUCE",
      "RELOCATIONS"
    ],
    "parentId": 2151
  },
  "recipient": {
    "id": 20278,
    "name": "battalion--loc_1797675184135_T1",
    "kind": "LOCATION",
    "features": [
      "ORDERS",
      "RELOCATIONS"
    ],
    "parentId": 20277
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
  "createdAt": "2026-12-19T10:13:09.266490467Z",
  "updatedAt": "2026-12-19T10:13:09.266490467Z"
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20278&resourceIds=19094

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
          "name": "AT-043a155d"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
          "parts": [],
          "resourceId": 19094,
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
        "id": 19095,
        "name": "RVW-P-P-1797675185160_1797675185565_T1"
      },
      "recipient": {
        "id": 20278,
        "name": "battalion--loc_1797675184135_T1"
      },
      "relocationId": 34465,
      "sender": {
        "id": 20276,
        "name": "tsuk-production--loc_1797675183234_T1"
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
      "resourceId": 19094,
      "resourceName": "RVW-ALC-P-1797675185160_1797675185174_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/productions/17503?storageId=20276

```json
{
  "id": 17503,
  "technologicalMap": {
    "id": 6331,
    "name": "RVW-BOM-D1-1797675186379"
  },
  "storage": {
    "id": 20276,
    "name": "tsuk-production--loc_1797675183234_T1"
  },
  "outputs": [
    {
      "resource": {
        "accountingReconciliations": null,
        "active": null,
        "assetCategory": null,
        "category": null,
        "id": 19095,
        "imagePath": null,
        "name": "RVW-P-P-1797675185160_1797675185565_T1",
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
      "batchNumber": "AT-043a155d",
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
        "id": 19094,
        "imagePath": null,
        "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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

## https://dev.cukerochka.sbs/server/api/v1/productions/batch-recipe?storageId=20276&productId=19095&batchNumber=AT-043a155d

```json
{
  "techMapId": 6331,
  "techMapName": "RVW-BOM-D1-1797675186379",
  "techMapVersion": 1,
  "selections": [],
  "rawBatches": []
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20278&relocationIds=34465&resourceIds=19094

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
          "name": "AT-043a155d"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
          "parts": [],
          "resourceId": 19094,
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
        "id": 19095,
        "name": "RVW-P-P-1797675185160_1797675185565_T1"
      },
      "recipient": {
        "id": 20278,
        "name": "battalion--loc_1797675184135_T1"
      },
      "relocationId": 34465,
      "sender": {
        "id": 20276,
        "name": "tsuk-production--loc_1797675183234_T1"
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
      "resourceId": 19094,
      "resourceName": "RVW-ALC-P-1797675185160_1797675185174_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20278&relocationIds=34465&resourceIds=19095

```json
{
  "content": [
    {
      "amount": 4.0,
      "batches": [
        {
          "id": "ede5e79b-5cca-4685-ad91-94f3a720cfcb",
          "name": "AT-043a155d"
        }
      ],
      "date": "2026-12-19",
      "disassembledFrom": [],
      "hasInvoice": false,
      "ingredients": [
        {
          "groupedFrom": [],
          "name": "RVW-P-P-1797675185160_1797675185565_T1",
          "parts": null,
          "resourceId": 19095,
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
        "id": 19095,
        "name": "RVW-P-P-1797675185160_1797675185565_T1"
      },
      "recipient": {
        "id": 20278,
        "name": "battalion--loc_1797675184135_T1"
      },
      "relocationId": 34465,
      "sender": {
        "id": 20276,
        "name": "tsuk-production--loc_1797675183234_T1"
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
      "resourceId": 19095,
      "resourceName": "RVW-P-P-1797675185160_1797675185565_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20278&resourceIds=19096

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
      "resourceId": 19096,
      "resourceName": "RVW-CTRL-P-1797675185160_1797675185951_T1",
      "sharedWith": [],
      "shortName": "шт"
    }
  ]
}
```

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?resourceIds=19095&locations=20276&size=1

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
        "id": 19095,
        "imagePath": null,
        "name": "RVW-P-P-1797675185160_1797675185565_T1",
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
        "updatedAt": "2026-12-19T10:13:05.636720Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20276,
            "name": "tsuk-production--loc_1797675183234_T1"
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

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?resourceIds=19094&locations=20276&size=1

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
        "id": 19094,
        "imagePath": null,
        "name": "RVW-ALC-P-1797675185160_1797675185174_T1",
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
        "updatedAt": "2026-12-19T10:13:05.252374Z"
      },
      "locations": [
        {
          "storage": {
            "id": 20276,
            "name": "tsuk-production--loc_1797675183234_T1"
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

## https://dev.cukerochka.sbs/server/api/v1/storages/inventory?resourceIds=19096&locations=20276&size=1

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

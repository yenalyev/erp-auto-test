# TC-RVW-BOM-002: produced-batch regression evidence

failed

[sum for resourceId=19075] 
Expecting actual:
  0.0
to be close to:
  8.0
by less than 0.001 but difference was 8.0.
(a difference of exactly 0.001 being considered valid)

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/resources
{
    "name": "RVW-ALC-P-1797673904995_1797673904995_T1",
    "measurementUnitId": 1,
    "categoryId": 1,
    "properties": [
        
    ],
    "notes": null,
    "removeImage": null,
    "responsibleUnit": null
}
```

## HTTP Response

```
HTTP/1.1 200 OK
{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":19075,"imagePath":null,"name":"RVW-ALC-P-1797673904995_1797673904995_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-19T09:51:45.008607575Z"}
```

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/resources
{
    "name": "RVW-P-P-1797673904995_1797673905297_T1",
    "measurementUnitId": 1,
    "categoryId": 1,
    "properties": [
        
    ],
    "notes": null,
    "removeImage": null,
    "responsibleUnit": null
}
```

## HTTP Response

```
HTTP/1.1 200 OK
{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":19076,"imagePath":null,"name":"RVW-P-P-1797673904995_1797673905297_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-19T09:51:45.399960715Z"}
```

## HTTP Request

```
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/technological-maps/mode
{
    "storageId": 20237,
    "mode": "EDIT_ALLOWED"
}
```

## HTTP Response

```
HTTP/1.1 200 OK
{"storageId":20237,"mode":"EDIT_ALLOWED"}
```

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/technological-maps
{
    "name": "RVW-BOM-D1-1797673905680",
    "type": "PRODUCTION",
    "input": [
        {
            "resourceId": 19075,
            "amount": 2.0,
            "weightSpec": null,
            "adjustableAmount": false,
            "removed": null
        }
    ],
    "output": [
        {
            "resourceId": 19076,
            "amount": 1.0,
            "weightSpec": null,
            "adjustableAmount": false,
            "removed": null
        }
    ],
    "storageIds": [
        20237
    ],
    "groups": [
        
    ]
}
```

## HTTP Response

```
HTTP/1.1 200 OK
{"id":6324,"name":"RVW-BOM-D1-1797673905680","type":"PRODUCTION","version":1,"groupId":"8ff603a9-8314-4403-a1f7-7655416e48ea","dateTime":"2026-12-19T09:51:46.171471Z","storages":[{"id":20237,"name":"tsuk-production--loc_1797673899506_T1","notes":null}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":"REGULAR","category":null,"id":19075,"imagePath":null,"name":"RVW-ALC-P-1797673904995_1797673904995_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":2.00000,"totalAmount":null,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":"REGULAR","category":null,"id":19076,"imagePath":null,"name":"RVW-P-P-1797673904995_1797673905297_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"totalAmount":null,"weightSpec":null,"adjustableAmount":false}],"groups":[],"attachments":[]}
```

## HTTP Request

```
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20237&resourceIds=19075
<none>
```

## HTTP Response

```
HTTP/1.1 200 OK
{"content":[],"page":{"size":1,"number":0,"totalElements":0,"totalPages":0}}
```

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/receive
<none>
```

## HTTP Response

```
HTTP/1.1 200 OK
{"id":34452,"supplierInvoiceId":null,"version":0,"type":"RESOURCE","state":"AUTO_FINISHED","description":"erp-auto-test: seed stock via relocation receive","invoiceNumber":"erp-auto-test-seed","items":[{"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":null,"id":19075,"imagePath":null,"name":null,"nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":null,"updatedAt":null},"amount":200.0,"batches":[{"id":60523,"amount":200.0,"batchUuid":"bc1d7180-0dc6-4db8-b13c-644db5661425","batchNumber":"rel-batch-4e108452-e75c-46b5-917b-97f9503a3daa","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":20235,"name":"autotest-supplier-loc_1797673896350_T1","kind":"LOCATION","features":["EQUIPMENT","RELOCATIONS"],"parentId":null},"recipient":{"id":20237,"name":"tsuk-production--loc_1797673899506_T1","kind":"LOCATION","features":["EQUIPMENT","PRODUCE","RELOCATIONS"],"parentId":2151},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"documents":{"status":"OPTIONAL","docsRequired":false,"covered":0,"received":200.00000,"links":[]},"date":"2026-12-19","receivedAt":"2026-12-19T09:51:46.908025016Z","canGenerateInvoice":false,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-12-19T09:51:46.908257176Z","updatedAt":"2026-12-19T09:51:46.908257176Z"}
```

## HTTP Request

```
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storages/inventory?size=1&locations=20237&resourceIds=19075
<none>
```

## HTTP Response

```
HTTP/1.1 200 OK
{"content":[{"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":19075,"imagePath":null,"name":"RVW-ALC-P-1797673904995_1797673904995_T1","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-19T09:51:45.008608Z"},"locations":[{"storage":{"id":20237,"name":"tsuk-production--loc_1797673899506_T1"},"storageType":"PRODUCTION","amount":200.00000,"bookedAmount":0,"weight":0,"alertLimit":null}]}],"page":{"size":1,"number":0,"totalElements":1,"totalPages":1}}
```

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/productions/20237
{
    "shift": null,
    "items": [
        {
            "techMapId": 6324,
            "date": "2026-12-19",
            "time": null,
            "inputs": [
                {
                    "resourceId": 19075,
                    "amount": 2.0,
                    "adjustableAmount": false,
                    "batchUuid": null,
                    "version": null,
                    "batches": null
                }
            ],
            "alternativeInputs": [
                
            ],
            "amountOfTechMapRuns": 10.0,
            "outputs": [
                {
                    "resourceId": 19076,
                    "batchNumber": "AT-4d618abd"
                }
            ]
        }
    ]
}
```

## HTTP Response

```
HTTP/1.1 200 OK
[{"id":17500,"technologicalMap":{"id":6324,"name":"RVW-BOM-D1-1797673905680"},"storage":{"id":20237,"name":"tsuk-production--loc_1797673899506_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":19076,"imagePath":null,"name":"RVW-P-P-1797673904995_1797673905297_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.00000,"totalAmount":10.00000,"batchNumber":"AT-4d618abd","adjustableAmount":false}],"input":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":19075,"imagePath":null,"name":"RVW-ALC-P-1797673904995_1797673904995_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":2.00000,"totalAmount":20.00000,"groupId":null,"adjustableAmount":false}],"date":"2026-12-19","time":null,"shift":null,"notes":null,"placeholder":false,"techMapRuns":10.00000}]
```

## HTTP Request

```
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/storage-items/batches?storageId=20237&resourceId=19076&isProduced=true&batchNumber=AT-4d618abd
<none>
```

## HTTP Response

```
HTTP/1.1 200 OK
[{"id":62839,"amount":10.00000,"date":"2026-12-18T22:00:00Z","batchUuid":"d3ce7c04-fa3b-489b-a7f9-dbf9a2770ed6","batchNumber":"AT-4d618abd","isProduced":true,"techmap":{"id":6324,"name":"RVW-BOM-D1-1797673905680"},"storage":{"id":20237,"name":"tsuk-production--loc_1797673899506_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

## HTTP Request

```
Request method:	POST
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/send?generateInvoice=false
{
    "description": "erp-auto-test send with batch",
    "items": [
        {
            "resourceId": 19076,
            "amount": 4.0,
            "batchUuid": null,
            "version": null,
            "batches": [
                {
                    "batchUuid": "d3ce7c04-fa3b-489b-a7f9-dbf9a2770ed6",
                    "batchNumber": "AT-4d618abd",
                    "amount": 4.0,
                    "isProduced": true,
                    "accResourceId": null,
                    "paidAmount": null
                }
            ]
        }
    ],
    "senderId": 20237,
    "recipientId": 20239,
    "date": "2026-12-19"
}
```

## HTTP Response

```
HTTP/1.1 200 OK
{"id":34453,"supplierInvoiceId":null,"version":0,"type":"RESOURCE","state":"CREATED","description":"erp-auto-test send with batch","invoiceNumber":null,"items":[{"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":19076,"imagePath":null,"name":"RVW-P-P-1797673904995_1797673905297_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":4.0,"batches":[{"id":60524,"amount":4.0,"batchUuid":"d3ce7c04-fa3b-489b-a7f9-dbf9a2770ed6","batchNumber":"AT-4d618abd","isProduced":true,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":20237,"name":"tsuk-production--loc_1797673899506_T1","kind":"LOCATION","features":["EQUIPMENT","PRODUCE","RELOCATIONS"],"parentId":2151},"recipient":{"id":20239,"name":"battalion--loc_1797673900482_T1","kind":"LOCATION","features":["ORDERS","RELOCATIONS"],"parentId":20238},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"locationRequestId":null,"locationRequestShort":null,"documents":null,"date":"2026-12-19","receivedAt":null,"canGenerateInvoice":true,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-12-19T09:51:48.520293969Z","updatedAt":"2026-12-19T09:51:48.520293969Z"}
```

## HTTP Request

```
Request method:	GET
Request URI:	https://dev.cukerochka.sbs/server/api/v1/resources-viewer/relocations?receiverIds=20239&resourceIds=19075
<none>
```

## HTTP Response

```
HTTP/1.1 200 OK
{"content":[],"page":{"number":0,"size":9999,"totalElements":0,"totalPages":0},"sums":[{"amount":0,"groupedFrom":[],"parts":[],"resourceId":19075,"resourceName":"RVW-ALC-P-1797673904995_1797673904995_T1","sharedWith":[],"shortName":"шт"}]}
```

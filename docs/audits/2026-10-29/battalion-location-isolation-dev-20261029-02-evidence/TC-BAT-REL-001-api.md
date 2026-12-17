# API proof — LOCATION батальйону

GET `https://dev.cukerochka.sbs/server/api/v1/relocations?states=CREATED&states=CANCELLED&senderIds=6551&receiverIds=6551&size=100`

HTTP/1.1 200 OK

```json
{"content":[{"id":27384,"version":0,"type":"RESOURCE","state":"CREATED","description":"TC-BAT-REL-001-active","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6696,"imagePath":null,"name":"bat-rel-resource_1793268427287_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50677,"amount":1.00000,"batchUuid":"85a6b244-eba1-414b-990f-41989329f1be","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6551,"name":"bat-rel-root-loc_1793268424957_T1","kind":"LOCATION","features":["ORDERS","CREWS","RELOCATIONS"],"parentId":6550},"recipient":{"id":6558,"name":"bat-rel-counterparty-loc_1793268426889_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6550},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-29","receivedAt":null,"canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-29T10:07:14.169752Z","updatedAt":"2026-10-29T10:07:14.169752Z"}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

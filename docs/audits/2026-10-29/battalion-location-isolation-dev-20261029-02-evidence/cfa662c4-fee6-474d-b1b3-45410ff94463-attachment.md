# API scope response

GET `https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&senderIds=6551&size=100`

HTTP/1.1 200 OK

```json
{"content":[{"id":27385,"version":2,"type":"RESOURCE","state":"FINISHED","description":"TC-BAT-REL-001-sent","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6696,"imagePath":null,"name":"bat-rel-resource_1793268427287_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50678,"amount":1.00000,"batchUuid":"85a6b244-eba1-414b-990f-41989329f1be","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6551,"name":"bat-rel-root-loc_1793268424957_T1","kind":"LOCATION","features":["ORDERS","CREWS","RELOCATIONS"],"parentId":6550},"recipient":{"id":6558,"name":"bat-rel-counterparty-loc_1793268426889_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6550},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-29","receivedAt":"2026-10-29T08:07:14.979315Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-29T10:07:14.553559Z","updatedAt":"2026-10-29T10:07:14.987704Z"}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

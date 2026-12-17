# API scope response

GET `https://dev.cukerochka.sbs/server/api/v1/relocations?states=FINISHED&states=AUTO_FINISHED&states=RETURNED&receiverIds=6530&size=100`

HTTP/1.1 200 OK

```json
{"content":[{"id":27364,"version":2,"type":"RESOURCE","state":"FINISHED","description":"TC-BAT-REL-004-received","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6685,"imagePath":null,"name":"bat-rel-resource_1793268238996_T1","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50663,"amount":1.00000,"batchUuid":"a78fc286-9692-4c38-87bf-407ecb37096b","batchNumber":"Партія невідомого походження","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6536,"name":"bat-rel-counterparty-loc_1793268238378_T1","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6529},"recipient":{"id":6530,"name":"bat-rel-root-loc_1793268232066_T1","kind":"LOCATION","features":["ORDERS","CREWS","RELOCATIONS"],"parentId":6529},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-29","receivedAt":"2026-10-29T08:04:17.722672Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-29T10:04:17.153764Z","updatedAt":"2026-10-29T10:04:17.749440Z"}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

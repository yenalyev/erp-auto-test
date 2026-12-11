# Докази dev-прогону до cleanup

## TC-REL-RECEIVED-DATE-008 — Acceptance request without receivedDate

```text
Request method:	PUT
Request URI:	https://dev.cukerochka.sbs/server/api/v1/relocations/27612/resolve?storageId=6980
Proxy:			<none>
Request params:	<none>
Query params:	<none>
Form params:	<none>
Path params:	<none>
Headers:		Accept=application/json, application/javascript, text/javascript, text/json
				Content-Type=application/json
Cookies: <redacted>
Multiparts:		<none>
Body:
{
    "state": "FINISHED",
    "version": 0
}

```

## TC-REL-RECEIVED-DATE-008 — Missing date persisted outcome

```text
id=27612; snapshot=RelocationResponse(id=27612, type=RESOURCE, state=CREATED, description=receipt-ac530840-send-015b0213-6a24-45a1-9fcb-78322cfde6f0, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6892, name=receipt-ac530840-product_1793435273923_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50972, amount=1.0, batchUuid=9e824922-8d16-40c0-841f-739e04fce240, batchNumber=receipt-ac530840-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6979, name=receipt-ac530840-sender-loc_1793435270178_T3, notes=null), recipient=SimpleEntityResponse(id=6980, name=receipt-ac530840-recipient-loc_1793435270718_T3, notes=null), date=2026-10-27, receivedAt=null, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T08:27:56.178590Z, orderId=null, version=0); status=200; body={"id":27612,"version":1,"type":"RESOURCE","state":"FINISHED","description":"receipt-ac530840-send-015b0213-6a24-45a1-9fcb-78322cfde6f0","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6892,"imagePath":null,"name":"receipt-ac530840-product_1793435273923_T3","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50972,"amount":1.00000,"batchUuid":"9e824922-8d16-40c0-841f-739e04fce240","batchNumber":"receipt-ac530840-seed","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6979,"name":"receipt-ac530840-sender-loc_1793435270178_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6978},"recipient":{"id":6980,"name":"receipt-ac530840-recipient-loc_1793435270718_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6978},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-27","receivedAt":"2026-10-31T08:28:20.213430599Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-31T08:27:56.178590Z","updatedAt":"2026-10-31T08:28:20.224754719Z"}; saved=RelocationResponse(id=27612, type=RESOURCE, state=FINISHED, description=receipt-ac530840-send-015b0213-6a24-45a1-9fcb-78322cfde6f0, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6892, name=receipt-ac530840-product_1793435273923_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50972, amount=1.0, batchUuid=9e824922-8d16-40c0-841f-739e04fce240, batchNumber=receipt-ac530840-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6979, name=receipt-ac530840-sender-loc_1793435270178_T3, notes=null), recipient=SimpleEntityResponse(id=6980, name=receipt-ac530840-recipient-loc_1793435270718_T3, notes=null), date=2026-10-27, receivedAt=2026-10-31T08:28:20.213431Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T08:27:56.178590Z, orderId=null, version=2); Kyiv request days=2026-10-31..2026-10-31; recipient=0.0->1.0; sender=99.0->99.0; control=7.0; sibling=11.0
```

## TC-REL-RECEIVED-DATE-005 — Concurrent receipt request snapshots

```text
ids=[27613, 27613]; first=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); second=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); recipient=6980
```

## TC-REL-RECEIVED-DATE-005 — Concurrent request intervals and responses

```text
TimedResult[id=27613, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T08:28:31.853314300Z, start=1043536159988300, end=1043536718333000, status=200, body={"id":27613,"version":1,"type":"RESOURCE","state":"FINISHED","description":"receipt-ac530840-send-84686044-ca94-40c1-b418-171e5d0490e9","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6892,"imagePath":null,"name":"receipt-ac530840-product_1793435273923_T3","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50973,"amount":1.00000,"batchUuid":"9e824922-8d16-40c0-841f-739e04fce240","batchNumber":"receipt-ac530840-seed","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6979,"name":"receipt-ac530840-sender-loc_1793435270178_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6978},"recipient":{"id":6980,"name":"receipt-ac530840-recipient-loc_1793435270718_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6978},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-29","receivedAt":"2026-10-31T08:28:31.359012499Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-31T08:28:27.108575Z","updatedAt":"2026-10-31T08:28:31.365750287Z"}]
TimedResult[id=27613, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T08:28:31.853314300Z, start=1043536159980000, end=1043536720761900, status=409, body={"errors":[{"field":null,"messages":["Дані змінив інший користувач. Оновіть сторінку та повторіть дію"]}]}]
overlapMs=558.3447
```

## TC-REL-RECEIVED-DATE-005 — Concurrent receipt persisted outcome

```text
recipientBefore=1.0; senderBefore=98.0; observed=RaceOutcome[one=RelocationResponse(id=27613, type=RESOURCE, state=FINISHED, description=receipt-ac530840-send-84686044-ca94-40c1-b418-171e5d0490e9, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6892, name=receipt-ac530840-product_1793435273923_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50973, amount=1.0, batchUuid=9e824922-8d16-40c0-841f-739e04fce240, batchNumber=receipt-ac530840-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6979, name=receipt-ac530840-sender-loc_1793435270178_T3, notes=null), recipient=SimpleEntityResponse(id=6980, name=receipt-ac530840-recipient-loc_1793435270718_T3, notes=null), date=2026-10-29, receivedAt=2026-10-31T08:28:31.359012Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T08:28:27.108575Z, orderId=null, version=2), two=RelocationResponse(id=27613, type=RESOURCE, state=FINISHED, description=receipt-ac530840-send-84686044-ca94-40c1-b418-171e5d0490e9, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6892, name=receipt-ac530840-product_1793435273923_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50973, amount=1.0, batchUuid=9e824922-8d16-40c0-841f-739e04fce240, batchNumber=receipt-ac530840-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6979, name=receipt-ac530840-sender-loc_1793435270178_T3, notes=null), recipient=SimpleEntityResponse(id=6980, name=receipt-ac530840-recipient-loc_1793435270718_T3, notes=null), date=2026-10-29, receivedAt=2026-10-31T08:28:31.359012Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T08:28:27.108575Z, orderId=null, version=2), recipient=2.0, sender=98.0, control=7.0, untouched=11.0]
```

## prepareRelocations — Owned receipt data

```text
locations=[6978, 6979, 6980, 6981, 6982]; resources=[6892, 6893]
```

## cleanupReceivedDateStorages — Receipt cleanup verified

```text
locations=[6978, 6979, 6980, 6981, 6982]; errors=0; historical transfers=[27612, 27613, 27614, 27615, 27616]
```

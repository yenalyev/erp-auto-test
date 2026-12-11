# Докази конкурентного прийняття — dev, 31.10.2026

## [TC-REL-RECEIVED-DATE-005] concurrentSameTransferCreditsOnce — Concurrent receipt request snapshots

```text
ids=[27606, 27606]; first=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); second=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); recipient=6965
```

## [TC-REL-RECEIVED-DATE-005] concurrentSameTransferCreditsOnce — Concurrent request intervals and responses

```text
TimedResult[id=27606, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T07:41:54.200322700Z, start=1040738507369500, end=1040738959099200, status=200, body={"id":27606,"version":1,"type":"RESOURCE","state":"FINISHED","description":"receipt-d0ead634-send-55584420-10ec-49d6-b52f-076b01eab485","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6883,"imagePath":null,"name":"receipt-d0ead634-product_1793432489762_T3","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50966,"amount":1.00000,"batchUuid":"36643e8a-e5c6-4123-b89c-e01f9d5a901b","batchNumber":"receipt-d0ead634-seed","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6964,"name":"receipt-d0ead634-sender-loc_1793432485463_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6963},"recipient":{"id":6965,"name":"receipt-d0ead634-recipient-loc_1793432486115_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6963},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-29","receivedAt":"2026-10-31T07:41:53.776008395Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-31T07:41:48.528438Z","updatedAt":"2026-10-31T07:41:53.783097226Z"}]
TimedResult[id=27606, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T07:41:54.200322700Z, start=1040738507348000, end=1040738968711200, status=409, body={"errors":[{"field":null,"messages":["Дані змінив інший користувач. Оновіть сторінку та повторіть дію"]}]}]
overlapMs=451.7297
```

## [TC-REL-RECEIVED-DATE-005] concurrentSameTransferCreditsOnce — Concurrent receipt persisted outcome

```text
recipientBefore=1.0; senderBefore=97.0; observed=RaceOutcome[one=RelocationResponse(id=27606, type=RESOURCE, state=FINISHED, description=receipt-d0ead634-send-55584420-10ec-49d6-b52f-076b01eab485, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6883, name=receipt-d0ead634-product_1793432489762_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50966, amount=1.0, batchUuid=36643e8a-e5c6-4123-b89c-e01f9d5a901b, batchNumber=receipt-d0ead634-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6964, name=receipt-d0ead634-sender-loc_1793432485463_T3, notes=null), recipient=SimpleEntityResponse(id=6965, name=receipt-d0ead634-recipient-loc_1793432486115_T3, notes=null), date=2026-10-29, receivedAt=2026-10-31T07:41:53.776008Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T07:41:48.528438Z, orderId=null, version=2), two=RelocationResponse(id=27606, type=RESOURCE, state=FINISHED, description=receipt-d0ead634-send-55584420-10ec-49d6-b52f-076b01eab485, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6883, name=receipt-d0ead634-product_1793432489762_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50966, amount=1.0, batchUuid=36643e8a-e5c6-4123-b89c-e01f9d5a901b, batchNumber=receipt-d0ead634-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6964, name=receipt-d0ead634-sender-loc_1793432485463_T3, notes=null), recipient=SimpleEntityResponse(id=6965, name=receipt-d0ead634-recipient-loc_1793432486115_T3, notes=null), date=2026-10-29, receivedAt=2026-10-31T07:41:53.776008Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T07:41:48.528438Z, orderId=null, version=2), recipient=2.0, sender=97.0, control=7.0, untouched=11.0]
```

## [TC-REL-RECEIVED-DATE-006] concurrentDifferentTransfersBothPersist — Concurrent receipt request snapshots

```text
ids=[27604, 27605]; first=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); second=RelocationUpdateRequest(state=FINISHED, description=null, resolutionComment=null, receivedDate=2026-10-31, version=0); recipient=6965
```

## [TC-REL-RECEIVED-DATE-006] concurrentDifferentTransfersBothPersist — Concurrent request intervals and responses

```text
TimedResult[id=27604, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T07:41:40.203207700Z, start=1040724509905600, end=1040725149875400, status=409, body={"errors":[{"field":null,"messages":["Дані змінив інший користувач. Оновіть сторінку та повторіть дію"]}]}]
TimedResult[id=27605, version=0, receivedDate=2026-10-31, startedAt=2026-10-31T07:41:40.203207700Z, start=1040724509896000, end=1040725094479600, status=200, body={"id":27605,"version":1,"type":"RESOURCE","state":"FINISHED","description":"receipt-d0ead634-send-5b69bd62-9854-4cdf-9e16-352ceb58044e","invoiceNumber":null,"items":[{"resource":{"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":6883,"imagePath":null,"name":"receipt-d0ead634-product_1793432489762_T3","nonSeries":false,"notes":null,"properties":null,"resourceFaitaAlias":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":null},"amount":1.00000,"batches":[{"id":50965,"amount":1.00000,"batchUuid":"36643e8a-e5c6-4123-b89c-e01f9d5a901b","batchNumber":"receipt-d0ead634-seed","isProduced":false,"paidAmount":null,"accResourceId":null}]}],"equipmentItems":[],"sender":{"id":6964,"name":"receipt-d0ead634-sender-loc_1793432485463_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6963},"recipient":{"id":6965,"name":"receipt-d0ead634-recipient-loc_1793432486115_T3","kind":"LOCATION","features":["RELOCATIONS","EQUIPMENT"],"parentId":6963},"orderId":null,"parcelId":null,"relocationTaskId":null,"relocationTaskOrderId":null,"date":"2026-10-28","receivedAt":"2026-10-31T07:41:39.821525422Z","canGenerateInvoice":true,"hasExternalInvoicePhoto":null,"isPaidByCash":null,"paidAmount":null,"sendingPersonName":null,"sendingPersonRank":null,"receivingPersonName":null,"receivingPersonRank":null,"sendName":null,"receiveName":null,"files":[],"createdAt":"2026-10-31T07:41:35.440695Z","updatedAt":"2026-10-31T07:41:39.835544715Z"}]
overlapMs=584.574
```

## [TC-REL-RECEIVED-DATE-006] concurrentDifferentTransfersBothPersist — Concurrent receipt persisted outcome

```text
recipientBefore=0.0; senderBefore=98.0; observed=RaceOutcome[one=RelocationResponse(id=27604, type=RESOURCE, state=CREATED, description=receipt-d0ead634-send-1e94a1f0-b887-4784-9942-58f1e076b72c, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6883, name=receipt-d0ead634-product_1793432489762_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50964, amount=1.0, batchUuid=36643e8a-e5c6-4123-b89c-e01f9d5a901b, batchNumber=receipt-d0ead634-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6964, name=receipt-d0ead634-sender-loc_1793432485463_T3, notes=null), recipient=SimpleEntityResponse(id=6965, name=receipt-d0ead634-recipient-loc_1793432486115_T3, notes=null), date=2026-10-30, receivedAt=null, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T07:41:34.250022Z, orderId=null, version=0), two=RelocationResponse(id=27605, type=RESOURCE, state=FINISHED, description=receipt-d0ead634-send-5b69bd62-9854-4cdf-9e16-352ceb58044e, invoiceNumber=null, items=[RelocationItemResponse(resource=ResourceResponse(id=6883, name=receipt-d0ead634-product_1793432489762_T3, active=true, nonSeries=false, unit=MeasurementUnitResponse(id=1, name=штуки, shortName=шт), category=SimpleEntityResponse(id=1, name=Ресурс, notes=null), imagePath=null), amount=1.0, batches=[RelocationItemBatchResponse(id=50965, amount=1.0, batchUuid=36643e8a-e5c6-4123-b89c-e01f9d5a901b, batchNumber=receipt-d0ead634-seed, isProduced=false, paidAmount=null, accResourceId=null)])], equipmentItems=[], sender=SimpleEntityResponse(id=6964, name=receipt-d0ead634-sender-loc_1793432485463_T3, notes=null), recipient=SimpleEntityResponse(id=6965, name=receipt-d0ead634-recipient-loc_1793432486115_T3, notes=null), date=2026-10-28, receivedAt=2026-10-31T07:41:39.821525Z, canGenerateInvoice=true, hasExternalInvoicePhoto=null, isPaidByCash=null, paidAmount=null, sendingPersonName=null, sendingPersonRank=null, receivingPersonName=null, receivingPersonRank=null, createdAt=2026-10-31T07:41:35.440695Z, orderId=null, version=2), recipient=1.0, sender=98.0, control=7.0, untouched=11.0]
```

## prepareRelocations — Owned receipt data

```text
locations=[6963, 6964, 6965, 6966, 6967]; resources=[6883, 6884]
```

## cleanupReceivedDateStorages — Receipt cleanup verified

```text
locations=[6963, 6964, 6965, 6966, 6967]; errors=0; historical transfers=[27604, 27605, 27606, 27607, 27608]
```

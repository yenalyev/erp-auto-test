# UI screenshots and business evidence

## TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням

![TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням](screenshot-1.png)

UI component batch numbers:

```text
18800=Р-18.12.2026-18800-1
18801=Р-18.12.2026-18801-1
```

Browser create response:

```text
[{"id":17345,"amount":2.5,"technologicalMap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"itemForDisassemble":{"id":18799,"name":"dis-components-70c0c22f-input-_1797579238263_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18800,"imagePath":null,"name":"dis-components-70c0c22f-first-_1797579238608_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18800-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18801,"imagePath":null,"name":"dis-components-70c0c22f-second-_1797579238978_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18801-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":388,"name":"dis-components-70c0c22f-shift-242955","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-2.png)

## TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі

![TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі](screenshot-3.png)

## TC-DIS-COMP-UI-001 — окремі партії після reload

![TC-DIS-COMP-UI-001 — окремі партії після reload](screenshot-4.png)

## TC-DIS-COMP-UI-001 - final state

![TC-DIS-COMP-UI-001 - final state](screenshot-5.png)

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 100 од.
«ресурс id=18801» (id=18801): 0 од.
«ресурс id=18800» (id=18800): 0 од.
```

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 100 од.
«ресурс id=18801» (id=18801): 0 од.
«ресурс id=18800» (id=18800): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18800-1=01b0582b-5b81-4086-ae26-50ec33504e44
Р-18.12.2026-18801-1=86319ad8-7746-4bd5-9d72-eda96afa9819
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17345,"amount":2.5,"technologicalMap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"itemForDisassemble":{"id":18799,"name":"dis-components-70c0c22f-input-_1797579238263_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18800,"imagePath":null,"name":"dis-components-70c0c22f-first-_1797579238608_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18800-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18801,"imagePath":null,"name":"dis-components-70c0c22f-second-_1797579238978_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18801-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":388,"name":"dis-components-70c0c22f-shift-242955","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62516,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"01b0582b-5b81-4086-ae26-50ec33504e44","batchNumber":"Р-18.12.2026-18800-1","isProduced":true,"techmap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62517,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"86319ad8-7746-4bd5-9d72-eda96afa9819","batchNumber":"Р-18.12.2026-18801-1","isProduced":true,"techmap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-first-_1797579238608_T1» (id=18800): 1,25 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 97,50 од.
«dis-components-70c0c22f-second-_1797579238978_T1» (id=18801): 3,75 од.
```

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 100 од.
«ресурс id=18801» (id=18801): 0 од.
«ресурс id=18800» (id=18800): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18800-1=01b0582b-5b81-4086-ae26-50ec33504e44
Р-18.12.2026-18801-1=86319ad8-7746-4bd5-9d72-eda96afa9819
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17345,"amount":2.5,"technologicalMap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"itemForDisassemble":{"id":18799,"name":"dis-components-70c0c22f-input-_1797579238263_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18800,"imagePath":null,"name":"dis-components-70c0c22f-first-_1797579238608_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18800-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18801,"imagePath":null,"name":"dis-components-70c0c22f-second-_1797579238978_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18801-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":388,"name":"dis-components-70c0c22f-shift-242955","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62516,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"01b0582b-5b81-4086-ae26-50ec33504e44","batchNumber":"Р-18.12.2026-18800-1","isProduced":true,"techmap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62517,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"86319ad8-7746-4bd5-9d72-eda96afa9819","batchNumber":"Р-18.12.2026-18801-1","isProduced":true,"techmap":{"id":6195,"name":"dis-components-70c0c22f-A"},"storage":{"id":19178,"name":"dis-components-main--loc_1797579237444_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-first-_1797579238608_T1» (id=18800): 1,25 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 97,50 од.
«dis-components-70c0c22f-second-_1797579238978_T1» (id=18801): 3,75 од.
```

Залишки — dis-components-70c0c22f:

```text
«dis-components-70c0c22f-control-_1797579239371_T1» (id=18802): 7 од.
«dis-components-70c0c22f-input-_1797579238263_T1» (id=18799): 100 од.
«ресурс id=18801» (id=18801): 0 од.
«ресурс id=18800» (id=18800): 0 од.
```

## Cleanup

Allure status: `passed`.

Last owned shift retained on archived location:

```text
388
```

API step: API Request: DELETE /api/v1/disassemble/{id}?storageId={storageId} [DELETE_DISASSEMBLE] → void as ADMIN — `passed`.

```text
<binary or unspecified response body omitted>
```

Archived owned location:

```text
19176
```

Archived owned location:

```text
19177
```

Archived owned location:

```text
19178
```

Archived owned location:

```text
19179
```

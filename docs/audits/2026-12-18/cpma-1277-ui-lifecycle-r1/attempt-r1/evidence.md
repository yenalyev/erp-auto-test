# UI screenshots and business evidence

# [TC-DIS-COMP-UI-003] uiDeleteEditedDisassemblyRestoresStockAndCancelChangesNothing — broken

## TC-DIS-COMP-UI-003 — створення окремих партій перед lifecycle

![TC-DIS-COMP-UI-003 — створення окремих партій перед lifecycle](screenshot-1.png)

Browser create response:

```text
[{"id":17347,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-2.png)

## TC-DIS-COMP-UI-003 — редагування обсягу 3.5 зі збереженими номерами

![TC-DIS-COMP-UI-003 — редагування обсягу 3.5 зі збереженими номерами](screenshot-3.png)

Browser update response:

```text
{"id":17347,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":0.5,"totalAmount":1.75,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":1.5,"totalAmount":5.25,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-4.png)

## TC-DIS-COMP-UI-003 — збережені партії після зміни 3.5 і reload

![TC-DIS-COMP-UI-003 — збережені партії після зміни 3.5 і reload](screenshot-5.png)

## TC-DIS-COMP-UI-003 — скасоване видалення зберігає розбір

![TC-DIS-COMP-UI-003 — скасоване видалення зберігає розбір](screenshot-6.png)

Browser delete response:

```text
HTTP 200

```

## TC-DIS-COMP-UI-003 — розбір відсутній після видалення й reload

![TC-DIS-COMP-UI-003 — розбір відсутній після видалення й reload](screenshot-7.png)

## Resource not in table — dis-components-fb4dd41c-input-_1797581194277_T1

![Resource not in table — dis-components-fb4dd41c-input-_1797581194277_T1](screenshot-8.png)

## Search failed — dis-components-fb4dd41c-input-_1797581194277_T1

![Search failed — dis-components-fb4dd41c-input-_1797581194277_T1](screenshot-9.png)

## TC-DIS-COMP-UI-003 - failure

![TC-DIS-COMP-UI-003 - failure](screenshot-10.png)

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-2=773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701
Р-18.12.2026-18916-2=e43c9531-c9d2-4cef-9e64-dda2d9d94ede
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17347,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-2=773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701
Р-18.12.2026-18916-2=e43c9531-c9d2-4cef-9e64-dda2d9d94ede
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17347,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17347,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,75 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 96,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 5,25 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,75 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 96,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 5,25 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[{"id":17347,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,75 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 96,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 5,25 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62553,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"773f3e5a-0dac-4f2d-bcb7-6b5a9a1b9701","batchNumber":"Р-18.12.2026-18915-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62554,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"e43c9531-c9d2-4cef-9e64-dda2d9d94ede","batchNumber":"Р-18.12.2026-18916-2","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[{"id":17347,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-2"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-2"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}],"page":{"size":100,"number":0,"totalElements":1,"totalPages":1}}
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"field":null,"messages":["Розбирання не знайдено. Можливо, його вже видалили"]}
```

API step: API Request: GET /api/v1/disassemble [default] → void as ADMIN with query params — `passed`.

```text
{"content":[],"page":{"size":100,"number":0,"totalElements":0,"totalPages":0}}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[]
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

# [TC-DIS-COMP-UI-002] uiEditKeepsComponentBatchesAndRecalculatesStock — broken

## TC-DIS-COMP-UI-002 — створення окремих партій перед lifecycle

![TC-DIS-COMP-UI-002 — створення окремих партій перед lifecycle](screenshot-11.png)

Browser create response:

```text
[{"id":17348,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-12.png)

## TC-DIS-COMP-UI-002 — редагування обсягу 3.5 зі збереженими номерами

![TC-DIS-COMP-UI-002 — редагування обсягу 3.5 зі збереженими номерами](screenshot-13.png)

Browser update response:

```text
{"id":17348,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":0.5,"totalAmount":1.75,"batchNumber":"Р-18.12.2026-18915-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":null,"nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":null,"name":null,"shortName":null,"active":null},"updatedAt":null},"amount":1.5,"totalAmount":5.25,"batchNumber":"Р-18.12.2026-18916-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-14.png)

## TC-DIS-COMP-UI-002 — збережені партії після зміни 3.5 і reload

![TC-DIS-COMP-UI-002 — збережені партії після зміни 3.5 і reload](screenshot-15.png)

## Resource not in table — dis-components-fb4dd41c-input-_1797581194277_T1

![Resource not in table — dis-components-fb4dd41c-input-_1797581194277_T1](screenshot-16.png)

## Search failed — dis-components-fb4dd41c-input-_1797581194277_T1

![Search failed — dis-components-fb4dd41c-input-_1797581194277_T1](screenshot-17.png)

## TC-DIS-COMP-UI-002 - failure

![TC-DIS-COMP-UI-002 - failure](screenshot-18.png)

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-3=5ed20f28-2430-48a8-a67d-d5a13925b358
Р-18.12.2026-18916-3=3285c8dc-b985-4005-a2f6-aecd80f362a5
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17348,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62555,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"5ed20f28-2430-48a8-a67d-d5a13925b358","batchNumber":"Р-18.12.2026-18915-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62556,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"3285c8dc-b985-4005-a2f6-aecd80f362a5","batchNumber":"Р-18.12.2026-18916-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62555,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"5ed20f28-2430-48a8-a67d-d5a13925b358","batchNumber":"Р-18.12.2026-18915-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62556,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"3285c8dc-b985-4005-a2f6-aecd80f362a5","batchNumber":"Р-18.12.2026-18916-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,25 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 97,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 3,75 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-3=5ed20f28-2430-48a8-a67d-d5a13925b358
Р-18.12.2026-18916-3=3285c8dc-b985-4005-a2f6-aecd80f362a5
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17348,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62555,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"5ed20f28-2430-48a8-a67d-d5a13925b358","batchNumber":"Р-18.12.2026-18915-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62556,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"3285c8dc-b985-4005-a2f6-aecd80f362a5","batchNumber":"Р-18.12.2026-18916-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62555,"amount":1.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"5ed20f28-2430-48a8-a67d-d5a13925b358","batchNumber":"Р-18.12.2026-18915-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62556,"amount":5.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"3285c8dc-b985-4005-a2f6-aecd80f362a5","batchNumber":"Р-18.12.2026-18916-3","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17348,"amount":3.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.75000,"batchNumber":"Р-18.12.2026-18915-3"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":5.25000,"batchNumber":"Р-18.12.2026-18916-3"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,75 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 96,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 5,25 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

# [TC-DIS-COMP-UI-001] uiCreatesAndReopensSeparateComponentBatches — passed

## TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням

![TC-DIS-COMP-UI-001 — окремі автоматичні номери складових перед збереженням](screenshot-19.png)

UI component batch numbers:

```text
18915=Р-18.12.2026-18915-1
18916=Р-18.12.2026-18916-1
```

Browser create response:

```text
[{"id":17346,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}]
```

## TC-DIS-COMP-UI-001 — дві партії в журналі

![TC-DIS-COMP-UI-001 — дві партії в журналі](screenshot-20.png)

## TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі

![TC-DIS-COMP-UI-001 — збережені окремі партії в редакторі](screenshot-21.png)

## TC-DIS-COMP-UI-001 — окремі партії після reload

![TC-DIS-COMP-UI-001 — окремі партії після reload](screenshot-22.png)

## TC-DIS-COMP-UI-001 - final state

![TC-DIS-COMP-UI-001 - final state](screenshot-23.png)

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-1=6ebe4f1e-5e6e-4aa5-9402-cdfacb93a453
Р-18.12.2026-18916-1=6b7aad00-d54c-491e-862b-a99e9db09a32
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17346,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62551,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"6ebe4f1e-5e6e-4aa5-9402-cdfacb93a453","batchNumber":"Р-18.12.2026-18915-1","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62552,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"6b7aad00-d54c-491e-862b-a99e9db09a32","batchNumber":"Р-18.12.2026-18916-1","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,25 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 97,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 3,75 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

Component batch UUIDs:

```text
Р-18.12.2026-18915-1=6ebe4f1e-5e6e-4aa5-9402-cdfacb93a453
Р-18.12.2026-18916-1=6b7aad00-d54c-491e-862b-a99e9db09a32
```

API step: API Request: GET /api/v1/disassemble/{id}?storageId={storageId} [default] → DisassembleItemResponse as ADMIN — `passed`.

```text
{"id":17346,"amount":2.5,"technologicalMap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"itemForDisassemble":{"id":18914,"name":"dis-components-fb4dd41c-input-_1797581194277_T1"},"outputs":[{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18915,"imagePath":null,"name":"dis-components-fb4dd41c-first-_1797581194827_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":0.50000,"totalAmount":1.25000,"batchNumber":"Р-18.12.2026-18915-1"},{"resource":{"accountingReconciliations":null,"active":null,"assetCategory":null,"category":null,"id":18916,"imagePath":null,"name":"dis-components-fb4dd41c-second-_1797581195237_T1","nonSeries":null,"notes":null,"properties":null,"resourceFaitaAlias":null,"responsibleUnit":null,"unit":{"id":1,"name":"штуки","shortName":"шт","active":null},"updatedAt":null},"amount":1.50000,"totalAmount":3.75000,"batchNumber":"Р-18.12.2026-18916-1"}],"date":"2026-12-18","time":null,"shift":{"shiftId":389,"name":"dis-components-fb4dd41c-shift-200198","workerQty":4,"timeStart":"08:00:00","timeEnd":"16:00:00"},"notes":null}
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62551,"amount":1.25000,"date":"2026-12-17T22:00:00Z","batchUuid":"6ebe4f1e-5e6e-4aa5-9402-cdfacb93a453","batchNumber":"Р-18.12.2026-18915-1","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

API step: API Request: GET /api/v1/storage-items/batches [default] → List<StorageItemBatchResponse> as ADMIN with query params — `passed`.

```text
[{"id":62552,"amount":3.75000,"date":"2026-12-17T22:00:00Z","batchUuid":"6b7aad00-d54c-491e-862b-a99e9db09a32","batchNumber":"Р-18.12.2026-18916-1","isProduced":true,"techmap":{"id":6197,"name":"dis-components-fb4dd41c-A"},"storage":{"id":19413,"name":"dis-components-main--loc_1797581193124_T1"},"accResourceId":null,"accResourceName":null,"unreconciledReceiptId":null}]
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-first-_1797581194827_T1» (id=18915): 1,25 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 97,50 од.
«dis-components-fb4dd41c-second-_1797581195237_T1» (id=18916): 3,75 од.
```

Залишки — dis-components-fb4dd41c:

```text
«dis-components-fb4dd41c-control-_1797581195612_T1» (id=18917): 7 од.
«dis-components-fb4dd41c-input-_1797581194277_T1» (id=18914): 100 од.
«ресурс id=18915» (id=18915): 0 од.
«ресурс id=18916» (id=18916): 0 од.
```

## Cleanup

Allure status: `passed`.

Last owned shift retained on archived location:

```text
389
```

Archived owned location:

```text
19410
```

Archived owned location:

```text
19412
```

Archived owned location:

```text
19413
```

Archived owned location:

```text
19414
```
